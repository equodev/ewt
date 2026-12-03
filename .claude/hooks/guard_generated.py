"""PreToolUse guard (Edit, Write): generated files change through the generator.

Refuses paths the last generator run listed in generator/build/generated_files.txt,
plus the fixed outputs below. Without a manifest only the fixed outputs are refused.
"""

import fnmatch
import json
import os
import sys

FIXED = [
    "widgets/src/factories.h",
    "widgets/src/objects.h",
    "widgets/src/typedefs.h",
    "widgets/lib/factories_gen.dart",
    "widgets/lib/subwidgets.dart",
    "widgets/lib/widgets_bindings_generated.dart",
    "widgets_web/lib/factories_web_gen.dart",
    "generator/lib/subwidgets.dart",
    "ewt.api/src/main/java/dev/equo/ewt/ffm/*",
    "ewt.api/src/test/java/dev/equo/ewt/support/variants/*Variants.java",
    "ewt.api/src/test/java/dev/equo/ewt/support/variants/WidgetVariantsRegistry.java",
    "docs/coverage.md",
]
MANIFEST = "generator/build/generated_files.txt"


def repo_root(path):
    """The nearest ancestor with a .git entry (a file in a worktree)."""
    directory = os.path.dirname(path)
    while not os.path.exists(os.path.join(directory, ".git")):
        parent = os.path.dirname(directory)
        if parent == directory:
            return None
        directory = parent
    return directory


def is_generated(root, rel):
    if any(fnmatch.fnmatchcase(rel, pattern) for pattern in FIXED):
        return True
    try:
        with open(os.path.join(root, MANIFEST), encoding="utf-8") as manifest:
            return rel in (line.strip() for line in manifest)
    except OSError:
        return False


def main():
    try:
        event = json.load(sys.stdin)
        path = event["tool_input"]["file_path"]
        cwd = event.get("cwd") or os.getcwd()
    except (ValueError, KeyError, TypeError, AttributeError):
        return 0
    path = os.path.realpath(os.path.join(cwd, path))
    root = repo_root(path)
    if root is None:
        return 0
    rel = os.path.relpath(path, root).replace(os.sep, "/")
    if not is_generated(root, rel):
        return 0
    if rel == "docs/coverage.md":
        way_out = "CI regenerates it on main after every change to generation_index.dart."
    else:
        way_out = ("Change what emits it (generator/lib, see the modify-generator skill) "
                   "and run :generator:generator.")
    print(f"{rel} is generated: an edit here is lost on the next run. {way_out}", file=sys.stderr)
    return 2


if __name__ == "__main__":
    sys.exit(main())
