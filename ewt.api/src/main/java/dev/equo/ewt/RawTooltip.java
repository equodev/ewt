package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class RawTooltip extends StatefulWidget implements RawTooltipI {
  protected RawTooltip() {}
  RawTooltip(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget RawTooltip");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static RawTooltip rawTooltipRawTooltip(Optional<String> semanticsTooltip, BiFunction<BuildContext, Animation, Widget> tooltipBuilder, Optional<DurationI> hoverDelay, Optional<DurationI> touchDelay, Optional<DurationI> dismissDelay, Optional<Boolean> enableTapToDismiss, Optional<TooltipTriggerMode> triggerMode, Optional<Boolean> enableFeedback, Optional<Runnable> onTriggered, Optional<Boolean> ignorePointer, WidgetI child) {
    int id = factories().rawTooltipRawTooltip(semanticsTooltip,
      tooltipBuilder,
      hoverDelay.map(DurationI::build),
      touchDelay.map(DurationI::build),
      dismissDelay.map(DurationI::build),
      enableTapToDismiss,
      triggerMode,
      enableFeedback,
      onTriggered,
      ignorePointer,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget RawTooltip");
    return new RawTooltip(id);
  }
  public static RawTooltipRawTooltipBuilder rawTooltip() {
    return RawTooltipRawTooltipBuilder.rawTooltipRawTooltip();
  }
  public static boolean dismissAllToolTips() {
    var id = factories().rawTooltipDismissAllToolTips();
    if (id < 0) throw new RuntimeException("Failed to created widget bool");
    return intToBool(id);
  }
  public String semanticsTooltip() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipSemanticsTooltip not supported on web");
    return factories().RawTooltip_readBack_semanticsTooltip(nativeStruct);
  }
  public Duration hoverDelay() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("rawTooltipHoverDelay", this);
      return new Duration(__nid);
    }
    return factories().RawTooltip_readBack_hoverDelay(nativeStruct);
  }
  public Duration touchDelay() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("rawTooltipTouchDelay", this);
      return new Duration(__nid);
    }
    return factories().RawTooltip_readBack_touchDelay(nativeStruct);
  }
  public Duration dismissDelay() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("rawTooltipDismissDelay", this);
      return new Duration(__nid);
    }
    return factories().RawTooltip_readBack_dismissDelay(nativeStruct);
  }
  public boolean enableTapToDismiss() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipEnableTapToDismiss not supported on web");
    return factories().RawTooltip_readBack_enableTapToDismiss(nativeStruct);
  }
  public TooltipTriggerMode triggerMode() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipTriggerMode not supported on web");
    return factories().RawTooltip_readBack_triggerMode(nativeStruct);
  }
  public boolean enableFeedback() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipEnableFeedback not supported on web");
    return factories().RawTooltip_readBack_enableFeedback(nativeStruct);
  }
  public boolean ignorePointer() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipIgnorePointer not supported on web");
    return factories().RawTooltip_readBack_ignorePointer(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawTooltipChild not supported on web");
    return factories().RawTooltip_readBack_child(nativeStruct);
  }
  @Override
  public RawTooltip build() {
    return this;
  }
}
