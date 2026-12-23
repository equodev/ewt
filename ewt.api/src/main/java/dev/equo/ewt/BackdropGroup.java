package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class BackdropGroup extends InheritedWidget implements BackdropGroupI {
  protected BackdropGroup() {}
  BackdropGroup(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget BackdropGroup");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static BackdropGroup backdropGroupBackdropGroup(@Builder.Parameter WidgetI child) {
    int id = factories().backdropGroupBackdropGroup(child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget BackdropGroup");
    return new BackdropGroup(id);
  }
  public static BackdropGroupBackdropGroupBuilder backdropGroup(WidgetI child) {
    return BackdropGroupBackdropGroupBuilder.backdropGroupBackdropGroup(child);
  }
  public static BackdropGroup of(BuildContextI context) {
    int id = factories().backdropGroupOf(context.build());
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget BackdropGroup");
    return new BackdropGroup(id);
  }
  @Override
  public BackdropGroup build() {
    return this;
  }
}
