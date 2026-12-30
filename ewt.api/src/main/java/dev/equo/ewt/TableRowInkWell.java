package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TableRowInkWell extends InkResponse implements TableRowInkWellI {
  protected TableRowInkWell() {}
  TableRowInkWell(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TableRowInkWell");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static TableRowInkWell tableRowInkWellTableRowInkWell(Optional<WidgetI> child, Optional<Runnable> onTap, Optional<Runnable> onDoubleTap, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHighlightChanged, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onSecondaryTap, Optional<Consumer<TapDownDetails>> onSecondaryTapDown, Optional<ColorI> overlayColor) {
    int id = factories().tableRowInkWellTableRowInkWell(child.map(WidgetI::build),
      onTap,
      onDoubleTap,
      onLongPress,
      onHighlightChanged,
      onHover,
      onSecondaryTap,
      onSecondaryTapDown,
      overlayColor.map(ColorI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget TableRowInkWell");
    return new TableRowInkWell(id);
  }
  public static TableRowInkWellTableRowInkWellBuilder tableRowInkWell() {
    return TableRowInkWellTableRowInkWellBuilder.tableRowInkWellTableRowInkWell();
  }
  @Override
  public TableRowInkWell build() {
    return this;
  }
}
