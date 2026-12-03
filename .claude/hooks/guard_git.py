"""PreToolUse guard (Bash): main only moves through a merge request.

Refuses `git commit` on main and any `git push` that lands on main. It reads the
command line, so it is a guard rail, not a security boundary.
"""

import json
import os
import re
import shlex
import subprocess
import sys

PROTECTED = "main"
OPERATORS = set(";&|()\n")
HEREDOC = re.compile(r"(<<-?\s*(['\"]?)(\w+)\2[^\n]*)\n.*?\n[ \t]*\3(?=\s|$)", re.S)
ASSIGNMENT = re.compile(r"^\w+=")
UNPARSED = re.compile(r"\bgit\b[^\n;&|]*?\s(commit|push)\b([^\n;&|]*)")


def git(cwd, *args):
    try:
        done = subprocess.run(["git", "-C", cwd, *args], capture_output=True, text=True, timeout=5)
    except (OSError, subprocess.SubprocessError):
        return ""
    return done.stdout.strip() if done.returncode == 0 else ""


def segments(command):
    """The simple commands of a shell line, as token lists."""
    lexer = shlex.shlex(command, posix=True, punctuation_chars=";&|()\n")
    lexer.whitespace = " \t\r"
    lexer.whitespace_split = True
    lexer.commenters = ""
    current = []
    for token in lexer:
        if token and set(token) <= OPERATORS:
            yield current
            current = []
        else:
            current.append(token)
    yield current


def lands_on_main(refspec):
    destination = refspec.lstrip("+").rpartition(":")[2]
    return destination in (PROTECTED, f"refs/heads/{PROTECTED}")


def push_lands_on_main(args, cwd):
    if any(a in ("--all", "--branches", "--mirror") for a in args):
        return True
    positional = [a for a in args if not a.startswith("-")]
    refspecs = positional[1:]
    if any(lands_on_main(r) for r in refspecs):
        return True
    branch = git(cwd, "symbolic-ref", "--short", "HEAD")
    if any(r.lstrip("+") in ("HEAD", "@") for r in refspecs):
        return branch == PROTECTED
    if refspecs:
        return False
    target = git(cwd, "rev-parse", "--abbrev-ref", "@{push}")
    return branch == PROTECTED or target.endswith(f"/{PROTECTED}")


def refusal(action, args, cwd):
    if action == "commit" and git(cwd, "symbolic-ref", "--short", "HEAD") == PROTECTED:
        return f"this commits on {PROTECTED}"
    if action == "push" and push_lands_on_main(args, cwd):
        return f"this pushes to {PROTECTED}"
    return None


def check_git(tokens, cwd):
    """`tokens` follow the word git: its global options, then the subcommand."""
    i = 0
    while i < len(tokens) and tokens[i].startswith("-"):
        if tokens[i] == "-C" and i + 1 < len(tokens):
            cwd = os.path.join(cwd, os.path.expanduser(tokens[i + 1]))
        i += 2 if tokens[i] in ("-C", "-c", "--git-dir", "--work-tree", "--namespace") else 1
    return refusal(tokens[i], tokens[i + 1:], cwd) if i < len(tokens) else None


def check(command, cwd):
    command = HEREDOC.sub(r"\1", command)
    try:
        parsed = list(segments(command))
    except ValueError:
        for match in UNPARSED.finditer(command):
            if reason := refusal(match.group(1), match.group(2).split(), cwd):
                return reason
        return None
    for tokens in parsed:
        while tokens and (ASSIGNMENT.match(tokens[0]) or tokens[0] in ("command", "time", "nohup")):
            tokens = tokens[1:]
        if not tokens:
            continue
        if tokens[0] == "cd" and len(tokens) > 1:
            cwd = os.path.join(cwd, os.path.expanduser(tokens[1]))
        elif os.path.basename(tokens[0]) == "git":
            if reason := check_git(tokens[1:], cwd):
                return reason
    return None


def main():
    try:
        event = json.load(sys.stdin)
        command = event["tool_input"]["command"]
        cwd = event.get("cwd") or os.getcwd()
        reason = check(command, cwd)
    except (ValueError, KeyError, TypeError, AttributeError):
        return 0
    if reason is None:
        return 0
    print(f"Refused: {reason}. main only moves through a merge request: work on a branch "
          f"(git switch -c <type>/<topic>), push that branch by name and open an MR.", file=sys.stderr)
    return 2


if __name__ == "__main__":
    sys.exit(main())
