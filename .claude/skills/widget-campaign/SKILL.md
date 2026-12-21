---
name: widget-campaign
description: Runs one tick of the widget coverage campaign (reconcile MRs, pick the next widgets, add them, ship a batch). Use it with /loop to keep going.
disable-model-invocation: true
---

# Widget Campaign

One tick moves the campaign one step. State lives in GitLab (label, pipeline,
review marker), so any session can continue it. First time on a machine:
[setup.md](setup.md).

Work in `.claude/worktrees/widget-campaign` (create it from `origin/main`; keep
it between batches, its caches save minutes). `flutter --version` there must be
the one in CLAUDE.md's Toolchain table: another version rewrites committed files
unrelated to the batch. Run `:generator:generator` and `:ewt.api:*` as separate
Gradle calls.

## 1. Reconcile

`glab mr list --label widget-batch --author=@me`. For each open MR, first match:

| State | Action |
|---|---|
| Pipeline running | Go to 2; at most one batch beyond it, kept local |
| Pipeline ended, no `ewt-review` marker for the head SHA | `review-widget-mr <iid>` |
| `APPROVE` on the head SHA | `glab mr merge <iid> --sha <that sha> --auto-merge=false --yes`, post "merged" to its channel |
| `REQUEST_CHANGES`, fewer than two fix rounds | Fix on the branch, review it locally until `APPROVE` (5, step 2), then push once with its note and post what changed |
| `BLOCK`, or rounds used up | Leave it unmerged. Open an issue (label `widget-blocked`) with the MR link, findings and evidence; post it to the MR's channel; `discord.py alert`; **stop the campaign** |

Merge only through that row: `--sha` makes GitLab refuse a head nobody reviewed.
A push is a pipeline, which takes long and costs money: nothing is pushed that a
local review has not approved, and a fix is never pushed to see what CI says.
Discord being down never blocks or allows a merge: note it in the MR and retry
on the next tick.

## 2. Observe

Regenerate (add-widget, step 2) and read `generator/build/gap_report.md`. Never
the raw `warn:` log: it lists only the first gap of each type.

## 3. Pick

Take rows of **Next widgets** in rank order, dependencies first: the order is
the team's decision (most primitive first), so importance or taste does not move
a row. Pass over a row only when one of these holds, and write which:

- it is in `docs/gen_structure.md` §4 or has an open issue;
- it exists for one platform's native views (`AndroidView`, `UiKitView`,
  `AppKitView`, `HtmlElementView`, `Texture`, `PlatformViewLink`).

Everything else goes in and the output decides. "Check: yes" promises an emitted
factory, not that javac accepts it, that Java can call it or that it renders;
add-widget steps 3 to 6 find out, and reading Flutter's sources to guess costs
far more than the run that answers.

| What the row needs (report category) | Unit | Skill |
|---|---|---|
| Nothing, `missing-class` or `missing-widget` | index lines | add-widget |
| `missing-abstract` | index lines of the public subclass the report names | add-widget |
| `abstract-with-factory-ctors` | `AbstractFactoryHostGen` entry in `Types.getGen` | modify-generator |
| `container-shape`, `function-shape` | a TypeHandler, new or extended | modify-generator |
| No variants emitted: a param type without a sample | one sample, which often frees several rows | modify-generator |
| `controller-or-state`, `user-subclass` | a new shape, in its own MR | modify-generator, in a subagent |
| `no-public-ctor`, `platform`, `private`, `fn-arity:6` or more | deferral | add-widget, "When it doesn't fit" |

An index line whose emitted code does not compile becomes a `modify-generator`
unit, or a deferral when the fix is bigger than the batch.

## 4. Execute

Index lines: add about 12 rows at once, then follow add-widget for the group.
One regenerate and one build sort out which ones work. A row that fails becomes
its unit from the table (a handler, a sample) when that fits this batch;
otherwise take it out with its generated files, defer it with its error, and
regenerate. A row without passing variants is not complete and does not count.
Handlers: one at a time, inline.

Commit once per unit (a group of index lines, or one generator change), only
when every add-widget check passed for it. Messages name the gain:
`feat(widgets): add Size, Rect (7 params in 5 widgets)`.

## 5. Ship

At 10 to 15 complete widgets, or about 400 lines of generator diff, or no rows
left that are index lines or handlers:

1. Rebase on `origin/main`, regenerate, run `widget-demo` for the batch and
   commit its gallery, then repeat the checks, the whole native suite last.
   Conflicts in generated files or snapshots: take either side and regenerate.
2. Write the description from [mr-template.md](mr-template.md), then
   `review-widget-mr --local`. On anything but `APPROVE`: fix, repeat the checks
   the fix touches, review again. Go on only with `APPROVE` on the commit that
   will be pushed, so the pipeline runs once, on reviewed code.
3. Branch `feat/widgets-batch-<NN>-<topic>`; push it by name; `glab mr create`
   with that description, label `widget-batch`, `--remove-source-branch`; post
   the local review's note (`glab mr note`), which carries the `ewt-code-review`
   marker.
4. `python3 .claude/skills/widget-campaign/scripts/discord.py create-channel --mr <iid> --name "widgets batch <NN>"`,
   then `post` the link and the list of widgets, and `post --file` the demo's
   video (`widget-demo`, step 5).
5. `bash .claude/skills/widget-campaign/scripts/wait_pipeline.sh <iid>` in the background.

When it ends, `review-widget-mr <iid>` only reads the pipeline's hard checks:
the code of that commit is already reviewed.

The next batch grows from the shipped branch, stays local, and opens its MR
after the parent merges.

## Stop and ask the user

A `BLOCK` on an MR; three local reviews of one batch without `APPROVE`; only
shapes and deferrals left (ask which shape first); a failing check that is not
about the batch.
