"""Run with: python3 .claude/hooks/test_guards.py"""

import json
import os
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

HOOKS = Path(__file__).resolve().parent
SETTINGS = HOOKS.parent / "settings.json"


def run(hook, payload):
    return subprocess.run(
        [sys.executable, str(HOOKS / hook)], input=payload if isinstance(payload, str) else json.dumps(payload),
        capture_output=True, text=True)


def git(cwd, *args):
    subprocess.run(["git", "-C", str(cwd), *args], check=True, capture_output=True)


class Repo(unittest.TestCase):
    def setUp(self):
        self._tmp = tempfile.TemporaryDirectory()
        self.addCleanup(self._tmp.cleanup)
        self.root = Path(self._tmp.name).resolve() / "repo"
        self.root.mkdir()
        git(self.root, "init", "-q", "-b", "main")
        git(self.root, "-c", "user.name=t", "-c", "user.email=t@t", "commit", "-q", "--allow-empty", "-m", "x")


class GuardGenerated(Repo):
    def edit(self, path, tool="Edit"):
        return run("guard_generated.py",
                   {"tool_name": tool, "cwd": str(self.root), "tool_input": {"file_path": str(path)}})

    def manifest(self, *paths):
        f = self.root / "generator/build/generated_files.txt"
        f.parent.mkdir(parents=True, exist_ok=True)
        f.write_text("# header\n" + "".join(p + "\n" for p in paths))

    def test_a_file_in_the_manifest_is_refused_and_names_the_way_out(self):
        self.manifest("ewt.api/src/main/java/dev/equo/ewt/Text.java")
        for tool in ("Edit", "Write"):
            r = self.edit(self.root / "ewt.api/src/main/java/dev/equo/ewt/Text.java", tool)
            self.assertEqual(r.returncode, 2)
            self.assertIn("modify-generator", r.stderr)

    def test_a_hand_written_neighbour_is_allowed(self):
        self.manifest("ewt.api/src/main/java/dev/equo/ewt/Text.java")
        self.assertEqual(self.edit(self.root / "ewt.api/src/main/java/dev/equo/ewt/NativeObj.java").returncode, 0)

    def test_monolithic_files_are_refused_without_a_manifest(self):
        for p in ("widgets/src/factories.h", "widgets/lib/factories_gen.dart", "generator/lib/subwidgets.dart",
                  "ewt.api/src/main/java/dev/equo/ewt/ffm/StarterBridge.java",
                  "ewt.api/src/test/java/dev/equo/ewt/support/variants/TextVariants.java", "docs/coverage.md"):
            with self.subTest(p):
                self.assertEqual(self.edit(self.root / p).returncode, 2)

    def test_the_rest_is_allowed_without_a_manifest(self):
        for p in ("ewt.api/src/main/java/dev/equo/ewt/Text.java", "generator/lib/types.dart", "docs/gen_structure.md",
                  "ewt.api/src/test/java/dev/equo/ewt/support/variants/PropExpectation.java"):
            with self.subTest(p):
                self.assertEqual(self.edit(self.root / p).returncode, 0)

    def test_a_relative_path_resolves_against_the_session_cwd(self):
        self.assertEqual(self.edit("widgets/src/factories.h").returncode, 2)

    def test_a_worktree_is_judged_by_its_own_manifest(self):
        wt = self.root / ".claude/worktrees/wt"
        git(self.root, "worktree", "add", "-q", "-b", "feature", str(wt))
        self.manifest("ewt.api/src/main/java/dev/equo/ewt/Text.java")
        self.assertEqual(self.edit(wt / "ewt.api/src/main/java/dev/equo/ewt/Text.java").returncode, 0)
        self.assertEqual(self.edit(wt / "widgets/src/factories.h").returncode, 2)

    def test_a_file_outside_any_repo_is_allowed(self):
        self.assertEqual(self.edit(Path(self._tmp.name) / "notes/widgets/src/factories.h").returncode, 0)

    def test_junk_input_never_blocks(self):
        for payload in ("", "not json", "[]", "{}"):
            with self.subTest(payload):
                self.assertEqual(run("guard_generated.py", payload).returncode, 0)


class GuardGit(Repo):
    def bash(self, command, cwd=None):
        return run("guard_git.py", {"tool_name": "Bash", "cwd": str(cwd or self.root),
                                    "tool_input": {"command": command}})

    def blocked(self, *commands):
        for c in commands:
            with self.subTest(c):
                r = self.bash(c)
                self.assertEqual(r.returncode, 2, r.stderr)
                self.assertIn("main", r.stderr)

    def allowed(self, *commands):
        for c in commands:
            with self.subTest(c):
                r = self.bash(c)
                self.assertEqual(r.returncode, 0, r.stderr)

    def branch(self, name="feature"):
        git(self.root, "checkout", "-q", "-b", name)

    def test_on_main_commits_and_pushes_are_refused(self):
        self.blocked("git commit -m x", "git add . && git commit -m x", "git push", "git push origin HEAD",
                     "git status\ngit commit -m x", "GIT_EDITOR=true git commit --amend", "git -c a.b=c commit -m x")

    def test_on_main_everything_else_is_allowed(self):
        self.allowed("git status", "git log --grep commit", "git fetch origin main", "git checkout -b feature",
                     "echo git commit", "ls")

    def test_on_a_branch_commits_and_pushes_are_allowed(self):
        self.branch()
        self.allowed("git commit -m 'fix: main menu'", "git push -u origin feature", "git push",
                     "git push origin HEAD", "git push --force-with-lease origin feature",
                     "git push origin main-menu", "git commit -m 'never git push origin main'")

    def test_on_a_branch_a_push_that_lands_on_main_is_refused(self):
        self.branch()
        self.blocked("git push origin main", "git push origin HEAD:main", "git push origin +feature:refs/heads/main",
                     "git push origin :main", "git push --delete origin main", "git push --all origin",
                     "git push --mirror", "git fetch; git push origin HEAD:main")

    def test_a_bare_push_is_refused_when_the_branch_pushes_to_main(self):
        bare = Path(self._tmp.name) / "origin.git"
        subprocess.run(["git", "init", "-q", "--bare", str(bare)], check=True)
        git(self.root, "remote", "add", "origin", str(bare))
        git(self.root, "push", "-q", "origin", "main")
        self.branch()
        git(self.root, "branch", "-q", "--set-upstream-to=origin/main")
        git(self.root, "config", "push.default", "upstream")
        self.blocked("git push", "git push origin")
        self.allowed("git push origin feature")

    def test_the_directory_the_command_runs_in_decides_the_branch(self):
        wt = self.root / "wt"
        git(self.root, "worktree", "add", "-q", "-b", "feature", str(wt))
        self.allowed(f"git -C {wt} commit -m x", f"cd {wt} && git commit -m x", "cd wt && git commit -m x")
        self.assertEqual(self.bash(f"git -C {self.root} commit -m x", cwd=wt).returncode, 2)
        self.assertEqual(self.bash(f"cd {self.root}; git commit -m x", cwd=wt).returncode, 2)

    def test_heredoc_text_is_not_a_command(self):
        self.branch()
        self.allowed("cat > notes.md <<'EOF'\ngit push origin main\nEOF",
                     "git commit -m \"$(cat <<'EOF'\nit's \"quoted\"\ngit push origin main\nEOF\n)\"")

    def test_a_heredoc_commit_message_does_not_hide_the_commit(self):
        self.blocked("git commit -m \"$(cat <<'EOF'\nit's \"quoted\"\nEOF\n)\"")

    def test_a_command_it_cannot_parse_is_still_checked(self):
        self.blocked("git commit -m \"unbalanced")

    def test_outside_a_repo_nothing_is_blocked(self):
        self.assertEqual(self.bash("git commit -m x", cwd=self._tmp.name).returncode, 0)

    def test_junk_input_never_blocks(self):
        for payload in ("", "not json", "[]", "{}"):
            with self.subTest(payload):
                self.assertEqual(run("guard_git.py", payload).returncode, 0)


class Settings(Repo):
    def commands(self):
        hooks = json.loads(SETTINGS.read_text())["hooks"]["PreToolUse"]
        return {h["matcher"]: h["hooks"][0]["command"] for h in hooks}

    def shell(self, command, payload, project):
        return subprocess.run(["sh", "-c", command], input=json.dumps(payload), capture_output=True, text=True,
                              env={**os.environ, "CLAUDE_PROJECT_DIR": str(project)})

    def test_the_wired_commands_block(self):
        c = self.commands()
        project = HOOKS.parent.parent
        edit = {"cwd": str(self.root), "tool_input": {"file_path": str(self.root / "widgets/src/factories.h")}}
        bash = {"cwd": str(self.root), "tool_input": {"command": "git push"}}
        self.assertEqual(self.shell(c["Edit|Write"], edit, project).returncode, 2)
        self.assertEqual(self.shell(c["Bash"], bash, project).returncode, 2)

    def test_a_checkout_without_the_scripts_blocks_nothing(self):
        # python3 exits 2 on a missing script, which a hook reads as "block".
        for command in self.commands().values():
            self.assertEqual(self.shell(command, {}, self.root).returncode, 0)


if __name__ == "__main__":
    unittest.main()
