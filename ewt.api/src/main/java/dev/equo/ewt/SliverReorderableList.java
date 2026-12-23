package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverReorderableList extends StatefulWidget implements SliverReorderableListI {
  protected SliverReorderableList() {}
  SliverReorderableList(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverReorderableList");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverReorderableList sliverReorderableListSliverReorderableList(@Builder.Parameter BiFunction<BuildContext, Integer, Widget> itemBuilder, @Builder.Parameter int itemCount, Optional<BiConsumer<Integer, Integer>> onReorder, Optional<BiConsumer<Integer, Integer>> onReorderItem, Optional<Consumer<Integer>> onReorderStart, Optional<Consumer<Integer>> onReorderEnd, OptionalDouble itemExtent, Optional<WidgetI> prototypeItem, Optional<TriFunction<Widget, Integer, Animation, Widget>> proxyDecorator, OptionalDouble autoScrollerVelocityScalar) {
    int id = factories().sliverReorderableListSliverReorderableList(itemBuilder,
      itemCount,
      onReorder,
      onReorderItem,
      onReorderStart,
      onReorderEnd,
      itemExtent,
      prototypeItem.map(WidgetI::build),
      proxyDecorator,
      autoScrollerVelocityScalar);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverReorderableList");
    return new SliverReorderableList(id);
  }
  public static SliverReorderableListSliverReorderableListBuilder sliverReorderableList(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return SliverReorderableListSliverReorderableListBuilder.sliverReorderableListSliverReorderableList(itemBuilder, itemCount);
  }
  public int itemCount() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverReorderableListItemCount not supported on web");
    return factories().SliverReorderableList_readBack_itemCount(nativeStruct);
  }
  public double itemExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverReorderableListItemExtent not supported on web");
    return factories().SliverReorderableList_readBack_itemExtent(nativeStruct);
  }
  public Widget prototypeItem() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverReorderableListPrototypeItem not supported on web");
    return factories().SliverReorderableList_readBack_prototypeItem(nativeStruct);
  }
  public double autoScrollerVelocityScalar() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverReorderableListAutoScrollerVelocityScalar not supported on web");
    return factories().SliverReorderableList_readBack_autoScrollerVelocityScalar(nativeStruct);
  }
  private static double _kDefaultAutoScrollVelocityScalar() {
    return 50;
  }
  @Override
  public SliverReorderableList build() {
    return this;
  }
}
