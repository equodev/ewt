package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoUserInterfaceLevel extends InheritedWidget implements CupertinoUserInterfaceLevelI {
  protected CupertinoUserInterfaceLevel() {}
  CupertinoUserInterfaceLevel(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoUserInterfaceLevel");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoUserInterfaceLevel cupertinoUserInterfaceLevelCupertinoUserInterfaceLevel(@Builder.Parameter CupertinoUserInterfaceLevelData data, @Builder.Parameter WidgetI child) {
    int id = factories().cupertinoUserInterfaceLevelCupertinoUserInterfaceLevel(data,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoUserInterfaceLevel");
    return new CupertinoUserInterfaceLevel(id);
  }
  public static CupertinoUserInterfaceLevelCupertinoUserInterfaceLevelBuilder cupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData data, WidgetI child) {
    return CupertinoUserInterfaceLevelCupertinoUserInterfaceLevelBuilder.cupertinoUserInterfaceLevelCupertinoUserInterfaceLevel(data, child);
  }
  public static CupertinoUserInterfaceLevelData of(BuildContextI context) {
    var id = factories().cupertinoUserInterfaceLevelOf(context.build());
    if (id < 0) throw new RuntimeException("Failed to created widget CupertinoUserInterfaceLevelData");
    return CupertinoUserInterfaceLevelData.values()[id];
  }
  public static CupertinoUserInterfaceLevelData maybeOf(BuildContextI context) {
    var id = factories().cupertinoUserInterfaceLevelMaybeOf(context.build());
    if (id == -2) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget CupertinoUserInterfaceLevelData?");
    return CupertinoUserInterfaceLevelData.values()[id];
  }
  @Override
  public CupertinoUserInterfaceLevel build() {
    return this;
  }
}
