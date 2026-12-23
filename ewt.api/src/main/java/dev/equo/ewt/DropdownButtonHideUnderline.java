package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DropdownButtonHideUnderline extends InheritedWidget implements DropdownButtonHideUnderlineI {
  protected DropdownButtonHideUnderline() {}
  DropdownButtonHideUnderline(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget DropdownButtonHideUnderline");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static DropdownButtonHideUnderline dropdownButtonHideUnderlineDropdownButtonHideUnderline(@Builder.Parameter WidgetI child) {
    int id = factories().dropdownButtonHideUnderlineDropdownButtonHideUnderline(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget DropdownButtonHideUnderline");
    return new DropdownButtonHideUnderline(id);
  }
  public static DropdownButtonHideUnderlineDropdownButtonHideUnderlineBuilder dropdownButtonHideUnderline(WidgetI child) {
    return DropdownButtonHideUnderlineDropdownButtonHideUnderlineBuilder.dropdownButtonHideUnderlineDropdownButtonHideUnderline(child);
  }
  public static boolean at(BuildContextI context) {
    var id = factories().dropdownButtonHideUnderlineAt(context.build());
    if (id < 0) throw new RuntimeException("Failed to created widget bool");
    return intToBool(id);
  }
  @Override
  public DropdownButtonHideUnderline build() {
    return this;
  }
}
