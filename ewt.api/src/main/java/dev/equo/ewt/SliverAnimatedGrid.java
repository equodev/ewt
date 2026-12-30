package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverAnimatedGrid extends StatefulWidget implements SliverAnimatedGridI {
  protected SliverAnimatedGrid() {}
  SliverAnimatedGrid(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverAnimatedGrid");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverAnimatedGrid sliverAnimatedGridSliverAnimatedGrid(@Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, @Builder.Parameter SliverGridDelegateI gridDelegate, OptionalInt initialItemCount) {
    int id = factories().sliverAnimatedGridSliverAnimatedGrid(itemBuilder,
      gridDelegate.build(),
      initialItemCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverAnimatedGrid");
    return new SliverAnimatedGrid(id);
  }
  public static SliverAnimatedGridSliverAnimatedGridBuilder sliverAnimatedGrid(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, SliverGridDelegateI gridDelegate) {
    return SliverAnimatedGridSliverAnimatedGridBuilder.sliverAnimatedGridSliverAnimatedGrid(itemBuilder, gridDelegate);
  }
  public SliverGridDelegate gridDelegate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sliverAnimatedGridGridDelegate not supported on web");
    return factories().SliverAnimatedGrid_readBack_gridDelegate(nativeStruct);
  }
  @Override
  public SliverAnimatedGrid build() {
    return this;
  }
}
