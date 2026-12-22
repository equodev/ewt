---
name: review-widget-mr
description: Use when an EWT merge request that adds widgets or changes the generator needs a merge verdict, when asked to review such an MR by its number, when a widget-batch MR has a finished pipeline and no review for its current head, or when a widget branch is about to be pushed and needs its code review first.
---

# Review a Widget MR

Output: one verdict for one commit, `APPROVE`, `REQUEST_CHANGES` or `BLOCK`.
Merging, issues and Discord belong to the caller (`widget-campaign`).

A pipeline takes long and costs money, and the code review needs none. So the
review has two moments, and the second is short when the first happened:

| Argument | When | Decides |
|---|---|---|
| `--local` | Before the push, on the checked-out branch | The code review (J1 to J11) and every hard check a local run can answer |
| The MR iid | After the head pipeline ended | The hard checks from CI; the code review too, when the head has none |

With `--dry-run`, print the note instead of posting it.

## 1. Collect the evidence

**Local.** The branch is rebased on `origin/main`, committed, and the whole
native suite ran after the last change (no `EWT_VARIANT_FILTER`; the script
refuses results older than any tracked file). Pass `--rerun` to that Gradle
call: after a commit that touches no test input (docs, snapshots) Gradle
reports the task up to date and leaves the old results in place. From the
worktree's root:

```bash
python3 .claude/skills/review-widget-mr/scripts/collect_evidence.py --local \
    --description <scratchpad>/mr.md --out <scratchpad>/review-local
```

`mr.md` is the description the MR will get (`widget-campaign/mr-template.md`).
H1 comes out `pending`: only the pipeline runs every job on every platform.

**MR.** Wait for the head pipeline if it is still running
(`bash .claude/skills/widget-campaign/scripts/wait_pipeline.sh <iid>`, in the
background), then, from the repo root:

```bash
python3 .claude/skills/review-widget-mr/scripts/collect_evidence.py <iid> --out <scratchpad>/review-<iid>
```

Done when `evidence.md` exists and its `head` is the commit under review. The
baseline is the newest main pipeline at or before the base where every native
shard reported; when it finds none, pass `--baseline <pipeline-id>` (the script
refuses one with a shard missing).

## 2. Resolve what the script left open

- **H2 `rerun`**: every regression is a timeout. MR: retry the failed shard once
  (`glab api -X POST projects/:id/jobs/<job-id>/retry`), wait, collect again.
  Local: run the suite again. A variant that times out twice is a regression:
  H2 fails. One that passes is flaky: H2 passes, and the variant goes in a
  comment on issue #56.
- **H2, H3 or H7 `unknown`**: decide from the code and record `pass` or `fail`
  with the reason. H2: did the change drop each lost variant on purpose, and does
  the description say so? H3: is the class a widget at all? H7: does the
  description's Breaking section announce exactly the removed signatures?

- **H9 `fail`**: the evidence's "Blast radius" lists every class already on main
  whose emitted code changed; the generator is deterministic, so a class that
  is not there behaves as before. A class the description does not name is
  either an effect the author did not see (find out why it changed: this is
  how a fix breaks something else) or one they forgot to declare (add it to
  "Existing classes changed" with the reason, then collect again).

- **H10 `fail`**: the change makes a param lose its Flutter default (a line was
  added to `generator/test/snapshots/default_parity.txt`: the emitted factory
  passes null or `[]` where Flutter would have used the declared default).
  There is nothing to resolve: fix the emission, or leave the widget out.

Done when every hard check is `pass`, `fail` or `n/a` (local: H1 `pending`).

## 3. Dispatch the reviewer

Skip this step when the MR has a `ewt-code-review` marker with `APPROVE` for its
current head: that commit's code was reviewed before the push, and nothing in a
pipeline changes what the code says.

Otherwise one `ewt-widget-reviewer` agent, with `model: "fable"` on the call. Its
prompt has exactly: the iid (or "local branch", with the worktree's path), the
head and base SHAs, the paths of `evidence.md` and `evidence.json`, the path of
`checklist.md` in this folder, and the description's path (`mr.md`, or save the
MR's with `glab mr view <iid> -F json`). It gets no summary of what the author
meant, what earlier rounds found or what you think, so its reading stays its
own. Run it even when a hard check failed: the author gets every problem in one
round.

Read its findings against the code before relaying them. Drop one only when you
can quote the line that refutes it, and say so in the note.

## 4. Decide and record

| Evidence | Verdict |
|---|---|
| Any hard check `fail` | `BLOCK` |
| Reviewer reports a blocker | `BLOCK` |
| Reviewer reports a major | `REQUEST_CHANGES` |
| Only minors, or nothing | `APPROVE` |

The verdict belongs to the reviewed SHA. Any later commit, a comment fix or a
rebase included, needs a new review.

**Local.** Nothing is posted yet: write the note to
`<scratchpad>/review-local/note.md` and return the verdict. Anything but
`APPROVE` is fixed on the branch and reviewed again, with a new reviewer agent.
The caller posts the approving note when it opens the MR or pushes to it.

**MR.** Post with `glab mr note <iid> -m "$(cat <file>)"`.

Both notes have, in order: the marker line, the verdict, the hard-check table,
the findings (severity, file and line, failure scenario, fix), and what was not
verified. The markers:

```
<!-- ewt-code-review sha=<40-char sha> verdict=<VERDICT> -->   local: the code, before the pipeline
<!-- ewt-review sha=<40-char sha> verdict=<VERDICT> -->        MR: the merge verdict
```

Only `ewt-review` allows a merge. On an MR whose code was reviewed locally it
repeats that review's findings under the pipeline's hard-check table.
