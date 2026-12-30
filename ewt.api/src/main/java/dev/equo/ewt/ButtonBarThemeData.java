package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ButtonBarThemeData extends NativeObj.Base implements ButtonBarThemeDataI {
  protected ButtonBarThemeData() {}
  ButtonBarThemeData(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ButtonBarThemeData");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ButtonBarThemeData buttonBarThemeDataButtonBarThemeData(Optional<MainAxisAlignment> alignment, Optional<MainAxisSize> mainAxisSize, Optional<ButtonTextTheme> buttonTextTheme, OptionalDouble buttonMinWidth, OptionalDouble buttonHeight, Optional<EdgeInsetsGeometryI> buttonPadding, Optional<Boolean> buttonAlignedDropdown, Optional<ButtonBarLayoutBehavior> layoutBehavior, Optional<VerticalDirection> overflowDirection) {
    int id = factories().buttonBarThemeDataButtonBarThemeData(alignment,
      mainAxisSize,
      buttonTextTheme,
      buttonMinWidth,
      buttonHeight,
      buttonPadding.map(EdgeInsetsGeometryI::build),
      buttonAlignedDropdown,
      layoutBehavior,
      overflowDirection);
    if (id <= 0) throw new RuntimeException("Failed to created widget ButtonBarThemeData");
    return new ButtonBarThemeData(id);
  }
  public static ButtonBarThemeDataButtonBarThemeDataBuilder buttonBarThemeData() {
    return ButtonBarThemeDataButtonBarThemeDataBuilder.buttonBarThemeDataButtonBarThemeData();
  }
  public static ButtonBarThemeData lerp(ButtonBarThemeDataI a, ButtonBarThemeDataI b, double t) {
    int id = factories().buttonBarThemeDataLerp(a.build(),
      b.build(),
      t);
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget ButtonBarThemeData");
    return new ButtonBarThemeData(id);
  }
  public MainAxisAlignment alignment() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataAlignment not supported on web");
    return factories().ButtonBarThemeData_readBack_alignment(nativeStruct);
  }
  public MainAxisSize mainAxisSize() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataMainAxisSize not supported on web");
    return factories().ButtonBarThemeData_readBack_mainAxisSize(nativeStruct);
  }
  public ButtonTextTheme buttonTextTheme() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataButtonTextTheme not supported on web");
    return factories().ButtonBarThemeData_readBack_buttonTextTheme(nativeStruct);
  }
  public double buttonMinWidth() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataButtonMinWidth not supported on web");
    return factories().ButtonBarThemeData_readBack_buttonMinWidth(nativeStruct);
  }
  public double buttonHeight() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataButtonHeight not supported on web");
    return factories().ButtonBarThemeData_readBack_buttonHeight(nativeStruct);
  }
  public EdgeInsetsGeometry buttonPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataButtonPadding not supported on web");
    return factories().ButtonBarThemeData_readBack_buttonPadding(nativeStruct);
  }
  public boolean buttonAlignedDropdown() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataButtonAlignedDropdown not supported on web");
    return factories().ButtonBarThemeData_readBack_buttonAlignedDropdown(nativeStruct);
  }
  public ButtonBarLayoutBehavior layoutBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataLayoutBehavior not supported on web");
    return factories().ButtonBarThemeData_readBack_layoutBehavior(nativeStruct);
  }
  public VerticalDirection overflowDirection() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("buttonBarThemeDataOverflowDirection not supported on web");
    return factories().ButtonBarThemeData_readBack_overflowDirection(nativeStruct);
  }
  @Override
  public ButtonBarThemeData build() {
    return this;
  }
}
