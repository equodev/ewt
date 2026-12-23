package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ClipPath extends SingleChildRenderObjectWidget implements ClipPathI {
  protected ClipPath() {}
  ClipPath(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ClipPath");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ClipPath clipPathClipPath(Optional<Clip> clipBehavior, Optional<WidgetI> child) {
    int id = factories().clipPathClipPath(clipBehavior,
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget ClipPath");
    return new ClipPath(id);
  }
  public static ClipPathClipPathBuilder clipPath() {
    return ClipPathClipPathBuilder.clipPathClipPath();
  }
  public static Widget shape(ShapeBorderI shape) {
    var id = factories().clipPathShape(shape.build(),
      Optional.empty(),
      Optional.empty());
    if (id <= 0) throw new RuntimeException("Failed to created widget Widget");
    return new Widget(id) {};
  }
  public Clip clipBehavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("clipPathClipBehavior not supported on web");
    return factories().ClipPath_readBack_clipBehavior(nativeStruct);
  }
  @Override
  public ClipPath build() {
    return this;
  }
}
