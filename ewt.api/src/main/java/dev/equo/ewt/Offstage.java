package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class Offstage extends SingleChildRenderObjectWidget implements OffstageI {
  protected Offstage() {}
  Offstage(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget Offstage");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static Offstage offstageOffstage(Optional<Boolean> offstage, Optional<WidgetI> child) {
    int id = factories().offstageOffstage(offstage,
      child.map(WidgetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget Offstage");
    return new Offstage(id);
  }
  public static OffstageOffstageBuilder createOffstage() {
    return OffstageOffstageBuilder.offstageOffstage();
  }
  public boolean offstage() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("offstageOffstage not supported on web");
    return factories().Offstage_readBack_offstage(nativeStruct);
  }
  @Override
  public Offstage build() {
    return this;
  }
}
