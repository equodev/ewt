package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoMenuItem extends StatelessWidget implements CupertinoMenuItemI {
  protected CupertinoMenuItem() {}
  CupertinoMenuItem(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuItem");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoMenuItem cupertinoMenuItemCupertinoMenuItem(@Builder.Parameter WidgetI child, Optional<WidgetI> subtitle, Optional<WidgetI> leading, OptionalDouble leadingWidth, Optional<AlignmentGeometryI> leadingMidpointAlignment, Optional<WidgetI> trailing, OptionalDouble trailingWidth, Optional<AlignmentGeometryI> trailingMidpointAlignment, Optional<EdgeInsetsGeometryI> padding, Optional<BoxConstraintsI> constraints, Optional<Boolean> autofocus, Optional<Consumer<Boolean>> onFocusChange, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onPressed, Optional<BoxDecorationI> decoration, Optional<HitTestBehavior> behavior, Optional<Boolean> requestCloseOnActivate, Optional<Boolean> requestFocusOnHover, Optional<Boolean> isDestructiveAction) {
    int id = factories().cupertinoMenuItemCupertinoMenuItem(child.build(),
      subtitle.map(WidgetI::build),
      leading.map(WidgetI::build),
      leadingWidth,
      leadingMidpointAlignment.map(AlignmentGeometryI::build),
      trailing.map(WidgetI::build),
      trailingWidth,
      trailingMidpointAlignment.map(AlignmentGeometryI::build),
      padding.map(EdgeInsetsGeometryI::build),
      constraints.map(BoxConstraintsI::build),
      autofocus,
      onFocusChange,
      onHover,
      onPressed,
      decoration.map(BoxDecorationI::build),
      behavior,
      requestCloseOnActivate,
      requestFocusOnHover,
      isDestructiveAction);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuItem");
    return new CupertinoMenuItem(id);
  }
  public static CupertinoMenuItemCupertinoMenuItemBuilder cupertinoMenuItem(WidgetI child) {
    return CupertinoMenuItemCupertinoMenuItemBuilder.cupertinoMenuItemCupertinoMenuItem(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemChild not supported on web");
    return factories().CupertinoMenuItem_readBack_child(nativeStruct);
  }
  public EdgeInsetsGeometry padding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemPadding not supported on web");
    return factories().CupertinoMenuItem_readBack_padding(nativeStruct);
  }
  public Widget leading() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemLeading not supported on web");
    return factories().CupertinoMenuItem_readBack_leading(nativeStruct);
  }
  public Widget trailing() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemTrailing not supported on web");
    return factories().CupertinoMenuItem_readBack_trailing(nativeStruct);
  }
  public Widget subtitle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemSubtitle not supported on web");
    return factories().CupertinoMenuItem_readBack_subtitle(nativeStruct);
  }
  public boolean requestFocusOnHover() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemRequestFocusOnHover not supported on web");
    return factories().CupertinoMenuItem_readBack_requestFocusOnHover(nativeStruct);
  }
  public boolean autofocus() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemAutofocus not supported on web");
    return factories().CupertinoMenuItem_readBack_autofocus(nativeStruct);
  }
  public HitTestBehavior behavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemBehavior not supported on web");
    return factories().CupertinoMenuItem_readBack_behavior(nativeStruct);
  }
  public boolean requestCloseOnActivate() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemRequestCloseOnActivate not supported on web");
    return factories().CupertinoMenuItem_readBack_requestCloseOnActivate(nativeStruct);
  }
  public boolean isDestructiveAction() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemIsDestructiveAction not supported on web");
    return factories().CupertinoMenuItem_readBack_isDestructiveAction(nativeStruct);
  }
  public double leadingWidth() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemLeadingWidth not supported on web");
    return factories().CupertinoMenuItem_readBack_leadingWidth(nativeStruct);
  }
  public double trailingWidth() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemTrailingWidth not supported on web");
    return factories().CupertinoMenuItem_readBack_trailingWidth(nativeStruct);
  }
  public AlignmentGeometry leadingMidpointAlignment() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemLeadingMidpointAlignment not supported on web");
    return factories().CupertinoMenuItem_readBack_leadingMidpointAlignment(nativeStruct);
  }
  public AlignmentGeometry trailingMidpointAlignment() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoMenuItemTrailingMidpointAlignment not supported on web");
    return factories().CupertinoMenuItem_readBack_trailingMidpointAlignment(nativeStruct);
  }
  public BoxConstraints constraints() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMenuItemConstraints", this);
      return new BoxConstraints(__nid);
    }
    return factories().CupertinoMenuItem_readBack_constraints(nativeStruct);
  }
  private static CupertinoDynamicColor _kDefaultTextColor() {
    return CupertinoDynamicColor.withBrightness().color(Color.from(0.96, 0, 0, 0).build()).darkColor(Color.from(0.96, 1, 1, 1).build()).build();
  }
  private static CupertinoDynamicColor _kDefaultSubtitleTextColor() {
    return CupertinoDynamicColor.withBrightness().color(Color.from(0.55, 0, 0, 0).build()).darkColor(Color.from(0.4, 1, 1, 1).build()).build();
  }
  private static int _kDefaultMaxLines() {
    return 2;
  }
  private static int _kDefaultLargeTextModeMaxLines() {
    return 100;
  }
  private static TextStyle _kLeadingDefaultTextStyle() {
    return TextStyle.textStyle().fontSize(15).fontWeight(FontWeight.w600()).build();
  }
  private static IconThemeData _kLeadingDefaultIconTheme() {
    return IconThemeData.iconThemeData().size(15).weight(600).applyTextScaling(true).build();
  }
  private static TextStyle _kTrailingDefaultTextStyle() {
    return TextStyle.textStyle().fontSize(21).build();
  }
  private static IconThemeData _kTrailingDefaultIconTheme() {
    return IconThemeData.iconThemeData().size(21).applyTextScaling(true).build();
  }
  @Override
  public CupertinoMenuItem build() {
    return this;
  }
}
