package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoMenuAnchor extends StatefulWidget implements CupertinoMenuAnchorI {
  protected CupertinoMenuAnchor() {}
  CupertinoMenuAnchor(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuAnchor");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoMenuAnchor cupertinoMenuAnchorCupertinoMenuAnchor(Optional<Runnable> onOpen, Optional<Runnable> onClose, Optional<Consumer<AnimationStatus>> onAnimationStatusChanged, Optional<BoxConstraintsI> constraints, Optional<Boolean> constrainCrossAxis, Optional<Boolean> consumeOutsideTaps, Optional<Boolean> enableSwipe, Optional<Boolean> enableLongPressToOpen, Optional<Boolean> useRootOverlay, Optional<EdgeInsetsGeometryI> overlayPadding, List<WidgetI> menuChildren, Optional<WidgetI> child) {
    int id = factories().cupertinoMenuAnchorCupertinoMenuAnchor(onOpen,
      onClose,
      onAnimationStatusChanged,
      constraints.map(BoxConstraintsI::build),
      constrainCrossAxis,
      consumeOutsideTaps,
      enableSwipe,
      enableLongPressToOpen,
      useRootOverlay,
      overlayPadding.map(EdgeInsetsGeometryI::build),
      menuChildren.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()),
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuAnchor");
    return new CupertinoMenuAnchor(id);
  }
  public static CupertinoMenuAnchorCupertinoMenuAnchorBuilder cupertinoMenuAnchor() {
    return CupertinoMenuAnchorCupertinoMenuAnchorBuilder.cupertinoMenuAnchorCupertinoMenuAnchor();
  }
  public static boolean maybeHasLeadingOf(BuildContextI context) {
    var id = factories().cupertinoMenuAnchorMaybeHasLeadingOf(context.build());
    if (id < 0) throw new RuntimeException("Failed to created widget bool?");
    return intToBool(id);
  }
  public BoxConstraints constraints() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMenuAnchorConstraints", this);
      return new BoxConstraints(__nid);
    }
    return factories().CupertinoMenuAnchor_readBack_constraints(nativeStruct);
  }
  public boolean constrainCrossAxis() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorConstrainCrossAxis not supported on web");
    return factories().CupertinoMenuAnchor_readBack_constrainCrossAxis(nativeStruct);
  }
  public boolean consumeOutsideTaps() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorConsumeOutsideTaps not supported on web");
    return factories().CupertinoMenuAnchor_readBack_consumeOutsideTaps(nativeStruct);
  }
  public boolean enableSwipe() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorEnableSwipe not supported on web");
    return factories().CupertinoMenuAnchor_readBack_enableSwipe(nativeStruct);
  }
  public boolean enableLongPressToOpen() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorEnableLongPressToOpen not supported on web");
    return factories().CupertinoMenuAnchor_readBack_enableLongPressToOpen(nativeStruct);
  }
  public boolean useRootOverlay() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorUseRootOverlay not supported on web");
    return factories().CupertinoMenuAnchor_readBack_useRootOverlay(nativeStruct);
  }
  public EdgeInsetsGeometry overlayPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorOverlayPadding not supported on web");
    return factories().CupertinoMenuAnchor_readBack_overlayPadding(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuAnchorChild not supported on web");
    return factories().CupertinoMenuAnchor_readBack_child(nativeStruct);
  }
  @Override
  public CupertinoMenuAnchor build() {
    return this;
  }
}
