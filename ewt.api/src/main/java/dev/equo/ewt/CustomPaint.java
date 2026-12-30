package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CustomPaint extends SingleChildRenderObjectWidget implements CustomPaintI {
  protected CustomPaint() {}
  CustomPaint(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CustomPaint");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CustomPaint customPaintCustomPaint(Optional<SizeI> size, Optional<Boolean> isComplex, Optional<Boolean> willChange, Optional<WidgetI> child) {
    int id = factories().customPaintCustomPaint(size.map(SizeI::build),
      isComplex,
      willChange,
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget CustomPaint");
    return new CustomPaint(id);
  }
  public static CustomPaintCustomPaintBuilder customPaint() {
    return CustomPaintCustomPaintBuilder.customPaintCustomPaint();
  }
  public Size size() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("customPaintSize", this);
      return new Size(__nid);
    }
    return factories().CustomPaint_readBack_size(nativeStruct);
  }
  public boolean isComplex() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("customPaintIsComplex not supported on web");
    return factories().CustomPaint_readBack_isComplex(nativeStruct);
  }
  public boolean willChange() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("customPaintWillChange not supported on web");
    return factories().CustomPaint_readBack_willChange(nativeStruct);
  }
  @Override
  public CustomPaint build() {
    return this;
  }
}
