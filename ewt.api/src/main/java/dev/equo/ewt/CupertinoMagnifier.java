package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoMagnifier extends StatelessWidget implements CupertinoMagnifierI {
  protected CupertinoMagnifier() {}
  CupertinoMagnifier(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMagnifier");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoMagnifier cupertinoMagnifierCupertinoMagnifier(Optional<SizeI> size, Optional<BorderRadiusI> borderRadius, Optional<OffsetI> additionalFocalPointOffset, Optional<List<BoxShadowI>> shadows, Optional<Clip> clipBehavior, Optional<BorderSideI> borderSide, Optional<AnimationI> inOutAnimation, OptionalDouble magnificationScale) {
    int id = factories().cupertinoMagnifierCupertinoMagnifier(size.map(SizeI::build),
      borderRadius.map(BorderRadiusI::build),
      additionalFocalPointOffset.map(OffsetI::build),
      shadows.map(i -> i.stream().map(BoxShadowI::build).collect(java.util.stream.Collectors.toList())),
      clipBehavior,
      borderSide.map(BorderSideI::build),
      inOutAnimation.map(AnimationI::build),
      magnificationScale);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMagnifier");
    return new CupertinoMagnifier(id);
  }
  public static CupertinoMagnifierCupertinoMagnifierBuilder cupertinoMagnifier() {
    return CupertinoMagnifierCupertinoMagnifierBuilder.cupertinoMagnifierCupertinoMagnifier();
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMagnifierClipBehavior not supported on web");
    return factories().CupertinoMagnifier_readBack_clipBehavior(nativeStruct);
  }
  public BorderSide borderSide() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMagnifierBorderSide", this);
      return new BorderSide(__nid);
    }
    return factories().CupertinoMagnifier_readBack_borderSide(nativeStruct);
  }
  public Size size() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMagnifierSize", this);
      return new Size(__nid);
    }
    return factories().CupertinoMagnifier_readBack_size(nativeStruct);
  }
  public BorderRadius borderRadius() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMagnifierBorderRadius", this);
      return new BorderRadius(__nid);
    }
    return factories().CupertinoMagnifier_readBack_borderRadius(nativeStruct);
  }
  public Animation inOutAnimation() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMagnifierInOutAnimation not supported on web");
    return factories().CupertinoMagnifier_readBack_inOutAnimation(nativeStruct);
  }
  public Offset additionalFocalPointOffset() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMagnifierAdditionalFocalPointOffset", this);
      return new Offset(__nid);
    }
    return factories().CupertinoMagnifier_readBack_additionalFocalPointOffset(nativeStruct);
  }
  public double magnificationScale() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMagnifierMagnificationScale not supported on web");
    return factories().CupertinoMagnifier_readBack_magnificationScale(nativeStruct);
  }
  public static double kMagnifierAboveFocalPoint() {
    return -26;
  }
  public static Size kDefaultSize() {
    return Size.size(80, 47.5).build();
  }
  private static Duration _kInOutAnimationDuration() {
    return Duration.duration().milliseconds(150).build();
  }
  @Override
  public CupertinoMagnifier build() {
    return this;
  }
}
