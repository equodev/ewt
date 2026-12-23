package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class LongPressDraggable<T> extends Draggable<T> implements LongPressDraggableI {
  protected LongPressDraggable() {}
  LongPressDraggable(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget LongPressDraggable");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static <T extends NativeObj> LongPressDraggable<T> longPressDraggableLongPressDraggable(@Builder.Parameter WidgetI child, @Builder.Parameter WidgetI feedback, Optional<NativeObj> data, Optional<Axis> axis, Optional<WidgetI> childWhenDragging, Optional<OffsetI> feedbackOffset, Optional<TriFunction<Draggable, BuildContext, Offset, Offset>> dragAnchorStrategy, OptionalInt maxSimultaneousDrags, Optional<Runnable> onDragStarted, Optional<Consumer<DragUpdateDetails>> onDragUpdate, Optional<BiConsumer<Velocity, Offset>> onDraggableCanceled, Optional<Consumer<DraggableDetails>> onDragEnd, Optional<Runnable> onDragCompleted, Optional<Boolean> hapticFeedbackOnStart, Optional<Boolean> ignoringFeedbackSemantics, Optional<Boolean> ignoringFeedbackPointer, Optional<DurationI> delay, Optional<Function<Integer, Boolean>> allowedButtonsFilter, Optional<HitTestBehavior> hitTestBehavior, Optional<Boolean> rootOverlay) {
    int id = factories().longPressDraggableLongPressDraggable(child.build(),
      feedback.build(),
      data,
      axis,
      childWhenDragging.map(WidgetI::build),
      feedbackOffset.map(OffsetI::build),
      dragAnchorStrategy,
      maxSimultaneousDrags,
      onDragStarted,
      onDragUpdate,
      onDraggableCanceled,
      onDragEnd,
      onDragCompleted,
      hapticFeedbackOnStart,
      ignoringFeedbackSemantics,
      ignoringFeedbackPointer,
      delay.map(DurationI::build),
      allowedButtonsFilter,
      hitTestBehavior,
      rootOverlay);
    if (id <= 0) throw new RuntimeException("Failed to created widget LongPressDraggable");
    return new LongPressDraggable(id);
  }
  public static <T extends NativeObj> LongPressDraggableLongPressDraggableBuilder<T> longPressDraggable(WidgetI child, WidgetI feedback) {
    return LongPressDraggableLongPressDraggableBuilder.longPressDraggableLongPressDraggable(child, feedback);
  }
  public boolean hapticFeedbackOnStart() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("longPressDraggableHapticFeedbackOnStart not supported on web");
    return factories().LongPressDraggable_readBack_hapticFeedbackOnStart(nativeStruct);
  }
  public Duration delay() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("longPressDraggableDelay", this);
      return new Duration(__nid);
    }
    return factories().LongPressDraggable_readBack_delay(nativeStruct);
  }
  @Override
  public LongPressDraggable build() {
    return this;
  }
}
