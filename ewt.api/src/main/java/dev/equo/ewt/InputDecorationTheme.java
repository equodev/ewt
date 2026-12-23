package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class InputDecorationTheme extends InheritedTheme implements InputDecorationThemeI {
  protected InputDecorationTheme() {}
  InputDecorationTheme(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget InputDecorationTheme");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static InputDecorationTheme inputDecorationThemeInputDecorationTheme(Optional<TextStyleI> labelStyle, Optional<TextStyleI> floatingLabelStyle, Optional<TextStyleI> helperStyle, OptionalInt helperMaxLines, Optional<TextStyleI> hintStyle, Optional<DurationI> hintFadeDuration, OptionalInt hintMaxLines, Optional<TextStyleI> errorStyle, OptionalInt errorMaxLines, Optional<FloatingLabelBehavior> floatingLabelBehavior, Optional<Boolean> isDense, Optional<EdgeInsetsGeometryI> contentPadding, Optional<Boolean> isCollapsed, Optional<ColorI> iconColor, Optional<TextStyleI> prefixStyle, Optional<ColorI> prefixIconColor, Optional<BoxConstraintsI> prefixIconConstraints, Optional<TextStyleI> suffixStyle, Optional<ColorI> suffixIconColor, Optional<BoxConstraintsI> suffixIconConstraints, Optional<TextStyleI> counterStyle, Optional<Boolean> filled, Optional<ColorI> fillColor, Optional<BorderSideI> activeIndicatorBorder, Optional<BorderSideI> outlineBorder, Optional<ColorI> focusColor, Optional<ColorI> hoverColor, Optional<InputBorderI> errorBorder, Optional<InputBorderI> focusedBorder, Optional<InputBorderI> focusedErrorBorder, Optional<InputBorderI> disabledBorder, Optional<InputBorderI> enabledBorder, Optional<InputBorderI> border, Optional<Boolean> alignLabelWithHint, Optional<BoxConstraintsI> constraints, Optional<VisualDensityI> visualDensity, Optional<WidgetI> child) {
    int id = factories().inputDecorationThemeInputDecorationTheme(labelStyle.map(TextStyleI::build),
      floatingLabelStyle.map(TextStyleI::build),
      helperStyle.map(TextStyleI::build),
      helperMaxLines,
      hintStyle.map(TextStyleI::build),
      hintFadeDuration.map(DurationI::build),
      hintMaxLines,
      errorStyle.map(TextStyleI::build),
      errorMaxLines,
      floatingLabelBehavior,
      isDense,
      contentPadding.map(EdgeInsetsGeometryI::build),
      isCollapsed,
      iconColor.map(ColorI::build),
      prefixStyle.map(TextStyleI::build),
      prefixIconColor.map(ColorI::build),
      prefixIconConstraints.map(BoxConstraintsI::build),
      suffixStyle.map(TextStyleI::build),
      suffixIconColor.map(ColorI::build),
      suffixIconConstraints.map(BoxConstraintsI::build),
      counterStyle.map(TextStyleI::build),
      filled,
      fillColor.map(ColorI::build),
      activeIndicatorBorder.map(BorderSideI::build),
      outlineBorder.map(BorderSideI::build),
      focusColor.map(ColorI::build),
      hoverColor.map(ColorI::build),
      errorBorder.map(InputBorderI::build),
      focusedBorder.map(InputBorderI::build),
      focusedErrorBorder.map(InputBorderI::build),
      disabledBorder.map(InputBorderI::build),
      enabledBorder.map(InputBorderI::build),
      border.map(InputBorderI::build),
      alignLabelWithHint,
      constraints.map(BoxConstraintsI::build),
      visualDensity.map(VisualDensityI::build),
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget InputDecorationTheme");
    return new InputDecorationTheme(id);
  }
  public static InputDecorationThemeInputDecorationThemeBuilder inputDecorationTheme() {
    return InputDecorationThemeInputDecorationThemeBuilder.inputDecorationThemeInputDecorationTheme();
  }
  public TextStyle labelStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeLabelStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_labelStyle(nativeStruct);
  }
  public TextStyle floatingLabelStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeFloatingLabelStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_floatingLabelStyle(nativeStruct);
  }
  public TextStyle helperStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeHelperStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_helperStyle(nativeStruct);
  }
  public int helperMaxLines() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeHelperMaxLines not supported on web");
    return factories().InputDecorationTheme_readBack_helperMaxLines(nativeStruct);
  }
  public TextStyle hintStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeHintStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_hintStyle(nativeStruct);
  }
  public Duration hintFadeDuration() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeHintFadeDuration", this);
      return new Duration(__nid);
    }
    return factories().InputDecorationTheme_readBack_hintFadeDuration(nativeStruct);
  }
  public int hintMaxLines() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeHintMaxLines not supported on web");
    return factories().InputDecorationTheme_readBack_hintMaxLines(nativeStruct);
  }
  public TextStyle errorStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeErrorStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_errorStyle(nativeStruct);
  }
  public int errorMaxLines() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeErrorMaxLines not supported on web");
    return factories().InputDecorationTheme_readBack_errorMaxLines(nativeStruct);
  }
  public FloatingLabelBehavior floatingLabelBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeFloatingLabelBehavior not supported on web");
    return factories().InputDecorationTheme_readBack_floatingLabelBehavior(nativeStruct);
  }
  public boolean isDense() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeIsDense not supported on web");
    return factories().InputDecorationTheme_readBack_isDense(nativeStruct);
  }
  public EdgeInsetsGeometry contentPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeContentPadding not supported on web");
    return factories().InputDecorationTheme_readBack_contentPadding(nativeStruct);
  }
  public boolean isCollapsed() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeIsCollapsed not supported on web");
    return factories().InputDecorationTheme_readBack_isCollapsed(nativeStruct);
  }
  public Color iconColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeIconColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_iconColor(nativeStruct);
  }
  public TextStyle prefixStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemePrefixStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_prefixStyle(nativeStruct);
  }
  public Color prefixIconColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemePrefixIconColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_prefixIconColor(nativeStruct);
  }
  public BoxConstraints prefixIconConstraints() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemePrefixIconConstraints", this);
      return new BoxConstraints(__nid);
    }
    return factories().InputDecorationTheme_readBack_prefixIconConstraints(nativeStruct);
  }
  public TextStyle suffixStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeSuffixStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_suffixStyle(nativeStruct);
  }
  public Color suffixIconColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeSuffixIconColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_suffixIconColor(nativeStruct);
  }
  public BoxConstraints suffixIconConstraints() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeSuffixIconConstraints", this);
      return new BoxConstraints(__nid);
    }
    return factories().InputDecorationTheme_readBack_suffixIconConstraints(nativeStruct);
  }
  public TextStyle counterStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeCounterStyle", this);
      return new TextStyle(__nid);
    }
    return factories().InputDecorationTheme_readBack_counterStyle(nativeStruct);
  }
  public boolean filled() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeFilled not supported on web");
    return factories().InputDecorationTheme_readBack_filled(nativeStruct);
  }
  public Color fillColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeFillColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_fillColor(nativeStruct);
  }
  public BorderSide activeIndicatorBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeActiveIndicatorBorder", this);
      return new BorderSide(__nid);
    }
    return factories().InputDecorationTheme_readBack_activeIndicatorBorder(nativeStruct);
  }
  public BorderSide outlineBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeOutlineBorder", this);
      return new BorderSide(__nid);
    }
    return factories().InputDecorationTheme_readBack_outlineBorder(nativeStruct);
  }
  public Color focusColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeFocusColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_focusColor(nativeStruct);
  }
  public Color hoverColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeHoverColor", this);
      return new Color(__nid);
    }
    return factories().InputDecorationTheme_readBack_hoverColor(nativeStruct);
  }
  public InputBorder errorBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeErrorBorder not supported on web");
    return factories().InputDecorationTheme_readBack_errorBorder(nativeStruct);
  }
  public InputBorder focusedBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeFocusedBorder not supported on web");
    return factories().InputDecorationTheme_readBack_focusedBorder(nativeStruct);
  }
  public InputBorder focusedErrorBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeFocusedErrorBorder not supported on web");
    return factories().InputDecorationTheme_readBack_focusedErrorBorder(nativeStruct);
  }
  public InputBorder disabledBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeDisabledBorder not supported on web");
    return factories().InputDecorationTheme_readBack_disabledBorder(nativeStruct);
  }
  public InputBorder enabledBorder() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeEnabledBorder not supported on web");
    return factories().InputDecorationTheme_readBack_enabledBorder(nativeStruct);
  }
  public InputBorder border() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeBorder not supported on web");
    return factories().InputDecorationTheme_readBack_border(nativeStruct);
  }
  public boolean alignLabelWithHint() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("inputDecorationThemeAlignLabelWithHint not supported on web");
    return factories().InputDecorationTheme_readBack_alignLabelWithHint(nativeStruct);
  }
  public BoxConstraints constraints() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeConstraints", this);
      return new BoxConstraints(__nid);
    }
    return factories().InputDecorationTheme_readBack_constraints(nativeStruct);
  }
  public VisualDensity visualDensity() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("inputDecorationThemeVisualDensity", this);
      return new VisualDensity(__nid);
    }
    return factories().InputDecorationTheme_readBack_visualDensity(nativeStruct);
  }
  @Override
  public InputDecorationTheme build() {
    return this;
  }
}
