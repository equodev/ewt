package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class UnmanagedRestorationScope extends InheritedWidget implements UnmanagedRestorationScopeI {
  protected UnmanagedRestorationScope() {}
  UnmanagedRestorationScope(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget UnmanagedRestorationScope");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static UnmanagedRestorationScope unmanagedRestorationScopeUnmanagedRestorationScope(@Builder.Parameter WidgetI child) {
    int id = factories().unmanagedRestorationScopeUnmanagedRestorationScope(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget UnmanagedRestorationScope");
    return new UnmanagedRestorationScope(id);
  }
  public static UnmanagedRestorationScopeUnmanagedRestorationScopeBuilder unmanagedRestorationScope(WidgetI child) {
    return UnmanagedRestorationScopeUnmanagedRestorationScopeBuilder.unmanagedRestorationScopeUnmanagedRestorationScope(child);
  }
  @Override
  public UnmanagedRestorationScope build() {
    return this;
  }
}
