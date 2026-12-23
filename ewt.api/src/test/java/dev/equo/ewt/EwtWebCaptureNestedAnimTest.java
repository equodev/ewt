package dev.equo.ewt;

import static org.junit.jupiter.api.Assertions.*;
import static dev.equo.ewt.EWT.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Regression for ewt#67 — a {@link SubAnimatedState} that is NOT the {@code setWidget} root
 * (the common "animated widget inside a page" shape) must still have its controller commands
 * routed to the region's anim sink on the web path. Before the fix the nested state got no
 * sink, so {@code forward()} in its {@code initState} was dropped silently and the animation
 * never ran. Also covers #68 — {@code setValue(v)} must ship its value on web.
 */
class EwtWebCaptureNestedAnimTest {

  /** An animated bar: initState creates a controller and forwards it, like a progress bar. */
  static class AnimatedBar extends SubStatefulWidget {
    @Override protected State<AnimatedBar> createState() { return new S(); }
    static class S extends SubAnimatedState<AnimatedBar> {
      AnimationController ctrl;
      @Override protected void initState() {
        ctrl = animationController(Duration().milliseconds(300));
        ctrl.setValue(0.25);
        ctrl.forward();
      }
      @Override protected Widget build(BuildContext context) {
        return SizeTransition().sizeFactor(ctrl).child(Text("bar")).build();
      }
    }
  }

  private static String forceWeb() {
    String prev = System.getProperty("dev.equo.ewt.transport");
    System.setProperty("dev.equo.ewt.transport", "comm");
    return prev;
  }

  private static void restore(String prev) {
    if (prev == null) System.clearProperty("dev.equo.ewt.transport");
    else System.setProperty("dev.equo.ewt.transport", prev);
  }

  @Test
  void nestedSubAnimatedStateInitStateCommandReachesSink() throws Exception {
    String prev = forceWeb();
    List<String> sent = new ArrayList<>();
    AnimatedBar.S nested = null;
    try {
      // Root is a plain Center; the AnimatedBar is a deferred nested child, not the root.
      EwtCapture cap = EwtWebCapture.captureSubtree(
          () -> Center().child(new AnimatedBar()).build(), sent::add);
      assertEquals(1, cap.nestedStates.size(), "the nested SubAnimatedState was flattened");
      nested = (AnimatedBar.S) cap.nestedStates.get(0);
      assertTrue(
          sent.stream().anyMatch(s -> s.contains("\"action\":\"forward\"")),
          "nested initState forward() reached the anim sink; got " + sent);
    } finally {
      restore(prev);
    }
  }

  @Test
  void setValueCarriesItsValueOnWeb() throws Exception {
    String prev = forceWeb();
    List<String> sent = new ArrayList<>();
    AnimatedBar.S state = null;
    try {
      EwtCapture cap = EwtWebCapture.captureSubtree(AnimatedBar::new, sent::add);
      state = (AnimatedBar.S) cap.state;
      sent.clear(); // drop the initState forward; keep only what setValue emits
      state.ctrl.setValue(0.5);
      assertTrue(
          sent.stream().anyMatch(s -> s.contains("\"action\":\"setValue:0.5\"")),
          "setValue(0.5) shipped its value as setValue:0.5; got " + sent);
    } finally {
      restore(prev);
    }
  }

  /** A page that shows the bar only from its second build on. */
  static class LateBar extends SubStatefulWidget {
    @Override protected State<LateBar> createState() { return new S(); }
    static class S extends SubState<LateBar> {
      boolean shown;
      @Override public Widget build(BuildContext context) {
        return shown ? Center().child(new AnimatedBar()).build() : Center().build();
      }
    }
  }

  /** A page whose bar starts at the page's progress. */
  static class Progress extends SubStatefulWidget {
    @Override protected State<Progress> createState() { return new S(); }
    static class S extends SubState<Progress> {
      double progress = 0.25;
      @Override public Widget build(BuildContext context) { return Center().child(new ProgressBar(progress)).build(); }
    }
  }

  static class ProgressBar extends SubStatefulWidget {
    final double from;
    ProgressBar(double from) { this.from = from; }
    @Override protected State<ProgressBar> createState() { return new S(from); }
    static class S extends SubAnimatedState<ProgressBar> {
      final double from;
      AnimationController ctrl;
      S(double from) { this.from = from; }
      @Override protected void initState() {
        ctrl = animationController(Duration().milliseconds(300));
        ctrl.setValue(from);
        ctrl.addStatusListener(status -> {});
        ctrl.forward();
      }
      @Override protected Widget build(BuildContext context) {
        return SizeTransition().sizeFactor(ctrl).child(Text("bar")).build();
      }
    }
  }

  private static List<String> actionsOfRebuild(Progress.S page, Object region, List<Object> replaced) {
    EwtCapture again = EwtWebCapture.rebuild(page);
    List<String> sent = new ArrayList<>();
    ((SubAnimatedState<?>) again.nestedStates.get(0)).attachToWebRegion(region, sent::add, replaced);
    replaced.clear();
    replaced.addAll(again.nestedStates);
    return sent.stream().map(s -> s.replaceAll(".*\"action\":\"([^:\"]*(:[\\d.]+)?).*", "$1")).toList();
  }

  /** The client keeps the controller, so repeating setValue would take the bar back on every rebuild. */
  @Test
  void aRebuildSendsOnlyTheSetupThatChanged() throws Exception {
    String prev = forceWeb();
    try {
      Progress.S page = (Progress.S) EwtWebCapture.captureSubtree(Progress::new).state;
      Object region = new Object();
      List<Object> shown = new ArrayList<>();
      assertEquals(List.of("setValue:0.25", "addStatusListener", "forward"), actionsOfRebuild(page, region, shown));
      assertEquals(List.of("forward"), actionsOfRebuild(page, region, shown));
      assertEquals(List.of("forward"), actionsOfRebuild(page, region, shown));
      page.progress = 0.75;
      assertEquals(List.of("setValue:0.75", "forward"), actionsOfRebuild(page, region, shown));
      assertEquals(List.of("setValue:0.75", "addStatusListener", "forward"),
          actionsOfRebuild(page, new Object(), shown), "another region's client has not got them");
    } finally {
      restore(prev);
    }
  }

  /** A rebuild has no sink to give a nested state; the region sets it once the tree is captured. */
  @Test
  void anInitStateCommandOfARebuildWaitsForTheRegionsSink() throws Exception {
    String prev = forceWeb();
    try {
      LateBar.S page = (LateBar.S) EwtWebCapture.captureSubtree(LateBar::new).state;
      page.shown = true;
      EwtCapture again = EwtWebCapture.rebuild(page);
      AnimatedBar.S nested = (AnimatedBar.S) again.nestedStates.get(0);

      List<String> sent = new ArrayList<>();
      nested.setWebAnimCommandSink(sent::add);
      assertEquals(2, sent.size(), "got " + sent);
      assertTrue(sent.get(0).contains("\"action\":\"setValue:0.25\""), sent.get(0));
      assertTrue(sent.get(1).contains("\"action\":\"forward\""), sent.get(1));

      nested.setWebAnimCommandSink(null);
      nested.ctrl.reverse();
      nested.setWebAnimCommandSink(sent::add);
      assertEquals(2, sent.size(), "a detached state keeps nothing for later; got " + sent);
    } finally {
      restore(prev);
    }
  }
}
