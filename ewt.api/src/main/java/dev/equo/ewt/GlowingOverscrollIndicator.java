package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class GlowingOverscrollIndicator extends StatefulWidget implements GlowingOverscrollIndicatorI {
  protected GlowingOverscrollIndicator() {}
  GlowingOverscrollIndicator(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget GlowingOverscrollIndicator");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static GlowingOverscrollIndicator glowingOverscrollIndicatorGlowingOverscrollIndicator(Optional<Boolean> showLeading, Optional<Boolean> showTrailing, AxisDirection axisDirection, ColorI color, Optional<WidgetI> child) {
    int id = factories().glowingOverscrollIndicatorGlowingOverscrollIndicator(showLeading,
      showTrailing,
      axisDirection,
      color.build(),
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget GlowingOverscrollIndicator");
    return new GlowingOverscrollIndicator(id);
  }
  public static GlowingOverscrollIndicatorGlowingOverscrollIndicatorBuilder glowingOverscrollIndicator() {
    return GlowingOverscrollIndicatorGlowingOverscrollIndicatorBuilder.glowingOverscrollIndicatorGlowingOverscrollIndicator();
  }
  public boolean showLeading() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("glowingOverscrollIndicatorShowLeading not supported on web");
    return factories().GlowingOverscrollIndicator_readBack_showLeading(nativeStruct);
  }
  public boolean showTrailing() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("glowingOverscrollIndicatorShowTrailing not supported on web");
    return factories().GlowingOverscrollIndicator_readBack_showTrailing(nativeStruct);
  }
  public AxisDirection axisDirection() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("glowingOverscrollIndicatorAxisDirection not supported on web");
    return factories().GlowingOverscrollIndicator_readBack_axisDirection(nativeStruct);
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("glowingOverscrollIndicatorColor", this);
      return new Color(__nid);
    }
    return factories().GlowingOverscrollIndicator_readBack_color(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("glowingOverscrollIndicatorChild not supported on web");
    return factories().GlowingOverscrollIndicator_readBack_child(nativeStruct);
  }
  public Axis axis() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("glowingOverscrollIndicatorAxis not supported on web");
    return factories().GlowingOverscrollIndicator_readBack_axis(nativeStruct);
  }
  @Override
  public GlowingOverscrollIndicator build() {
    return this;
  }
}
