package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ListTileTheme extends InheritedTheme implements ListTileThemeI {
  protected ListTileTheme() {}
  ListTileTheme(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ListTileTheme");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ListTileTheme listTileThemeListTileTheme(Optional<Boolean> dense, Optional<ShapeBorderI> shape, Optional<ListTileStyle> style, Optional<ColorI> selectedColor, Optional<ColorI> iconColor, Optional<ColorI> textColor, Optional<EdgeInsetsGeometryI> contentPadding, Optional<ColorI> tileColor, Optional<ColorI> selectedTileColor, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, Optional<ListTileControlAffinity> controlAffinity, WidgetI child) {
    int id = factories().listTileThemeListTileTheme(dense,
      shape.map(ShapeBorderI::build),
      style,
      selectedColor.map(ColorI::build),
      iconColor.map(ColorI::build),
      textColor.map(ColorI::build),
      contentPadding.map(EdgeInsetsGeometryI::build),
      tileColor.map(ColorI::build),
      selectedTileColor.map(ColorI::build),
      enableFeedback,
      horizontalTitleGap,
      minVerticalPadding,
      minLeadingWidth,
      controlAffinity,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget ListTileTheme");
    return new ListTileTheme(id);
  }
  public static ListTileThemeListTileThemeBuilder listTileTheme() {
    return ListTileThemeListTileThemeBuilder.listTileThemeListTileTheme();
  }
  public static Widget merge(WidgetI child) {
    var id = factories().listTileThemeMerge(Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      OptionalDouble.empty(),
      OptionalDouble.empty(),
      OptionalDouble.empty(),
      OptionalDouble.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget Widget");
    return new Widget(id) {};
  }
  public boolean dense() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeDense not supported on web");
    return factories().ListTileTheme_readBack_dense(nativeStruct);
  }
  public ShapeBorder shape() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeShape not supported on web");
    return factories().ListTileTheme_readBack_shape(nativeStruct);
  }
  public ListTileStyle style() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeStyle not supported on web");
    return factories().ListTileTheme_readBack_style(nativeStruct);
  }
  public Color selectedColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("listTileThemeSelectedColor", this);
      return new Color(__nid);
    }
    return factories().ListTileTheme_readBack_selectedColor(nativeStruct);
  }
  public Color iconColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("listTileThemeIconColor", this);
      return new Color(__nid);
    }
    return factories().ListTileTheme_readBack_iconColor(nativeStruct);
  }
  public Color textColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("listTileThemeTextColor", this);
      return new Color(__nid);
    }
    return factories().ListTileTheme_readBack_textColor(nativeStruct);
  }
  public EdgeInsetsGeometry contentPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeContentPadding not supported on web");
    return factories().ListTileTheme_readBack_contentPadding(nativeStruct);
  }
  public Color tileColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("listTileThemeTileColor", this);
      return new Color(__nid);
    }
    return factories().ListTileTheme_readBack_tileColor(nativeStruct);
  }
  public Color selectedTileColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("listTileThemeSelectedTileColor", this);
      return new Color(__nid);
    }
    return factories().ListTileTheme_readBack_selectedTileColor(nativeStruct);
  }
  public double horizontalTitleGap() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeHorizontalTitleGap not supported on web");
    return factories().ListTileTheme_readBack_horizontalTitleGap(nativeStruct);
  }
  public double minVerticalPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeMinVerticalPadding not supported on web");
    return factories().ListTileTheme_readBack_minVerticalPadding(nativeStruct);
  }
  public double minLeadingWidth() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeMinLeadingWidth not supported on web");
    return factories().ListTileTheme_readBack_minLeadingWidth(nativeStruct);
  }
  public boolean enableFeedback() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeEnableFeedback not supported on web");
    return factories().ListTileTheme_readBack_enableFeedback(nativeStruct);
  }
  public ListTileControlAffinity controlAffinity() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("listTileThemeControlAffinity not supported on web");
    return factories().ListTileTheme_readBack_controlAffinity(nativeStruct);
  }
  @Override
  public ListTileTheme build() {
    return this;
  }
}
