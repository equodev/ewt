package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class StretchEffect extends StatelessWidget implements StretchEffectI {
  protected StretchEffect() {}
  StretchEffect(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget StretchEffect");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static StretchEffect stretchEffectStretchEffect(OptionalDouble stretchStrength, Axis axis, WidgetI child) {
    int id = factories().stretchEffectStretchEffect(stretchStrength,
      axis,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget StretchEffect");
    return new StretchEffect(id);
  }
  public static StretchEffectStretchEffectBuilder stretchEffect() {
    return StretchEffectStretchEffectBuilder.stretchEffectStretchEffect();
  }
  public double stretchStrength() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("stretchEffectStretchStrength not supported on web");
    return factories().StretchEffect_readBack_stretchStrength(nativeStruct);
  }
  public Axis axis() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("stretchEffectAxis not supported on web");
    return factories().StretchEffect_readBack_axis(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("stretchEffectChild not supported on web");
    return factories().StretchEffect_readBack_child(nativeStruct);
  }
  @Override
  public StretchEffect build() {
    return this;
  }
}
