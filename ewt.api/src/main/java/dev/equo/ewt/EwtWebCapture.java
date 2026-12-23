package dev.equo.ewt;

import dev.equo.ewt.web.EwtNode;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/**
 * Web path: build a subtree through a fresh SerializingWidgetConstructors installed as the active
 * constructors of the calling thread, and return an EwtCapture with its root node and callback
 * registry. Threads capture independently of each other. Lives outside SerializingWidgetConstructors
 * (which is generated and overwritten by the generator). No native call is made.
 */
public final class EwtWebCapture {

  private EwtWebCapture() {}

  public static EwtCapture captureSubtree(Callable<Widget> builder) throws Exception {
    return captureSubtree(builder, null);
  }

  public static EwtCapture captureSubtree(Callable<Widget> builder, Consumer<String> animSink) throws Exception {
    SerializingWidgetConstructors serializing = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(serializing)) {
      Widget rootWidget = builder.call().build();
      java.util.List<Object> nestedStates = new java.util.ArrayList<>();
      if (rootWidget instanceof SubStatefulWidget) {
        SubStatefulWidget sw = (SubStatefulWidget) rootWidget;
        // The root sub-widget is handled here directly; remove it from deferred so
        // resolveDeferred does not try to process it again without setWebWidget.
        serializing.deferredStateful.remove(sw.getId());
        Object stateObj = sw.createStateFn();
        if (stateObj instanceof SubState<?>) {
          SubState<?> state = (SubState<?>) stateObj;
          state.setWebWidget(sw);
          state.initStateFn();
          Widget built = state.buildFn(stubContext());
          EwtNode root = resolve(serializing, built, nestedStates, animSink);
          return new EwtCapture(root, serializing.callbacks(), state, nestedStates);
        }
        if (stateObj instanceof SubAnimatedState<?>) {
          SubAnimatedState<?> animState = (SubAnimatedState<?>) stateObj;
          animState.setWebWidget(sw);
          if (animSink != null) animState.setWebAnimCommandSink(animSink);
          animState.initStateFn();
          Widget built = animState.buildFn(stubContext());
          EwtNode root = resolve(serializing, built, nestedStates, animSink);
          return new EwtCapture(root, serializing.callbacks(), animState, nestedStates);
        }
      }
      if (rootWidget instanceof SubStatelessWidget) {
        SubStatelessWidget slw = (SubStatelessWidget) rootWidget;
        // Same: the root stateless sub-widget is handled here directly.
        serializing.deferredStateless.remove(slw.getId());
        Widget built = slw.buildFn(stubContext());
        EwtNode root = resolve(serializing, built, nestedStates, animSink);
        return new EwtCapture(root, serializing.callbacks(), null, nestedStates);
      }
      EwtNode root = resolve(serializing, rootWidget, nestedStates, animSink);
      return new EwtCapture(root, serializing.callbacks(), null, nestedStates);
    }
  }

  /** Re-flatten a retained SubState under a fresh serializer (new node ids + new callback ids), reusing
   *  the SAME state instance so its fields persist. Used by a region on web-mode setState. */
  public static EwtCapture rebuild(SubState<?> state) {
    SerializingWidgetConstructors serializing = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(serializing)) {
      java.util.List<Object> nestedStates = new java.util.ArrayList<>();
      Widget built = state.buildFn(stubContext());
      // No buffering sink on rebuild: the region re-registers the real sink on the fresh nested
      // states afterward (EwtWidget.rebuildNow), so their later imperative commands still route.
      EwtNode root = resolve(serializing, built, nestedStates, null);
      return new EwtCapture(root, serializing.callbacks(), state, nestedStates);
    }
  }

  /** Re-flatten a retained SubAnimatedState under a fresh serializer. Controllers are pre-registered
   *  with their original ids so nextId advances past them before SubStateless placeholder ids are
   *  assigned — preventing collisions that would create EwtNode cycles. The Dart side matches by
   *  ctrlId and reuses existing AnimationControllers without restarting animations. */
  public static EwtCapture rebuildAnimated(SubAnimatedState<?> state) {
    SerializingWidgetConstructors serializing = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(serializing)) {
      java.util.List<Object> nestedStates = new java.util.ArrayList<>();
      state.preregisterControllers(serializing);
      Widget built = state.buildFn(stubContext());
      EwtNode root = resolve(serializing, built, nestedStates, null);
      return new EwtCapture(root, serializing.callbacks(), state, nestedStates);
    }
  }

  /**
   * Builds a Duration using a temporary SerializingWidgetConstructors so the native FFM factory
   * is never called. Safe to use in web-mode callbacks, where the native factory is uninitialized.
   * Returns the total milliseconds (≥0) or -1 if not computable.
   */
  public static long buildDurationMillis(DurationI d) {
    SerializingWidgetConstructors ser = new SerializingWidgetConstructors();
    try (Factories.Scope scope = Factories.use(ser)) {
      Duration built = d.build();
      EwtNode node = ser.node(built);
      if (node == null) return -1;
      Map<String, Object> p = node.params();
      long ms = 0;
      if (p.containsKey("days"))         ms += ((Number) p.get("days")).longValue() * 86400000L;
      if (p.containsKey("hours"))        ms += ((Number) p.get("hours")).longValue() * 3600000L;
      if (p.containsKey("minutes"))      ms += ((Number) p.get("minutes")).longValue() * 60000L;
      if (p.containsKey("seconds"))      ms += ((Number) p.get("seconds")).longValue() * 1000L;
      if (p.containsKey("milliseconds")) ms += ((Number) p.get("milliseconds")).longValue();
      if (p.containsKey("microseconds")) ms += ((Number) p.get("microseconds")).longValue() / 1000L;
      return ms;
    }
  }

  /** The tree of {@code built}, once the application's widgets under it are built too. */
  private static EwtNode resolve(SerializingWidgetConstructors serializing, Widget built,
      java.util.List<Object> nestedStates, Consumer<String> animSink) {
    // Looked up first, so a widget another capture minted is deferred along with the rest.
    serializing.node(built);
    serializing.resolveDeferred(stubContext(), nestedStates, animSink);
    return serializing.rootNode(built);
  }

  /** A no-op BuildContext for web-mode builds (inherited-widget lookups are out of scope). */
  static BuildContext stubContext() {
    return new BuildContext() { public int getId() { return 0; } };
  }
}
