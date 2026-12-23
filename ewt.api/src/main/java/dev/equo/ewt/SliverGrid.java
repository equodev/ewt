package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverGrid extends SliverMultiBoxAdaptorWidget implements SliverGridI {
  protected SliverGrid() {}
  SliverGrid(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGrid");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverGrid sliverGridBuilder(@Builder.Parameter SliverGridDelegateI gridDelegate, @Builder.Parameter BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalInt semanticIndexOffset) {
    int id = factories().sliverGridBuilder(gridDelegate.build(),
      itemBuilder,
      itemCount,
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      semanticIndexOffset);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGrid");
    return new SliverGrid(id);
  }
  public static SliverGridBuilderBuilder builder(SliverGridDelegateI gridDelegate, BiFunction<BuildContext, Integer, Widget> itemBuilder) {
    return SliverGridBuilderBuilder.sliverGridBuilder(gridDelegate, itemBuilder);
  }
  @Builder.Factory
  static SliverGrid sliverGridCount(@Builder.Parameter int crossAxisCount, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, Optional<List<WidgetI>> children) {
    int id = factories().sliverGridCount(crossAxisCount,
      mainAxisSpacing,
      crossAxisSpacing,
      childAspectRatio,
      children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())));
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGrid");
    return new SliverGrid(id);
  }
  public static SliverGridCountBuilder count(int crossAxisCount) {
    return SliverGridCountBuilder.sliverGridCount(crossAxisCount);
  }
  @Builder.Factory
  static SliverGrid sliverGridExtent(@Builder.Parameter double maxCrossAxisExtent, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, Optional<List<WidgetI>> children) {
    int id = factories().sliverGridExtent(maxCrossAxisExtent,
      mainAxisSpacing,
      crossAxisSpacing,
      childAspectRatio,
      children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())));
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGrid");
    return new SliverGrid(id);
  }
  public static SliverGridExtentBuilder extent(double maxCrossAxisExtent) {
    return SliverGridExtentBuilder.sliverGridExtent(maxCrossAxisExtent);
  }
  @Builder.Factory
  static SliverGrid sliverGridList(@Builder.Parameter SliverGridDelegateI gridDelegate, @Builder.Parameter List<WidgetI> children, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalInt semanticIndexOffset) {
    int id = factories().sliverGridList(gridDelegate.build(),
      children.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()),
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      semanticIndexOffset);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGrid");
    return new SliverGrid(id);
  }
  public static SliverGridListBuilder list(SliverGridDelegateI gridDelegate, List<WidgetI> children) {
    return SliverGridListBuilder.sliverGridList(gridDelegate, children);
  }
  public SliverGridDelegate gridDelegate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverGridGridDelegate not supported on web");
    return factories().SliverGrid_readBack_gridDelegate(nativeStruct);
  }
  @Override
  public SliverGrid build() {
    return this;
  }
}
