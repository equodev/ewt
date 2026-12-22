import 'package:flutter/rendering.dart';
import 'package:flutter/gestures.dart' as g;
import 'package:flutter/widgets.dart' as w;
import 'package:flutter/material.dart' as m;
import 'package:flutter/cupertino.dart' as c;
import 'package:widgets_ext/widgets_ext.dart' as ext;
import 'subwidgets.dart' as s;
import 'sub_animated_state.dart' as sas;
import 'animation_controller_methods.dart' as acm;
import 'sub_animated_state_methods.dart' as sasm;
import 'tap_down_details_methods.dart' as tddm;
import 'tap_up_details_methods.dart' as tudm;
import 'tap_move_details_methods.dart' as tmdm;
import 'long_press_down_details_methods.dart' as lpddm;
import 'long_press_start_details_methods.dart' as lpsdm;
import 'long_press_move_update_details_methods.dart' as lpmudm;
import 'long_press_end_details_methods.dart' as lpedm;
import 'drag_down_details_methods.dart' as dddm;
import 'drag_start_details_methods.dart' as dsdm;
import 'drag_update_details_methods.dart' as dudm;
import 'drag_end_details_methods.dart' as dedm;
import 'scale_start_details_methods.dart' as ssdm;
import 'scale_update_details_methods.dart' as sudm;
import 'scale_end_details_methods.dart' as sedm;
import 'force_press_details_methods.dart' as fpdm;
import 'draggable_details_methods.dart' as ddmm;
import 'pointer_event_methods.dart' as pem;
import 'offset_methods.dart' as om;
import 'size_methods.dart' as szm;
import 'date_time_methods.dart' as dtm;
import 'future_methods.dart' as fm;
import 'type_registry_helpers.dart' as trh;

// Index of Dart types the generator emits Java + FFI code for.
// See docs/gen_structure.md for the deferred-widgets list and the reasons —
// don't re-add commented-out widgets without checking that doc first.
w.Widget? widget;
w.TextStyle? textStyle;
w.Text? text;
w.InlineSpan? inlineSpan;
w.TextSpan? textSpan;
w.RichText? richText;
w.Center? center;
w.Column? column;
w.Row? row;
w.IconData? iconData;
w.Icon? icon;
// POC (approach a): draggable node graph (package:widgets_ext). Node positions
// are owned by Java (String `positions`), and drags report back via a single-arg
// String callback `onNodeMoved` ("id,x,y") — the shape that round-trips over
// comm. Generates across Java / FFM / comm-web.
ext.EwtGraphView? ewtGraphView;
// POC (approach a): flutter_map viewer (package:widgets_ext → flutter_map). The
// camera is owned by Java (String `camera` "lat,lng,zoom"), pan/zoom reports back
// via the single-arg String callback `onCameraMoved` — the shape that round-trips
// over comm. Markers are a List<Widget>; everything else is marshalable Strings.
ext.EwtMapView? ewtMapView;
// A plain value for params typed by a type parameter (DropdownMenuItem.value,
// Radio.value): equal when its text is, so a rebuilt value matches the kept one (#115).
ext.EwtValue? ewtValue;
ext.EwtValueMethods? ewtValueMethods;
w.BuildContext? buildContext;
w.Color? color;
w.Transform? transform;
w.Opacity? opacity;
w.Stack? stack;
w.BoxConstraints? boxConstraints;
w.Container? container;
RenderObject? renderObject;
w.RenderBox? renderBox;
StackParentData? stackParentData;
FlexParentData? flexParentData;
w.Positioned? positioned;
w.BoxDecoration? boxDecoration;
w.Radius? radius;
w.BorderRadius? borderRadius;
w.BoxShadow? boxShadow;
w.Padding? padding;
w.EdgeInsets? edgeInsets;
w.BorderSide? borderSide;
w.Border? border;
w.RoundedRectangleBorder? roundedRectangleBorder;
w.TickerProvider? tickerProvider;
w.AnimationController? animationController;
w.AnimatedBuilder? animatedBuilder;
w.Offset? offset;
w.Velocity? velocity;
w.TapDownDetails? tapDownDetails;
w.TapUpDetails? tapUpDetails;
g.TapMoveDetails? tapMoveDetails;
g.TapDragDownDetails? tapDragDownDetails;
g.TapDragUpDetails? tapDragUpDetails;
g.TapDragStartDetails? tapDragStartDetails;
g.TapDragUpdateDetails? tapDragUpdateDetails;
g.TapDragEndDetails? tapDragEndDetails;
g.LongPressDownDetails? longPressDownDetails;
w.LongPressStartDetails? longPressStartDetails;
w.LongPressMoveUpdateDetails? longPressMoveUpdateDetails;
w.LongPressEndDetails? longPressEndDetails;
w.DragDownDetails? dragDownDetails;
w.DragStartDetails? dragStartDetails;
w.DragUpdateDetails? dragUpdateDetails;
w.DragEndDetails? dragEndDetails;
w.ScaleStartDetails? scaleStartDetails;
w.ScaleUpdateDetails? scaleUpdateDetails;
w.ScaleEndDetails? scaleEndDetails;
w.ForcePressDetails? forcePressDetails;
w.DraggableDetails? draggableDetails;
w.DragTargetDetails? dragTargetDetails;
g.PointerDownEvent? pointerDownEvent;
g.PointerUpEvent? pointerUpEvent;
g.PointerEnterEvent? pointerEnterEvent;
g.PointerExitEvent? pointerExitEvent;
g.PointerHoverEvent? pointerHoverEvent;
w.Curve? curve;
w.Cubic? cubic;
w.ThreePointCubic? threePointCubic;
w.ElasticOutCurve? elasticOutCurve;
w.ElasticInCurve? elasticInCurve;
w.ElasticInOutCurve? elasticInOutCurve;
w.Curves? curves;
w.CurvedAnimation? curvedAnimation;
w.SizedBox? sizedBox;
w.Alignment? alignment;
w.AlignmentDirectional? alignmentDirectional;
w.MouseRegion? mouseRegion;
w.FontWeight? fontWeight;
Duration? duration;
w.Expanded? expanded;
w.SafeArea? safeArea;
w.MatrixTransition? matrixTransition;
w.RotationTransition? rotationTransition;
w.FadeTransition? fadeTransition;
w.ScaleTransition? scaleTransition;
w.Align? align;
w.AspectRatio? aspectRatio;
w.ClipOval? clipOval;
w.ClipRRect? clipRRect;
w.ClipRect? clipRect;
w.ClipRSuperellipse? clipRSuperellipse;
w.ColoredBox? coloredBox;
w.ConstrainedBox? constrainedBox;
w.DecoratedBox? decoratedBox;
w.FittedBox? fittedBox;
w.FractionallySizedBox? fractionallySizedBox;
w.IntrinsicHeight? intrinsicHeight;
w.IntrinsicWidth? intrinsicWidth;
w.LimitedBox? limitedBox;
w.Placeholder? placeholder;
w.Spacer? spacer;
w.Visibility? visibility;
w.RotatedBox? rotatedBox;
w.Baseline? baseline;
w.DefaultTextStyle? defaultTextStyle;
w.Directionality? directionality;
w.OverflowBox? overflowBox;
w.AbsorbPointer? absorbPointer;
w.IgnorePointer? ignorePointer;
w.RepaintBoundary? repaintBoundary;
w.FractionalTranslation? fractionalTranslation;
w.UnconstrainedBox? unconstrainedBox;
w.FlutterLogo? flutterLogo;
w.PhysicalModel? physicalModel;
w.Banner? banner;
w.AnimatedContainer? animatedContainer;
w.AnimatedOpacity? animatedOpacity;
w.AnimatedPadding? animatedPadding;
w.AnimatedAlign? animatedAlign;
w.ListView? listView;
w.GridView? gridView;
w.PageView? pageView;
w.ListWheelScrollView? listWheelScrollView;
w.Flex? flex;

w.AnimatedSize? animatedSize;
w.AnimatedScale? animatedScale;
w.AnimatedRotation? animatedRotation;
w.AnimatedSlide? animatedSlide;
w.AnimatedCrossFade? animatedCrossFade;

w.SlideTransition? slideTransition;
w.SizeTransition? sizeTransition;

w.IndexedStack? indexedStack;
w.Flexible? flexible;

w.InteractiveViewer? interactiveViewer;

w.Draggable? draggable;
w.DragTarget? dragTarget;
w.Hero? hero;

w.AnimatedSwitcher? animatedSwitcher;

w.ImageFilter? imageFilter;
w.ColorFilter? colorFilter;
w.BackdropFilter? backdropFilter;
w.ColorFiltered? colorFiltered;
w.ImageFiltered? imageFiltered;

w.HeroMode? heroMode;
w.BlockSemantics? blockSemantics;
w.MergeSemantics? mergeSemantics;
w.ExcludeSemantics? excludeSemantics;
w.IndexedSemantics? indexedSemantics;
w.AutomaticKeepAlive? automaticKeepAlive;
w.SliverToBoxAdapter? sliverToBoxAdapter;
w.ListBody? listBody;
w.Title? title;
w.GridPaper? gridPaper;
w.NavigationToolbar? navigationToolbar;

w.CheckedModeBanner? checkedModeBanner;
w.IgnoreBaseline? ignoreBaseline;
w.TickerMode? tickerMode;
w.TapRegionSurface? tapRegionSurface;
w.LookupBoundary? lookupBoundary;
w.SemanticsDebugger? semanticsDebugger;
w.ExcludeFocus? excludeFocus;
w.ExcludeFocusTraversal? excludeFocusTraversal;
w.AutofillGroup? autofillGroup;
w.PositionedDirectional? positionedDirectional;
m.VerticalDivider? verticalDivider;
m.ExpandIcon? expandIcon;

w.SliverPadding? sliverPadding;
w.SliverOpacity? sliverOpacity;
w.SliverIgnorePointer? sliverIgnorePointer;
w.SliverOffstage? sliverOffstage;
w.SliverSafeArea? sliverSafeArea;
w.SliverVisibility? sliverVisibility;
w.SliverMainAxisGroup? sliverMainAxisGroup;
w.SliverCrossAxisGroup? sliverCrossAxisGroup;
w.SliverFillRemaining? sliverFillRemaining;
w.SliverEnsureSemantics? sliverEnsureSemantics;
w.SliverConstrainedCrossAxis? sliverConstrainedCrossAxis;
w.CustomScrollView? customScrollView;
m.DrawerHeader? drawerHeader;
m.SelectionArea? selectionArea;

w.SizeChangedLayoutNotifier? sizeChangedLayoutNotifier;
w.DraggableScrollableActuator? draggableScrollableActuator;
w.ScrollNotificationObserver? scrollNotificationObserver;
w.ModalBarrier? modalBarrier;
w.Listener? listener;
w.OverflowBar? overflowBar;
w.DefaultSelectionStyle? defaultSelectionStyle;
m.Ink? ink;
m.BottomAppBar? bottomAppBar;
m.ChoiceChip? choiceChip;
m.FilterChip? filterChip;
m.ActionChip? actionChip;
m.SimpleDialog? simpleDialog;
m.SimpleDialogOption? simpleDialogOption;

m.CircleBorder? circleBorder;
m.StadiumBorder? stadiumBorder;
m.BeveledRectangleBorder? beveledRectangleBorder;
m.ContinuousRectangleBorder? continuousRectangleBorder;
m.LinearBorder? linearBorder;
m.StarBorder? starBorder;
m.MaterialBanner? materialBanner;
m.TabPageSelectorIndicator? tabPageSelectorIndicator;
w.ReorderableDragStartListener? reorderableDragStartListener;
w.ReorderableDelayedDragStartListener? reorderableDelayedDragStartListener;
m.AboutListTile? aboutListTile;
// MenuAcceleratorLabel skipped: emits invalid Dart (nullable-of-nullable
// `void Function(int)??` for stripAcceleratorMarkers.setIndex) and references
// top-level `defaultLabelBuilder` that the generated factories file cannot import.

m.Dialog? dialog;
// FlexibleSpaceBar skipped: references CollapseMode + StretchMode enums the generator does not emit.
m.GridTile? gridTile;
m.GridTileBar? gridTileBar;
m.RefreshProgressIndicator? refreshProgressIndicator;
m.InputDecorator? inputDecorator;
// ToggleButtons skipped: required `isSelected: List<bool>` — the FFM ptrList
// helper has no List<Boolean> overload yet.
m.UserAccountsDrawerHeader? userAccountsDrawerHeader;
m.InputChip? inputChip;
// CupertinoPopupSurface skipped: generator emits invalid Java for its
// filter-matrix constants (writes `1.74()` instead of literals in a getter body).

w.AlignTransition? alignTransition;
w.AnimatedDefaultTextStyle? animatedDefaultTextStyle;
w.AnimatedFractionallySizedBox? animatedFractionallySizedBox;
w.AnimatedPositioned? animatedPositioned;
w.AnimatedPositionedDirectional? animatedPositionedDirectional;
w.DisplayFeatureSubScreen? displayFeatureSubScreen;
w.ErrorWidget? errorWidget;
w.RestorationScope? restorationScope;
w.RootRestorationScope? rootRestorationScope;
w.StretchingOverscrollIndicator? stretchingOverscrollIndicator;
w.TapRegion? tapRegion;
w.TextFieldTapRegion? textFieldTapRegion;

m.Durations? durations;
m.ColorScheme? colorScheme;
m.TextTheme? textTheme;
m.VisualDensity? visualDensity;
m.ThemeData? themeData;
m.MaterialAccentColor? materialAccentColor;
m.MaterialColor? materialColor;
m.Colors? colors;
m.Material? material;
m.IconButton? iconButton;
m.AppBar? appBar;
m.Scaffold? scaffold;
m.MaterialApp? materialApp;
m.FloatingActionButton? floatingActionButton;
m.Icons? icons;
m.Theme? theme;
m.ElevatedButton? elevatedButton;
m.OutlinedButton? outlinedButton;
m.TextButton? textButton;
m.NavigatorState? navigatorState;
m.Navigator? navigator;
m.AlertDialog? alertDialog;
m.InputDecoration? inputDecoration;
m.TextField? textField;
m.TextDecoration? textDecoration;
m.Divider? divider;
m.FilledButton? filledButton;
m.OutlineInputBorder? outlineInputBorder;
m.SnackBarAction? snackBarAction;
m.SnackBar? snackBar;
m.ScaffoldMessenger? scaffoldMessenger;
m.Card? card;
m.Chip? chip;
w.GestureDetector? gestureDetector;
m.ListTile? listTile;
w.Wrap? wrap;
w.SingleChildScrollView? singleChildScrollView;
m.CircularProgressIndicator? circularProgressIndicator;
m.LinearProgressIndicator? linearProgressIndicator;
m.Checkbox? checkbox;
m.Switch? aSwitch;
m.Slider? slider;
m.Drawer? drawer;
m.Tooltip? tooltip;
m.Tab? tab;
m.TabBar? tabBar;
m.TabBarView? tabBarView;
m.DefaultTabController? defaultTabController;
m.CheckboxListTile? checkboxListTile;
m.SwitchListTile? switchListTile;
m.Badge? badge;
m.SelectableText? selectableText;
m.InkWell? inkWell;

m.DataTable? dataTable;
m.DataColumn? dataColumn;
m.DataRow? dataRow;
m.DataCell? dataCell;
m.DropdownMenuEntry? dropdownMenuEntry;
m.DropdownMenuItem? dropdownMenuItem;
m.DropdownButton? dropdownButton;
m.Radio? radio;
w.RadioGroup? radioGroup;
m.RadioListTile? radioListTile;
m.ExpansionTile? expansionTile;
m.ExpansionPanel? expansionPanel;
m.ExpansionPanelList? expansionPanelList;
m.ExpansionPanelRadio? expansionPanelRadio;
m.NavigationRail? navigationRail;
m.NavigationRailDestination? navigationRailDestination;
m.NavigationBar? navigationBar;
m.NavigationDestination? navigationDestination;
m.NavigationDrawer? navigationDrawer;
m.NavigationDrawerDestination? navigationDrawerDestination;
m.PopupMenuButton? popupMenuButton;
m.PopupMenuItem? popupMenuItem;
m.PopupMenuDivider? popupMenuDivider;
m.CheckedPopupMenuItem? checkedPopupMenuItem;
m.CircleAvatar? circleAvatar;
m.Scrollbar? scrollbar;

m.MenuBar? menuBar;
m.MenuAnchor? menuAnchor;
m.SubmenuButton? submenuButton;
m.MenuItemButton? menuItemButton;
m.CheckboxMenuButton? checkboxMenuButton;
m.RadioMenuButton? radioMenuButton;

DateTime? dateTime;
m.TimeOfDay? timeOfDay;
m.DatePickerDialog? datePickerDialog;
m.CalendarDatePicker? calendarDatePicker;
m.TimePickerDialog? timePickerDialog;
m.DateRangePickerDialog? dateRangePickerDialog;
m.YearPicker? yearPicker;
m.InputDatePickerFormField? inputDatePickerFormField;

m.SearchBar? searchBar;

c.CupertinoApp? cupertinoApp;
c.CupertinoPageScaffold? cupertinoPageScaffold;
c.CupertinoNavigationBar? cupertinoNavigationBar;
c.CupertinoSliverNavigationBar? cupertinoSliverNavigationBar;
c.CupertinoTabView? cupertinoTabView;
c.CupertinoButton? cupertinoButton;
c.CupertinoSwitch? cupertinoSwitch;
c.CupertinoSlider? cupertinoSlider;
c.CupertinoSearchTextField? cupertinoSearchTextField;
c.CupertinoActivityIndicator? cupertinoActivityIndicator;
c.CupertinoListSection? cupertinoListSection;
c.CupertinoListTile? cupertinoListTile;
c.CupertinoListTileChevron? cupertinoListTileChevron;
c.CupertinoFormSection? cupertinoFormSection;
c.CupertinoFormRow? cupertinoFormRow;
c.CupertinoPicker? cupertinoPicker;
c.CupertinoAlertDialog? cupertinoAlertDialog;
c.CupertinoActionSheet? cupertinoActionSheet;
c.CupertinoDialogAction? cupertinoDialogAction;
c.CupertinoActionSheetAction? cupertinoActionSheetAction;
c.CupertinoIcons? cupertinoIcons;
c.CupertinoTextField? cupertinoTextField;
c.CupertinoCheckbox? cupertinoCheckbox;
// CupertinoScrollbar skipped: references private constants (defaultRadius/defaultRadiusWhileDragging)
c.CupertinoExpansionTile? cupertinoExpansionTile;
// CupertinoDatePicker skipped: getColumnWidth requires list-of-string marshaling not yet supported; no widget constructor in C factories
c.CupertinoTimerPicker? cupertinoTimerPicker;
c.CupertinoNavigationBarBackButton? cupertinoNavigationBarBackButton;
c.CupertinoTabBar? cupertinoTabBar;
c.CupertinoTabScaffold? cupertinoTabScaffold;
// CupertinoSliverRefreshControl skipped: RefreshCallback name collision between cupertino and material
c.CupertinoContextMenu? cupertinoContextMenu;
c.CupertinoContextMenuAction? cupertinoContextMenuAction;
w.BottomNavigationBarItem? bottomNavigationBarItem;

// --- Batch 1: basic builders, semantics, and Material button icons ---
// Builder skipped: the emitted Java class name `Builder` collides with `import org.immutables.builder.Builder`, so `@Builder.Factory` resolves to the widget class itself (no inner Factory) and Immutables silently drops the entire round — every other widget's `@Builder.Factory` builder disappears too.
w.LayoutBuilder? layoutBuilder;
w.OrientationBuilder? orientationBuilder;
w.PreferredSize? preferredSize;
// Semantics skipped: extends private `_SemanticsBase` which carries a `dynamic` field — generator hits "No AGen for dynamic" (same shape as private-supertype landmine noted for DropdownMenuItem).
// MetaData skipped: `dynamic metaData` field — ObjStGen.writeJavaFieldAccessor calls getGen(dynamic) and throws "No AGen for dynamic".
w.IconTheme? iconTheme;
m.BackButton? backButton;
m.CloseButton? closeButton;
m.DrawerButton? drawerButton;
m.EndDrawerButton? endDrawerButton;
m.BackButtonIcon? backButtonIcon;
m.CloseButtonIcon? closeButtonIcon;
m.DrawerButtonIcon? drawerButtonIcon;
m.EndDrawerButtonIcon? endDrawerButtonIcon;
m.AnimatedTheme? animatedTheme;
m.AboutDialog? aboutDialog;

// --- Batch 2: interaction (focus/form/table/image) + Material controls ---
w.Focus? focus;
w.FocusScope? focusScope;
w.Form? form;
w.PrimaryScrollController? primaryScrollController;
w.StatefulBuilder? statefulBuilder;
// Table skipped: `columnWidths: Map<int, TableColumnWidth>` — TableColumnWidth is an abstract Flutter class; the emitter picks it up as a Java type but never emits `TableColumnWidth.java`, so the Immutables-generated `TableTableBuilder` can't resolve the type. Same abstract-factory-host shape as ShapeBorder would need.
w.TableCell? tableCell;
w.Image? image;
w.ImageIcon? imageIcon;
m.ButtonBar? buttonBar;
m.BottomSheet? bottomSheet;
// RangeSlider skipped: references `kMinInteractiveDimension()` — a private top-level Flutter constant — in the emitted `getMinInteractiveDimension` accessor. Same private-member-default landmine noted in generator-limits memory.
m.RangeValues? rangeValues;
m.DropdownMenuTheme? dropdownMenuTheme;
m.DrawerController? drawerController;

// --- Batch 3: Material theme wrappers ---
m.AppBarTheme? appBarTheme;
m.CardTheme? cardTheme;
m.DialogTheme? dialogTheme;
m.DividerTheme? dividerTheme;
m.ChipTheme? chipTheme;
m.CheckboxTheme? checkboxTheme;
m.RadioTheme? radioTheme;
m.SwitchTheme? switchTheme;
m.SliderTheme? sliderTheme;
m.TabBarTheme? tabBarTheme;
m.TooltipTheme? tooltipTheme;
m.SnackBarTheme? snackBarTheme;
m.BadgeTheme? badgeTheme;
m.ProgressIndicatorTheme? progressIndicatorTheme;
m.PopupMenuTheme? popupMenuTheme;

// --- Batch 4: more theme wrappers ---
m.BottomNavigationBarTheme? bottomNavigationBarTheme;
m.BottomSheetTheme? bottomSheetTheme;
m.DrawerTheme? drawerTheme;
m.NavigationBarTheme? navigationBarTheme;
m.NavigationDrawerTheme? navigationDrawerTheme;
m.NavigationRailTheme? navigationRailTheme;
m.MenuTheme? menuTheme;
m.MenuBarTheme? menuBarTheme;
m.MenuButtonTheme? menuButtonTheme;
m.SearchBarTheme? searchBarTheme;
m.SearchViewTheme? searchViewTheme;
m.ExpansionTileTheme? expansionTileTheme;
m.TextSelectionTheme? textSelectionTheme;
m.DatePickerTheme? datePickerTheme;
m.TimePickerTheme? timePickerTheme;

// --- Batch 5: button themes + misc Material ---
m.ElevatedButtonTheme? elevatedButtonTheme;
m.TextButtonTheme? textButtonTheme;
m.OutlinedButtonTheme? outlinedButtonTheme;
m.FilledButtonTheme? filledButtonTheme;
m.IconButtonTheme? iconButtonTheme;
m.FloatingActionButtonTheme? floatingActionButtonTheme;
m.SegmentedButtonTheme? segmentedButtonTheme;
m.DataTableTheme? dataTableTheme;
m.ToggleButtonsTheme? toggleButtonsTheme;
m.ActionIconTheme? actionIconTheme;
m.CarouselViewTheme? carouselViewTheme;
m.BottomAppBarTheme? bottomAppBarTheme;
m.ButtonTheme? buttonTheme;
m.MaterialButton? materialButton;
m.RawMaterialButton? rawMaterialButton;

// --- Batch 6: transitions, slivers, keep-alive / defaults ---
// KeepAlive skipped: extends `ParentDataWidget<KeepAliveParentDataMixin>` — KeepAliveParentDataMixin is a Flutter mixin the generator does not emit as a Java class, so the emitted `extends ParentDataWidget<KeepAliveParentDataMixin>` fails to resolve.
w.DefaultTextHeightBehavior? defaultTextHeightBehavior;
w.DefaultAssetBundle? defaultAssetBundle;
w.PageStorage? pageStorage;
w.PageStorageBucket? pageStorageBucket;
w.PositionedTransition? positionedTransition;
w.DecoratedBoxTransition? decoratedBoxTransition;
w.RelativePositionedTransition? relativePositionedTransition;
w.DecoratedSliver? decoratedSliver;
w.SliverList? sliverList;
w.SliverGrid? sliverGrid;
w.SliverFillViewport? sliverFillViewport;
w.SliverAnimatedOpacity? sliverAnimatedOpacity;
w.PinnedHeaderSliver? pinnedHeaderSliver;
w.FocusTraversalGroup? focusTraversalGroup;

// --- Batch 7: more slivers + FadeInImage + Material Stepper ---
w.SliverFadeTransition? sliverFadeTransition;
w.SliverFixedExtentList? sliverFixedExtentList;
w.SliverPrototypeExtentList? sliverPrototypeExtentList;
w.SliverResizingHeader? sliverResizingHeader;
// SliverCrossAxisExpanded skipped: extends `ParentDataWidget<SliverPhysicalContainerParentData>` — SliverPhysicalContainerParentData is a Flutter parent-data class the generator does not emit, same shape as KeepAlive/KeepAliveParentDataMixin.
w.SliverFloatingHeader? sliverFloatingHeader;
w.SliverSemantics? sliverSemantics;
w.SliverVariedExtentList? sliverVariedExtentList;
m.SliverAppBar? sliverAppBar;
w.FadeInImage? fadeInImage;
w.NavigatorPopHandler? navigatorPopHandler;
w.RawImage? rawImage;
m.Stepper? stepper;
m.Step? step;
m.TabPageSelector? tabPageSelector;
m.CarouselView? carouselView;

// --- Batch 8: mergeable material, selection toolbars, extras ---
m.MergeableMaterial? mergeableMaterial;
m.MaterialSlice? materialSlice;
m.MaterialGap? materialGap;
m.DesktopTextSelectionToolbar? desktopTextSelectionToolbar;
m.DesktopTextSelectionToolbarButton? desktopTextSelectionToolbarButton;
m.TextSelectionToolbar? textSelectionToolbar;
m.TextSelectionToolbarTextButton? textSelectionToolbarTextButton;
m.RefreshIndicator? refreshIndicator;
m.BackButtonListener? backButtonListener;
// AdaptiveTextSelectionToolbar skipped: generator crashes with "Null check operator used on a null value" in Types.getGen — one of the static factories takes an unbounded type parameter (`T` with no `extends`) which the emitter dereferences via `bound!.element!`.
// SharedAppData skipped: static `getValue<K, V>(...)` factory has unbounded type parameters — generator's static-factory emitter dereferences `bound!.element!` in Types.getGen and crashes with "Null check operator used on a null value".
// DefaultTextEditingShortcuts skipped: emitted Java literal-inlines a Dart Map with named-arg constructor calls (`SingleActivator(LogicalKeyboardKey.backspace, shift: true)`) which is invalid Java. The default-value inliner needs to strip / translate Dart named args.
w.FocusableActionDetector? focusableActionDetector;
w.OverlayPortal? overlayPortal;
w.HeroControllerScope? heroControllerScope;

// --- Batch 9: composited transforms, magnifier, more Material ---
w.CompositedTransformTarget? compositedTransformTarget;
w.CompositedTransformFollower? compositedTransformFollower;
w.RawMagnifier? rawMagnifier;
w.KeyboardListener? keyboardListener;
w.RawScrollbar? rawScrollbar;
m.RawChip? rawChip;
m.SegmentedButton? segmentedButton;
c.CupertinoRadio? cupertinoRadio;
// CupertinoTheme skipped: has static methods (`brightnessOf`, `maybeBrightnessOf`) that make the generator emit `_createCupertinoThemeObjSt(CupertinoTheme?)` in factories_gen.dart — but the ObjSt struct is `typedef struct { int id; DartObj child; } CupertinoThemeObjSt;`, whose body ffigen dedupes with other identically-shaped anonymous structs, so the type never lands in `widgets_bindings_generated.dart`. Same shape hits any widget with static returns + trivial ObjSt.
c.CupertinoTextFormFieldRow? cupertinoTextFormFieldRow;
// CupertinoScrollBehavior skipped: pulls its `ScrollBehavior` supertype into the Java surface, which references `_bouncingPhysics()` / `_clampingPhysics()` / `BouncingScrollPhysics` / `RangeMaintainingScrollPhysics` / `ClampingScrollPhysics` / `ScrollDecelerationRate` — none of them emitted (private helpers + unregistered ScrollPhysics subclasses).
w.SnapshotWidget? snapshotWidget;
w.ShrinkWrappingViewport? shrinkWrappingViewport;
// Viewport skipped: same ffigen-drops-trivial-ObjSt landmine as CupertinoTheme — the static `getDefaultCrossAxisDirection` makes the generator emit `_createViewportObjSt`, and ffigen doesn't emit the type.
w.ScrollNotificationObserverScope? scrollNotificationObserverScope;

// --- Batch 10: more Cupertino + simple basics ---
w.SizedOverflowBox? sizedOverflowBox;
c.CupertinoDynamicColor? cupertinoDynamicColor;
c.CupertinoTypography? cupertinoTypography;
// PageTransitionsTheme skipped: emitted `_defaultBuilders()` inlines a Java Map referencing `ZoomPageTransitionsBuilder`, `CupertinoPageTransitionsBuilder` — PageTransitionsBuilder subclasses that aren't in the emitted set. Same private-defaults + missing-subclass shape as CupertinoScrollBehavior.
m.RawSnackBar? rawSnackBar;
m.MergeableMaterialItem? mergeableMaterialItem;
w.RawKeyboardListener? rawKeyboardListener;
c.CupertinoModalPopup? cupertinoModalPopup;
c.CupertinoActionSheetLabel? cupertinoActionSheetLabel;

// --- Batch 11: sliver layout builder + Cupertino theme data ---
// SliverLayoutBuilder skipped: extends `ConstrainedLayoutBuilder<SliverConstraints>` — SliverConstraints is a Constraints subclass not currently emitted. Add SliverConstraints to the emitted set (or make it opaque like other Constraints subclasses) to enable.
w.TableRow? tableRow;
w.SelectionListener? selectionListener;
c.CupertinoThemeData? cupertinoThemeData;
c.CupertinoTextThemeData? cupertinoTextThemeData;
c.CupertinoIconThemeData? cupertinoIconThemeData;
// ExpansionTileController skipped: pulls ChangeNotifier into the emitted set; emitter writes `extends NativeObj, ChangeNotifierI` (invalid Java — should be `extends NativeObj implements ChangeNotifierI`). Generator bug in the interface-vs-supertype split.
w.NestedScrollView? nestedScrollView;
m.SliderComponentShape? sliderComponentShape;

// --- Batch 12: scroll physics family — skipped as a group ---
// ScrollPhysics + subclasses (BouncingScrollPhysics, ClampingScrollPhysics,
// RangeMaintainingScrollPhysics, AlwaysScrollableScrollPhysics,
// NeverScrollableScrollPhysics, PageScrollPhysics) cannot be added yet:
// adding them causes jextract to fail (exit 5) — the appended structs push
// the C header past a size / recursion limit jextract enforces. The physics
// samples in type_samples.dart still work because they emit as opaque
// NativeObj references; giving them real ObjSt structs breaks the toolchain.
m.Feedback? feedback;

// --- Batch 13: theme DATA value types ---
m.CardThemeData? cardThemeData;
m.DialogThemeData? dialogThemeData;
m.DividerThemeData? dividerThemeData;
m.ChipThemeData? chipThemeData;
m.CheckboxThemeData? checkboxThemeData;
m.RadioThemeData? radioThemeData;
m.SwitchThemeData? switchThemeData;
m.SliderThemeData? sliderThemeData;
m.TabBarThemeData? tabBarThemeData;
m.TooltipThemeData? tooltipThemeData;
m.SnackBarThemeData? snackBarThemeData;
m.BadgeThemeData? badgeThemeData;
m.PopupMenuThemeData? popupMenuThemeData;
m.MenuThemeData? menuThemeData;
m.MenuBarThemeData? menuBarThemeData;

// --- Batch 14: more theme data value types ---
m.AppBarThemeData? appBarThemeData;
m.ActionIconThemeData? actionIconThemeData;
m.BottomAppBarThemeData? bottomAppBarThemeData;
m.BottomNavigationBarThemeData? bottomNavigationBarThemeData;
m.BottomSheetThemeData? bottomSheetThemeData;
m.DrawerThemeData? drawerThemeData;
m.DropdownMenuThemeData? dropdownMenuThemeData;
m.ExpansionTileThemeData? expansionTileThemeData;
m.NavigationBarThemeData? navigationBarThemeData;
m.NavigationDrawerThemeData? navigationDrawerThemeData;
m.NavigationRailThemeData? navigationRailThemeData;
m.ProgressIndicatorThemeData? progressIndicatorThemeData;
m.MenuButtonThemeData? menuButtonThemeData;
m.SearchBarThemeData? searchBarThemeData;
m.SearchViewThemeData? searchViewThemeData;

// --- Batch 15: button + picker theme data types ---
m.CarouselViewThemeData? carouselViewThemeData;
m.DataTableThemeData? dataTableThemeData;
m.DatePickerThemeData? datePickerThemeData;
m.TimePickerThemeData? timePickerThemeData;
m.ElevatedButtonThemeData? elevatedButtonThemeData;
m.FilledButtonThemeData? filledButtonThemeData;
m.OutlinedButtonThemeData? outlinedButtonThemeData;
m.TextButtonThemeData? textButtonThemeData;
m.IconButtonThemeData? iconButtonThemeData;
m.FloatingActionButtonThemeData? floatingActionButtonThemeData;
m.SegmentedButtonThemeData? segmentedButtonThemeData;
m.ToggleButtonsThemeData? toggleButtonsThemeData;
m.TextSelectionThemeData? textSelectionThemeData;
m.ButtonThemeData? buttonThemeData;
// MaterialInkController skipped: same ChangeNotifier landmine (`extends NativeObj, ChangeNotifierI`).
w.AnimatedPhysicalModel? animatedPhysicalModel;
c.CupertinoDesktopTextSelectionToolbar? cupertinoDesktopTextSelectionToolbar;
c.CupertinoFocusHalo? cupertinoFocusHalo;
c.CupertinoLinearActivityIndicator? cupertinoLinearActivityIndicator;
c.CupertinoPageScaffoldBackgroundColor? cupertinoPageScaffoldBackgroundColor;
c.CupertinoPickerDefaultSelectionOverlay? cupertinoPickerDefaultSelectionOverlay;
c.CupertinoUserInterfaceLevel? cupertinoUserInterfaceLevel;
w.DisableWidgetInspectorScope? disableWidgetInspectorScope;
w.DragBoundary? dragBoundary;
m.DropdownButtonHideUnderline? dropdownButtonHideUnderline;
w.EnableWidgetInspectorScope? enableWidgetInspectorScope;
m.FlexibleSpaceBarSettings? flexibleSpaceBarSettings;
w.DeviceOrientationBuilder? deviceOrientationBuilder;
w.KeyedSubtree? keyedSubtree;
m.LicensePage? licensePage;
w.LongPressDraggable? longPressDraggable;
m.MenuAcceleratorCallbackBinding? menuAcceleratorCallbackBinding;
w.PerformanceOverlay? performanceOverlay;
w.PopScope? popScope;
w.SelectionContainer? selectionContainer;
w.SensitiveContent? sensitiveContent;
w.ShortcutRegistrar? shortcutRegistrar;
w.StretchEffect? stretchEffect;
m.TooltipVisibility? tooltipVisibility;
w.Size? size;
w.BackdropGroup? backdropGroup;
m.BottomNavigationBar? bottomNavigationBar;
w.ClipPath? clipPath;
c.CupertinoMagnifier? cupertinoMagnifier;
w.GlowingOverscrollIndicator? glowingOverscrollIndicator;
m.Magnifier? magnifier;
m.MaterialBannerThemeData? materialBannerThemeData;
m.MaterialBannerTheme? materialBannerTheme;
w.Overlay? overlay;
w.SliverClipRRect? sliverClipRRect;
w.SliverClipRect? sliverClipRect;
m.TableRowInkWell? tableRowInkWell;
w.UnmanagedRestorationScope? unmanagedRestorationScope;
c.CupertinoMenuDivider? cupertinoMenuDivider;
c.CupertinoTextSelectionToolbar? cupertinoTextSelectionToolbar;
w.Offstage? offstage;
c.CupertinoTextSelectionToolbarButton? cupertinoTextSelectionToolbarButton;
c.CupertinoDesktopTextSelectionToolbarButton? cupertinoDesktopTextSelectionToolbarButton;
c.CupertinoMenuItem? cupertinoMenuItem;
w.CustomPaint? customPaint;
m.InputDecorationTheme? inputDecorationTheme;
m.ListTileTheme? listTileTheme;
w.RawGestureDetector? rawGestureDetector;
c.CupertinoMenuAnchor? cupertinoMenuAnchor;
m.DropdownButtonFormField? dropdownButtonFormField;
w.SliverReorderableList? sliverReorderableList;
m.InkResponse? inkResponse;
w.ReorderableList? reorderableList;
m.ReorderableListView? reorderableListView;
w.AnimatedList? animatedList;
w.SliverAnimatedList? sliverAnimatedList;
w.RawTooltip? rawTooltip;
w.TextSelectionGestureDetector? textSelectionGestureDetector;
m.TextFormField? textFormField;
w.Intent? intent;
w.CallbackAction? callbackAction;
w.ActionListener? actionListener;
w.TextSelectionToolbarAnchors? textSelectionToolbarAnchors;
c.CupertinoAdaptiveTextSelectionToolbar? cupertinoAdaptiveTextSelectionToolbar;
w.ContextMenuButtonItem? contextMenuButtonItem;
m.SpellCheckSuggestionsToolbar? spellCheckSuggestionsToolbar;
w.SliverGridDelegateWithFixedCrossAxisCount? sliverGridDelegateWithFixedCrossAxisCount;
w.SliverAnimatedGrid? sliverAnimatedGrid;
w.AnimatedGrid? animatedGrid;
m.ButtonBarThemeData? buttonBarThemeData;
m.ButtonBarTheme? buttonBarTheme;
w.DesktopTextSelectionToolbarLayoutDelegate? desktopTextSelectionToolbarLayoutDelegate;
w.CustomSingleChildLayout? customSingleChildLayout;
w.NumericFocusOrder? numericFocusOrder;
w.FocusTraversalOrder? focusTraversalOrder;

s.SubState? subState;
s.SubStatefulWidget? subStatefulWidget;
s.SubStatelessWidget? subStatelessWidget;
sas.SubAnimatedState? subAnimatedState;

acm.AnimationControllerMethods? animationControllerMethods;
sasm.SubAnimatedStateMethods? subAnimatedStateMethods;
tddm.TapDownDetailsMethods? tapDownDetailsMethods;
tudm.TapUpDetailsMethods? tapUpDetailsMethods;
tmdm.TapMoveDetailsMethods? tapMoveDetailsMethods;
lpddm.LongPressDownDetailsMethods? longPressDownDetailsMethods;
lpsdm.LongPressStartDetailsMethods? longPressStartDetailsMethods;
lpmudm.LongPressMoveUpdateDetailsMethods? longPressMoveUpdateDetailsMethods;
lpedm.LongPressEndDetailsMethods? longPressEndDetailsMethods;
dddm.DragDownDetailsMethods? dragDownDetailsMethods;
dsdm.DragStartDetailsMethods? dragStartDetailsMethods;
dudm.DragUpdateDetailsMethods? dragUpdateDetailsMethods;
dedm.DragEndDetailsMethods? dragEndDetailsMethods;
ssdm.ScaleStartDetailsMethods? scaleStartDetailsMethods;
sudm.ScaleUpdateDetailsMethods? scaleUpdateDetailsMethods;
sedm.ScaleEndDetailsMethods? scaleEndDetailsMethods;
fpdm.ForcePressDetailsMethods? forcePressDetailsMethods;
ddmm.DraggableDetailsMethods? draggableDetailsMethods;
pem.PointerEventMethods? pointerEventMethods;
om.OffsetMethods? offsetMethods;
szm.SizeMethods? sizeMethods;
dtm.DateTimeMethods? dateTimeMethods;
fm.FutureMethods? futureMethods;

const showDialog = m.showDialog;
const showDatePicker = m.showDatePicker;
const showTimePicker = m.showTimePicker;
const showDateRangePicker = m.showDateRangePicker;
const widgetTypeOf = trh.widgetTypeOf;

void main() {
  //print('I am an index with the widgets to generate');
}
