package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class PreferredSize extends StatelessWidget implements PreferredSizeWidget, PreferredSizeI {
  protected PreferredSize() {}
  PreferredSize(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget PreferredSize");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static PreferredSize preferredSizePreferredSize(@Builder.Parameter SizeI preferredSize, @Builder.Parameter WidgetI child) {
    int id = factories().preferredSizePreferredSize(preferredSize.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget PreferredSize");
    return new PreferredSize(id);
  }
  public static PreferredSizePreferredSizeBuilder preferredSize(SizeI preferredSize, WidgetI child) {
    return PreferredSizePreferredSizeBuilder.preferredSizePreferredSize(preferredSize, child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("preferredSizeChild not supported on web");
    return factories().PreferredSize_readBack_child(nativeStruct);
  }
  public Size preferredSize() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("preferredSizePreferredSize", this);
      return new Size(__nid);
    }
    return factories().PreferredSize_readBack_preferredSize(nativeStruct);
  }
  @Override
  public PreferredSize build() {
    return this;
  }
}
