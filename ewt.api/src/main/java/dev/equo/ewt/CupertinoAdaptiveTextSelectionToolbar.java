package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoAdaptiveTextSelectionToolbar extends StatelessWidget implements CupertinoAdaptiveTextSelectionToolbarI {
  protected CupertinoAdaptiveTextSelectionToolbar() {}
  CupertinoAdaptiveTextSelectionToolbar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoAdaptiveTextSelectionToolbar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoAdaptiveTextSelectionToolbar cupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbar(Optional<List<WidgetI>> children, TextSelectionToolbarAnchorsI anchors) {
    int id = factories().cupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbar(children.map(i -> i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())),
      anchors.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoAdaptiveTextSelectionToolbar");
    return new CupertinoAdaptiveTextSelectionToolbar(id);
  }
  public static CupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbarBuilder cupertinoAdaptiveTextSelectionToolbar() {
    return CupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbarBuilder.cupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbar();
  }
  @Builder.Factory
  static CupertinoAdaptiveTextSelectionToolbar cupertinoAdaptiveTextSelectionToolbarButtonItems(Optional<List<ContextMenuButtonItemI>> buttonItems, TextSelectionToolbarAnchorsI anchors) {
    int id = factories().cupertinoAdaptiveTextSelectionToolbarButtonItems(buttonItems.map(i -> i.stream().map(ContextMenuButtonItemI::build).collect(java.util.stream.Collectors.toList())),
      anchors.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoAdaptiveTextSelectionToolbar");
    return new CupertinoAdaptiveTextSelectionToolbar(id);
  }
  public static CupertinoAdaptiveTextSelectionToolbarButtonItemsBuilder buttonItems() {
    return CupertinoAdaptiveTextSelectionToolbarButtonItemsBuilder.cupertinoAdaptiveTextSelectionToolbarButtonItems();
  }
  @Builder.Factory
  static CupertinoAdaptiveTextSelectionToolbar cupertinoAdaptiveTextSelectionToolbarEditable(@Builder.Parameter ClipboardStatus clipboardStatus, Optional<Runnable> onCopy, Optional<Runnable> onCut, Optional<Runnable> onPaste, Optional<Runnable> onSelectAll, Optional<Runnable> onLookUp, Optional<Runnable> onSearchWeb, Optional<Runnable> onShare, Optional<Runnable> onLiveTextInput, TextSelectionToolbarAnchorsI anchors) {
    int id = factories().cupertinoAdaptiveTextSelectionToolbarEditable(clipboardStatus,
      onCopy,
      onCut,
      onPaste,
      onSelectAll,
      onLookUp,
      onSearchWeb,
      onShare,
      onLiveTextInput,
      anchors.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoAdaptiveTextSelectionToolbar");
    return new CupertinoAdaptiveTextSelectionToolbar(id);
  }
  public static CupertinoAdaptiveTextSelectionToolbarEditableBuilder editable(ClipboardStatus clipboardStatus) {
    return CupertinoAdaptiveTextSelectionToolbarEditableBuilder.cupertinoAdaptiveTextSelectionToolbarEditable(clipboardStatus);
  }
  public TextSelectionToolbarAnchors anchors() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoAdaptiveTextSelectionToolbarAnchors", this);
      return new TextSelectionToolbarAnchors(__nid);
    }
    return factories().CupertinoAdaptiveTextSelectionToolbar_readBack_anchors(nativeStruct);
  }
  @Override
  public CupertinoAdaptiveTextSelectionToolbar build() {
    return this;
  }
}
