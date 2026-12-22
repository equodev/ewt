typedef struct {
  int id;
  int inherit;
  DartObj color;
  DartObj backgroundColor;
  char* fontFamily;
  double fontSize;
  DartObj fontWeight;
  int fontStyle;
  double letterSpacing;
  double wordSpacing;
  int textBaseline;
  double height;
  int leadingDistribution;
  DartObj decoration;
  DartObj decorationColor;
  int decorationStyle;
  double decorationThickness;
  char* debugLabel;
  int overflow;
} TextStyleObjSt;
typedef struct {
  int id;
  int codePoint;
  char* fontFamily;
  char* fontPackage;
  int matchTextDirection;
} IconDataObjSt;
typedef struct {
  int id;
  IconDataObjSt icon;
  double size;
  double fill;
  double weight;
  double grade;
  double opticalSize;
  DartObj color;
  char* semanticLabel;
  int textDirection;
  int applyTextScaling;
  int blendMode;
  DartObj fontWeight;
} IconObjSt;
typedef struct {
  int id;
  int hour;
  int minute;
  int period;
  int hourOfPeriod;
  int periodOffset;
} TimeOfDayObjSt;
typedef struct {
  int id;
  char* data;
  DartObj textSpan;
  TextStyleObjSt style;
  int textAlign;
  int textDirection;
  int softWrap;
  int overflow;
  double textScaleFactor;
  int maxLines;
  char* semanticsLabel;
  char* semanticsIdentifier;
  int textWidthBasis;
  int hyphens;
  DartObj selectionColor;
} TextObjSt;
typedef struct {
  int id;
  char* text;
  char* semanticsLabel;
  char* semanticsIdentifier;
  int spellOut;
} TextSpanObjSt;
typedef struct {
  int id;
} PointerEnterEventObjSt;
typedef struct {
  int id;
} PointerExitEventObjSt;
typedef struct {
  int id;
  DartObj text;
  int textAlign;
  int textDirection;
  int softWrap;
  int overflow;
  int maxLines;
  int textWidthBasis;
  int hyphens;
  DartObj selectionColor;
  double textScaleFactor;
} RichTextObjSt;
typedef struct {
  int id;
  DartObj alignment;
  double widthFactor;
  double heightFactor;
} CenterObjSt;
typedef struct {
  int id;
  DartObj alignment;
  double widthFactor;
  double heightFactor;
} AlignObjSt;
typedef struct {
  int id;
  int direction;
  int mainAxisAlignment;
  int mainAxisSize;
  int crossAxisAlignment;
  int textDirection;
  int verticalDirection;
  int textBaseline;
  int clipBehavior;
  double spacing;
} ColumnObjSt;
typedef struct {
  int id;
  int direction;
  int mainAxisAlignment;
  int mainAxisSize;
  int crossAxisAlignment;
  int textDirection;
  int verticalDirection;
  int textBaseline;
  int clipBehavior;
  double spacing;
} FlexObjSt;
typedef struct {
  int id;
  int direction;
  int mainAxisAlignment;
  int mainAxisSize;
  int crossAxisAlignment;
  int textDirection;
  int verticalDirection;
  int textBaseline;
  int clipBehavior;
  double spacing;
} RowObjSt;
typedef struct {
  int id;
  char* edges;
  char* positions;
  double nodeWidth;
  double nodeHeight;
} EwtGraphViewObjSt;
typedef struct {
  int id;
  char* markerCoords;
  char* tileUrl;
  char* camera;
  char* polygons;
  char* polylines;
  int selected;
  char* geojson;
  double minZoom;
  double maxZoom;
} EwtMapViewObjSt;
typedef struct {
  int id;
  DartObj origin;
  DartObj alignment;
  int transformHitTests;
  int filterQuality;
} TransformObjSt;
typedef struct {
  int id;
  double opacity;
  int alwaysIncludeSemantics;
} OpacityObjSt;
typedef struct {
  int id;
  DartObj alignment;
  int textDirection;
  int fit;
  int clipBehavior;
} StackObjSt;
typedef struct {
  int id;
  double minWidth;
  double maxWidth;
  double minHeight;
  double maxHeight;
  DartObj biggest;
  DartObj smallest;
  int hasTightWidth;
  int hasTightHeight;
  int hasBoundedWidth;
  int hasBoundedHeight;
  int hasInfiniteWidth;
  int hasInfiniteHeight;
} BoxConstraintsObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj alignment;
  DartObj padding;
  DartObj color;
  int isAntiAlias;
  DartObj decoration;
  DartObj foregroundDecoration;
  BoxConstraintsObjSt constraints;
  DartObj margin;
  DartObj transformAlignment;
  int clipBehavior;
} ContainerObjSt;
typedef struct {
  int id;
  double left;
  double top;
  double right;
  double bottom;
  double width;
  double height;
} PositionedObjSt;
typedef struct {
  int id;
  DartObj color;
  DartObj border;
  DartObj borderRadius;
  int backgroundBlendMode;
  int shape;
} BoxDecorationObjSt;
typedef struct {
  int id;
  double spreadRadius;
  int blurStyle;
} BoxShadowObjSt;
typedef struct {
  int id;
  DartObj topLeft;
  DartObj topRight;
  DartObj bottomLeft;
  DartObj bottomRight;
} BorderRadiusObjSt;
typedef struct {
  int id;
  DartObj padding;
} PaddingObjSt;
typedef struct {
  int id;
  double left;
  double top;
  double right;
  double bottom;
  DartObj topLeft;
  DartObj topRight;
  DartObj bottomLeft;
  DartObj bottomRight;
} EdgeInsetsObjSt;
typedef struct {
  int id;
  DartObj color;
  double width;
  int style;
  double strokeAlign;
  double strokeInset;
  double strokeOutset;
  double strokeOffset;
} BorderSideObjSt;
typedef struct {
  int id;
  BorderSideObjSt top;
  BorderSideObjSt right;
  BorderSideObjSt bottom;
  BorderSideObjSt left;
} BorderObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
} RoundedRectangleBorderObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj animation;
} AnimatedBuilderObjSt;
typedef struct {
  int id;
  DartObj child;
} ListenableBuilderObjSt;
typedef struct {
  int id;
  DartObj pixelsPerSecond;
} VelocityObjSt;
typedef struct {
  int id;
} PointerDownEventObjSt;
typedef struct {
  int id;
} PointerUpEventObjSt;
typedef struct {
  int id;
} PointerHoverEventObjSt;
typedef struct {
  int id;
  double a;
  double b;
  double c;
  double d;
} CubicObjSt;
typedef struct {
  int id;
  DartObj a1;
  DartObj b1;
  DartObj midpoint;
  DartObj a2;
  DartObj b2;
} ThreePointCubicObjSt;
typedef struct {
  int id;
  double period;
} ElasticOutCurveObjSt;
typedef struct {
  int id;
  double period;
} ElasticInCurveObjSt;
typedef struct {
  int id;
  double period;
} ElasticInOutCurveObjSt;
typedef struct {
  int id;
  double width;
  double height;
} SizedBoxObjSt;
typedef struct {
  int id;
  double x;
  double y;
} AlignmentObjSt;
typedef struct {
  int id;
  double start;
  double y;
} AlignmentDirectionalObjSt;
typedef struct {
  int id;
  int opaque;
  int hitTestBehavior;
} MouseRegionObjSt;
typedef struct {
  int id;
  int flex;
  int fit;
} ExpandedObjSt;
typedef struct {
  int id;
  int flex;
  int fit;
} FlexibleObjSt;
typedef struct {
  int id;
  int left;
  int top;
  int right;
  int bottom;
  EdgeInsetsObjSt minimum;
  int maintainBottomViewPadding;
  DartObj child;
} SafeAreaObjSt;
typedef struct {
  int id;
  AlignmentObjSt alignment;
  int filterQuality;
  DartObj child;
  DartObj animation;
} MatrixTransitionObjSt;
typedef struct {
  int id;
  AlignmentObjSt alignment;
  int filterQuality;
  DartObj child;
  DartObj animation;
  DartObj turns;
} RotationTransitionObjSt;
typedef struct {
  int id;
  DartObj opacity;
  int alwaysIncludeSemantics;
} FadeTransitionObjSt;
typedef struct {
  int id;
  AlignmentObjSt alignment;
  int filterQuality;
  DartObj child;
  DartObj animation;
  DartObj scale;
} ScaleTransitionObjSt;
typedef struct {
  int id;
  double aspectRatio;
} AspectRatioObjSt;
typedef struct {
  int id;
  int clipBehavior;
} ClipOvalObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
  int clipBehavior;
} ClipRRectObjSt;
typedef struct {
  int id;
  int clipBehavior;
} ClipRectObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
  int clipBehavior;
} ClipRSuperellipseObjSt;
typedef struct {
  int id;
  DartObj color;
  int isAntiAlias;
} ColoredBoxObjSt;
typedef struct {
  int id;
  BoxConstraintsObjSt constraints;
} ConstrainedBoxObjSt;
typedef struct {
  int id;
  DartObj decoration;
  int position;
} DecoratedBoxObjSt;
typedef struct {
  int id;
  int fit;
  DartObj alignment;
  int clipBehavior;
} FittedBoxObjSt;
typedef struct {
  int id;
  double widthFactor;
  double heightFactor;
  DartObj alignment;
} FractionallySizedBoxObjSt;
typedef struct {
  int id;
} IntrinsicHeightObjSt;
typedef struct {
  int id;
  double stepWidth;
  double stepHeight;
} IntrinsicWidthObjSt;
typedef struct {
  int id;
  double maxWidth;
  double maxHeight;
} LimitedBoxObjSt;
typedef struct {
  int id;
  DartObj color;
  double strokeWidth;
  double fallbackWidth;
  double fallbackHeight;
  DartObj child;
} PlaceholderObjSt;
typedef struct {
  int id;
  int flex;
} SpacerObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj replacement;
  int visible;
  int maintainState;
  int maintainAnimation;
  int maintainSize;
  int maintainSemantics;
  int maintainInteractivity;
  int maintainFocusability;
} VisibilityObjSt;
typedef struct {
  int id;
  int quarterTurns;
} RotatedBoxObjSt;
typedef struct {
  int id;
  double baseline;
  int baselineType;
} BaselineObjSt;
typedef struct {
  int id;
  TextStyleObjSt style;
  int textAlign;
  int softWrap;
  int overflow;
  int maxLines;
  int textWidthBasis;
} DefaultTextStyleObjSt;
typedef struct {
  int id;
  int textDirection;
} DirectionalityObjSt;
typedef struct {
  int id;
  DartObj alignment;
  double minWidth;
  double maxWidth;
  double minHeight;
  double maxHeight;
  int fit;
} OverflowBoxObjSt;
typedef struct {
  int id;
  int absorbing;
} AbsorbPointerObjSt;
typedef struct {
  int id;
  int ignoring;
} IgnorePointerObjSt;
typedef struct {
  int id;
} RepaintBoundaryObjSt;
typedef struct {
  int id;
  DartObj translation;
  int transformHitTests;
} FractionalTranslationObjSt;
typedef struct {
  int id;
  int textDirection;
  DartObj alignment;
  int constrainedAxis;
  int clipBehavior;
  DartObj child;
} UnconstrainedBoxObjSt;
typedef struct {
  int id;
  double size;
  DartObj textColor;
  int style;
  DartObj duration;
  DartObj curve;
} FlutterLogoObjSt;
typedef struct {
  int id;
  int shape;
  int clipBehavior;
  BorderRadiusObjSt borderRadius;
  double elevation;
  DartObj color;
  DartObj shadowColor;
} PhysicalModelObjSt;
typedef struct {
  int id;
  DartObj child;
  char* message;
  int textDirection;
  int location;
  int layoutDirection;
  DartObj color;
  TextStyleObjSt textStyle;
  BoxShadowObjSt shadow;
} BannerObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj alignment;
  DartObj padding;
  DartObj decoration;
  DartObj foregroundDecoration;
  BoxConstraintsObjSt constraints;
  DartObj margin;
  DartObj transformAlignment;
  int clipBehavior;
} AnimatedContainerObjSt;
typedef struct {
  int id;
  DartObj child;
  double opacity;
  int alwaysIncludeSemantics;
} AnimatedOpacityObjSt;
typedef struct {
  int id;
  DartObj padding;
  DartObj child;
} AnimatedPaddingObjSt;
typedef struct {
  int id;
  DartObj alignment;
  DartObj child;
  double heightFactor;
  double widthFactor;
} AnimatedAlignObjSt;
typedef struct {
  int id;
  double itemExtent;
  DartObj prototypeItem;
} ListViewObjSt;
typedef struct {
  int id;
  DartObj gridDelegate;
} GridViewObjSt;
typedef struct {
  int id;
  int allowImplicitScrolling;
  char* restorationId;
  int scrollDirection;
  int reverse;
  int pageSnapping;
  int dragStartBehavior;
  int clipBehavior;
  int hitTestBehavior;
  int padEnds;
} PageViewObjSt;
typedef struct {
  int id;
  double diameterRatio;
  double perspective;
  double offAxisFraction;
  int useMagnifier;
  double magnification;
  double overAndUnderCenterOpacity;
  double itemExtent;
  double squeeze;
  int renderChildrenOutsideViewport;
  int clipBehavior;
  int hitTestBehavior;
  char* restorationId;
  int dragStartBehavior;
  int changeReportingBehavior;
} ListWheelScrollViewObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj alignment;
  DartObj curve;
  DartObj duration;
  DartObj reverseDuration;
  int clipBehavior;
} AnimatedSizeObjSt;
typedef struct {
  int id;
  DartObj child;
  double scale;
  AlignmentObjSt alignment;
  int filterQuality;
} AnimatedScaleObjSt;
typedef struct {
  int id;
  DartObj child;
  double turns;
  AlignmentObjSt alignment;
  int filterQuality;
} AnimatedRotationObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj offset;
} AnimatedSlideObjSt;
typedef struct {
  int id;
  DartObj firstChild;
  DartObj secondChild;
  int crossFadeState;
  DartObj duration;
  DartObj reverseDuration;
  DartObj firstCurve;
  DartObj secondCurve;
  DartObj sizeCurve;
  DartObj alignment;
  int excludeBottomFocus;
  int clipBehavior;
} AnimatedCrossFadeObjSt;
typedef struct {
  int id;
  int textDirection;
  int transformHitTests;
  DartObj child;
  DartObj position;
} SlideTransitionObjSt;
typedef struct {
  int id;
  int axis;
  double axisAlignment;
  DartObj alignment;
  double fixedCrossAxisSizeFactor;
  DartObj child;
  DartObj sizeFactor;
} SizeTransitionObjSt;
typedef struct {
  int id;
  DartObj alignment;
  int textDirection;
  int clipBehavior;
  int sizing;
  int index;
} IndexedStackObjSt;
typedef struct {
  int id;
  AlignmentObjSt alignment;
  int clipBehavior;
  int panAxis;
  EdgeInsetsObjSt boundaryMargin;
  DartObj child;
  int constrained;
  int panEnabled;
  int scaleEnabled;
  int trackpadScrollCausesScale;
  double scaleFactor;
  double maxScale;
  double minScale;
  double interactionEndFrictionCoefficient;
} InteractiveViewerObjSt;
typedef struct {
  int id;
  int axis;
  DartObj child;
  DartObj childWhenDragging;
  DartObj feedback;
  DartObj feedbackOffset;
  int ignoringFeedbackSemantics;
  int ignoringFeedbackPointer;
  int affinity;
  int maxSimultaneousDrags;
  int rootOverlay;
  int hitTestBehavior;
} DraggableObjSt;
typedef struct {
  int id;
  int hitTestBehavior;
} DragTargetObjSt;
typedef struct {
  int id;
  DartObj child;
  int transitionOnUserGestures;
  DartObj curve;
  DartObj reverseCurve;
} HeroObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj duration;
  DartObj reverseDuration;
  DartObj switchInCurve;
  DartObj switchOutCurve;
} AnimatedSwitcherObjSt;
typedef struct {
  int id;
  DartObj filter;
  int blendMode;
  int enabled;
} BackdropFilterObjSt;
typedef struct {
  int id;
  DartObj colorFilter;
} ColorFilteredObjSt;
typedef struct {
  int id;
  DartObj imageFilter;
  int enabled;
} ImageFilteredObjSt;
typedef struct {
  int id;
  DartObj child;
  int enabled;
} HeroModeObjSt;
typedef struct {
  int id;
  int blocking;
} BlockSemanticsObjSt;
typedef struct {
  int id;
} MergeSemanticsObjSt;
typedef struct {
  int id;
  int excluding;
} ExcludeSemanticsObjSt;
typedef struct {
  int id;
  int index;
} IndexedSemanticsObjSt;
typedef struct {
  int id;
  DartObj child;
} AutomaticKeepAliveObjSt;
typedef struct {
  int id;
} SliverToBoxAdapterObjSt;
typedef struct {
  int id;
  int mainAxis;
  int reverse;
} ListBodyObjSt;
typedef struct {
  int id;
  char* title;
  DartObj color;
  DartObj child;
} TitleObjSt;
typedef struct {
  int id;
  DartObj color;
  double interval;
  int divisions;
  int subdivisions;
  DartObj child;
} GridPaperObjSt;
typedef struct {
  int id;
  DartObj leading;
  DartObj middle;
  DartObj trailing;
  int centerMiddle;
  double middleSpacing;
} NavigationToolbarObjSt;
typedef struct {
  int id;
  DartObj child;
} CheckedModeBannerObjSt;
typedef struct {
  int id;
} IgnoreBaselineObjSt;
typedef struct {
  int id;
  int enabled;
  int forceFrames;
  DartObj child;
} TickerModeObjSt;
typedef struct {
  int id;
} TapRegionSurfaceObjSt;
typedef struct {
  int id;
} LookupBoundaryObjSt;
typedef struct {
  int id;
  DartObj child;
  TextStyleObjSt labelStyle;
} SemanticsDebuggerObjSt;
typedef struct {
  int id;
  int excluding;
  DartObj child;
} ExcludeFocusObjSt;
typedef struct {
  int id;
  int excluding;
  DartObj child;
} ExcludeFocusTraversalObjSt;
typedef struct {
  int id;
  DartObj child;
  int onDisposeAction;
} AutofillGroupObjSt;
typedef struct {
  int id;
  double start;
  double top;
  double end;
  double bottom;
  double width;
  double height;
  DartObj child;
} PositionedDirectionalObjSt;
typedef struct {
  int id;
  double width;
  double thickness;
  double indent;
  double endIndent;
  DartObj color;
  DartObj radius;
} VerticalDividerObjSt;
typedef struct {
  int id;
  int isExpanded;
  double size;
  DartObj padding;
  DartObj color;
  DartObj disabledColor;
  DartObj expandedColor;
  DartObj splashColor;
  DartObj highlightColor;
} ExpandIconObjSt;
typedef struct {
  int id;
  DartObj padding;
} SliverPaddingObjSt;
typedef struct {
  int id;
  double opacity;
  int alwaysIncludeSemantics;
} SliverOpacityObjSt;
typedef struct {
  int id;
  int ignoring;
} SliverIgnorePointerObjSt;
typedef struct {
  int id;
  int offstage;
} SliverOffstageObjSt;
typedef struct {
  int id;
  int left;
  int top;
  int right;
  int bottom;
  EdgeInsetsObjSt minimum;
  DartObj sliver;
} SliverSafeAreaObjSt;
typedef struct {
  int id;
  DartObj sliver;
  DartObj replacementSliver;
  int visible;
  int maintainState;
  int maintainAnimation;
  int maintainSize;
  int maintainSemantics;
  int maintainInteractivity;
} SliverVisibilityObjSt;
typedef struct {
  int id;
} SliverMainAxisGroupObjSt;
typedef struct {
  int id;
} SliverCrossAxisGroupObjSt;
typedef struct {
  int id;
  DartObj child;
  int hasScrollBody;
  int fillOverscroll;
} SliverFillRemainingObjSt;
typedef struct {
  int id;
} SliverEnsureSemanticsObjSt;
typedef struct {
  int id;
  double maxExtent;
  DartObj sliver;
} SliverConstrainedCrossAxisObjSt;
typedef struct {
  int id;
} CustomScrollViewObjSt;
typedef struct {
  int id;
  DartObj decoration;
  DartObj padding;
  DartObj margin;
  DartObj duration;
  DartObj curve;
  DartObj child;
} DrawerHeaderObjSt;
typedef struct {
  int id;
  DartObj child;
} SelectionAreaObjSt;
typedef struct {
  int id;
} SizeChangedLayoutNotifierObjSt;
typedef struct {
  int id;
  DartObj child;
} DraggableScrollableActuatorObjSt;
typedef struct {
  int id;
  DartObj child;
} ScrollNotificationObserverObjSt;
typedef struct {
  int id;
  DartObj color;
  int dismissible;
  int barrierSemanticsDismissible;
  char* semanticsLabel;
  char* semanticsOnTapHint;
} ModalBarrierObjSt;
typedef struct {
  int id;
  int behavior;
} ListenerObjSt;
typedef struct {
  int id;
  double spacing;
  int alignment;
  double overflowSpacing;
  int overflowAlignment;
  int overflowDirection;
  int textDirection;
} OverflowBarObjSt;
typedef struct {
  int id;
  DartObj cursorColor;
  DartObj selectionColor;
} DefaultSelectionStyleObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj padding;
  DartObj decoration;
  double width;
  double height;
} InkObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj padding;
  DartObj color;
  double elevation;
  int clipBehavior;
  double notchMargin;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  double height;
} BottomAppBarObjSt;
typedef struct {
  int id;
  double horizontal;
  double vertical;
  DartObj baseSizeAdjustment;
} VisualDensityObjSt;
typedef struct {
  int id;
  double size;
  double fill;
  double weight;
  double grade;
  double opticalSize;
  DartObj color;
  int applyTextScaling;
  int isConcrete;
  double opacity;
} IconThemeDataObjSt;
typedef struct {
  int id;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  double pressElevation;
  int selected;
  DartObj disabledColor;
  DartObj selectedColor;
  char* tooltip;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj selectedShadowColor;
  int showCheckmark;
  DartObj checkmarkColor;
  DartObj avatarBorder;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
} ChoiceChipObjSt;
typedef struct {
  int id;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  int selected;
  DartObj deleteIcon;
  DartObj deleteIconColor;
  char* deleteButtonTooltipMessage;
  double pressElevation;
  DartObj disabledColor;
  DartObj selectedColor;
  char* tooltip;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj selectedShadowColor;
  int showCheckmark;
  DartObj checkmarkColor;
  DartObj avatarBorder;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
  BoxConstraintsObjSt deleteIconBoxConstraints;
} FilterChipObjSt;
typedef struct {
  int id;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  double pressElevation;
  char* tooltip;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj disabledColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
} ActionChipObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj titlePadding;
  TextStyleObjSt titleTextStyle;
  DartObj contentPadding;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  TextStyleObjSt contentTextStyle;
  char* semanticLabel;
  EdgeInsetsObjSt insetPadding;
  int clipBehavior;
  DartObj shape;
  DartObj alignment;
  BoxConstraintsObjSt constraints;
} SimpleDialogObjSt;
typedef struct {
  int id;
  DartObj child;
  EdgeInsetsObjSt padding;
} SimpleDialogOptionObjSt;
typedef struct {
  int id;
  double eccentricity;
} CircleBorderObjSt;
typedef struct {
  int id;
} StadiumBorderObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
} BeveledRectangleBorderObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
} ContinuousRectangleBorderObjSt;
typedef struct {
  int id;
} LinearBorderObjSt;
typedef struct {
  int id;
  double points;
  double pointRounding;
  double valleyRounding;
  double squash;
  double innerRadiusRatio;
  double rotation;
} StarBorderObjSt;
typedef struct {
  int id;
  DartObj content;
  TextStyleObjSt contentTextStyle;
  double elevation;
  DartObj leading;
  double minActionBarHeight;
  DartObj backgroundColor;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  DartObj dividerColor;
  DartObj padding;
  DartObj margin;
  DartObj leadingPadding;
  int forceActionsBelow;
  int overflowAlignment;
  DartObj animation;
} MaterialBannerObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj borderColor;
  double size;
  int borderStyle;
} TabPageSelectorIndicatorObjSt;
typedef struct {
  int id;
  DartObj child;
  int index;
  int enabled;
} ReorderableDragStartListenerObjSt;
typedef struct {
  int id;
  DartObj child;
  int index;
  int enabled;
} ReorderableDelayedDragStartListenerObjSt;
typedef struct {
  int id;
  DartObj icon;
  DartObj child;
  char* applicationName;
  char* applicationVersion;
  DartObj applicationIcon;
  char* applicationLegalese;
  int dense;
} AboutListTileObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj insetAnimationDuration;
  DartObj insetAnimationCurve;
  EdgeInsetsObjSt insetPadding;
  int clipBehavior;
  DartObj shape;
  DartObj alignment;
  DartObj child;
  int semanticsRole;
  BoxConstraintsObjSt constraints;
} DialogObjSt;
typedef struct {
  int id;
  DartObj header;
  DartObj footer;
  DartObj child;
} GridTileObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj leading;
  DartObj title;
  DartObj subtitle;
  DartObj trailing;
} GridTileBarObjSt;
typedef struct {
  int id;
  double strokeWidth;
  double strokeAlign;
  int strokeCap;
  BoxConstraintsObjSt constraints;
  double trackGap;
  int year2023;
  DartObj padding;
  DartObj controller;
  double elevation;
  DartObj indicatorMargin;
  DartObj indicatorPadding;
} RefreshProgressIndicatorObjSt;
typedef struct {
  int id;
  double strokeWidth;
  double strokeAlign;
  int strokeCap;
  BoxConstraintsObjSt constraints;
  double trackGap;
  int year2023;
  DartObj padding;
  DartObj controller;
} CircularProgressIndicatorObjSt;
typedef struct {
  int id;
  DartObj icon;
  DartObj iconColor;
  DartObj label;
  char* labelText;
  TextStyleObjSt labelStyle;
  TextStyleObjSt floatingLabelStyle;
  DartObj helper;
  char* helperText;
  TextStyleObjSt helperStyle;
  int helperMaxLines;
  char* hintText;
  DartObj hint;
  TextStyleObjSt hintStyle;
  int hintTextDirection;
  int hintMaxLines;
  DartObj hintFadeDuration;
  int maintainHintHeight;
  int maintainHintSize;
  int maintainLabelSize;
  DartObj error;
  char* errorText;
  TextStyleObjSt errorStyle;
  int errorMaxLines;
  int floatingLabelBehavior;
  int isDense;
  DartObj contentPadding;
  int isCollapsed;
  DartObj prefixIcon;
  BoxConstraintsObjSt prefixIconConstraints;
  DartObj prefix;
  char* prefixText;
  TextStyleObjSt prefixStyle;
  DartObj prefixIconColor;
  DartObj suffixIcon;
  DartObj suffix;
  char* suffixText;
  TextStyleObjSt suffixStyle;
  DartObj suffixIconColor;
  BoxConstraintsObjSt suffixIconConstraints;
  char* counterText;
  DartObj counter;
  TextStyleObjSt counterStyle;
  int filled;
  DartObj fillColor;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj errorBorder;
  DartObj focusedBorder;
  DartObj focusedErrorBorder;
  DartObj disabledBorder;
  DartObj enabledBorder;
  DartObj border;
  int enabled;
  char* semanticCounterText;
  int alignLabelWithHint;
  BoxConstraintsObjSt constraints;
  VisualDensityObjSt visualDensity;
} InputDecorationObjSt;
typedef struct {
  int id;
  InputDecorationObjSt decoration;
  TextStyleObjSt baseStyle;
  int textAlign;
  int isFocused;
  int isHovering;
  int expands;
  int isEmpty;
  DartObj child;
} InputDecoratorObjSt;
typedef struct {
  int id;
  DartObj decoration;
  DartObj margin;
  DartObj currentAccountPicture;
  DartObj currentAccountPictureSize;
  DartObj otherAccountsPicturesSize;
  DartObj accountName;
  DartObj accountEmail;
  DartObj arrowColor;
} UserAccountsDrawerHeaderObjSt;
typedef struct {
  int id;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  int selected;
  int isEnabled;
  DartObj deleteIcon;
  DartObj deleteIconColor;
  char* deleteButtonTooltipMessage;
  double pressElevation;
  DartObj disabledColor;
  DartObj selectedColor;
  char* tooltip;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj selectedShadowColor;
  int showCheckmark;
  DartObj checkmarkColor;
  DartObj avatarBorder;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
  BoxConstraintsObjSt deleteIconBoxConstraints;
} InputChipObjSt;
typedef struct {
  int id;
  double widthFactor;
  double heightFactor;
  DartObj child;
  DartObj alignment;
} AlignTransitionObjSt;
typedef struct {
  int id;
  DartObj child;
  TextStyleObjSt style;
  int textAlign;
  int softWrap;
  int overflow;
  int maxLines;
  int textWidthBasis;
} AnimatedDefaultTextStyleObjSt;
typedef struct {
  int id;
  DartObj child;
  double heightFactor;
  double widthFactor;
  DartObj alignment;
} AnimatedFractionallySizedBoxObjSt;
typedef struct {
  int id;
  DartObj child;
  double left;
  double top;
  double right;
  double bottom;
  double width;
  double height;
} AnimatedPositionedObjSt;
typedef struct {
  int id;
  DartObj child;
  double start;
  double top;
  double end;
  double bottom;
  double width;
  double height;
} AnimatedPositionedDirectionalObjSt;
typedef struct {
  int id;
  DartObj anchorPoint;
  DartObj child;
} DisplayFeatureSubScreenObjSt;
typedef struct {
  int id;
  char* message;
} ErrorWidgetObjSt;
typedef struct {
  int id;
  DartObj child;
  char* restorationId;
} RestorationScopeObjSt;
typedef struct {
  int id;
  DartObj child;
  char* restorationId;
} RootRestorationScopeObjSt;
typedef struct {
  int id;
  int axisDirection;
  int clipBehavior;
  DartObj child;
  int axis;
} StretchingOverscrollIndicatorObjSt;
typedef struct {
  int id;
  int enabled;
  int behavior;
  int consumeOutsideTaps;
  char* debugLabel;
} TapRegionObjSt;
typedef struct {
  int id;
  int enabled;
  int behavior;
  int consumeOutsideTaps;
  char* debugLabel;
} TextFieldTapRegionObjSt;
typedef struct {
  int id;
  int brightness;
  DartObj primary;
  DartObj onPrimary;
  DartObj secondary;
  DartObj onSecondary;
  DartObj error;
  DartObj onError;
  DartObj surface;
  DartObj onSurface;
  DartObj primaryContainer;
  DartObj onPrimaryContainer;
  DartObj primaryFixed;
  DartObj primaryFixedDim;
  DartObj onPrimaryFixed;
  DartObj onPrimaryFixedVariant;
  DartObj secondaryContainer;
  DartObj onSecondaryContainer;
  DartObj secondaryFixed;
  DartObj secondaryFixedDim;
  DartObj onSecondaryFixed;
  DartObj onSecondaryFixedVariant;
  DartObj tertiary;
  DartObj onTertiary;
  DartObj tertiaryContainer;
  DartObj onTertiaryContainer;
  DartObj tertiaryFixed;
  DartObj tertiaryFixedDim;
  DartObj onTertiaryFixed;
  DartObj onTertiaryFixedVariant;
  DartObj errorContainer;
  DartObj onErrorContainer;
  DartObj surfaceVariant;
  DartObj surfaceDim;
  DartObj surfaceBright;
  DartObj surfaceContainerLowest;
  DartObj surfaceContainerLow;
  DartObj surfaceContainer;
  DartObj surfaceContainerHigh;
  DartObj surfaceContainerHighest;
  DartObj onSurfaceVariant;
  DartObj outline;
  DartObj outlineVariant;
  DartObj shadow;
  DartObj scrim;
  DartObj inverseSurface;
  DartObj onInverseSurface;
  DartObj inversePrimary;
  DartObj surfaceTint;
  DartObj background;
  DartObj onBackground;
} ColorSchemeObjSt;
typedef struct {
  int id;
  DartObj shade50;
  DartObj shade100;
  DartObj shade200;
  DartObj shade300;
  DartObj shade400;
  DartObj shade500;
  DartObj shade600;
  DartObj shade700;
  DartObj shade800;
  DartObj shade900;
} MaterialColorObjSt;
typedef struct {
  int id;
} ColorSwatchObjSt;
typedef struct {
  int id;
  TextStyleObjSt displayLarge;
  TextStyleObjSt displayMedium;
  TextStyleObjSt displaySmall;
  TextStyleObjSt headlineLarge;
  TextStyleObjSt headlineMedium;
  TextStyleObjSt headlineSmall;
  TextStyleObjSt titleLarge;
  TextStyleObjSt titleMedium;
  TextStyleObjSt titleSmall;
  TextStyleObjSt bodyLarge;
  TextStyleObjSt bodyMedium;
  TextStyleObjSt bodySmall;
  TextStyleObjSt labelLarge;
  TextStyleObjSt labelMedium;
  TextStyleObjSt labelSmall;
} TextThemeObjSt;
typedef struct {
  int id;
  TextStyleObjSt textStyle;
  TextStyleObjSt actionTextStyle;
  TextStyleObjSt actionSmallTextStyle;
  TextStyleObjSt tabLabelTextStyle;
  TextStyleObjSt navTitleTextStyle;
  TextStyleObjSt navLargeTitleTextStyle;
  TextStyleObjSt navActionTextStyle;
  TextStyleObjSt pickerTextStyle;
  TextStyleObjSt dateTimePickerTextStyle;
} CupertinoTextThemeDataObjSt;
typedef struct {
  int id;
  int brightness;
  DartObj primaryColor;
  DartObj primaryContrastingColor;
  CupertinoTextThemeDataObjSt textTheme;
  DartObj barBackgroundColor;
  DartObj scaffoldBackgroundColor;
  DartObj selectionHandleColor;
  int applyThemeToAll;
} NoDefaultCupertinoThemeDataObjSt;
typedef struct {
  int id;
} ActionIconThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj foregroundColor;
  double elevation;
  double scrolledUnderElevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  IconThemeDataObjSt iconTheme;
  IconThemeDataObjSt actionsIconTheme;
  int centerTitle;
  double titleSpacing;
  double leadingWidth;
  double toolbarHeight;
  TextStyleObjSt toolbarTextStyle;
  TextStyleObjSt titleTextStyle;
  DartObj actionsPadding;
} AppBarThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj textColor;
  double smallSize;
  double largeSize;
  TextStyleObjSt textStyle;
  DartObj padding;
  DartObj alignment;
  DartObj offset;
} BadgeThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  DartObj dividerColor;
  TextStyleObjSt contentTextStyle;
  double elevation;
  DartObj padding;
  DartObj leadingPadding;
} MaterialBannerThemeDataObjSt;
typedef struct {
  int id;
  DartObj color;
  double elevation;
  double height;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  DartObj padding;
} BottomAppBarThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  IconThemeDataObjSt selectedIconTheme;
  IconThemeDataObjSt unselectedIconTheme;
  DartObj selectedItemColor;
  DartObj unselectedItemColor;
  TextStyleObjSt selectedLabelStyle;
  TextStyleObjSt unselectedLabelStyle;
  int showSelectedLabels;
  int showUnselectedLabels;
  int type;
  int enableFeedback;
  int landscapeLayout;
} BottomNavigationBarThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj surfaceTintColor;
  double elevation;
  DartObj modalBackgroundColor;
  DartObj modalBarrierColor;
  DartObj shadowColor;
  double modalElevation;
  DartObj shape;
  int showDragHandle;
  DartObj dragHandleColor;
  DartObj dragHandleSize;
  int clipBehavior;
  BoxConstraintsObjSt constraints;
} BottomSheetThemeDataObjSt;
typedef struct {
  int id;
  double minWidth;
  double height;
  int textTheme;
  int layoutBehavior;
  int alignedDropdown;
  ColorSchemeObjSt colorScheme;
  BoxConstraintsObjSt constraints;
  DartObj padding;
  DartObj shape;
} ButtonThemeDataObjSt;
typedef struct {
  int id;
  int clipBehavior;
  DartObj color;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  double elevation;
  DartObj margin;
  DartObj shape;
} CardThemeDataObjSt;
typedef struct {
  int id;
  EdgeInsetsObjSt padding;
  DartObj backgroundColor;
  double elevation;
  DartObj shape;
  int itemClipBehavior;
} CarouselViewThemeDataObjSt;
typedef struct {
  int id;
  double splashRadius;
  int materialTapTargetSize;
  VisualDensityObjSt visualDensity;
  DartObj shape;
  BorderSideObjSt side;
} CheckboxThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj deleteIconColor;
  DartObj disabledColor;
  DartObj selectedColor;
  DartObj secondarySelectedColor;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj selectedShadowColor;
  int showCheckmark;
  DartObj checkmarkColor;
  DartObj labelPadding;
  DartObj padding;
  BorderSideObjSt side;
  DartObj shape;
  TextStyleObjSt labelStyle;
  TextStyleObjSt secondaryLabelStyle;
  int brightness;
  double elevation;
  double pressElevation;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
  BoxConstraintsObjSt deleteIconBoxConstraints;
} ChipThemeDataObjSt;
typedef struct {
  int id;
  DartObj decoration;
  double dataRowMinHeight;
  double dataRowMaxHeight;
  TextStyleObjSt dataTextStyle;
  double headingRowHeight;
  TextStyleObjSt headingTextStyle;
  double horizontalMargin;
  double columnSpacing;
  double dividerThickness;
  double checkboxHorizontalMargin;
  int headingRowAlignment;
  double dataRowHeight;
} DataTableThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  DartObj headerBackgroundColor;
  DartObj headerForegroundColor;
  TextStyleObjSt headerHeadlineStyle;
  TextStyleObjSt headerHelpStyle;
  TextStyleObjSt weekdayStyle;
  TextStyleObjSt dayStyle;
  BorderSideObjSt todayBorder;
  TextStyleObjSt yearStyle;
  DartObj rangePickerBackgroundColor;
  double rangePickerElevation;
  DartObj rangePickerShadowColor;
  DartObj rangePickerSurfaceTintColor;
  DartObj rangePickerShape;
  DartObj rangePickerHeaderBackgroundColor;
  DartObj rangePickerHeaderForegroundColor;
  TextStyleObjSt rangePickerHeaderHeadlineStyle;
  TextStyleObjSt rangePickerHeaderHelpStyle;
  DartObj rangeSelectionBackgroundColor;
  DartObj dividerColor;
  TextStyleObjSt toggleButtonTextStyle;
  DartObj subHeaderForegroundColor;
} DatePickerThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  DartObj alignment;
  TextStyleObjSt titleTextStyle;
  TextStyleObjSt contentTextStyle;
  DartObj actionsPadding;
  DartObj iconColor;
  DartObj barrierColor;
  EdgeInsetsObjSt insetPadding;
  int clipBehavior;
  BoxConstraintsObjSt constraints;
} DialogThemeDataObjSt;
typedef struct {
  int id;
  DartObj color;
  double space;
  double thickness;
  double indent;
  double endIndent;
  DartObj radius;
} DividerThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj scrimColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  DartObj endShape;
  double width;
  int clipBehavior;
} DrawerThemeDataObjSt;
typedef struct {
  int id;
  TextStyleObjSt textStyle;
  DartObj disabledColor;
} DropdownMenuThemeDataObjSt;
typedef struct {
  int id;
} ElevatedButtonThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj collapsedBackgroundColor;
  DartObj tilePadding;
  DartObj expandedAlignment;
  DartObj childrenPadding;
  DartObj iconColor;
  DartObj collapsedIconColor;
  DartObj textColor;
  DartObj collapsedTextColor;
  DartObj shape;
  DartObj collapsedShape;
  int clipBehavior;
} ExpansionTileThemeDataObjSt;
typedef struct {
  int id;
} FilledButtonThemeDataObjSt;
typedef struct {
  int id;
  DartObj foregroundColor;
  DartObj backgroundColor;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj splashColor;
  double elevation;
  double focusElevation;
  double hoverElevation;
  double disabledElevation;
  double highlightElevation;
  DartObj shape;
  int enableFeedback;
  double iconSize;
  BoxConstraintsObjSt sizeConstraints;
  BoxConstraintsObjSt smallSizeConstraints;
  BoxConstraintsObjSt largeSizeConstraints;
  BoxConstraintsObjSt extendedSizeConstraints;
  double extendedIconLabelSpacing;
  DartObj extendedPadding;
  TextStyleObjSt extendedTextStyle;
} FloatingActionButtonThemeDataObjSt;
typedef struct {
  int id;
} IconButtonThemeDataObjSt;
typedef struct {
  int id;
} MenuBarThemeDataObjSt;
typedef struct {
  int id;
} MenuButtonThemeDataObjSt;
typedef struct {
  int id;
} MenuThemeDataObjSt;
typedef struct {
  int id;
  double height;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj indicatorColor;
  DartObj indicatorShape;
  int labelBehavior;
  DartObj labelPadding;
} NavigationBarThemeDataObjSt;
typedef struct {
  int id;
  double tileHeight;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj indicatorColor;
  DartObj indicatorShape;
  DartObj indicatorSize;
} NavigationDrawerThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  TextStyleObjSt unselectedLabelTextStyle;
  TextStyleObjSt selectedLabelTextStyle;
  IconThemeDataObjSt unselectedIconTheme;
  IconThemeDataObjSt selectedIconTheme;
  double groupAlignment;
  int labelType;
  int useIndicator;
  DartObj indicatorColor;
  DartObj indicatorShape;
  double minWidth;
  double minExtendedWidth;
} NavigationRailThemeDataObjSt;
typedef struct {
  int id;
} OutlinedButtonThemeDataObjSt;
typedef struct {
  int id;
  DartObj color;
  DartObj shape;
  DartObj menuPadding;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  TextStyleObjSt textStyle;
  int enableFeedback;
  int position;
  DartObj iconColor;
  double iconSize;
} PopupMenuThemeDataObjSt;
typedef struct {
  int id;
  DartObj color;
  DartObj linearTrackColor;
  double linearMinHeight;
  DartObj circularTrackColor;
  DartObj refreshBackgroundColor;
  DartObj borderRadius;
  DartObj stopIndicatorColor;
  double stopIndicatorRadius;
  double strokeWidth;
  double strokeAlign;
  int strokeCap;
  BoxConstraintsObjSt constraints;
  double trackGap;
  DartObj circularTrackPadding;
  int year2023;
  DartObj controller;
} ProgressIndicatorThemeDataObjSt;
typedef struct {
  int id;
  double splashRadius;
  int materialTapTargetSize;
  VisualDensityObjSt visualDensity;
  BorderSideObjSt side;
} RadioThemeDataObjSt;
typedef struct {
  int id;
  BoxConstraintsObjSt constraints;
  int textCapitalization;
} SearchBarThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj surfaceTintColor;
  BorderSideObjSt side;
  DartObj shape;
  double headerHeight;
  TextStyleObjSt headerTextStyle;
  TextStyleObjSt headerHintStyle;
  BoxConstraintsObjSt constraints;
  DartObj padding;
  DartObj barPadding;
  int shrinkWrap;
  DartObj dividerColor;
} SearchViewThemeDataObjSt;
typedef struct {
  int id;
  DartObj selectedIcon;
} SegmentedButtonThemeDataObjSt;
typedef struct {
  int id;
  double trackHeight;
  DartObj activeTrackColor;
  DartObj inactiveTrackColor;
  DartObj secondaryActiveTrackColor;
  DartObj disabledActiveTrackColor;
  DartObj disabledSecondaryActiveTrackColor;
  DartObj disabledInactiveTrackColor;
  DartObj activeTickMarkColor;
  DartObj inactiveTickMarkColor;
  DartObj disabledActiveTickMarkColor;
  DartObj disabledInactiveTickMarkColor;
  DartObj thumbColor;
  DartObj overlappingShapeStrokeColor;
  DartObj disabledThumbColor;
  DartObj overlayColor;
  DartObj valueIndicatorColor;
  DartObj valueIndicatorStrokeColor;
  DartObj overlayShape;
  DartObj thumbShape;
  DartObj valueIndicatorShape;
  int showValueIndicator;
  TextStyleObjSt valueIndicatorTextStyle;
  double minThumbSeparation;
  int allowedInteraction;
  DartObj padding;
  double trackGap;
  int year2023;
} SliderThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj actionTextColor;
  DartObj disabledActionTextColor;
  TextStyleObjSt contentTextStyle;
  double elevation;
  DartObj shape;
  int behavior;
  double width;
  EdgeInsetsObjSt insetPadding;
  int showCloseIcon;
  DartObj closeIconColor;
  double actionOverflowThreshold;
  DartObj actionBackgroundColor;
  DartObj disabledActionBackgroundColor;
  int dismissDirection;
} SnackBarThemeDataObjSt;
typedef struct {
  int id;
  int materialTapTargetSize;
  double splashRadius;
  DartObj padding;
} SwitchThemeDataObjSt;
typedef struct {
  int id;
  DartObj indicator;
  DartObj indicatorColor;
  int indicatorSize;
  DartObj dividerColor;
  double dividerHeight;
  DartObj labelColor;
  DartObj labelPadding;
  TextStyleObjSt labelStyle;
  DartObj unselectedLabelColor;
  TextStyleObjSt unselectedLabelStyle;
  int tabAlignment;
  int indicatorAnimation;
  BorderRadiusObjSt splashBorderRadius;
} TabBarThemeDataObjSt;
typedef struct {
  int id;
} TextButtonThemeDataObjSt;
typedef struct {
  int id;
  DartObj cursorColor;
  DartObj selectionColor;
  DartObj selectionHandleColor;
} TextSelectionThemeDataObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  BorderSideObjSt dayPeriodBorderSide;
  DartObj dayPeriodShape;
  DartObj dayPeriodTextColor;
  TextStyleObjSt dayPeriodTextStyle;
  DartObj dialBackgroundColor;
  DartObj dialHandColor;
  DartObj dialTextColor;
  TextStyleObjSt dialTextStyle;
  double elevation;
  DartObj entryModeIconColor;
  TextStyleObjSt helpTextStyle;
  DartObj hourMinuteColor;
  DartObj hourMinuteShape;
  DartObj hourMinuteTextColor;
  TextStyleObjSt hourMinuteTextStyle;
  DartObj padding;
  DartObj shape;
  DartObj dayPeriodColor;
} TimePickerThemeDataObjSt;
typedef struct {
  int id;
  TextStyleObjSt textStyle;
  BoxConstraintsObjSt constraints;
  DartObj color;
  DartObj selectedColor;
  DartObj disabledColor;
  DartObj fillColor;
  DartObj focusColor;
  DartObj highlightColor;
  DartObj splashColor;
  DartObj hoverColor;
  DartObj borderColor;
  DartObj selectedBorderColor;
  DartObj disabledBorderColor;
  double borderWidth;
  BorderRadiusObjSt borderRadius;
} ToggleButtonsThemeDataObjSt;
typedef struct {
  int id;
  double height;
  BoxConstraintsObjSt constraints;
  DartObj padding;
  DartObj margin;
  double verticalOffset;
  int preferBelow;
  int excludeFromSemantics;
  DartObj decoration;
  TextStyleObjSt textStyle;
  int textAlign;
  DartObj waitDuration;
  DartObj showDuration;
  DartObj exitDuration;
  int triggerMode;
  int enableFeedback;
} TooltipThemeDataObjSt;
typedef struct {
  int id;
  int alignment;
  int mainAxisSize;
  int buttonTextTheme;
  double buttonMinWidth;
  double buttonHeight;
  DartObj buttonPadding;
  int buttonAlignedDropdown;
  int layoutBehavior;
  int overflowDirection;
} ButtonBarThemeDataObjSt;
typedef struct {
  int id;
  int applyElevationOverlayColor;
  NoDefaultCupertinoThemeDataObjSt cupertinoOverrideTheme;
  int materialTapTargetSize;
  int platform;
  int useMaterial3;
  VisualDensityObjSt visualDensity;
  DartObj canvasColor;
  DartObj cardColor;
  ColorSchemeObjSt colorScheme;
  DartObj disabledColor;
  DartObj dividerColor;
  DartObj focusColor;
  DartObj highlightColor;
  DartObj hintColor;
  DartObj hoverColor;
  DartObj primaryColor;
  DartObj primaryColorDark;
  DartObj primaryColorLight;
  DartObj scaffoldBackgroundColor;
  DartObj secondaryHeaderColor;
  DartObj shadowColor;
  DartObj splashColor;
  DartObj unselectedWidgetColor;
  IconThemeDataObjSt iconTheme;
  IconThemeDataObjSt primaryIconTheme;
  TextThemeObjSt primaryTextTheme;
  TextThemeObjSt textTheme;
  ActionIconThemeDataObjSt actionIconTheme;
  AppBarThemeDataObjSt appBarTheme;
  BadgeThemeDataObjSt badgeTheme;
  MaterialBannerThemeDataObjSt bannerTheme;
  BottomAppBarThemeDataObjSt bottomAppBarTheme;
  BottomNavigationBarThemeDataObjSt bottomNavigationBarTheme;
  BottomSheetThemeDataObjSt bottomSheetTheme;
  ButtonThemeDataObjSt buttonTheme;
  CardThemeDataObjSt cardTheme;
  CarouselViewThemeDataObjSt carouselViewTheme;
  CheckboxThemeDataObjSt checkboxTheme;
  ChipThemeDataObjSt chipTheme;
  DataTableThemeDataObjSt dataTableTheme;
  DatePickerThemeDataObjSt datePickerTheme;
  DialogThemeDataObjSt dialogTheme;
  DividerThemeDataObjSt dividerTheme;
  DrawerThemeDataObjSt drawerTheme;
  DropdownMenuThemeDataObjSt dropdownMenuTheme;
  ElevatedButtonThemeDataObjSt elevatedButtonTheme;
  ExpansionTileThemeDataObjSt expansionTileTheme;
  FilledButtonThemeDataObjSt filledButtonTheme;
  FloatingActionButtonThemeDataObjSt floatingActionButtonTheme;
  IconButtonThemeDataObjSt iconButtonTheme;
  MenuBarThemeDataObjSt menuBarTheme;
  MenuButtonThemeDataObjSt menuButtonTheme;
  MenuThemeDataObjSt menuTheme;
  NavigationBarThemeDataObjSt navigationBarTheme;
  NavigationDrawerThemeDataObjSt navigationDrawerTheme;
  NavigationRailThemeDataObjSt navigationRailTheme;
  OutlinedButtonThemeDataObjSt outlinedButtonTheme;
  PopupMenuThemeDataObjSt popupMenuTheme;
  ProgressIndicatorThemeDataObjSt progressIndicatorTheme;
  RadioThemeDataObjSt radioTheme;
  SearchBarThemeDataObjSt searchBarTheme;
  SearchViewThemeDataObjSt searchViewTheme;
  SegmentedButtonThemeDataObjSt segmentedButtonTheme;
  SliderThemeDataObjSt sliderTheme;
  SnackBarThemeDataObjSt snackBarTheme;
  SwitchThemeDataObjSt switchTheme;
  TabBarThemeDataObjSt tabBarTheme;
  TextButtonThemeDataObjSt textButtonTheme;
  TextSelectionThemeDataObjSt textSelectionTheme;
  TimePickerThemeDataObjSt timePickerTheme;
  ToggleButtonsThemeDataObjSt toggleButtonsTheme;
  TooltipThemeDataObjSt tooltipTheme;
  DartObj dialogBackgroundColor;
  DartObj indicatorColor;
  int brightness;
  ButtonBarThemeDataObjSt buttonBarTheme;
} ThemeDataObjSt;
typedef struct {
  int id;
  DartObj shade100;
  DartObj shade200;
  DartObj shade400;
  DartObj shade700;
} MaterialAccentColorObjSt;
typedef struct {
  int id;
  DartObj child;
  int type;
  int animateColor;
  double elevation;
  DartObj color;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  TextStyleObjSt textStyle;
  DartObj shape;
  int borderOnForeground;
  int clipBehavior;
  DartObj animationDuration;
  DartObj borderRadius;
} MaterialObjSt;
typedef struct {
  int id;
  double iconSize;
  VisualDensityObjSt visualDensity;
  DartObj padding;
  DartObj alignment;
  double splashRadius;
  DartObj icon;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj color;
  DartObj splashColor;
  DartObj highlightColor;
  DartObj disabledColor;
  int autofocus;
  char* tooltip;
  int enableFeedback;
  BoxConstraintsObjSt constraints;
  int isSelected;
  DartObj selectedIcon;
} IconButtonObjSt;
typedef struct {
  int id;
  DartObj leading;
  int automaticallyImplyLeading;
  DartObj title;
  int automaticallyImplyActions;
  DartObj flexibleSpace;
  DartObj bottom;
  double elevation;
  double scrolledUnderElevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  DartObj backgroundColor;
  DartObj foregroundColor;
  IconThemeDataObjSt iconTheme;
  IconThemeDataObjSt actionsIconTheme;
  int primary;
  int centerTitle;
  int excludeHeaderSemantics;
  double titleSpacing;
  double toolbarOpacity;
  double bottomOpacity;
  DartObj preferredSize;
  double toolbarHeight;
  double leadingWidth;
  TextStyleObjSt toolbarTextStyle;
  TextStyleObjSt titleTextStyle;
  int forceMaterialTransparency;
  int useDefaultSemanticsOrder;
  int clipBehavior;
  DartObj actionsPadding;
  int animateColor;
} AppBarObjSt;
typedef struct {
  int id;
  int extendBody;
  int drawerBarrierDismissible;
  int extendBodyBehindAppBar;
  DartObj appBar;
  DartObj body;
  DartObj floatingActionButton;
  AlignmentDirectionalObjSt persistentFooterAlignment;
  BoxDecorationObjSt persistentFooterDecoration;
  DartObj drawer;
  DartObj endDrawer;
  DartObj drawerScrimColor;
  DartObj backgroundColor;
  DartObj bottomNavigationBar;
  DartObj bottomSheet;
  int resizeToAvoidBottomInset;
  int primary;
  int drawerDragStartBehavior;
  double drawerEdgeDragWidth;
  int drawerEnableOpenDragGesture;
  int endDrawerEnableOpenDragGesture;
  char* restorationId;
} ScaffoldObjSt;
typedef struct {
  int id;
  DartObj home;
  char* initialRoute;
  char* title;
  ThemeDataObjSt theme;
  ThemeDataObjSt darkTheme;
  ThemeDataObjSt highContrastTheme;
  ThemeDataObjSt highContrastDarkTheme;
  int themeMode;
  DartObj themeAnimationDuration;
  DartObj themeAnimationCurve;
  DartObj color;
  int showPerformanceOverlay;
  int checkerboardRasterCacheImages;
  int checkerboardOffscreenLayers;
  int showSemanticsDebugger;
  int debugShowCheckedModeBanner;
  char* restorationScopeId;
  int debugShowMaterialGrid;
  int useInheritedMediaQuery;
} MaterialAppObjSt;
typedef struct {
  int id;
  DartObj child;
  char* tooltip;
  DartObj foregroundColor;
  DartObj backgroundColor;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj splashColor;
  double elevation;
  double focusElevation;
  double hoverElevation;
  double highlightElevation;
  double disabledElevation;
  int mini;
  DartObj shape;
  int clipBehavior;
  int isExtended;
  int autofocus;
  int materialTapTargetSize;
  int enableFeedback;
  double extendedIconLabelSpacing;
  DartObj extendedPadding;
  TextStyleObjSt extendedTextStyle;
} FloatingActionButtonObjSt;
typedef struct {
  int id;
  ThemeDataObjSt data;
  DartObj child;
} ThemeObjSt;
typedef struct {
  int id;
} ElevatedButtonObjSt;
typedef struct {
  int id;
} OutlinedButtonObjSt;
typedef struct {
  int id;
} TextButtonObjSt;
typedef struct {
  int id;
  char* initialRoute;
  char* restorationScopeId;
  int routeTraversalEdgeBehavior;
  int routeDirectionalTraversalEdgeBehavior;
  int reportsRouteUpdateToEngine;
  int clipBehavior;
  int requestFocus;
} NavigatorObjSt;
typedef struct {
  int id;
  DartObj icon;
  DartObj iconColor;
  DartObj iconPadding;
  DartObj title;
  DartObj titlePadding;
  TextStyleObjSt titleTextStyle;
  DartObj content;
  DartObj contentPadding;
  TextStyleObjSt contentTextStyle;
  DartObj actionsPadding;
  int actionsAlignment;
  int actionsOverflowAlignment;
  int actionsOverflowDirection;
  double actionsOverflowButtonSpacing;
  DartObj buttonPadding;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  char* semanticLabel;
  EdgeInsetsObjSt insetPadding;
  int clipBehavior;
  DartObj shape;
  DartObj alignment;
  BoxConstraintsObjSt constraints;
  int scrollable;
} AlertDialogObjSt;
typedef struct {
  int id;
  InputDecorationObjSt decoration;
  int textInputAction;
  int textCapitalization;
  TextStyleObjSt style;
  int textAlign;
  int textDirection;
  int autofocus;
  char* obscuringCharacter;
  int obscureText;
  int autocorrect;
  int smartDashesType;
  int smartQuotesType;
  int enableSuggestions;
  int maxLines;
  int minLines;
  int expands;
  int readOnly;
  int showCursor;
  int maxLength;
  int maxLengthEnforcement;
  int enabled;
  int ignorePointers;
  double cursorWidth;
  double cursorHeight;
  DartObj cursorRadius;
  int cursorOpacityAnimates;
  DartObj cursorColor;
  DartObj cursorErrorColor;
  int selectionHeightStyle;
  int selectionWidthStyle;
  int keyboardAppearance;
  EdgeInsetsObjSt scrollPadding;
  int enableInteractiveSelection;
  int selectAllOnFocus;
  int dragStartBehavior;
  int onTapAlwaysCalled;
  int clipBehavior;
  char* restorationId;
  int scribbleEnabled;
  int stylusHandwritingEnabled;
  int enableIMEPersonalizedLearning;
  int enableInlinePrediction;
  int canRequestFocus;
  int selectionEnabled;
} TextFieldObjSt;
typedef struct {
  int id;
  double height;
  double thickness;
  double indent;
  double endIndent;
  DartObj radius;
  DartObj color;
} DividerObjSt;
typedef struct {
  int id;
} FilledButtonObjSt;
typedef struct {
  int id;
  double gapPadding;
  BorderRadiusObjSt borderRadius;
} OutlineInputBorderObjSt;
typedef struct {
  int id;
  DartObj textColor;
  DartObj backgroundColor;
  DartObj disabledTextColor;
  DartObj disabledBackgroundColor;
  char* label;
} SnackBarActionObjSt;
typedef struct {
  int id;
  DartObj content;
  DartObj backgroundColor;
  double elevation;
  DartObj margin;
  DartObj padding;
  double width;
  DartObj shape;
  int hitTestBehavior;
  int behavior;
  SnackBarActionObjSt action;
  double actionOverflowThreshold;
  int showCloseIcon;
  DartObj closeIconColor;
  DartObj duration;
  int persist;
  DartObj animation;
  int dismissDirection;
  int clipBehavior;
} SnackBarObjSt;
typedef struct {
  int id;
  DartObj child;
} ScaffoldMessengerObjSt;
typedef struct {
  int id;
  DartObj color;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  double elevation;
  DartObj shape;
  int borderOnForeground;
  int clipBehavior;
  DartObj margin;
  int semanticContainer;
  DartObj child;
} CardObjSt;
typedef struct {
  int id;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  DartObj deleteIcon;
  DartObj deleteIconColor;
  char* deleteButtonTooltipMessage;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  IconThemeDataObjSt iconTheme;
  BoxConstraintsObjSt avatarBoxConstraints;
  BoxConstraintsObjSt deleteIconBoxConstraints;
} ChipObjSt;
typedef struct {
  int id;
  DartObj child;
  int behavior;
  int excludeFromSemantics;
  int dragStartBehavior;
  int trackpadScrollCausesScale;
  DartObj trackpadScrollToScaleFactor;
} GestureDetectorObjSt;
typedef struct {
  int id;
  DartObj leading;
  DartObj title;
  DartObj subtitle;
  DartObj trailing;
  int isThreeLine;
  int dense;
  VisualDensityObjSt visualDensity;
  DartObj shape;
  DartObj selectedColor;
  DartObj iconColor;
  DartObj textColor;
  TextStyleObjSt titleTextStyle;
  TextStyleObjSt subtitleTextStyle;
  TextStyleObjSt leadingAndTrailingTextStyle;
  int style;
  DartObj contentPadding;
  int enabled;
  int selected;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj splashColor;
  int autofocus;
  DartObj tileColor;
  DartObj selectedTileColor;
  int enableFeedback;
  double horizontalTitleGap;
  double minVerticalPadding;
  double minLeadingWidth;
  double minTileHeight;
  int titleAlignment;
  int internalAddSemanticForOnTap;
} ListTileObjSt;
typedef struct {
  int id;
  int direction;
  int alignment;
  double spacing;
  int runAlignment;
  double runSpacing;
  int crossAxisAlignment;
  int textDirection;
  int verticalDirection;
  int clipBehavior;
} WrapObjSt;
typedef struct {
  int id;
  int scrollDirection;
  int reverse;
  DartObj padding;
  int primary;
  DartObj child;
  int dragStartBehavior;
  int clipBehavior;
  int hitTestBehavior;
  char* restorationId;
  int keyboardDismissBehavior;
} SingleChildScrollViewObjSt;
typedef struct {
  int id;
  double minHeight;
  DartObj borderRadius;
  DartObj stopIndicatorColor;
  double stopIndicatorRadius;
  double trackGap;
  int year2023;
  DartObj controller;
} LinearProgressIndicatorObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeColor;
  DartObj checkColor;
  int tristate;
  int materialTapTargetSize;
  VisualDensityObjSt visualDensity;
  DartObj focusColor;
  DartObj hoverColor;
  double splashRadius;
  int autofocus;
  DartObj shape;
  BorderSideObjSt side;
  int isError;
  char* semanticLabel;
} CheckboxObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeColor;
  DartObj activeThumbColor;
  DartObj activeTrackColor;
  DartObj inactiveThumbColor;
  DartObj inactiveTrackColor;
  int materialTapTargetSize;
  int applyCupertinoTheme;
  int dragStartBehavior;
  DartObj focusColor;
  DartObj hoverColor;
  double splashRadius;
  int autofocus;
  DartObj padding;
} SwitchObjSt;
typedef struct {
  int id;
  double value;
  double secondaryTrackValue;
  double min;
  double max;
  int divisions;
  char* label;
  DartObj activeColor;
  DartObj inactiveColor;
  DartObj secondaryActiveColor;
  DartObj thumbColor;
  int autofocus;
  int allowedInteraction;
  DartObj padding;
  int showValueIndicator;
  int year2023;
} SliderObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  double width;
  DartObj child;
  char* semanticLabel;
  int clipBehavior;
} DrawerObjSt;
typedef struct {
  int id;
  char* message;
  DartObj richMessage;
  double height;
  BoxConstraintsObjSt constraints;
  DartObj padding;
  DartObj margin;
  double verticalOffset;
  int preferBelow;
  int excludeFromSemantics;
  DartObj child;
  DartObj decoration;
  TextStyleObjSt textStyle;
  int textAlign;
  DartObj waitDuration;
  DartObj showDuration;
  DartObj exitDuration;
  int enableTapToDismiss;
  int triggerMode;
  int enableFeedback;
  int ignorePointer;
} TooltipObjSt;
typedef struct {
  int id;
  char* text;
  DartObj child;
  DartObj icon;
  DartObj iconMargin;
  double height;
} TabObjSt;
typedef struct {
  int id;
  int isScrollable;
  DartObj padding;
  DartObj indicatorColor;
  double indicatorWeight;
  DartObj indicatorPadding;
  DartObj indicator;
  int automaticIndicatorColorAdjustment;
  int indicatorSize;
  DartObj dividerColor;
  double dividerHeight;
  DartObj labelColor;
  DartObj unselectedLabelColor;
  TextStyleObjSt labelStyle;
  TextStyleObjSt unselectedLabelStyle;
  DartObj labelPadding;
  int dragStartBehavior;
  int enableFeedback;
  BorderRadiusObjSt splashBorderRadius;
  int tabAlignment;
  int indicatorAnimation;
  int tabHasTextAndIcon;
} TabBarObjSt;
typedef struct {
  int id;
  int dragStartBehavior;
  double viewportFraction;
  int clipBehavior;
} TabBarViewObjSt;
typedef struct {
  int id;
  int length;
  int initialIndex;
  DartObj animationDuration;
  DartObj child;
} DefaultTabControllerObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeColor;
  DartObj checkColor;
  DartObj hoverColor;
  double splashRadius;
  int materialTapTargetSize;
  VisualDensityObjSt visualDensity;
  int autofocus;
  DartObj shape;
  BorderSideObjSt side;
  int isError;
  DartObj tileColor;
  DartObj title;
  DartObj subtitle;
  DartObj secondary;
  int isThreeLine;
  int dense;
  int selected;
  int controlAffinity;
  DartObj contentPadding;
  int tristate;
  DartObj checkboxShape;
  DartObj selectedTileColor;
  int enableFeedback;
  double horizontalTitleGap;
  double minVerticalPadding;
  double minLeadingWidth;
  double minTileHeight;
  int enabled;
  int titleAlignment;
  int internalAddSemanticForOnTap;
  double checkboxScaleFactor;
  char* checkboxSemanticLabel;
} CheckboxListTileObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeColor;
  DartObj activeThumbColor;
  DartObj activeTrackColor;
  DartObj inactiveThumbColor;
  DartObj inactiveTrackColor;
  int materialTapTargetSize;
  int dragStartBehavior;
  double splashRadius;
  int autofocus;
  DartObj tileColor;
  DartObj title;
  DartObj subtitle;
  DartObj secondary;
  int isThreeLine;
  int dense;
  DartObj contentPadding;
  int selected;
  int controlAffinity;
  DartObj shape;
  DartObj selectedTileColor;
  VisualDensityObjSt visualDensity;
  int enableFeedback;
  double horizontalTitleGap;
  double minVerticalPadding;
  double minLeadingWidth;
  double minTileHeight;
  DartObj hoverColor;
  int applyCupertinoTheme;
  int internalAddSemanticForOnTap;
} SwitchListTileObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj textColor;
  double smallSize;
  double largeSize;
  TextStyleObjSt textStyle;
  DartObj padding;
  DartObj alignment;
  DartObj offset;
  DartObj label;
  int isLabelVisible;
  DartObj child;
} BadgeObjSt;
typedef struct {
  int id;
  char* data;
  TextSpanObjSt textSpan;
  TextStyleObjSt style;
  int textAlign;
  int textDirection;
  double textScaleFactor;
  int autofocus;
  int minLines;
  int maxLines;
  int showCursor;
  double cursorWidth;
  double cursorHeight;
  DartObj cursorRadius;
  DartObj cursorColor;
  DartObj selectionColor;
  int selectionHeightStyle;
  int selectionWidthStyle;
  int enableInteractiveSelection;
  int dragStartBehavior;
  char* semanticsLabel;
  int textWidthBasis;
  int selectionEnabled;
} SelectableTextObjSt;
typedef struct {
  int id;
  DartObj child;
  int containedInkWell;
  int highlightShape;
  double radius;
  BorderRadiusObjSt borderRadius;
  DartObj customBorder;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj highlightColor;
  DartObj splashColor;
  int enableFeedback;
  int excludeFromSemantics;
  int autofocus;
  int canRequestFocus;
  DartObj hoverDuration;
} InkWellObjSt;
typedef struct {
  int id;
  DartObj child;
  int containedInkWell;
  int highlightShape;
  double radius;
  BorderRadiusObjSt borderRadius;
  DartObj customBorder;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj highlightColor;
  DartObj splashColor;
  int enableFeedback;
  int excludeFromSemantics;
  int autofocus;
  int canRequestFocus;
  DartObj hoverDuration;
} InkResponseObjSt;
typedef struct {
  int id;
  int sortColumnIndex;
  int sortAscending;
  DartObj decoration;
  double dataRowMinHeight;
  double dataRowMaxHeight;
  TextStyleObjSt dataTextStyle;
  double headingRowHeight;
  TextStyleObjSt headingTextStyle;
  double horizontalMargin;
  double columnSpacing;
  int showCheckboxColumn;
  double dividerThickness;
  int showBottomBorder;
  double checkboxHorizontalMargin;
  int clipBehavior;
  double dataRowHeight;
} DataTableObjSt;
typedef struct {
  int id;
  DartObj label;
  char* tooltip;
  int numeric;
  int headingRowAlignment;
} DataColumnObjSt;
typedef struct {
  int id;
  int selected;
} DataRowObjSt;
typedef struct {
  int id;
  DartObj child;
  int placeholder;
  int showEditIcon;
} DataCellObjSt;
typedef struct {
  int id;
  int enabled;
} DropdownMenuItemObjSt;
typedef struct {
  int id;
  DartObj hint;
  DartObj disabledHint;
  int elevation;
  TextStyleObjSt style;
  DartObj underline;
  DartObj icon;
  DartObj iconDisabledColor;
  DartObj iconEnabledColor;
  double iconSize;
  int isDense;
  int isExpanded;
  double itemHeight;
  double menuWidth;
  DartObj focusColor;
  int autofocus;
  DartObj dropdownColor;
  DartObj padding;
  double menuMaxHeight;
  int enableFeedback;
  DartObj alignment;
  BorderRadiusObjSt borderRadius;
  int barrierDismissible;
} DropdownButtonObjSt;
typedef struct {
  int id;
  int toggleable;
  DartObj activeColor;
  int materialTapTargetSize;
  VisualDensityObjSt visualDensity;
  DartObj focusColor;
  DartObj hoverColor;
  double splashRadius;
  int autofocus;
  int useCupertinoCheckmarkStyle;
  int enabled;
  BorderSideObjSt side;
} RadioObjSt;
typedef struct {
  int id;
  DartObj child;
} RadioGroupObjSt;
typedef struct {
  int id;
  int toggleable;
  DartObj activeColor;
  int materialTapTargetSize;
  DartObj hoverColor;
  double splashRadius;
  DartObj title;
  DartObj subtitle;
  DartObj secondary;
  int isThreeLine;
  int dense;
  int selected;
  int controlAffinity;
  int autofocus;
  DartObj contentPadding;
  DartObj shape;
  DartObj tileColor;
  DartObj selectedTileColor;
  VisualDensityObjSt visualDensity;
  int enableFeedback;
  double horizontalTitleGap;
  double minVerticalPadding;
  double minLeadingWidth;
  double minTileHeight;
  int titleAlignment;
  int internalAddSemanticForOnTap;
  int useCupertinoCheckmarkStyle;
  double radioScaleFactor;
  int enabled;
  BorderSideObjSt radioSide;
  int checked;
} RadioListTileObjSt;
typedef struct {
  int id;
  DartObj leading;
  DartObj title;
  DartObj subtitle;
  DartObj backgroundColor;
  DartObj collapsedBackgroundColor;
  DartObj trailing;
  int showTrailingIcon;
  int initiallyExpanded;
  int maintainState;
  DartObj tilePadding;
  DartObj expandedAlignment;
  int expandedCrossAxisAlignment;
  DartObj childrenPadding;
  DartObj iconColor;
  DartObj collapsedIconColor;
  DartObj textColor;
  DartObj collapsedTextColor;
  DartObj shape;
  DartObj collapsedShape;
  int clipBehavior;
  int controlAffinity;
  int dense;
  DartObj splashColor;
  VisualDensityObjSt visualDensity;
  double minTileHeight;
  int enableFeedback;
  int enabled;
  int internalAddSemanticForOnTap;
} ExpansionTileObjSt;
typedef struct {
  int id;
  DartObj animationDuration;
  EdgeInsetsObjSt expandedHeaderPadding;
  DartObj dividerColor;
  double elevation;
  DartObj expandIconColor;
  double materialGapSize;
} ExpansionPanelListObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  int extended;
  DartObj leading;
  DartObj trailing;
  int selectedIndex;
  double elevation;
  double groupAlignment;
  int labelType;
  TextStyleObjSt unselectedLabelTextStyle;
  TextStyleObjSt selectedLabelTextStyle;
  IconThemeDataObjSt unselectedIconTheme;
  IconThemeDataObjSt selectedIconTheme;
  double minWidth;
  double minExtendedWidth;
  int useIndicator;
  DartObj indicatorColor;
  DartObj indicatorShape;
  int leadingAtTop;
  int trailingAtBottom;
  int scrollable;
  int mainAxisAlignment;
} NavigationRailObjSt;
typedef struct {
  int id;
  DartObj animationDuration;
  int selectedIndex;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj indicatorColor;
  DartObj indicatorShape;
  double height;
  int labelBehavior;
  DartObj labelPadding;
  int maintainBottomViewPadding;
} NavigationBarObjSt;
typedef struct {
  int id;
  DartObj icon;
  DartObj selectedIcon;
  char* label;
  char* tooltip;
  int enabled;
} NavigationDestinationObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  double elevation;
  DartObj indicatorColor;
  DartObj indicatorShape;
  DartObj header;
  DartObj footer;
  int selectedIndex;
  DartObj tilePadding;
} NavigationDrawerObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj icon;
  DartObj selectedIcon;
  DartObj label;
  int enabled;
} NavigationDrawerDestinationObjSt;
typedef struct {
  int id;
  char* tooltip;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj padding;
  DartObj menuPadding;
  double splashRadius;
  DartObj child;
  BorderRadiusObjSt borderRadius;
  DartObj icon;
  DartObj offset;
  int enabled;
  DartObj shape;
  DartObj color;
  DartObj iconColor;
  int enableFeedback;
  double iconSize;
  BoxConstraintsObjSt constraints;
  int position;
  int clipBehavior;
  int useRootNavigator;
  int requestFocus;
} PopupMenuButtonObjSt;
typedef struct {
  int id;
  int enabled;
  double height;
  EdgeInsetsObjSt padding;
  TextStyleObjSt textStyle;
  DartObj child;
} PopupMenuItemObjSt;
typedef struct {
  int id;
  double height;
  double thickness;
  double indent;
  double endIndent;
  DartObj radius;
  DartObj color;
} PopupMenuDividerObjSt;
typedef struct {
  int id;
  int enabled;
  double height;
  EdgeInsetsObjSt padding;
  TextStyleObjSt textStyle;
  DartObj child;
  int checked;
} CheckedPopupMenuItemObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj backgroundColor;
  DartObj foregroundColor;
  double radius;
  double minRadius;
  double maxRadius;
} CircleAvatarObjSt;
typedef struct {
  int id;
  DartObj child;
  int thumbVisibility;
  int trackVisibility;
  double thickness;
  DartObj radius;
  int interactive;
  int scrollbarOrientation;
} ScrollbarObjSt;
typedef struct {
  int id;
  int clipBehavior;
} MenuBarObjSt;
typedef struct {
  int id;
  DartObj alignmentOffset;
  int clipBehavior;
  int anchorTapClosesMenu;
  int consumeOutsideTap;
  int crossAxisUnconstrained;
  int useRootOverlay;
  int animated;
  DartObj child;
  DartObj reservedPadding;
} MenuAnchorObjSt;
typedef struct {
  int id;
  DartObj alignmentOffset;
  int clipBehavior;
  DartObj leadingIcon;
  DartObj trailingIcon;
  int useRootOverlay;
  DartObj hoverOpenDelay;
  int animated;
  DartObj child;
} SubmenuButtonObjSt;
typedef struct {
  int id;
  int requestFocusOnHover;
  int autofocus;
  char* semanticsLabel;
  int clipBehavior;
  DartObj leadingIcon;
  DartObj trailingIcon;
  int closeOnActivate;
  int overflowAxis;
  DartObj child;
  int enabled;
} MenuItemButtonObjSt;
typedef struct {
  int id;
  int value;
  int tristate;
  int isError;
  int clipBehavior;
  DartObj trailingIcon;
  int closeOnActivate;
  DartObj child;
  int enabled;
} CheckboxMenuButtonObjSt;
typedef struct {
  int id;
  int toggleable;
  int clipBehavior;
  DartObj trailingIcon;
  int closeOnActivate;
  DartObj child;
  int enabled;
} RadioMenuButtonObjSt;
typedef struct {
  int id;
  DartObj initialDate;
  DartObj firstDate;
  DartObj lastDate;
  DartObj currentDate;
  int initialEntryMode;
  char* cancelText;
  char* confirmText;
  char* helpText;
  int initialCalendarMode;
  char* errorFormatText;
  char* errorInvalidText;
  char* fieldHintText;
  char* fieldLabelText;
  char* restorationId;
  IconObjSt switchToInputEntryModeIcon;
  IconObjSt switchToCalendarEntryModeIcon;
  EdgeInsetsObjSt insetPadding;
} DatePickerDialogObjSt;
typedef struct {
  int id;
  DartObj initialDate;
  DartObj firstDate;
  DartObj lastDate;
  DartObj currentDate;
  int initialCalendarMode;
} CalendarDatePickerObjSt;
typedef struct {
  int id;
  TimeOfDayObjSt initialTime;
  char* cancelText;
  char* confirmText;
  char* helpText;
  char* errorInvalidText;
  char* hourLabelText;
  char* minuteLabelText;
  char* restorationId;
  int initialEntryMode;
  int orientation;
  IconObjSt switchToInputEntryModeIcon;
  IconObjSt switchToTimerEntryModeIcon;
  int emptyInitialInput;
} TimePickerDialogObjSt;
typedef struct {
  int id;
  DartObj firstDate;
  DartObj lastDate;
  int initialEntryMode;
  char* cancelText;
  char* confirmText;
  char* saveText;
  char* helpText;
  char* errorInvalidRangeText;
  char* errorFormatText;
  char* errorInvalidText;
  char* fieldStartHintText;
  char* fieldEndHintText;
  char* fieldStartLabelText;
  char* fieldEndLabelText;
  char* restorationId;
  IconObjSt switchToInputEntryModeIcon;
  IconObjSt switchToCalendarEntryModeIcon;
  DartObj currentDate;
} DateRangePickerDialogObjSt;
typedef struct {
  int id;
  DartObj currentDate;
  DartObj firstDate;
  DartObj lastDate;
  DartObj selectedDate;
  int dragStartBehavior;
} YearPickerObjSt;
typedef struct {
  int id;
  DartObj initialDate;
  DartObj firstDate;
  DartObj lastDate;
  char* errorFormatText;
  char* errorInvalidText;
  char* fieldHintText;
  char* fieldLabelText;
  int autofocus;
  int acceptEmptyDate;
} InputDatePickerFormFieldObjSt;
typedef struct {
  int id;
  char* hintText;
  DartObj leading;
  BoxConstraintsObjSt constraints;
  int textCapitalization;
  int enabled;
  int autoFocus;
  int textInputAction;
  EdgeInsetsObjSt scrollPadding;
  int readOnly;
  int smartDashesType;
  int smartQuotesType;
} SearchBarObjSt;
typedef struct {
  int id;
  int brightness;
  DartObj primaryColor;
  DartObj primaryContrastingColor;
  CupertinoTextThemeDataObjSt textTheme;
  DartObj barBackgroundColor;
  DartObj scaffoldBackgroundColor;
  DartObj selectionHandleColor;
  int applyThemeToAll;
} CupertinoThemeDataObjSt;
typedef struct {
  int id;
  DartObj home;
  CupertinoThemeDataObjSt theme;
  char* initialRoute;
  char* title;
  DartObj color;
  int showPerformanceOverlay;
  int checkerboardRasterCacheImages;
  int checkerboardOffscreenLayers;
  int showSemanticsDebugger;
  int debugShowCheckedModeBanner;
  char* restorationScopeId;
  int useInheritedMediaQuery;
} CupertinoAppObjSt;
typedef struct {
  int id;
  DartObj navigationBar;
  DartObj child;
  DartObj backgroundColor;
  int resizeToAvoidBottomInset;
} CupertinoPageScaffoldObjSt;
typedef struct {
  int id;
  DartObj largeTitle;
  DartObj leading;
  int automaticallyImplyLeading;
  int automaticallyImplyMiddle;
  char* previousPageTitle;
  DartObj middle;
  DartObj trailing;
  DartObj backgroundColor;
  int automaticBackgroundVisibility;
  int brightness;
  BorderObjSt border;
  int transitionBetweenRoutes;
  int enableBackgroundFilterBlur;
  DartObj bottom;
} CupertinoNavigationBarObjSt;
typedef struct {
  int id;
  DartObj largeTitle;
  DartObj leading;
  int automaticallyImplyLeading;
  int automaticallyImplyTitle;
  int alwaysShowMiddle;
  char* previousPageTitle;
  DartObj middle;
  DartObj trailing;
  DartObj backgroundColor;
  int automaticBackgroundVisibility;
  int enableBackgroundFilterBlur;
  int brightness;
  BorderObjSt border;
  int transitionBetweenRoutes;
  DartObj bottom;
  int bottomMode;
  int stretch;
  DartObj searchField;
  int opaque;
} CupertinoSliverNavigationBarObjSt;
typedef struct {
  int id;
  char* defaultTitle;
  char* restorationScopeId;
} CupertinoTabViewObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj padding;
  DartObj color;
  DartObj disabledColor;
  DartObj foregroundColor;
  double minSize;
  DartObj minimumSize;
  double pressedOpacity;
  BorderRadiusObjSt borderRadius;
  int sizeStyle;
  DartObj alignment;
  DartObj focusColor;
  int autofocus;
  int enabled;
} CupertinoButtonObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeTrackColor;
  DartObj inactiveTrackColor;
  DartObj thumbColor;
  DartObj inactiveThumbColor;
  DartObj focusColor;
  DartObj onLabelColor;
  DartObj offLabelColor;
  int autofocus;
  int applyTheme;
  int dragStartBehavior;
  DartObj activeColor;
  DartObj trackColor;
} CupertinoSwitchObjSt;
typedef struct {
  int id;
  double value;
  double min;
  double max;
  int divisions;
  DartObj activeColor;
  DartObj thumbColor;
} CupertinoSliderObjSt;
typedef struct {
  int id;
  TextStyleObjSt style;
  char* placeholder;
  TextStyleObjSt placeholderStyle;
  BoxDecorationObjSt decoration;
  DartObj backgroundColor;
  BorderRadiusObjSt borderRadius;
  DartObj padding;
  DartObj itemColor;
  double itemSize;
  DartObj prefixInsets;
  DartObj prefixIcon;
  DartObj suffixInsets;
  IconObjSt suffixIcon;
  int suffixMode;
  char* restorationId;
  int autofocus;
  int autocorrect;
  int smartQuotesType;
  int smartDashesType;
  int enableIMEPersonalizedLearning;
  int enabled;
  double cursorWidth;
  double cursorHeight;
  DartObj cursorRadius;
  int cursorOpacityAnimates;
  DartObj cursorColor;
} CupertinoSearchTextFieldObjSt;
typedef struct {
  int id;
  DartObj color;
  int animating;
  double radius;
  double progress;
} CupertinoActivityIndicatorObjSt;
typedef struct {
  int id;
  int type;
  DartObj header;
  DartObj footer;
  DartObj margin;
  BoxDecorationObjSt decoration;
  DartObj backgroundColor;
  int clipBehavior;
  double dividerMargin;
  double additionalDividerMargin;
  double topMargin;
  DartObj separatorColor;
} CupertinoListSectionObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj subtitle;
  DartObj additionalInfo;
  DartObj leading;
  DartObj trailing;
  DartObj backgroundColor;
  DartObj backgroundColorActivated;
  DartObj padding;
  double leadingSize;
  double leadingToTitle;
} CupertinoListTileObjSt;
typedef struct {
  int id;
} CupertinoListTileChevronObjSt;
typedef struct {
  int id;
  DartObj header;
  DartObj footer;
  DartObj margin;
  BoxDecorationObjSt decoration;
  DartObj backgroundColor;
  int clipBehavior;
} CupertinoFormSectionObjSt;
typedef struct {
  int id;
  DartObj prefix;
  DartObj padding;
  DartObj helper;
  DartObj error;
  DartObj child;
} CupertinoFormRowObjSt;
typedef struct {
  int id;
  double diameterRatio;
  DartObj backgroundColor;
  double offAxisFraction;
  int useMagnifier;
  double magnification;
  double itemExtent;
  double squeeze;
  int changeReportingBehavior;
  DartObj selectionOverlay;
} CupertinoPickerObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj content;
  DartObj insetAnimationDuration;
  DartObj insetAnimationCurve;
} CupertinoAlertDialogObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj message;
  DartObj cancelButton;
} CupertinoActionSheetObjSt;
typedef struct {
  int id;
  int isDefaultAction;
  int isDestructiveAction;
  TextStyleObjSt textStyle;
  DartObj child;
} CupertinoDialogActionObjSt;
typedef struct {
  int id;
  int isDefaultAction;
  int isDestructiveAction;
  DartObj focusColor;
  DartObj child;
} CupertinoActionSheetActionObjSt;
typedef struct {
  int id;
  BoxDecorationObjSt decoration;
  DartObj padding;
  char* placeholder;
  TextStyleObjSt placeholderStyle;
  DartObj prefix;
  int prefixMode;
  DartObj suffix;
  int suffixMode;
  int crossAxisAlignment;
  int clearButtonMode;
  char* clearButtonSemanticLabel;
  int textInputAction;
  int textCapitalization;
  TextStyleObjSt style;
  int textAlign;
  int textDirection;
  int readOnly;
  int showCursor;
  int autofocus;
  char* obscuringCharacter;
  int obscureText;
  int autocorrect;
  int smartDashesType;
  int smartQuotesType;
  int enableSuggestions;
  int maxLines;
  int minLines;
  int expands;
  int maxLength;
  int maxLengthEnforcement;
  int enabled;
  double cursorWidth;
  double cursorHeight;
  DartObj cursorRadius;
  int cursorOpacityAnimates;
  DartObj cursorColor;
  int selectionHeightStyle;
  int selectionWidthStyle;
  int keyboardAppearance;
  EdgeInsetsObjSt scrollPadding;
  int enableInteractiveSelection;
  int selectAllOnFocus;
  int dragStartBehavior;
  int clipBehavior;
  char* restorationId;
  int scribbleEnabled;
  int stylusHandwritingEnabled;
  int enableIMEPersonalizedLearning;
  int enableInlinePrediction;
  int selectionEnabled;
} CupertinoTextFieldObjSt;
typedef struct {
  int id;
  int value;
  DartObj activeColor;
  DartObj inactiveColor;
  DartObj checkColor;
  int tristate;
  DartObj focusColor;
  int autofocus;
  BorderSideObjSt side;
  DartObj shape;
  DartObj tapTargetSize;
  char* semanticLabel;
} CupertinoCheckboxObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj child;
  int transitionMode;
} CupertinoExpansionTileObjSt;
typedef struct {
  int id;
  int mode;
  DartObj initialTimerDuration;
  int minuteInterval;
  int secondInterval;
  DartObj alignment;
  DartObj backgroundColor;
  double itemExtent;
  int changeReportingBehavior;
} CupertinoTimerPickerObjSt;
typedef struct {
  int id;
  DartObj color;
  char* previousPageTitle;
} CupertinoNavigationBarBackButtonObjSt;
typedef struct {
  int id;
  int currentIndex;
  DartObj backgroundColor;
  DartObj activeColor;
  DartObj inactiveColor;
  double iconSize;
  double height;
  BorderObjSt border;
} CupertinoTabBarObjSt;
typedef struct {
  int id;
  CupertinoTabBarObjSt tabBar;
  DartObj backgroundColor;
  int resizeToAvoidBottomInset;
  char* restorationId;
} CupertinoTabScaffoldObjSt;
typedef struct {
  int id;
  DartObj child;
  int enableHapticFeedback;
} CupertinoContextMenuObjSt;
typedef struct {
  int id;
  DartObj child;
  int isDefaultAction;
  int isDestructiveAction;
  IconDataObjSt trailingIcon;
} CupertinoContextMenuActionObjSt;
typedef struct {
  int id;
} LayoutBuilderObjSt;
typedef struct {
  int id;
} OrientationBuilderObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj preferredSize;
} PreferredSizeObjSt;
typedef struct {
  int id;
  IconThemeDataObjSt data;
} IconThemeObjSt;
typedef struct {
  int id;
  double iconSize;
  VisualDensityObjSt visualDensity;
  DartObj padding;
  DartObj alignment;
  double splashRadius;
  DartObj icon;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj color;
  DartObj splashColor;
  DartObj highlightColor;
  DartObj disabledColor;
  int autofocus;
  char* tooltip;
  int enableFeedback;
  BoxConstraintsObjSt constraints;
  int isSelected;
  DartObj selectedIcon;
} BackButtonObjSt;
typedef struct {
  int id;
  double iconSize;
  VisualDensityObjSt visualDensity;
  DartObj padding;
  DartObj alignment;
  double splashRadius;
  DartObj icon;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj color;
  DartObj splashColor;
  DartObj highlightColor;
  DartObj disabledColor;
  int autofocus;
  char* tooltip;
  int enableFeedback;
  BoxConstraintsObjSt constraints;
  int isSelected;
  DartObj selectedIcon;
} CloseButtonObjSt;
typedef struct {
  int id;
  double iconSize;
  VisualDensityObjSt visualDensity;
  DartObj padding;
  DartObj alignment;
  double splashRadius;
  DartObj icon;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj color;
  DartObj splashColor;
  DartObj highlightColor;
  DartObj disabledColor;
  int autofocus;
  char* tooltip;
  int enableFeedback;
  BoxConstraintsObjSt constraints;
  int isSelected;
  DartObj selectedIcon;
} DrawerButtonObjSt;
typedef struct {
  int id;
  double iconSize;
  VisualDensityObjSt visualDensity;
  DartObj padding;
  DartObj alignment;
  double splashRadius;
  DartObj icon;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj color;
  DartObj splashColor;
  DartObj highlightColor;
  DartObj disabledColor;
  int autofocus;
  char* tooltip;
  int enableFeedback;
  BoxConstraintsObjSt constraints;
  int isSelected;
  DartObj selectedIcon;
} EndDrawerButtonObjSt;
typedef struct {
  int id;
} BackButtonIconObjSt;
typedef struct {
  int id;
} CloseButtonIconObjSt;
typedef struct {
  int id;
} DrawerButtonIconObjSt;
typedef struct {
  int id;
} EndDrawerButtonIconObjSt;
typedef struct {
  int id;
  ThemeDataObjSt data;
  DartObj child;
} AnimatedThemeObjSt;
typedef struct {
  int id;
  char* applicationName;
  char* applicationVersion;
  DartObj applicationIcon;
  char* applicationLegalese;
} AboutDialogObjSt;
typedef struct {
  int id;
  DartObj child;
  int autofocus;
  int includeSemantics;
  int canRequestFocus;
  int skipTraversal;
  int descendantsAreFocusable;
  int descendantsAreTraversable;
  char* debugLabel;
} FocusObjSt;
typedef struct {
  int id;
  DartObj child;
  int autofocus;
  int includeSemantics;
  int canRequestFocus;
  int skipTraversal;
  int descendantsAreFocusable;
  int descendantsAreTraversable;
  char* debugLabel;
} FocusScopeObjSt;
typedef struct {
  int id;
  DartObj child;
  int canPop;
  int autovalidateMode;
} FormObjSt;
typedef struct {
  int id;
  int scrollDirection;
} PrimaryScrollControllerObjSt;
typedef struct {
  int id;
} StatefulBuilderObjSt;
typedef struct {
  int id;
  int verticalAlignment;
  DartObj child;
} TableCellObjSt;
typedef struct {
  int id;
  double width;
  double height;
  DartObj color;
  DartObj opacity;
  int filterQuality;
  int colorBlendMode;
  int fit;
  DartObj alignment;
  int repeat;
  int matchTextDirection;
  int gaplessPlayback;
  char* semanticLabel;
  int excludeFromSemantics;
  int isAntiAlias;
} ImageObjSt;
typedef struct {
  int id;
  double size;
  DartObj color;
  char* semanticLabel;
  int useOriginalColors;
} ImageIconObjSt;
typedef struct {
  int id;
  int alignment;
  int mainAxisSize;
  int buttonTextTheme;
  double buttonMinWidth;
  double buttonHeight;
  DartObj buttonPadding;
  int buttonAlignedDropdown;
  int layoutBehavior;
  int overflowDirection;
  double overflowButtonSpacing;
} ButtonBarObjSt;
typedef struct {
  int id;
  DartObj animationController;
  int enableDrag;
  int showDragHandle;
  DartObj dragHandleColor;
  DartObj dragHandleSize;
  DartObj backgroundColor;
  DartObj shadowColor;
  double elevation;
  DartObj shape;
  int clipBehavior;
  BoxConstraintsObjSt constraints;
} BottomSheetObjSt;
typedef struct {
  int id;
  double start;
  double end;
} RangeValuesObjSt;
typedef struct {
  int id;
  DropdownMenuThemeDataObjSt data;
} DropdownMenuThemeObjSt;
typedef struct {
  int id;
  DartObj child;
  int alignment;
  int drawerBarrierDismissible;
  int dragStartBehavior;
  DartObj scrimColor;
  int enableOpenDragGesture;
  double edgeDragWidth;
  int isDrawerOpen;
} DrawerControllerObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  DartObj foregroundColor;
  double elevation;
  double scrolledUnderElevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  IconThemeDataObjSt iconTheme;
  IconThemeDataObjSt actionsIconTheme;
  int centerTitle;
  double titleSpacing;
  double leadingWidth;
  double toolbarHeight;
  TextStyleObjSt toolbarTextStyle;
  TextStyleObjSt titleTextStyle;
  DartObj actionsPadding;
  AppBarThemeDataObjSt data;
} AppBarThemeObjSt;
typedef struct {
  int id;
  int clipBehavior;
  DartObj color;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  double elevation;
  DartObj margin;
  DartObj shape;
  CardThemeDataObjSt data;
} CardThemeObjSt;
typedef struct {
  int id;
  DartObj backgroundColor;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  DartObj shape;
  DartObj alignment;
  TextStyleObjSt titleTextStyle;
  TextStyleObjSt contentTextStyle;
  DartObj actionsPadding;
  DartObj iconColor;
  DartObj barrierColor;
  EdgeInsetsObjSt insetPadding;
  int clipBehavior;
  DialogThemeDataObjSt data;
} DialogThemeObjSt;
typedef struct {
  int id;
  DividerThemeDataObjSt data;
} DividerThemeObjSt;
typedef struct {
  int id;
  ChipThemeDataObjSt data;
} ChipThemeObjSt;
typedef struct {
  int id;
  CheckboxThemeDataObjSt data;
} CheckboxThemeObjSt;
typedef struct {
  int id;
  RadioThemeDataObjSt data;
} RadioThemeObjSt;
typedef struct {
  int id;
  SwitchThemeDataObjSt data;
} SwitchThemeObjSt;
typedef struct {
  int id;
  SliderThemeDataObjSt data;
} SliderThemeObjSt;
typedef struct {
  int id;
  DartObj indicator;
  DartObj indicatorColor;
  int indicatorSize;
  DartObj dividerColor;
  double dividerHeight;
  DartObj labelColor;
  DartObj labelPadding;
  TextStyleObjSt labelStyle;
  DartObj unselectedLabelColor;
  TextStyleObjSt unselectedLabelStyle;
  int tabAlignment;
  int indicatorAnimation;
  TabBarThemeDataObjSt data;
} TabBarThemeObjSt;
typedef struct {
  int id;
  TooltipThemeDataObjSt data;
} TooltipThemeObjSt;
typedef struct {
  int id;
  SnackBarThemeDataObjSt data;
} SnackBarThemeObjSt;
typedef struct {
  int id;
  BadgeThemeDataObjSt data;
} BadgeThemeObjSt;
typedef struct {
  int id;
  ProgressIndicatorThemeDataObjSt data;
} ProgressIndicatorThemeObjSt;
typedef struct {
  int id;
  PopupMenuThemeDataObjSt data;
} PopupMenuThemeObjSt;
typedef struct {
  int id;
  BottomNavigationBarThemeDataObjSt data;
} BottomNavigationBarThemeObjSt;
typedef struct {
  int id;
  DrawerThemeDataObjSt data;
} DrawerThemeObjSt;
typedef struct {
  int id;
  NavigationBarThemeDataObjSt data;
} NavigationBarThemeObjSt;
typedef struct {
  int id;
  NavigationDrawerThemeDataObjSt data;
} NavigationDrawerThemeObjSt;
typedef struct {
  int id;
  NavigationRailThemeDataObjSt data;
} NavigationRailThemeObjSt;
typedef struct {
  int id;
  MenuThemeDataObjSt data;
} MenuThemeObjSt;
typedef struct {
  int id;
  MenuBarThemeDataObjSt data;
} MenuBarThemeObjSt;
typedef struct {
  int id;
  MenuButtonThemeDataObjSt data;
} MenuButtonThemeObjSt;
typedef struct {
  int id;
  SearchBarThemeDataObjSt data;
} SearchBarThemeObjSt;
typedef struct {
  int id;
  SearchViewThemeDataObjSt data;
} SearchViewThemeObjSt;
typedef struct {
  int id;
  ExpansionTileThemeDataObjSt data;
} ExpansionTileThemeObjSt;
typedef struct {
  int id;
  TextSelectionThemeDataObjSt data;
} TextSelectionThemeObjSt;
typedef struct {
  int id;
  DatePickerThemeDataObjSt data;
} DatePickerThemeObjSt;
typedef struct {
  int id;
  TimePickerThemeDataObjSt data;
} TimePickerThemeObjSt;
typedef struct {
  int id;
  ElevatedButtonThemeDataObjSt data;
} ElevatedButtonThemeObjSt;
typedef struct {
  int id;
  TextButtonThemeDataObjSt data;
} TextButtonThemeObjSt;
typedef struct {
  int id;
  OutlinedButtonThemeDataObjSt data;
} OutlinedButtonThemeObjSt;
typedef struct {
  int id;
  FilledButtonThemeDataObjSt data;
} FilledButtonThemeObjSt;
typedef struct {
  int id;
  IconButtonThemeDataObjSt data;
} IconButtonThemeObjSt;
typedef struct {
  int id;
  FloatingActionButtonThemeDataObjSt data;
} FloatingActionButtonThemeObjSt;
typedef struct {
  int id;
  SegmentedButtonThemeDataObjSt data;
} SegmentedButtonThemeObjSt;
typedef struct {
  int id;
  DataTableThemeDataObjSt data;
} DataTableThemeObjSt;
typedef struct {
  int id;
  ToggleButtonsThemeDataObjSt data;
} ToggleButtonsThemeObjSt;
typedef struct {
  int id;
  ActionIconThemeDataObjSt data;
} ActionIconThemeObjSt;
typedef struct {
  int id;
  CarouselViewThemeDataObjSt data;
} CarouselViewThemeObjSt;
typedef struct {
  int id;
  DartObj color;
  double elevation;
  double height;
  DartObj surfaceTintColor;
  DartObj shadowColor;
  DartObj padding;
  BottomAppBarThemeDataObjSt data;
} BottomAppBarThemeObjSt;
typedef struct {
  int id;
  ButtonThemeDataObjSt data;
} ButtonThemeObjSt;
typedef struct {
  int id;
  int textTheme;
  DartObj textColor;
  DartObj disabledTextColor;
  DartObj color;
  DartObj disabledColor;
  DartObj splashColor;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj highlightColor;
  double elevation;
  double hoverElevation;
  double focusElevation;
  double highlightElevation;
  double disabledElevation;
  int colorBrightness;
  DartObj child;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj animationDuration;
  int materialTapTargetSize;
  double minWidth;
  double height;
  int enableFeedback;
  int enabled;
} MaterialButtonObjSt;
typedef struct {
  int id;
  TextStyleObjSt textStyle;
  DartObj fillColor;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj highlightColor;
  DartObj splashColor;
  double elevation;
  double hoverElevation;
  double focusElevation;
  double highlightElevation;
  double disabledElevation;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  BoxConstraintsObjSt constraints;
  DartObj shape;
  DartObj animationDuration;
  DartObj child;
  int materialTapTargetSize;
  int autofocus;
  int clipBehavior;
  int enableFeedback;
  int enabled;
} RawMaterialButtonObjSt;
typedef struct {
  int id;
} DefaultTextHeightBehaviorObjSt;
typedef struct {
  int id;
} DefaultAssetBundleObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj bucket;
} PageStorageObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj rect;
} PositionedTransitionObjSt;
typedef struct {
  int id;
  DartObj decoration;
  int position;
  DartObj child;
} DecoratedBoxTransitionObjSt;
typedef struct {
  int id;
  DartObj size;
  DartObj child;
  DartObj rect;
} RelativePositionedTransitionObjSt;
typedef struct {
  int id;
  DartObj decoration;
  int position;
} DecoratedSliverObjSt;
typedef struct {
  int id;
} SliverListObjSt;
typedef struct {
  int id;
  DartObj gridDelegate;
} SliverGridObjSt;
typedef struct {
  int id;
  double viewportFraction;
  int padEnds;
  int allowImplicitScrolling;
} SliverFillViewportObjSt;
typedef struct {
  int id;
  DartObj sliver;
  double opacity;
  int alwaysIncludeSemantics;
} SliverAnimatedOpacityObjSt;
typedef struct {
  int id;
  DartObj child;
} PinnedHeaderSliverObjSt;
typedef struct {
  int id;
  int descendantsAreFocusable;
  int descendantsAreTraversable;
  DartObj child;
} FocusTraversalGroupObjSt;
typedef struct {
  int id;
  DartObj opacity;
  int alwaysIncludeSemantics;
} SliverFadeTransitionObjSt;
typedef struct {
  int id;
  double itemExtent;
} SliverFixedExtentListObjSt;
typedef struct {
  int id;
  DartObj prototypeItem;
} SliverPrototypeExtentListObjSt;
typedef struct {
  int id;
  DartObj minExtentPrototype;
  DartObj maxExtentPrototype;
  DartObj child;
} SliverResizingHeaderObjSt;
typedef struct {
  int id;
  int snapMode;
  DartObj child;
} SliverFloatingHeaderObjSt;
typedef struct {
  int id;
} SliverSemanticsObjSt;
typedef struct {
  int id;
} SliverVariedExtentListObjSt;
typedef struct {
  int id;
  DartObj leading;
  int automaticallyImplyLeading;
  DartObj title;
  int automaticallyImplyActions;
  DartObj flexibleSpace;
  DartObj bottom;
  double elevation;
  double scrolledUnderElevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  int forceElevated;
  DartObj backgroundColor;
  DartObj foregroundColor;
  IconThemeDataObjSt iconTheme;
  IconThemeDataObjSt actionsIconTheme;
  int primary;
  int centerTitle;
  int excludeHeaderSemantics;
  double titleSpacing;
  double collapsedHeight;
  double expandedHeight;
  int floating;
  int pinned;
  DartObj shape;
  int snap;
  int stretch;
  double stretchTriggerOffset;
  double toolbarHeight;
  double leadingWidth;
  TextStyleObjSt toolbarTextStyle;
  TextStyleObjSt titleTextStyle;
  int forceMaterialTransparency;
  int useDefaultSemanticsOrder;
  int clipBehavior;
  DartObj actionsPadding;
} SliverAppBarObjSt;
typedef struct {
  int id;
  DartObj fadeOutDuration;
  DartObj fadeOutCurve;
  DartObj fadeInDuration;
  DartObj fadeInCurve;
  double width;
  DartObj color;
  int colorBlendMode;
  DartObj placeholderColor;
  int placeholderColorBlendMode;
  double height;
  int fit;
  int placeholderFit;
  int filterQuality;
  int placeholderFilterQuality;
  DartObj alignment;
  int repeat;
  int matchTextDirection;
  int excludeFromSemantics;
  char* imageSemanticLabel;
  int transition;
} FadeInImageObjSt;
typedef struct {
  int id;
  DartObj child;
  int enabled;
} NavigatorPopHandlerObjSt;
typedef struct {
  int id;
  char* debugImageLabel;
  double width;
  double height;
  double scale;
  DartObj color;
  DartObj opacity;
  int filterQuality;
  int colorBlendMode;
  int fit;
  DartObj alignment;
  int repeat;
  int matchTextDirection;
  int invertColors;
  int isAntiAlias;
  int blendMode;
} RawImageObjSt;
typedef struct {
  int id;
  int type;
  int currentStep;
  double elevation;
  DartObj margin;
  double connectorThickness;
  double stepIconHeight;
  double stepIconWidth;
  EdgeInsetsObjSt stepIconMargin;
  int clipBehavior;
  DartObj headerPadding;
  DartObj contentPadding;
} StepperObjSt;
typedef struct {
  int id;
  DartObj title;
  DartObj subtitle;
  DartObj content;
  int state;
  int isActive;
  DartObj label;
} StepObjSt;
typedef struct {
  int id;
  double indicatorSize;
  DartObj color;
  DartObj selectedColor;
  int borderStyle;
} TabPageSelectorObjSt;
typedef struct {
  int id;
  EdgeInsetsObjSt padding;
  DartObj backgroundColor;
  double elevation;
  DartObj shape;
  int itemClipBehavior;
  double shrinkExtent;
  int itemSnapping;
  int scrollDirection;
  int reverse;
  int consumeMaxWeight;
  int enableSplash;
  double itemExtent;
  int itemCount;
  int infinite;
} CarouselViewObjSt;
typedef struct {
  int id;
  int mainAxis;
  double elevation;
  int hasDividers;
  DartObj dividerColor;
} MergeableMaterialObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj color;
} MaterialSliceObjSt;
typedef struct {
  int id;
  double size;
} MaterialGapObjSt;
typedef struct {
  int id;
  DartObj anchor;
} DesktopTextSelectionToolbarObjSt;
typedef struct {
  int id;
  DartObj child;
} DesktopTextSelectionToolbarButtonObjSt;
typedef struct {
  int id;
  DartObj anchorAbove;
  DartObj anchorBelow;
} TextSelectionToolbarObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj padding;
  DartObj alignment;
} TextSelectionToolbarTextButtonObjSt;
typedef struct {
  int id;
  DartObj child;
  double displacement;
  double edgeOffset;
  DartObj color;
  DartObj backgroundColor;
  char* semanticsLabel;
  char* semanticsValue;
  double strokeWidth;
  int triggerMode;
  double elevation;
} RefreshIndicatorObjSt;
typedef struct {
  int id;
  DartObj child;
} BackButtonListenerObjSt;
typedef struct {
  int id;
  int enabled;
  int autofocus;
  int descendantsAreFocusable;
  int descendantsAreTraversable;
  int skipTraversal;
  int includeFocusSemantics;
  DartObj child;
} FocusableActionDetectorObjSt;
typedef struct {
  int id;
  DartObj child;
  int overlayLocation;
} OverlayPortalObjSt;
typedef struct {
  int id;
} HeroControllerScopeObjSt;
typedef struct {
  int id;
} CompositedTransformTargetObjSt;
typedef struct {
  int id;
  int showWhenUnlinked;
  AlignmentObjSt targetAnchor;
  AlignmentObjSt followerAnchor;
  DartObj offset;
} CompositedTransformFollowerObjSt;
typedef struct {
  int id;
  DartObj child;
  int clipBehavior;
  DartObj focalPointOffset;
  double magnificationScale;
  DartObj size;
} RawMagnifierObjSt;
typedef struct {
  int id;
  int autofocus;
  int includeSemantics;
  DartObj child;
} KeyboardListenerObjSt;
typedef struct {
  int id;
  DartObj child;
  int thumbVisibility;
  DartObj shape;
  DartObj radius;
  double thickness;
  DartObj thumbColor;
  double minThumbLength;
  double minOverscrollLength;
  int trackVisibility;
  DartObj trackRadius;
  DartObj trackColor;
  DartObj trackBorderColor;
  DartObj fadeDuration;
  DartObj timeToFade;
  DartObj pressDuration;
  int interactive;
  int scrollbarOrientation;
  double mainAxisMargin;
  double crossAxisMargin;
  DartObj padding;
} RawScrollbarObjSt;
typedef struct {
  int id;
  ChipThemeDataObjSt defaultProperties;
  DartObj avatar;
  DartObj label;
  TextStyleObjSt labelStyle;
  DartObj labelPadding;
  DartObj deleteIcon;
  DartObj deleteIconColor;
  char* deleteButtonTooltipMessage;
  double pressElevation;
  int selected;
  int isEnabled;
  DartObj disabledColor;
  DartObj selectedColor;
  char* tooltip;
  BorderSideObjSt side;
  DartObj shape;
  int clipBehavior;
  int autofocus;
  DartObj backgroundColor;
  DartObj padding;
  VisualDensityObjSt visualDensity;
  int materialTapTargetSize;
  double elevation;
  DartObj shadowColor;
  DartObj surfaceTintColor;
  IconThemeDataObjSt iconTheme;
  DartObj selectedShadowColor;
  int showCheckmark;
  DartObj checkmarkColor;
  DartObj avatarBorder;
  BoxConstraintsObjSt avatarBoxConstraints;
  BoxConstraintsObjSt deleteIconBoxConstraints;
  int tapEnabled;
} RawChipObjSt;
typedef struct {
  int id;
  int direction;
  int multiSelectionEnabled;
  int emptySelectionAllowed;
  EdgeInsetsObjSt expandedInsets;
  int showSelectedIcon;
  DartObj selectedIcon;
} SegmentedButtonObjSt;
typedef struct {
  int id;
  int toggleable;
  int useCheckmarkStyle;
  DartObj activeColor;
  DartObj inactiveColor;
  DartObj fillColor;
  DartObj focusColor;
  int autofocus;
  int enabled;
} CupertinoRadioObjSt;
typedef struct {
  int id;
  char* forceErrorText;
  int enabled;
  int autovalidateMode;
  char* restorationId;
  DartObj prefix;
  DartObj padding;
} CupertinoTextFormFieldRowObjSt;
typedef struct {
  int id;
  char* forceErrorText;
  int enabled;
  int autovalidateMode;
  char* restorationId;
} FormFieldObjSt;
typedef struct {
  int id;
  int mode;
  int autoresize;
} SnapshotWidgetObjSt;
typedef struct {
  int id;
  int axisDirection;
  int crossAxisDirection;
  int paintOrder;
  int clipBehavior;
  double cacheExtent;
  int cacheExtentStyle;
} ShrinkWrappingViewportObjSt;
typedef struct {
  int id;
  DartObj alignment;
  DartObj size;
} SizedOverflowBoxObjSt;
typedef struct {
  int id;
  DartObj color;
  DartObj darkColor;
  DartObj highContrastColor;
  DartObj darkHighContrastColor;
  DartObj elevatedColor;
  DartObj darkElevatedColor;
  DartObj highContrastElevatedColor;
  DartObj darkHighContrastElevatedColor;
} CupertinoDynamicColorObjSt;
typedef struct {
  int id;
  int autofocus;
  int includeSemantics;
  DartObj child;
} RawKeyboardListenerObjSt;
typedef struct {
  int id;
  DartObj decoration;
} TableRowObjSt;
typedef struct {
  int id;
  DartObj child;
} SelectionListenerObjSt;
typedef struct {
  int id;
  double size;
  double fill;
  double weight;
  double grade;
  double opticalSize;
  DartObj color;
  int applyTextScaling;
  int isConcrete;
  double opacity;
} CupertinoIconThemeDataObjSt;
typedef struct {
  int id;
  int scrollDirection;
  int reverse;
  DartObj body;
  int dragStartBehavior;
  int floatHeaderSlivers;
  int clipBehavior;
  int hitTestBehavior;
  char* restorationId;
} NestedScrollViewObjSt;
typedef struct {
  int id;
  DartObj child;
  int shape;
  int clipBehavior;
  BorderRadiusObjSt borderRadius;
  double elevation;
  DartObj color;
  int animateColor;
  DartObj shadowColor;
  int animateShadowColor;
} AnimatedPhysicalModelObjSt;
typedef struct {
  int id;
  DartObj anchor;
} CupertinoDesktopTextSelectionToolbarObjSt;
typedef struct {
  int id;
  DartObj child;
} CupertinoFocusHaloObjSt;
typedef struct {
  int id;
  double progress;
  double height;
  DartObj color;
} CupertinoLinearActivityIndicatorObjSt;
typedef struct {
  int id;
  DartObj color;
} CupertinoPageScaffoldBackgroundColorObjSt;
typedef struct {
  int id;
  int capStartEdge;
  int capEndEdge;
  DartObj background;
} CupertinoPickerDefaultSelectionOverlayObjSt;
typedef struct {
  int id;
} CupertinoUserInterfaceLevelObjSt;
typedef struct {
  int id;
} DisableWidgetInspectorScopeObjSt;
typedef struct {
  int id;
} DragBoundaryObjSt;
typedef struct {
  int id;
} DropdownButtonHideUnderlineObjSt;
typedef struct {
  int id;
} EnableWidgetInspectorScopeObjSt;
typedef struct {
  int id;
  double toolbarOpacity;
  double minExtent;
  double maxExtent;
  double currentExtent;
  int isScrolledUnder;
  int hasLeading;
} FlexibleSpaceBarSettingsObjSt;
typedef struct {
  int id;
} DeviceOrientationBuilderObjSt;
typedef struct {
  int id;
  DartObj child;
} KeyedSubtreeObjSt;
typedef struct {
  int id;
  char* applicationName;
  char* applicationVersion;
  DartObj applicationIcon;
  char* applicationLegalese;
} LicensePageObjSt;
typedef struct {
  int id;
  int axis;
  DartObj child;
  DartObj childWhenDragging;
  DartObj feedback;
  DartObj feedbackOffset;
  int ignoringFeedbackSemantics;
  int ignoringFeedbackPointer;
  int affinity;
  int maxSimultaneousDrags;
  int rootOverlay;
  int hitTestBehavior;
  int hapticFeedbackOnStart;
  DartObj delay;
} LongPressDraggableObjSt;
typedef struct {
  int id;
  int hasSubmenu;
} MenuAcceleratorCallbackBindingObjSt;
typedef struct {
  int id;
  int optionsMask;
} PerformanceOverlayObjSt;
typedef struct {
  int id;
  DartObj child;
  int canPop;
} PopScopeObjSt;
typedef struct {
  int id;
  DartObj child;
} SelectionContainerObjSt;
typedef struct {
  int id;
  int sensitivity;
  DartObj child;
} SensitiveContentObjSt;
typedef struct {
  int id;
  DartObj child;
} ShortcutRegistrarObjSt;
typedef struct {
  int id;
  double stretchStrength;
  int axis;
  DartObj child;
} StretchEffectObjSt;
typedef struct {
  int id;
  DartObj child;
  int visible;
} TooltipVisibilityObjSt;
typedef struct {
  int id;
} BackdropGroupObjSt;
typedef struct {
  int id;
  int currentIndex;
  double elevation;
  int type;
  DartObj backgroundColor;
  double iconSize;
  DartObj selectedItemColor;
  DartObj unselectedItemColor;
  IconThemeDataObjSt selectedIconTheme;
  IconThemeDataObjSt unselectedIconTheme;
  TextStyleObjSt selectedLabelStyle;
  TextStyleObjSt unselectedLabelStyle;
  double selectedFontSize;
  double unselectedFontSize;
  int showUnselectedLabels;
  int showSelectedLabels;
  int enableFeedback;
  int landscapeLayout;
  int useLegacyColorScheme;
  DartObj fixedColor;
} BottomNavigationBarObjSt;
typedef struct {
  int id;
  int clipBehavior;
} ClipPathObjSt;
typedef struct {
  int id;
  int clipBehavior;
  BorderSideObjSt borderSide;
  DartObj size;
  BorderRadiusObjSt borderRadius;
  DartObj inOutAnimation;
  DartObj additionalFocalPointOffset;
  double magnificationScale;
} CupertinoMagnifierObjSt;
typedef struct {
  int id;
  int showLeading;
  int showTrailing;
  int axisDirection;
  DartObj color;
  DartObj child;
  int axis;
} GlowingOverscrollIndicatorObjSt;
typedef struct {
  int id;
  DartObj additionalFocalPointOffset;
  BorderRadiusObjSt borderRadius;
  DartObj filmColor;
  int clipBehavior;
  DartObj size;
} MagnifierObjSt;
typedef struct {
  int id;
  MaterialBannerThemeDataObjSt data;
} MaterialBannerThemeObjSt;
typedef struct {
  int id;
  int clipBehavior;
  int alwaysSizeToContent;
} OverlayObjSt;
typedef struct {
  int id;
  DartObj borderRadius;
  int clipBehavior;
  int clipOverlap;
} SliverClipRRectObjSt;
typedef struct {
  int id;
  int clipBehavior;
  int clipOverlap;
} SliverClipRectObjSt;
typedef struct {
  int id;
  DartObj child;
  int containedInkWell;
  int highlightShape;
  double radius;
  BorderRadiusObjSt borderRadius;
  DartObj customBorder;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj highlightColor;
  DartObj splashColor;
  int enableFeedback;
  int excludeFromSemantics;
  int autofocus;
  int canRequestFocus;
  DartObj hoverDuration;
} TableRowInkWellObjSt;
typedef struct {
  int id;
} UnmanagedRestorationScopeObjSt;
typedef struct {
  int id;
  DartObj color;
} CupertinoMenuDividerObjSt;
typedef struct {
  int id;
  DartObj anchorAbove;
  DartObj anchorBelow;
} CupertinoTextSelectionToolbarObjSt;
typedef struct {
  int id;
  int offstage;
} OffstageObjSt;
typedef struct {
  int id;
  char* label;
  int type;
} ContextMenuButtonItemObjSt;
typedef struct {
  int id;
  DartObj child;
  ContextMenuButtonItemObjSt buttonItem;
  char* text;
} CupertinoTextSelectionToolbarButtonObjSt;
typedef struct {
  int id;
  DartObj child;
  ContextMenuButtonItemObjSt buttonItem;
  char* text;
} CupertinoDesktopTextSelectionToolbarButtonObjSt;
typedef struct {
  int id;
  DartObj child;
  DartObj padding;
  DartObj leading;
  DartObj trailing;
  DartObj subtitle;
  int requestFocusOnHover;
  int autofocus;
  int behavior;
  int requestCloseOnActivate;
  int isDestructiveAction;
  double leadingWidth;
  double trailingWidth;
  DartObj leadingMidpointAlignment;
  DartObj trailingMidpointAlignment;
  BoxConstraintsObjSt constraints;
} CupertinoMenuItemObjSt;
typedef struct {
  int id;
  DartObj size;
  int isComplex;
  int willChange;
} CustomPaintObjSt;
typedef struct {
  int id;
  TextStyleObjSt labelStyle;
  TextStyleObjSt floatingLabelStyle;
  TextStyleObjSt helperStyle;
  int helperMaxLines;
  TextStyleObjSt hintStyle;
  DartObj hintFadeDuration;
  int hintMaxLines;
  TextStyleObjSt errorStyle;
  int errorMaxLines;
  int floatingLabelBehavior;
  int isDense;
  DartObj contentPadding;
  int isCollapsed;
  DartObj iconColor;
  TextStyleObjSt prefixStyle;
  DartObj prefixIconColor;
  BoxConstraintsObjSt prefixIconConstraints;
  TextStyleObjSt suffixStyle;
  DartObj suffixIconColor;
  BoxConstraintsObjSt suffixIconConstraints;
  TextStyleObjSt counterStyle;
  int filled;
  DartObj fillColor;
  BorderSideObjSt activeIndicatorBorder;
  BorderSideObjSt outlineBorder;
  DartObj focusColor;
  DartObj hoverColor;
  DartObj errorBorder;
  DartObj focusedBorder;
  DartObj focusedErrorBorder;
  DartObj disabledBorder;
  DartObj enabledBorder;
  DartObj border;
  int alignLabelWithHint;
  BoxConstraintsObjSt constraints;
  VisualDensityObjSt visualDensity;
} InputDecorationThemeObjSt;
typedef struct {
  int id;
  int dense;
  DartObj shape;
  int style;
  DartObj selectedColor;
  DartObj iconColor;
  DartObj textColor;
  DartObj contentPadding;
  DartObj tileColor;
  DartObj selectedTileColor;
  double horizontalTitleGap;
  double minVerticalPadding;
  double minLeadingWidth;
  int enableFeedback;
  int controlAffinity;
} ListTileThemeObjSt;
typedef struct {
  int id;
  DartObj child;
  int behavior;
  int excludeFromSemantics;
} RawGestureDetectorObjSt;
typedef struct {
  int id;
  BoxConstraintsObjSt constraints;
  int constrainCrossAxis;
  int consumeOutsideTaps;
  int enableSwipe;
  int enableLongPressToOpen;
  int useRootOverlay;
  DartObj overlayPadding;
  DartObj child;
} CupertinoMenuAnchorObjSt;
typedef struct {
  int id;
  char* forceErrorText;
  int enabled;
  int autovalidateMode;
  char* restorationId;
  InputDecorationObjSt decoration;
  int barrierDismissible;
} DropdownButtonFormFieldObjSt;
typedef struct {
  int id;
  int itemCount;
  double itemExtent;
  DartObj prototypeItem;
  double autoScrollerVelocityScalar;
} SliverReorderableListObjSt;
typedef struct {
  int id;
  int itemCount;
  DartObj padding;
  int scrollDirection;
  int reverse;
  int primary;
  int shrinkWrap;
  double anchor;
  double cacheExtent;
  int dragStartBehavior;
  int keyboardDismissBehavior;
  char* restorationId;
  int clipBehavior;
  double itemExtent;
  DartObj prototypeItem;
  double autoScrollerVelocityScalar;
} ReorderableListObjSt;
typedef struct {
  int id;
  int itemCount;
  int buildDefaultDragHandles;
  EdgeInsetsObjSt padding;
  DartObj header;
  DartObj footer;
  int scrollDirection;
  int reverse;
  int primary;
  int shrinkWrap;
  double anchor;
  double cacheExtent;
  int dragStartBehavior;
  int keyboardDismissBehavior;
  char* restorationId;
  int clipBehavior;
  double itemExtent;
  DartObj prototypeItem;
  double autoScrollerVelocityScalar;
} ReorderableListViewObjSt;
typedef struct {
  int id;
} AnimatedListObjSt;
typedef struct {
  int id;
} SliverAnimatedListObjSt;
typedef struct {
  int id;
  char* semanticsTooltip;
  DartObj hoverDelay;
  DartObj touchDelay;
  DartObj dismissDelay;
  int enableTapToDismiss;
  int triggerMode;
  int enableFeedback;
  int ignorePointer;
  DartObj child;
} RawTooltipObjSt;
typedef struct {
  int id;
  int onUserTapAlwaysCalled;
  int behavior;
  DartObj child;
} TextSelectionGestureDetectorObjSt;
typedef struct {
  int id;
  char* forceErrorText;
  int enabled;
  int autovalidateMode;
  char* restorationId;
} TextFormFieldObjSt;
typedef struct {
  int id;
  DartObj action;
  DartObj child;
} ActionListenerObjSt;
typedef struct {
  int id;
  DartObj primaryAnchor;
  DartObj secondaryAnchor;
} TextSelectionToolbarAnchorsObjSt;
typedef struct {
  int id;
  TextSelectionToolbarAnchorsObjSt anchors;
} CupertinoAdaptiveTextSelectionToolbarObjSt;
typedef struct {
  int id;
  DartObj anchor;
} SpellCheckSuggestionsToolbarObjSt;
typedef struct {
  int id;
  DartObj gridDelegate;
} SliverAnimatedGridObjSt;
typedef struct {
  int id;
  DartObj gridDelegate;
} AnimatedGridObjSt;
typedef struct {
  int id;
  ButtonBarThemeDataObjSt data;
} ButtonBarThemeObjSt;
typedef struct {
  int id;
  DartObj delegate;
} CustomSingleChildLayoutObjSt;
typedef struct {
  int id;
  double order;
} NumericFocusOrderObjSt;
typedef struct {
  int id;
  DartObj order;
} FocusTraversalOrderObjSt;
typedef struct {
  int id;
  DartObj (*context)(void);
  int (*mounted)(void);
  void (*setState)(VoidCallbackFFI fn);
  DartObj (*widget)(void);
} SubStateObjSt;
typedef struct {
  int id;
} SubStatefulWidgetObjSt;
typedef struct {
  int id;
} SubStatelessWidgetObjSt;
typedef struct {
  int id;
  DartObj (*context)(void);
  int (*mounted)(void);
  void (*setState)(VoidCallbackFFI fn);
  DartObj (*widget)(void);
} SubAnimatedStateObjSt;
