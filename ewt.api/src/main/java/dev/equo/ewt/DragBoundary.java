package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DragBoundary extends InheritedWidget implements DragBoundaryI {
  protected DragBoundary() {}
  DragBoundary(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget DragBoundary");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static DragBoundary dragBoundaryDragBoundary(@Builder.Parameter WidgetI child) {
    int id = factories().dragBoundaryDragBoundary(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget DragBoundary");
    return new DragBoundary(id);
  }
  public static DragBoundaryDragBoundaryBuilder dragBoundary(WidgetI child) {
    return DragBoundaryDragBoundaryBuilder.dragBoundaryDragBoundary(child);
  }
  @Override
  public DragBoundary build() {
    return this;
  }
}
