"""Deterministic evidence for a widget MR: hard checks, native render diff, gap report diff.

    python3 collect_evidence.py <mr-iid> --out <dir> [--baseline <pipeline-id>]
    python3 collect_evidence.py --local --out <dir> [--description <file>] [--baseline <pipeline-id>]

With an iid, the head side is the MR's pipeline. With --local it is the checked-out branch, before
any push: the diff against origin/main, the native results Gradle left and the gap report the
generator wrote. H1 stays `pending` there, since only the pipeline runs every job.

Writes evidence.json and evidence.md. Read-only: it fetches from GitLab (glab) and git.
"""

import argparse
import collections
import fnmatch
import json
import os
import re
import subprocess
import sys
import xml.etree.ElementTree as ET

HARD_JOBS = ["generate", "generator_tests", "ewt_api_tests:linux", "flutter:linux", "flutter:windows",
             "flutter:test:web"]
NATIVE_SUITE = "ewt_native_render"
JAVA = "ewt.api/src/main/java/dev/equo/ewt"
VARIANTS = "ewt.api/src/test/java/dev/equo/ewt/support/variants"
CATALOG = "ewt.api/src/test/java/dev/equo/ewt/support/WidgetBuilderCatalog.java"
INDEX = "generator/lib/generation_index.dart"
LOCAL_NATIVE = "ewt.api/build/test-results/test/TEST-dev.equo.ewt.WidgetNativeRenderTest.xml"
LOCAL_GAP = "generator/build/gap_report.json"
SNAPSHOTS = "generator/test/snapshots"
WEB_FACTORIES = "widgets_web/lib/factories_web_gen.dart"
DEFAULT_PARITY = f"{SNAPSHOTS}/default_parity.txt"
MONOLITHS = ("EWT.java", "WidgetConstructors.java", "FfmWidgetConstructors.java", "SerializingWidgetConstructors.java")
REGISTRIES = ("_setupFactories", "_setupTopFunctions")  # one line per class: they change with every addition
JAVA_METHOD = re.compile(r"^  (?! )(?:[\w<>\[\],.?@]+ )+(\w+)\(")
# (file, what names the code a line belongs to, whether that name comes after the line instead of before)
GENERATED = [
    (f"{SNAPSHOTS}/factories_gen.dart", "dart",
     re.compile(r"^(?![\s}/@])[^(=]*?\b(\w+)\(|^extension (?:\w+ )?on .*?(\w+)>* \{"), False),
    (WEB_FACTORIES, "web", re.compile(r"^  '(\w+)': "), False),
    (f"{SNAPSHOTS}/factories.h", "c", re.compile(r"^\s*} (\w+);"), True),
    (f"{SNAPSHOTS}/objects.h", "c", re.compile(r"^\s*} (\w+);"), True),
    (f"{SNAPSHOTS}/typedefs.h", "c", re.compile(r"\(\*(\w+)\)"), False),
] + [(f"{JAVA}/{name}", "java", JAVA_METHOD, False) for name in MONOLITHS]
FORBIDDEN = ["docs/coverage.md", "*.claude/settings.local.json", "*.env", "widgets/src/factories.h",
             "widgets/src/objects.h", "widgets/src/typedefs.h", "widgets/lib/factories_gen.dart",
             "widgets/lib/subwidgets.dart", "widgets/lib/widgets_bindings_generated.dart",
             "generator/lib/subwidgets.dart", f"{JAVA}/ffm/*", f"{VARIANTS}/WidgetVariantsRegistry.java"]
SECRET = re.compile(r"glpat-[\w-]{16,}|-----BEGIN [A-Z ]*PRIVATE KEY|(?i:token|secret|password)\w*\s*[=:]\s*"
                    r"['\"]?[\w.-]{32,}")
SMELL = re.compile(r"widgetClass\s*==|factoryName\s*==|(?<![\w.])print\(")
SIGNATURE = re.compile(r"^\s*((?:public|protected)\s[^=;{]*\))\s*(?:throws [^{;]+)?[{;]")
TIMEOUT = re.compile(r"timed out", re.I)


# ── pure functions ──────────────────────────────────────────────────────────

def native_cases(report):
    """{test name: {"status": Counter, "timeout": bool}}. Names repeat across shards."""
    cases = {}
    for suite in report.get("test_suites", []):
        if not suite["name"].startswith(NATIVE_SUITE):
            continue
        for test in suite["test_cases"]:
            case = cases.setdefault(test["name"], {"status": collections.Counter(), "timeout": False})
            case["status"][test["status"]] += 1
            output = test.get("system_output") or ""
            if test["status"] != "success" and TIMEOUT.search(output if isinstance(output, str) else str(output)):
                case["timeout"] = True
    return cases


def junit_cases(xml_text):
    """The cases of a Gradle result file, in the shape of native_cases."""
    cases = {}
    for test in ET.fromstring(xml_text).iter("testcase"):
        problem = next((child for child in test if child.tag in ("failure", "error", "skipped")), None)
        status = "success" if problem is None else "failed" if problem.tag == "failure" else problem.tag
        output = "" if problem is None else f"{problem.get('message') or ''} {problem.text or ''}"
        cases[test.get("name")] = {"status": collections.Counter({status: 1}),
                                   "timeout": status not in ("success", "skipped") and bool(TIMEOUT.search(output))}
    return cases


def one_run(cases):
    """Each case counted once, so a pipeline (names repeat across shards) compares with one local run."""
    return {name: {"status": collections.Counter({verdict(case): 1}), "timeout": case["timeout"]}
            for name, case in cases.items()}


def missing_native_shards(report, jobs):
    """Native jobs that ran but left no suite in the report (e.g. a runner_system_failure).

    Their variants are absent from that side of the diff, so on a baseline they would read as new."""
    suites = {suite["name"] for suite in report.get("test_suites", [])}
    return sorted(j["name"] for j in jobs if j["name"].startswith(NATIVE_SUITE)
                  and j["status"] not in ("skipped", "manual", "created") and j["name"] not in suites)


def passes(case):
    return set(case["status"]) == {"success"}


def verdict(case):
    return "success" if passes(case) else next(s for s in case["status"] if s != "success")


def native_diff(base, head):
    both = [n for n in head if n in base]
    regressions = sorted(n for n in both if head[n]["status"]["success"] < base[n]["status"]["success"])
    return {
        "regressions": regressions,
        "timeouts": [n for n in regressions if head[n]["timeout"]],
        "fixed": sorted(n for n in both if head[n]["status"]["success"] > base[n]["status"]["success"]),
        "gone": sorted(n for n in base if n not in head),
        "lost": sorted(n for n in base if n not in head and passes(base[n])),
        "new": {n: verdict(head[n]) for n in sorted(head) if n not in base},
    }


def forbidden_files(names):
    return [n for n in names if any(fnmatch.fnmatchcase(n, p) for p in FORBIDDEN)]


def added_lines(diff):
    path = None
    for line in diff.splitlines():
        if line.startswith("+++ "):
            path = line[4:].removeprefix("b/")
        elif line.startswith("+"):
            yield path, line[1:]


def secrets(diff):
    return [f"{path}: {SECRET.search(text).group(0)[:6]}…" for path, text in added_lines(diff) if SECRET.search(text)]


def smells(diff):
    return [f"{path}: {text.strip()}" for path, text in added_lines(diff)
            if path.startswith("generator/lib/") and SMELL.search(text) and not text.lstrip().startswith("//")]


def normalized(text):
    return re.sub(r"\s*([(),<>])\s*", r"\1", " ".join(text.split()))


def removed_signatures(diff):
    """Public Java signatures the diff removes and does not add back in the same file."""
    removed, added, path = collections.defaultdict(list), collections.defaultdict(set), None
    for line in diff.splitlines():
        if line.startswith("diff --git "):
            path = line.rpartition(" b/")[2]
        elif line[:1] in "+-" and not line.startswith(("+++", "---")):
            if match := SIGNATURE.match(line[1:]):
                signature = normalized(match.group(1))
                if line[0] == "-":
                    removed[path].append((signature, match.group(1).strip()))
                else:
                    added[path].add(signature)
    return [f"{os.path.basename(p)}: {original}" for p, found in removed.items()
            for signature, original in found if signature not in added[p]]


HUNK = re.compile(r"^@@ -(\d+)(?:,(\d+))? ")
CLOSING = re.compile(r"^[\s})\];,]*$")  # a blank line or a lone `}`: a diff may pair it with either neighbour


def removed_lines(diff):
    """1-based numbers of the base lines a `git diff -U0` of one file removes or changes."""
    numbers = set()
    for line in (diff or "").splitlines():
        if match := HUNK.match(line):
            first, count = int(match.group(1)), int(match.group(2) or 1)
            numbers.update(range(first, first + count))
    return numbers


def lost_lines(base, removed, anchor, after=False):
    """Who owns each base line the head no longer has: {name: count}, None for a line with no owner.

    A changed line is a removed one (plus a new one), an added line is not: this is what existed and
    is no longer there. `anchor` matches the lines that name code (a function's first line, a
    struct's closing line); a line belongs to the nearest one before it, or after it with `after`.
    Every removed line gets an owner or None, so nothing in the file is outside the comparison."""
    lines = (base or "").splitlines()
    names, name = [], None
    for line in (reversed(lines) if after else lines):
        if match := anchor.search(line):
            name = next(g for g in match.groups() if g)
        names.append(name)
    if after:
        names.reverse()
    lost = collections.Counter(names[n - 1] for n in removed if n <= len(lines) and not CLOSING.match(lines[n - 1]))
    return {name: count for name, count in lost.items() if name not in REGISTRIES}


def owner(name, classes):
    """The class a generated function belongs to (`sizedBoxFromSize` → SizedBox); the name itself if none."""
    if name.endswith("FFI"):  # a callback typedef (WidgetBuilderFFI) is shared, not Widget's
        return name
    bare = re.sub(r"^_(?:create|setup)", "", name)
    bare = bare[:1].lower() + bare[1:]
    fits = [c for c in classes if bare.startswith(c[:1].lower() + c[1:])]
    return max(fits, key=len) if fits else name


def blast_radius(changed_files, added_files, lost, classes):
    """Existing code whose emitted form changed, each with where: {class: ["java", "dart: fn", ...]}.

    `lost` is [(file, label, {owner name: lines})] from `lost_lines` over every generated file that
    holds more than one class. A name no class owns (a callback converter, a transport helper) is
    listed as itself, and lines with no owner under their file's name. The generator is
    deterministic, so code that is not here was emitted exactly as before."""
    new = {os.path.basename(f)[:-5].removesuffix("I") for f in added_files}
    radius = collections.defaultdict(list)
    for f in changed_files:
        if f.endswith("Variants.java"):
            radius[os.path.basename(f)[:-len("Variants.java")]].append("variants")
        elif os.path.basename(f) not in MONOLITHS:
            radius[os.path.basename(f)[:-5].removesuffix("I")].append("java")
    for path, label, names in lost:
        for name in names:
            if name is None:
                radius[os.path.basename(path)].append("lines outside any named code")
            else:
                radius[owner(name, classes)].append(f"{label}: {name}")
    return {c: sorted(set(where)) for c, where in sorted(radius.items()) if c not in new}


def new_default_losses(base, head):
    """Params that lose their Flutter default at the head and did not at the base; None with no base.

    Both texts are `default_parity.txt`, written by the generator: one line per emitted factory param
    that reaches Flutter as something other than its declared default when Java leaves it unset."""
    if base is None or head is None:
        return None

    def losses(text):
        return {line for line in text.splitlines() if line.strip() and not line.startswith("#")}
    return sorted(losses(head) - losses(base))


def undeclared(radius, description):
    return [c for c in radius if not re.search(rf"(?<![\w.]){re.escape(c)}(?!\w)", description or "")]


def new_classes(index_diff):
    """Classes the index gained. A `*Methods` companion (`om.OffsetMethods? offsetMethods;`) is not
    one: it adds accessors to a class that has its own line, and never has a factory."""
    def declared(sign):
        return [m.group(1) for line in index_diff.splitlines()
                if (m := re.match(rf"\{sign}\s*\w+\.(\w+)(?:<.*>)?\?\s+\w+;", line))
                and not m.group(1).endswith("Methods")]
    removed = declared("-")
    return [c for c in declared("+") if c not in removed]


def has_factory(name, ewt_java):
    return re.search(rf"public static [\w<>., ]+ {name}(?:_\w+)?\(", ewt_java) is not None


def hard_checks(jobs, native, classes, forbidden, secret, removed, description, callbacks, radius=None,
                defaults=None):
    def check(check_id, title, status, evidence=""):
        return {"id": check_id, "title": title, "status": status, "evidence": evidence}

    if jobs is None:
        h1 = ("pending", "local evidence: the pipeline runs these jobs")
    else:
        bad_jobs = [f"{n}: {jobs.get(n, 'missing')}" for n in HARD_JOBS if jobs.get(n) != "success"]
        h1 = ("fail" if bad_jobs else "pass", ", ".join(bad_jobs))
    if native is None:
        h2 = ("fail", "no native render results to compare")
    elif set(native["regressions"]) - set(native["timeouts"]):
        h2 = ("fail", ", ".join(native["regressions"]))
    elif native["regressions"]:
        h2 = ("rerun", "timeouts, retry the shard once: " + ", ".join(native["timeouts"]))
    elif native["lost"]:
        h2 = ("unknown", "passed before, not run now: " + ", ".join(native["lost"]))
    else:
        h2 = ("pass", "")

    failing = [f"{n}: {s}" for c in classes for n, s in c["variants"].items() if s != "success"]
    without = [c["name"] for c in classes if c["widget"] and not c["variants"]]
    unsure = [c["name"] for c in classes if c["widget"] is None and not c["variants"]]
    if not any(c["widget"] or c["widget"] is None for c in classes):
        h3 = ("n/a", "no new widgets")
    elif native is None or failing or without:
        h3 = ("fail", "; ".join(failing + [f"{n}: no variants ran" for n in without]) or "no native render results")
    elif unsure:
        h3 = ("unknown", "widget or value class? no variants: " + ", ".join(unsure))
    else:
        h3 = ("pass", "")

    incomplete = [f"{c['name']}: no factory" for c in classes if not c["factory"]]
    incomplete += [f"{c['name']}: not in WidgetBuilderCatalog" for c in classes if not c["catalog"]]
    announced = re.search(r"^#+\s*breaking", description or "", re.I | re.M)
    uncalled = [n for n, s in (callbacks or {}).items() if s != "success"]
    return [
        check("H1", "Hard jobs green (generate includes the drift checks)", *h1),
        check("H2", "No native render regression", *h2),
        check("H3", "Every variant of every new widget passes", *h3),
        check("H4", "Every new class has a factory and a catalog entry",
              "n/a" if not classes else "fail" if incomplete else "pass", "; ".join(incomplete)),
        check("H6", "No forbidden file, no secret", "fail" if forbidden or secret else "pass",
              ", ".join([*forbidden, *secret])),
        check("H7", "No unannounced public API removal",
              "pass" if not removed else "unknown" if announced else "fail",
              ("announced, confirm it is intended: " if announced else "") + "; ".join(removed[:20])),
        check("H8", "Callbacks of new widgets were invoked",
              "n/a" if callbacks is None else "fail" if uncalled else "pass", ", ".join(uncalled)),
        check("H9", "Every existing class whose emitted code changed is named in the description",
              "n/a" if radius is None else "fail" if undeclared(radius, description) else "pass",
              ", ".join(undeclared(radius, description or "")) if radius else ""),
        check("H10", "No param newly loses its Flutter default when left unset",
              "n/a" if defaults is None else "fail" if defaults else "pass", "; ".join(defaults or [])),
    ]


def gap_diff(base, head):
    """What the MR changed in the gap report; None when either side has no report."""
    if not base or not head:
        return None

    def keyed(report, section, key):
        return {row[key] for row in report[section]}
    return {
        "coverage": [base["summary"]["coverage"], head["summary"]["coverage"]],
        "shells_added": sorted(keyed(head, "shells", "class") - keyed(base, "shells", "class")),
        "gaps_closed": sorted(keyed(base, "gaps", "key") - keyed(head, "gaps", "key")),
        "gaps_opened": sorted(keyed(head, "gaps", "key") - keyed(base, "gaps", "key")),
    }


# ── collection ──────────────────────────────────────────────────────────────

def sh(*args, check=True):
    done = subprocess.run(args, capture_output=True, text=True)
    if check and done.returncode != 0:
        sys.exit(f"{' '.join(args[:4])}: {done.stderr.strip()[:400]}")
    return done.stdout if done.returncode == 0 else None


def api(path, check=True):
    out = sh("glab", "api", f"projects/:id/{path}", check=check)
    try:
        return json.loads(out) if out else None
    except ValueError:
        return None


def pipeline_jobs(pipeline):
    return api(f"pipelines/{pipeline}/jobs?per_page=100") or []


def job_artifact(jobs, path):
    job = next((j for j in jobs if j["name"] == "generate"), None)
    return api(f"jobs/{job['id']}/artifacts/{path}", check=False) if job else None


def find_baseline(base_sha):
    """The newest main pipeline at or before the MR's base where every native shard reported."""
    for pipeline in api("pipelines?ref=main&per_page=60") or []:
        if sh("git", "merge-base", "--is-ancestor", pipeline["sha"], base_sha, check=False) is None:
            continue
        report = api(f"pipelines/{pipeline['id']}/test_report", check=False) or {}
        if native_cases(report) and not missing_native_shards(report, pipeline_jobs(pipeline["id"])):
            return pipeline, report
    return None, {}


def widget_names(report):
    if not report:
        return None
    return {row["widget"] for section in ("candidates", "deferred", "knownIssues") for row in report[section]}


def resolve_baseline(base, baseline):
    if not baseline:
        return find_baseline(base)
    report = api(f"pipelines/{baseline}/test_report")
    missing = missing_native_shards(report, pipeline_jobs(baseline))
    if missing:
        sys.exit(f"baseline {baseline} has no report for {', '.join(missing)}; pick another --baseline.")
    return api(f"pipelines/{baseline}"), report


def collect(iid, baseline):
    mr = api(f"merge_requests/{iid}")
    head_pipeline = mr.get("head_pipeline") or {}
    if head_pipeline.get("status") not in ("success", "failed", "canceled", "skipped"):
        sys.exit(f"!{iid}: head pipeline is {head_pipeline.get('status')}; wait for it (wait_pipeline.sh).")
    if head_pipeline.get("sha") and head_pipeline["sha"] != mr["sha"]:
        sys.exit(f"!{iid}: the last pipeline ran on {head_pipeline['sha'][:8]}, the head is {mr['sha'][:8]}.")
    base, head = mr["diff_refs"]["base_sha"], mr["sha"]
    sh("git", "fetch", "-q", "origin", f"merge-requests/{iid}/head", check=False)  # old MRs lose the ref
    if sh("git", "cat-file", "-e", f"{head}^{{commit}}", check=False) is None:
        sys.exit(f"!{iid}: commit {head[:8]} is not available here.")
    base_pipeline, base_report = resolve_baseline(base, baseline)
    head_jobs = pipeline_jobs(head_pipeline["id"])
    return evidence(
        {"iid": mr["iid"], "title": mr["title"], "sha": head, "base": base, "source": mr["source_branch"],
         "target": mr["target_branch"], "pipeline": head_pipeline["id"]},
        mr["description"], base_pipeline, native_cases(base_report),
        native_cases(api(f"pipelines/{head_pipeline['id']}/test_report") or {}),
        job_artifact(head_jobs, "generator/build/gap_report.json"),
        {j["name"]: j["status"] for j in head_jobs})


def collect_local(description, baseline):
    """The checked-out branch against origin/main, with the results of the last local runs."""
    if sh("git", "status", "--porcelain", "--untracked-files=no").strip():
        sys.exit("uncommitted changes to tracked files: the evidence is for a commit, so commit them first.")
    sh("git", "fetch", "-q", "origin", "main")
    head = sh("git", "rev-parse", "HEAD").strip()
    base = sh("git", "merge-base", "origin/main", "HEAD").strip()
    if base == head:
        sys.exit("HEAD is on origin/main: nothing to review.")
    if not os.path.exists(LOCAL_NATIVE):
        sys.exit(f"no {LOCAL_NATIVE}: run WidgetNativeRenderTest without EWT_VARIANT_FILTER first.")
    # A failed compileTestJava leaves the previous results in place, and so does a rebase.
    results_at = os.path.getmtime(LOCAL_NATIVE)
    newer = [n for n in sh("git", "ls-files", "-z").split("\0")
             if n and os.path.lexists(n) and os.lstat(n).st_mtime > results_at]
    if newer:
        sys.exit(f"{len(newer)} tracked files changed after the native results were written "
                 f"({', '.join(newer[:3])}…): run the whole suite again.")
    with open(LOCAL_NATIVE, encoding="utf-8") as f:
        after = junit_cases(f.read())
    head_gap = None
    if os.path.exists(LOCAL_GAP):
        with open(LOCAL_GAP, encoding="utf-8") as f:
            head_gap = json.load(f)
    text = ""
    if description:
        with open(description, encoding="utf-8") as f:
            text = f.read()
    branch = sh("git", "branch", "--show-current").strip()
    base_pipeline, base_report = resolve_baseline(base, baseline)
    # The pipeline's native job runs other tests too (textRenders); the local file has the variants only.
    before = {n: c for n, c in one_run(native_cases(base_report)).items() if "/" in n}
    return evidence(
        {"iid": None, "title": branch, "sha": head, "base": base, "source": branch, "target": "main",
         "pipeline": None},
        text, base_pipeline, before, after, head_gap, None)


def evidence(mr, description, base_pipeline, before, after, head_gap, jobs):
    """`jobs` is None for local evidence: no pipeline ran on this commit yet."""
    base, head = mr["base"], mr["sha"]
    diff = sh("git", "diff", f"{base}...{head}")
    names = sh("git", "diff", "--name-only", f"{base}...{head}").split("\n")[:-1]
    base_jobs = pipeline_jobs(base_pipeline["id"]) if base_pipeline else []
    native = native_diff(before, after) if before and after else None
    base_gap = job_artifact(base_jobs, "generator/build/gap_report.json")

    ewt_java = sh("git", "show", f"{head}:{JAVA}/EWT.java")
    catalog = sh("git", "show", f"{head}:{CATALOG}")
    known = widget_names(base_gap)
    classes = []
    for name in new_classes(sh("git", "diff", f"{base}...{head}", "--", INDEX)):
        variants = {n: verdict(c) for n, c in after.items() if n.startswith(f"{name}/")}
        classes.append({"name": name, "factory": has_factory(name, ewt_java), "variants": variants,
                        "widget": True if variants else (name in known if known is not None else None),
                        "catalog": re.search(rf"\b{name}(?:_\w+)?\(", catalog) is not None})
    callbacks = None
    if sh("git", "grep", "-lq", "_callbackInvoked", head, "--", VARIANTS, check=False) is not None:
        callbacks = {}
        for c in classes:
            for wired in (n for n in c["variants"] if n.endswith("_callbackWired")):
                invoked = wired.replace("_callbackWired", "_callbackInvoked")
                callbacks[invoked] = c["variants"].get(invoked, "missing")

    removed = removed_signatures(sh("git", "diff", "--diff-filter=MDR", f"{base}...{head}", "--", JAVA))

    def at(sha, path):
        return sh("git", "show", f"{sha}:{path}", check=False)

    def java_files(status):
        return sh("git", "diff", "--name-only", f"--diff-filter={status}", f"{base}...{head}", "--",
                  f"{JAVA}/*.java", f"{VARIANTS}/*Variants.java").split("\n")[:-1]
    merge_base = sh("git", "merge-base", base, head).strip()
    known = [os.path.basename(f)[:-5] for f in sh("git", "ls-tree", "--name-only", head, f"{JAVA}/").split("\n")
             if f.endswith(".java") and "/ffm/" not in f]
    known = [c for c in known if not (c.endswith("I") and c[:-1] in known)]  # FooI is Foo's interface
    radius = blast_radius(
        java_files("MD"), java_files("A"),
        [(path, label, lost_lines(at(merge_base, path),
                                  removed_lines(sh("git", "diff", "-U0", merge_base, head, "--", path)),
                                  anchor, after))
         for path, label, anchor, after in GENERATED],
        known)
    forbidden, secret = forbidden_files(names), secrets(diff)
    return {
        "mr": mr,
        "baseline": {"pipeline": base_pipeline["id"], "sha": base_pipeline["sha"]} if base_pipeline else None,
        "hard_checks": hard_checks(jobs, native, classes, forbidden, secret, removed, description, callbacks,
                                   radius, new_default_losses(at(merge_base, DEFAULT_PARITY), at(head, DEFAULT_PARITY))),
        "blast_radius": radius,
        "soft_jobs": {n: s for n, s in (jobs or {}).items()
                      if n not in HARD_JOBS and s not in ("success", "manual", "skipped")},
        "native": native,
        "native_totals": {side: dict(collections.Counter(verdict(c) for c in cases.values()))
                          for side, cases in (("baseline", before), ("head", after))},
        "new_classes": classes,
        "gap_report": gap_diff(base_gap, head_gap),
        "smells": smells(diff),
        "files": {"count": len(names), "generator": [n for n in names if n.startswith("generator/lib/")],
                  "other": [n for n in names if not n.startswith((JAVA, VARIANTS, "generator/"))]},
    }


def markdown(e):
    local = e["mr"]["iid"] is None
    out = [f"# local branch {e['mr']['title']}" if local else f"# !{e['mr']['iid']} {e['mr']['title']}", "",
           f"head `{e['mr']['sha']}` · {'local runs, no pipeline' if local else 'pipeline ' + str(e['mr']['pipeline'])}"
           f" · baseline "
           f"{e['baseline']['pipeline'] if e['baseline'] else 'none found'}", "",
           "| Check | What | Status | Evidence |", "|---|---|---|---|"]
    out += [f"| {c['id']} | {c['title']} | {c['status']} | {c['evidence'].replace('|', '/')} |" for c in e["hard_checks"]]
    out += ["", f"Native render totals: {e['native_totals']}"]
    if e["native"]:
        out += [f"- {k}: {e['native'][k] or 'none'}" for k in ("regressions", "timeouts", "lost", "fixed", "gone", "new")]
    out += ["", "## New classes", ""]
    out += [f"- {c['name']}: factory {c['factory']}, catalog {c['catalog']}, variants {c['variants'] or 'none'}"
            for c in e["new_classes"]] or ["none"]
    out += ["", "## Blast radius", "",
            "Existing code whose emitted form changed: per-class Java files and variants by file, and every line",
            "that the Dart factories, web factories, C headers and Java transport classes had and no longer",
            "have, by the function, struct or converter it belonged to.", ""]
    out += [f"- {c}: {'; '.join(where[:6])}{' …' if len(where) > 6 else ''}"
            for c, where in e["blast_radius"].items()] or ["none"]
    out += ["", "## For judgement", "", f"- gap report diff: {e['gap_report'] or 'n/a (no report on one side)'}",
            f"- generator smells: {e['smells'] or 'none'}", f"- soft jobs not green: {e['soft_jobs'] or 'none'}", f"- generator files: {e['files']['generator'] or 'none'}",
            f"- other files: {e['files']['other'] or 'none'}", ""]
    return "\n".join(out)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("iid", nargs="?")
    parser.add_argument("--local", action="store_true", help="the checked-out branch, before any push")
    parser.add_argument("--description", help="with --local: the MR description draft (H7 reads it)")
    parser.add_argument("--out", required=True)
    parser.add_argument("--baseline")
    args = parser.parse_args()
    if bool(args.iid) == args.local:
        parser.error("give an MR iid or --local, not both")
    args.out = os.path.abspath(args.out)
    args.description = args.description and os.path.abspath(args.description)
    os.chdir(sh("git", "rev-parse", "--show-toplevel").strip())  # git pathspecs are relative to the cwd
    evidence = collect_local(args.description, args.baseline) if args.local else collect(args.iid, args.baseline)
    os.makedirs(args.out, exist_ok=True)
    with open(os.path.join(args.out, "evidence.json"), "w", encoding="utf-8") as f:
        json.dump(evidence, f, indent=1)
    text = markdown(evidence)
    with open(os.path.join(args.out, "evidence.md"), "w", encoding="utf-8") as f:
        f.write(text)
    print(text)


if __name__ == "__main__":
    main()
