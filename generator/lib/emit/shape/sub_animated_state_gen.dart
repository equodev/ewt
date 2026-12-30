part of '../../gen.dart';

/// Emitter for `SubAnimatedState<T>` — a SubState variant that also holds
/// an AnimationController. Overrides three [SubclassGen] hooks plus two
/// WidgetGen-level hooks that specifically handle its `animationController`
/// accessor.
class SubAnimatedStateGen extends SubclassGen {
  SubAnimatedStateGen(super.types, super.dartClass);

  @override
  void emitSetStateWebPrelude() {
    ctx.javaFile
      ..writeln('    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {')
      ..writeln('      fn.run();')
      ..writeln('      EwtWebState.requestRebuild(this);')
      ..writeln('      return;')
      ..writeln('    }');
  }

  @override
  void emitStateWidgetAccessor() {
    // On the comm path EwtWebCapture hands the state its owning widget (setWebWidget) before
    // initState, exactly as for SubState, so widget() returns it; only a state outside any
    // captured region has none.
    ctx.objectsHFile.writeln('  DartObj (*widget)(void);');
    ctx.javaFile
      ..writeln('  @SuppressWarnings("unchecked")')
      ..writeln('  public T widget() {')
      ..writeln('    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {')
      ..writeln('      if (webWidget != null) return (T) webWidget;')
      ..writeln('      throw new UnsupportedOperationException("subAnimatedStateWidget: no owning widget outside a captured region");')
      ..writeln('    }')
      // java-11 split: on FFM (java22) delegate to the impl, which reads the widget from the state's
      // struct via its id->struct map.
      ..writeln('    return (T) (NativeObj) new NativeObj.Base() {{ this.id = factories().subAnimatedStateWidget(getId()); }};')
      ..writeln('  }');
  }

  @override
  void emitExtraStateJavaMembers() {
    ctx.javaFile
      ..writeln('  private SubStatefulWidget webWidget;')
      ..writeln('  void setWebWidget(SubStatefulWidget w) { this.webWidget = w; }')
      ..writeln('  private java.util.function.Consumer<String> webAnimCommandSink;')
      ..writeln('  /** Commands issued before the first sink: a rebuild runs a nested state\'s initState before the')
      ..writeln('   *  region gives that state its sink. Null once a sink was set. */')
      ..writeln('  private java.util.List<String> webCommandsBeforeSink = new java.util.ArrayList<>();')
      ..writeln('  public void setWebAnimCommandSink(java.util.function.Consumer<String> sink) {')
      ..writeln('    this.webAnimCommandSink = sink;')
      ..writeln('    if (sink == null || webCommandsBeforeSink == null) return;')
      ..writeln('    java.util.List<String> held = webCommandsBeforeSink;')
      ..writeln('    webCommandsBeforeSink = null;')
      ..writeln('    held.forEach(sink);')
      ..writeln('  }')
      ..writeln('  /** The region that shows this state, whose client alone completes its futures. A reference of its')
      ..writeln('   *  own, so that a pending future does not keep the state. */')
      ..writeln('  private final java.util.concurrent.atomic.AtomicReference<Object> webRegion = new java.util.concurrent.atomic.AtomicReference<>();')
      ..writeln('  /** Makes {@code region} the one that shows this state, and {@code sink} where its commands go. */')
      ..writeln('  public void attachToWebRegion(Object region, java.util.function.Consumer<String> sink) {')
      ..writeln('    webRegion.set(region);')
      ..writeln('    setWebAnimCommandSink(sink);')
      ..writeln('  }')
      ..writeln('  /** As above, for a state that a rebuild created in place of one of {@code replaced}. The client keeps')
      ..writeln('   *  controllers by id, so what the replaced state already set on them is not sent again: it would')
      ..writeln('   *  take a running animation back to its start. A status listener stays the replaced state\'s. */')
      ..writeln('  public void attachToWebRegion(Object region, java.util.function.Consumer<String> sink, java.util.List<?> replaced) {')
      ..writeln('    for (Object r : replaced) {')
      ..writeln('      if (r.getClass() != getClass() || ((SubAnimatedState<?>) r).webRegion.get() != region) continue;')
      ..writeln('      SubAnimatedState<?> before = (SubAnimatedState<?>) r;')
      ..writeln('      if (webCommandsBeforeSink != null) webCommandsBeforeSink.removeIf(before::alreadySetUp);')
      ..writeln('    }')
      ..writeln('    attachToWebRegion(region, sink);')
      ..writeln('  }')
      ..writeln('  /** The commands with no future that this state issued before a region showed it. */')
      ..writeln('  private final java.util.List<String> webSetupCommands = new java.util.ArrayList<>();')
      ..writeln('  private boolean alreadySetUp(String command) {')
      ..writeln('    if (webSetupCommands.contains(command)) return true;')
      ..writeln('    // Each listener has an id of its own, so the same one never repeats a command.')
      ..writeln('    for (AnimationController c : controllers)')
      ..writeln('      if (command.startsWith(webCommand(c.getId(), "addStatusListener:"))) return true;')
      ..writeln('    return false;')
      ..writeln('  }')
      ..writeln('  private static String webCommand(int ctrlId, String action) {')
      ..writeln('    return "{\\"ctrlId\\":" + ctrlId + ",\\"action\\":\\"" + action;')
      ..writeln('  }')
      ..writeln('  java.util.concurrent.CompletableFuture<Object> registerAsyncCallback(int callbackId) {')
      ..writeln('    return EwtWebState.registerAsyncCallback(callbackId, webRegion::get);')
      ..writeln('  }')
      ..writeln('  void sendAsyncAnimCommand(int ctrlId, String action, int callbackId, java.util.List<Object> args) {')
      ..writeln('    if (!sendWebCommand(EwtWebState.asyncAnimCommand(ctrlId, action, callbackId, args)))')
      ..writeln('      EwtWebState.failAsyncCallback(callbackId, new IllegalStateException("no region shows this state"));')
      ..writeln('  }')
      ..writeln('  void sendAnimCommand(int ctrlId, String action) {')
      ..writeln('    String command = webCommand(ctrlId, action) + "\\"}";')
      ..writeln('    if (webRegion.get() == null) webSetupCommands.add(command);')
      ..writeln('    sendWebCommand(command);')
      ..writeln('  }')
      ..writeln('  private boolean sendWebCommand(String command) {')
      ..writeln('    if (webAnimCommandSink != null) webAnimCommandSink.accept(command);')
      ..writeln('    else if (webCommandsBeforeSink != null) webCommandsBeforeSink.add(command);')
      ..writeln('    else {')
      ..writeln('      System.out.println("EWT web: no anim sink on state for " + command);')
      ..writeln('      return false;')
      ..writeln('    }')
      ..writeln('    return true;')
      ..writeln('  }')
      // Status-listener ids a controller registers must be reclaimed on teardown, else each full
      // setWidget re-publish (which rebuilds the state + re-runs initState) leaks a sink.
      ..writeln('  /** Status-listener ids registered by this state (web mode), reclaimed by the region on')
      ..writeln('   *  teardown so a full setWidget re-publish does not leak a sink. */')
      ..writeln('  private final java.util.List<Integer> webStatusListenerIds = new java.util.ArrayList<>();')
      ..writeln('  void trackWebStatusListener(int listenerId) { webStatusListenerIds.add(listenerId); }')
      ..writeln('  /** Drops every status-listener sink this state registered. Called from the region on teardown. */')
      ..writeln('  public void clearWebStatusListeners() {')
      ..writeln('    for (Integer id : webStatusListenerIds) EwtWebState.unregisterStatusListener(id);')
      ..writeln('    webStatusListenerIds.clear();')
      ..writeln('  }')
      // Tracked controllers so rebuildAnimated can pre-seed their ids into a
      // fresh serializer, preventing SubStateless placeholder ids from
      // colliding with live AnimationController ids (see commit 132df17).
      ..writeln('  private final java.util.List<AnimationController> controllers = new java.util.ArrayList<>();')
      ..writeln('  /** Pre-registers stub AnimationController nodes in a fresh serializer to prevent id collisions')
      ..writeln('   *  during rebuildAnimated: each controller keeps its original id so the Dart side can match/reuse. */')
      ..writeln('  void preregisterControllers(SerializingWidgetConstructors ser) {')
      ..writeln('    for (AnimationController c : controllers) ser.preregisterAnimationController(c.getId());')
      ..writeln('  }');
  }

  /// `animationController` returns a controller wired to route web commands
  /// back to this state (`ctrl.setWebOwner(this)`), rather than the generic
  /// FFM unwrap. The returned controller is also tracked so
  /// [EwtWebCapture.rebuildAnimated] can pre-register its id and avoid
  /// collisions when re-serializing this state.
  @override
  bool tryWriteCustomInstanceMethodReturn(String factory, DartType returnType) {
    if (factory != 'animationController') return false;
    ctx.javaFile
      ..writeln('    AnimationController ctrl = new AnimationController(id);')
      ..writeln('    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) ctrl.setWebOwner(this);')
      ..writeln('    controllers.add(ctrl);')
      ..writeln('    return ctrl;');
    return true;
  }

  /// The `animationController` serializer is hand-maintained in gen.dart
  /// (via ctrlId tracking); skip the auto-generated @Override to avoid a
  /// duplicate declaration.
  @override
  bool skipJavaSerializer(String factory) => factory == 'animationController';
}
