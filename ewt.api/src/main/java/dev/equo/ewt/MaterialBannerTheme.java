package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class MaterialBannerTheme extends InheritedTheme implements MaterialBannerThemeI {
  protected MaterialBannerTheme() {}
  MaterialBannerTheme(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerTheme");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static MaterialBannerTheme materialBannerThemeMaterialBannerTheme(Optional<MaterialBannerThemeDataI> data, WidgetI child) {
    int id = factories().materialBannerThemeMaterialBannerTheme(data.map(MaterialBannerThemeDataI::build),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerTheme");
    return new MaterialBannerTheme(id);
  }
  public static MaterialBannerThemeMaterialBannerThemeBuilder materialBannerTheme() {
    return MaterialBannerThemeMaterialBannerThemeBuilder.materialBannerThemeMaterialBannerTheme();
  }
  public static MaterialBannerThemeData of(BuildContextI context) {
    int id = factories().materialBannerThemeOf(context.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerThemeData");
    return new MaterialBannerThemeData(id);
  }
  public MaterialBannerThemeData data() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeData", this);
      return new MaterialBannerThemeData(__nid);
    }
    return factories().MaterialBannerTheme_readBack_data(nativeStruct);
  }
  @Override
  public MaterialBannerTheme build() {
    return this;
  }
}
