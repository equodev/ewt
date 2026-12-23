package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoPickerDefaultSelectionOverlay extends StatelessWidget implements CupertinoPickerDefaultSelectionOverlayI {
  protected CupertinoPickerDefaultSelectionOverlay() {}
  CupertinoPickerDefaultSelectionOverlay(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoPickerDefaultSelectionOverlay");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoPickerDefaultSelectionOverlay cupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlay(Optional<ColorI> background, Optional<Boolean> capStartEdge, Optional<Boolean> capEndEdge) {
    int id = factories().cupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlay(background.map(ColorI::build),
      capStartEdge,
      capEndEdge);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoPickerDefaultSelectionOverlay");
    return new CupertinoPickerDefaultSelectionOverlay(id);
  }
  public static CupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlayBuilder cupertinoPickerDefaultSelectionOverlay() {
    return CupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlayBuilder.cupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlay();
  }
  public boolean capStartEdge() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoPickerDefaultSelectionOverlayCapStartEdge not supported on web");
    return factories().CupertinoPickerDefaultSelectionOverlay_readBack_capStartEdge(nativeStruct);
  }
  public boolean capEndEdge() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoPickerDefaultSelectionOverlayCapEndEdge not supported on web");
    return factories().CupertinoPickerDefaultSelectionOverlay_readBack_capEndEdge(nativeStruct);
  }
  public Color background() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoPickerDefaultSelectionOverlayBackground", this);
      return new Color(__nid);
    }
    return factories().CupertinoPickerDefaultSelectionOverlay_readBack_background(nativeStruct);
  }
  private static double _defaultSelectionOverlayHorizontalMargin() {
    return 9;
  }
  private static double _defaultSelectionOverlayRadius() {
    return 8;
  }
  @Override
  public CupertinoPickerDefaultSelectionOverlay build() {
    return this;
  }
}
