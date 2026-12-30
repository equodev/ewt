package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoMenuDivider extends StatelessWidget implements CupertinoMenuDividerI {
  protected CupertinoMenuDivider() {}
  CupertinoMenuDivider(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuDivider");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoMenuDivider cupertinoMenuDividerCupertinoMenuDivider(Optional<ColorI> color) {
    int id = factories().cupertinoMenuDividerCupertinoMenuDivider(color.map(ColorI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoMenuDivider");
    return new CupertinoMenuDivider(id);
  }
  public static CupertinoMenuDividerCupertinoMenuDividerBuilder cupertinoMenuDivider() {
    return CupertinoMenuDividerCupertinoMenuDividerBuilder.cupertinoMenuDividerCupertinoMenuDivider();
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoMenuDividerColor", this);
      return new Color(__nid);
    }
    return factories().CupertinoMenuDivider_readBack_color(nativeStruct);
  }
  public static CupertinoDynamicColor kDefaultColor() {
    return CupertinoDynamicColor.withBrightness().color(Color.fromRGBO(0, 0, 0, 0.08).build()).darkColor(Color.fromRGBO(0, 0, 0, 0.16).build()).build();
  }
  private static double _kDividerHeight() {
    return 8.0;
  }
  @Override
  public CupertinoMenuDivider build() {
    return this;
  }
}
