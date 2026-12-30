package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class AnimatedList extends StatefulWidget implements AnimatedListI {
  protected AnimatedList() {}
  AnimatedList(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedList");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static AnimatedList animatedListAnimatedList(@Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, OptionalInt initialItemCount, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, Optional<Clip> clipBehavior) {
    int id = factories().animatedListAnimatedList(itemBuilder,
      initialItemCount,
      scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      clipBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedList");
    return new AnimatedList(id);
  }
  public static AnimatedListAnimatedListBuilder animatedList(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder) {
    return AnimatedListAnimatedListBuilder.animatedListAnimatedList(itemBuilder);
  }
  @Builder.Factory
  static AnimatedList animatedListSeparated(@Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, @Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> separatorBuilder, @Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> removedSeparatorBuilder, OptionalInt initialItemCount, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometryI> padding, Optional<Clip> clipBehavior) {
    int id = factories().animatedListSeparated(itemBuilder,
      separatorBuilder,
      removedSeparatorBuilder,
      initialItemCount,
      scrollDirection,
      reverse,
      primary,
      shrinkWrap,
      padding.map(EdgeInsetsGeometryI::build),
      clipBehavior);
    if (id <= 0) throw new RuntimeException("Failed to created widget AnimatedList");
    return new AnimatedList(id);
  }
  public static AnimatedListSeparatedBuilder separated(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, TriFunction<BuildContext, Integer, Animation, Widget> separatorBuilder, TriFunction<BuildContext, Integer, Animation, Widget> removedSeparatorBuilder) {
    return AnimatedListSeparatedBuilder.animatedListSeparated(itemBuilder, separatorBuilder, removedSeparatorBuilder);
  }
  @Override
  public AnimatedList build() {
    return this;
  }
}
