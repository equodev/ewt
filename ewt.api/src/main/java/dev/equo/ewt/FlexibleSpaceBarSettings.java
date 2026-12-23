package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class FlexibleSpaceBarSettings extends InheritedWidget implements FlexibleSpaceBarSettingsI {
  protected FlexibleSpaceBarSettings() {}
  FlexibleSpaceBarSettings(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget FlexibleSpaceBarSettings");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static FlexibleSpaceBarSettings flexibleSpaceBarSettingsFlexibleSpaceBarSettings(@Builder.Parameter double toolbarOpacity, @Builder.Parameter double minExtent, @Builder.Parameter double maxExtent, @Builder.Parameter double currentExtent, @Builder.Parameter WidgetI child, Optional<Boolean> isScrolledUnder, Optional<Boolean> hasLeading) {
    int id = factories().flexibleSpaceBarSettingsFlexibleSpaceBarSettings(toolbarOpacity,
      minExtent,
      maxExtent,
      currentExtent,
      child.build(),
      isScrolledUnder,
      hasLeading);
    if (id <= 0) throw new RuntimeException("Failed to created widget FlexibleSpaceBarSettings");
    return new FlexibleSpaceBarSettings(id);
  }
  public static FlexibleSpaceBarSettingsFlexibleSpaceBarSettingsBuilder flexibleSpaceBarSettings(double toolbarOpacity, double minExtent, double maxExtent, double currentExtent, WidgetI child) {
    return FlexibleSpaceBarSettingsFlexibleSpaceBarSettingsBuilder.flexibleSpaceBarSettingsFlexibleSpaceBarSettings(toolbarOpacity, minExtent, maxExtent, currentExtent, child);
  }
  public double toolbarOpacity() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsToolbarOpacity not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_toolbarOpacity(nativeStruct);
  }
  public double minExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsMinExtent not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_minExtent(nativeStruct);
  }
  public double maxExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsMaxExtent not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_maxExtent(nativeStruct);
  }
  public double currentExtent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsCurrentExtent not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_currentExtent(nativeStruct);
  }
  public boolean isScrolledUnder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsIsScrolledUnder not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_isScrolledUnder(nativeStruct);
  }
  public boolean hasLeading() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("flexibleSpaceBarSettingsHasLeading not supported on web");
    return factories().FlexibleSpaceBarSettings_readBack_hasLeading(nativeStruct);
  }
  @Override
  public FlexibleSpaceBarSettings build() {
    return this;
  }
}
