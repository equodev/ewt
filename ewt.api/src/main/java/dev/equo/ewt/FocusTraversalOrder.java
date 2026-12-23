package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class FocusTraversalOrder extends InheritedWidget implements FocusTraversalOrderI {
  protected FocusTraversalOrder() {}
  FocusTraversalOrder(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget FocusTraversalOrder");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static FocusTraversalOrder focusTraversalOrderFocusTraversalOrder(@Builder.Parameter FocusOrderI order, @Builder.Parameter WidgetI child) {
    int id = factories().focusTraversalOrderFocusTraversalOrder(order.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget FocusTraversalOrder");
    return new FocusTraversalOrder(id);
  }
  public static FocusTraversalOrderFocusTraversalOrderBuilder focusTraversalOrder(FocusOrderI order, WidgetI child) {
    return FocusTraversalOrderFocusTraversalOrderBuilder.focusTraversalOrderFocusTraversalOrder(order, child);
  }
  public static FocusOrder of(BuildContextI context) {
    var id = factories().focusTraversalOrderOf(context.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget FocusOrder");
    return new FocusOrder() { public int getId() { return id; } };
  }
  public static FocusOrder maybeOf(BuildContextI context) {
    var id = factories().focusTraversalOrderMaybeOf(context.build());
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget FocusOrder?");
    return new FocusOrder() { public int getId() { return id; } };
  }
  public FocusOrder order() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("focusTraversalOrderOrder not supported on web");
    return factories().FocusTraversalOrder_readBack_order(nativeStruct);
  }
  @Override
  public FocusTraversalOrder build() {
    return this;
  }
}
