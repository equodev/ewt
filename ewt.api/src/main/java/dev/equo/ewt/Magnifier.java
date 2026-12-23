package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class Magnifier extends StatelessWidget implements MagnifierI {
  protected Magnifier() {}
  Magnifier(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget Magnifier");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static Magnifier magnifierMagnifier(Optional<OffsetI> additionalFocalPointOffset, Optional<BorderRadiusI> borderRadius, Optional<ColorI> filmColor, Optional<List<BoxShadowI>> shadows, Optional<Clip> clipBehavior, Optional<SizeI> size) {
    int id = factories().magnifierMagnifier(additionalFocalPointOffset.map(OffsetI::build),
      borderRadius.map(BorderRadiusI::build),
      filmColor.map(ColorI::build),
      shadows.map(i -> i.stream().map(BoxShadowI::build).collect(java.util.stream.Collectors.toList())),
      clipBehavior,
      size.map(SizeI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget Magnifier");
    return new Magnifier(id);
  }
  public static MagnifierMagnifierBuilder magnifier() {
    return MagnifierMagnifierBuilder.magnifierMagnifier();
  }
  public Offset additionalFocalPointOffset() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("magnifierAdditionalFocalPointOffset", this);
      return new Offset(__nid);
    }
    return factories().Magnifier_readBack_additionalFocalPointOffset(nativeStruct);
  }
  public BorderRadius borderRadius() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("magnifierBorderRadius", this);
      return new BorderRadius(__nid);
    }
    return factories().Magnifier_readBack_borderRadius(nativeStruct);
  }
  public Color filmColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("magnifierFilmColor", this);
      return new Color(__nid);
    }
    return factories().Magnifier_readBack_filmColor(nativeStruct);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("magnifierClipBehavior not supported on web");
    return factories().Magnifier_readBack_clipBehavior(nativeStruct);
  }
  public Size size() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("magnifierSize", this);
      return new Size(__nid);
    }
    return factories().Magnifier_readBack_size(nativeStruct);
  }
  public static Size kDefaultMagnifierSize() {
    return Size.size(77.37, 37.9).build();
  }
  public static double kStandardVerticalFocalPointShift() {
    return 22.0;
  }
  private static double _borderRadius() {
    return 40;
  }
  private static double _magnification() {
    return 1.25;
  }
  @Override
  public Magnifier build() {
    return this;
  }
}
