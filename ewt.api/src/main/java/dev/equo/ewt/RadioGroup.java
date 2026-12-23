package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class RadioGroup<T> extends StatefulWidget implements RadioGroupI {
  protected RadioGroup() {}
  RadioGroup(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget RadioGroup");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static <T extends NativeObj> RadioGroup<T> radioGroupRadioGroup(Optional<NativeObj> groupValue, Consumer<NativeObj> onChanged, WidgetI child) {
    int id = factories().radioGroupRadioGroup(groupValue,
      onChanged,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget RadioGroup");
    return new RadioGroup(id);
  }
  public static <T extends NativeObj> RadioGroupRadioGroupBuilder<T> radioGroup() {
    return RadioGroupRadioGroupBuilder.radioGroupRadioGroup();
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("radioGroupChild not supported on web");
    return factories().RadioGroup_readBack_child(nativeStruct);
  }
  @Override
  public RadioGroup build() {
    return this;
  }
}
