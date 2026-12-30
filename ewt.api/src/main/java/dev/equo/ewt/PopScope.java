package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class PopScope<T> extends StatefulWidget implements PopScopeI {
  protected PopScope() {}
  PopScope(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget PopScope");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static <T extends NativeObj> PopScope<T> popScopePopScope(@Builder.Parameter WidgetI child, Optional<Boolean> canPop, Optional<BiConsumer<Boolean, NativeObj>> onPopInvokedWithResult, Optional<Consumer<Boolean>> onPopInvoked) {
    int id = factories().popScopePopScope(child.build(),
      canPop,
      onPopInvokedWithResult,
      onPopInvoked);
    if (id <= 0) throw new RuntimeException("Failed to created widget PopScope");
    return new PopScope(id);
  }
  public static <T extends NativeObj> PopScopePopScopeBuilder<T> popScope(WidgetI child) {
    return PopScopePopScopeBuilder.popScopePopScope(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("popScopeChild not supported on web");
    return factories().PopScope_readBack_child(nativeStruct);
  }
  public boolean canPop() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("popScopeCanPop not supported on web");
    return factories().PopScope_readBack_canPop(nativeStruct);
  }
  @Override
  public PopScope build() {
    return this;
  }
}
