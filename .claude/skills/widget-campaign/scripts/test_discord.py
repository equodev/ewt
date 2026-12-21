"""Run with: python3 .claude/skills/widget-campaign/scripts/test_discord.py"""

import email
import json
import os
import subprocess
import sys
import tempfile
import threading
import unittest
from http.server import BaseHTTPRequestHandler, HTTPServer
from pathlib import Path

SCRIPT = Path(__file__).resolve().parent / "discord.py"
TOKEN = "s3cr3t-token"


class Fake(BaseHTTPRequestHandler):
    channels, calls, fail = [], [], []

    def reply(self, status, body):
        data = json.dumps(body).encode()
        self.send_response(status)
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def handle_any(self):
        length = int(self.headers.get("Content-Length") or 0)
        body = self.rfile.read(length) if length else None
        if body and self.headers.get("Content-Type") == "application/json":
            body = json.loads(body)
        Fake.calls.append((self.command, self.path, body, self.headers.get("Authorization")))
        Fake.content_type = self.headers.get("Content-Type")
        if Fake.fail:
            return self.reply(*Fake.fail.pop(0))
        if self.path.endswith("/guilds/G/channels") and self.command == "GET":
            return self.reply(200, Fake.channels)
        if self.path.endswith("/guilds/G/roles"):
            return self.reply(200, [{"id": "r1", "name": "ewt-bots"}, {"id": "r2", "name": "ewt"}])
        if self.path.endswith("/guilds/G/channels"):
            Fake.channels.append({"id": "new", "name": body["name"], "parent_id": body["parent_id"]})
            return self.reply(201, Fake.channels[-1])
        return self.reply(200, {"id": "m"})

    do_GET = do_POST = handle_any

    def log_message(self, *args):
        pass


class Discord(unittest.TestCase):
    def setUp(self):
        Fake.channels, Fake.calls, Fake.fail = [{"id": "c7", "name": "mr-7-batch", "parent_id": "CAT"}], [], []
        self.server = HTTPServer(("127.0.0.1", 0), Fake)
        threading.Thread(target=self.server.serve_forever, daemon=True).start()
        self.addCleanup(self.server.server_close)
        self.addCleanup(self.server.shutdown)
        self.tmp = tempfile.TemporaryDirectory()
        self.addCleanup(self.tmp.cleanup)
        self.env = Path(self.tmp.name) / "discord.env"
        self.env.write_text(f"# c\nEWT_DISCORD_BOT_TOKEN={TOKEN}\nEWT_DISCORD_GUILD_ID=G\n"
                            "EWT_DISCORD_CATEGORY_ID=CAT\nEWT_DISCORD_ALERTS_CHANNEL_ID=ALERTS\n")
        self.env.chmod(0o600)

    def run_it(self, *args, stdin=None):
        return subprocess.run([sys.executable, "-B", str(SCRIPT), *args], capture_output=True, text=True, input=stdin,
                              env={**os.environ, "EWT_DISCORD_ENV": str(self.env),
                                   "EWT_DISCORD_API": f"http://127.0.0.1:{self.server.server_port}"})

    def posts(self):
        return [(p, b) for m, p, b, _ in Fake.calls if m == "POST"]

    def test_create_channel_goes_under_the_category(self):
        r = self.run_it("create-channel", "--mr", "9", "--name", "Widgets batch 01", "--topic", "t")
        self.assertEqual(r.returncode, 0, r.stderr)
        self.assertEqual(self.posts(), [("/guilds/G/channels", {"name": "mr-9-widgets-batch-01", "type": 0,
                                                                "parent_id": "CAT", "topic": "t"})])

    def test_create_channel_twice_reuses_it(self):
        self.assertEqual(self.run_it("create-channel", "--mr", "7", "--name", "x").returncode, 0)
        self.assertEqual(self.posts(), [])

    def test_post_finds_the_channel_by_mr_and_pings_nobody(self):
        r = self.run_it("post", "--mr", "7", "--text", "hola @everyone")
        self.assertEqual(r.returncode, 0, r.stderr)
        self.assertEqual(self.posts(), [("/channels/c7/messages", {"content": "hola @everyone",
                                                                   "allowed_mentions": {"parse": []}})])

    def test_a_channel_of_another_mr_with_the_same_digits_is_not_it(self):
        Fake.channels = [{"id": "c70", "name": "mr-70-batch", "parent_id": "CAT"}]
        self.assertNotEqual(self.run_it("post", "--mr", "7", "--text", "x").returncode, 0)
        self.assertEqual(self.posts(), [])

    def test_a_same_named_channel_outside_the_category_is_not_it(self):
        # The server is shared with other projects, whose MR numbers repeat ours.
        Fake.channels = [{"id": "other", "name": "mr-7-batch", "parent_id": "OTHER"}]
        self.assertNotEqual(self.run_it("post", "--mr", "7", "--text", "x").returncode, 0)
        self.assertEqual(self.posts(), [])
        self.assertEqual(self.run_it("create-channel", "--mr", "7", "--name", "batch").returncode, 0)
        self.assertEqual(self.posts()[0][1]["parent_id"], "CAT")

    def test_text_from_stdin_and_long_text_is_split(self):
        r = self.run_it("alert", "--text", "-", stdin="línea\n" * 700)
        self.assertEqual(r.returncode, 0, r.stderr)
        parts = [b["content"] for p, b in self.posts()]
        self.assertGreater(len(parts), 1)
        self.assertTrue(all(len(p) <= 2000 for p in parts))
        self.assertEqual("\n".join(parts).count("línea"), 700)

    def multipart(self, body):
        """The parts of an upload, by field name, read by the standard library's own MIME parser."""
        message = email.message_from_bytes(b"Content-Type: " + Fake.content_type.encode() + b"\r\n\r\n" + body)
        return {p.get_param("name", header="content-disposition"): p for p in message.get_payload()}

    def test_post_with_a_file_sends_one_message_with_both(self):
        video = Path(self.tmp.name) / "demo.mp4"
        video.write_bytes(b"\x00\x01--\r\nvideo\xff")
        r = self.run_it("post", "--mr", "7", "--text", "hola @everyone", "--file", str(video))
        self.assertEqual(r.returncode, 0, r.stderr)
        [(path, body)] = self.posts()
        self.assertEqual(path, "/channels/c7/messages")
        parts = self.multipart(body)
        self.assertEqual(json.loads(parts["payload_json"].get_payload(decode=True)),
                         {"content": "hola @everyone", "allowed_mentions": {"parse": []}})
        self.assertEqual(parts["files[0]"].get_filename(), "demo.mp4")
        self.assertEqual(parts["files[0]"].get_payload(decode=True), video.read_bytes())

    def test_a_long_text_carries_its_file_once(self):
        video = Path(self.tmp.name) / "demo.mp4"
        video.write_bytes(b"video")
        self.assertEqual(self.run_it("post", "--mr", "7", "--text", "x\n" * 1500, "--file", str(video)).returncode, 0)
        bodies = [b for _, b in self.posts()]
        self.assertGreater(len(bodies), 1)
        self.assertEqual([isinstance(b, bytes) for b in bodies], [True] + [False] * (len(bodies) - 1))

    def test_a_mention_pings_that_role_once_and_nobody_else(self):
        r = self.run_it("post", "--mr", "7", "--mention", "ewt", "--text", "hola @everyone\n" + "x\n" * 1500)
        self.assertEqual(r.returncode, 0, r.stderr)
        first, *rest = [b for _, b in self.posts()]
        self.assertTrue(first["content"].startswith("<@&r2> hola @everyone"))
        self.assertEqual(first["allowed_mentions"], {"parse": [], "roles": ["r2"]})
        self.assertEqual([b["allowed_mentions"] for b in rest], [{"parse": []}] * len(rest))
        self.assertTrue(rest)

    def test_an_unknown_role_posts_nothing(self):
        r = self.run_it("post", "--mr", "7", "--mention", "nope", "--text", "x")
        self.assertNotEqual(r.returncode, 0)
        self.assertIn("No role named nope", r.stderr)
        self.assertEqual(self.posts(), [])

    def test_a_missing_file_posts_nothing(self):
        r = self.run_it("post", "--mr", "7", "--text", "x", "--file", str(Path(self.tmp.name) / "no.mp4"))
        self.assertNotEqual(r.returncode, 0)
        self.assertIn("no.mp4", r.stderr)
        self.assertEqual(self.posts(), [])

    def test_alert_goes_to_the_alerts_channel(self):
        self.run_it("alert", "--text", "x")
        self.assertEqual(self.posts()[0][0], "/channels/ALERTS/messages")

    def test_a_rate_limit_is_waited_out(self):
        Fake.fail = [(429, {"retry_after": 0.01})]
        self.assertEqual(self.run_it("alert", "--text", "x").returncode, 0)
        self.assertEqual(len(self.posts()), 2)

    def test_a_failure_exits_nonzero_without_the_token(self):
        Fake.fail = [(503, {"message": "down"})] * 5
        r = self.run_it("alert", "--text", "x")
        self.assertNotEqual(r.returncode, 0)
        self.assertIn("503", r.stderr)
        self.assertNotIn(TOKEN, r.stdout + r.stderr)

    def test_the_token_travels_in_the_header_only(self):
        self.run_it("alert", "--text", "x")
        self.assertEqual(Fake.calls[0][3], f"Bot {TOKEN}")

    def test_a_readable_env_file_is_refused(self):
        self.env.chmod(0o644)
        r = self.run_it("alert", "--text", "x")
        self.assertNotEqual(r.returncode, 0)
        self.assertIn("chmod 600", r.stderr)
        self.assertEqual(Fake.calls, [])

    def test_a_missing_env_file_points_at_the_setup(self):
        self.env.unlink()
        r = self.run_it("alert", "--text", "x")
        self.assertNotEqual(r.returncode, 0)
        self.assertIn("setup.md", r.stderr)


if __name__ == "__main__":
    unittest.main()
