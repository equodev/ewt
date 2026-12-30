package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class MenuAcceleratorCallbackBinding extends InheritedWidget implements MenuAcceleratorCallbackBindingI {
  protected MenuAcceleratorCallbackBinding() {}
  MenuAcceleratorCallbackBinding(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget MenuAcceleratorCallbackBinding");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static MenuAcceleratorCallbackBinding menuAcceleratorCallbackBindingMenuAcceleratorCallbackBinding(Optional<Runnable> onInvoke, Optional<Boolean> hasSubmenu, WidgetI child) {
    int id = factories().menuAcceleratorCallbackBindingMenuAcceleratorCallbackBinding(onInvoke,
      hasSubmenu,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget MenuAcceleratorCallbackBinding");
    return new MenuAcceleratorCallbackBinding(id);
  }
  public static MenuAcceleratorCallbackBindingMenuAcceleratorCallbackBindingBuilder menuAcceleratorCallbackBinding() {
    return MenuAcceleratorCallbackBindingMenuAcceleratorCallbackBindingBuilder.menuAcceleratorCallbackBindingMenuAcceleratorCallbackBinding();
  }
  public static MenuAcceleratorCallbackBinding maybeOf(BuildContextI context) {
    int id = factories().menuAcceleratorCallbackBindingMaybeOf(context.build());
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget MenuAcceleratorCallbackBinding");
    return new MenuAcceleratorCallbackBinding(id);
  }
  public static MenuAcceleratorCallbackBinding of(BuildContextI context) {
    int id = factories().menuAcceleratorCallbackBindingOf(context.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget MenuAcceleratorCallbackBinding");
    return new MenuAcceleratorCallbackBinding(id);
  }
  public boolean hasSubmenu() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("menuAcceleratorCallbackBindingHasSubmenu not supported on web");
    return factories().MenuAcceleratorCallbackBinding_readBack_hasSubmenu(nativeStruct);
  }
  @Override
  public MenuAcceleratorCallbackBinding build() {
    return this;
  }
}
