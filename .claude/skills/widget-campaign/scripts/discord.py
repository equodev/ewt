"""Discord for the widget campaign: one channel per MR, plus an alerts channel.

    discord.py create-channel --mr 151 --name "widgets batch 01" [--topic ...]
    discord.py post  --mr 151 --text "..." [--file demo.mp4] [--mention ewt]     (--text - reads stdin)
    discord.py alert --text "..."

Credentials come from ~/.config/ewt-campaign/discord.env (see setup.md), never from argv.
"""

import argparse
import json
import os
import re
import sys
import time
import urllib.error
import urllib.request
import uuid

ENV = os.environ.get("EWT_DISCORD_ENV") or os.path.expanduser("~/.config/ewt-campaign/discord.env")
API = os.environ.get("EWT_DISCORD_API") or "https://discord.com/api/v10"
KEYS = ["EWT_DISCORD_BOT_TOKEN", "EWT_DISCORD_GUILD_ID", "EWT_DISCORD_CATEGORY_ID", "EWT_DISCORD_ALERTS_CHANNEL_ID"]
LIMIT = 2000
ATTEMPTS = 3


def load_config():
    try:
        mode = os.stat(ENV).st_mode
        with open(ENV, encoding="utf-8") as f:
            lines = f.read().splitlines()
    except OSError:
        sys.exit(f"{ENV} not found: follow setup.md in the widget-campaign skill.")
    if os.name == "posix" and mode & 0o077:
        sys.exit(f"{ENV} is readable by others: chmod 600 {ENV}")
    config = dict(line.strip().split("=", 1) for line in lines if "=" in line and not line.lstrip().startswith("#"))
    if missing := [k for k in KEYS if not config.get(k)]:
        sys.exit(f"{ENV} lacks {', '.join(missing)}: see setup.md.")
    return config


def multipart(body, name, data):
    """Discord's upload form: the message as `payload_json`, the file as `files[0]`."""
    boundary = uuid.uuid4().hex
    head = (f'--{boundary}\r\nContent-Disposition: form-data; name="payload_json"\r\n'
            f"Content-Type: application/json\r\n\r\n{json.dumps(body)}\r\n"
            f'--{boundary}\r\nContent-Disposition: form-data; name="files[0]"; filename="{name}"\r\n'
            "Content-Type: application/octet-stream\r\n\r\n")
    return head.encode() + data + f"\r\n--{boundary}--\r\n".encode(), f"multipart/form-data; boundary={boundary}"


def call(config, method, path, body=None, file=None):
    data, content_type = None if body is None else json.dumps(body).encode(), "application/json"
    if file:
        data, content_type = multipart(body, *file)
    for attempt in range(1, ATTEMPTS + 1):
        request = urllib.request.Request(
            API + path, method=method, data=data,
            headers={"Authorization": f"Bot {config['EWT_DISCORD_BOT_TOKEN']}", "Content-Type": content_type,
                     "User-Agent": "DiscordBot (widget-campaign, 1)"})
        try:
            with urllib.request.urlopen(request, timeout=120 if file else 20) as response:
                return json.load(response)
        except urllib.error.HTTPError as error:
            detail = error.read().decode(errors="replace")
            if error.code == 429 and attempt < ATTEMPTS:
                try:
                    wait = float(json.loads(detail)["retry_after"])
                except (ValueError, KeyError, TypeError):
                    wait = 5.0
                time.sleep(min(wait, 60))
                continue
            sys.exit(f"Discord {method} {path}: {error.code} {detail[:200]}")
        except urllib.error.URLError as error:
            sys.exit(f"Discord {method} {path}: {error.reason}")


def find_channel(config, mr):
    """The MR's channel, looked up only in the campaign's category: the server is shared with
    other projects, whose MR numbers repeat ours."""
    channels = call(config, "GET", f"/guilds/{config['EWT_DISCORD_GUILD_ID']}/channels")
    return next((c for c in channels if c["name"].startswith(f"mr-{mr}-")
                 and c.get("parent_id") == config["EWT_DISCORD_CATEGORY_ID"]), None)


def split(text):
    part = ""
    for line in text.splitlines() or [""]:
        while len(line) > LIMIT:
            if part:
                yield part
                part = ""
            yield line[:LIMIT]
            line = line[LIMIT:]
        if part and len(part) + 1 + len(line) > LIMIT:
            yield part
            part = line
        else:
            part = f"{part}\n{line}" if part else line
    if part:
        yield part


def find_role(config, name):
    roles = call(config, "GET", f"/guilds/{config['EWT_DISCORD_GUILD_ID']}/roles")
    return next((r["id"] for r in roles if r["name"] == name), None)


def send(config, channel, text, file=None, role=None):
    """Pings nobody, whatever the text says, except `role`: at the start of the first message."""
    for part in split(f"<@&{role}> {text}" if role else text):
        mentions = {"parse": [], "roles": [role]} if role else {"parse": []}
        call(config, "POST", f"/channels/{channel}/messages", {"content": part, "allowed_mentions": mentions}, file)
        file = role = None


def main():
    parser = argparse.ArgumentParser()
    commands = parser.add_subparsers(dest="command", required=True)
    create = commands.add_parser("create-channel")
    create.add_argument("--mr", required=True)
    create.add_argument("--name", required=True)
    create.add_argument("--topic", default="")
    post = commands.add_parser("post")
    post.add_argument("--mr", required=True)
    post.add_argument("--text", required=True)
    post.add_argument("--file", help="attached to the message (10 MB is the server's limit)")
    post.add_argument("--mention", metavar="ROLE", help="ping this role, by name")
    commands.add_parser("alert").add_argument("--text", required=True)
    args = parser.parse_args()
    config = load_config()

    if args.command == "create-channel":
        channel = find_channel(config, args.mr)
        if channel is None:
            slug = re.sub(r"[^a-z0-9]+", "-", args.name.lower()).strip("-")
            channel = call(config, "POST", f"/guilds/{config['EWT_DISCORD_GUILD_ID']}/channels",
                           {"name": f"mr-{args.mr}-{slug}"[:100], "type": 0,
                            "parent_id": config["EWT_DISCORD_CATEGORY_ID"], "topic": args.topic[:1024]})
        print(channel["name"])
        return
    text = sys.stdin.read() if args.text == "-" else args.text
    file = None
    if getattr(args, "file", None):
        try:
            with open(args.file, "rb") as f:
                file = os.path.basename(args.file), f.read()
        except OSError as error:
            sys.exit(f"{args.file}: {error.strerror}")
    if args.command == "alert":
        send(config, config["EWT_DISCORD_ALERTS_CHANNEL_ID"], text)
        return
    channel = find_channel(config, args.mr)
    if channel is None:
        sys.exit(f"No channel named mr-{args.mr}-…: run create-channel first.")
    role = args.mention and find_role(config, args.mention)
    if args.mention and not role:
        sys.exit(f"No role named {args.mention} in the server.")
    send(config, channel["id"], text, file, role)


if __name__ == "__main__":
    main()
