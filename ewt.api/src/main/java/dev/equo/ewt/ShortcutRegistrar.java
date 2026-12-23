package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ShortcutRegistrar extends StatefulWidget implements ShortcutRegistrarI {
  protected ShortcutRegistrar() {}
  ShortcutRegistrar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ShortcutRegistrar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ShortcutRegistrar shortcutRegistrarShortcutRegistrar(@Builder.Parameter WidgetI child) {
    int id = factories().shortcutRegistrarShortcutRegistrar(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget ShortcutRegistrar");
    return new ShortcutRegistrar(id);
  }
  public static ShortcutRegistrarShortcutRegistrarBuilder shortcutRegistrar(WidgetI child) {
    return ShortcutRegistrarShortcutRegistrarBuilder.shortcutRegistrarShortcutRegistrar(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("shortcutRegistrarChild not supported on web");
    return factories().ShortcutRegistrar_readBack_child(nativeStruct);
  }
  @Override
  public ShortcutRegistrar build() {
    return this;
  }
}
