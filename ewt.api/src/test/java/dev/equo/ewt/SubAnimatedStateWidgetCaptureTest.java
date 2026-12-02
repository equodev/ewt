package dev.equo.ewt;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * On the comm path a SubAnimatedState reads its owning widget with widget(), as a SubState does:
 * the capture hands the state its widget before initState, so initState, build and a rebuild all
 * see the widget's fields. It used to throw "subAnimatedStateWidget not supported on web".
 */
class SubAnimatedStateWidgetCaptureTest {

  static class Titled extends SubStatefulWidget {
    final String title;
    Titled(String title) { this.title = title; }
    @Override protected State<Titled> createState() { return new S(); }

    static class S extends SubAnimatedState<Titled> {
      String seenInInitState;
      int n;
      @Override public void initState() {
        super.initState();
        seenInInitState = widget().title;
      }
      @Override public Widget build(BuildContext context) {
        return Center().child(Text(widget().title + ":" + n)).build();
      }
    }
  }

  @Test
  void initStateAndBuildReadTheOwningWidget() throws Exception {
    EwtCapture cap = EwtWebCapture.captureSubtree(() -> new Titled("Inspector"));
    Titled.S state = (Titled.S) cap.state;
    assertEquals("Inspector", state.seenInInitState);
    assertTrue(dev.equo.ewt.web.EwtNodeJson.encode(cap.root).contains("Inspector:0"));
  }

  @Test
  void aRebuildStillReadsTheOwningWidget() throws Exception {
    EwtCapture first = EwtWebCapture.captureSubtree(() -> new Titled("Inspector"));
    Titled.S state = (Titled.S) first.state;
    state.n = 3;
    EwtCapture again = EwtWebCapture.rebuildAnimated(state);
    assertTrue(dev.equo.ewt.web.EwtNodeJson.encode(again.root).contains("Inspector:3"));
  }
}
