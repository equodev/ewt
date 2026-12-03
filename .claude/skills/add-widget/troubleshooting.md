# When a new widget fails

Symptom → cause → where it is fixed. Fix the emitter or its tables; the emitted
file is overwritten by the next run.

## Generating and compiling

| Symptom | Cause | Where |
|---|---|---|
| `*ObjSt` symbol not found | stale pregeneration cache | delete `generator/build/pregeneration_index.dart.ts`, regenerate |
| Many unrelated tracked files change | another Flutter version on PATH | CLAUDE.md Toolchain; also `rm -rf generator/build generator/.dart_tool` after a switch |
| `Unsupported N args function` | callback with more than five params | defer (§4 "Callbacks with 6+ parameters") |
| Java "method already defined" | a field named like its widget (`Offstage.offstage`) | defer with the collision |
| Every other builder disappears | a class named like an Immutables import (`Builder`) | defer |
| javac rejects a default or constant (`-_giantScalar`, `_kFoo`) | private or prefixed Dart expression emitted raw | `_inlinePrivateRefs`, `defaultXxxCode` (must return null when unresolved) |
| Dart cannot find `_Something` in `factories_gen.dart` | a private class leaked into emitted code | `docs/gen_structure.md` §3c |
| Dart rejects a shorthand default (`.foo`) | default copied without its type | default emission in `params.dart` |
| A removed widget still breaks the build | the generator never deletes | remove its `*.java` by hand |

## Rendering

| Symptom | Cause | Where |
|---|---|---|
| `Null check operator` in the getter of a required param | its type has no sample, so it is never set | `type_samples.dart` |
| `Null check operator` in `_WidgetsAppState` | non-void callbacks are left out of variants | `variants_gen.dart`, `_lambdaFor` in `type_samples.dart` |
| `Null check operator` late (Tooltip, Tab) | a "one of" constraint in an assert; asserts are stripped | constraint parsing for variants |
| `height=0.0` with an empty body (ExpansionPanelList, ListBody) | optional lists are never filled | list samples in `variants_gen.dart` |
| `height=0.0` only in `_boundary`, or in visibility widgets | zero is right | the variant's size expectation |
| `'ParentData' is not a subtype of 'XParentData'` | missing render-object ancestor | `contextual_scaffolds.dart` |
| `Null check operator` in `Material.of`, or `_TypeError` for an ancestor | the default wrap is only `MaterialApp(home:)` (`SimpleDialogOption`, buttons) | `contextual_scaffolds.dart` |
| `Spacer height=0.0` in a Row | scaffold centers the cross axis | `contextual_scaffolds.dart` (stretch) |
| `Null check operator` in `initState` (SnackBar) | mounted through an API, not as a child | per-widget mounting in the scaffolds |
| `Infinity or NaN toInt` (CupertinoSlider) | incoherent samples (min == max) | ordered pairs from the asserts in `variants_gen.dart` |
| `NumberFormatException: empty String` in `TreeSnapshot` | non-finite size: the sample fights the scaffold's axis | scaffolds |
| Failure on a String param that is an asset or URL | a generic String sample is not a valid one | `type_samples.dart` |
| Read-back differs for `debugLabel` | Flutter nulls it in release | the variant's read-back expectation |
| Read-back differs for `enabled` (CupertinoTextFormFieldRow) | the widget does not forward it | the variant's read-back expectation |
| `timed out waiting for post-frame` | flaky (#56), or the widget never settles | run it again; twice in a row is real |
| 0 tests ran | no `-DrunNativeTests=1` on the line, or no display | the command |
