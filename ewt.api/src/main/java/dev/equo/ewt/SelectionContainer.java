package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SelectionContainer extends StatefulWidget implements SelectionContainerI {
  protected SelectionContainer() {}
  SelectionContainer(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SelectionContainer");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SelectionContainer selectionContainerDisabled(@Builder.Parameter WidgetI child) {
    int id = factories().selectionContainerDisabled(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget SelectionContainer");
    return new SelectionContainer(id);
  }
  public static SelectionContainerDisabledBuilder disabled(WidgetI child) {
    return SelectionContainerDisabledBuilder.selectionContainerDisabled(child);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("selectionContainerChild not supported on web");
    return factories().SelectionContainer_readBack_child(nativeStruct);
  }
  @Override
  public SelectionContainer build() {
    return this;
  }
}
