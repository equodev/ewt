"""Run with: python3 .claude/skills/review-widget-mr/scripts/test_collect_evidence.py"""

import difflib
import unittest

import collect_evidence as ce


def report(*cases, suite="ewt_native_render: [0]"):
    return {"test_suites": [{"name": suite, "test_cases": [
        {"name": n, "status": s, "system_output": o} for n, s, o in cases]}]}


class NativeDiff(unittest.TestCase):
    def diff(self, base, head):
        return ce.native_diff(ce.native_cases(report(*base)), ce.native_cases(report(*head)))

    def test_passing_to_failing_is_a_regression(self):
        d = self.diff([("A/a", "success", None)], [("A/a", "failed", "Null check operator")])
        self.assertEqual(d["regressions"], ["A/a"])
        self.assertEqual(d["timeouts"], [])

    def test_a_timeout_is_still_a_regression_and_is_marked(self):
        d = self.diff([("A/a", "success", None)], [("A/a", "failed", "timed out waiting for post-frame")])
        self.assertEqual((d["regressions"], d["timeouts"]), (["A/a"], ["A/a"]))

    def test_failing_on_both_sides_is_known(self):
        d = self.diff([("A/a", "failed", "x")], [("A/a", "error", "x")])
        self.assertEqual((d["regressions"], d["fixed"]), ([], []))

    def test_fixed_new_and_gone(self):
        d = self.diff([("A/a", "failed", "x"), ("B/b", "success", None)],
                      [("A/a", "success", None), ("C/c", "failed", "x"), ("D/d", "success", None)])
        self.assertEqual(d["fixed"], ["A/a"])
        self.assertEqual(d["gone"], ["B/b"])
        self.assertEqual(d["new"], {"C/c": "failed", "D/d": "success"})
        self.assertEqual(d["regressions"], [])

    def test_only_a_variant_that_passed_can_be_lost(self):
        d = self.diff([("A/a", "failed", "x"), ("B/b", "success", None), ("C/no variant", "skipped", None)],
                      [("B/no variant", "skipped", None), ("C/c", "success", None)])
        self.assertEqual((d["gone"], d["lost"]), (["A/a", "B/b", "C/no variant"], ["B/b"]))

    def test_a_skipped_variant_that_used_to_pass_is_a_regression(self):
        self.assertEqual(self.diff([("A/a", "success", None)], [("A/a", "skipped", None)])["regressions"], ["A/a"])

    def test_a_repeated_name_counts_each_run(self):
        ok, bad = ("t()", "success", None), ("t()", "failed", "x")
        self.assertEqual(self.diff([ok, ok], [bad, ok])["regressions"], ["t()"])
        self.assertEqual(self.diff([ok, ok], [ok, ok])["regressions"], [])

    def test_other_suites_are_ignored(self):
        self.assertEqual(ce.native_cases(report(("A/a", "failed", "x"), suite="generator_tests")), {})

    def test_a_shard_without_a_report_makes_the_pipeline_incomplete(self):
        jobs = [{"name": f"ewt_native_render: [{i}]", "status": "failed"} for i in range(4)]
        jobs.append({"name": "ewt_native_render: [9]", "status": "skipped"})
        suites = {"test_suites": [{"name": f"ewt_native_render: [{i}]"} for i in (0, 1, 3)]}
        self.assertEqual(ce.missing_native_shards(suites, jobs), ["ewt_native_render: [2]"])
        suites["test_suites"].append({"name": "ewt_native_render: [2]"})
        self.assertEqual(ce.missing_native_shards(suites, jobs), [])


class Files(unittest.TestCase):
    def test_forbidden(self):
        self.assertEqual(ce.forbidden_files([
            "generator/lib/types.dart", "docs/coverage.md", "widgets/src/factories.h", ".claude/settings.local.json",
            "ewt.api/src/main/java/dev/equo/ewt/ffm/X.java", "conf/discord.env", "ewt.api/src/main/java/dev/equo/ewt/Text.java",
        ]), ["docs/coverage.md", "widgets/src/factories.h", ".claude/settings.local.json",
             "ewt.api/src/main/java/dev/equo/ewt/ffm/X.java", "conf/discord.env"])

    def test_a_secret_is_located_without_being_printed(self):
        token = "glpat-" + "ABCDEFGHIJ0123456789"  # split so this file is not a hit itself
        found = ce.secrets(f"+++ b/a.py\n+TOKEN = '{token}'\n+x = 1\n")
        self.assertEqual(len(found), 1)
        self.assertIn("a.py", found[0])
        self.assertNotIn("ABCDEFGHIJ", found[0])


    def test_this_file_is_not_a_hit(self):
        with open(__file__) as f:
            self.assertEqual(ce.secrets("+++ b/test.py\n" + "".join("+" + l for l in f)), [])


DIFF = """diff --git a/ewt.api/src/main/java/dev/equo/ewt/Foo.java b/ewt.api/src/main/java/dev/equo/ewt/Foo.java
--- a/ewt.api/src/main/java/dev/equo/ewt/Foo.java
+++ b/ewt.api/src/main/java/dev/equo/ewt/Foo.java
-  public void forward() {
-  public int kept(int a) {
-    factories.call(this);
-  public abstract Optional<WidgetI> child();
+  public Future<NativeObj> forward() {
+    public int kept( int a ) {
+  public abstract Optional<WidgetI> child();
diff --git a/ewt.api/src/main/java/dev/equo/ewt/Gone.java b/ewt.api/src/main/java/dev/equo/ewt/Gone.java
deleted file mode 100644
--- a/ewt.api/src/main/java/dev/equo/ewt/Gone.java
+++ /dev/null
-  public static void bye() {
"""


class Signatures(unittest.TestCase):
    def test_a_changed_return_type_breaks_and_a_reformat_does_not(self):
        removed = ce.removed_signatures(DIFF)
        self.assertIn("Foo.java: public void forward()", removed)
        self.assertFalse([r for r in removed if "kept" in r or "child" in r or "factories" in r], removed)

    def test_a_deleted_class_is_listed(self):
        self.assertIn("Gone.java: public static void bye()", ce.removed_signatures(DIFF))


class NewWidgets(unittest.TestCase):
    def test_added_index_lines(self):
        diff = ("+++ b/generator/lib/generation_index.dart\n+w.Offstage? offstage;\n+m.Foo<int>? foo;\n"
                "-c.Old? old;\n+// Title skipped: collides\n-w.Moved? moved;\n+w.Moved? moved;\n")
        self.assertEqual(ce.new_classes(diff), ["Offstage", "Foo"])

    def test_a_methods_companion_is_not_a_class(self):
        diff = "+w.Size? size;\n+szm.SizeMethods? sizeMethods;\n"
        self.assertEqual(ce.new_classes(diff), ["Size"])

    def test_a_shell_has_no_factory(self):
        ewt = "  public static CardCardBuilder Card() {\n  public static X GridView_count() {\n  Title Titles(int a) {\n"
        self.assertTrue(ce.has_factory("Card", ewt))
        self.assertTrue(ce.has_factory("GridView", ewt))
        self.assertFalse(ce.has_factory("Title", ewt))


class Smells(unittest.TestCase):
    def test_only_added_generator_lines_count(self):
        diff = ("+++ b/generator/lib/types.dart\n+  if (widgetClass == 'X') {\n-  print('old');\n+  print('new');\n"
                "+  // print('in a comment')\n+++ b/generator/tool/x.dart\n+  print('tools may print');\n")
        self.assertEqual([s.split(": ", 1)[1] for s in ce.smells(diff)], ["if (widgetClass == 'X') {", "print('new');"])


class Verdict(unittest.TestCase):
    JOBS = {n: "success" for n in ce.HARD_JOBS}
    NATIVE = {"regressions": [], "timeouts": [], "fixed": [], "gone": [], "lost": [], "new": {}}

    def checks(self, jobs=None, native=NATIVE, classes=(), forbidden=(), secret=(), removed=(), description="", callbacks=None):
        return {c["id"]: c["status"] for c in ce.hard_checks(
            jobs or self.JOBS, native, list(classes), list(forbidden), list(secret), list(removed), description, callbacks)}

    def widget(self, **over):
        return {"name": "Foo", "factory": True, "widget": True, "variants": {"Foo/foo_required": "success"},
                "catalog": True, **over}

    def test_all_good(self):
        self.assertEqual(set(self.checks(classes=[self.widget()]).values()), {"pass", "n/a"})

    def test_a_missing_or_red_hard_job_fails_h1(self):
        self.assertEqual(self.checks(jobs={**self.JOBS, "generate": "failed"})["H1"], "fail")
        self.assertEqual(self.checks(jobs={k: v for k, v in self.JOBS.items() if k != "generator_tests"})["H1"], "fail")

    def test_regressions(self):
        self.assertEqual(self.checks(native={**self.NATIVE, "regressions": ["A/a"]})["H2"], "fail")
        self.assertEqual(self.checks(native={**self.NATIVE, "regressions": ["A/a"], "timeouts": ["A/a"]})["H2"], "rerun")

    def test_a_lost_variant_is_not_a_pass(self):
        self.assertEqual(self.checks(native={**self.NATIVE, "lost": ["A/a"]})["H2"], "unknown")
        self.assertEqual(self.checks(native={**self.NATIVE, "lost": ["A/a"], "regressions": ["B/b"]})["H2"], "fail")
        timeout = {**self.NATIVE, "lost": ["A/a"], "regressions": ["B/b"], "timeouts": ["B/b"]}
        self.assertEqual(self.checks(native=timeout)["H2"], "rerun")

    def test_a_widget_reported_without_variants_fails_h3(self):
        self.assertEqual(self.checks(classes=[self.widget(variants={"Foo/no variant": "skipped"})])["H3"], "fail")

    def test_no_native_results_is_not_a_pass(self):
        c = self.checks(native=None, classes=[self.widget()])
        self.assertEqual((c["H2"], c["H3"]), ("fail", "fail"))

    def test_a_new_widget_needs_passing_variants(self):
        self.assertEqual(self.checks(classes=[self.widget(variants={"Foo/a": "failed"})])["H3"], "fail")
        self.assertEqual(self.checks(classes=[self.widget(variants={})])["H3"], "fail")
        self.assertEqual(self.checks(classes=[self.widget(widget=False, variants={})])["H3"], "n/a")
        self.assertEqual(self.checks(classes=[self.widget(widget=None, variants={})])["H3"], "unknown")

    def test_a_shell_or_a_missing_catalog_entry_fails_h4(self):
        self.assertEqual(self.checks(classes=[self.widget(factory=False)])["H4"], "fail")
        self.assertEqual(self.checks(classes=[self.widget(catalog=False)])["H4"], "fail")

    def test_files_and_secrets(self):
        self.assertEqual(self.checks(forbidden=["docs/coverage.md"])["H6"], "fail")
        self.assertEqual(self.checks(secret=["a.py:1"])["H6"], "fail")

    def test_an_api_break_passes_only_when_the_description_announces_it(self):
        self.assertEqual(self.checks(removed=["Foo.java: public void x()"])["H7"], "fail")
        self.assertEqual(self.checks(removed=["Foo.java: public void x()"], description="## Breaking\n...")["H7"], "unknown")

    def test_callback_invocation_counts_only_once_it_exists(self):
        self.assertEqual(self.checks(callbacks=None)["H8"], "n/a")
        self.assertEqual(self.checks(callbacks={"Foo/foo_callbackInvoked": "success"})["H8"], "pass")
        self.assertEqual(self.checks(callbacks={"Foo/foo_callbackInvoked": "missing"})["H8"], "fail")

    def test_local_evidence_leaves_h1_pending(self):
        checks = ce.hard_checks(None, self.NATIVE, [self.widget()], [], [], [], "", None)
        self.assertEqual({c["id"]: c["status"] for c in checks}["H1"], "pending")


class LocalResults(unittest.TestCase):
    XML = """<testsuite name="dev.equo.ewt.WidgetNativeRenderTest">
      <testcase name="A/a"/>
      <testcase name="B/b"><failure message="timed out waiting for post-frame">trace</failure></testcase>
      <testcase name="C/c"><error message="boom"/></testcase>
      <testcase name="D/no variant"><skipped/></testcase>
    </testsuite>"""

    def test_statuses_use_the_names_of_the_pipeline_report(self):
        cases = ce.junit_cases(self.XML)
        self.assertEqual({n: ce.verdict(c) for n, c in cases.items()},
                         {"A/a": "success", "B/b": "failed", "C/c": "error", "D/no variant": "skipped"})
        self.assertEqual([n for n, c in cases.items() if c["timeout"]], ["B/b"])

    def test_a_variant_that_passed_in_two_shards_is_no_regression_when_it_passes_once_here(self):
        twice = ce.native_cases({"test_suites": [
            {"name": f"ewt_native_render: [{i}]", "test_cases": [{"name": "A/a", "status": "success"}]}
            for i in (0, 1)]})
        local = ce.junit_cases('<testsuite><testcase name="A/a"/></testsuite>')
        self.assertEqual(ce.native_diff(twice, local)["regressions"], ["A/a"])
        self.assertEqual(ce.native_diff(ce.one_run(twice), local)["regressions"], [])

    def test_a_local_failure_of_a_variant_that_passes_on_main_is_a_regression(self):
        main = ce.one_run(ce.native_cases(report(("B/b", "success", None))))
        self.assertEqual(ce.native_diff(main, ce.junit_cases(self.XML))["regressions"], ["B/b"])


class BlastRadius(unittest.TestCase):
    DART = ("void _setupFoo(WidgetFactories f) {\n  f.foo.foo = x;\n}\n"
            "FooObjSt fooFoo(ffi.Pointer<ffi.Int> a) {\n  final w = Foo(a: a.intOrNul());\n  return w;\n}\n"
            "int fooBarBaz(int a) {\n  return 1;\n}\n"
            "extension on WidgetBuilderFFI {\n  Widget Function(BuildContext) toWidgetBuilderFn() {\n    return x;\n  }\n}\n"
            "extension on ffi.Pointer<WidgetBuilderFFI> {\n  toFn() => value.toWidgetBuilderFn();\n}\n")
    ANCHOR = ce.GENERATED[0][2]

    def lost(self, head, base=None, anchor=None, after=False):
        """What `git diff -U0` would report between the two texts, attributed."""
        base = base or self.DART
        before, now = base.splitlines(), head.splitlines()
        removed = {n + 1 for tag, i1, i2, _, _ in difflib.SequenceMatcher(None, before, now, autojunk=False).get_opcodes()
                   if tag in ("replace", "delete") for n in range(i1, i2)}
        return ce.lost_lines(base, removed, anchor or self.ANCHOR, after)

    def test_hunk_headers_give_the_removed_base_lines(self):
        diff = "diff --git a/x b/x\n@@ -3 +3 @@\n-a\n+b\n@@ -10,2 +10,0 @@\n-c\n-d\n@@ -20,0 +19,2 @@\n+e\n+f\n"
        self.assertEqual(ce.removed_lines(diff), {3, 10, 11})

    def test_added_lines_are_not_a_change(self):
        self.assertEqual(self.lost(self.DART + "int newNew() {\n  return 2;\n}\n"), {})

    def test_a_changed_line_belongs_to_the_function_before_it(self):
        self.assertEqual(self.lost(self.DART.replace("intOrNul()", "intOr(1)")), {"fooFoo": 1})
        self.assertEqual(self.lost(self.DART.replace("int fooBarBaz(int a) {\n  return 1;\n}\n", "")), {"fooBarBaz": 2})

    def test_a_changed_callback_converter_is_seen(self):
        self.assertEqual(self.lost(self.DART.replace("return x;", "return y;")), {"WidgetBuilderFFI": 1})
        self.assertEqual(self.lost(self.DART.replace("value.toWidgetBuilderFn()", "null")), {"WidgetBuilderFFI": 1})

    def test_a_line_before_any_named_code_has_no_owner(self):
        self.assertEqual(self.lost(self.DART, base="import 'x.dart';\n" + self.DART), {None: 1})

    def test_a_struct_owns_the_lines_before_its_closing_name(self):
        header = "typedef struct {\n  int id;\n  int a;\n} FooObjSt;\ntypedef struct {\n  int id;\n} BarObjSt;\n"
        anchor = ce.GENERATED[3][2]
        self.assertEqual(self.lost(header.replace("  int a;\n", "  double a;\n"), base=header, anchor=anchor, after=True),
                         {"FooObjSt": 1})

    def test_a_java_method_owns_its_body_and_registries_are_ignored(self):
        java = ("public class X {\n  public int fooFoo(Optional<Widget> child) {\n    int id = call(child);\n"
                "    return id;\n  }\n  private MemorySegment ptrWidgetBuilderFn(Object f) {\n    return f;\n  }\n}\n")
        self.assertEqual(self.lost(java.replace("call(child)", "call(child, size)"), base=java, anchor=ce.JAVA_METHOD),
                         {"fooFoo": 1})
        self.assertEqual(self.lost(java.replace("return f;", "return null;"), base=java, anchor=ce.JAVA_METHOD),
                         {"ptrWidgetBuilderFn": 1})
        registry = "void _setupFactories(WidgetFactories f) {\n  _setupFoo(f);\n}\n"
        self.assertEqual(self.lost(registry.replace("_setupFoo(f);", "_setupBar(f);"), base=registry), {})

    def test_a_function_belongs_to_the_longest_class_it_starts_with(self):
        classes = ["Sized", "SizedBox", "Foo", "Widget"]
        self.assertEqual(ce.owner("sizedBoxFromSize", classes), "SizedBox")
        self.assertEqual(ce.owner("_createSizedBoxObjSt", classes), "SizedBox")
        self.assertEqual(ce.owner("date_pickerShowDatePicker", classes), "date_pickerShowDatePicker")
        self.assertEqual(ce.owner("WidgetBuilderFFI", classes), "WidgetBuilderFFI")

    def test_new_classes_and_monoliths_are_not_in_the_radius(self):
        lost = [("g/factories_gen.dart", "dart", {"fooFoo": 2, "barBar": 1, "WidgetBuilderFFI": 1}),
                ("w/factories_web_gen.dart", "web", {"fooFoo": 1}), ("g/typedefs.h", "c", {None: 3})]
        radius = ce.blast_radius(["a/Foo.java", "a/EWT.java"], ["a/Bar.java", "a/BarI.java"], lost, ["Foo", "Bar"])
        self.assertEqual(radius, {"Foo": ["dart: fooFoo", "java", "web: fooFoo"],
                                  "WidgetBuilderFFI": ["dart: WidgetBuilderFFI"],
                                  "typedefs.h": ["lines outside any named code"]})

    def test_a_changed_variants_file_puts_its_widget_in_the_radius(self):
        radius = ce.blast_radius(["t/variants/FooVariants.java"], ["t/variants/BarVariants.java"], [], ["Foo"])
        self.assertEqual(radius, {"Foo": ["variants"]})

    def test_h9_fails_on_a_changed_class_the_description_does_not_name(self):
        def h9(radius, description):
            checks = ce.hard_checks(Verdict.JOBS, Verdict.NATIVE, [], [], [], [], description, None, radius)
            return next((c["status"], c["evidence"]) for c in checks if c["id"] == "H9")
        self.assertEqual(h9({}, ""), ("pass", ""))
        self.assertEqual(h9({"Foo": ["java"]}, "changes `Foo` on purpose"), ("pass", ""))
        self.assertEqual(h9({"Foo": ["java"], "Bar": ["java"]}, "changes FooBar and `Bar`"), ("fail", "Foo"))


class DefaultParity(unittest.TestCase):
    BASE = "# header\n# 2 params.\nFoo(a): default 1, unset passes null\nFoo(b): default x, unset passes null\n"

    def h10(self, base, head):
        checks = ce.hard_checks(Verdict.JOBS, Verdict.NATIVE, [], [], [], [], "", None, {},
                                ce.new_default_losses(base, head))
        return next((c["status"], c["evidence"]) for c in checks if c["id"] == "H10")

    def test_no_baseline_is_not_applicable(self):
        self.assertEqual(self.h10(None, self.BASE)[0], "n/a")

    def test_a_shorter_or_equal_list_passes(self):
        self.assertEqual(self.h10(self.BASE, self.BASE), ("pass", ""))
        self.assertEqual(self.h10(self.BASE, "# header\n# 1 params.\nFoo(b): default x, unset passes null\n"), ("pass", ""))

    def test_a_new_loss_fails_and_is_named(self):
        head = self.BASE + "Bar(c): default Clip.none, unset passes null\n"
        self.assertEqual(self.h10(self.BASE, head), ("fail", "Bar(c): default Clip.none, unset passes null"))


if __name__ == "__main__":
    unittest.main()
