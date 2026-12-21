import 'package:flutter/widgets.dart';

/// Companion for `Size`. Exposes `width`/`height` (declared on the
/// `OffsetBase` superclass, so not picked up by the generator's own struct
/// emission). Without it Java can pass a `Size` on but never read it.
class SizeMethods {
  static double width(Size self) => self.width;
  static double height(Size self) => self.height;
}
