package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ReorderableList extends StatefulWidget implements ReorderableListI {
  protected ReorderableList() {}
  ReorderableList(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ReorderableList");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ReorderableList reorderableListReorderableList(@Builder.Parameter BiFunction<BuildContext, Integer, Widget> itemBuilder, @Builder.Parameter int itemCount, Optional<BiConsumer<Integer, Integer>> onReorder, Optional<BiConsumer<Integer, Integer>> onReorderItem, Optional<Consumer<Integer>> onReorderStart, Optional<Consumer<Integer>> onReorderEnd, OptionalDouble itemExtent, Optional<WidgetI> prototypeItem, Optional<TriFunction<Widget, Integer, Animation, Widget>> proxyDecorator, Optional<EdgeInsetsGeometryI> padding, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, OptionalDouble anchor, OptionalDouble cacheExtent, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, OptionalDouble autoScrollerVelocityScalar) {
    int id = factories().reorderableListReorderableList(itemBuilder,
      itemCount,
      onReorder,
      onReorderItem,
      onReorderStart,
      onReorderEnd,
      itemExtent,
      prototypeItem.map(WidgetI::build),
      proxyDecorator,
      padding.map(EdgeInsetsGeometryI::build),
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
    if (id <= 0) throw new RuntimeException("Failed to created widget ReorderableList");
    return new ReorderableList(id);
  }
  public static ReorderableListReorderableListBuilder reorderableList(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return ReorderableListReorderableListBuilder.reorderableListReorderableList(itemBuilder, itemCount);
  }
  public int itemCount() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListItemCount not supported on web");
    return factories().ReorderableList_readBack_itemCount(nativeStruct);
  }
  public EdgeInsetsGeometry padding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListPadding not supported on web");
    return factories().ReorderableList_readBack_padding(nativeStruct);
  }
  public Axis scrollDirection() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListScrollDirection not supported on web");
    return factories().ReorderableList_readBack_scrollDirection(nativeStruct);
  }
  public boolean reverse() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListReverse not supported on web");
    return factories().ReorderableList_readBack_reverse(nativeStruct);
  }
  public boolean primary() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListPrimary not supported on web");
    return factories().ReorderableList_readBack_primary(nativeStruct);
  }
  public boolean shrinkWrap() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListShrinkWrap not supported on web");
    return factories().ReorderableList_readBack_shrinkWrap(nativeStruct);
  }
  public double anchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListAnchor not supported on web");
    return factories().ReorderableList_readBack_anchor(nativeStruct);
  }
  public double cacheExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListCacheExtent not supported on web");
    return factories().ReorderableList_readBack_cacheExtent(nativeStruct);
  }
  public DragStartBehavior dragStartBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListDragStartBehavior not supported on web");
    return factories().ReorderableList_readBack_dragStartBehavior(nativeStruct);
  }
  public ScrollViewKeyboardDismissBehavior keyboardDismissBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListKeyboardDismissBehavior not supported on web");
    return factories().ReorderableList_readBack_keyboardDismissBehavior(nativeStruct);
  }
  public String restorationId() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListRestorationId not supported on web");
    return factories().ReorderableList_readBack_restorationId(nativeStruct);
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListClipBehavior not supported on web");
    return factories().ReorderableList_readBack_clipBehavior(nativeStruct);
  }
  public double itemExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListItemExtent not supported on web");
    return factories().ReorderableList_readBack_itemExtent(nativeStruct);
  }
  public Widget prototypeItem() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListPrototypeItem not supported on web");
    return factories().ReorderableList_readBack_prototypeItem(nativeStruct);
  }
  public double autoScrollerVelocityScalar() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("reorderableListAutoScrollerVelocityScalar not supported on web");
    return factories().ReorderableList_readBack_autoScrollerVelocityScalar(nativeStruct);
  }
  @Override
  public ReorderableList build() {
    return this;
  }
}
