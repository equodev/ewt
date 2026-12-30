package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class Overlay extends StatefulWidget implements OverlayI {
  protected Overlay() {}
  Overlay(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget Overlay");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static Overlay overlayOverlay(Optional<Clip> clipBehavior, Optional<Boolean> alwaysSizeToContent) {
    int id = factories().overlayOverlay(clipBehavior,
      alwaysSizeToContent);
    if (id <= 0) throw new RuntimeException("Failed to created widget Overlay");
    return new Overlay(id);
  }
  public static OverlayOverlayBuilder overlay() {
    return OverlayOverlayBuilder.overlayOverlay();
  }
  public static Widget wrap(WidgetI child) {
    var id = factories().overlayWrap(Optional.empty(),
      Optional.empty(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget Widget");
    return new Widget(id) {};
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("overlayClipBehavior not supported on web");
    return factories().Overlay_readBack_clipBehavior(nativeStruct);
  }
  public boolean alwaysSizeToContent() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("overlayAlwaysSizeToContent not supported on web");
    return factories().Overlay_readBack_alwaysSizeToContent(nativeStruct);
  }
  @Override
  public Overlay build() {
    return this;
  }
}
