package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class PerformanceOverlay extends LeafRenderObjectWidget implements PerformanceOverlayI {
  protected PerformanceOverlay() {}
  PerformanceOverlay(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget PerformanceOverlay");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static PerformanceOverlay performanceOverlayPerformanceOverlay(OptionalInt optionsMask) {
    int id = factories().performanceOverlayPerformanceOverlay(optionsMask);
    if (id <= 0) throw new RuntimeException("Failed to created widget PerformanceOverlay");
    return new PerformanceOverlay(id);
  }
  public static PerformanceOverlayPerformanceOverlayBuilder performanceOverlay() {
    return PerformanceOverlayPerformanceOverlayBuilder.performanceOverlayPerformanceOverlay();
  }
  @Builder.Factory
  static PerformanceOverlay performanceOverlayAllEnabled() {
    int id = factories().performanceOverlayAllEnabled();
    if (id <= 0) throw new RuntimeException("Failed to created widget PerformanceOverlay");
    return new PerformanceOverlay(id);
  }
  public static PerformanceOverlayAllEnabledBuilder allEnabled() {
    return PerformanceOverlayAllEnabledBuilder.performanceOverlayAllEnabled();
  }
  public int optionsMask() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("performanceOverlayOptionsMask not supported on web");
    return factories().PerformanceOverlay_readBack_optionsMask(nativeStruct);
  }
  @Override
  public PerformanceOverlay build() {
    return this;
  }
}
