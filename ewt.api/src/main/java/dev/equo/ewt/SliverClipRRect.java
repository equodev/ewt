package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverClipRRect extends SingleChildRenderObjectWidget implements SliverClipRRectI {
  protected SliverClipRRect() {}
  SliverClipRRect(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverClipRRect");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverClipRRect sliverClipRRectSliverClipRRect(@Builder.Parameter WidgetI sliver, Optional<BorderRadiusGeometryI> borderRadius, Optional<Clip> clipBehavior, Optional<ClipOverlapBehavior> clipOverlap) {
    int id = factories().sliverClipRRectSliverClipRRect(sliver.build(),
      borderRadius.map(BorderRadiusGeometryI::build),
      clipBehavior,
      clipOverlap);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverClipRRect");
    return new SliverClipRRect(id);
  }
  public static SliverClipRRectSliverClipRRectBuilder sliverClipRRect(WidgetI sliver) {
    return SliverClipRRectSliverClipRRectBuilder.sliverClipRRectSliverClipRRect(sliver);
  }
  public BorderRadiusGeometry borderRadius() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverClipRRectBorderRadius not supported on web");
    return factories().SliverClipRRect_readBack_borderRadius(nativeStruct);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverClipRRectClipBehavior not supported on web");
    return factories().SliverClipRRect_readBack_clipBehavior(nativeStruct);
  }
  public ClipOverlapBehavior clipOverlap() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverClipRRectClipOverlap not supported on web");
    return factories().SliverClipRRect_readBack_clipOverlap(nativeStruct);
  }
  @Override
  public SliverClipRRect build() {
    return this;
  }
}
