package dev.equo.ewt;

import dev.equo.ewt.web.EwtNode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SerializingWidgetConstructorsTest {

  private SerializingWidgetConstructors serializing;
  private WidgetConstructors original;

  @BeforeEach
  void installSerializing() {
    // java-11 split: WidgetConstructors is now an interface with an FFM and a comm (serializing) impl,
    // selected at runtime. Swap the active impl to the comm one for these serialization assertions.
    original = NativeObj.Base.factories;
    serializing = new SerializingWidgetConstructors();
    NativeObj.Base.factories = serializing;
  }

  @AfterEach
  void restore() {
    NativeObj.Base.factories = original;
  }

  @Test
  void recordsTextLeaf() {
    var text = EWT.Text("hola").build();
    var node = serializing.rootNode(text.getId());
    // t is the factory name; child(ren) live in params, not the children list.
    assertEquals("textText", node.type());
    assertEquals("hola", node.params().get("data"));
  }

  @Test
  void recordsSizedBoxWithTextChild() {
    var box = EWT.SizedBox().child(EWT.Text("inner")).width(30.0).build();
    var node = serializing.rootNode(box.getId());
    assertEquals("sizedBoxSizedBox", node.type());
    assertEquals(30.0, node.params().get("width"));
    EwtNode child = (EwtNode) node.params().get("child");
    assertEquals("textText", child.type());
    assertEquals("inner", child.params().get("data"));
  }

  @Test
  void mouseRegionKeepsAHandlerForEachPointerCallback() {
    var region = EWT.MouseRegion()
        .onEnter(e -> {})
        .onExit(e -> {})
        .onHover(e -> {})
        .child(EWT.SizedBox().width(10.0))
        .build();
    var node = serializing.rootNode(region.getId());
    assertEquals("mouseRegionMouseRegion", node.type());
    for (String key : new String[] {"onEnter", "onExit", "onHover"}) {
      Object id = node.params().get(key);
      assertInstanceOf(Integer.class, id, key);
      assertTrue(serializing.callbacks().containsKey(id), key + " has no handler under id " + id);
    }
  }

  @Test
  @SuppressWarnings("unchecked")
  void mouseRegionHoverHandlerReceivesTheBrowserEventFields() {
    PointerHoverEvent[] got = new PointerHoverEvent[1];
    var region = EWT.MouseRegion().onHover(e -> got[0] = e).child(EWT.SizedBox().width(10.0)).build();
    Object id = serializing.rootNode(region.getId()).params().get("onHover");
    var handler = (java.util.function.Consumer<Object>) serializing.callbacks().get(id);
    handler.accept(java.util.Map.of("position", java.util.List.of(12.5, 30), "delta", java.util.List.of(1, -2),
        "pointer", 3, "buttons", 1, "down", true, "pressure", 0.5, "distance", 0.0, "size", 0.25));
    assertEquals(12.5, got[0].position().dx());
    assertEquals(30.0, got[0].position().dy());
    assertEquals(1.0, got[0].delta().dx());
    assertEquals(-2.0, got[0].delta().dy());
    assertEquals(3, got[0].pointer());
    assertEquals(1, got[0].buttons());
    assertTrue(got[0].down());
    assertEquals(0.5, got[0].pressure());
    assertEquals(0.25, got[0].size());
  }

  @Test
  void aPointerEventPositionKeptForALaterBuildSerializesAsAnOffset() {
    Offset kept = EwtWebPointerEvents.pointerEnterEvent(
        java.util.Map.of("position", java.util.List.of(4.0, 5.0))).position();
    EwtNode node = serializing.node(kept);
    assertEquals("offsetOffset", node.type());
    assertEquals(4.0, node.params().get("dx"));
    assertEquals(5.0, node.params().get("dy"));
  }

  @Test
  void aPointerEventLeavesAnotherSessionsCaptureAlone() throws Exception {
    // Another session mid-capture: it owns the shared factories and the capture lock.
    synchronized (EwtWebCapture.class) {
      var pool = java.util.concurrent.Executors.newSingleThreadExecutor();
      try {
        Offset pos = pool.submit(() -> EwtWebPointerEvents.pointerHoverEvent(
            java.util.Map.of("position", java.util.List.of(4.0, 5.0))).position())
            .get(5, java.util.concurrent.TimeUnit.SECONDS);
        assertSame(serializing, NativeObj.Base.factories);
        assertNotSame(serializing, ((NativeObj.Base) pos).mintedBy);
        assertEquals(4.0, serializing.node(pos).params().get("dx"));
      } finally {
        pool.shutdownNow();
      }
    }
  }

  @Test
  @SuppressWarnings("unchecked")
  void everyPointerFactoryHandsItsSiteTheBrowserEventFields() {
    PointerEvent[] got = new PointerEvent[1];
    var cases = new java.util.LinkedHashMap<String, NativeObj>();
    cases.put("onExit", EWT.MouseRegion().onExit(e -> got[0] = e).build());
    cases.put("onPointerDown", EWT.Listener().onPointerDown(e -> got[0] = e).build());
    cases.put("onPointerUp", EWT.Listener().onPointerUp(e -> got[0] = e).build());
    cases.put("onPointerHover", EWT.Listener().onPointerHover(e -> got[0] = e).build());
    cases.put("onTapUpInside", EWT.TapRegion().onTapUpInside(e -> got[0] = e).build());
    cases.put("onTapOutside", EWT.TextField().onTapOutside(e -> got[0] = e).build());
    var payload = java.util.Map.of("position", java.util.List.of(7, 8.5), "buttons", 2, "down", true);
    cases.forEach((key, widget) -> {
      got[0] = null;
      Object id = serializing.rootNode(widget.getId()).params().get(key);
      ((java.util.function.Consumer<Object>) serializing.callbacks().get(id)).accept(payload);
      assertNotNull(got[0], key);
      assertEquals(7.0, got[0].position().dx(), key);
      assertEquals(8.5, got[0].position().dy(), key);
      assertEquals(2, got[0].buttons(), key);
      assertTrue(got[0].down(), key);
    });
  }

  @Test
  void anUnsetInertCallbackSendsNoCallbackId() {
    var viewer = EWT.InteractiveViewer().child(EWT.SizedBox().width(10.0)).build();
    assertFalse(serializing.rootNode(viewer.getId()).params().containsKey("onInteractionStart"));
  }

  @Test
  void mouseRegionWithoutCallbacksSendsNoCallbackIds() {
    var region = EWT.MouseRegion().child(EWT.SizedBox().width(10.0)).build();
    var node = serializing.rootNode(region.getId());
    for (String key : new String[] {"onEnter", "onExit", "onHover"}) {
      assertFalse(node.params().containsKey(key), key);
    }
  }

  @Test
  void unsetCallbacksSendNoId() {
    var detector = EWT.GestureDetector().onTap(() -> {}).child(EWT.Text("tap")).build();
    var params = serializing.rootNode(detector.getId()).params();
    assertTrue(params.containsKey("onTap"));
    assertFalse(params.containsKey("onDoubleTap"));
    assertFalse(params.containsKey("onDoubleTapDown"));
    assertFalse(params.containsKey("onTapDown"));
    assertFalse(params.containsKey("onPanUpdate"));
  }

  @Test
  void setArgCarryingCallbackSendsItsId() {
    var detector = EWT.GestureDetector().onTapDown(d -> {}).child(EWT.Text("tap")).build();
    var params = serializing.rootNode(detector.getId()).params();
    assertTrue(params.containsKey("onTapDown"));
    assertFalse(params.containsKey("onTap"));
  }
}
