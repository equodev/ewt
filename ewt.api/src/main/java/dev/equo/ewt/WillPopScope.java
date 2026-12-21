package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class WillPopScope extends StatefulWidget implements WillPopScopeI {
  protected WillPopScope() {}
  WillPopScope(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget WillPopScope");
    this.nativeStruct = factories.takeLastStruct();
  }
  @Builder.Factory
  static WillPopScope willPopScopeWillPopScope(@Builder.Parameter WidgetI child, Optional<Supplier<Future<Boolean>>> onWillPop) {
    int id = factories.willPopScopeWillPopScope(child.build(),
      onWillPop);
    if (id <= 0) throw new RuntimeException("Failed to created widget WillPopScope");
    return new WillPopScope(id);
  }
  public static WillPopScopeWillPopScopeBuilder willPopScope(WidgetI child) {
    return WillPopScopeWillPopScopeBuilder.willPopScopeWillPopScope(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("willPopScopeChild not supported on web");
    return factories.WillPopScope_readBack_child(nativeStruct);
  }
  @Override
  public WillPopScope build() {
    return this;
  }
}
