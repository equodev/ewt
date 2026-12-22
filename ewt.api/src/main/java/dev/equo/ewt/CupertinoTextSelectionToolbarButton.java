package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoTextSelectionToolbarButton extends StatefulWidget implements CupertinoTextSelectionToolbarButtonI {
  protected CupertinoTextSelectionToolbarButton() {}
  CupertinoTextSelectionToolbarButton(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoTextSelectionToolbarButton");
    this.nativeStruct = factories.takeLastStruct();
  }
  @Builder.Factory
  static CupertinoTextSelectionToolbarButton cupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButton(Optional<Runnable> onPressed, WidgetI child) {
    int id = factories.cupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButton(onPressed,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoTextSelectionToolbarButton");
    return new CupertinoTextSelectionToolbarButton(id);
  }
  public static CupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButtonBuilder cupertinoTextSelectionToolbarButton() {
    return CupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButtonBuilder.cupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButton();
  }
  @Builder.Factory
  static CupertinoTextSelectionToolbarButton cupertinoTextSelectionToolbarButtonText(Optional<Runnable> onPressed, Optional<String> text) {
    int id = factories.cupertinoTextSelectionToolbarButtonText(onPressed,
      text);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoTextSelectionToolbarButton");
    return new CupertinoTextSelectionToolbarButton(id);
  }
  public static CupertinoTextSelectionToolbarButtonTextBuilder createText() {
    return CupertinoTextSelectionToolbarButtonTextBuilder.cupertinoTextSelectionToolbarButtonText();
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoTextSelectionToolbarButtonChild not supported on web");
    return factories.CupertinoTextSelectionToolbarButton_readBack_child(nativeStruct);
  }
  public String text() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoTextSelectionToolbarButtonText not supported on web");
    return factories.CupertinoTextSelectionToolbarButton_readBack_text(nativeStruct);
  }
  @Override
  public CupertinoTextSelectionToolbarButton build() {
    return this;
  }
}
