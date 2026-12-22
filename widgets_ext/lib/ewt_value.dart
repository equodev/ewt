/// A plain value Java hands to a param typed by a type parameter:
/// `DropdownMenuItem.value` and `DropdownButtonFormField.initialValue`,
/// `Radio.value` and `groupValue`, `PopupMenuItem.value`, `Draggable.data`.
///
/// Flutter finds the selected item, the checked radio or the accepted drag by
/// comparing these values with `==`. Java builds its widgets again on every
/// build, and so its values: two `EwtValue`s are equal when their text is, so
/// the value a rebuild passes matches the one Flutter kept.
///
/// From Java: `EwtValue("large").build()`; the value a callback hands back is
/// an `EwtValue` too, and `text()` reads it.
///
/// Not annotated `@immutable`: the generator would give its Java class a native
/// struct, which an `EwtValue` that Flutter hands back to Java does not have.
class EwtValue {
  const EwtValue(this.text);

  final String text;

  @override
  bool operator ==(Object other) => other is EwtValue && other.text == text;

  @override
  int get hashCode => text.hashCode;

  @override
  String toString() => 'EwtValue($text)';
}

/// Companion of [EwtValue]: `text()` in Java, which reads any EwtValue, also one
/// Flutter hands back to Java through a callback.
class EwtValueMethods {
  static String text(EwtValue self) => self.text;
}
