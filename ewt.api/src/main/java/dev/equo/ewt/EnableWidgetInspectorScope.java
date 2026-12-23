package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class EnableWidgetInspectorScope extends ProxyWidget implements EnableWidgetInspectorScopeI {
  protected EnableWidgetInspectorScope() {}
  EnableWidgetInspectorScope(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget EnableWidgetInspectorScope");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static EnableWidgetInspectorScope enableWidgetInspectorScopeEnableWidgetInspectorScope(@Builder.Parameter WidgetI child) {
    int id = factories().enableWidgetInspectorScopeEnableWidgetInspectorScope(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget EnableWidgetInspectorScope");
    return new EnableWidgetInspectorScope(id);
  }
  public static EnableWidgetInspectorScopeEnableWidgetInspectorScopeBuilder enableWidgetInspectorScope(WidgetI child) {
    return EnableWidgetInspectorScopeEnableWidgetInspectorScopeBuilder.enableWidgetInspectorScopeEnableWidgetInspectorScope(child);
  }
  @Override
  public EnableWidgetInspectorScope build() {
    return this;
  }
}
