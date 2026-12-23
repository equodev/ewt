package dev.equo.ewt;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CallbackCaptureTest {
  @Test
  void zeroArgCallbackIsStoredUnderItsReservedId() throws Exception {
    SerializingWidgetConstructors s = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(s)) {
      boolean[] ran = {false};
      // FilledButton().onPressed(Runnable).child(Text) — onPressed is nullable-required
      // in Flutter, so it's Optional-wrapped on the Java surface (issue #44).
      var btn = EWT.FilledButton()
          .onPressed(() -> ran[0] = true)
          .child(EWT.Text("Follow"))
          .build();
      Map<Integer, Object> cbs = s.callbacks();
      assertEquals(1, cbs.size(), "exactly one zero-arg callback recorded");
      Object cb = cbs.values().iterator().next();
      assertInstanceOf(Runnable.class, cb);
      ((Runnable) cb).run();
      assertTrue(ran[0], "stored Runnable is the original onPressed");
    }
  }

  @Test
  @SuppressWarnings("unchecked")
  void valueCallbackStoresACoercingConsumer() throws Exception {
    SerializingWidgetConstructors s = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(s)) {
      Boolean[] got = {null};
      // FilledButton().onPressed(...).onHover(bool).child(Text) — onHover is Consumer<Boolean>.
      EWT.FilledButton()
          .onPressed(() -> {})
          .onHover(v -> got[0] = v)
          .child(EWT.Text("Follow"))
          .build();
      // Find the Consumer stored for onHover (the only Consumer among the callbacks).
      java.util.function.Consumer<Object> stored = null;
      for (Object cb : s.callbacks().values()) {
        if (cb instanceof java.util.function.Consumer) {
          stored = (java.util.function.Consumer<Object>) cb;
        }
      }
      assertNotNull(stored, "onHover Consumer stored");
      stored.accept(Boolean.TRUE);
      assertEquals(Boolean.TRUE, got[0], "adapter calls the original Consumer<Boolean> with the value");
    }
  }
}
