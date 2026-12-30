package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverClipRect extends SingleChildRenderObjectWidget implements SliverClipRectI {
  protected SliverClipRect() {}
  SliverClipRect(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverClipRect");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverClipRect sliverClipRectSliverClipRect(@Builder.Parameter WidgetI sliver, Optional<Clip> clipBehavior, Optional<ClipOverlapBehavior> clipOverlap) {
    int id = factories().sliverClipRectSliverClipRect(sliver.build(),
      clipBehavior,
      clipOverlap);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverClipRect");
    return new SliverClipRect(id);
  }
  public static SliverClipRectSliverClipRectBuilder sliverClipRect(WidgetI sliver) {
    return SliverClipRectSliverClipRectBuilder.sliverClipRectSliverClipRect(sliver);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverClipRectClipBehavior not supported on web");
    return factories().SliverClipRect_readBack_clipBehavior(nativeStruct);
  }
  public ClipOverlapBehavior clipOverlap() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverClipRectClipOverlap not supported on web");
    return factories().SliverClipRect_readBack_clipOverlap(nativeStruct);
  }
  @Override
  public SliverClipRect build() {
    return this;
  }
}
