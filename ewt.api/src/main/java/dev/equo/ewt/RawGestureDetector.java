package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class RawGestureDetector extends StatefulWidget implements RawGestureDetectorI {
  protected RawGestureDetector() {}
  RawGestureDetector(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget RawGestureDetector");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static RawGestureDetector rawGestureDetectorRawGestureDetector(Optional<WidgetI> child, Optional<HitTestBehavior> behavior, Optional<Boolean> excludeFromSemantics) {
    int id = factories().rawGestureDetectorRawGestureDetector(child.map(WidgetI::build),
      behavior,
      excludeFromSemantics);
    if (id <= 0) throw new RuntimeException("Failed to created widget RawGestureDetector");
    return new RawGestureDetector(id);
  }
  public static RawGestureDetectorRawGestureDetectorBuilder rawGestureDetector() {
    return RawGestureDetectorRawGestureDetectorBuilder.rawGestureDetectorRawGestureDetector();
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawGestureDetectorChild not supported on web");
    return factories().RawGestureDetector_readBack_child(nativeStruct);
  }
  public HitTestBehavior behavior() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawGestureDetectorBehavior not supported on web");
    return factories().RawGestureDetector_readBack_behavior(nativeStruct);
  }
  public boolean excludeFromSemantics() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("rawGestureDetectorExcludeFromSemantics not supported on web");
    return factories().RawGestureDetector_readBack_excludeFromSemantics(nativeStruct);
  }
  @Override
  public RawGestureDetector build() {
    return this;
  }
}
