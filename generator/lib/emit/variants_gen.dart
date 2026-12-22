// generator/lib/emit/variants_gen.dart
//
// Emits per-widget variant catalogs into the test source tree so the native
// render test suite can consume them via WidgetVariantsRegistry.allVariants().
//
// For each widget in generation_index.dart the emitter writes:
//   ewt.api/src/test/java/dev/equo/ewt/support/variants/<Widget>Variants.java
//
// It also writes:
//   ewt.api/src/test/java/dev/equo/ewt/support/variants/WidgetVariantsRegistry.java
//
// This file is a standalone library (not a `part of gen.dart`) so that it can
// import type_samples.dart without pulling in all of gen.dart.

import 'dart:io';
import 'package:analyzer/dart/element/element.dart';
import 'package:analyzer/dart/element/nullability_suffix.dart';
import 'package:analyzer/dart/element/type.dart';
import 'package:generator/gen.dart';

import '../constructor_constraints.dart';
import '../contextual_scaffolds.dart';
import '../type_samples.dart';
import '../report/gen_trace.dart';

// ---------------------------------------------------------------------------
// Deny-list (Task 4.4 will remove this; see issue #43)
// ---------------------------------------------------------------------------
const _deferred = {'SubmenuButton', 'PopupMenuButton', 'DragTarget',
  // CarouselView.weighted takes `List<int> flexWeights` — variants emitter
  // writes `List.<intI>of(1)` (primitive boxed as `intI` — no such class) and
  // `.weighted()` isn't in the generated Immutables surface either.
  'CarouselView'};

// ---------------------------------------------------------------------------
// Per-widget factory deny-list. Some Flutter factories are only valid under
// contracts the emitter cannot express through the type system:
//
//   * `DefaultTextStyle.fallback` / `DefaultSelectionStyle.fallback`:
//     sentinel-only factories used inside `InheritedTheme`, asserting on
//     mount ("cannot be incorporated into the widget tree").
//
//   * `MaterialApp.router` / `CupertinoApp.router`: dev-mode `assert`s
//     require `routerDelegate != null || routerConfig != null`. Both are
//     declared nullable at field level, so the emitter cannot detect the
//     XOR-required constraint from types alone and generates variants
//     with both null. In release mode the assert is a no-op, so the
//     ctor initialiser `navigatorObservers = null` survives to
//     `_MaterialAppState._buildWidgetApp`, which dereferences
//     `widget.navigatorObservers!` and crashes. This is issue #44
//     territory (XOR-required detection); until that lands, skipping
//     the factory is the correct behaviour.
// ---------------------------------------------------------------------------
const _factoryDenyList = <String>{
  'DefaultTextStyle.fallback',
  'DefaultSelectionStyle.fallback',
  'MaterialApp.router',
  'CupertinoApp.router',
  // These load a URL, and the suite has no network to serve one: the load
  // fails asynchronously, so the variant passes or fails depending on when
  // the error lands.
  'Image.network',
  'FadeInImage.assetNetwork',
};

// ---------------------------------------------------------------------------
// Widgets that cannot be mounted on their own with what EWT exposes today.
// Each entry says what is missing; remove it when that lands.
// ---------------------------------------------------------------------------
const _notMountable = <String, String>{
  // Reads `widget.animation!` in initState; the animation is injected by
  // ScaffoldMessenger.showSnackBar, so a SnackBar placed in the tree as a
  // plain child (which is all a variant can do) cannot work.
  'SnackBar': 'only mountable through ScaffoldMessenger.showSnackBar',
  // Needs onGenerateRoute or pages; EWT exposes no Route / Page types yet
  // (docs/gen_structure.md, deferred widgets).
  'Navigator': 'needs Route / Page types EWT does not generate yet',
  // Applies TableCellParentData, so it must sit in a Table, which is not
  // generated yet (TableColumnWidth; docs/gen_structure.md).
  'TableCell': 'needs Table, which EWT does not generate yet',
};

// ---------------------------------------------------------------------------
// Params that make a widget lay out to nothing when set to the listed value,
// so a zero-size render is the correct outcome and not evidence that the
// widget failed to mount. Key: `Widget.factory.param`; a variant that leaves
// the param unset is judged by its default (third field).
// ---------------------------------------------------------------------------
const _collapsingParams = <String, ({String value, bool isDefault})>{
  // An offstage sliver has zero geometry, and `offstage` defaults to true.
  'SliverOffstage.sliverOffstage.offstage': (value: 'true', isDefault: true),
  // An animated sliver list starts with `initialItemCount` items, 0 by
  // default, and no item has no extent.
  'SliverAnimatedList.sliverAnimatedList.initialItemCount': (value: '0', isDefault: true),
  'SliverAnimatedGrid.sliverAnimatedGrid.initialItemCount': (value: '0', isDefault: true),
  // A builder grid of no items has no extent.
  'SliverGrid.builder.itemCount': (value: '0', isDefault: false),
};

/// Param names that state an extent of the widget itself: set to zero, the
/// widget is zero in that axis by request.
final _extentParam = RegExp(r'^(width|height|size|extent|dimension)$|(Width|Height|Extent|Dimension)$');

// ---------------------------------------------------------------------------
// Optional params the widget dereferences at runtime without asserting on
// them in the constructor, so no constraint can be read from the source.
// Key: `Widget.factory`. Every variant of that factory sets these.
// ---------------------------------------------------------------------------
const _runtimeRequiredParams = <String, Set<String>>{
  // `required this.text` on a `String?` field: nullable in the signature, but
  // with it null the button falls back to `buttonItem!`, which `.text` never
  // sets.
  'CupertinoTextSelectionToolbarButton.text': {'text'},
  'CupertinoDesktopTextSelectionToolbarButton.text': {'text'},
  // _WidgetsAppState.build: with no home/routes/onGenerateRoute it takes the
  // builder-only path and dereferences `widget.builder!`.
  'CupertinoApp.cupertinoApp': {'home'},
  // CupertinoTabView._onUnknownRoute dereferences `widget.onUnknownRoute!`
  // when neither `builder` nor `routes` resolves the initial route.
  'CupertinoTabView.cupertinoTabView': {'builder'},
};

// ---------------------------------------------------------------------------
// Non-widget and helper classes that should not get variant files
// ---------------------------------------------------------------------------
const _nonWidgetClasses = {
  // gesture / event detail classes (not renderable)
  'TapDownDetails', 'TapUpDetails', 'TapMoveDetails', 'LongPressDownDetails',
  'LongPressStartDetails', 'LongPressMoveUpdateDetails', 'LongPressEndDetails',
  'DragDownDetails', 'DragStartDetails', 'DragUpdateDetails', 'DragEndDetails',
  'ScaleStartDetails', 'ScaleUpdateDetails', 'ScaleEndDetails',
  'ForcePressDetails', 'DraggableDetails', 'DragTargetDetails',
  'PointerDownEvent', 'PointerUpEvent', 'PointerEnterEvent', 'PointerExitEvent',
  'PointerHoverEvent',
  // abstract/infrastructure
  'Widget', 'BuildContext', 'RenderObject', 'RenderBox',
  'StackParentData', 'FlexParentData',
  'TickerProvider', 'NavigatorState',
  // User-subclassable bases emitted by SubclassGen – not concrete widgets
  'SubState', 'SubStatefulWidget', 'SubStatelessWidget', 'SubAnimatedState',
  // companion-only classes
  'AnimationControllerMethods', 'SubAnimatedStateMethods',
  'TapDownDetailsMethods', 'TapUpDetailsMethods', 'TapMoveDetailsMethods',
  'LongPressDownDetailsMethods', 'LongPressStartDetailsMethods',
  'LongPressMoveUpdateDetailsMethods', 'LongPressEndDetailsMethods',
  'DragDownDetailsMethods', 'DragStartDetailsMethods', 'DragUpdateDetailsMethods',
  'DragEndDetailsMethods', 'ScaleStartDetailsMethods', 'ScaleUpdateDetailsMethods',
  'ScaleEndDetailsMethods', 'ForcePressDetailsMethods', 'DraggableDetailsMethods',
  'PointerEventMethods', 'OffsetMethods', 'SizeMethods',
  // abstract type hierarchies that have no concrete factory
  'Curve', 'Animation', 'Animatable', 'Listenable',
  'InlineSpan',
  // misc value objects
  'Velocity', 'Offset', 'Color', 'EdgeInsets', 'BorderRadius', 'Border',
  'BorderSide', 'BoxShadow', 'BoxConstraints', 'BoxDecoration', 'Radius',
  'Alignment', 'AlignmentDirectional', 'TextStyle', 'TextSpan', 'Duration',
  'IconData', 'FontWeight', 'TextDecoration', 'Curves',
  // date/time value objects
  'DateTime', 'TimeOfDay',
  // colors
  'Colors', 'MaterialColor', 'MaterialAccentColor',
  // theme value objects
  'ThemeData', 'ColorScheme', 'TextTheme', 'VisualDensity', 'Durations',
  // FFI infrastructure
  'ImageFilter', 'ColorFilter',
  // math/utility
  'Cubic', 'ThreePointCubic', 'ElasticOutCurve', 'ElasticInCurve',
  'ElasticInOutCurve', 'CurvedAnimation', 'AnimatedBuilder',
  // icons constant classes
  'Icons', 'CupertinoIcons',
  // non-renderable data classes
  'InputDecoration', 'OutlineInputBorder', 'RoundedRectangleBorder',
  'BottomNavigationBarItem', 'DataColumn', 'DataRow', 'DataCell',
  'NavigationRailDestination', 'ExpansionPanel', 'ExpansionPanelRadio',
  'DropdownMenuEntry',
  // ShapeBorder subclasses (build() returns a ShapeBorder, not a Widget)
  'CircleBorder', 'StadiumBorder', 'BeveledRectangleBorder',
  'ContinuousRectangleBorder', 'LinearBorder', 'StarBorder',
  // abstract / mixin
  'AnimationController',
};

// ---------------------------------------------------------------------------
// Local sample overrides — correct the committed type_samples.dart values that
// produce invalid Java, and add explicit null-skips for types not in EWT.
// A value of null means "no sample available for this type".
// ---------------------------------------------------------------------------
const _sampleOverrides = <String, String?>{
  // Widget → EWT.SizedBox() via static import. A tiny 1×1 SizedBox is enough
  // to give the enclosing widget-under-test a positive layout extent — a
  // dimension-less SizedBox contributes 0 to its parent's paint extent and
  // fails the harness's `w>0 && h>0` check when the widget-under-test IS the
  // enclosing Sliver / Positioned / Container that derives its size from the
  // child.
  'Widget': 'SizedBox().width(1.0).height(1.0).build()',

  // Icon.builder() does not exist; use the real factory
  'Icon': 'Icon.icon(IconData(0xe000).build()).build()',

  // A code point the bundled MaterialIcons font has a glyph for; the
  // type-level int sample (1) is a control character.
  'IconData': 'IconData(0xe000).fontFamily("MaterialIcons").build()',

  // TextStyle.builder() does not exist; use real factory
  'TextStyle': 'TextStyle.textStyle().build()',

  // TextSpan.builder() does not exist; use real factory
  'TextSpan': 'TextSpan.textSpan().build()',

  // Duration.milliseconds() does not exist as a static; use the builder
  'Duration': 'Duration.duration().milliseconds(200).build()',

  // BoxDecoration.builder() does not exist
  'BoxDecoration': 'BoxDecoration.boxDecoration().build()',
  'Decoration': 'BoxDecoration.boxDecoration().build()',

  // BoxConstraints.builder() does not exist
  'BoxConstraints': 'BoxConstraints.boxConstraints().build()',

  // Alignment.center is a method call, not a field
  'AlignmentGeometry': 'Alignment.center()',
  'Alignment': 'Alignment.center()',

  // Curves.linear is a method call, not a field
  'Curve': 'Curves.linear()',

  // ValueKey does not exist in EWT; Key params just get skipped
  'Key': null,

  // Rect, AssetImage, TextInputType, ImageProvider do not exist in EWT
  'Rect': null,
  'AssetImage': null,
  'ImageProvider': null,
  'TextInputType': null,

  // ShapeBorder/OutlinedBorder — correct to real factory
  'ShapeBorder': 'RoundedRectangleBorder.roundedRectangleBorder().build()',
  'OutlinedBorder': 'RoundedRectangleBorder.roundedRectangleBorder().build()',

  // These types do not exist in EWT — no sample
  'ScrollPhysics': null,
  'ScrollController': null,
  'TextEditingController': null,
  'FocusNode': null,
  'ButtonStyle': null,
  'Animation': null,

  // InputDecoration.builder() doesn't exist; use real factory
  'InputDecoration': 'InputDecoration.inputDecoration().build()',

  'ImageFilter': 'ImageFilter.blur().build()',
  'InlineSpan': 'TextSpan.textSpan().text("hello").build()',
  'ExpansionPanel': 'ExpansionPanel.expansionPanel('
      '(_a0, _a1) -> SizedBox().width(1.0).height(1.0).build(), '
      'SizedBox().width(1.0).height(1.0).build()).build()',
};

const _keyedItemBuilder =
    '(_a0, _a1) -> KeyedSubtree.wrap(SizedBox().width(1.0).height(1.0).build(), _a1).build()';

// ---------------------------------------------------------------------------
// Per-widget/param sample overrides, for params whose type-level sample is
// invalid for that widget. Key format: `Widget.factory.param`. A null value
// leaves the param unset.
// ---------------------------------------------------------------------------
const _sampleParamOverrides = <String, String?>{
  // Both bars need at least two items to lay out.
  'BottomNavigationBar.bottomNavigationBar.items': 'List.<BottomNavigationBarItemI>of('
      'BottomNavigationBarItem.bottomNavigationBarItem(SizedBox().width(1.0).height(1.0).build()).label("a").build(), '
      'BottomNavigationBarItem.bottomNavigationBarItem(SizedBox().width(1.0).height(1.0).build()).label("b").build())',
  'CupertinoTabBar.cupertinoTabBar.items': 'List.<BottomNavigationBarItemI>of('
      'BottomNavigationBarItem.bottomNavigationBarItem(SizedBox().width(1.0).height(1.0).build()).label("a").build(), '
      'BottomNavigationBarItem.bottomNavigationBarItem(SizedBox().width(1.0).height(1.0).build()).label("b").build())',

  // An overlay with no entries has no child to take its size from.
  'Overlay.overlay.alwaysSizeToContent': 'false',

  // A reorderable list reads every item's key (`item.key!`); Java has no Key,
  // so each item is wrapped in KeyedSubtree.wrap, which keys it by index.
  'ReorderableList.reorderableList.itemBuilder': _keyedItemBuilder,
  'SliverReorderableList.sliverReorderableList.itemBuilder': _keyedItemBuilder,
  'ReorderableListView.builder.itemBuilder': _keyedItemBuilder,
  'ReorderableListView.reorderableListView.children':
      'List.<WidgetI>of(KeyedSubtree.wrap(SizedBox().width(1.0).height(1.0).build(), 0).build())',

  // A validator that answers "valid" with null, run on the first build: the
  // null Java returns has to reach Flutter as null. A forced error text would
  // keep Flutter from calling it.
  'DropdownButtonFormField.dropdownButtonFormField.validator': '(_a0) -> null',
  'DropdownButtonFormField.dropdownButtonFormField.autovalidateMode': 'AutovalidateMode.always',
  'DropdownButtonFormField.dropdownButtonFormField.forceErrorText': null,
  'CupertinoTextFormFieldRow.cupertinoTextFormFieldRow.validator': '(_a0) -> null',
  'CupertinoTextFormFieldRow.cupertinoTextFormFieldRow.autovalidateMode': 'AutovalidateMode.always',

  // Without a painter, which Java cannot give yet, CustomPaint asserts
  // !isComplex && !willChange.
  'CustomPaint.customPaint.isComplex': 'false',
  'CustomPaint.customPaint.willChange': 'false',

  // The radio list casts every child to ExpansionPanelRadio.
  'ExpansionPanelList.radio.children': 'List.<ExpansionPanelI>of('
      'ExpansionPanelRadio.expansionPanelRadio(Color(0xff0000ff).build(), '
      '(_a0, _a1) -> SizedBox().width(1.0).height(1.0).build(), '
      'SizedBox().width(1.0).height(1.0).build()).build())',

  // The type-level double sample gives min == max == value, and the render
  // object divides by (max - min).
  'CupertinoSlider.cupertinoSlider.min': '0.0',

  // An asset the example bundle really ships (flutter_map declares it), so
  // the image loads instead of failing after the frame. `package` would
  // prefix the key with a package that does not exist.
  'Image.asset.name': _bundledImageAsset,
  'Image.asset.package': null,

  // Read as the complete set of defaults (`chipDefaults.showCheckmark!`),
  // which a sampled ChipThemeData with nothing set is not.
  'RawChip.rawChip.defaultProperties': null,

  // The header builder's widgets are laid out as slivers of the outer scroll
  // view; the type-level Widget sample is a box.
  'NestedScrollView.nestedScrollView.headerSliverBuilder': '(_a0, _a1) -> List.of('
      'SliverToBoxAdapter.sliverToBoxAdapter().child(SizedBox().width(1.0).height(1.0).build()).build())',

  // ListBody needs an unbounded main axis and a bounded cross axis; its
  // scaffold is a vertical scroll view, so only the default vertical axis
  // can be laid out.
  'ListBody.listBody.mainAxis': null,

  // The type-level double sample (1.0) asks for a line per pixel: about two
  // thousand strokes on the test window, which is seconds of software GL on
  // CI. Flutter's own default spacing draws the same grid at a real density.
  'GridPaper.gridPaper.interval': '100.0',
};

const _bundledImageAsset = '"packages/flutter_map/lib/assets/flutter_map_logo.png"';

const _boundaryOverrides = <String, String?>{
  // Widget boundary — use same 1×1 SizedBox as sample so layout-extent
  // checks pass for slivers / Positioned / any parent whose size follows
  // the child.
  'Widget': 'SizedBox().width(1.0).height(1.0).build()',
  'Icon': 'Icon.icon(IconData(0xe000).build()).build()',
  'TextStyle': 'TextStyle.textStyle().build()',
  'TextSpan': 'TextSpan.textSpan().build()',
  'Duration': 'Duration.duration().build()',
  'BoxDecoration': 'BoxDecoration.boxDecoration().build()',
  'Decoration': 'BoxDecoration.boxDecoration().build()',
  'BoxConstraints': 'BoxConstraints.boxConstraints().build()',
  'AlignmentGeometry': 'Alignment.center()',
  'Alignment': 'Alignment.center()',
  'Curve': 'Curves.linear()',
  'Key': null,
  'Rect': null,
  'AssetImage': null,
  'ImageProvider': null,
  'TextInputType': null,
  'ShapeBorder': 'RoundedRectangleBorder.roundedRectangleBorder().build()',
  'OutlinedBorder': 'RoundedRectangleBorder.roundedRectangleBorder().build()',
  'ScrollPhysics': null,
  'ScrollController': null,
  'TextEditingController': null,
  'FocusNode': null,
  'ButtonStyle': null,
  'Animation': null,
  'InputDecoration': 'InputDecoration.inputDecoration().build()',
  'ImageFilter': 'ImageFilter.blur().build()',
  'InlineSpan': 'TextSpan.textSpan().text("").build()',
};

// ---------------------------------------------------------------------------
// Per-widget/param boundary overrides
//
// Type-level boundaries (0, 0.0, "", first-enum) are safe for most params but
// violate widget-specific invariants on a few (e.g. GridView asserts
// childAspectRatio > 0 and would otherwise ~/ 0 during layout). There is no
// automated way to derive these limits — Flutter encodes them as runtime
// `assert()` statements which the Dart analyzer does not expose — so this
// table is hand-curated. Key format: `Widget.factory.param`. A null value
// skips the param from the boundary chain entirely.
// ---------------------------------------------------------------------------
const _boundaryParamOverrides = <String, String?>{
  'GridView.count.childAspectRatio': '1.0',
  'GridView.extent.childAspectRatio': '1.0',
  'GridView.count.crossAxisCount': '1',
  'GridView.extent.maxCrossAxisExtent': '1.0',

  // Positioned* / AnimatedPositioned*: the type-level double boundary (0.0)
  // for `width`/`height` produces a 0-sized child inside the Stack scaffold,
  // failing the harness's `width > 0` / `height > 0` render assertion. Force
  // a small positive value so boundary variants still render measurable.
  'Positioned.positioned.width': '1.0',
  'Positioned.positioned.height': '1.0',
  'Positioned.directional.width': '1.0',
  'Positioned.directional.height': '1.0',
  'PositionedDirectional.positionedDirectional.width': '1.0',
  'PositionedDirectional.positionedDirectional.height': '1.0',
  'AnimatedPositioned.animatedPositioned.width': '1.0',
  'AnimatedPositioned.animatedPositioned.height': '1.0',
  'AnimatedPositionedDirectional.animatedPositionedDirectional.width': '1.0',
  'AnimatedPositionedDirectional.animatedPositionedDirectional.height': '1.0',

  // Expanded / Flexible / Spacer: flex=0 collapses the flex child to 0 in the
  // Row scaffold, failing the size assertion. Force flex=1 for boundary.
  'Expanded.expanded.flex': '1',
  'Flexible.flexible.flex': '1',
  'Spacer.spacer.flex': '1',

  // Slider / CupertinoSlider divisions: the type-level int? boundary is 0,
  // but Flutter's `_RenderSlider.describeSemanticsConfiguration` computes
  // `1.0 / divisions!` when non-null → 1.0 / 0 == Infinity, and the semantic
  // conversion later calls `.toInt()` on it → `UnsupportedError: Infinity or
  // NaN toInt`. Force 1 (Flutter's documented minimum: "divisions >= 1 if
  // provided") so the setter is still exercised with a legit value.
  'Slider.slider.divisions': '1',
  'Slider.adaptive.divisions': '1',
  'CupertinoSlider.cupertinoSlider.divisions': '1',

  // Asserts height > 0, which the release-mode native run does not check.
  'CupertinoLinearActivityIndicator.cupertinoLinearActivityIndicator.height': '1.0',

  // Asserts `minuteInterval > 0 && 60 % minuteInterval == 0` (and the same for
  // seconds) and `itemExtent > 0`: with 0 the minute column divides by zero
  // and the wheel turns a scroll offset into NaN.
  'CupertinoTimerPicker.cupertinoTimerPicker.minuteInterval': '1',
  'CupertinoTimerPicker.cupertinoTimerPicker.secondInterval': '1',
  'CupertinoTimerPicker.cupertinoTimerPicker.itemExtent': '1.0',

  // A lazily built sliver with no items has no extent, and the harness
  // requires the widget under test to have a size.
  'SliverList.builder.itemCount': '1',
  'SliverList.separated.itemCount': '1',
  'SliverFixedExtentList.builder.itemCount': '1',
  'SliverPrototypeExtentList.builder.itemCount': '1',

  // SliverAppBar height fields: the type-level double boundary (0.0) collapses
  // the sliver's main-axis extent to 0 (also trips Flutter's
  // `collapsedHeight >= toolbarHeight` assert in debug), failing the size
  // assertion. Skip these params (null → drop the setter) so each constructor's
  // documented defaults (kToolbarHeight for `.sliverAppBar`, Material 3
  // scroll-under configs for `.medium` / `.large`) keep the header renderable.
  'SliverAppBar.sliverAppBar.toolbarHeight': null,
  'SliverAppBar.sliverAppBar.collapsedHeight': null,
  'SliverAppBar.sliverAppBar.expandedHeight': null,
  'SliverAppBar.medium.collapsedHeight': null,
  'SliverAppBar.medium.expandedHeight': null,
  'SliverAppBar.large.collapsedHeight': null,
  'SliverAppBar.large.expandedHeight': null,

  // SliverGrid.count/extent childAspectRatio: type-level 0.0 boundary trips
  // `SliverGridRegularTileLayout` division-by-zero (child extent = usable /
  // (crossAxisCount * childAspectRatio)) → children lay out to 0 width.
  // Force 1.0 for the boundary so the grid still tiles a measurable cell,
  // mirroring the existing `GridView.count.childAspectRatio` override.
  'SliverGrid.count.childAspectRatio': '1.0',
  'SliverGrid.extent.childAspectRatio': '1.0',

  // See _sampleParamOverrides: max must stay above min, and ListBody's
  // scaffold only fits the vertical axis.
  'CupertinoSlider.cupertinoSlider.max': '1.0',
  'ListBody.listBody.mainAxis': null,
  'Image.asset.package': null,
};

// ---------------------------------------------------------------------------
// Main emitter class
// ---------------------------------------------------------------------------
class VariantsEmitter {
  /// [generated] is every class EWT generates a Java builder for. A param
  /// typed as one of them can be sampled by calling that builder, so the
  /// hand-written sample tables only need the types this cannot build.
  ///
  /// [positionalNames] answers which params the Java factory of a param list
  /// takes positionally (`Params.positionalNames`). Variants call that
  /// factory, so they must not decide it on their own: a param the factory
  /// keeps and the samples lack (`RadioGroup.groupValue`, a `T?`) moves the
  /// end of the required run.
  ///
  /// [supportedType] is the generator's own rule for a param type
  /// (`Types.supportsQuietly`). A callback the Java builder has is one it
  /// supports; the variants sample it with an untyped lambda, whatever its
  /// param types are.
  VariantsEmitter(
      [Iterable<ClassElement> generated = const [],
      List<String> Function(List<FormalParameterElement>)? positionalNames,
      Set<String> Function(ClassElement)? javaGetterNames,
      bool Function(DartType)? supportedType])
      : _generated = {for (final c in generated) c.name!: c},
        _positionalNames = positionalNames,
        _javaGetterNames = javaGetterNames,
        _supportedType = supportedType ?? ((_) => false);

  /// Whether the Java builder has a param of this type; see the constructor.
  final bool Function(DartType) _supportedType;

  /// The getters the Java class of a widget has (`WidgetGen.javaGetterNames`),
  /// which decide the name of a no-argument factory (`inClassFactoryName`).
  final Set<String> Function(ClassElement)? _javaGetterNames;

  final List<String> Function(List<FormalParameterElement>)? _positionalNames;

  final Map<String, ClassElement> _generated;
  final Map<String, String?> _generatedSamples = {};

  final TypeSamples _samples = TypeSamples();

  // Accumulates entries for WidgetVariantsRegistry
  final List<_RegistryEntry> _registryEntries = [];

  // Concrete widgets that ended up with no variant, with why.
  final Map<String, String> _uncovered = {};

  // Target directory (relative to generator/ working dir)
  static const _outDir =
      '../ewt.api/src/test/java/dev/equo/ewt/support/variants';

  // ---------------------------------------------------------------------------
  // Entry points
  // ---------------------------------------------------------------------------

  /// Emit a `<Widget>Variants.java` for the given widget class. Skips:
  ///   - non-widget / infrastructure classes
  ///   - deferred widgets (deny-list)
  ///   - widgets whose required params have no sample value
  ///
  /// A concrete widget that gets no variant is recorded with the reason, and
  /// the registry lists it so the suite reports it as skipped instead of
  /// leaving it out of the count.
  void emitForWidget(ClassElement dartClass) {
    final name = dartClass.name!;
    final outcome = GenTrace.current?.variantsFor(name);

    // Skip non-widget infrastructure
    if (_nonWidgetClasses.contains(name)) {
      outcome?.status = 'infra';
      return;
    }

    // Abstract classes without factory constructors won't have emittable factories
    // (except abstract factory hosts like ImageFilter/ColorFilter — skip those too
    // since they're value objects, not widgets).
    if (dartClass.isAbstract) {
      outcome?.status = 'abstract';
      return;
    }

    final reasons = <String>[];
    void skip(String reason, {String? factory, String? missingSample}) {
      stderr.writeln('variants: $name — $reason');
      reasons.add(reason);
      if (factory != null && missingSample != null) outcome?.noSample[factory] = missingSample;
    }

    final emitted = _emitVariants(dartClass, skip);
    final isWidget = dartClass.allSupertypes.any((s) => s.element.name == 'Widget');
    if (!emitted && isWidget && !name.startsWith('_')) {
      _uncovered[name] = reasons.isEmpty ? 'no public constructor' : reasons.join('; ');
    }
    if (outcome != null) {
      outcome.status = emitted
          ? 'emitted'
          : _uncovered.containsKey(name)
              ? 'uncovered'
              : isWidget
                  ? 'private'
                  : 'non-widget';
      outcome.reason = _uncovered[name];
    }
  }

  /// Writes the variants file of [dartClass]; false when it has no variant.
  /// Every factory left out is reported through [skip], with the type when the
  /// cause is a required param that has no sample.
  bool _emitVariants(ClassElement dartClass,
      void Function(String reason, {String? factory, String? missingSample}) skip) {
    final name = dartClass.name!;

    // Skip deferred widgets
    if (_deferred.contains(name)) {
      skip('deferred, see issue #43');
      return false;
    }

    final notMountable = _notMountable[name];
    if (notMountable != null) {
      skip(notMountable);
      return false;
    }

    // Value-object types (ThemeData subclasses, PageStorageBucket, dynamic-color
    // helpers, etc.) reach the emitter when they're indexed alongside real
    // widgets. Their static factory returns the value type, not `Widget`, so
    // `public static Widget xxx_required()` fails to compile in the emitted
    // variants file. The render harness only mounts Widgets anyway, so skip
    // anything that isn't a Widget subclass.
    final isWidgetSubclass = dartClass.name == 'Widget' ||
        dartClass.allSupertypes.any((s) => s.element.name == 'Widget');
    if (!isWidgetSubclass) return false;

    // Collect all constructors (same filter as WidgetGen.gen)
    final constructors = <ConstructorElement>[];
    for (final c in dartClass.constructors.where((c) => c.isPublic)) {
      final unsupported =
          c.formalParameters
              .where((p) =>
                  p.isRequired &&
                  !p.isOptionalOnSurface &&
                  !_isSupported(p.type) &&
                  !_hasSampleOverride(name, _factoryLabelOf(name, c), p))
              .firstOrNull;
      if (unsupported == null) {
        constructors.add(c);
      } else {
        skip(
            '${_ctorLabel(c)}: no sample for required '
            '${unsupported.type.getDisplayString()} ${unsupported.name}',
            factory: _ctorLabel(c),
            missingSample: unsupported.type.element?.name ?? unsupported.type.getDisplayString());
      }
    }

    // Also collect public static methods that return the widget type (static factory alternates)
    final staticMethods = dartClass.methods
        .where((m) =>
            m.isStatic &&
            m.isPublic &&
            m.returnType.element == dartClass &&
            !m.formalParameters.any((p) => p.isRequired && !_isSupported(p.type)))
        .toList();

    final allFactories = [...constructors.cast<FunctionTypedElement>(), ...staticMethods.cast<FunctionTypedElement>()];
    if (allFactories.isEmpty) return false;

    // widgetField: escaped camelCase widget name (matches WidgetGen's pattern)
    final widgetField = escapeReserved(
        '${name[0].toLowerCase()}${name.substring(1)}');

    final buf = StringBuffer();
    final variantMethods = <_VariantMethod>[];

    // A contaminating scaffold wraps the variant in an outer Widget whose
    // class exposes public getters that collide with the inner widget's
    // param names (e.g. Scaffold.restorationId, Material.child). Since
    // `lastMountedVariant` in the test harness captures the OUTER Widget,
    // GetterRoundTrip would resolve expectation names against the wrapper
    // and SIGSEGV on unset FFM getters. Drop the expectations column so
    // getter round-trip is skipped for these variants — the render-time
    // in-tree / size assertions still run.
    final contaminated = _wrapContaminatesGetters(name);

    // Process each factory
    for (final node in allFactories) {
      final factoryLabel = _factoryLabelOf(name, node);

      // Skip factories on the deny-list (e.g. DefaultTextStyle.fallback —
      // sentinel-only, asserts on mount).
      if (_factoryDenyList.contains('$name.$factoryLabel')) {
        skip('$factoryLabel: factory deny-list');
        continue;
      }
      // factoryName is widgetField + _firstUpper(factory) — matches WidgetGen
      // (kept for reference; publicFactory is what we use in Java calls)
      // ignore: unused_local_variable
      final factoryName = '$widgetField${_firstUpper(factoryLabel)}';
      // The public static factory method name on the widget class (= factory in WidgetGen)
      final publicFactory = factoryLabel;

      // Check: every truly-required param must have a sample. A `required T?`
      // param is Dart-required-but-null-allowed and lands as `Optional<T>` on
      // the Java surface (issue #44) — Immutables never asks for it at build
      // time, so exclude it from the "truly required" sample check.
      final allRequiredRaw = node.formalParameters
          .where((p) => p.isRequired && !p.isOptionalOnSurface)
          .toList();
      String? requiredSkipReason;
      for (final p in allRequiredRaw) {
        if (_sampleCode(p.type, allowReturning: true) == null && !_hasSampleOverride(name, factoryLabel, p)) {
          requiredSkipReason = p.type.element?.name ?? p.type.toString();
          break;
        }
      }
      if (requiredSkipReason != null) {
        skip('$factoryLabel: no sample for required $requiredSkipReason',
            factory: factoryLabel, missingSample: requiredSkipReason);
        continue;
      }

      // Separate required vs optional params (matching Params.mandatory: only
      // params that are Dart-required AND non-nullable become @Builder.Parameter
      // positional args — nullable-required ones now flow through the Optional
      // chain like the analyzer-optional params.
      final supportedParams = node.formalParameters
          .where((p) => _isSupported(p.type) || _hasSampleOverride(name, factoryLabel, p))
          .where((p) => !hasPrivateDefault(p))
          .toList();
      final positionalNames = _positionalNames?.call(node.formalParameters) ??
          supportedParams
              .takeWhile((p) => p.isRequired && !p.isOptionalOnSurface)
              .map((p) => p.name!)
              .toList();
      final positionalRequired =
          supportedParams.where((p) => positionalNames.contains(p.name)).toList();
      if (positionalRequired.length != positionalNames.length) {
        final missing = positionalNames
            .where((n) => positionalRequired.every((p) => p.name != n))
            .join(', ');
        // Not a missing sample (the check above passed): the factory takes
        // positionally a param the variants leave out for another reason.
        skip('$factoryLabel: factory takes $missing positionally, which the variants do not set',
            factory: factoryLabel);
        continue;
      }
      // A trailing non-nullable required param (e.g. SnackBarAction.label,
      // PopupMenuItem.child) is emitted as a raw setter in Immutables, NOT as
      // a positional @Builder.Parameter, because the leading `takeWhile` chain
      // was broken by an earlier optional-on-surface param. Its setter must
      // still be called in every variant or `checkRequiredAttributes` throws.
      final afterPositional =
          supportedParams.where((p) => !positionalRequired.contains(p)).toList();
      final trailingRequired = afterPositional
          .where((p) => p.isRequired && !p.isOptionalOnSurface)
          .toList();
      final allOptionalParams = afterPositional
          .where((p) => !(p.isRequired && !p.isOptionalOnSurface))
          .toList();
      // Sliver-host runtime-required slots are injected into baseCall (see
      // _requiredSliverInjections); exclude them from the natural optional
      // chain to prevent Immutables' duplicate-setter IllegalStateException.
      final sliverFreeParams = allOptionalParams
          .where((p) => !_isInjectedSliverParam(name, p))
          .toList();

      // Optional params every variant has to set, and the ones none may set,
      // for the instance to be one the constructor accepts.
      final plan = _planConstraints(name, factoryLabel, node, sliverFreeParams,
          alreadySet: {
            for (final p in [...positionalRequired, ...trailingRequired]) p.name!,
          });
      if (plan.unsatisfiable != null) {
        skip('$factoryLabel: no sample to satisfy "${plan.unsatisfiable}"');
        continue;
      }
      final optionalParams = sliverFreeParams
          .where((p) => !plan.forced.containsKey(p) && !plan.dropped.contains(p))
          .toList();

      // Build the required-args call expression
      final reqArgs = positionalRequired
          .map((p) => _sampleForParam(name, p, factory: factoryLabel)!)
          .join(', ');
      // Immutables generates `addAll<Name>(Iterable)` (plus `add<Name>(T)`) for
      // a raw `List<T>` builder param and no top-level `<Name>(List)` setter,
      // so the trailing-required chain has to pick the right shape per type.
      final trailingReqChain = trailingRequired.map((p) {
        final sample = _sampleForParam(name, p, factory: factoryLabel)!;
        final pName = _escapedName(p);
        if (p.type is InterfaceType && (p.type as InterfaceType).isDartCoreList) {
          return '.addAll${_firstUpper(pName)}($sample)';
        }
        return '.$pName($sample)';
      }).join('');
      final requiredInjections =
          _requiredSliverInjections(name, allOptionalParams);
      final forcedChain = plan.forced.entries
          .map((e) => '.${_escapedName(e.key)}(${e.value})')
          .join('');
      // The class's own factory for a constructor is renamed when it would
      // collide with a getter (inClassFactoryName); statics keep their name.
      final calledFactory = node is ConstructorElement
          ? inClassFactoryName(_javaGetterNames?.call(dartClass) ?? const {}, publicFactory,
              takesArguments: positionalRequired.isNotEmpty)
          : publicFactory;
      final baseCall =
          '$name.$calledFactory($reqArgs)$trailingReqChain$requiredInjections$forcedChain';

      // Collect optional params with samples (forOptionalChain=true to skip List<T>)
      final optsWithSamples = optionalParams
          .map((p) => (p,
              _sampleForParam(name, p, factory: factoryLabel, forOptionalChain: true)))
          .where((t) => t.$2 != null)
          .toList();
      final optsWithBoundaries = optionalParams
          .map((p) {
            final raw = _boundaryCode(p.type,
                widget: name, factory: factoryLabel, param: p.callName);
            if (raw == null) return (p, null);
            // Symmetric with _sampleForParam: sliver-host slots must contain
            // a RenderSliver, not a raw RenderBox.
            final wrapped =
                _isSliverHost(name) ? _sliverWrapSample(name, p, raw) : raw;
            return (p, wrapped);
          })
          .where((t) => t.$2 != null)
          .toList();
      final callbackOpts = optionalParams
          .where((p) => p.type is FunctionType &&
              _sampleCode(p.type, forOptionalChain: true) != null)
          .toList();

      // Whether a variant that sets [chain] on top of the forced params is
      // asked to have no extent: a collapsing param at its collapsing value
      // (or left at a collapsing default), or an extent param set to zero.
      bool sizeMayBeZero(List<(FormalParameterElement, String?)> chain) {
        final set = {
          for (final e in plan.forced.entries) e.key.callName: e.value,
          for (final (p, value) in chain) p.callName: value,
        };
        for (final e in _collapsingParams.entries) {
          final prefix = '$name.$factoryLabel.';
          if (!e.key.startsWith(prefix)) continue;
          final value = set[e.key.substring(prefix.length)];
          if (value == null ? e.value.isDefault : value == e.value.value) return true;
        }
        return set.entries.any((e) =>
            _extentParam.hasMatch(e.key) && (e.value == '0.0' || e.value == '0'));
      }

      // ── _required ──────────────────────────────────────────────────────
      {
        final expr = _wrap(name, '$baseCall.build()');
        final label = '${factoryLabel}_required';
        variantMethods.add(_VariantMethod(label, expr));
        _registryEntries.add(_RegistryEntry(name, label, '${name}Variants::$label', null,
            sizeMayBeZero: sizeMayBeZero(const [])));
      }

      // ── _allSet ──────────────────────────────────────────────────────
      if (optsWithSamples.isNotEmpty) {
        final chain = optsWithSamples.map((t) {
          final (p, sample) = t;
          final pName = _escapedName(p);
          return '.$pName($sample)';
        }).join('');
        final expr = _wrap(name, '$baseCall$chain.build()');
        final label = '${factoryLabel}_allSet';
        final expectations =
            contaminated ? null : _buildExpectations(node, optsWithSamples);
        variantMethods.add(_VariantMethod(label, expr));
        _registryEntries.add(_RegistryEntry(
            name, label, '${name}Variants::$label', expectations,
            sizeMayBeZero: sizeMayBeZero(optsWithSamples)));
      }

      // ── _boundary ────────────────────────────────────────────────────
      if (optsWithBoundaries.isNotEmpty) {
        final chain = optsWithBoundaries.map((t) {
          final (p, boundary) = t;
          final pName = _escapedName(p);
          return '.$pName($boundary)';
        }).join('');
        final expr = _wrap(name, '$baseCall$chain.build()');
        final label = '${factoryLabel}_boundary';
        final expectations =
            contaminated ? null : _buildExpectations(node, optsWithBoundaries);
        variantMethods.add(_VariantMethod(label, expr));
        // A boundary variant pushes its params to their edge values (0, 0.0,
        // ""), and a widget told to be 0 high is correct when it is 0 high.
        _registryEntries.add(_RegistryEntry(
            name, label, '${name}Variants::$label', expectations,
            sizeMayBeZero: sizeMayBeZero(optsWithBoundaries)));
      }

      // ── _nullExplicit ────────────────────────────────────────────────
      // Deliberately NOT emitted.  The intent was a variant that passes
      // Optional.empty() explicitly to every optional setter — proving the
      // setter accepts an absent value rather than only tolerating a skipped
      // call.  But the EWT Java surface is not consistently Optional-wrapped:
      // for many widgets (Cupertino* callbacks, most `Widget?` params, some
      // primitive params with a hardcoded default in the @Builder.Factory
      // source), the emitted setter takes a raw value not an Optional<T>, and
      // `.setter(Optional.empty())` fails to compile.  Without a second
      // compilation pass to introspect actual setter signatures, we cannot
      // reliably tell at emit time which is which.  Skipped for now; tracked
      // together with the analogous 156/877 gap in the ledger's parked list.

      // ── _callbackWired ───────────────────────────────────────────────
      if (callbackOpts.isNotEmpty) {
        final chain = callbackOpts.map((p) {
          final sample = _sampleCode(p.type)!;
          final pName = _escapedName(p);
          return '.$pName($sample)';
        }).join('');
        final expr = _wrap(name, '$baseCall$chain.build()');
        final label = '${factoryLabel}_callbackWired';
        variantMethods.add(_VariantMethod(label, expr));
        _registryEntries.add(_RegistryEntry(name, label, '${name}Variants::$label', null,
            sizeMayBeZero: sizeMayBeZero([
              for (final p in callbackOpts) (p, _sampleCode(p.type)),
            ])));
      }
    }

    if (variantMethods.isEmpty) return false;

    // ── Collect all EXPECTATIONS entries ────────────────────────────────
    final allExpectationsEntries = _registryEntries
        .where((e) => e.widgetName == name && e.expectations != null)
        .map((e) => '"${e.variantLabel}", List.of(${e.expectations})')
        .toList();

    // ── Write file ───────────────────────────────────────────────────────
    buf.writeln('package dev.equo.ewt.support.variants;');
    buf.writeln();
    buf.writeln('import dev.equo.ewt.*;');
    buf.writeln('import dev.equo.ewt.Stack;'); // disambiguate from java.util.Stack
    buf.writeln('import java.util.*;');
    buf.writeln('import static dev.equo.ewt.EWT.*;');
    buf.writeln();
    buf.writeln('/** Generated by :generator:generator — do not edit by hand. */');
    buf.writeln('public final class ${name}Variants {');
    buf.writeln();
    buf.writeln('  private ${name}Variants() {}');
    buf.writeln();

    // Emit EXPECTATIONS map
    if (allExpectationsEntries.isNotEmpty) {
      buf.writeln('  public static final Map<String, List<PropExpectation>> EXPECTATIONS =');
      if (allExpectationsEntries.length == 1) {
        buf.writeln('      Map.of(${allExpectationsEntries[0]});');
      } else {
        buf.writeln('      Map.ofEntries(');
        for (var i = 0; i < allExpectationsEntries.length; i++) {
          final comma = i < allExpectationsEntries.length - 1 ? ',' : '';
          buf.writeln('          Map.entry(${allExpectationsEntries[i]})$comma');
        }
        buf.writeln('      );');
      }
      buf.writeln();
    }

    // Emit variant methods
    for (final m in variantMethods) {
      buf.writeln('  public static Widget ${m.label}() {');
      buf.writeln('    return ${m.expr};');
      buf.writeln('  }');
      buf.writeln();
    }

    buf.writeln('}');

    _writeVariant('${name}Variants', buf.toString());
    return true;
  }

  String _ctorLabel(ConstructorElement c) {
    final n = c.name;
    return n == null || n.isEmpty || n == 'new' ? 'default constructor' : n;
  }

  /// The most `Arguments` one method of the registry returns. One `Stream.of` with every variant
  /// passed the JVM's limit of 64 KB of code a method (#124); this many take about 9 KB.
  static const registryChunk = 200;

  /// Java source of `public static Stream<Arguments> [name]()`, returning the Java expressions
  /// [entries] in their order, spread over private methods `[name]0()`, `[name]1()`... of at most
  /// [chunk] entries each.
  static String chunkedStream(String name, List<String> entries, {int chunk = registryChunk}) {
    final parts = [
      for (var i = 0; i < entries.length; i += chunk)
        entries.sublist(i, i + chunk < entries.length ? i + chunk : entries.length),
    ];
    final buf = StringBuffer()
      ..writeln('  public static Stream<Arguments> $name() {')
      ..writeln('    return Stream.<Stream<Arguments>>of('
          '${[for (var i = 0; i < parts.length; i++) '$name$i()'].join(', ')}).flatMap(s -> s);')
      ..writeln('  }');
    for (var i = 0; i < parts.length; i++) {
      buf
        ..writeln()
        ..writeln('  private static Stream<Arguments> $name$i() {')
        ..writeln('    return Stream.of(')
        ..writeln(parts[i].map((e) => '        $e').join(',\n'))
        ..writeln('    );')
        ..writeln('  }');
    }
    return buf.toString();
  }

  /// Emit WidgetVariantsRegistry.java
  void emitRegistry() {
    if (_registryEntries.isEmpty) return;

    final buf = StringBuffer();
    buf.writeln('package dev.equo.ewt.support.variants;');
    buf.writeln();
    buf.writeln('import dev.equo.ewt.Widget;');
    buf.writeln('import java.util.*;');
    buf.writeln('import java.util.concurrent.Callable;');
    buf.writeln('import java.util.stream.Stream;');
    buf.writeln('import org.junit.jupiter.params.provider.Arguments;');
    buf.writeln();
    buf.writeln('/** Generated by :generator:generator — do not edit by hand. */');
    buf.writeln('public final class WidgetVariantsRegistry {');
    buf.writeln();
    buf.writeln('  private WidgetVariantsRegistry() {}');
    buf.writeln();
    buf.writeln('  /**');
    buf.writeln('   * Returns a stream of (widgetName, variantLabel, Callable<Widget>,');
    buf.writeln('   * List<PropExpectation>, boolean sizeMayBeZero) arguments for use in');
    buf.writeln('   * \\@ParameterizedTest. The fourth column is null when no EXPECTATIONS');
    buf.writeln('   * entry exists; the fifth is true when a zero-size render is a valid');
    buf.writeln('   * outcome for the variant.');
    buf.writeln('   */');
    buf.write(chunkedStream('allVariants', [
      for (final e in _registryEntries)
        'Arguments.of("${e.widgetName}", "${e.variantLabel}", (Callable<Widget>) ${e.methodRef}, '
            '${e.expectations != null ? '${e.widgetName}Variants.EXPECTATIONS.get("${e.variantLabel}")' : 'null'}, '
            '${e.sizeMayBeZero})',
    ]));
    buf.writeln();
    buf.writeln('  /**');
    buf.writeln('   * Returns (widgetName, reason) for every concrete widget EWT generates');
    buf.writeln('   * that has no variant, so the suite can report it as not covered.');
    buf.writeln('   */');
    buf.writeln('  public static Stream<Arguments> uncoveredWidgets() {');
    buf.writeln('    return Stream.of(');
    final uncovered = _uncovered.entries.toList();
    for (var i = 0; i < uncovered.length; i++) {
      final comma = i < uncovered.length - 1 ? ',' : '';
      buf.writeln('        Arguments.of("${uncovered[i].key}", '
          '"${_javaString(uncovered[i].value)}")$comma');
    }
    buf.writeln('    );');
    buf.writeln('  }');
    buf.writeln('}');

    _writeVariant('WidgetVariantsRegistry', buf.toString());
  }

  // ---------------------------------------------------------------------------
  // Private helpers
  // ---------------------------------------------------------------------------

  /// True when [_sampleParamOverrides] gives [p] a sample in this factory:
  /// the type alone has none, but this param does. Same key as
  /// [_sampleForParam].
  bool _hasSampleOverride(String widgetName, String factoryLabel, FormalParameterElement p) =>
      _sampleParamOverrides['$widgetName.$factoryLabel.${p.callName}'] != null;

  /// The label a factory has in override keys and variant names: its own
  /// name, or the widget's field name for the default constructor.
  String _factoryLabelOf(String widgetName, FunctionTypedElement node) {
    final own = factoryElementName(node);
    return own.isEmpty
        ? escapeReserved('${widgetName[0].toLowerCase()}${widgetName.substring(1)}')
        : own;
  }

  /// Apply contextual scaffold if needed.
  String _wrap(String widgetName, String inner) {
    final scaffold = scaffoldFor(widgetName);
    if (scaffold == null) return inner;
    return scaffold.template.replaceAll('{inner}', inner);
  }

  /// True iff the widget's contextual scaffold wraps it in an outer Widget
  /// whose class exposes getters that collide with common inner-widget getter
  /// names (Scaffold, Material, SingleChildScrollView, ...). For these the
  /// emitter must drop the getter round-trip expectations, because
  /// `WidgetNativeRenderTest.rendersVariant` invokes the getter on the
  /// OUTER Widget class (`lastMountedVariant.get()`), and reading an unset
  /// FFM MemorySegment on the outer wrapper (e.g. `Scaffold.restorationId()`
  /// when the outer Scaffold was constructed with no restorationId) SIGSEGVs
  /// and takes down the JVM mid-suite.
  bool _wrapContaminatesGetters(String widgetName) {
    final scaffold = scaffoldFor(widgetName);
    return scaffold != null && scaffold.contaminatesGetters;
  }

  /// Returns true when [widgetName] is a Sliver widget host — its child /
  /// children / sliver slots must be populated with valid RenderSliver or
  /// RenderBox children (depending on [_sliverBoxChildHosts]) or the layout
  /// throws `RenderProxySliver.performLayout` NPE (null child) or
  /// `RenderConstrainedBox is not a subtype of RenderSliver` (wrong type).
  bool _isSliverHost(String widgetName) =>
      widgetName.startsWith('Sliver') ||
      widgetName == 'PinnedHeaderSliver' ||
      widgetName == 'DecoratedSliver';

  /// Sliver-host widgets whose `child` / `children` slot expects RenderBox
  /// children (not RenderSliver). Their child list is tiled/laid out as boxes
  /// by the widget itself; the sliver semantics come from the outer widget.
  ///
  /// Contrast with "sliver-container" hosts (SliverPadding, SliverOpacity,
  /// SliverMainAxisGroup, etc.) whose child slot expects a RenderSliver and
  /// so must be wrapped in `SliverToBoxAdapter`.
  static const _sliverBoxChildHosts = <String>{
    'SliverToBoxAdapter',
    'PinnedHeaderSliver',
    'SliverResizingHeader',
    'SliverFloatingHeader',
    'SliverList',
    'SliverGrid',
    'SliverFixedExtentList',
    'SliverPrototypeExtentList',
    'SliverVariedExtentList',
    'SliverFillViewport',
  };

  /// Default child expression for a sliver-host slot, choosing between a
  /// raw `SizedBox` (for box-child hosts) and a `SliverToBoxAdapter`-wrapped
  /// SizedBox (for sliver-container hosts).
  static const _defaultSliverChild =
      'SliverToBoxAdapter.sliverToBoxAdapter().child(SizedBox().width(1.0).height(1.0).build()).build()';
  static const _defaultBoxChild =
      'SizedBox().width(1.0).height(1.0).build()';

  String _defaultChildForHost(String widgetName) =>
      _sliverBoxChildHosts.contains(widgetName)
          ? _defaultBoxChild
          : _defaultSliverChild;

  /// Wraps [_sampleCode] with widget-and-param aware overrides. When the
  /// enclosing widget is a Sliver host (see [_isSliverHost]) and the
  /// parameter takes a `Widget` slot whose name hints "sliver" (e.g.
  /// `sliver`, `replacementSliver`), swap the default `SizedBox` sample for a
  /// `SliverToBoxAdapter` wrapping the same SizedBox. Same treatment for
  /// `List<Widget>` positional params on sliver hosts (`SliverMainAxisGroup`,
  /// `SliverCrossAxisGroup`).
  String? _sampleForParam(String widgetName, FormalParameterElement p,
      {String? factory, bool forOptionalChain = false}) {
    final key = '$widgetName.$factory.${p.callName}';
    if (_sampleParamOverrides.containsKey(key)) return _sampleParamOverrides[key];
    // A required callback has to be passed whatever it returns; in the
    // optional chain a returning callback stays unset (see [_sampleCode]).
    final base = _sampleCode(p.type,
        forOptionalChain: forOptionalChain, allowReturning: !forOptionalChain);
    if (base == null) return null;
    if (!_isSliverHost(widgetName)) return base;
    return _sliverWrapSample(widgetName, p, base);
  }

  /// Applies the sliver-child wrap to [base] when [p] is a Widget-typed
  /// sliver slot on a sliver-container host. Box-child hosts (SliverList,
  /// SliverGrid, PinnedHeaderSliver, etc.) pass through unwrapped — they
  /// want raw RenderBox children.
  String _sliverWrapSample(String widgetName, FormalParameterElement p, String base) {
    if (_sliverBoxChildHosts.contains(widgetName)) return base;
    final pTypeName = p.type.element?.name;
    // Direct Widget slot with sliver-named param: wrap.
    if (pTypeName == 'Widget' && p.callName.toLowerCase().contains('sliver')) {
      return 'SliverToBoxAdapter.sliverToBoxAdapter().child($base).build()';
    }
    // List<Widget> positional slot on a sliver-container host: children must
    // be slivers, so rewrap each element.
    if (p.type is InterfaceType && (p.type as InterfaceType).isDartCoreList) {
      final args = (p.type as InterfaceType).typeArguments;
      if (args.isNotEmpty && args.first.element?.name == 'Widget') {
        return base.replaceFirstMapped(
          RegExp(r'^List\.<WidgetI>of\((.*)\)$'),
          (m) =>
              'List.<WidgetI>of(SliverToBoxAdapter.sliverToBoxAdapter().child(${m.group(1)}).build())',
        );
      }
    }
    return base;
  }

  /// Emits `.setter(defaultSliver)` setters that must be present in EVERY
  /// variant for sliver-host widgets whose runtime asserts a non-null
  /// RenderSliver child even though the Dart constructor param is optional.
  /// Without this, `_required` NPEs in `RenderProxySliver.performLayout`, and
  /// `_boundary` mounts a raw RenderBox where a RenderSliver is required.
  ///
  /// The returned setters are appended to `baseCall`, so they carry into
  /// `_required`, `_allSet`, `_boundary`, and `_callbackWired`. Params that
  /// [_requiredSliverInjections] handles are then filtered out of the
  /// natural optional chain via [_injectedParamNames] to avoid duplicate
  /// setter calls (Immutables' `IllegalStateException`).
  ///
  /// Covers three shapes:
  ///   (a) sliver-container hosts: optional `Widget?` param named like
  ///       `sliver` / `replacementSliver` → inject `SliverToBoxAdapter(SizedBox)`.
  ///   (b) sliver-box-child hosts (see [_sliverBoxChildHosts]): optional
  ///       `Widget? child` → inject a plain `SizedBox` (the widget wraps it
  ///       into sliver geometry itself).
  ///   (c) sliver-box-list hosts: optional `List<Widget>? children` on
  ///       `SliverGrid.count/extent` → inject a single-element list of the
  ///       host's expected child shape.
  String _requiredSliverInjections(
      String widgetName, List<FormalParameterElement> optionalParams) {
    if (!_isSliverHost(widgetName)) return '';
    final buf = StringBuffer();
    final defaultChild = _defaultChildForHost(widgetName);
    for (final p in optionalParams.where((p) => _isInjectedSliverParam(widgetName, p))) {
      final pName = _escapedName(p);
      if (p.type is InterfaceType && (p.type as InterfaceType).isDartCoreList) {
        // Optional-on-surface List<T> — Immutables emits `<name>(List<T>)`.
        // (Injection only fires for optionalParams, so we never hit the
        // required-list case here, which would use `addAll<Name>` instead.)
        buf.write('.$pName(List.<WidgetI>of($defaultChild))');
      } else {
        // Widget slot (either sliver-named on a container host, or `child`
        // on a box-child host).
        buf.write('.$pName($defaultChild)');
      }
    }
    return buf.toString();
  }

  /// Returns true when [p] is a param that [_requiredSliverInjections] will
  /// set for [widgetName]. Used to filter the natural optional chain so
  /// injected params aren't set twice.
  bool _isInjectedSliverParam(String widgetName, FormalParameterElement p) {
    if (!_isSliverHost(widgetName)) return false;
    final pTypeName = p.type.element?.name;
    final lname = p.callName.toLowerCase();
    final isBoxHost = _sliverBoxChildHosts.contains(widgetName);
    // (a) Sliver-container: any `Widget?` slot whose name hints "sliver".
    if (!isBoxHost && pTypeName == 'Widget' && lname.contains('sliver')) {
      return true;
    }
    // (b) Box-child host: optional `Widget? child`.
    if (isBoxHost && pTypeName == 'Widget' && lname == 'child') return true;
    // (c) Optional `List<Widget>? children` on box-list hosts.
    if (isBoxHost &&
        p.type is InterfaceType &&
        (p.type as InterfaceType).isDartCoreList) {
      final args = (p.type as InterfaceType).typeArguments;
      if (args.isNotEmpty &&
          args.first.element?.name == 'Widget' &&
          lname == 'children') return true;
    }
    return false;
  }

  /// Returns the sample Java expression for type [t], applying local overrides.
  ///
  /// [forOptionalChain] — when true, the sample is used in a `.setter(value)`
  /// optional chain; List<T> params are skipped here because the Immutables
  /// builder API for optional lists vs required lists differs in ways that
  /// cannot be determined at codegen time without parsing the Java output.
  String? _sampleCode(DartType t,
      {bool forOptionalChain = false, bool allowReturning = false}) {
    // List<T>: skip in optional chains (Immutables uses addAll vs direct setter
    // depending on whether the Dart param was required or optional, and that
    // distinction is lost by the time we see FormalParameterElement.isOptional).
    if (t is InterfaceType && t.isDartCoreList) {
      if (forOptionalChain) return null;
      // For required args: build a typed list expression
      if (t.typeArguments.isNotEmpty) {
        final inner = t.typeArguments.first;
        final innerSample = _sampleCode(inner);
        if (innerSample == null) return null;
        final innerName = inner.element?.name ?? 'Widget';
        // Use the I-interface variant for the explicit type
        return 'List.<${innerName}I>of($innerSample)';
      }
      return 'List.of()';
    }

    // Function types: a callback the generator does not support (a param
    // typed StackTrace, Route, Map<String, dynamic>, …) is not on the Java
    // builder, so it is skipped. A returning callback needs a sample of what
    // it returns, and only where [allowReturning] says so.
    if (t is FunctionType) {
      if (!_supportedType(t)) return null;
      if (t.returnType is VoidType) return _samples.sampleCodeFor(t);
      if (!allowReturning) return null;
      final returns = sampleReturnFor(t.returnType);
      return returns == null ? null : _samples.lambdaFor(t, returns: returns);
    }
    // Also handle typedef aliases resolving to non-void function types.
    if (t.alias != null) {
      final aliased = t.alias!.element.aliasedType;
      if (aliased is FunctionType) {
        if (aliased.returnType is! VoidType || !_supportedType(aliased)) return null;
      }
    }
    final n = t.element?.name;
    if (n != null && _sampleOverrides.containsKey(n)) {
      return _sampleOverrides[n]; // may be null (skip)
    }
    return _samples.sampleCodeFor(t) ?? _generatedSample(t);
  }

  /// A sample for a type EWT generates a builder for, made by calling that
  /// builder: its unnamed constructor when every required param can itself be
  /// sampled, else the first public constructor for which that holds. A class
  /// generic only over its own type parameters (`DropdownMenuEntry<T>`) is no
  /// different: Java infers the type argument from the arguments. An abstract
  /// class (`SliverGridDelegate`, `FocusOrder`) takes the sample of the first
  /// class EWT generates that extends or implements it, by name. Null for
  /// classes generic over a fixed type, and when none of that works.
  String? _generatedSample(DartType t) {
    if (t is! InterfaceType) return null;
    final cls = _generated[t.element.name];
    if (cls == null || cls != t.element) return null;
    if (cls.isAbstract) return _subclassSample(cls);
    if (t.typeArguments.any((a) => a is! TypeParameterType)) return null;
    final name = cls.name!;
    if (_generatedSamples.containsKey(name)) return _generatedSamples[name];
    _generatedSamples[name] = null; // a type that needs itself has no sample

    final field = escapeReserved('${name[0].toLowerCase()}${name.substring(1)}');
    final constructors = cls.constructors.where((c) => c.isPublic).toList()
      ..sort((a, b) => (a.name == 'new' ? 0 : 1) - (b.name == 'new' ? 0 : 1));
    for (final c in constructors) {
      bool mandatory(FormalParameterElement p) => p.isRequired && !p.isOptionalOnSurface;
      final leading = c.formalParameters.takeWhile(mandatory).toList();
      // A mandatory param after an optional one becomes a builder setter;
      // those constructors are left to the hand-written tables.
      if (c.formalParameters.skip(leading.length).any(mandatory)) continue;
      final args = leading.map((p) => _sampleCode(p.type, allowReturning: true)).toList();
      if (args.contains(null)) continue;
      final factory = inClassFactoryName(_javaGetterNames?.call(cls) ?? const {},
          factoryElementName(c).isEmpty ? field : factoryElementName(c),
          takesArguments: args.isNotEmpty);
      return _generatedSamples[name] = '$name.$factory(${args.join(', ')}).build()';
    }
    return null;
  }

  /// The sample of the first concrete class EWT generates that is an [abstract] (see
  /// [_generatedSample]).
  String? _subclassSample(ClassElement abstract) {
    final name = abstract.name!;
    if (_generatedSamples.containsKey(name)) return _generatedSamples[name];
    _generatedSamples[name] = null;
    final subclasses = _generated.values
        .where((c) => !c.isAbstract && c.allSupertypes.any((s) => s.element == abstract))
        .toList()
      ..sort((a, b) => a.name!.compareTo(b.name!));
    for (final c in subclasses) {
      final sample = _generatedSample(c.thisType);
      if (sample != null) return _generatedSamples[name] = sample;
    }
    return null;
  }

  /// Returns the boundary Java expression for type [t], applying local overrides.
  ///
  /// When [widget], [factory], and [param] are provided, checks
  /// [_boundaryParamOverrides] first for widget-specific invariants that make
  /// the default type-level boundary (0, 0.0, etc.) unsafe.
  String? _boundaryCode(DartType t, {String? widget, String? factory, String? param}) {
    if (widget != null && factory != null && param != null) {
      final key = '$widget.$factory.$param';
      if (_boundaryParamOverrides.containsKey(key)) {
        return _boundaryParamOverrides[key]; // may be null → skip param
      }
    }
    // For List<T> in optional chains: skip (same reason as _sampleCode)
    if (t is InterfaceType && t.isDartCoreList) return null;
    // A callback has no boundary value; it is wired or it is not. Callbacks
    // that return a value are never set in an optional chain.
    if (t is FunctionType) return _sampleCode(t, forOptionalChain: true);
    final n = t.element?.name;
    if (n != null && _boundaryOverrides.containsKey(n)) {
      return _boundaryOverrides[n];
    }
    return _samples.boundaryCodeFor(t);
  }

  /// Returns true if the type has any representation (required OR optional chain).
  /// We include a param if it can appear in either context.
  bool _isSupported(DartType t) {
    // A type is "supported" if it has a non-null sample for required-args context.
    // Optional chain will further filter with forOptionalChain=true.
    // Callbacks that return a value count too: they are only ever sampled to
    // satisfy a constraint (see _planConstraints), never in the optional chain.
    return _sampleCode(t, allowReturning: true) != null;
  }

  /// Escaped parameter name (matching Java identifier rules).
  String _escapedName(FormalParameterElement p) {
    final name = p.callName;
    // Java reserved word escaping
    if (name == 'class') return 'class_';
    if (name == 'default') return 'default_';
    if (name == 'package') return '_package';
    // Also escape Dart reserved words that WidgetGen escapes
    return escapeReserved(name);
  }

  /// Build a PropExpectation list string for the given (param, sampleCode) pairs.
  /// Function-type params are skipped (lambdas can't be equality-checked).
  /// Complex types use `notNull`; primitives / strings / enums use `equalTo`.
  String _buildExpectations(
      FunctionTypedElement node, List<(FormalParameterElement, String?)> opts) {
    final parts = <String>[];
    for (final (p, sample) in opts) {
      if (sample == null) continue;
      // Skip function-type params — lambdas can't be checked for equality
      if (p.type is FunctionType) continue;
      // A getter named after the param only has to return the argument when
      // the constructor stores it unchanged under that name. It may instead
      // transform it, forward it elsewhere or drop it.
      if (node is! ConstructorElement || !storesArgument(node, p)) continue;
      final name = p.callName;
      final t = p.type;
      if (_isPrimitiveOrEnum(t)) {
        parts.add('PropExpectation.equalTo("$name", $sample)');
      } else {
        parts.add('PropExpectation.notNull("$name")');
      }
    }
    if (parts.isEmpty) return '';
    return parts.join(', ');
  }

  /// The Java expression a sampled callback returns for return type [t], or
  /// null when [t] has no sample.
  String? sampleReturnFor(DartType t) {
    if (t is VoidType) return null;
    // A returned list is typed by the callback's own signature (`List<Widget>`,
    // not the `List<WidgetI>` a builder param takes), so leave it to inference.
    if (t is InterfaceType && t.isDartCoreList && t.typeArguments.isNotEmpty) {
      final inner = _sampleCode(t.typeArguments.first);
      return inner == null ? null : 'List.of($inner)';
    }
    // A nullable result may always be null (CallbackAction.onInvoke returns Object?).
    return _sampleCode(t) ?? (t.nullabilitySuffix == NullabilitySuffix.question ? 'null' : null);
  }

  /// Works out which optional params every variant of [node] must set and
  /// which none may set, from the constraints its constructor asserts
  /// ([paramGroupsOf]), the hand-listed runtime requirements
  /// ([_runtimeRequiredParams]) and its child collection.
  _ConstraintPlan _planConstraints(
      String widgetName,
      String factoryLabel,
      FunctionTypedElement node,
      List<FormalParameterElement> optional,
      {required Set<String> alreadySet}) {
    final plan = _ConstraintPlan();
    final byName = {for (final p in optional) p.name!: p};
    String? forcedSample(FormalParameterElement p) {
      final key = '$widgetName.$factoryLabel.${p.callName}';
      if (_sampleParamOverrides.containsKey(key)) return _sampleParamOverrides[key];
      final sample = _sampleCode(p.type, allowReturning: true);
      if (sample == null) return null;
      return _isSliverHost(widgetName) ? _sliverWrapSample(widgetName, p, sample) : sample;
    }

    bool force(String paramName) {
      final p = byName[paramName];
      if (p == null) return false;
      if (plan.forced.containsKey(p)) return true;
      final sample = forcedSample(p);
      if (sample == null) return false;
      plan.forced[p] = sample;
      return true;
    }

    for (final paramName
        in _runtimeRequiredParams['$widgetName.$factoryLabel'] ?? const <String>{}) {
      if (!force(paramName)) {
        plan.unsatisfiable = 'runtime-required $paramName';
        return plan;
      }
    }

    final groups = node is ConstructorElement ? paramGroupsOf(node) : const <ParamGroup>[];
    for (final group in groups) {
      bool isSet(String n) =>
          alreadySet.contains(n) || plan.forced.keys.any((p) => p.name == n);
      if (group.firstExcludesRest) {
        // Keep the alternative that is already in use; with neither in use,
        // keep the individual params, which say more than the bundle.
        final rest = group.names.skip(1);
        final dropped = isSet(group.names.first) && !rest.any(isSet)
            ? rest
            : [group.names.first];
        for (final n in dropped) {
          final p = byName[n];
          if (p != null) plan.dropped.add(p);
        }
        continue;
      }
      var winner = group.names.where(isSet).firstOrNull;
      if (winner == null && group.atLeastOne) {
        winner = group.names.where(force).firstOrNull;
        if (winner == null) {
          plan.unsatisfiable = group.toString();
          return plan;
        }
      }
      if (group.atMostOne) {
        // With nothing forced, the first member that can be sampled keeps its
        // place in the optional chain and the rest are left unset.
        winner ??= group.names
            .where((n) => byName[n] != null && forcedSample(byName[n]!) != null)
            .firstOrNull;
        for (final n in group.names) {
          final p = byName[n];
          if (n != winner && p != null) plan.dropped.add(p);
        }
      }
    }

    // A widget with an empty child collection lays out to nothing, which says
    // nothing about whether it renders. Give every variant one child.
    for (final p in optional) {
      if (p.callName != 'children' || plan.dropped.contains(p)) continue;
      if (p.type is InterfaceType && (p.type as InterfaceType).isDartCoreList) {
        force(p.name!);
      }
    }
    return plan;
  }

  bool _isPrimitiveOrEnum(DartType t) {
    if (t.isDartCoreString || t.isDartCoreBool || t.isDartCoreDouble || t.isDartCoreInt) {
      return true;
    }
    if (t is InterfaceType && t.element is EnumElement) return true;
    return false;
  }

  static void _writeVariant(String className, String content) {
    print('Generating variants/$className.java');
    final dir = Directory(_outDir);
    if (!dir.existsSync()) dir.createSync(recursive: true);
    File('$_outDir/$className.java').writeAsStringSync(content);
  }
}

// ---------------------------------------------------------------------------
// Internal data classes
// ---------------------------------------------------------------------------

/// Which optional params a factory's variants must all set ([forced], with
/// the Java expression to pass) and which none may set ([dropped]).
class _ConstraintPlan {
  final Map<FormalParameterElement, String> forced = {};
  final Set<FormalParameterElement> dropped = {};

  /// Set when a constraint cannot be met with the samples available.
  String? unsatisfiable;
}

class _VariantMethod {
  final String label;
  final String expr;
  _VariantMethod(this.label, this.expr);
}

class _RegistryEntry {
  final String widgetName;
  final String variantLabel;
  final String methodRef;
  final String? expectations; // Java expression or null

  /// True when rendering with a zero width or height is a valid outcome.
  final bool sizeMayBeZero;

  _RegistryEntry(this.widgetName, this.variantLabel, this.methodRef, String? exp,
      {this.sizeMayBeZero = false})
      : expectations = (exp != null && exp.isNotEmpty) ? exp : null;
}

// ---------------------------------------------------------------------------
// String helpers — avoid re-declaring the extension that gen.dart already has.
// ---------------------------------------------------------------------------
String _javaString(String s) =>
    s.replaceAll(r'\', r'\\').replaceAll('"', r'\"').replaceAll('\n', ' ');

String _firstUpper(String s) => s.isEmpty ? '' : s[0].toUpperCase() + s.substring(1);
