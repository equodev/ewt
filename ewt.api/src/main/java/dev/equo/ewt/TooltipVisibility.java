package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TooltipVisibility extends StatelessWidget implements TooltipVisibilityI {
  protected TooltipVisibility() {}
  TooltipVisibility(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TooltipVisibility");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static TooltipVisibility tooltipVisibilityTooltipVisibility(@Builder.Parameter boolean visible, @Builder.Parameter WidgetI child) {
    int id = factories().tooltipVisibilityTooltipVisibility(visible,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget TooltipVisibility");
    return new TooltipVisibility(id);
  }
  public static TooltipVisibilityTooltipVisibilityBuilder tooltipVisibility(boolean visible, WidgetI child) {
    return TooltipVisibilityTooltipVisibilityBuilder.tooltipVisibilityTooltipVisibility(visible, child);
  }
  public static boolean of(BuildContextI context) {
    var id = factories().tooltipVisibilityOf(context.build());
    if (id < 0) throw new RuntimeException("Failed to created widget bool");
    return intToBool(id);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("tooltipVisibilityChild not supported on web");
    return factories().TooltipVisibility_readBack_child(nativeStruct);
  }
  public boolean visible() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("tooltipVisibilityVisible not supported on web");
    return factories().TooltipVisibility_readBack_visible(nativeStruct);
  }
  @Override
  public TooltipVisibility build() {
    return this;
  }
}
