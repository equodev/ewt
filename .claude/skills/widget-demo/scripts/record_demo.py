"""Records a short video of an EWT app while a list of steps drives its pointer and keyboard.

    record_demo.py --main dev.equo.gallery.WidgetBatch04Gallery --steps steps.txt --out demo.mp4

It runs from the repo's root, on Linux, inside a private headless compositor: nothing shows on the
desktop and nobody's mouse moves. The app has to be compiled already (:examples:classes).

steps.txt has one step per line; X and Y are pixels of the recorded window, # starts a comment:

    move X Y                 hover
    click X Y
    hold X Y [MS]            long press (800 ms)
    drag X Y X2 Y2 [MS]      press, wait MS (0) as LongPressDraggable needs, move, release
    scroll X Y NOTCHES       mouse wheel, positive scrolls down
    pan X Y PIXELS           two fingers on a touchpad, positive scrolls down; unlike the wheel, it
                             can pull past the end of a list
    key NAME                 an X keysym name: Escape, Tab, Return, a
    wait SECONDS

Next to the video it leaves <out>-steps/NN-<step>.png, the window after each step, once the waits that
follow it are over (and in the middle of a hold, drag or pan), and <out>.log, what the app printed; its
own noise goes to <out>.session.log. It fails when the window never appears, the
app exits, or the log has an error; the video and the images are kept to see why.
"""

import argparse
import glob
import os
import re
import shutil
import signal
import subprocess
import sys
import tempfile
import time
import traceback
import zipfile

STEPS = {  # numbers a step takes, and the values of the ones that may be left out
    "move": (2, []), "click": (2, []), "hold": (3, [800]), "drag": (5, [0]), "scroll": (3, []), "pan": (3, []),
    "wait": (1, []),
}
ERRORS = re.compile(r"[Ee]xception|EXCEPTION|\w+Error\b|Bad state|Null check|Symbol is NULL"
                    r"|type '.*' is not a subtype|overflowed by|unreachable|A fatal error has been detected")
NOISE = re.compile(r"Hot-reload server could not bind")
MAX_BYTES = 9_500_000  # Discord refuses more than 10 MB
FPS = 30
SETTLE = 0.7  # after each step, for its animation and for the viewer
PRIVATE = "EWT_DEMO_PRIVATE_SESSION"


def parse_steps(text, width, height):
    steps = []
    for number, raw in enumerate(text.splitlines(), 1):
        line = raw.split("#")[0].strip()
        if not line:
            continue
        name, *args = line.split()
        where = f"steps, line {number}: {line}"
        if name == "key" and len(args) == 1:
            steps.append((name, args))
            continue
        try:
            count, defaults = STEPS[name]
            values = [float(a) if name == "wait" else int(a) for a in args]
        except (KeyError, ValueError):
            sys.exit(f"{where}\nis not a step; see the top of {__file__}")
        if len(values) < count:
            values += defaults[len(defaults) - (count - len(values)):] if count - len(values) <= len(defaults) else []
        if len(values) != count:
            sys.exit(f"{where}\n{name} takes {count - len(defaults)} to {count} numbers")
        points = {"wait": 0, "drag": 2}.get(name, 1)
        for x, y in zip(values[:points * 2:2], values[1:points * 2:2]):
            if not (0 <= x < width and 0 <= y < height):
                sys.exit(f"{where}\n{x} {y} is outside the {width}x{height} window: scroll to it first")
        steps.append((name, values))
    if not steps:
        sys.exit("The steps file has no steps.")
    return steps


def problems(log):
    return [line for line in log.splitlines() if ERRORS.search(line) and not NOISE.search(line)]


class Compositor:
    """A headless mutter with one virtual monitor, driven through its own D-Bus interfaces."""

    CAST, REMOTE = "org.gnome.Mutter.ScreenCast", "org.gnome.Mutter.RemoteDesktop"
    DISPLAY = "ewt-demo"

    def __init__(self, width, height, log):
        from gi.repository import Gio, GLib
        self.GLib = GLib
        self.process = subprocess.Popen(
            ["mutter", "--headless", "--wayland", "--no-x11", f"--virtual-monitor={width}x{height}",
             f"--wayland-display={self.DISPLAY}"], stdout=log, stderr=subprocess.STDOUT)
        self.bus = Gio.bus_get_sync(Gio.BusType.SESSION)
        self.x, self.y = width / 2, height / 2
        deadline = time.time() + 15
        while True:
            try:
                self.session = self.call(self.REMOTE, "/org/gnome/Mutter/RemoteDesktop", self.REMOTE, "CreateSession")
                break
            except GLib.Error:
                if time.time() > deadline or self.process.poll() is not None:
                    sys.exit("mutter did not start: see the .mutter.log next to the video")
                time.sleep(0.1)
        ident = self.call(self.REMOTE, self.session, "org.freedesktop.DBus.Properties", "Get",
                          "(ss)", self.REMOTE + ".Session", "SessionId")
        cast = self.call(self.CAST, "/org/gnome/Mutter/ScreenCast", self.CAST, "CreateSession",
                         "(a{sv})", {"remote-desktop-session-id": GLib.Variant("s", ident)})
        self.stream = self.call(self.CAST, cast, self.CAST + ".Session", "RecordMonitor",
                                "(sa{sv})", "", {"cursor-mode": GLib.Variant("u", 1)})  # 1: drawn in the picture
        nodes = []
        self.bus.signal_subscribe(None, self.CAST + ".Stream", "PipeWireStreamAdded", self.stream, None, 0,
                                  lambda *event: nodes.append(event[5].unpack()[0]))
        self.remote("Start")
        while not nodes:
            if time.time() > deadline:
                sys.exit("mutter gave no PipeWire stream: is pipewire running?")
            GLib.MainContext.default().iteration(False)
            time.sleep(0.01)
        self.node = nodes[0]
        # The first key only makes mutter create its keyboard, and is lost: spend one the app never sees.
        self.key("Shift_L")

    def call(self, name, path, interface, method, signature=None, *args):
        reply = self.bus.call_sync(name, path, interface, method,
                                   self.GLib.Variant(signature, args) if signature else None, None, 0, 10000, None)
        return reply.unpack()[0] if reply.n_children() else None

    def remote(self, method, signature=None, *args):
        self.call(self.REMOTE, self.session, self.REMOTE + ".Session", method, signature, *args)

    def glide(self, x, y):
        """Moves like a hand would, so the viewer can follow it and drags are recognized."""
        fromx, fromy = self.x, self.y
        count = max(8, min(45, int(((x - fromx) ** 2 + (y - fromy) ** 2) ** 0.5 / 12)))
        for i in range(1, count + 1):
            t = i / count
            t = t * t * (3 - 2 * t)
            self.remote("NotifyPointerMotionAbsolute", "(sdd)", self.stream,
                        fromx + (x - fromx) * t, fromy + (y - fromy) * t)
            time.sleep(1 / 60)
        self.x, self.y = x, y

    def button(self, pressed):
        self.remote("NotifyPointerButton", "(ib)", 272, pressed)  # BTN_LEFT

    def key(self, name):
        from gi.repository import Gdk
        keysym = Gdk.keyval_from_name(name)
        if keysym == Gdk.KEY_VoidSymbol:
            sys.exit(f"{name} is not an X keysym name")
        for pressed in (True, False):
            self.remote("NotifyKeyboardKeysym", "(ub)", keysym, pressed)
            time.sleep(0.05)

    def run(self, name, args, mark):
        if name == "wait":
            time.sleep(args[0])
        elif name == "key":
            self.key(args[0])
        else:
            self.glide(args[0], args[1])
        if name == "click":
            self.button(True)
            time.sleep(0.08)
            self.button(False)
        elif name == "hold":
            self.button(True)
            time.sleep(args[2] / 1000)
            mark(f"{name}-held")
            self.button(False)
        elif name == "drag":
            self.button(True)
            time.sleep(max(args[4] / 1000, 0.1))
            fromx, fromy = self.x, self.y
            self.glide((fromx + args[2]) / 2, (fromy + args[3]) / 2)
            time.sleep(0.3)
            mark(f"{name}-halfway")
            self.glide(args[2], args[3])
            time.sleep(0.2)
            self.button(False)
        elif name == "scroll":
            for _ in range(abs(args[2])):
                self.remote("NotifyPointerAxisDiscrete", "(ui)", 0, 1 if args[2] > 0 else -1)
                time.sleep(0.08)
        elif name == "pan":
            fingers, lifted = 4, 5  # ClutterScrollSource finger, and the same with the finish flag
            for _ in range(40):
                self.remote("NotifyPointerAxis", "(ddu)", 0.0, args[2] / 40, fingers)
                time.sleep(1 / 60)
            mark(f"{name}-held")
            self.remote("NotifyPointerAxis", "(ddu)", 0.0, 0.0, lifted)
        time.sleep(SETTLE)


class Recorder:
    def __init__(self, node, path):
        from gi.repository import Gst
        self.Gst = Gst
        self.pipeline = Gst.parse_launch(
            f"pipewiresrc path={node} do-timestamp=true keepalive-time={1000 // FPS} ! videoconvert ! tee name=t "
            f"t. ! queue ! videorate ! video/x-raw,format=I420,framerate={FPS}/1 "
            f"! x264enc speed-preset=ultrafast pass=quant quantizer=16 ! matroskamux ! filesink location={path} "
            "t. ! queue leaky=downstream max-size-buffers=1 ! videoscale ! videoconvert "
            "! video/x-raw,format=GRAY8,width=64,height=48 ! appsink name=probe max-buffers=1 drop=true sync=false")
        self.probe = self.pipeline.get_by_name("probe")
        self.pipeline.set_state(Gst.State.PLAYING)
        self.empty = self.picture(10)
        if self.empty is None:
            sys.exit("No picture came out of PipeWire.")

    def picture(self, seconds=1):
        sample = self.probe.emit("try-pull-sample", int(seconds * self.Gst.SECOND))
        if sample is None:
            return None
        data = sample.get_buffer()
        return data.extract_dup(0, data.get_size())

    def now(self):
        """Seconds on the pipeline's clock, which is the recorded file's own timeline."""
        return (self.pipeline.get_clock().get_time() - self.pipeline.get_base_time()) / self.Gst.SECOND

    def wait_for_window(self, app, seconds):
        """Returns once the desktop is covered and the picture is still (or has moved for 4 s: an animation)."""
        deadline, shown, still, last = time.time() + seconds, None, None, self.empty
        while time.time() < deadline and app.poll() is None:
            current = self.picture()
            if current is None:
                continue
            if shown is None and difference(current, self.empty) > 12:
                shown = time.time()
            if difference(current, last) > 0.3:
                still, last = None, current
            elif still is None:
                still = time.time()
            if shown and (time.time() - shown > 4 or still and time.time() - max(still, shown) > 1):
                return True
        return False

    def stop(self):
        self.pipeline.send_event(self.Gst.Event.new_eos())
        self.pipeline.get_bus().timed_pop_filtered(
            10 * self.Gst.SECOND, self.Gst.MessageType.EOS | self.Gst.MessageType.ERROR)
        self.pipeline.set_state(self.Gst.State.NULL)


def difference(a, b):
    return sum(abs(x - y) for x, y in zip(a, b)) / len(a)


def ffmpeg(*args):
    subprocess.run(["ffmpeg", "-v", "error", "-y", *map(str, args)], check=True)


def encode(raw, start, seconds, out):
    """H.264 that Discord and browsers play inline, small enough to upload."""
    trim = ["-ss", f"{start:.2f}", "-i", raw]
    h264 = ["-c:v", "libx264", "-preset", "slow", "-pix_fmt", "yuv420p", "-movflags", "+faststart", "-an"]
    ffmpeg(*trim, *h264, "-crf", 23, out)
    if os.path.getsize(out) > MAX_BYTES:
        rate = int(MAX_BYTES * 8 / seconds * 0.9)
        ffmpeg(*trim, *h264, "-b:v", rate, "-maxrate", rate, "-bufsize", rate, out)


def java_command(main, crash_log):
    # The newest jar that carries the native app: evolve and swing jars sit in the same folder.
    jars = [j for j in sorted(glob.glob("ewt.api/build/libs/ewt.api-*.jar"), key=os.path.getmtime)
            if "native/linux-x64/lib/libapp.so" in zipfile.ZipFile(j).namelist()]
    classes = "examples/build/classes/java/main"
    if not jars or not os.path.isfile(f"{classes}/{main.replace('.', '/')}.class"):
        sys.exit(f"{main} is not compiled here: ./gradlew :examples:classes -PuseLocal=true")
    java = os.path.join(os.environ["JAVA_HOME"], "bin", "java") if os.environ.get("JAVA_HOME") else "java"
    # Without the mode, EWT takes the web path and the first accessor call throws ClassCastException.
    return [java, "-Ddev.equo.swt.mode=desktop", "--enable-native-access=ALL-UNNAMED",
            f"-XX:ErrorFile={crash_log}", "-cp",
            f"{classes}:examples/build/resources/main:{jars[-1]}", main]


def record(args):
    width, height = map(int, args.size.split("x"))
    with open(args.steps, encoding="utf-8") as f:
        steps = parse_steps(f.read(), width, height)
    stem = os.path.splitext(os.path.abspath(args.out))[0]
    command = java_command(args.main, f"{stem}.hs_err.log")
    images, log_path, raw = f"{stem}-steps", f"{stem}.log", f"{stem}.raw.mkv"
    shutil.rmtree(images, ignore_errors=True)
    os.makedirs(images)
    app = None
    failures, marks = [], []
    with open(f"{stem}.mutter.log", "w") as mutter_log, open(log_path, "w") as app_log:
        compositor = Compositor(width, height, mutter_log)
        try:
            recorder = Recorder(compositor.node, raw)
            env = {k: v for k, v in os.environ.items() if k != "DISPLAY"}  # never the user's own desktop
            env.update(WAYLAND_DISPLAY=compositor.DISPLAY, GDK_BACKEND="wayland")
            app = subprocess.Popen(command, env=env, stdout=app_log, stderr=subprocess.STDOUT)
            if recorder.wait_for_window(app, 40):
                start = recorder.now()
                marks.append((recorder.now(), "start"))
                for name, values in steps:
                    compositor.run(name, values, lambda label: marks.append((recorder.now(), label)))
                    # A wait shows how the step before it ended, so it moves that image, not adds one.
                    label = marks.pop()[1] if name == "wait" else name
                    marks.append((recorder.now(), label))
                    if app.poll() is not None:
                        break
                time.sleep(0.8)
                if app.poll() is not None:
                    failures.append(f"the app exited with {app.returncode} during `{marks[-1][1]}`")
            else:
                start = 0
                failures.append("the app exited before showing its window" if app.poll() is not None
                                else "no window in 40 s")
            end = recorder.now()
            recorder.stop()
            with open(log_path, encoding="utf-8", errors="replace") as f:
                failures += [f"log: {line.strip()[:200]}" for line in problems(f.read())[:10]]
        finally:
            # Killed, not asked: on SIGTERM the engine can crash while the JVM unloads it, which says
            # nothing about the widgets. All there was to learn from the app has been read by now.
            for process in (app, compositor.process):
                if process and process.poll() is None:
                    process.kill()
                    process.wait()
    encode(raw, start, end - start, args.out)
    for number, (at, label) in enumerate(marks):
        ffmpeg("-ss", f"{max(at - start - 0.1, 0):.2f}", "-i", args.out, "-frames:v", 1, f"{images}/{number:02}-{label}.png")
    os.remove(raw)
    print(f"{args.out}: {end - start:.0f} s, {os.path.getsize(args.out) / 1e6:.1f} MB\n{images}/: {len(marks)} images")
    if failures:
        sys.exit("FAILED\n" + "\n".join(failures))


def missing_tools():
    missing = [t for t in ("mutter", "ffmpeg", "dbus-run-session") if not shutil.which(t)]
    try:
        import gi
        gi.require_version("Gst", "1.0")
        gi.require_version("Gdk", "3.0")
        from gi.repository import Gst
        Gst.init(None)
        missing += [f"GStreamer's {e}" for e in ("pipewiresrc", "x264enc", "matroskamux") if not Gst.ElementFactory.find(e)]
    except (ImportError, ValueError) as error:
        missing.append(f"PyGObject with Gst and Gdk 3 ({error})")
    return missing


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--main", required=True, help="the gallery's class")
    parser.add_argument("--steps", required=True)
    parser.add_argument("--out", required=True, help="the .mp4 to write")
    parser.add_argument("--size", default="1280x800")
    args = parser.parse_args()
    if missing := missing_tools():
        sys.exit(f"Cannot record here, missing: {', '.join(missing)}")
    if os.environ.get(PRIVATE):
        # Only stdout reaches the terminal: stderr is full of what D-Bus and the portals say.
        try:
            return record(args)
        except SystemExit as stop:
            print(stop.code)
        except Exception:
            traceback.print_exc(file=sys.stdout)
        sys.exit(1)
    # Again, inside a session bus and a runtime directory of its own; only PipeWire is the user's.
    runtime = tempfile.mkdtemp(prefix="ewt-demo-")
    env = {**os.environ, PRIVATE: "1", "XDG_RUNTIME_DIR": runtime, "GTK_USE_PORTAL": "0", "GIO_USE_VFS": "local",
           "NO_AT_BRIDGE": "1", "PIPEWIRE_RUNTIME_DIR": os.environ.get("XDG_RUNTIME_DIR", f"/run/user/{os.getuid()}")}
    with open(f"{os.path.splitext(args.out)[0]}.session.log", "w") as noise:
        process = subprocess.Popen(["dbus-run-session", "--", sys.executable, *sys.argv], env=env, stderr=noise,
                                   start_new_session=True)
    try:
        sys.exit(process.wait(300))
    finally:
        try:
            os.killpg(process.pid, signal.SIGTERM)
        except ProcessLookupError:
            pass
        shutil.rmtree(runtime, ignore_errors=True)


if __name__ == "__main__":
    main()
