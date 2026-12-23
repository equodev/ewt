package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverAnimatedList extends StatefulWidget implements SliverAnimatedListI {
  protected SliverAnimatedList() {}
  SliverAnimatedList(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverAnimatedList");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SliverAnimatedList sliverAnimatedListSliverAnimatedList(@Builder.Parameter TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, OptionalInt initialItemCount) {
    int id = factories().sliverAnimatedListSliverAnimatedList(itemBuilder,
      initialItemCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverAnimatedList");
    return new SliverAnimatedList(id);
  }
  public static SliverAnimatedListSliverAnimatedListBuilder sliverAnimatedList(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder) {
    return SliverAnimatedListSliverAnimatedListBuilder.sliverAnimatedListSliverAnimatedList(itemBuilder);
  }
  @Override
  public SliverAnimatedList build() {
    return this;
  }
}
