package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoLinearActivityIndicator extends StatelessWidget implements CupertinoLinearActivityIndicatorI {
  protected CupertinoLinearActivityIndicator() {}
  CupertinoLinearActivityIndicator(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoLinearActivityIndicator");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoLinearActivityIndicator cupertinoLinearActivityIndicatorCupertinoLinearActivityIndicator(@Builder.Parameter double progress, OptionalDouble height, Optional<ColorI> color) {
    int id = factories().cupertinoLinearActivityIndicatorCupertinoLinearActivityIndicator(progress,
      height,
      color.map(ColorI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoLinearActivityIndicator");
    return new CupertinoLinearActivityIndicator(id);
  }
  public static CupertinoLinearActivityIndicatorCupertinoLinearActivityIndicatorBuilder cupertinoLinearActivityIndicator(double progress) {
    return CupertinoLinearActivityIndicatorCupertinoLinearActivityIndicatorBuilder.cupertinoLinearActivityIndicatorCupertinoLinearActivityIndicator(progress);
  }
  public double progress() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoLinearActivityIndicatorProgress not supported on web");
    return factories().CupertinoLinearActivityIndicator_readBack_progress(nativeStruct);
  }
  public double height() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("cupertinoLinearActivityIndicatorHeight not supported on web");
    return factories().CupertinoLinearActivityIndicator_readBack_height(nativeStruct);
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoLinearActivityIndicatorColor", this);
      return new Color(__nid);
    }
    return factories().CupertinoLinearActivityIndicator_readBack_color(nativeStruct);
  }
  @Override
  public CupertinoLinearActivityIndicator build() {
    return this;
  }
}
