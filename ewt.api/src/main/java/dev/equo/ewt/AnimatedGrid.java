package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class AnimatedGrid extends StatefulWidget implements AnimatedGridI {
  protected AnimatedGrid() {}
  AnimatedGrid(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedGrid");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static AnimatedGrid animatedGridAnimatedGrid(@Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, @Builder.Parameter SliverGridDelegateI gridDelegate, OptionalInt initialItemCount, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<EdgeInsetsGeometryI> padding, Optional<Clip> clipBehavior) {
    int id = factories().animatedGridAnimatedGrid(itemBuilder,
      gridDelegate.build(),
      initialItemCount,
      scrollDirection,
      reverse,
      primary,
      padding.map(EdgeInsetsGeometryI::build),
      clipBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedGrid");
    return new AnimatedGrid(id);
  }
  public static AnimatedGridAnimatedGridBuilder animatedGrid(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, SliverGridDelegateI gridDelegate) {
    return AnimatedGridAnimatedGridBuilder.animatedGridAnimatedGrid(itemBuilder, gridDelegate);
  }
  public SliverGridDelegate gridDelegate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("animatedGridGridDelegate not supported on web");
    return factories().AnimatedGrid_readBack_gridDelegate(nativeStruct);
  }
  @Override
  public AnimatedGrid build() {
    return this;
  }
}
