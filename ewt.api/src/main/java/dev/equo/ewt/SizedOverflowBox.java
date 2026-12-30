package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SizedOverflowBox extends SingleChildRenderObjectWidget implements SizedOverflowBoxI {
  protected SizedOverflowBox() {}
  SizedOverflowBox(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SizedOverflowBox");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SizedOverflowBox sizedOverflowBoxSizedOverflowBox(@Builder.Parameter SizeI size, Optional<AlignmentGeometryI> alignment, Optional<WidgetI> child) {
    int id = factories().sizedOverflowBoxSizedOverflowBox(size.build(),
      alignment.map(AlignmentGeometryI::build),
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget SizedOverflowBox");
    return new SizedOverflowBox(id);
  }
  public static SizedOverflowBoxSizedOverflowBoxBuilder sizedOverflowBox(SizeI size) {
    return SizedOverflowBoxSizedOverflowBoxBuilder.sizedOverflowBoxSizedOverflowBox(size);
  }
  public AlignmentGeometry alignment() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sizedOverflowBoxAlignment not supported on web");
    return factories().SizedOverflowBox_readBack_alignment(nativeStruct);
  }
  public Size size() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("sizedOverflowBoxSize", this);
      return new Size(__nid);
    }
    return factories().SizedOverflowBox_readBack_size(nativeStruct);
  }
  @Override
  public SizedOverflowBox build() {
    return this;
  }
}
