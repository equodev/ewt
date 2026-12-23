package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CustomSingleChildLayout extends SingleChildRenderObjectWidget implements CustomSingleChildLayoutI {
  protected CustomSingleChildLayout() {}
  CustomSingleChildLayout(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CustomSingleChildLayout");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CustomSingleChildLayout customSingleChildLayoutCustomSingleChildLayout(@Builder.Parameter SingleChildLayoutDelegateI delegate, Optional<WidgetI> child) {
    int id = factories().customSingleChildLayoutCustomSingleChildLayout(delegate.build(),
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget CustomSingleChildLayout");
    return new CustomSingleChildLayout(id);
  }
  public static CustomSingleChildLayoutCustomSingleChildLayoutBuilder customSingleChildLayout(SingleChildLayoutDelegateI delegate) {
    return CustomSingleChildLayoutCustomSingleChildLayoutBuilder.customSingleChildLayoutCustomSingleChildLayout(delegate);
  }
  public SingleChildLayoutDelegate delegate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("customSingleChildLayoutDelegate not supported on web");
    return factories().CustomSingleChildLayout_readBack_delegate(nativeStruct);
  }
  @Override
  public CustomSingleChildLayout build() {
    return this;
  }
}
