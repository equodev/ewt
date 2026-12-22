# Widget MR checklist

Hard checks (H1 to H10) come from `evidence.md`. The rest is yours: read the
code, at the MR's head, and answer each item with the line that settles it.

## Generator and native bridge

Read what the changed emitter **writes** (a Java, a C and a Dart file it
changed), because the defect usually shows there and not in the emitter.

- **J1 Nullable pointers, both ways.** Take every value that crosses the bridge
  in changed or newly emitted code and ask what arrives when Dart holds `null`.
  A Java upcall param that Dart may pass as `nullptr` (an optional callback
  param, a `T?` result, a `Future<void>` or a cancelled `Future<T?>`) must be
  checked with `address() == 0` before `reinterpret`/`get`: the read is a
  SIGSEGV that takes the JVM down, and no test that skips the null path sees it.
  Also check the opposite way: Java `null` for an optional param. A new *caller*
  of an old unchecked path counts as this MR's defect.
- **J2 Lifetimes.** Who allocates, who frees, when. Memory freed by
  `scheduleMicrotask` is gone before an *async* callback reads it. Objects
  registered per call (a `Future` per `forward()`) need an owner that releases
  them. Upcall stubs outlive the native side that may call them.
- **J3 Threads and transports.** User callbacks run on the UI thread on every
  path, including completions. The web path (`EwtWeb*`, `webCommand`) supports
  each changed method with its arguments, or the MR says it does not. Both
  halves of a `*_methods.dart` companion (`generator/lib` and `widgets/lib`)
  changed together.
- **J4 Callback defaults.** An unset non-nullable callback falls back to
  Flutter's own default, never to a throw, and never to `null` where Flutter
  reads a value.
- **J5 Layer.** The change sits in the handler or shape that owns the case: no
  `widgetClass ==`, no `factoryName ==`, no widget names in helpers, `warn()`
  for diagnostics, no structural predicate in `Types.getGen` without naming
  every indexed class it now matches. `supportedType` side effects keep their
  order (the `warn:` lines are output).

## The batch

- **J6 Right unit.** An index line where the gap was a missing class, a handler
  where it was a container or function shape, a shape for controllers and
  states. A handler written for what an index line solves is a major.
- **J7 Claims.** Each widget the description counts is complete: a factory, its
  own required params usable from Java, variants that pass. Params still dropped
  and callbacks not invoked are declared. Coverage numbers match the gap report.
- **J8 Proportion.** Snapshot and generated diffs are explained by the change:
  for each class in the evidence's "Blast radius", read what changed in its
  emitted code and check it against the reason the description gives.
  A builder of a widget nobody mentioned that changed is a finding.
- **J9 Deferrals.** Each deferred widget has a section in `docs/gen_structure.md`
  §4 with the specific gap, and has an issue.
- **J10 Public surface.** Nothing test-only under `src/main`; no Java name that
  collides with a JDK or Immutables class; removed signatures announced.
- **J11 Commits.** Generator, snapshots and tracked outputs travel in the same
  commit; messages say why.

## Not evidence

Native tests run in release: Dart asserts are stripped, so a variant that
violates one passes. A green `_callbackWired` means the callback was accepted,
not that it was ever called. `allow_failure` jobs can be red under a green
pipeline: the per-variant diff (H2) is the signal.
