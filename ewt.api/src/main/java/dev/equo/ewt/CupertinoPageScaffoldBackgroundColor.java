package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoPageScaffoldBackgroundColor extends InheritedWidget implements CupertinoPageScaffoldBackgroundColorI {
  protected CupertinoPageScaffoldBackgroundColor() {}
  CupertinoPageScaffoldBackgroundColor(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoPageScaffoldBackgroundColor");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoPageScaffoldBackgroundColor cupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColor(@Builder.Parameter WidgetI child, @Builder.Parameter ColorI color) {
    int id = factories().cupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColor(child.build(),
      color.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoPageScaffoldBackgroundColor");
    return new CupertinoPageScaffoldBackgroundColor(id);
  }
  public static CupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColorBuilder cupertinoPageScaffoldBackgroundColor(WidgetI child, ColorI color) {
    return CupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColorBuilder.cupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColor(child, color);
  }
  public static Color maybeOf(BuildContextI context) {
    var id = factories().cupertinoPageScaffoldBackgroundColorMaybeOf(context.build());
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget Color?");
    return new Color(id);
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoPageScaffoldBackgroundColorColor", this);
      return new Color(__nid);
    }
    return factories().CupertinoPageScaffoldBackgroundColor_readBack_color(nativeStruct);
  }
  @Override
  public CupertinoPageScaffoldBackgroundColor build() {
    return this;
  }
}
