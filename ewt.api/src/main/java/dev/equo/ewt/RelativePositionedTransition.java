package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class RelativePositionedTransition extends AnimatedWidget implements RelativePositionedTransitionI {
  protected RelativePositionedTransition() {}
  RelativePositionedTransition(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget RelativePositionedTransition");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static RelativePositionedTransition relativePositionedTransitionRelativePositionedTransition(@Builder.Parameter AnimationI rect, @Builder.Parameter SizeI size, @Builder.Parameter WidgetI child) {
    int id = factories().relativePositionedTransitionRelativePositionedTransition(rect.build(),
      size.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget RelativePositionedTransition");
    return new RelativePositionedTransition(id);
  }
  public static RelativePositionedTransitionRelativePositionedTransitionBuilder relativePositionedTransition(AnimationI rect, SizeI size, WidgetI child) {
    return RelativePositionedTransitionRelativePositionedTransitionBuilder.relativePositionedTransitionRelativePositionedTransition(rect, size, child);
  }
  public Size size() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("relativePositionedTransitionSize", this);
      return new Size(__nid);
    }
    return factories().RelativePositionedTransition_readBack_size(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("relativePositionedTransitionChild not supported on web");
    return factories().RelativePositionedTransition_readBack_child(nativeStruct);
  }
  public Animation rect() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("relativePositionedTransitionRect not supported on web");
    return factories().RelativePositionedTransition_readBack_rect(nativeStruct);
  }
  @Override
  public RelativePositionedTransition build() {
    return this;
  }
}
