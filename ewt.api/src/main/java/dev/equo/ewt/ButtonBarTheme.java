package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ButtonBarTheme extends InheritedWidget implements ButtonBarThemeI {
  protected ButtonBarTheme() {}
  ButtonBarTheme(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ButtonBarTheme");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ButtonBarTheme buttonBarThemeButtonBarTheme(@Builder.Parameter ButtonBarThemeDataI data, @Builder.Parameter WidgetI child) {
    int id = factories().buttonBarThemeButtonBarTheme(data.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget ButtonBarTheme");
    return new ButtonBarTheme(id);
  }
  public static ButtonBarThemeButtonBarThemeBuilder buttonBarTheme(ButtonBarThemeDataI data, WidgetI child) {
    return ButtonBarThemeButtonBarThemeBuilder.buttonBarThemeButtonBarTheme(data, child);
  }
  public static ButtonBarThemeData of(BuildContextI context) {
    int id = factories().buttonBarThemeOf(context.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget ButtonBarThemeData");
    return new ButtonBarThemeData(id);
  }
  public ButtonBarThemeData data() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("buttonBarThemeData", this);
      return new ButtonBarThemeData(__nid);
    }
    return factories().ButtonBarTheme_readBack_data(nativeStruct);
  }
  @Override
  public ButtonBarTheme build() {
    return this;
  }
}
