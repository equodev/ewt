package dev.equo.ewt;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.*;

import dev.equo.ewt.web.EwtNode;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Objects built outside the capture that serializes them. Ids are numbered per serializer, so an
 * object minted by another one (a static constant initialised before any region, a value kept in a
 * state field across rebuilds) must be serialized as its own node, not as whichever node of the
 * capture happens to share its id.
 */
class ForeignObjectCaptureTest {

  /** Builds {@code value} under a serializer of its own, as a static initializer outside any region would. */
  private static <T> T outside(java.util.function.Supplier<T> value) {
    WidgetConstructors previous = NativeObj.Base.factories;
    NativeObj.Base.factories = new SerializingWidgetConstructors();
    try {
      return value.get();
    } finally {
      NativeObj.Base.factories = previous;
    }
  }

  private static EwtNode param(EwtNode n, String key) {
    return (EwtNode) n.params().get(key);
  }

  @Test
  void aColorBuiltOutsideTheCaptureSerializesAsItself() throws Exception {
    // Minted first by its own serializer: id 1, which the capture below also hands out.
    Color outsideColor = outside(() -> Color_fromRGBO(11, 22, 33, 1.0).build());

    EwtCapture cap = EwtWebCapture.captureSubtree(() -> Container()
        .padding(EdgeInsets_all(4.0))
        .decoration(BoxDecoration().color(outsideColor))
        .child(Text("x"))
        .build());

    EwtNode color = param(param(cap.root, "decoration"), "color");
    assertNotNull(color);
    assertEquals("colorFromRGBO", color.type(), "not the capture's own node with the same id");
    Map<String, Object> p = color.params();
    assertEquals(11, p.get("r"));
    assertEquals(22, p.get("g"));
    assertEquals(33, p.get("b"));
  }

  @Test
  void anAccessorOnAnObjectBuiltOutsideReadsThatObject() throws Exception {
    Color outsideColor = outside(() -> Color_fromRGBO(200, 100, 50, 1.0).build());

    EwtCapture cap = EwtWebCapture.captureSubtree(
        () -> Container().color(Color.lerp(outsideColor, outsideColor, 0.5)).build());

    EwtNode lerp = param(cap.root, "color");
    assertEquals("colorLerp", lerp.type());
    assertEquals("colorFromRGBO", param(lerp, "x").type());
    assertEquals(200, param(lerp, "x").params().get("r"));
  }

  /** A state that keeps a value built in initState and reuses it on every build. */
  static class Kept extends SubStatefulWidget {
    @Override protected State<Kept> createState() { return new S(); }
    static class S extends SubState<Kept> {
      Color kept;
      int n = 0;
      @Override public void initState() {
        super.initState();
        kept = Color_fromRGBO(7, 8, 9, 1.0).build();
      }
      @Override public Widget build(BuildContext context) {
        return Container().color(kept).child(Text("n=" + n)).build();
      }
    }
  }

  @Test
  void aValueKeptInAStateFieldSurvivesARebuild() throws Exception {
    EwtCapture first = EwtWebCapture.captureSubtree(Kept::new);
    Kept.S state = (Kept.S) first.state;
    state.n = 3;

    // A fresh serializer numbers the rebuild from 1 again; the kept colour is the first capture's.
    EwtCapture again = EwtWebCapture.rebuild(state);

    EwtNode color = param(again.root, "color");
    assertEquals("colorFromRGBO", color.type());
    assertEquals(7, color.params().get("r"));
  }

  @Test
  void anObjectBuiltInsideTheCaptureIsUnaffected() throws Exception {
    EwtCapture cap = EwtWebCapture.captureSubtree(
        () -> Container().color(Color_fromRGBO(1, 2, 3, 1.0).build()).child(Text("y")).build());

    EwtNode color = param(cap.root, "color");
    assertEquals("colorFromRGBO", color.type());
    assertEquals(3, color.params().get("b"));
  }
}
