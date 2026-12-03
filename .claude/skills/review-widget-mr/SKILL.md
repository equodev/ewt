---
name: review-widget-mr
description: Use when an EWT merge request that adds widgets or changes the generator needs a merge verdict, when asked to review such an MR by its number, or when a widget-batch MR has a finished pipeline and no review for its current head.
---

# Review a Widget MR

Output: one verdict for one commit, `APPROVE`, `REQUEST_CHANGES` or `BLOCK`,
posted as a note on the MR. Merging, issues and Discord belong to the caller
(`widget-campaign`).

Arguments: the MR iid. With `--dry-run`, print the note instead of posting it.

## 1. Collect the evidence

Wait for the head pipeline if it is still running
(`bash .claude/skills/widget-campaign/scripts/wait_pipeline.sh <iid>`, in the
background), then, from the repo root:

```bash
python3 .claude/skills/review-widget-mr/scripts/collect_evidence.py <iid> --out <scratchpad>/review-<iid>
```

Done when `evidence.md` exists and its `head` is the MR's current head. The
baseline is the newest main pipeline at or before the MR's base where every
native shard reported; when it finds none, pass `--baseline <pipeline-id>` (the
script refuses one with a shard missing).

## 2. Resolve what the script left open

- **H2 `rerun`**: every regression is a timeout. Retry the failed shard once
  (`glab api -X POST projects/:id/jobs/<job-id>/retry`), wait, collect again.
  A variant that times out twice is a regression: H2 fails. One that passes is
  flaky: H2 passes, and the variant goes in a comment on issue #56.
- **H2, H3 or H7 `unknown`**: decide from the code and record `pass` or `fail`
  with the reason. H2: did the MR drop each lost variant on purpose, and does the
  description say so? H3: is the class a widget at all? H7: does the
  description's Breaking section announce exactly the removed signatures?

Done when every hard check is `pass`, `fail` or `n/a`.

## 3. Dispatch the reviewer

One `ewt-widget-reviewer` agent, with `model: "fable"` on the call. Its prompt
has exactly: the iid, the head and base SHAs, the paths of `evidence.md` and
`evidence.json`, the path of `checklist.md` in this folder, and the MR
description's path (save it with `glab mr view <iid> -F json`). It gets no
summary of what the author meant, what earlier rounds found or what you think,
so its reading stays its own. Run it even when a hard check failed: the author
gets every problem in one round.

Read its findings against the code before relaying them. Drop one only when you
can quote the line that refutes it, and say so in the note.

## 4. Decide and post

| Evidence | Verdict |
|---|---|
| Any hard check `fail` | `BLOCK` |
| Reviewer reports a blocker | `BLOCK` |
| Reviewer reports a major | `REQUEST_CHANGES` |
| Only minors, or nothing | `APPROVE` |

The verdict belongs to the reviewed SHA. Any later push, a comment fix
included, needs a new review.

Post with `glab mr note <iid> -m "$(cat <file>)"`. The note has, in order: the
marker line, the verdict, the hard-check table, the findings (severity, file and
line, failure scenario, fix), and what was not verified.

```
<!-- ewt-review sha=<40-char sha> verdict=<VERDICT> -->
```
