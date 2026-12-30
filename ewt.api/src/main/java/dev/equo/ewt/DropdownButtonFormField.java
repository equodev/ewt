package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DropdownButtonFormField<T> extends FormField<T> implements DropdownButtonFormFieldI {
  protected DropdownButtonFormField() {}
  DropdownButtonFormField(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget DropdownButtonFormField");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static <T extends NativeObj> DropdownButtonFormField<T> dropdownButtonFormFieldDropdownButtonFormField(Optional<List<DropdownMenuItemI>> items, Optional<Function<BuildContext, List<Widget>>> selectedItemBuilder, Optional<NativeObj> value, Optional<NativeObj> initialValue, Optional<WidgetI> hint, Optional<WidgetI> disabledHint, Optional<Consumer<NativeObj>> onChanged, Optional<Runnable> onTap, OptionalInt elevation, Optional<TextStyleI> style, Optional<WidgetI> icon, Optional<ColorI> iconDisabledColor, Optional<ColorI> iconEnabledColor, OptionalDouble iconSize, Optional<Boolean> isDense, Optional<Boolean> isExpanded, OptionalDouble itemHeight, Optional<ColorI> focusColor, Optional<Boolean> autofocus, Optional<ColorI> dropdownColor, Optional<InputDecorationI> decoration, Optional<Consumer<NativeObj>> onSaved, Optional<Function<NativeObj, String>> validator, Optional<BiFunction<BuildContext, String, Widget>> errorBuilder, Optional<String> forceErrorText, Optional<AutovalidateMode> autovalidateMode, OptionalDouble menuMaxHeight, Optional<Boolean> enableFeedback, Optional<AlignmentGeometryI> alignment, Optional<BorderRadiusI> borderRadius, Optional<EdgeInsetsGeometryI> padding, Optional<Boolean> barrierDismissible) {
    int id = factories().dropdownButtonFormFieldDropdownButtonFormField(items.map(i -> i.stream().map(DropdownMenuItemI::build).collect(java.util.stream.Collectors.toList())),
      selectedItemBuilder,
      value,
      initialValue,
      hint.map(WidgetI::build),
      disabledHint.map(WidgetI::build),
      onChanged,
      onTap,
      elevation,
      style.map(TextStyleI::build),
      icon.map(WidgetI::build),
      iconDisabledColor.map(ColorI::build),
      iconEnabledColor.map(ColorI::build),
      iconSize,
      isDense,
      isExpanded,
      itemHeight,
      focusColor.map(ColorI::build),
      autofocus,
      dropdownColor.map(ColorI::build),
      decoration.map(InputDecorationI::build),
      onSaved,
      validator,
      errorBuilder,
      forceErrorText,
      autovalidateMode,
      menuMaxHeight,
      enableFeedback,
      alignment.map(AlignmentGeometryI::build),
      borderRadius.map(BorderRadiusI::build),
      padding.map(EdgeInsetsGeometryI::build),
      barrierDismissible);
    if (id <= 0) throw new RuntimeException("Failed to created widget DropdownButtonFormField");
    return new DropdownButtonFormField(id);
  }
  public static <T extends NativeObj> DropdownButtonFormFieldDropdownButtonFormFieldBuilder<T> dropdownButtonFormField() {
    return DropdownButtonFormFieldDropdownButtonFormFieldBuilder.dropdownButtonFormFieldDropdownButtonFormField();
  }
  public InputDecoration decoration() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("dropdownButtonFormFieldDecoration", this);
      return new InputDecoration(__nid);
    }
    return factories().DropdownButtonFormField_readBack_decoration(nativeStruct);
  }
  public boolean barrierDismissible() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("dropdownButtonFormFieldBarrierDismissible not supported on web");
    return factories().DropdownButtonFormField_readBack_barrierDismissible(nativeStruct);
  }
  @Override
  public DropdownButtonFormField build() {
    return this;
  }
}
