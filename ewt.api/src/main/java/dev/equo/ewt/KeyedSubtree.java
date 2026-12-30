package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class KeyedSubtree extends StatelessWidget implements KeyedSubtreeI {
  protected KeyedSubtree() {}
  KeyedSubtree(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget KeyedSubtree");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static KeyedSubtree keyedSubtreeKeyedSubtree(@Builder.Parameter WidgetI child) {
    int id = factories().keyedSubtreeKeyedSubtree(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget KeyedSubtree");
    return new KeyedSubtree(id);
  }
  public static KeyedSubtreeKeyedSubtreeBuilder keyedSubtree(WidgetI child) {
    return KeyedSubtreeKeyedSubtreeBuilder.keyedSubtreeKeyedSubtree(child);
  }
  @Builder.Factory
  static KeyedSubtree keyedSubtreeWrap(@Builder.Parameter WidgetI child, @Builder.Parameter int childIndex) {
    int id = factories().keyedSubtreeWrap(child.build(),
      childIndex);
    if (id <= 0) throw new RuntimeException("Failed to created widget KeyedSubtree");
    return new KeyedSubtree(id);
  }
  public static KeyedSubtreeWrapBuilder wrap(WidgetI child, int childIndex) {
    return KeyedSubtreeWrapBuilder.keyedSubtreeWrap(child, childIndex);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("keyedSubtreeChild not supported on web");
    return factories().KeyedSubtree_readBack_child(nativeStruct);
  }
  @Override
  public KeyedSubtree build() {
    return this;
  }
}
