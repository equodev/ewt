package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TextSelectionGestureDetector extends StatefulWidget implements TextSelectionGestureDetectorI {
  protected TextSelectionGestureDetector() {}
  TextSelectionGestureDetector(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionGestureDetector");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static TextSelectionGestureDetector textSelectionGestureDetectorTextSelectionGestureDetector(Optional<Runnable> onTapTrackStart, Optional<Runnable> onTapTrackReset, Optional<Consumer<TapDragDownDetails>> onTapDown, Optional<Consumer<ForcePressDetails>> onForcePressStart, Optional<Consumer<ForcePressDetails>> onForcePressEnd, Optional<Runnable> onSecondaryTap, Optional<Consumer<TapDownDetails>> onSecondaryTapDown, Optional<Consumer<TapDragUpDetails>> onSingleTapUp, Optional<Runnable> onSingleTapCancel, Optional<Runnable> onUserTap, Optional<Consumer<LongPressStartDetails>> onSingleLongTapStart, Optional<Consumer<LongPressMoveUpdateDetails>> onSingleLongTapMoveUpdate, Optional<Consumer<LongPressEndDetails>> onSingleLongTapEnd, Optional<Runnable> onSingleLongTapCancel, Optional<Consumer<TapDragDownDetails>> onDoubleTapDown, Optional<Consumer<TapDragDownDetails>> onTripleTapDown, Optional<Consumer<TapDragStartDetails>> onDragSelectionStart, Optional<Consumer<TapDragUpdateDetails>> onDragSelectionUpdate, Optional<Consumer<TapDragEndDetails>> onDragSelectionEnd, Optional<Boolean> onUserTapAlwaysCalled, Optional<HitTestBehavior> behavior, WidgetI child) {
    int id = factories().textSelectionGestureDetectorTextSelectionGestureDetector(onTapTrackStart,
      onTapTrackReset,
      onTapDown,
      onForcePressStart,
      onForcePressEnd,
      onSecondaryTap,
      onSecondaryTapDown,
      onSingleTapUp,
      onSingleTapCancel,
      onUserTap,
      onSingleLongTapStart,
      onSingleLongTapMoveUpdate,
      onSingleLongTapEnd,
      onSingleLongTapCancel,
      onDoubleTapDown,
      onTripleTapDown,
      onDragSelectionStart,
      onDragSelectionUpdate,
      onDragSelectionEnd,
      onUserTapAlwaysCalled,
      behavior,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionGestureDetector");
    return new TextSelectionGestureDetector(id);
  }
  public static TextSelectionGestureDetectorTextSelectionGestureDetectorBuilder textSelectionGestureDetector() {
    return TextSelectionGestureDetectorTextSelectionGestureDetectorBuilder.textSelectionGestureDetectorTextSelectionGestureDetector();
  }
  public boolean onUserTapAlwaysCalled() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("textSelectionGestureDetectorOnUserTapAlwaysCalled not supported on web");
    return factories().TextSelectionGestureDetector_readBack_onUserTapAlwaysCalled(nativeStruct);
  }
  public HitTestBehavior behavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("textSelectionGestureDetectorBehavior not supported on web");
    return factories().TextSelectionGestureDetector_readBack_behavior(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("textSelectionGestureDetectorChild not supported on web");
    return factories().TextSelectionGestureDetector_readBack_child(nativeStruct);
  }
  @Override
  public TextSelectionGestureDetector build() {
    return this;
  }
}
