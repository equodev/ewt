package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoFocusHalo extends StatefulWidget implements CupertinoFocusHaloI {
  protected CupertinoFocusHalo() {}
  CupertinoFocusHalo(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoFocusHalo");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoFocusHalo cupertinoFocusHaloWithRect(@Builder.Parameter WidgetI child) {
    int id = factories().cupertinoFocusHaloWithRect(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoFocusHalo");
    return new CupertinoFocusHalo(id);
  }
  public static CupertinoFocusHaloWithRectBuilder withRect(WidgetI child) {
    return CupertinoFocusHaloWithRectBuilder.cupertinoFocusHaloWithRect(child);
  }
  @Builder.Factory
  static CupertinoFocusHalo cupertinoFocusHaloWithRRect(@Builder.Parameter WidgetI child, @Builder.Parameter BorderRadiusGeometryI borderRadius) {
    int id = factories().cupertinoFocusHaloWithRRect(child.build(),
      borderRadius.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoFocusHalo");
    return new CupertinoFocusHalo(id);
  }
  public static CupertinoFocusHaloWithRRectBuilder withRRect(WidgetI child, BorderRadiusGeometryI borderRadius) {
    return CupertinoFocusHaloWithRRectBuilder.cupertinoFocusHaloWithRRect(child, borderRadius);
  }
  @Builder.Factory
  static CupertinoFocusHalo cupertinoFocusHaloWithRoundedSuperellipse(@Builder.Parameter WidgetI child, @Builder.Parameter BorderRadiusGeometryI borderRadius) {
    int id = factories().cupertinoFocusHaloWithRoundedSuperellipse(child.build(),
      borderRadius.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoFocusHalo");
    return new CupertinoFocusHalo(id);
  }
  public static CupertinoFocusHaloWithRoundedSuperellipseBuilder withRoundedSuperellipse(WidgetI child, BorderRadiusGeometryI borderRadius) {
    return CupertinoFocusHaloWithRoundedSuperellipseBuilder.cupertinoFocusHaloWithRoundedSuperellipse(child, borderRadius);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoFocusHaloChild not supported on web");
    return factories().CupertinoFocusHalo_readBack_child(nativeStruct);
  }
  @Override
  public CupertinoFocusHalo build() {
    return this;
  }
}
