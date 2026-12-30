package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class BottomNavigationBar extends StatefulWidget implements BottomNavigationBarI {
  protected BottomNavigationBar() {}
  BottomNavigationBar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget BottomNavigationBar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static BottomNavigationBar bottomNavigationBarBottomNavigationBar(@Builder.Parameter List<BottomNavigationBarItemI> items, Optional<Consumer<Integer>> onTap, OptionalInt currentIndex, OptionalDouble elevation, Optional<BottomNavigationBarType> type, Optional<ColorI> fixedColor, Optional<ColorI> backgroundColor, OptionalDouble iconSize, Optional<ColorI> selectedItemColor, Optional<ColorI> unselectedItemColor, Optional<IconThemeDataI> selectedIconTheme, Optional<IconThemeDataI> unselectedIconTheme, OptionalDouble selectedFontSize, OptionalDouble unselectedFontSize, Optional<TextStyleI> selectedLabelStyle, Optional<TextStyleI> unselectedLabelStyle, Optional<Boolean> showSelectedLabels, Optional<Boolean> showUnselectedLabels, Optional<Boolean> enableFeedback, Optional<BottomNavigationBarLandscapeLayout> landscapeLayout, Optional<Boolean> useLegacyColorScheme) {
    int id = factories().bottomNavigationBarBottomNavigationBar(items.stream().map(BottomNavigationBarItemI::build).collect(java.util.stream.Collectors.toList()),
      onTap,
      currentIndex,
      elevation,
      type,
      fixedColor.map(ColorI::build),
      backgroundColor.map(ColorI::build),
      iconSize,
      selectedItemColor.map(ColorI::build),
      unselectedItemColor.map(ColorI::build),
      selectedIconTheme.map(IconThemeDataI::build),
      unselectedIconTheme.map(IconThemeDataI::build),
      selectedFontSize,
      unselectedFontSize,
      selectedLabelStyle.map(TextStyleI::build),
      unselectedLabelStyle.map(TextStyleI::build),
      showSelectedLabels,
      showUnselectedLabels,
      enableFeedback,
      landscapeLayout,
      useLegacyColorScheme);
    if (id <= 0) throw new RuntimeException("Failed to created widget BottomNavigationBar");
    return new BottomNavigationBar(id);
  }
  public static BottomNavigationBarBottomNavigationBarBuilder bottomNavigationBar(List<BottomNavigationBarItemI> items) {
    return BottomNavigationBarBottomNavigationBarBuilder.bottomNavigationBarBottomNavigationBar(items);
  }
  public int currentIndex() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarCurrentIndex not supported on web");
    return factories().BottomNavigationBar_readBack_currentIndex(nativeStruct);
  }
  public double elevation() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarElevation not supported on web");
    return factories().BottomNavigationBar_readBack_elevation(nativeStruct);
  }
  public BottomNavigationBarType type() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarType not supported on web");
    return factories().BottomNavigationBar_readBack_type(nativeStruct);
  }
  public Color backgroundColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarBackgroundColor", this);
      return new Color(__nid);
    }
    return factories().BottomNavigationBar_readBack_backgroundColor(nativeStruct);
  }
  public double iconSize() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarIconSize not supported on web");
    return factories().BottomNavigationBar_readBack_iconSize(nativeStruct);
  }
  public Color selectedItemColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarSelectedItemColor", this);
      return new Color(__nid);
    }
    return factories().BottomNavigationBar_readBack_selectedItemColor(nativeStruct);
  }
  public Color unselectedItemColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarUnselectedItemColor", this);
      return new Color(__nid);
    }
    return factories().BottomNavigationBar_readBack_unselectedItemColor(nativeStruct);
  }
  public IconThemeData selectedIconTheme() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarSelectedIconTheme", this);
      return new IconThemeData(__nid);
    }
    return factories().BottomNavigationBar_readBack_selectedIconTheme(nativeStruct);
  }
  public IconThemeData unselectedIconTheme() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarUnselectedIconTheme", this);
      return new IconThemeData(__nid);
    }
    return factories().BottomNavigationBar_readBack_unselectedIconTheme(nativeStruct);
  }
  public TextStyle selectedLabelStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarSelectedLabelStyle", this);
      return new TextStyle(__nid);
    }
    return factories().BottomNavigationBar_readBack_selectedLabelStyle(nativeStruct);
  }
  public TextStyle unselectedLabelStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarUnselectedLabelStyle", this);
      return new TextStyle(__nid);
    }
    return factories().BottomNavigationBar_readBack_unselectedLabelStyle(nativeStruct);
  }
  public double selectedFontSize() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarSelectedFontSize not supported on web");
    return factories().BottomNavigationBar_readBack_selectedFontSize(nativeStruct);
  }
  public double unselectedFontSize() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarUnselectedFontSize not supported on web");
    return factories().BottomNavigationBar_readBack_unselectedFontSize(nativeStruct);
  }
  public boolean showUnselectedLabels() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarShowUnselectedLabels not supported on web");
    return factories().BottomNavigationBar_readBack_showUnselectedLabels(nativeStruct);
  }
  public boolean showSelectedLabels() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarShowSelectedLabels not supported on web");
    return factories().BottomNavigationBar_readBack_showSelectedLabels(nativeStruct);
  }
  public boolean enableFeedback() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarEnableFeedback not supported on web");
    return factories().BottomNavigationBar_readBack_enableFeedback(nativeStruct);
  }
  public BottomNavigationBarLandscapeLayout landscapeLayout() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarLandscapeLayout not supported on web");
    return factories().BottomNavigationBar_readBack_landscapeLayout(nativeStruct);
  }
  public boolean useLegacyColorScheme() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("bottomNavigationBarUseLegacyColorScheme not supported on web");
    return factories().BottomNavigationBar_readBack_useLegacyColorScheme(nativeStruct);
  }
  public Color fixedColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("bottomNavigationBarFixedColor", this);
      return new Color(__nid);
    }
    return factories().BottomNavigationBar_readBack_fixedColor(nativeStruct);
  }
  @Override
  public BottomNavigationBar build() {
    return this;
  }
}
