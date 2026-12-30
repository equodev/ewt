package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class MaterialBannerThemeData extends NativeObj.Base implements MaterialBannerThemeDataI {
  protected MaterialBannerThemeData() {}
  MaterialBannerThemeData(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerThemeData");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static MaterialBannerThemeData materialBannerThemeDataMaterialBannerThemeData(Optional<ColorI> backgroundColor, Optional<ColorI> surfaceTintColor, Optional<ColorI> shadowColor, Optional<ColorI> dividerColor, Optional<TextStyleI> contentTextStyle, OptionalDouble elevation, Optional<EdgeInsetsGeometryI> padding, Optional<EdgeInsetsGeometryI> leadingPadding) {
    int id = factories().materialBannerThemeDataMaterialBannerThemeData(backgroundColor.map(ColorI::build),
      surfaceTintColor.map(ColorI::build),
      shadowColor.map(ColorI::build),
      dividerColor.map(ColorI::build),
      contentTextStyle.map(TextStyleI::build),
      elevation,
      padding.map(EdgeInsetsGeometryI::build),
      leadingPadding.map(EdgeInsetsGeometryI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerThemeData");
    return new MaterialBannerThemeData(id);
  }
  public static MaterialBannerThemeDataMaterialBannerThemeDataBuilder materialBannerThemeData() {
    return MaterialBannerThemeDataMaterialBannerThemeDataBuilder.materialBannerThemeDataMaterialBannerThemeData();
  }
  public static MaterialBannerThemeData lerp(MaterialBannerThemeDataI a, MaterialBannerThemeDataI b, double t) {
    int id = factories().materialBannerThemeDataLerp(a.build(),
      b.build(),
      t);
    if (id <= 0) throw new RuntimeException("Failed to created widget MaterialBannerThemeData");
    return new MaterialBannerThemeData(id);
  }
  public Color backgroundColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeDataBackgroundColor", this);
      return new Color(__nid);
    }
    return factories().MaterialBannerThemeData_readBack_backgroundColor(nativeStruct);
  }
  public Color surfaceTintColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeDataSurfaceTintColor", this);
      return new Color(__nid);
    }
    return factories().MaterialBannerThemeData_readBack_surfaceTintColor(nativeStruct);
  }
  public Color shadowColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeDataShadowColor", this);
      return new Color(__nid);
    }
    return factories().MaterialBannerThemeData_readBack_shadowColor(nativeStruct);
  }
  public Color dividerColor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeDataDividerColor", this);
      return new Color(__nid);
    }
    return factories().MaterialBannerThemeData_readBack_dividerColor(nativeStruct);
  }
  public TextStyle contentTextStyle() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("materialBannerThemeDataContentTextStyle", this);
      return new TextStyle(__nid);
    }
    return factories().MaterialBannerThemeData_readBack_contentTextStyle(nativeStruct);
  }
  public double elevation() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("materialBannerThemeDataElevation not supported on web");
    return factories().MaterialBannerThemeData_readBack_elevation(nativeStruct);
  }
  public EdgeInsetsGeometry padding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("materialBannerThemeDataPadding not supported on web");
    return factories().MaterialBannerThemeData_readBack_padding(nativeStruct);
  }
  public EdgeInsetsGeometry leadingPadding() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("materialBannerThemeDataLeadingPadding not supported on web");
    return factories().MaterialBannerThemeData_readBack_leadingPadding(nativeStruct);
  }
  @Override
  public MaterialBannerThemeData build() {
    return this;
  }
}
