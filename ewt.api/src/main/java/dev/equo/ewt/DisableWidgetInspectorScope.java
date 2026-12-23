package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DisableWidgetInspectorScope extends ProxyWidget implements DisableWidgetInspectorScopeI {
  protected DisableWidgetInspectorScope() {}
  DisableWidgetInspectorScope(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget DisableWidgetInspectorScope");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static DisableWidgetInspectorScope disableWidgetInspectorScopeDisableWidgetInspectorScope(@Builder.Parameter WidgetI child) {
    int id = factories().disableWidgetInspectorScopeDisableWidgetInspectorScope(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget DisableWidgetInspectorScope");
    return new DisableWidgetInspectorScope(id);
  }
  public static DisableWidgetInspectorScopeDisableWidgetInspectorScopeBuilder disableWidgetInspectorScope(WidgetI child) {
    return DisableWidgetInspectorScopeDisableWidgetInspectorScopeBuilder.disableWidgetInspectorScopeDisableWidgetInspectorScope(child);
  }
  @Override
  public DisableWidgetInspectorScope build() {
    return this;
  }
}
