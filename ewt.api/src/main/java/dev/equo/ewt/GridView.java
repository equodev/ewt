package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class GridView extends BoxScrollView implements GridViewI {
  protected GridView() {}
  GridView(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget GridView");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static GridView gridViewGridView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, SliverGridDelegateI gridDelegate, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<WidgetI>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<Clip> clipBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<HitTestBehavior> hitTestBehavior) {
    int id = factories().gridViewGridView(scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      gridDelegate.build(),
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      cacheExtent,
      children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())),
      semanticChildCount,
      dragStartBehavior,
      clipBehavior,
      keyboardDismissBehavior,
      restorationId,
      hitTestBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget GridView");
    return new GridView(id);
  }
  public static GridViewGridViewBuilder gridView() {
    return GridViewGridViewBuilder.gridViewGridView();
  }
  @Builder.Factory
  static GridView gridViewBuilder(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, SliverGridDelegateI gridDelegate, BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = factories().gridViewBuilder(scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      gridDelegate.build(),
      itemBuilder,
      itemCount,
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      cacheExtent,
      semanticChildCount,
      dragStartBehavior,
      keyboardDismissBehavior,
      restorationId,
      clipBehavior,
      hitTestBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget GridView");
    return new GridView(id);
  }
  public static GridViewBuilderBuilder builder() {
    return GridViewBuilderBuilder.gridViewBuilder();
  }
  @Builder.Factory
  static GridView gridViewCount(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, int crossAxisCount, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, OptionalDouble mainAxisExtent, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<WidgetI>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = factories().gridViewCount(scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      crossAxisCount,
      mainAxisSpacing,
      crossAxisSpacing,
      childAspectRatio,
      mainAxisExtent,
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      cacheExtent,
      children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())),
      semanticChildCount,
      dragStartBehavior,
      keyboardDismissBehavior,
      restorationId,
      clipBehavior,
      hitTestBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget GridView");
    return new GridView(id);
  }
  public static GridViewCountBuilder count() {
    return GridViewCountBuilder.gridViewCount();
  }
  @Builder.Factory
  static GridView gridViewExtent(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, double maxCrossAxisExtent, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, OptionalDouble mainAxisExtent, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<WidgetI>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = factories().gridViewExtent(scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      maxCrossAxisExtent,
      mainAxisSpacing,
      crossAxisSpacing,
      childAspectRatio,
      mainAxisExtent,
      addAutomaticKeepAlives,
      addRepaintBoundaries,
      addSemanticIndexes,
      cacheExtent,
      children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())),
      semanticChildCount,
      dragStartBehavior,
      keyboardDismissBehavior,
      restorationId,
      clipBehavior,
      hitTestBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget GridView");
    return new GridView(id);
  }
  public static GridViewExtentBuilder extent() {
    return GridViewExtentBuilder.gridViewExtent();
  }
  public SliverGridDelegate gridDelegate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("gridViewGridDelegate not supported on web");
    return factories().GridView_readBack_gridDelegate(nativeStruct);
  }
  @Override
  public GridView build() {
    return this;
  }
}
