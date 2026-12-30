package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DeviceOrientationBuilder extends StatelessWidget implements DeviceOrientationBuilderI {
  protected DeviceOrientationBuilder() {}
  DeviceOrientationBuilder(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget DeviceOrientationBuilder");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static DeviceOrientationBuilder deviceOrientationBuilderDeviceOrientationBuilder(@Builder.Parameter BiFunction<BuildContext, Orientation, Widget> builder) {
    int id = factories().deviceOrientationBuilderDeviceOrientationBuilder(builder);
    if (id <= 0) throw new RuntimeException("Failed to created widget DeviceOrientationBuilder");
    return new DeviceOrientationBuilder(id);
  }
  public static DeviceOrientationBuilderDeviceOrientationBuilderBuilder deviceOrientationBuilder(BiFunction<BuildContext, Orientation, Widget> builder) {
    return DeviceOrientationBuilderDeviceOrientationBuilderBuilder.deviceOrientationBuilderDeviceOrientationBuilder(builder);
  }
  @Override
  public DeviceOrientationBuilder build() {
    return this;
  }
}
