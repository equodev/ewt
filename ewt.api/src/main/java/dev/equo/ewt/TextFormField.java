package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TextFormField extends FormField<String> implements TextFormFieldI {
  protected TextFormField() {}
  TextFormField(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TextFormField");
    this.nativeStruct = factories.takeLastStruct();
  }
  @Builder.Factory
  static TextFormField textFormFieldTextFormField(Optional<NativeObj.I> groupId, Optional<String> initialValue, Optional<String> forceErrorText, Optional<InputDecorationI> decoration, Optional<TextCapitalization> textCapitalization, Optional<TextInputAction> textInputAction, Optional<TextStyleI> style, Optional<TextDirection> textDirection, Optional<TextAlign> textAlign, Optional<Boolean> autofocus, Optional<Boolean> readOnly, Optional<Boolean> showCursor, Optional<String> obscuringCharacter, Optional<Boolean> obscureText, Optional<Boolean> autocorrect, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType, Optional<Boolean> enableSuggestions, Optional<MaxLengthEnforcement> maxLengthEnforcement, OptionalInt maxLines, OptionalInt minLines, Optional<Boolean> expands, OptionalInt maxLength, Optional<Consumer<String>> onChanged, Optional<Runnable> onTap, Optional<Boolean> onTapAlwaysCalled, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerUpEvent>> onTapUpOutside, Optional<Runnable> onEditingComplete, Optional<Consumer<String>> onFieldSubmitted, Optional<Consumer<String>> onSaved, Optional<Function<String, String>> validator, Optional<BiFunction<BuildContext, String, Widget>> errorBuilder, Optional<Boolean> enabled, Optional<Boolean> ignorePointers, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<RadiusI> cursorRadius, Optional<ColorI> cursorColor, Optional<ColorI> cursorErrorColor, Optional<Brightness> keyboardAppearance, Optional<EdgeInsetsI> scrollPadding, Optional<Boolean> enableInteractiveSelection, Optional<Boolean> selectAllOnFocus, Optional<QuadFunction<BuildContext, Integer, Boolean, Integer, Widget>> buildCounter, Optional<List<String>> autofillHints, Optional<AutovalidateMode> autovalidateMode, Optional<String> restorationId, Optional<Boolean> enableIMEPersonalizedLearning, Optional<Boolean> cursorOpacityAnimates, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<DragStartBehavior> dragStartBehavior, Optional<Clip> clipBehavior, Optional<Boolean> scribbleEnabled, Optional<Boolean> stylusHandwritingEnabled, Optional<Boolean> canRequestFocus) {
    int id = factories.textFormFieldTextFormField(groupId.map(NativeObj.I::build),
      initialValue,
      forceErrorText,
      decoration.map(InputDecorationI::build),
      textCapitalization,
      textInputAction,
      style.map(TextStyleI::build),
      textDirection,
      textAlign,
      autofocus,
      readOnly,
      showCursor,
      obscuringCharacter,
      obscureText,
      autocorrect,
      smartDashesType,
      smartQuotesType,
      enableSuggestions,
      maxLengthEnforcement,
      maxLines,
      minLines,
      expands,
      maxLength,
      onChanged,
      onTap,
      onTapAlwaysCalled,
      onTapOutside,
      onTapUpOutside,
      onEditingComplete,
      onFieldSubmitted,
      onSaved,
      validator,
      errorBuilder,
      enabled,
      ignorePointers,
      cursorWidth,
      cursorHeight,
      cursorRadius.map(RadiusI::build),
      cursorColor.map(ColorI::build),
      cursorErrorColor.map(ColorI::build),
      keyboardAppearance,
      scrollPadding.map(EdgeInsetsI::build),
      enableInteractiveSelection,
      selectAllOnFocus,
      buildCounter,
      autofillHints,
      autovalidateMode,
      restorationId,
      enableIMEPersonalizedLearning,
      cursorOpacityAnimates,
      selectionHeightStyle,
      selectionWidthStyle,
      dragStartBehavior,
      clipBehavior,
      scribbleEnabled,
      stylusHandwritingEnabled,
      canRequestFocus);
    if (id <= 0) throw new RuntimeException("Failed to created widget TextFormField");
    return new TextFormField(id);
  }
  public static TextFormFieldTextFormFieldBuilder textFormField() {
    return TextFormFieldTextFormFieldBuilder.textFormFieldTextFormField();
  }
  @Override
  public TextFormField build() {
    return this;
  }
}
