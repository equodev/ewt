package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SliverGridDelegateWithFixedCrossAxisCount extends NativeObj.Base implements SliverGridDelegate, SliverGridDelegateWithFixedCrossAxisCountI {
  protected SliverGridDelegateWithFixedCrossAxisCount() {}
  SliverGridDelegateWithFixedCrossAxisCount(int id) {
    this.id = id;
  }
  public static SliverGridDelegateWithFixedCrossAxisCount byId(int id) { return new SliverGridDelegateWithFixedCrossAxisCount(id); }
  static { NativeObj.register("SliverGridDelegateWithFixedCrossAxisCount", SliverGridDelegateWithFixedCrossAxisCount::byId); }
  @Builder.Factory
  static SliverGridDelegateWithFixedCrossAxisCount sliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCount(@Builder.Parameter int crossAxisCount, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, OptionalDouble mainAxisExtent) {
    var id = factories().sliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCount(crossAxisCount,
      mainAxisSpacing,
      crossAxisSpacing,
      childAspectRatio,
      mainAxisExtent);
    if (id <= 0) throw new RuntimeException("Failed to created widget SliverGridDelegateWithFixedCrossAxisCount");
    return new SliverGridDelegateWithFixedCrossAxisCount(id);
  }
  public static SliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCountBuilder sliverGridDelegateWithFixedCrossAxisCount(int crossAxisCount) {
    return SliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCountBuilder.sliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCount(crossAxisCount);
  }
  @Override
  public SliverGridDelegateWithFixedCrossAxisCount build() {
    return this;
  }
}
