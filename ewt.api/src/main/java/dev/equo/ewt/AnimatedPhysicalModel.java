package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class AnimatedPhysicalModel extends ImplicitlyAnimatedWidget implements AnimatedPhysicalModelI {
  protected AnimatedPhysicalModel() {}
  AnimatedPhysicalModel(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedPhysicalModel");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static AnimatedPhysicalModel animatedPhysicalModelAnimatedPhysicalModel(@Builder.Parameter WidgetI child, Optional<BoxShape> shape, Optional<Clip> clipBehavior, Optional<BorderRadiusI> borderRadius, OptionalDouble elevation, ColorI color, Optional<Boolean> animateColor, ColorI shadowColor, Optional<Boolean> animateShadowColor, Optional<CurveI> curve, DurationI duration, Optional<Runnable> onEnd) {
    int id = factories().animatedPhysicalModelAnimatedPhysicalModel(child.build(),
      shape,
      clipBehavior,
      borderRadius.map(BorderRadiusI::build),
      elevation,
      color.build(),
      animateColor,
      shadowColor.build(),
      animateShadowColor,
      curve.map(CurveI::build),
      duration.build(),
      onEnd);
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedPhysicalModel");
    return new AnimatedPhysicalModel(id);
  }
  public static AnimatedPhysicalModelAnimatedPhysicalModelBuilder animatedPhysicalModel(WidgetI child) {
    return AnimatedPhysicalModelAnimatedPhysicalModelBuilder.animatedPhysicalModelAnimatedPhysicalModel(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelChild not supported on web");
    return factories().AnimatedPhysicalModel_readBack_child(nativeStruct);
  }
  public BoxShape shape() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelShape not supported on web");
    return factories().AnimatedPhysicalModel_readBack_shape(nativeStruct);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelClipBehavior not supported on web");
    return factories().AnimatedPhysicalModel_readBack_clipBehavior(nativeStruct);
  }
  public BorderRadius borderRadius() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("animatedPhysicalModelBorderRadius", this);
      return new BorderRadius(__nid);
    }
    return factories().AnimatedPhysicalModel_readBack_borderRadius(nativeStruct);
  }
  public double elevation() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelElevation not supported on web");
    return factories().AnimatedPhysicalModel_readBack_elevation(nativeStruct);
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("animatedPhysicalModelColor", this);
      return new Color(__nid);
    }
    return factories().AnimatedPhysicalModel_readBack_color(nativeStruct);
  }
  public boolean animateColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelAnimateColor not supported on web");
    return factories().AnimatedPhysicalModel_readBack_animateColor(nativeStruct);
  }
  public Color shadowColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("animatedPhysicalModelShadowColor", this);
      return new Color(__nid);
    }
    return factories().AnimatedPhysicalModel_readBack_shadowColor(nativeStruct);
  }
  public boolean animateShadowColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedPhysicalModelAnimateShadowColor not supported on web");
    return factories().AnimatedPhysicalModel_readBack_animateShadowColor(nativeStruct);
  }
  @Override
  public AnimatedPhysicalModel build() {
    return this;
  }
}
