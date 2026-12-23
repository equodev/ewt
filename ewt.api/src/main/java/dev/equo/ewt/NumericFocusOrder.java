package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class NumericFocusOrder extends NativeObj.Base implements FocusOrder, NumericFocusOrderI {
  protected NumericFocusOrder() {}
  NumericFocusOrder(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget NumericFocusOrder");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static NumericFocusOrder numericFocusOrderNumericFocusOrder(@Builder.Parameter double order) {
    int id = factories().numericFocusOrderNumericFocusOrder(order);
    if (id <= 0) throw new RuntimeException("Failed to created widget NumericFocusOrder");
    return new NumericFocusOrder(id);
  }
  public static NumericFocusOrderNumericFocusOrderBuilder numericFocusOrder(double order) {
    return NumericFocusOrderNumericFocusOrderBuilder.numericFocusOrderNumericFocusOrder(order);
  }
  public double order() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("numericFocusOrderOrder not supported on web");
    return factories().NumericFocusOrder_readBack_order(nativeStruct);
  }
  @Override
  public NumericFocusOrder build() {
    return this;
  }
}
