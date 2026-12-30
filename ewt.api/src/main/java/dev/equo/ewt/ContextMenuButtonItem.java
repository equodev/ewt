package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ContextMenuButtonItem extends NativeObj.Base implements ContextMenuButtonItemI {
  protected ContextMenuButtonItem() {}
  ContextMenuButtonItem(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ContextMenuButtonItem");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ContextMenuButtonItem contextMenuButtonItemContextMenuButtonItem(Optional<Runnable> onPressed, Optional<ContextMenuButtonType> type, Optional<String> label) {
    int id = factories().contextMenuButtonItemContextMenuButtonItem(onPressed,
      type,
      label);
    if (id <= 0) throw new RuntimeException("Failed to created widget ContextMenuButtonItem");
    return new ContextMenuButtonItem(id);
  }
  public static ContextMenuButtonItemContextMenuButtonItemBuilder contextMenuButtonItem() {
    return ContextMenuButtonItemContextMenuButtonItemBuilder.contextMenuButtonItemContextMenuButtonItem();
  }
  public String label() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("contextMenuButtonItemLabel not supported on web");
    return factories().ContextMenuButtonItem_readBack_label(nativeStruct);
  }
  public ContextMenuButtonType type() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("contextMenuButtonItemType not supported on web");
    return factories().ContextMenuButtonItem_readBack_type(nativeStruct);
  }
  @Override
  public ContextMenuButtonItem build() {
    return this;
  }
}
