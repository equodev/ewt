package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ReorderableListView extends StatefulWidget implements ReorderableListViewI {
  protected ReorderableListView() {}
  ReorderableListView(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ReorderableListView");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ReorderableListView reorderableListViewReorderableListView(@Builder.Parameter List<WidgetI> children, Optional<BiConsumer<Integer, Integer>> onReorder, Optional<BiConsumer<Integer, Integer>> onReorderItem, Optional<Consumer<Integer>> onReorderStart, Optional<Consumer<Integer>> onReorderEnd, OptionalDouble itemExtent, Optional<WidgetI> prototypeItem, Optional<TriFunction<Widget, Integer, Animation, Widget>> proxyDecorator, Optional<Boolean> buildDefaultDragHandles, Optional<EdgeInsetsI> padding, Optional<WidgetI> header, Optional<WidgetI> footer, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, OptionalDouble anchor, OptionalDouble cacheExtent, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, OptionalDouble autoScrollerVelocityScalar) {
    int id = factories().reorderableListViewReorderableListView(children.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()),
      onReorder,
      onReorderItem,
      onReorderStart,
      onReorderEnd,
      itemExtent,
      prototypeItem.map(WidgetI::build),
      proxyDecorator,
      buildDefaultDragHandles,
      padding.map(EdgeInsetsI::build),
      header.map(WidgetI::build),
      footer.map(WidgetI::build),
      scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      anchor,
      cacheExtent,
      dragStartBehavior,
      keyboardDismissBehavior,
      restorationId,
      clipBehavior,
      autoScrollerVelocityScalar);
    if (id <= 0) throw new RuntimeException("Failed to created widget ReorderableListView");
    return new ReorderableListView(id);
  }
  public static ReorderableListViewReorderableListViewBuilder reorderableListView(List<WidgetI> children) {
    return ReorderableListViewReorderableListViewBuilder.reorderableListViewReorderableListView(children);
  }
  @Builder.Factory
  static ReorderableListView reorderableListViewBuilder(@Builder.Parameter BiFunction<BuildContext, Integer, Widget> itemBuilder, @Builder.Parameter int itemCount, Optional<BiConsumer<Integer, Integer>> onReorder, Optional<BiConsumer<Integer, Integer>> onReorderItem, Optional<Consumer<Integer>> onReorderStart, Optional<Consumer<Integer>> onReorderEnd, OptionalDouble itemExtent, Optional<WidgetI> prototypeItem, Optional<TriFunction<Widget, Integer, Animation, Widget>> proxyDecorator, Optional<Boolean> buildDefaultDragHandles, Optional<EdgeInsetsI> padding, Optional<WidgetI> header, Optional<WidgetI> footer, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, OptionalDouble anchor, OptionalDouble cacheExtent, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, OptionalDouble autoScrollerVelocityScalar) {
    int id = factories().reorderableListViewBuilder(itemBuilder,
      itemCount,
      onReorder,
      onReorderItem,
      onReorderStart,
      onReorderEnd,
      itemExtent,
      prototypeItem.map(WidgetI::build),
      proxyDecorator,
      buildDefaultDragHandles,
      padding.map(EdgeInsetsI::build),
      header.map(WidgetI::build),
      footer.map(WidgetI::build),
      scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      anchor,
      cacheExtent,
      dragStartBehavior,
      keyboardDismissBehavior,
      restorationId,
      clipBehavior,
      autoScrollerVelocityScalar);
    if (id <= 0) throw new RuntimeException("Failed to created widget ReorderableListView");
    return new ReorderableListView(id);
  }
  public static ReorderableListViewBuilderBuilder builder(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return ReorderableListViewBuilderBuilder.reorderableListViewBuilder(itemBuilder, itemCount);
  }
  public int itemCount() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewItemCount not supported on web");
    return factories().ReorderableListView_readBack_itemCount(nativeStruct);
  }
  public boolean buildDefaultDragHandles() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewBuildDefaultDragHandles not supported on web");
    return factories().ReorderableListView_readBack_buildDefaultDragHandles(nativeStruct);
  }
  public EdgeInsets padding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("reorderableListViewPadding", this);
      return new EdgeInsets(__nid);
    }
    return factories().ReorderableListView_readBack_padding(nativeStruct);
  }
  public Widget header() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewHeader not supported on web");
    return factories().ReorderableListView_readBack_header(nativeStruct);
  }
  public Widget footer() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewFooter not supported on web");
    return factories().ReorderableListView_readBack_footer(nativeStruct);
  }
  public Axis scrollDirection() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewScrollDirection not supported on web");
    return factories().ReorderableListView_readBack_scrollDirection(nativeStruct);
  }
  public boolean reverse() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewReverse not supported on web");
    return factories().ReorderableListView_readBack_reverse(nativeStruct);
  }
  public boolean primary() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewPrimary not supported on web");
    return factories().ReorderableListView_readBack_primary(nativeStruct);
  }
  public boolean shrinkWrap() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewShrinkWrap not supported on web");
    return factories().ReorderableListView_readBack_shrinkWrap(nativeStruct);
  }
  public double anchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewAnchor not supported on web");
    return factories().ReorderableListView_readBack_anchor(nativeStruct);
  }
  public double cacheExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewCacheExtent not supported on web");
    return factories().ReorderableListView_readBack_cacheExtent(nativeStruct);
  }
  public DragStartBehavior dragStartBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewDragStartBehavior not supported on web");
    return factories().ReorderableListView_readBack_dragStartBehavior(nativeStruct);
  }
  public ScrollViewKeyboardDismissBehavior keyboardDismissBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewKeyboardDismissBehavior not supported on web");
    return factories().ReorderableListView_readBack_keyboardDismissBehavior(nativeStruct);
  }
  public String restorationId() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewRestorationId not supported on web");
    return factories().ReorderableListView_readBack_restorationId(nativeStruct);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewClipBehavior not supported on web");
    return factories().ReorderableListView_readBack_clipBehavior(nativeStruct);
  }
  public double itemExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewItemExtent not supported on web");
    return factories().ReorderableListView_readBack_itemExtent(nativeStruct);
  }
  public Widget prototypeItem() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewPrototypeItem not supported on web");
    return factories().ReorderableListView_readBack_prototypeItem(nativeStruct);
  }
  public double autoScrollerVelocityScalar() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListViewAutoScrollerVelocityScalar not supported on web");
    return factories().ReorderableListView_readBack_autoScrollerVelocityScalar(nativeStruct);
  }
  @Override
  public ReorderableListView build() {
    return this;
  }
}
