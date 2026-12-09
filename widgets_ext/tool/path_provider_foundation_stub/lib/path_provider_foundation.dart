// Pure-Dart stand-in for path_provider_foundation (macOS/iOS). See pubspec.yaml
// in this directory for the full rationale. In short: it registers itself as the
// PathProviderPlatform instance via `registerWith()` (invoked by the Dart plugin
// registrant Flutter generates from `dartPluginClass`), but ships NO native Swift
// plugin — so the macOS build links without CocoaPods/SPM. EwtMapView's tile layer
// DOES call it at runtime: flutter_map 8's built-in tile cache asks for the
// application cache directory, so the paths it needs are answered below.
import 'dart:io';

import 'package:path_provider_platform_interface/path_provider_platform_interface.dart';

/// Dart-only implementation of [PathProviderPlatform] for macOS/iOS.
///
/// Intentionally implements nothing: it exists so the macOS/iOS registrant has a
/// Dart class to register instead of a native plugin. All path methods fall back
/// to [PathProviderPlatform]'s `UnimplementedError` defaults, which is safe because
/// nothing in the EWT tree calls path_provider on macOS/iOS.
class PathProviderFoundation extends PathProviderPlatform {
  /// Registers this class as the default [PathProviderPlatform] instance.
  ///
  /// Called automatically by Flutter's generated Dart plugin registrant because
  /// the pubspec declares `dartPluginClass: PathProviderFoundation`.
  static void registerWith() {
    PathProviderPlatform.instance = PathProviderFoundation();
  }

  /// flutter_map 8's `NetworkTileProvider` caches tiles on disk by default and asks for this
  /// folder; left unimplemented, every tile failed and the map stayed a grey grid on macOS.
  @override
  Future<String?> getApplicationCachePath() async => _under('cache');

  @override
  Future<String?> getTemporaryPath() async => Directory.systemTemp.path;

  static String _under(String name) {
    final dir = Directory('${Directory.systemTemp.path}/ewt_$name');
    if (!dir.existsSync()) dir.createSync(recursive: true);
    return dir.path;
  }
}
