package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoDesktopTextSelectionToolbarButton extends StatefulWidget implements CupertinoDesktopTextSelectionToolbarButtonI {
  protected CupertinoDesktopTextSelectionToolbarButton() {}
  CupertinoDesktopTextSelectionToolbarButton(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbarButton");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoDesktopTextSelectionToolbarButton cupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButton(Optional<Runnable> onPressed, WidgetI child) {
    int id = factories().cupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButton(onPressed,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbarButton");
    return new CupertinoDesktopTextSelectionToolbarButton(id);
  }
  public static CupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButtonBuilder cupertinoDesktopTextSelectionToolbarButton() {
    return CupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButtonBuilder.cupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButton();
  }
  @Builder.Factory
  static CupertinoDesktopTextSelectionToolbarButton cupertinoDesktopTextSelectionToolbarButtonText(Optional<Runnable> onPressed, Optional<String> text) {
    int id = factories().cupertinoDesktopTextSelectionToolbarButtonText(onPressed,
      text);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbarButton");
    return new CupertinoDesktopTextSelectionToolbarButton(id);
  }
  public static CupertinoDesktopTextSelectionToolbarButtonTextBuilder createText() {
    return CupertinoDesktopTextSelectionToolbarButtonTextBuilder.cupertinoDesktopTextSelectionToolbarButtonText();
  }
  @Builder.Factory
  static CupertinoDesktopTextSelectionToolbarButton cupertinoDesktopTextSelectionToolbarButtonButtonItem(@Builder.Parameter ContextMenuButtonItemI buttonItem) {
    int id = factories().cupertinoDesktopTextSelectionToolbarButtonButtonItem(buttonItem.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbarButton");
    return new CupertinoDesktopTextSelectionToolbarButton(id);
  }
  public static CupertinoDesktopTextSelectionToolbarButtonButtonItemBuilder buttonItem(ContextMenuButtonItemI buttonItem) {
    return CupertinoDesktopTextSelectionToolbarButtonButtonItemBuilder.cupertinoDesktopTextSelectionToolbarButtonButtonItem(buttonItem);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoDesktopTextSelectionToolbarButtonChild not supported on web");
    return factories().CupertinoDesktopTextSelectionToolbarButton_readBack_child(nativeStruct);
  }
  public ContextMenuButtonItem buttonItem() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoDesktopTextSelectionToolbarButtonButtonItem", this);
      return new ContextMenuButtonItem(__nid);
    }
    return factories().CupertinoDesktopTextSelectionToolbarButton_readBack_buttonItem(nativeStruct);
  }
  public String text() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoDesktopTextSelectionToolbarButtonText not supported on web");
    return factories().CupertinoDesktopTextSelectionToolbarButton_readBack_text(nativeStruct);
  }
  @Override
  public CupertinoDesktopTextSelectionToolbarButton build() {
    return this;
  }
}
