part of 'factories.dart';

/// Runtime forwarder consumed by generator-emitted FFI adapters. Mirrors
/// the generator spec `SizeMethods`.
class SizeMethods {
  static double width(Size self) => self.width;
  static double height(Size self) => self.height;
}
