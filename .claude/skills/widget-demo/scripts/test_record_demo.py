"""Run with: python3 .claude/skills/widget-demo/scripts/test_record_demo.py

The parts that need no display. The recording itself is checked by looking at its step images."""

import unittest

from record_demo import parse_steps, problems


class Steps(unittest.TestCase):
    def test_every_step_with_its_defaults(self):
        self.assertEqual(parse_steps("""
            # comments and blank lines are skipped

            move 10 20
            click 10 20      # the switch
            hold 10 20
            hold 10 20 900
            drag 10 20 30 40
            drag 10 20 30 40 700
            scroll 10 20 -3
            pan 10 20 -300
            key Escape
            wait 1.5
        """, 100, 100), [
            ("move", [10, 20]), ("click", [10, 20]), ("hold", [10, 20, 800]), ("hold", [10, 20, 900]),
            ("drag", [10, 20, 30, 40, 0]), ("drag", [10, 20, 30, 40, 700]), ("scroll", [10, 20, -3]),
            ("pan", [10, 20, -300]),
            ("key", ["Escape"]), ("wait", [1.5])])

    def refused(self, text, *mentions):
        with self.assertRaises(SystemExit) as caught:
            parse_steps(text, 100, 100)
        for mention in mentions:
            self.assertIn(mention, str(caught.exception))

    def test_a_bad_line_is_named(self):
        self.refused("wait 1\nclik 1 2", "line 2", "clik 1 2")
        self.refused("click 1", "line 1")
        self.refused("click a b", "line 1")
        self.refused("wait 1 2", "line 1")

    def test_a_point_outside_the_window_is_refused(self):
        # The pointer would stop at the edge and the video would show a click on nothing.
        self.refused("click 100 5", "outside")
        self.refused("drag 1 1 5 -1", "outside")

    def test_no_steps_is_refused(self):
        self.refused("# nothing\n", "no steps")


class Problems(unittest.TestCase):
    def test_what_a_broken_widget_prints(self):
        for line in ("Exception in thread \"main\" java.lang.ClassCastException: x",
                     "java.lang.NoSuchMethodError: x", "Bad state: unreachable",
                     "type 'Null' is not a subtype of type 'Color'", "Null check operator used on a null value",
                     "A RenderFlex overflowed by 12 pixels on the bottom.", "Another exception was thrown: x",
                     "# A fatal error has been detected by the Java Runtime Environment:"):
            self.assertEqual(problems(f"fine\n{line}\nfine"), [line])

    def test_noise_is_not_a_problem(self):
        self.assertEqual(problems(
            "dart main before runApp\n"
            "[EWT] Hot-reload server could not bind port 5006: SocketException: (OS Error: Address already in use)\n"
            "(java:1): Atk-CRITICAL **: atk_socket_embed: assertion 'plug_id != NULL' failed\n"), [])


if __name__ == "__main__":
    unittest.main()
