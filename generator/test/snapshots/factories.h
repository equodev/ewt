typedef struct {
  DartObj (*showDialog)(DartObj context, WidgetBuilderFFI builder, int* barrierDismissible, DartObj* barrierColor, char* barrierLabel, int* useSafeArea, int* useRootNavigator, DartObj* anchorPoint, int* traversalEdgeBehavior, int* fullscreenDialog, int* requestFocus);
  DartObj (*showDatePicker)(DartObj context, DartObj* initialDate, DartObj firstDate, DartObj lastDate, DartObj* currentDate, int* initialEntryMode, SelectableDayPredicateFFI* selectableDayPredicate, char* helpText, char* cancelText, char* confirmText, int* barrierDismissible, DartObj* barrierColor, char* barrierLabel, int* useRootNavigator, int* textDirection, TransitionBuilderFFI* builder, int* initialDatePickerMode, char* errorFormatText, char* errorInvalidText, char* fieldHintText, char* fieldLabelText, DartObj* anchorPoint, ValueChangedForDatePickerEntryModeFFI* onDatePickerModeChange, DartObj* switchToInputEntryModeIcon, DartObj* switchToCalendarEntryModeIcon);
  DartObj (*showTimePicker)(DartObj context, DartObj initialTime, TransitionBuilderFFI* builder, int* barrierDismissible, DartObj* barrierColor, char* barrierLabel, int* useRootNavigator, int* initialEntryMode, char* cancelText, char* confirmText, char* helpText, char* errorInvalidText, char* hourLabelText, char* minuteLabelText, EntryModeChangeCallbackFFI* onEntryModeChanged, DartObj* anchorPoint, int* orientation, DartObj* switchToInputEntryModeIcon, DartObj* switchToTimerEntryModeIcon, int* emptyInitialInput);
  DartObj (*showDateRangePicker)(DartObj context, DartObj firstDate, DartObj lastDate, DartObj* currentDate, int* initialEntryMode, char* helpText, char* cancelText, char* confirmText, char* saveText, char* errorFormatText, char* errorInvalidText, char* errorInvalidRangeText, char* fieldStartHintText, char* fieldEndHintText, char* fieldStartLabelText, char* fieldEndLabelText, int* barrierDismissible, DartObj* barrierColor, char* barrierLabel, int* useRootNavigator, int* textDirection, TransitionBuilderFFI* builder, DartObj* anchorPoint, DartObj* switchToInputEntryModeIcon, DartObj* switchToCalendarEntryModeIcon, SelectableDayForRangePredicateFFI* selectableDayPredicate);
  char* (*widgetTypeOf)(int id);
  struct TextStyleSt {
    TextStyleObjSt (*textStyle)(int* inherit, DartObj* color, DartObj* backgroundColor, double* fontSize, DartObj* fontWeight, int* fontStyle, double* letterSpacing, double* wordSpacing, int* textBaseline, double* height, int* leadingDistribution, ArrayC* shadows, DartObj* decoration, DartObj* decorationColor, int* decorationStyle, double* decorationThickness, char* debugLabel, char* fontFamily, char*** fontFamilyFallback, char* package, int* overflow);
    TextStyleObjSt (*lerp)(DartObj a, DartObj b, double t);
  } textStyle;

  struct ColorSt {
    DartObj (*color)(int value);
    DartObj (*from)(double alpha, double red, double green, double blue, int* colorSpace);
    DartObj (*fromARGB)(int a, int r, int g, int b);
    DartObj (*fromRGBO)(int r, int g, int b, double opacity);
    DartObj (*lerp)(DartObj x, DartObj y, double t);
    DartObj (*alphaBlend)(DartObj foreground, DartObj background);
    int (*getAlphaFromOpacity)(double opacity);
  } color;

  struct OffsetSt {
    DartObj (*offset)(double dx, double dy);
    DartObj (*fromDirection)(double direction, double* distance);
    DartObj (*lerp)(DartObj a, DartObj b, double t);
    double (*dx)(DartObj self);
    double (*dy)(DartObj self);
  } offset;

  struct FutureSt {
    void (*then)(DartObj self, FutureThenCallbackForObjectOptFFI onValue);
  } future;

  struct DateTimeSt {
    DartObj (*dateTime)(int year, int* month, int* day, int* hour, int* minute, int* second, int* millisecond, int* microsecond);
    DartObj (*utc)(int year, int* month, int* day, int* hour, int* minute, int* second, int* millisecond, int* microsecond);
    DartObj (*now)(void);
    DartObj (*timestamp)(void);
    DartObj (*fromMillisecondsSinceEpoch)(int millisecondsSinceEpoch, int* isUtc);
    DartObj (*fromMicrosecondsSinceEpoch)(int microsecondsSinceEpoch, int* isUtc);
    DartObj (*parse)(char* formattedString);
    DartObj (*tryParse)(char* formattedString);
    int (*year)(DartObj self);
    int (*month)(DartObj self);
    int (*day)(DartObj self);
    int (*hour)(DartObj self);
    int (*minute)(DartObj self);
    int (*second)(DartObj self);
    int (*millisecondsSinceEpoch)(DartObj self);
  } dateTime;

  struct IconSt {
    IconObjSt (*icon)(DartObj icon, double* size, double* fill, double* weight, double* grade, double* opticalSize, DartObj* color, ArrayC* shadows, char* semanticLabel, int* textDirection, int* applyTextScaling, int* blendMode, DartObj* fontWeight);
  } icon;

  struct TimeOfDaySt {
    TimeOfDayObjSt (*timeOfDay)(int hour, int minute);
    TimeOfDayObjSt (*fromDateTime)(DartObj time);
    TimeOfDayObjSt (*now)(void);
  } timeOfDay;

  struct FontWeightSt {
    DartObj (*fontWeight)(int value);
    DartObj (*lerp)(DartObj a, DartObj b, double t);
  } fontWeight;

  struct ShadowSt {
    DartObj (*shadow)(DartObj* color, DartObj* offset, double* blurRadius);
    double (*convertRadiusToSigma)(double radius);
    DartObj (*lerp)(DartObj a, DartObj b, double t);
  } shadow;

  struct TextDecorationSt {
    DartObj (*combine)(ArrayC decorations);
    DartObj none;
    DartObj underline;
    DartObj overline;
    DartObj lineThrough;
  } textDecoration;

  struct IconDataSt {
    IconDataObjSt (*iconData)(int codePoint, char* fontFamily, char* fontPackage, int* matchTextDirection, char*** fontFamilyFallback);
  } iconData;

  struct TextSt {
    TextObjSt (*text)(char* data, DartObj* style, int* textAlign, int* textDirection, int* softWrap, int* overflow, double* textScaleFactor, int* maxLines, char* semanticsLabel, char* semanticsIdentifier, int* textWidthBasis, int* hyphens, DartObj* selectionColor);
    TextObjSt (*rich)(DartObj textSpan, DartObj* style, int* textAlign, int* textDirection, int* softWrap, int* overflow, double* textScaleFactor, int* maxLines, char* semanticsLabel, char* semanticsIdentifier, int* textWidthBasis, int* hyphens, DartObj* selectionColor);
  } text;

  struct TextSpanSt {
    TextSpanObjSt (*textSpan)(char* text, ArrayC* children, DartObj* style, PointerEnterEventListenerFFI* onEnter, PointerExitEventListenerFFI* onExit, char* semanticsLabel, char* semanticsIdentifier, int* spellOut);
  } textSpan;

  struct PointerEnterEventSt {
    PointerEnterEventObjSt (*pointerEnterEvent)(int* viewId, DartObj* timeStamp, int* pointer, int* kind, int* device, DartObj* position, DartObj* delta, int* buttons, int* obscured, double* pressureMin, double* pressureMax, double* distance, double* distanceMax, double* size, double* radiusMajor, double* radiusMinor, double* radiusMin, double* radiusMax, double* orientation, double* tilt, int* down, int* synthesized, int* embedderId);
    PointerEnterEventObjSt (*fromMouseEvent)(DartObj event);
  } pointerEnterEvent;

  struct PointerExitEventSt {
    PointerExitEventObjSt (*pointerExitEvent)(int* viewId, DartObj* timeStamp, int* kind, int* pointer, int* device, DartObj* position, DartObj* delta, int* buttons, int* obscured, double* pressureMin, double* pressureMax, double* distance, double* distanceMax, double* size, double* radiusMajor, double* radiusMinor, double* radiusMin, double* radiusMax, double* orientation, double* tilt, int* down, int* synthesized, int* embedderId);
    PointerExitEventObjSt (*fromMouseEvent)(DartObj event);
  } pointerExitEvent;

  struct DurationSt {
    DartObj (*duration)(int* days, int* hours, int* minutes, int* seconds, int* milliseconds, int* microseconds);
  } duration;

  struct PointerEventSt {
    DartObj (*position)(DartObj self);
    DartObj (*delta)(DartObj self);
    int (*pointer)(DartObj self);
    int (*buttons)(DartObj self);
    int (*down)(DartObj self);
    double (*pressure)(DartObj self);
    double (*distance)(DartObj self);
    double (*size)(DartObj self);
  } pointerEvent;

  struct RichTextSt {
    RichTextObjSt (*richText)(DartObj text, int* textAlign, int* textDirection, int* softWrap, int* overflow, double* textScaleFactor, int* maxLines, int* textWidthBasis, int* hyphens, DartObj* selectionColor);
  } richText;

  struct CenterSt {
    CenterObjSt (*center)(double* widthFactor, double* heightFactor, DartObj* child);
  } center;

  struct AlignSt {
    AlignObjSt (*align)(DartObj* alignment, double* widthFactor, double* heightFactor, DartObj* child);
  } align;

  struct ColumnSt {
    ColumnObjSt (*column)(int* mainAxisAlignment, int* mainAxisSize, int* crossAxisAlignment, int* textDirection, int* verticalDirection, int* textBaseline, double* spacing, ArrayC* children);
  } column;

  struct FlexSt {
    FlexObjSt (*flex)(int direction, int* mainAxisAlignment, int* mainAxisSize, int* crossAxisAlignment, int* textDirection, int* verticalDirection, int* textBaseline, int* clipBehavior, double* spacing, ArrayC* children);
  } flex;

  struct RowSt {
    RowObjSt (*row)(int* mainAxisAlignment, int* mainAxisSize, int* crossAxisAlignment, int* textDirection, int* verticalDirection, int* textBaseline, double* spacing, ArrayC* children);
  } row;

  struct EwtGraphViewSt {
    EwtGraphViewObjSt (*ewtGraphView)(ArrayC nodes, char* edges, char* positions, VoidCallbackcharPtrFFI* onNodeMoved, double* nodeWidth, double* nodeHeight);
  } ewtGraphView;

  struct EwtMapViewSt {
    EwtMapViewObjSt (*ewtMapView)(ArrayC markers, char* markerCoords, char* tileUrl, char* camera, VoidCallbackcharPtrFFI* onCameraMoved, VoidCallbackcharPtrFFI* onMarkerTap, VoidCallbackcharPtrFFI* onFeatureTap, char* polygons, char* polylines, VoidCallbackcharPtrFFI* onMapTap, int* selected, char* geojson, double* minZoom, double* maxZoom);
  } ewtMapView;

  struct EwtValueSt {
    DartObj (*ewtValue)(char* text);
    char* (*text)(DartObj self);
  } ewtValue;

  struct TransformSt {
    TransformObjSt (*rotate)(double angle, DartObj* origin, DartObj* alignment, int* transformHitTests, int* filterQuality, DartObj* child);
    TransformObjSt (*translate)(DartObj offset, int* transformHitTests, int* filterQuality, DartObj* child);
    TransformObjSt (*scale)(double* scale, double* scaleX, double* scaleY, DartObj* origin, DartObj* alignment, int* transformHitTests, int* filterQuality, DartObj* child);
    TransformObjSt (*flip)(int* flipX, int* flipY, DartObj* origin, int* transformHitTests, int* filterQuality, DartObj* child);
  } transform;

  struct OpacitySt {
    OpacityObjSt (*opacity)(double opacity, int* alwaysIncludeSemantics, DartObj* child);
  } opacity;

  struct StackSt {
    StackObjSt (*stack)(DartObj* alignment, int* textDirection, int* fit, int* clipBehavior, ArrayC* children);
  } stack;

  struct BoxConstraintsSt {
    BoxConstraintsObjSt (*boxConstraints)(double* minWidth, double* maxWidth, double* minHeight, double* maxHeight);
    BoxConstraintsObjSt (*tight)(DartObj size);
    BoxConstraintsObjSt (*tightFor)(double* width, double* height);
    BoxConstraintsObjSt (*tightForFinite)(double* width, double* height);
    BoxConstraintsObjSt (*loose)(DartObj size);
    BoxConstraintsObjSt (*expand)(double* width, double* height);
    BoxConstraintsObjSt (*lerp)(DartObj a, DartObj b, double t);
  } boxConstraints;

  struct SizeSt {
    DartObj (*size)(double width, double height);
    DartObj (*copy)(DartObj source);
    DartObj (*square)(double dimension);
    DartObj (*fromWidth)(double width);
    DartObj (*fromHeight)(double height);
    DartObj (*fromRadius)(double radius);
    DartObj (*lerp)(DartObj a, DartObj b, double t);
    double (*width)(DartObj self);
    double (*height)(DartObj self);
  } size;

  struct ContainerSt {
    ContainerObjSt (*container)(DartObj* alignment, DartObj* padding, DartObj* color, int* isAntiAlias, DartObj* decoration, DartObj* foregroundDecoration, double* width, double* height, DartObj* constraints, DartObj* margin, DartObj* transformAlignment, DartObj* child, int* clipBehavior);
  } container;

  struct EdgeInsetsGeometrySt {
    DartObj infinity;
  } edgeInsetsGeometry;

  struct StackParentDataSt {
    DartObj (*stackParentData)(void);
  } stackParentData;

  struct BoxParentDataSt {
    DartObj (*boxParentData)(void);
  } boxParentData;

  struct ParentDataSt {
    DartObj (*parentData)(void);
  } parentData;

  struct FlexParentDataSt {
    DartObj (*flexParentData)(void);
  } flexParentData;

  struct PositionedSt {
    PositionedObjSt (*positioned)(double* left, double* top, double* right, double* bottom, double* width, double* height, DartObj child);
    PositionedObjSt (*fill)(double* left, double* top, double* right, double* bottom, DartObj child);
    PositionedObjSt (*directional)(int textDirection, double* start, double* top, double* end, double* bottom, double* width, double* height, DartObj child);
  } positioned;

  struct BoxDecorationSt {
    BoxDecorationObjSt (*boxDecoration)(DartObj* color, DartObj* border, DartObj* borderRadius, ArrayC* boxShadow, int* backgroundBlendMode, int* shape);
    BoxDecorationObjSt (*lerp)(DartObj a, DartObj b, double t);
  } boxDecoration;

  struct BoxShadowSt {
    BoxShadowObjSt (*boxShadow)(DartObj* color, DartObj* offset, double* blurRadius, double* spreadRadius, int* blurStyle);
    BoxShadowObjSt (*lerp)(DartObj a, DartObj b, double t);
  } boxShadow;

  struct RadiusSt {
    DartObj (*circular)(double radius);
    DartObj (*elliptical)(double x, double y);
    DartObj (*lerp)(DartObj a, DartObj b, double t);
  } radius;

  struct BorderRadiusSt {
    BorderRadiusObjSt (*all)(DartObj radius);
    BorderRadiusObjSt (*circular)(double radius);
    BorderRadiusObjSt (*vertical)(DartObj* top, DartObj* bottom);
    BorderRadiusObjSt (*horizontal)(DartObj* left, DartObj* right);
    BorderRadiusObjSt (*only)(DartObj* topLeft, DartObj* topRight, DartObj* bottomLeft, DartObj* bottomRight);
    BorderRadiusObjSt (*lerp)(DartObj a, DartObj b, double t);
  } borderRadius;

  struct PaddingSt {
    PaddingObjSt (*padding)(DartObj padding, DartObj* child);
  } padding;

  struct EdgeInsetsSt {
    EdgeInsetsObjSt (*fromLTRB)(double left, double top, double right, double bottom);
    EdgeInsetsObjSt (*all)(double value);
    EdgeInsetsObjSt (*only)(double* left, double* top, double* right, double* bottom);
    EdgeInsetsObjSt (*symmetric)(double* vertical, double* horizontal);
    EdgeInsetsObjSt (*lerp)(DartObj a, DartObj b, double t);
  } edgeInsets;

  struct BorderSideSt {
    BorderSideObjSt (*borderSide)(DartObj* color, double* width, int* style, double* strokeAlign);
    BorderSideObjSt (*merge)(DartObj a, DartObj b);
    int (*canMerge)(DartObj a, DartObj b);
    BorderSideObjSt (*lerp)(DartObj a, DartObj b, double t);
  } borderSide;

  struct BorderSt {
    BorderObjSt (*border)(DartObj* top, DartObj* right, DartObj* bottom, DartObj* left);
    BorderObjSt (*fromBorderSide)(DartObj side);
    BorderObjSt (*symmetric)(DartObj* vertical, DartObj* horizontal);
    BorderObjSt (*all)(DartObj* color, double* width, int* style, double* strokeAlign);
    BorderObjSt (*merge)(DartObj a, DartObj b);
    BorderObjSt (*lerp)(DartObj a, DartObj b, double t);
  } border;

  struct RoundedRectangleBorderSt {
    RoundedRectangleBorderObjSt (*roundedRectangleBorder)(DartObj* side, DartObj* borderRadius);
  } roundedRectangleBorder;

  struct AnimationControllerSt {
    DartObj (*animationController)(double* value, DartObj* duration, DartObj* reverseDuration, char* debugLabel, double* lowerBound, double* upperBound, int* animationBehavior, DartObj vsync);
    DartObj (*unbounded)(double* value, DartObj* duration, DartObj* reverseDuration, char* debugLabel, DartObj vsync, int* animationBehavior);
    DartObj (*forward)(DartObj self);
    DartObj (*reverse)(DartObj self);
    DartObj (*repeat)(DartObj self);
    DartObj (*toggle)(DartObj self);
    DartObj (*fling)(DartObj self, double velocity);
    DartObj (*animateTo)(DartObj self, double target, DartObj duration);
    DartObj (*animateBack)(DartObj self, double target, DartObj duration);
    void (*stop)(DartObj self);
    void (*reset)(DartObj self);
    void (*setValue)(DartObj self, double v);
    void (*setDuration)(DartObj self, DartObj d);
    void (*setReverseDuration)(DartObj self, DartObj d);
  } animationController;

  struct AnimatedBuilderSt {
    AnimatedBuilderObjSt (*animatedBuilder)(DartObj animation, TransitionBuilderFFI builder, DartObj* child);
  } animatedBuilder;

  struct ListenableBuilderSt {
    ListenableBuilderObjSt (*listenableBuilder)(DartObj listenable, TransitionBuilderFFI builder, DartObj* child);
  } listenableBuilder;

  struct VelocitySt {
    VelocityObjSt (*velocity)(DartObj pixelsPerSecond);
  } velocity;

  struct TapDownDetailsSt {
    DartObj (*tapDownDetails)(DartObj* globalPosition, DartObj* localPosition, int* kind);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } tapDownDetails;

  struct TapUpDetailsSt {
    DartObj (*tapUpDetails)(DartObj* globalPosition, DartObj* localPosition, int kind);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } tapUpDetails;

  struct TapMoveDetailsSt {
    DartObj (*tapMoveDetails)(int kind, DartObj* globalPosition, DartObj* delta, DartObj* localPosition);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    DartObj (*delta)(DartObj self);
  } tapMoveDetails;

  struct TapDragDownDetailsSt {
    DartObj (*tapDragDownDetails)(DartObj globalPosition, DartObj localPosition, int* kind, int consecutiveTapCount);
  } tapDragDownDetails;

  struct TapDragUpDetailsSt {
    DartObj (*tapDragUpDetails)(DartObj globalPosition, DartObj localPosition, int kind, int consecutiveTapCount);
  } tapDragUpDetails;

  struct TapDragStartDetailsSt {
    DartObj (*tapDragStartDetails)(DartObj globalPosition, DartObj localPosition, DartObj* sourceTimeStamp, int* kind, int consecutiveTapCount);
  } tapDragStartDetails;

  struct TapDragUpdateDetailsSt {
    DartObj (*tapDragUpdateDetails)(DartObj globalPosition, DartObj localPosition, DartObj* sourceTimeStamp, DartObj* delta, double* primaryDelta, int* kind, DartObj offsetFromOrigin, DartObj localOffsetFromOrigin, int consecutiveTapCount);
  } tapDragUpdateDetails;

  struct TapDragEndDetailsSt {
    DartObj (*tapDragEndDetails)(DartObj* globalPosition, DartObj* localPosition, DartObj* velocity, double* primaryVelocity, int consecutiveTapCount);
  } tapDragEndDetails;

  struct LongPressDownDetailsSt {
    DartObj (*longPressDownDetails)(DartObj* globalPosition, DartObj* localPosition, int* kind);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } longPressDownDetails;

  struct LongPressStartDetailsSt {
    DartObj (*longPressStartDetails)(DartObj* globalPosition, DartObj* localPosition);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } longPressStartDetails;

  struct LongPressMoveUpdateDetailsSt {
    DartObj (*longPressMoveUpdateDetails)(DartObj* globalPosition, DartObj* localPosition, DartObj* offsetFromOrigin, DartObj* localOffsetFromOrigin);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    DartObj (*offsetFromOrigin)(DartObj self);
    DartObj (*localOffsetFromOrigin)(DartObj self);
  } longPressMoveUpdateDetails;

  struct LongPressEndDetailsSt {
    DartObj (*longPressEndDetails)(DartObj* globalPosition, DartObj* localPosition, DartObj* velocity);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    VelocityObjSt (*velocity)(DartObj self);
  } longPressEndDetails;

  struct DragDownDetailsSt {
    DartObj (*dragDownDetails)(DartObj* globalPosition, DartObj* localPosition);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } dragDownDetails;

  struct DragStartDetailsSt {
    DartObj (*dragStartDetails)(DartObj* globalPosition, DartObj* localPosition, DartObj* sourceTimeStamp, int* kind);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
  } dragStartDetails;

  struct DragUpdateDetailsSt {
    DartObj (*dragUpdateDetails)(DartObj globalPosition, DartObj* localPosition, DartObj* sourceTimeStamp, DartObj* delta, double* primaryDelta, int* kind);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    DartObj (*delta)(DartObj self);
  } dragUpdateDetails;

  struct DragEndDetailsSt {
    DartObj (*dragEndDetails)(DartObj* globalPosition, DartObj* localPosition, DartObj* velocity, double* primaryVelocity);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    VelocityObjSt (*velocity)(DartObj self);
  } dragEndDetails;

  struct ScaleStartDetailsSt {
    DartObj (*scaleStartDetails)(DartObj* focalPoint, DartObj* localFocalPoint, int* pointerCount, DartObj* sourceTimeStamp, int* kind);
    DartObj (*focalPoint)(DartObj self);
    DartObj (*localFocalPoint)(DartObj self);
    int (*pointerCount)(DartObj self);
  } scaleStartDetails;

  struct ScaleUpdateDetailsSt {
    DartObj (*scaleUpdateDetails)(DartObj* focalPoint, DartObj* localFocalPoint, double* scale, double* horizontalScale, double* verticalScale, double* rotation, int* pointerCount, DartObj* focalPointDelta, DartObj* sourceTimeStamp);
    DartObj (*focalPoint)(DartObj self);
    DartObj (*localFocalPoint)(DartObj self);
    DartObj (*focalPointDelta)(DartObj self);
    double (*scale)(DartObj self);
    double (*horizontalScale)(DartObj self);
    double (*verticalScale)(DartObj self);
    double (*rotation)(DartObj self);
    int (*pointerCount)(DartObj self);
  } scaleUpdateDetails;

  struct ScaleEndDetailsSt {
    DartObj (*scaleEndDetails)(DartObj* velocity, double* scaleVelocity, int* pointerCount);
    VelocityObjSt (*velocity)(DartObj self);
    double (*scaleVelocity)(DartObj self);
    int (*pointerCount)(DartObj self);
  } scaleEndDetails;

  struct ForcePressDetailsSt {
    DartObj (*forcePressDetails)(DartObj globalPosition, DartObj* localPosition, double pressure);
    DartObj (*globalPosition)(DartObj self);
    DartObj (*localPosition)(DartObj self);
    double (*pressure)(DartObj self);
  } forcePressDetails;

  struct DraggableDetailsSt {
    DartObj (*draggableDetails)(int* wasAccepted, DartObj velocity, DartObj offset);
    int (*wasAccepted)(DartObj self);
    VelocityObjSt (*velocity)(DartObj self);
    DartObj (*offset)(DartObj self);
  } draggableDetails;

  struct DragTargetDetailsSt {
    DartObj (*dragTargetDetails)(DartObj data, DartObj offset);
  } dragTargetDetails;

  struct PointerDownEventSt {
    PointerDownEventObjSt (*pointerDownEvent)(int* viewId, DartObj* timeStamp, int* pointer, int* kind, int* device, DartObj* position, int* buttons, int* obscured, double* pressure, double* pressureMin, double* pressureMax, double* distanceMax, double* size, double* radiusMajor, double* radiusMinor, double* radiusMin, double* radiusMax, double* orientation, double* tilt, int* embedderId);
  } pointerDownEvent;

  struct PointerUpEventSt {
    PointerUpEventObjSt (*pointerUpEvent)(int* viewId, DartObj* timeStamp, int* pointer, int* kind, int* device, DartObj* position, int* buttons, int* obscured, double* pressure, double* pressureMin, double* pressureMax, double* distance, double* distanceMax, double* size, double* radiusMajor, double* radiusMinor, double* radiusMin, double* radiusMax, double* orientation, double* tilt, int* embedderId);
  } pointerUpEvent;

  struct PointerHoverEventSt {
    PointerHoverEventObjSt (*pointerHoverEvent)(int* viewId, DartObj* timeStamp, int* kind, int* pointer, int* device, DartObj* position, DartObj* delta, int* buttons, int* obscured, double* pressureMin, double* pressureMax, double* distance, double* distanceMax, double* size, double* radiusMajor, double* radiusMinor, double* radiusMin, double* radiusMax, double* orientation, double* tilt, int* synthesized, int* embedderId);
  } pointerHoverEvent;

  struct CubicSt {
    CubicObjSt (*cubic)(double a, double b, double c, double d);
  } cubic;

  struct ThreePointCubicSt {
    ThreePointCubicObjSt (*threePointCubic)(DartObj a1, DartObj b1, DartObj midpoint, DartObj a2, DartObj b2);
  } threePointCubic;

  struct ElasticOutCurveSt {
    ElasticOutCurveObjSt (*elasticOutCurve)(double* period);
  } elasticOutCurve;

  struct ElasticInCurveSt {
    ElasticInCurveObjSt (*elasticInCurve)(double* period);
  } elasticInCurve;

  struct ElasticInOutCurveSt {
    ElasticInOutCurveObjSt (*elasticInOutCurve)(double* period);
  } elasticInOutCurve;

  struct CurvesSt {
    DartObj linear;
    DartObj decelerate;
    DartObj bounceIn;
    DartObj bounceOut;
    DartObj bounceInOut;
  } curves;

  struct CurvedAnimationSt {
    DartObj (*curvedAnimation)(DartObj parent, DartObj curve, DartObj* reverseCurve);
  } curvedAnimation;

  struct SizedBoxSt {
    SizedBoxObjSt (*sizedBox)(double* width, double* height, DartObj* child);
    SizedBoxObjSt (*expand)(DartObj* child);
    SizedBoxObjSt (*shrink)(DartObj* child);
    SizedBoxObjSt (*fromSize)(DartObj* child, DartObj* size);
    SizedBoxObjSt (*square)(DartObj* child, double* dimension);
  } sizedBox;

  struct AlignmentSt {
    AlignmentObjSt (*alignment)(double x, double y);
    AlignmentObjSt (*lerp)(DartObj a, DartObj b, double t);
  } alignment;

  struct AlignmentDirectionalSt {
    AlignmentDirectionalObjSt (*alignmentDirectional)(double start, double y);
    AlignmentDirectionalObjSt (*lerp)(DartObj a, DartObj b, double t);
  } alignmentDirectional;

  struct MouseRegionSt {
    MouseRegionObjSt (*mouseRegion)(PointerEnterEventListenerFFI* onEnter, PointerExitEventListenerFFI* onExit, PointerHoverEventListenerFFI* onHover, int* opaque, int* hitTestBehavior, DartObj* child);
  } mouseRegion;

  struct ExpandedSt {
    ExpandedObjSt (*expanded)(int* flex, DartObj child);
  } expanded;

  struct FlexibleSt {
    FlexibleObjSt (*flexible)(int* flex, int* fit, DartObj child);
  } flexible;

  struct SafeAreaSt {
    SafeAreaObjSt (*safeArea)(int* left, int* top, int* right, int* bottom, DartObj* minimum, int* maintainBottomViewPadding, DartObj child);
  } safeArea;

  struct RotationTransitionSt {
    RotationTransitionObjSt (*rotationTransition)(DartObj turns, DartObj* alignment, int* filterQuality, DartObj* child);
  } rotationTransition;

  struct FadeTransitionSt {
    FadeTransitionObjSt (*fadeTransition)(DartObj opacity, int* alwaysIncludeSemantics, DartObj* child);
  } fadeTransition;

  struct ScaleTransitionSt {
    ScaleTransitionObjSt (*scaleTransition)(DartObj scale, DartObj* alignment, int* filterQuality, DartObj* child);
  } scaleTransition;

  struct AspectRatioSt {
    AspectRatioObjSt (*aspectRatio)(double aspectRatio, DartObj* child);
  } aspectRatio;

  struct ClipOvalSt {
    ClipOvalObjSt (*clipOval)(int* clipBehavior, DartObj* child);
  } clipOval;

  struct ClipRRectSt {
    ClipRRectObjSt (*clipRRect)(DartObj* borderRadius, int* clipBehavior, DartObj* child);
  } clipRRect;

  struct ClipRectSt {
    ClipRectObjSt (*clipRect)(int* clipBehavior, DartObj* child);
  } clipRect;

  struct ClipRSuperellipseSt {
    ClipRSuperellipseObjSt (*clipRSuperellipse)(DartObj* borderRadius, int* clipBehavior, DartObj* child);
  } clipRSuperellipse;

  struct ColoredBoxSt {
    ColoredBoxObjSt (*coloredBox)(DartObj color, int* isAntiAlias, DartObj* child);
  } coloredBox;

  struct ConstrainedBoxSt {
    ConstrainedBoxObjSt (*constrainedBox)(DartObj constraints, DartObj* child);
  } constrainedBox;

  struct DecoratedBoxSt {
    DecoratedBoxObjSt (*decoratedBox)(DartObj decoration, int* position, DartObj* child);
  } decoratedBox;

  struct FittedBoxSt {
    FittedBoxObjSt (*fittedBox)(int* fit, DartObj* alignment, int* clipBehavior, DartObj* child);
  } fittedBox;

  struct FractionallySizedBoxSt {
    FractionallySizedBoxObjSt (*fractionallySizedBox)(DartObj* alignment, double* widthFactor, double* heightFactor, DartObj* child);
  } fractionallySizedBox;

  struct IntrinsicHeightSt {
    IntrinsicHeightObjSt (*intrinsicHeight)(DartObj* child);
  } intrinsicHeight;

  struct IntrinsicWidthSt {
    IntrinsicWidthObjSt (*intrinsicWidth)(double* stepWidth, double* stepHeight, DartObj* child);
  } intrinsicWidth;

  struct LimitedBoxSt {
    LimitedBoxObjSt (*limitedBox)(double* maxWidth, double* maxHeight, DartObj* child);
  } limitedBox;

  struct PlaceholderSt {
    PlaceholderObjSt (*placeholder)(DartObj* color, double* strokeWidth, double* fallbackWidth, double* fallbackHeight, DartObj* child);
  } placeholder;

  struct SpacerSt {
    SpacerObjSt (*spacer)(int* flex);
  } spacer;

  struct VisibilitySt {
    VisibilityObjSt (*visibility)(DartObj child, DartObj* replacement, int* visible, int* maintainState, int* maintainAnimation, int* maintainSize, int* maintainSemantics, int* maintainInteractivity, int* maintainFocusability);
    VisibilityObjSt (*maintain)(DartObj child, int* visible);
    int (*of)(DartObj context);
  } visibility;

  struct RotatedBoxSt {
    RotatedBoxObjSt (*rotatedBox)(int quarterTurns, DartObj* child);
  } rotatedBox;

  struct BaselineSt {
    BaselineObjSt (*baseline)(double baseline, int baselineType, DartObj* child);
  } baseline;

  struct DefaultTextStyleSt {
    DefaultTextStyleObjSt (*defaultTextStyle)(DartObj style, int* textAlign, int* softWrap, int* overflow, int* maxLines, int* textWidthBasis, DartObj child);
    DefaultTextStyleObjSt (*fallback)(void);
    DartObj (*merge)(DartObj* style, int* textAlign, int* softWrap, int* overflow, int* maxLines, int* textWidthBasis, DartObj child);
    DefaultTextStyleObjSt (*of)(DartObj context);
  } defaultTextStyle;

  struct DirectionalitySt {
    DirectionalityObjSt (*directionality)(int textDirection, DartObj child);
    int (*of)(DartObj context);
    int (*maybeOf)(DartObj context);
  } directionality;

  struct OverflowBoxSt {
    OverflowBoxObjSt (*overflowBox)(DartObj* alignment, double* minWidth, double* maxWidth, double* minHeight, double* maxHeight, int* fit, DartObj* child);
  } overflowBox;

  struct AbsorbPointerSt {
    AbsorbPointerObjSt (*absorbPointer)(int* absorbing, DartObj* child);
  } absorbPointer;

  struct IgnorePointerSt {
    IgnorePointerObjSt (*ignorePointer)(int* ignoring, DartObj* child);
  } ignorePointer;

  struct RepaintBoundarySt {
    RepaintBoundaryObjSt (*repaintBoundary)(DartObj* child);
    RepaintBoundaryObjSt (*wrap)(DartObj child, int childIndex);
  } repaintBoundary;

  struct FractionalTranslationSt {
    FractionalTranslationObjSt (*fractionalTranslation)(DartObj translation, int* transformHitTests, DartObj* child);
  } fractionalTranslation;

  struct UnconstrainedBoxSt {
    UnconstrainedBoxObjSt (*unconstrainedBox)(DartObj* child, int* textDirection, DartObj* alignment, int* constrainedAxis, int* clipBehavior);
  } unconstrainedBox;

  struct FlutterLogoSt {
    FlutterLogoObjSt (*flutterLogo)(double* size, DartObj* textColor, int* style, DartObj* duration, DartObj* curve);
  } flutterLogo;

  struct PhysicalModelSt {
    PhysicalModelObjSt (*physicalModel)(int* shape, int* clipBehavior, DartObj* borderRadius, double* elevation, DartObj color, DartObj* shadowColor, DartObj* child);
  } physicalModel;

  struct BannerSt {
    BannerObjSt (*banner)(DartObj* child, char* message, int* textDirection, int location, int* layoutDirection, DartObj* color, DartObj* shadow);
  } banner;

  struct AnimatedContainerSt {
    AnimatedContainerObjSt (*animatedContainer)(DartObj* alignment, DartObj* padding, DartObj* color, DartObj* decoration, DartObj* foregroundDecoration, double* width, double* height, DartObj* constraints, DartObj* margin, DartObj* transformAlignment, DartObj* child, int* clipBehavior, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedContainer;

  struct AnimatedOpacitySt {
    AnimatedOpacityObjSt (*animatedOpacity)(DartObj* child, double opacity, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd, int* alwaysIncludeSemantics);
  } animatedOpacity;

  struct AnimatedPaddingSt {
    AnimatedPaddingObjSt (*animatedPadding)(DartObj padding, DartObj* child, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedPadding;

  struct AnimatedAlignSt {
    AnimatedAlignObjSt (*animatedAlign)(DartObj alignment, DartObj* child, double* heightFactor, double* widthFactor, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedAlign;

  struct ListViewSt {
    ListViewObjSt (*listView)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, double* itemExtent, DartObj* prototypeItem, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, ArrayC* children, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
    ListViewObjSt (*builder)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, double* itemExtent, DartObj* prototypeItem, NullableIndexedWidgetBuilderFFI itemBuilder, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
    ListViewObjSt (*separated)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, NullableIndexedWidgetBuilderFFI itemBuilder, IndexedWidgetBuilderFFI separatorBuilder, int itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
  } listView;

  struct GridViewSt {
    GridViewObjSt (*gridView)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, DartObj gridDelegate, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, ArrayC* children, int* semanticChildCount, int* dragStartBehavior, int* clipBehavior, int* keyboardDismissBehavior, char* restorationId, int* hitTestBehavior);
    GridViewObjSt (*builder)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, DartObj gridDelegate, NullableIndexedWidgetBuilderFFI itemBuilder, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
    GridViewObjSt (*count)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, int crossAxisCount, double* mainAxisSpacing, double* crossAxisSpacing, double* childAspectRatio, double* mainAxisExtent, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, ArrayC* children, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
    GridViewObjSt (*extent)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, double maxCrossAxisExtent, double* mainAxisSpacing, double* crossAxisSpacing, double* childAspectRatio, double* mainAxisExtent, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, double* cacheExtent, ArrayC* children, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
  } gridView;

  struct PageViewSt {
    PageViewObjSt (*pageView)(int* scrollDirection, int* reverse, int* pageSnapping, ValueChangedForIntFFI* onPageChanged, ArrayC* children, int* dragStartBehavior, int* allowImplicitScrolling, char* restorationId, int* clipBehavior, int* hitTestBehavior, int* padEnds);
    PageViewObjSt (*builder)(int* scrollDirection, int* reverse, int* pageSnapping, ValueChangedForIntFFI* onPageChanged, NullableIndexedWidgetBuilderFFI itemBuilder, int* itemCount, int* dragStartBehavior, int* allowImplicitScrolling, char* restorationId, int* clipBehavior, int* hitTestBehavior, int* padEnds);
  } pageView;

  struct ListWheelScrollViewSt {
    ListWheelScrollViewObjSt (*listWheelScrollView)(double* diameterRatio, double* perspective, double* offAxisFraction, int* useMagnifier, double* magnification, double* overAndUnderCenterOpacity, double itemExtent, double* squeeze, ValueChangedForIntFFI* onSelectedItemChanged, int* renderChildrenOutsideViewport, int* clipBehavior, int* hitTestBehavior, char* restorationId, int* dragStartBehavior, int* changeReportingBehavior, ArrayC children);
  } listWheelScrollView;

  struct AnimatedSizeSt {
    AnimatedSizeObjSt (*animatedSize)(DartObj* child, DartObj* alignment, DartObj* curve, DartObj duration, DartObj* reverseDuration, int* clipBehavior, VoidCallbackFFI* onEnd);
  } animatedSize;

  struct AnimatedScaleSt {
    AnimatedScaleObjSt (*animatedScale)(DartObj* child, double scale, DartObj* alignment, int* filterQuality, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedScale;

  struct AnimatedRotationSt {
    AnimatedRotationObjSt (*animatedRotation)(DartObj* child, double turns, DartObj* alignment, int* filterQuality, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedRotation;

  struct AnimatedSlideSt {
    AnimatedSlideObjSt (*animatedSlide)(DartObj* child, DartObj offset, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedSlide;

  struct AnimatedCrossFadeSt {
    AnimatedCrossFadeObjSt (*animatedCrossFade)(DartObj firstChild, DartObj secondChild, DartObj* firstCurve, DartObj* secondCurve, DartObj* sizeCurve, DartObj* alignment, int crossFadeState, DartObj duration, DartObj* reverseDuration, int* excludeBottomFocus, int* clipBehavior, VoidCallbackFFI* onEnd);
  } animatedCrossFade;

  struct SlideTransitionSt {
    SlideTransitionObjSt (*slideTransition)(DartObj position, int* transformHitTests, int* textDirection, DartObj* child);
  } slideTransition;

  struct SizeTransitionSt {
    SizeTransitionObjSt (*sizeTransition)(int* axis, DartObj sizeFactor, double* axisAlignment, DartObj* alignment, double* fixedCrossAxisSizeFactor, DartObj* child);
  } sizeTransition;

  struct IndexedStackSt {
    IndexedStackObjSt (*indexedStack)(DartObj* alignment, int* textDirection, int* clipBehavior, int* sizing, int* index, ArrayC* children);
  } indexedStack;

  struct InteractiveViewerSt {
    InteractiveViewerObjSt (*interactiveViewer)(int* clipBehavior, int* panAxis, DartObj* boundaryMargin, int* constrained, double* maxScale, double* minScale, double* interactionEndFrictionCoefficient, GestureScaleEndCallbackFFI* onInteractionEnd, GestureScaleStartCallbackFFI* onInteractionStart, GestureScaleUpdateCallbackFFI* onInteractionUpdate, int* panEnabled, int* scaleEnabled, double* scaleFactor, DartObj* alignment, int* trackpadScrollCausesScale, DartObj child);
  } interactiveViewer;

  struct DraggableSt {
    DraggableObjSt (*draggable)(DartObj child, DartObj feedback, DartObj* data, int* axis, DartObj* childWhenDragging, DartObj* feedbackOffset, DragAnchorStrategyFFI* dragAnchorStrategy, int* affinity, int* maxSimultaneousDrags, VoidCallbackFFI* onDragStarted, DragUpdateCallbackFFI* onDragUpdate, DraggableCanceledCallbackFFI* onDraggableCanceled, DragEndCallbackFFI* onDragEnd, VoidCallbackFFI* onDragCompleted, int* ignoringFeedbackSemantics, int* ignoringFeedbackPointer, int* rootOverlay, int* hitTestBehavior, AllowedButtonsFilterFFI* allowedButtonsFilter);
  } draggable;

  struct DragTargetSt {
    DragTargetObjSt (*dragTarget)(DragTargetBuilderForTFFI builder, DragTargetWillAcceptForTFFI* onWillAccept, DragTargetWillAcceptWithDetailsForTFFI* onWillAcceptWithDetails, DragTargetAcceptForTFFI* onAccept, DragTargetAcceptWithDetailsForTFFI* onAcceptWithDetails, DragTargetLeaveForTFFI* onLeave, DragTargetMoveForTFFI* onMove, int* hitTestBehavior);
  } dragTarget;

  struct HeroSt {
    HeroObjSt (*hero)(DartObj tag, HeroFlightShuttleBuilderFFI* flightShuttleBuilder, HeroPlaceholderBuilderFFI* placeholderBuilder, int* transitionOnUserGestures, DartObj* curve, DartObj* reverseCurve, DartObj child);
  } hero;

  struct AnimatedSwitcherSt {
    AnimatedSwitcherObjSt (*animatedSwitcher)(DartObj* child, DartObj duration, DartObj* reverseDuration, DartObj* switchInCurve, DartObj* switchOutCurve, AnimatedSwitcherTransitionBuilderFFI* transitionBuilder, AnimatedSwitcherLayoutBuilderFFI* layoutBuilder);
    DartObj (*defaultTransitionBuilder)(DartObj child, DartObj animation);
    DartObj (*defaultLayoutBuilder)(DartObj currentChild, ArrayC previousChildren);
  } animatedSwitcher;

  struct ColorFilterSt {
    DartObj (*mode)(DartObj color, int blendMode);
    DartObj (*linearToSrgbGamma)(void);
    DartObj (*srgbToLinearGamma)(void);
    DartObj (*saturation)(double saturation);
  } colorFilter;

  struct BackdropFilterSt {
    BackdropFilterObjSt (*backdropFilter)(DartObj* filter, DartObj* child, int* blendMode, int* enabled);
    BackdropFilterObjSt (*grouped)(DartObj* filter, DartObj* child, int* blendMode, int* enabled);
  } backdropFilter;

  struct ImageFilterSt {
    DartObj (*blur)(double* sigmaX, double* sigmaY, int* tileMode);
    DartObj (*dilate)(double* radiusX, double* radiusY);
    DartObj (*erode)(double* radiusX, double* radiusY);
    DartObj (*compose)(DartObj outer, DartObj inner);
  } imageFilter;

  struct ColorFilteredSt {
    ColorFilteredObjSt (*colorFiltered)(DartObj colorFilter, DartObj* child);
  } colorFiltered;

  struct ImageFilteredSt {
    ImageFilteredObjSt (*imageFiltered)(DartObj imageFilter, DartObj* child, int* enabled);
  } imageFiltered;

  struct HeroModeSt {
    HeroModeObjSt (*heroMode)(DartObj child, int* enabled);
  } heroMode;

  struct BlockSemanticsSt {
    BlockSemanticsObjSt (*blockSemantics)(int* blocking, DartObj* child);
  } blockSemantics;

  struct MergeSemanticsSt {
    MergeSemanticsObjSt (*mergeSemantics)(DartObj* child);
  } mergeSemantics;

  struct ExcludeSemanticsSt {
    ExcludeSemanticsObjSt (*excludeSemantics)(int* excluding, DartObj* child);
  } excludeSemantics;

  struct IndexedSemanticsSt {
    IndexedSemanticsObjSt (*indexedSemantics)(int index, DartObj* child);
  } indexedSemantics;

  struct AutomaticKeepAliveSt {
    AutomaticKeepAliveObjSt (*automaticKeepAlive)(DartObj child);
  } automaticKeepAlive;

  struct SliverToBoxAdapterSt {
    SliverToBoxAdapterObjSt (*sliverToBoxAdapter)(DartObj* child);
  } sliverToBoxAdapter;

  struct ListBodySt {
    ListBodyObjSt (*listBody)(int* mainAxis, int* reverse, ArrayC* children);
  } listBody;

  struct TitleSt {
    TitleObjSt (*title)(char* title, DartObj color, DartObj child);
  } title;

  struct GridPaperSt {
    GridPaperObjSt (*gridPaper)(DartObj* color, double* interval, int* divisions, int* subdivisions, DartObj* child);
  } gridPaper;

  struct NavigationToolbarSt {
    NavigationToolbarObjSt (*navigationToolbar)(DartObj* leading, DartObj* middle, DartObj* trailing, int* centerMiddle, double* middleSpacing);
  } navigationToolbar;

  struct CheckedModeBannerSt {
    CheckedModeBannerObjSt (*checkedModeBanner)(DartObj child);
  } checkedModeBanner;

  struct IgnoreBaselineSt {
    IgnoreBaselineObjSt (*ignoreBaseline)(DartObj* child);
  } ignoreBaseline;

  struct TickerModeSt {
    TickerModeObjSt (*tickerMode)(int enabled, DartObj child, int* forceFrames);
    int (*of)(DartObj context);
    DartObj (*getNotifier)(DartObj context);
    DartObj (*getValuesNotifier)(DartObj context);
    DartObj (*merge)(int* enabled, int* forceFrames, DartObj child);
  } tickerMode;

  struct TapRegionSurfaceSt {
    TapRegionSurfaceObjSt (*tapRegionSurface)(DartObj child);
  } tapRegionSurface;

  struct LookupBoundarySt {
    LookupBoundaryObjSt (*lookupBoundary)(DartObj child);
    DartObj (*dependOnInheritedWidgetOfExactType)(DartObj context, DartObj* aspect);
    DartObj (*getInheritedWidgetOfExactType)(DartObj context, DartObj* aspect);
    DartObj (*findAncestorWidgetOfExactType)(DartObj context);
    DartObj (*findAncestorStateOfType)(DartObj context);
    DartObj (*findRootAncestorStateOfType)(DartObj context);
    DartObj (*findAncestorRenderObjectOfType)(DartObj context);
    int (*debugIsHidingAncestorWidgetOfExactType)(DartObj context);
    int (*debugIsHidingAncestorStateOfType)(DartObj context);
    int (*debugIsHidingAncestorRenderObjectOfType)(DartObj context);
  } lookupBoundary;

  struct SemanticsDebuggerSt {
    SemanticsDebuggerObjSt (*semanticsDebugger)(DartObj child, DartObj* labelStyle);
  } semanticsDebugger;

  struct ExcludeFocusSt {
    ExcludeFocusObjSt (*excludeFocus)(int* excluding, DartObj child);
  } excludeFocus;

  struct ExcludeFocusTraversalSt {
    ExcludeFocusTraversalObjSt (*excludeFocusTraversal)(int* excluding, DartObj child);
  } excludeFocusTraversal;

  struct AutofillGroupSt {
    AutofillGroupObjSt (*autofillGroup)(DartObj child, int* onDisposeAction);
  } autofillGroup;

  struct PositionedDirectionalSt {
    PositionedDirectionalObjSt (*positionedDirectional)(double* start, double* top, double* end, double* bottom, double* width, double* height, DartObj child);
  } positionedDirectional;

  struct VerticalDividerSt {
    VerticalDividerObjSt (*verticalDivider)(double* width, double* thickness, double* indent, double* endIndent, DartObj* color, DartObj* radius);
  } verticalDivider;

  struct ExpandIconSt {
    ExpandIconObjSt (*expandIcon)(int* isExpanded, double* size, ValueChangedForBoolFFI* onPressed, DartObj* padding, DartObj* color, DartObj* disabledColor, DartObj* expandedColor, DartObj* splashColor, DartObj* highlightColor);
  } expandIcon;

  struct SliverPaddingSt {
    SliverPaddingObjSt (*sliverPadding)(DartObj padding, DartObj* sliver);
  } sliverPadding;

  struct SliverOpacitySt {
    SliverOpacityObjSt (*sliverOpacity)(double opacity, int* alwaysIncludeSemantics, DartObj* sliver);
  } sliverOpacity;

  struct SliverIgnorePointerSt {
    SliverIgnorePointerObjSt (*sliverIgnorePointer)(int* ignoring, DartObj* sliver);
  } sliverIgnorePointer;

  struct SliverOffstageSt {
    SliverOffstageObjSt (*sliverOffstage)(int* offstage, DartObj* sliver);
  } sliverOffstage;

  struct SliverSafeAreaSt {
    SliverSafeAreaObjSt (*sliverSafeArea)(int* left, int* top, int* right, int* bottom, DartObj* minimum, DartObj sliver);
  } sliverSafeArea;

  struct SliverVisibilitySt {
    SliverVisibilityObjSt (*sliverVisibility)(DartObj sliver, DartObj* replacementSliver, int* visible, int* maintainState, int* maintainAnimation, int* maintainSize, int* maintainSemantics, int* maintainInteractivity);
    SliverVisibilityObjSt (*maintain)(DartObj sliver, DartObj* replacementSliver, int* visible);
  } sliverVisibility;

  struct SliverMainAxisGroupSt {
    SliverMainAxisGroupObjSt (*sliverMainAxisGroup)(ArrayC slivers);
  } sliverMainAxisGroup;

  struct SliverCrossAxisGroupSt {
    SliverCrossAxisGroupObjSt (*sliverCrossAxisGroup)(ArrayC slivers);
  } sliverCrossAxisGroup;

  struct SliverFillRemainingSt {
    SliverFillRemainingObjSt (*sliverFillRemaining)(DartObj* child, int* hasScrollBody, int* fillOverscroll);
  } sliverFillRemaining;

  struct SliverEnsureSemanticsSt {
    SliverEnsureSemanticsObjSt (*sliverEnsureSemantics)(DartObj sliver);
  } sliverEnsureSemantics;

  struct SliverConstrainedCrossAxisSt {
    SliverConstrainedCrossAxisObjSt (*sliverConstrainedCrossAxis)(double maxExtent, DartObj sliver);
  } sliverConstrainedCrossAxis;

  struct CustomScrollViewSt {
    CustomScrollViewObjSt (*customScrollView)(int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, double* anchor, double* cacheExtent, int* paintOrder, ArrayC* slivers, int* semanticChildCount, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, int* hitTestBehavior);
  } customScrollView;

  struct DrawerHeaderSt {
    DrawerHeaderObjSt (*drawerHeader)(DartObj* decoration, DartObj* margin, DartObj* padding, DartObj* duration, DartObj* curve, DartObj* child);
  } drawerHeader;

  struct SelectionAreaSt {
    SelectionAreaObjSt (*selectionArea)(DartObj child);
  } selectionArea;

  struct SizeChangedLayoutNotifierSt {
    SizeChangedLayoutNotifierObjSt (*sizeChangedLayoutNotifier)(DartObj* child);
  } sizeChangedLayoutNotifier;

  struct DraggableScrollableActuatorSt {
    DraggableScrollableActuatorObjSt (*draggableScrollableActuator)(DartObj child);
    int (*reset)(DartObj context);
  } draggableScrollableActuator;

  struct ScrollNotificationObserverSt {
    ScrollNotificationObserverObjSt (*scrollNotificationObserver)(DartObj child);
  } scrollNotificationObserver;

  struct ModalBarrierSt {
    ModalBarrierObjSt (*modalBarrier)(DartObj* color, int* dismissible, VoidCallbackFFI* onDismiss, char* semanticsLabel, int* barrierSemanticsDismissible, char* semanticsOnTapHint);
  } modalBarrier;

  struct ListenerSt {
    ListenerObjSt (*listener)(PointerDownEventListenerFFI* onPointerDown, PointerUpEventListenerFFI* onPointerUp, PointerHoverEventListenerFFI* onPointerHover, int* behavior, DartObj* child);
  } listener;

  struct OverflowBarSt {
    OverflowBarObjSt (*overflowBar)(double* spacing, int* alignment, double* overflowSpacing, int* overflowAlignment, int* overflowDirection, int* textDirection, ArrayC* children);
  } overflowBar;

  struct DefaultSelectionStyleSt {
    DefaultSelectionStyleObjSt (*defaultSelectionStyle)(DartObj* cursorColor, DartObj* selectionColor, DartObj child);
    DefaultSelectionStyleObjSt (*fallback)(void);
    DartObj (*merge)(DartObj* cursorColor, DartObj* selectionColor, DartObj child);
    DefaultSelectionStyleObjSt (*of)(DartObj context);
  } defaultSelectionStyle;

  struct InkSt {
    InkObjSt (*ink)(DartObj* padding, DartObj* color, DartObj* decoration, double* width, double* height, DartObj* child);
  } ink;

  struct BottomAppBarSt {
    BottomAppBarObjSt (*bottomAppBar)(DartObj* color, double* elevation, int* clipBehavior, double* notchMargin, DartObj* child, DartObj* padding, DartObj* surfaceTintColor, DartObj* shadowColor, double* height);
  } bottomAppBar;

  struct ChoiceChipSt {
    ChoiceChipObjSt (*choiceChip)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, ValueChangedForBoolFFI* onSelected, double* pressElevation, int selected, DartObj* selectedColor, DartObj* disabledColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints);
    ChoiceChipObjSt (*elevated)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, ValueChangedForBoolFFI* onSelected, double* pressElevation, int selected, DartObj* selectedColor, DartObj* disabledColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints);
  } choiceChip;

  struct VisualDensitySt {
    VisualDensityObjSt (*visualDensity)(double* horizontal, double* vertical);
    VisualDensityObjSt (*defaultDensityForPlatform)(int platform);
    VisualDensityObjSt (*lerp)(DartObj a, DartObj b, double t);
  } visualDensity;

  struct IconThemeDataSt {
    IconThemeDataObjSt (*iconThemeData)(double* size, double* fill, double* weight, double* grade, double* opticalSize, DartObj* color, double* opacity, ArrayC* shadows, int* applyTextScaling);
    IconThemeDataObjSt (*fallback)(void);
    IconThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } iconThemeData;

  struct FilterChipSt {
    FilterChipObjSt (*filterChip)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, int* selected, ValueChangedForBoolFFI* onSelected, DartObj* deleteIcon, VoidCallbackFFI* onDeleted, DartObj* deleteIconColor, char* deleteButtonTooltipMessage, double* pressElevation, DartObj* disabledColor, DartObj* selectedColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
    FilterChipObjSt (*elevated)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, int* selected, ValueChangedForBoolFFI* onSelected, DartObj* deleteIcon, VoidCallbackFFI* onDeleted, DartObj* deleteIconColor, char* deleteButtonTooltipMessage, double* pressElevation, DartObj* disabledColor, DartObj* selectedColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
  } filterChip;

  struct ActionChipSt {
    ActionChipObjSt (*actionChip)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, VoidCallbackFFI* onPressed, double* pressElevation, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* disabledColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* avatarBoxConstraints);
    ActionChipObjSt (*elevated)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, VoidCallbackFFI* onPressed, double* pressElevation, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* disabledColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* avatarBoxConstraints);
  } actionChip;

  struct SimpleDialogSt {
    SimpleDialogObjSt (*simpleDialog)(DartObj* title, DartObj* titlePadding, DartObj* titleTextStyle, ArrayC* children, DartObj* contentPadding, DartObj* contentTextStyle, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, char* semanticLabel, DartObj* insetPadding, int* clipBehavior, DartObj* shape, DartObj* alignment, DartObj* constraints);
  } simpleDialog;

  struct SimpleDialogOptionSt {
    SimpleDialogOptionObjSt (*simpleDialogOption)(VoidCallbackFFI* onPressed, DartObj* padding, DartObj* child);
  } simpleDialogOption;

  struct CircleBorderSt {
    CircleBorderObjSt (*circleBorder)(DartObj* side, double* eccentricity);
  } circleBorder;

  struct StadiumBorderSt {
    StadiumBorderObjSt (*stadiumBorder)(DartObj* side);
  } stadiumBorder;

  struct BeveledRectangleBorderSt {
    BeveledRectangleBorderObjSt (*beveledRectangleBorder)(DartObj* side, DartObj* borderRadius);
  } beveledRectangleBorder;

  struct ContinuousRectangleBorderSt {
    ContinuousRectangleBorderObjSt (*continuousRectangleBorder)(DartObj* side, DartObj* borderRadius);
  } continuousRectangleBorder;

  struct LinearBorderSt {
    LinearBorderObjSt (*linearBorder)(DartObj* side);
    LinearBorderObjSt (*start)(DartObj* side, double* alignment, double* size);
    LinearBorderObjSt (*end)(DartObj* side, double* alignment, double* size);
    LinearBorderObjSt (*top)(DartObj* side, double* alignment, double* size);
    LinearBorderObjSt (*bottom)(DartObj* side, double* alignment, double* size);
  } linearBorder;

  struct StarBorderSt {
    StarBorderObjSt (*starBorder)(DartObj* side, double* points, double* innerRadiusRatio, double* pointRounding, double* valleyRounding, double* rotation, double* squash);
    StarBorderObjSt (*polygon)(DartObj* side, double* sides, double* pointRounding, double* rotation, double* squash);
  } starBorder;

  struct MaterialBannerSt {
    MaterialBannerObjSt (*materialBanner)(DartObj content, DartObj* contentTextStyle, ArrayC actions, double* elevation, DartObj* leading, DartObj* backgroundColor, DartObj* surfaceTintColor, DartObj* shadowColor, DartObj* dividerColor, DartObj* padding, DartObj* margin, DartObj* leadingPadding, int* forceActionsBelow, int* overflowAlignment, DartObj* animation, VoidCallbackFFI* onVisible, double* minActionBarHeight);
    DartObj (*createAnimationController)(DartObj vsync);
  } materialBanner;

  struct TabPageSelectorIndicatorSt {
    TabPageSelectorIndicatorObjSt (*tabPageSelectorIndicator)(DartObj backgroundColor, DartObj borderColor, double size, int* borderStyle);
  } tabPageSelectorIndicator;

  struct ReorderableDragStartListenerSt {
    ReorderableDragStartListenerObjSt (*reorderableDragStartListener)(DartObj child, int index, int* enabled);
  } reorderableDragStartListener;

  struct ReorderableDelayedDragStartListenerSt {
    ReorderableDelayedDragStartListenerObjSt (*reorderableDelayedDragStartListener)(DartObj child, int index, int* enabled);
  } reorderableDelayedDragStartListener;

  struct AboutListTileSt {
    AboutListTileObjSt (*aboutListTile)(DartObj* icon, DartObj* child, char* applicationName, char* applicationVersion, DartObj* applicationIcon, char* applicationLegalese, ArrayC* aboutBoxChildren, int* dense);
  } aboutListTile;

  struct DialogSt {
    DialogObjSt (*dialog)(DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* insetAnimationDuration, DartObj* insetAnimationCurve, DartObj* insetPadding, int* clipBehavior, DartObj* shape, DartObj* alignment, DartObj* child, int* semanticsRole, DartObj* constraints);
    DialogObjSt (*fullscreen)(DartObj* backgroundColor, DartObj* insetAnimationDuration, DartObj* insetAnimationCurve, DartObj* child, int* semanticsRole);
  } dialog;

  struct GridTileSt {
    GridTileObjSt (*gridTile)(DartObj* header, DartObj* footer, DartObj child);
  } gridTile;

  struct GridTileBarSt {
    GridTileBarObjSt (*gridTileBar)(DartObj* backgroundColor, DartObj* leading, DartObj* title, DartObj* subtitle, DartObj* trailing);
  } gridTileBar;

  struct RefreshProgressIndicatorSt {
    RefreshProgressIndicatorObjSt (*refreshProgressIndicator)(double* value, DartObj* backgroundColor, DartObj* color, DartObj* valueColor, double* strokeWidth, double* strokeAlign, char* semanticsLabel, char* semanticsValue, int* strokeCap, double* elevation, DartObj* indicatorMargin, DartObj* indicatorPadding);
  } refreshProgressIndicator;

  struct CircularProgressIndicatorSt {
    CircularProgressIndicatorObjSt (*circularProgressIndicator)(double* value, DartObj* backgroundColor, DartObj* color, DartObj* valueColor, double* strokeWidth, double* strokeAlign, char* semanticsLabel, char* semanticsValue, int* strokeCap, DartObj* constraints, double* trackGap, int* year2023, DartObj* padding, DartObj* controller);
    CircularProgressIndicatorObjSt (*adaptive)(double* value, DartObj* backgroundColor, DartObj* valueColor, double* strokeWidth, char* semanticsLabel, char* semanticsValue, int* strokeCap, double* strokeAlign, DartObj* constraints, double* trackGap, int* year2023, DartObj* padding, DartObj* controller);
  } circularProgressIndicator;

  struct InputDecoratorSt {
    InputDecoratorObjSt (*inputDecorator)(DartObj decoration, DartObj* baseStyle, int* textAlign, int* isFocused, int* isHovering, int* expands, int* isEmpty, DartObj* child);
    DartObj (*containerOf)(DartObj context);
  } inputDecorator;

  struct InputDecorationSt {
    InputDecorationObjSt (*inputDecoration)(DartObj* icon, DartObj* iconColor, DartObj* label, char* labelText, DartObj* labelStyle, DartObj* floatingLabelStyle, DartObj* helper, char* helperText, DartObj* helperStyle, int* helperMaxLines, char* hintText, DartObj* hint, DartObj* hintStyle, int* hintTextDirection, int* hintMaxLines, DartObj* hintFadeDuration, int* maintainHintHeight, int* maintainHintSize, int* maintainLabelSize, DartObj* error, char* errorText, DartObj* errorStyle, int* errorMaxLines, int* floatingLabelBehavior, int* isCollapsed, int* isDense, DartObj* contentPadding, DartObj* prefixIcon, DartObj* prefixIconConstraints, DartObj* prefix, char* prefixText, DartObj* prefixStyle, DartObj* prefixIconColor, DartObj* suffixIcon, DartObj* suffix, char* suffixText, DartObj* suffixStyle, DartObj* suffixIconColor, DartObj* suffixIconConstraints, DartObj* counter, char* counterText, DartObj* counterStyle, int* filled, DartObj* fillColor, DartObj* focusColor, DartObj* hoverColor, DartObj* errorBorder, DartObj* focusedBorder, DartObj* focusedErrorBorder, DartObj* disabledBorder, DartObj* enabledBorder, DartObj* border, int* enabled, char* semanticCounterText, int* alignLabelWithHint, DartObj* constraints, DartObj* visualDensity);
    InputDecorationObjSt (*collapsed)(char* hintText, int* floatingLabelBehavior, DartObj* hintStyle, DartObj* hint, int* hintTextDirection, int* hintMaxLines, DartObj* hintFadeDuration, int* maintainHintHeight, int* maintainHintSize, int* maintainLabelSize, int* filled, DartObj* fillColor, DartObj* focusColor, DartObj* hoverColor, DartObj* border, int* enabled, DartObj* constraints);
  } inputDecoration;

  struct InputBorderSt {
    DartObj none;
  } inputBorder;

  struct UserAccountsDrawerHeaderSt {
    UserAccountsDrawerHeaderObjSt (*userAccountsDrawerHeader)(DartObj* decoration, DartObj* margin, DartObj* currentAccountPicture, ArrayC* otherAccountsPictures, DartObj* currentAccountPictureSize, DartObj* otherAccountsPicturesSize, DartObj* accountName, DartObj* accountEmail, VoidCallbackFFI* onDetailsPressed, DartObj* arrowColor);
  } userAccountsDrawerHeader;

  struct InputChipSt {
    InputChipObjSt (*inputChip)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, int* selected, int* isEnabled, ValueChangedForBoolFFI* onSelected, DartObj* deleteIcon, VoidCallbackFFI* onDeleted, DartObj* deleteIconColor, char* deleteButtonTooltipMessage, VoidCallbackFFI* onPressed, double* pressElevation, DartObj* disabledColor, DartObj* selectedColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
  } inputChip;

  struct AlignTransitionSt {
    AlignTransitionObjSt (*alignTransition)(DartObj alignment, DartObj child, double* widthFactor, double* heightFactor);
  } alignTransition;

  struct AnimatedDefaultTextStyleSt {
    AnimatedDefaultTextStyleObjSt (*animatedDefaultTextStyle)(DartObj child, DartObj style, int* textAlign, int* softWrap, int* overflow, int* maxLines, int* textWidthBasis, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedDefaultTextStyle;

  struct AnimatedFractionallySizedBoxSt {
    AnimatedFractionallySizedBoxObjSt (*animatedFractionallySizedBox)(DartObj* alignment, DartObj* child, double* heightFactor, double* widthFactor, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedFractionallySizedBox;

  struct AnimatedPositionedSt {
    AnimatedPositionedObjSt (*animatedPositioned)(DartObj child, double* left, double* top, double* right, double* bottom, double* width, double* height, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedPositioned;

  struct AnimatedPositionedDirectionalSt {
    AnimatedPositionedDirectionalObjSt (*animatedPositionedDirectional)(DartObj child, double* start, double* top, double* end, double* bottom, double* width, double* height, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedPositionedDirectional;

  struct DisplayFeatureSubScreenSt {
    DisplayFeatureSubScreenObjSt (*displayFeatureSubScreen)(DartObj* anchorPoint, DartObj child);
  } displayFeatureSubScreen;

  struct ErrorWidgetSt {
    ErrorWidgetObjSt (*errorWidget)(DartObj exception);
    ErrorWidgetObjSt (*withDetails)(char* message);
  } errorWidget;

  struct RestorationScopeSt {
    RestorationScopeObjSt (*restorationScope)(char* restorationId, DartObj child);
  } restorationScope;

  struct RootRestorationScopeSt {
    RootRestorationScopeObjSt (*rootRestorationScope)(char* restorationId, DartObj child);
  } rootRestorationScope;

  struct StretchingOverscrollIndicatorSt {
    StretchingOverscrollIndicatorObjSt (*stretchingOverscrollIndicator)(int axisDirection, int* clipBehavior, DartObj* child);
  } stretchingOverscrollIndicator;

  struct TapRegionSt {
    TapRegionObjSt (*tapRegion)(DartObj* child, int* enabled, int* behavior, TapRegionCallbackFFI* onTapOutside, TapRegionCallbackFFI* onTapInside, TapRegionUpCallbackFFI* onTapUpOutside, TapRegionUpCallbackFFI* onTapUpInside, DartObj* groupId, int* consumeOutsideTaps, char* debugLabel);
  } tapRegion;

  struct TextFieldTapRegionSt {
    TextFieldTapRegionObjSt (*textFieldTapRegion)(DartObj* child, int* enabled, TapRegionCallbackFFI* onTapOutside, TapRegionCallbackFFI* onTapInside, TapRegionUpCallbackFFI* onTapUpOutside, TapRegionUpCallbackFFI* onTapUpInside, int* consumeOutsideTaps, char* debugLabel, DartObj* groupId);
  } textFieldTapRegion;

  struct ColorSchemeSt {
    ColorSchemeObjSt (*colorScheme)(int brightness, DartObj primary, DartObj onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj secondary, DartObj onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj error, DartObj onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj surface, DartObj onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* outline, DartObj* outlineVariant, DartObj* shadow, DartObj* scrim, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*fromSeed)(DartObj seedColor, int* brightness, int* dynamicSchemeVariant, double* contrastLevel, DartObj* primary, DartObj* onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj* secondary, DartObj* onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj* error, DartObj* onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj* outline, DartObj* outlineVariant, DartObj* surface, DartObj* onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* shadow, DartObj* scrim, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*light)(int* brightness, DartObj* primary, DartObj* onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj* secondary, DartObj* onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj* error, DartObj* onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj* surface, DartObj* onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* outline, DartObj* outlineVariant, DartObj* shadow, DartObj* scrim, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*dark)(int* brightness, DartObj* primary, DartObj* onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj* secondary, DartObj* onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj* error, DartObj* onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj* surface, DartObj* onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* outline, DartObj* outlineVariant, DartObj* shadow, DartObj* scrim, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*highContrastLight)(int* brightness, DartObj* primary, DartObj* onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj* secondary, DartObj* onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj* error, DartObj* onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj* surface, DartObj* onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* outline, DartObj* outlineVariant, DartObj* shadow, DartObj* scrim, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*highContrastDark)(int* brightness, DartObj* primary, DartObj* onPrimary, DartObj* primaryContainer, DartObj* onPrimaryContainer, DartObj* primaryFixed, DartObj* primaryFixedDim, DartObj* onPrimaryFixed, DartObj* onPrimaryFixedVariant, DartObj* secondary, DartObj* onSecondary, DartObj* secondaryContainer, DartObj* onSecondaryContainer, DartObj* secondaryFixed, DartObj* secondaryFixedDim, DartObj* onSecondaryFixed, DartObj* onSecondaryFixedVariant, DartObj* tertiary, DartObj* onTertiary, DartObj* tertiaryContainer, DartObj* onTertiaryContainer, DartObj* tertiaryFixed, DartObj* tertiaryFixedDim, DartObj* onTertiaryFixed, DartObj* onTertiaryFixedVariant, DartObj* error, DartObj* onError, DartObj* errorContainer, DartObj* onErrorContainer, DartObj* surface, DartObj* onSurface, DartObj* surfaceDim, DartObj* surfaceBright, DartObj* surfaceContainerLowest, DartObj* surfaceContainerLow, DartObj* surfaceContainer, DartObj* surfaceContainerHigh, DartObj* surfaceContainerHighest, DartObj* onSurfaceVariant, DartObj* outline, DartObj* outlineVariant, DartObj* shadow, DartObj* scrim, DartObj* inverseSurface, DartObj* onInverseSurface, DartObj* inversePrimary, DartObj* surfaceTint, DartObj* background, DartObj* onBackground, DartObj* surfaceVariant);
    ColorSchemeObjSt (*fromSwatch)(DartObj* primarySwatch, DartObj* accentColor, DartObj* cardColor, DartObj* backgroundColor, DartObj* errorColor, int* brightness);
    ColorSchemeObjSt (*lerp)(DartObj a, DartObj b, double t);
    ColorSchemeObjSt (*of)(DartObj context);
  } colorScheme;

  struct MaterialColorSt {
    MaterialColorObjSt (*materialColor)(int primary, MapC swatch);
  } materialColor;

  struct ColorSwatchSt {
    ColorSwatchObjSt (*lerp)(DartObj a, DartObj b, double t);
  } colorSwatch;

  struct TextThemeSt {
    TextThemeObjSt (*textTheme)(DartObj* displayLarge, DartObj* displayMedium, DartObj* displaySmall, DartObj* headlineLarge, DartObj* headlineMedium, DartObj* headlineSmall, DartObj* titleLarge, DartObj* titleMedium, DartObj* titleSmall, DartObj* bodyLarge, DartObj* bodyMedium, DartObj* bodySmall, DartObj* labelLarge, DartObj* labelMedium, DartObj* labelSmall);
    TextThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
    TextThemeObjSt (*of)(DartObj context);
    TextThemeObjSt (*primaryOf)(DartObj context);
  } textTheme;

  struct ThemeDataSt {
    ThemeDataObjSt (*themeData)(int* applyElevationOverlayColor, DartObj* cupertinoOverrideTheme, DartObj* inputDecorationTheme, int* materialTapTargetSize, int* platform, int* useMaterial3, int* useSystemColors, DartObj* visualDensity, DartObj* colorScheme, int* brightness, DartObj* colorSchemeSeed, DartObj* canvasColor, DartObj* cardColor, DartObj* disabledColor, DartObj* dividerColor, DartObj* focusColor, DartObj* highlightColor, DartObj* hintColor, DartObj* hoverColor, DartObj* primaryColor, DartObj* primaryColorDark, DartObj* primaryColorLight, DartObj* primarySwatch, DartObj* scaffoldBackgroundColor, DartObj* secondaryHeaderColor, DartObj* shadowColor, DartObj* splashColor, DartObj* unselectedWidgetColor, char* fontFamily, char*** fontFamilyFallback, char* package, DartObj* iconTheme, DartObj* primaryIconTheme, DartObj* primaryTextTheme, DartObj* textTheme, DartObj* actionIconTheme, DartObj* appBarTheme, DartObj* badgeTheme, DartObj* bannerTheme, DartObj* bottomAppBarTheme, DartObj* bottomNavigationBarTheme, DartObj* bottomSheetTheme, DartObj* buttonTheme, DartObj* cardTheme, DartObj* carouselViewTheme, DartObj* checkboxTheme, DartObj* chipTheme, DartObj* dataTableTheme, DartObj* datePickerTheme, DartObj* dialogTheme, DartObj* dividerTheme, DartObj* drawerTheme, DartObj* dropdownMenuTheme, DartObj* elevatedButtonTheme, DartObj* expansionTileTheme, DartObj* filledButtonTheme, DartObj* floatingActionButtonTheme, DartObj* iconButtonTheme, DartObj* menuBarTheme, DartObj* menuButtonTheme, DartObj* menuTheme, DartObj* navigationBarTheme, DartObj* navigationDrawerTheme, DartObj* navigationRailTheme, DartObj* outlinedButtonTheme, DartObj* popupMenuTheme, DartObj* progressIndicatorTheme, DartObj* radioTheme, DartObj* searchBarTheme, DartObj* searchViewTheme, DartObj* segmentedButtonTheme, DartObj* sliderTheme, DartObj* snackBarTheme, DartObj* switchTheme, DartObj* tabBarTheme, DartObj* textButtonTheme, DartObj* textSelectionTheme, DartObj* timePickerTheme, DartObj* toggleButtonsTheme, DartObj* tooltipTheme, DartObj* buttonBarTheme, DartObj* dialogBackgroundColor, DartObj* indicatorColor);
    ThemeDataObjSt (*from)(DartObj colorScheme, DartObj* textTheme, int* useMaterial3);
    ThemeDataObjSt (*light)(int* useMaterial3);
    ThemeDataObjSt (*dark)(int* useMaterial3);
    ThemeDataObjSt (*fallback)(int* useMaterial3);
    ThemeDataObjSt (*localize)(DartObj baseTheme, DartObj localTextGeometry);
    int (*estimateBrightnessForColor)(DartObj color);
    ThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } themeData;

  struct NoDefaultCupertinoThemeDataSt {
    NoDefaultCupertinoThemeDataObjSt (*noDefaultCupertinoThemeData)(int* brightness, DartObj* primaryColor, DartObj* primaryContrastingColor, DartObj* textTheme, DartObj* barBackgroundColor, DartObj* scaffoldBackgroundColor, DartObj* selectionHandleColor, int* applyThemeToAll);
  } noDefaultCupertinoThemeData;

  struct ActionIconThemeDataSt {
    ActionIconThemeDataObjSt (*actionIconThemeData)(WidgetBuilderFFI* backButtonIconBuilder, WidgetBuilderFFI* closeButtonIconBuilder, WidgetBuilderFFI* drawerButtonIconBuilder, WidgetBuilderFFI* endDrawerButtonIconBuilder);
    ActionIconThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } actionIconThemeData;

  struct BadgeThemeDataSt {
    BadgeThemeDataObjSt (*badgeThemeData)(DartObj* backgroundColor, DartObj* textColor, double* smallSize, double* largeSize, DartObj* textStyle, DartObj* padding, DartObj* alignment, DartObj* offset);
    BadgeThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } badgeThemeData;

  struct MaterialBannerThemeDataSt {
    MaterialBannerThemeDataObjSt (*materialBannerThemeData)(DartObj* backgroundColor, DartObj* surfaceTintColor, DartObj* shadowColor, DartObj* dividerColor, DartObj* contentTextStyle, double* elevation, DartObj* padding, DartObj* leadingPadding);
    MaterialBannerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } materialBannerThemeData;

  struct BottomAppBarThemeDataSt {
    BottomAppBarThemeDataObjSt (*bottomAppBarThemeData)(DartObj* color, double* elevation, double* height, DartObj* surfaceTintColor, DartObj* shadowColor, DartObj* padding);
    BottomAppBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } bottomAppBarThemeData;

  struct BottomNavigationBarThemeDataSt {
    BottomNavigationBarThemeDataObjSt (*bottomNavigationBarThemeData)(DartObj* backgroundColor, double* elevation, DartObj* selectedIconTheme, DartObj* unselectedIconTheme, DartObj* selectedItemColor, DartObj* unselectedItemColor, DartObj* selectedLabelStyle, DartObj* unselectedLabelStyle, int* showSelectedLabels, int* showUnselectedLabels, int* type, int* enableFeedback, int* landscapeLayout);
    BottomNavigationBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } bottomNavigationBarThemeData;

  struct BottomSheetThemeDataSt {
    BottomSheetThemeDataObjSt (*bottomSheetThemeData)(DartObj* backgroundColor, DartObj* surfaceTintColor, double* elevation, DartObj* modalBackgroundColor, DartObj* modalBarrierColor, DartObj* shadowColor, double* modalElevation, DartObj* shape, int* showDragHandle, DartObj* dragHandleColor, DartObj* dragHandleSize, int* clipBehavior, DartObj* constraints);
    BottomSheetThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } bottomSheetThemeData;

  struct ButtonThemeDataSt {
    ButtonThemeDataObjSt (*buttonThemeData)(int* textTheme, double* minWidth, double* height, DartObj* padding, DartObj* shape, int* layoutBehavior, int* alignedDropdown, DartObj* buttonColor, DartObj* disabledColor, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* colorScheme, int* materialTapTargetSize);
  } buttonThemeData;

  struct CardThemeDataSt {
    CardThemeDataObjSt (*cardThemeData)(int* clipBehavior, DartObj* color, DartObj* shadowColor, DartObj* surfaceTintColor, double* elevation, DartObj* margin, DartObj* shape);
    CardThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } cardThemeData;

  struct CarouselViewThemeDataSt {
    CarouselViewThemeDataObjSt (*carouselViewThemeData)(double* elevation, DartObj* backgroundColor, DartObj* overlayColor, DartObj* shape, DartObj* padding, int* itemClipBehavior);
    CarouselViewThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } carouselViewThemeData;

  struct CheckboxThemeDataSt {
    CheckboxThemeDataObjSt (*checkboxThemeData)(DartObj* fillColor, DartObj* checkColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, DartObj* shape, DartObj* side);
    CheckboxThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } checkboxThemeData;

  struct ChipThemeDataSt {
    ChipThemeDataObjSt (*chipThemeData)(DartObj* color, DartObj* backgroundColor, DartObj* deleteIconColor, DartObj* disabledColor, DartObj* selectedColor, DartObj* secondarySelectedColor, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* labelPadding, DartObj* padding, DartObj* side, DartObj* shape, DartObj* labelStyle, DartObj* secondaryLabelStyle, int* brightness, double* elevation, double* pressElevation, DartObj* iconTheme, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
    ChipThemeDataObjSt (*fromDefaults)(int* brightness, DartObj* primaryColor, DartObj secondaryColor, DartObj labelStyle);
    ChipThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } chipThemeData;

  struct DataTableThemeDataSt {
    DataTableThemeDataObjSt (*dataTableThemeData)(DartObj* decoration, DartObj* dataRowColor, double* dataRowHeight, double* dataRowMinHeight, double* dataRowMaxHeight, DartObj* dataTextStyle, DartObj* headingRowColor, double* headingRowHeight, DartObj* headingTextStyle, double* horizontalMargin, double* columnSpacing, double* dividerThickness, double* checkboxHorizontalMargin, int* headingRowAlignment);
    DataTableThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } dataTableThemeData;

  struct DatePickerThemeDataSt {
    DatePickerThemeDataObjSt (*datePickerThemeData)(DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* headerBackgroundColor, DartObj* headerForegroundColor, DartObj* headerHeadlineStyle, DartObj* headerHelpStyle, DartObj* weekdayStyle, DartObj* dayStyle, DartObj* dayForegroundColor, DartObj* dayBackgroundColor, DartObj* dayOverlayColor, DartObj* dayShape, DartObj* todayForegroundColor, DartObj* todayBackgroundColor, DartObj* todayBorder, DartObj* yearStyle, DartObj* yearForegroundColor, DartObj* yearBackgroundColor, DartObj* yearOverlayColor, DartObj* yearShape, DartObj* rangePickerBackgroundColor, double* rangePickerElevation, DartObj* rangePickerShadowColor, DartObj* rangePickerSurfaceTintColor, DartObj* rangePickerShape, DartObj* rangePickerHeaderBackgroundColor, DartObj* rangePickerHeaderForegroundColor, DartObj* rangePickerHeaderHeadlineStyle, DartObj* rangePickerHeaderHelpStyle, DartObj* rangeSelectionBackgroundColor, DartObj* rangeSelectionOverlayColor, DartObj* dividerColor, DartObj* inputDecorationTheme, DartObj* toggleButtonTextStyle, DartObj* subHeaderForegroundColor);
    DatePickerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } datePickerThemeData;

  struct DialogThemeDataSt {
    DialogThemeDataObjSt (*dialogThemeData)(DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* alignment, DartObj* iconColor, DartObj* titleTextStyle, DartObj* contentTextStyle, DartObj* actionsPadding, DartObj* barrierColor, DartObj* insetPadding, int* clipBehavior, DartObj* constraints);
    DialogThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } dialogThemeData;

  struct DividerThemeDataSt {
    DividerThemeDataObjSt (*dividerThemeData)(DartObj* color, double* space, double* thickness, double* indent, double* endIndent, DartObj* radius);
    DividerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } dividerThemeData;

  struct DrawerThemeDataSt {
    DrawerThemeDataObjSt (*drawerThemeData)(DartObj* backgroundColor, DartObj* scrimColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* endShape, double* width, int* clipBehavior);
    DrawerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } drawerThemeData;

  struct DropdownMenuThemeDataSt {
    DropdownMenuThemeDataObjSt (*dropdownMenuThemeData)(DartObj* textStyle, DartObj* inputDecorationTheme, DartObj* disabledColor);
    DropdownMenuThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } dropdownMenuThemeData;

  struct ElevatedButtonThemeDataSt {
    ElevatedButtonThemeDataObjSt (*elevatedButtonThemeData)(void);
    ElevatedButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } elevatedButtonThemeData;

  struct ExpansionTileThemeDataSt {
    ExpansionTileThemeDataObjSt (*expansionTileThemeData)(DartObj* backgroundColor, DartObj* collapsedBackgroundColor, DartObj* tilePadding, DartObj* expandedAlignment, DartObj* childrenPadding, DartObj* iconColor, DartObj* collapsedIconColor, DartObj* textColor, DartObj* collapsedTextColor, DartObj* shape, DartObj* collapsedShape, int* clipBehavior);
    ExpansionTileThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } expansionTileThemeData;

  struct FilledButtonThemeDataSt {
    FilledButtonThemeDataObjSt (*filledButtonThemeData)(void);
    FilledButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } filledButtonThemeData;

  struct FloatingActionButtonThemeDataSt {
    FloatingActionButtonThemeDataObjSt (*floatingActionButtonThemeData)(DartObj* foregroundColor, DartObj* backgroundColor, DartObj* focusColor, DartObj* hoverColor, DartObj* splashColor, double* elevation, double* focusElevation, double* hoverElevation, double* disabledElevation, double* highlightElevation, DartObj* shape, int* enableFeedback, double* iconSize, DartObj* sizeConstraints, DartObj* smallSizeConstraints, DartObj* largeSizeConstraints, DartObj* extendedSizeConstraints, double* extendedIconLabelSpacing, DartObj* extendedPadding, DartObj* extendedTextStyle);
    FloatingActionButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } floatingActionButtonThemeData;

  struct IconButtonThemeDataSt {
    IconButtonThemeDataObjSt (*iconButtonThemeData)(void);
    IconButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } iconButtonThemeData;

  struct MenuBarThemeDataSt {
    MenuBarThemeDataObjSt (*menuBarThemeData)(void);
    MenuBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } menuBarThemeData;

  struct MenuButtonThemeDataSt {
    MenuButtonThemeDataObjSt (*menuButtonThemeData)(void);
    MenuButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } menuButtonThemeData;

  struct MenuThemeDataSt {
    MenuThemeDataObjSt (*menuThemeData)(DartObj* submenuIcon);
    MenuThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } menuThemeData;

  struct NavigationBarThemeDataSt {
    NavigationBarThemeDataObjSt (*navigationBarThemeData)(double* height, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* indicatorColor, DartObj* indicatorShape, DartObj* labelTextStyle, DartObj* iconTheme, int* labelBehavior, DartObj* overlayColor, DartObj* labelPadding);
    NavigationBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } navigationBarThemeData;

  struct NavigationDrawerThemeDataSt {
    NavigationDrawerThemeDataObjSt (*navigationDrawerThemeData)(double* tileHeight, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* indicatorColor, DartObj* indicatorShape, DartObj* indicatorSize, DartObj* labelTextStyle, DartObj* iconTheme);
    NavigationDrawerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } navigationDrawerThemeData;

  struct NavigationRailThemeDataSt {
    NavigationRailThemeDataObjSt (*navigationRailThemeData)(DartObj* backgroundColor, double* elevation, DartObj* unselectedLabelTextStyle, DartObj* selectedLabelTextStyle, DartObj* unselectedIconTheme, DartObj* selectedIconTheme, double* groupAlignment, int* labelType, int* useIndicator, DartObj* indicatorColor, DartObj* indicatorShape, double* minWidth, double* minExtendedWidth);
    NavigationRailThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } navigationRailThemeData;

  struct OutlinedButtonThemeDataSt {
    OutlinedButtonThemeDataObjSt (*outlinedButtonThemeData)(void);
    OutlinedButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } outlinedButtonThemeData;

  struct PopupMenuThemeDataSt {
    PopupMenuThemeDataObjSt (*popupMenuThemeData)(DartObj* color, DartObj* shape, DartObj* menuPadding, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* textStyle, DartObj* labelTextStyle, int* enableFeedback, int* position, DartObj* iconColor, double* iconSize);
    PopupMenuThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } popupMenuThemeData;

  struct ProgressIndicatorThemeDataSt {
    ProgressIndicatorThemeDataObjSt (*progressIndicatorThemeData)(DartObj* color, DartObj* linearTrackColor, double* linearMinHeight, DartObj* circularTrackColor, DartObj* refreshBackgroundColor, DartObj* borderRadius, DartObj* stopIndicatorColor, double* stopIndicatorRadius, double* strokeWidth, double* strokeAlign, int* strokeCap, DartObj* constraints, double* trackGap, DartObj* circularTrackPadding, int* year2023, DartObj* controller);
    ProgressIndicatorThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } progressIndicatorThemeData;

  struct RadioThemeDataSt {
    RadioThemeDataObjSt (*radioThemeData)(DartObj* fillColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, DartObj* backgroundColor, DartObj* side, double* innerRadius);
    RadioThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } radioThemeData;

  struct SearchBarThemeDataSt {
    SearchBarThemeDataObjSt (*searchBarThemeData)(double* elevation, DartObj* backgroundColor, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* overlayColor, DartObj* side, DartObj* shape, DartObj* padding, DartObj* textStyle, DartObj* hintStyle, DartObj* constraints, int* textCapitalization);
    SearchBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } searchBarThemeData;

  struct SearchViewThemeDataSt {
    SearchViewThemeDataObjSt (*searchViewThemeData)(DartObj* backgroundColor, double* elevation, DartObj* surfaceTintColor, DartObj* constraints, DartObj* padding, DartObj* barPadding, int* shrinkWrap, DartObj* side, DartObj* shape, double* headerHeight, DartObj* headerTextStyle, DartObj* headerHintStyle, DartObj* dividerColor);
    SearchViewThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } searchViewThemeData;

  struct SegmentedButtonThemeDataSt {
    SegmentedButtonThemeDataObjSt (*segmentedButtonThemeData)(DartObj* selectedIcon);
    SegmentedButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } segmentedButtonThemeData;

  struct SliderThemeDataSt {
    SliderThemeDataObjSt (*sliderThemeData)(double* trackHeight, DartObj* activeTrackColor, DartObj* inactiveTrackColor, DartObj* secondaryActiveTrackColor, DartObj* disabledActiveTrackColor, DartObj* disabledInactiveTrackColor, DartObj* disabledSecondaryActiveTrackColor, DartObj* activeTickMarkColor, DartObj* inactiveTickMarkColor, DartObj* disabledActiveTickMarkColor, DartObj* disabledInactiveTickMarkColor, DartObj* thumbColor, DartObj* overlappingShapeStrokeColor, DartObj* disabledThumbColor, DartObj* overlayColor, DartObj* valueIndicatorColor, DartObj* valueIndicatorStrokeColor, DartObj* overlayShape, DartObj* thumbShape, DartObj* valueIndicatorShape, int* showValueIndicator, DartObj* valueIndicatorTextStyle, double* minThumbSeparation, int* allowedInteraction, DartObj* padding, DartObj* thumbSize, double* trackGap, int* year2023);
    SliderThemeDataObjSt (*fromPrimaryColors)(DartObj primaryColor, DartObj primaryColorDark, DartObj primaryColorLight, DartObj valueIndicatorTextStyle);
    SliderThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } sliderThemeData;

  struct SnackBarThemeDataSt {
    SnackBarThemeDataObjSt (*snackBarThemeData)(DartObj* backgroundColor, DartObj* actionTextColor, DartObj* disabledActionTextColor, DartObj* contentTextStyle, double* elevation, DartObj* shape, int* behavior, double* width, DartObj* insetPadding, int* showCloseIcon, DartObj* closeIconColor, double* actionOverflowThreshold, DartObj* actionBackgroundColor, DartObj* disabledActionBackgroundColor, int* dismissDirection);
    SnackBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } snackBarThemeData;

  struct SwitchThemeDataSt {
    SwitchThemeDataObjSt (*switchThemeData)(DartObj* thumbColor, DartObj* trackColor, DartObj* trackOutlineColor, double* trackOutlineWidth, int* materialTapTargetSize, DartObj* overlayColor, double* splashRadius, DartObj* thumbIcon, DartObj* padding);
    SwitchThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } switchThemeData;

  struct TabBarThemeDataSt {
    TabBarThemeDataObjSt (*tabBarThemeData)(DartObj* indicator, DartObj* indicatorColor, int* indicatorSize, DartObj* dividerColor, double* dividerHeight, DartObj* labelColor, DartObj* labelPadding, DartObj* labelStyle, DartObj* unselectedLabelColor, DartObj* unselectedLabelStyle, DartObj* overlayColor, int* tabAlignment, int* indicatorAnimation, DartObj* splashBorderRadius);
    TabBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } tabBarThemeData;

  struct TextButtonThemeDataSt {
    TextButtonThemeDataObjSt (*textButtonThemeData)(void);
    TextButtonThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } textButtonThemeData;

  struct TextSelectionThemeDataSt {
    TextSelectionThemeDataObjSt (*textSelectionThemeData)(DartObj* cursorColor, DartObj* selectionColor, DartObj* selectionHandleColor);
    TextSelectionThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } textSelectionThemeData;

  struct TimePickerThemeDataSt {
    TimePickerThemeDataObjSt (*timePickerThemeData)(DartObj* backgroundColor, DartObj* dayPeriodBorderSide, DartObj* dayPeriodColor, DartObj* dayPeriodShape, DartObj* dayPeriodTextColor, DartObj* dayPeriodTextStyle, DartObj* dialBackgroundColor, DartObj* dialHandColor, DartObj* dialTextColor, DartObj* dialTextStyle, double* elevation, DartObj* entryModeIconColor, DartObj* helpTextStyle, DartObj* hourMinuteColor, DartObj* hourMinuteShape, DartObj* hourMinuteTextColor, DartObj* hourMinuteTextStyle, DartObj* inputDecorationTheme, DartObj* padding, DartObj* shape, DartObj* timeSelectorSeparatorColor, DartObj* timeSelectorSeparatorTextStyle);
    TimePickerThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } timePickerThemeData;

  struct ToggleButtonsThemeDataSt {
    ToggleButtonsThemeDataObjSt (*toggleButtonsThemeData)(DartObj* textStyle, DartObj* constraints, DartObj* color, DartObj* selectedColor, DartObj* disabledColor, DartObj* fillColor, DartObj* focusColor, DartObj* highlightColor, DartObj* hoverColor, DartObj* splashColor, DartObj* borderColor, DartObj* selectedBorderColor, DartObj* disabledBorderColor, DartObj* borderRadius, double* borderWidth);
    ToggleButtonsThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } toggleButtonsThemeData;

  struct TooltipThemeDataSt {
    TooltipThemeDataObjSt (*tooltipThemeData)(double* height, DartObj* constraints, DartObj* padding, DartObj* margin, double* verticalOffset, int* preferBelow, int* excludeFromSemantics, DartObj* decoration, DartObj* textStyle, int* textAlign, DartObj* waitDuration, DartObj* showDuration, DartObj* exitDuration, int* triggerMode, int* enableFeedback);
    TooltipThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } tooltipThemeData;

  struct ButtonBarThemeDataSt {
    ButtonBarThemeDataObjSt (*buttonBarThemeData)(int* alignment, int* mainAxisSize, int* buttonTextTheme, double* buttonMinWidth, double* buttonHeight, DartObj* buttonPadding, int* buttonAlignedDropdown, int* layoutBehavior, int* overflowDirection);
    ButtonBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } buttonBarThemeData;

  struct AppBarThemeDataSt {
    AppBarThemeDataObjSt (*appBarThemeData)(DartObj* backgroundColor, DartObj* foregroundColor, DartObj* color, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* iconTheme, DartObj* actionsIconTheme, int* centerTitle, double* titleSpacing, double* leadingWidth, double* toolbarHeight, DartObj* toolbarTextStyle, DartObj* titleTextStyle, DartObj* actionsPadding);
    AppBarThemeDataObjSt (*lerp)(DartObj a, DartObj b, double t);
  } appBarThemeData;

  struct CupertinoTextThemeDataSt {
    CupertinoTextThemeDataObjSt (*cupertinoTextThemeData)(DartObj* primaryColor, DartObj* textStyle, DartObj* actionTextStyle, DartObj* actionSmallTextStyle, DartObj* tabLabelTextStyle, DartObj* navTitleTextStyle, DartObj* navLargeTitleTextStyle, DartObj* navActionTextStyle, DartObj* pickerTextStyle, DartObj* dateTimePickerTextStyle);
  } cupertinoTextThemeData;

  struct MaterialAccentColorSt {
    MaterialAccentColorObjSt (*materialAccentColor)(int primary, MapC swatch);
  } materialAccentColor;

  struct MaterialSt {
    MaterialObjSt (*material)(int* type, double* elevation, DartObj* color, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* textStyle, DartObj* borderRadius, DartObj* shape, int* borderOnForeground, int* clipBehavior, DartObj* animationDuration, DartObj* child, int* animateColor);
  } material;

  struct IconButtonSt {
    IconButtonObjSt (*iconButton)(double* iconSize, DartObj* visualDensity, DartObj* padding, DartObj* alignment, double* splashRadius, DartObj* color, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* disabledColor, VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onHover, VoidCallbackFFI* onLongPress, int* autofocus, char* tooltip, int* enableFeedback, DartObj* constraints, int* isSelected, DartObj* selectedIcon, DartObj icon);
    IconButtonObjSt (*filled)(double* iconSize, DartObj* visualDensity, DartObj* padding, DartObj* alignment, double* splashRadius, DartObj* color, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* disabledColor, VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onHover, VoidCallbackFFI* onLongPress, int* autofocus, char* tooltip, int* enableFeedback, DartObj* constraints, int* isSelected, DartObj* selectedIcon, DartObj icon);
    IconButtonObjSt (*filledTonal)(double* iconSize, DartObj* visualDensity, DartObj* padding, DartObj* alignment, double* splashRadius, DartObj* color, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* disabledColor, VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onHover, VoidCallbackFFI* onLongPress, int* autofocus, char* tooltip, int* enableFeedback, DartObj* constraints, int* isSelected, DartObj* selectedIcon, DartObj icon);
    IconButtonObjSt (*outlined)(double* iconSize, DartObj* visualDensity, DartObj* padding, DartObj* alignment, double* splashRadius, DartObj* color, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* disabledColor, VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onHover, VoidCallbackFFI* onLongPress, int* autofocus, char* tooltip, int* enableFeedback, DartObj* constraints, int* isSelected, DartObj* selectedIcon, DartObj icon);
  } iconButton;

  struct AppBarSt {
    AppBarObjSt (*appBar)(DartObj* leading, int* automaticallyImplyLeading, DartObj* title, ArrayC* actions, int* automaticallyImplyActions, DartObj* flexibleSpace, DartObj* bottom, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* backgroundColor, DartObj* foregroundColor, DartObj* iconTheme, DartObj* actionsIconTheme, int* primary, int* centerTitle, int* excludeHeaderSemantics, double* titleSpacing, double* toolbarOpacity, double* bottomOpacity, double* toolbarHeight, double* leadingWidth, DartObj* toolbarTextStyle, DartObj* titleTextStyle, int* forceMaterialTransparency, int* useDefaultSemanticsOrder, int* clipBehavior, DartObj* actionsPadding, int* animateColor);
    double (*preferredHeightFor)(DartObj context, DartObj preferredSize);
  } appBar;

  struct ScaffoldSt {
    ScaffoldObjSt (*scaffold)(DartObj* appBar, DartObj* body, DartObj* floatingActionButton, ArrayC* persistentFooterButtons, DartObj* persistentFooterAlignment, DartObj* persistentFooterDecoration, DartObj* drawer, DrawerCallbackFFI* onDrawerChanged, DartObj* endDrawer, DrawerCallbackFFI* onEndDrawerChanged, DartObj* bottomNavigationBar, DartObj* bottomSheet, DartObj* backgroundColor, int* resizeToAvoidBottomInset, int* primary, int* drawerDragStartBehavior, int* extendBody, int* drawerBarrierDismissible, int* extendBodyBehindAppBar, DartObj* drawerScrimColor, DartObjCallbackDartObjDartObjFFI* bottomSheetScrimBuilder, double* drawerEdgeDragWidth, int* drawerEnableOpenDragGesture, int* endDrawerEnableOpenDragGesture, char* restorationId);
    DartObj (*geometryOf)(DartObj context);
    int (*hasDrawer)(DartObj context, int* registerForUpdates);
  } scaffold;

  struct MaterialAppSt {
    MaterialAppObjSt (*materialApp)(DartObj* home, char* initialRoute, TransitionBuilderFFI* builder, char* title, GenerateAppTitleFFI* onGenerateTitle, DartObj* color, DartObj* theme, DartObj* darkTheme, DartObj* highContrastTheme, DartObj* highContrastDarkTheme, int* themeMode, DartObj* themeAnimationDuration, DartObj* themeAnimationCurve, int* debugShowMaterialGrid, int* showPerformanceOverlay, int* checkerboardRasterCacheImages, int* checkerboardOffscreenLayers, int* showSemanticsDebugger, int* debugShowCheckedModeBanner, char* restorationScopeId, int* useInheritedMediaQuery);
    MaterialAppObjSt (*router)(TransitionBuilderFFI* builder, char* title, GenerateAppTitleFFI* onGenerateTitle, DartObj* color, DartObj* theme, DartObj* darkTheme, DartObj* highContrastTheme, DartObj* highContrastDarkTheme, int* themeMode, DartObj* themeAnimationDuration, DartObj* themeAnimationCurve, int* debugShowMaterialGrid, int* showPerformanceOverlay, int* checkerboardRasterCacheImages, int* checkerboardOffscreenLayers, int* showSemanticsDebugger, int* debugShowCheckedModeBanner, char* restorationScopeId, int* useInheritedMediaQuery);
  } materialApp;

  struct FloatingActionButtonSt {
    FloatingActionButtonObjSt (*floatingActionButton)(DartObj* child, char* tooltip, DartObj* foregroundColor, DartObj* backgroundColor, DartObj* focusColor, DartObj* hoverColor, DartObj* splashColor, DartObj* heroTag, double* elevation, double* focusElevation, double* hoverElevation, double* highlightElevation, double* disabledElevation, VoidCallbackFFI* onPressed, int* mini, DartObj* shape, int* clipBehavior, int* autofocus, int* materialTapTargetSize, int* isExtended, int* enableFeedback);
    FloatingActionButtonObjSt (*small)(DartObj* child, char* tooltip, DartObj* foregroundColor, DartObj* backgroundColor, DartObj* focusColor, DartObj* hoverColor, DartObj* splashColor, DartObj* heroTag, double* elevation, double* focusElevation, double* hoverElevation, double* highlightElevation, double* disabledElevation, VoidCallbackFFI* onPressed, DartObj* shape, int* clipBehavior, int* autofocus, int* materialTapTargetSize, int* enableFeedback);
    FloatingActionButtonObjSt (*large)(DartObj* child, char* tooltip, DartObj* foregroundColor, DartObj* backgroundColor, DartObj* focusColor, DartObj* hoverColor, DartObj* splashColor, DartObj* heroTag, double* elevation, double* focusElevation, double* hoverElevation, double* highlightElevation, double* disabledElevation, VoidCallbackFFI* onPressed, DartObj* shape, int* clipBehavior, int* autofocus, int* materialTapTargetSize, int* enableFeedback);
    FloatingActionButtonObjSt (*extended)(char* tooltip, DartObj* foregroundColor, DartObj* backgroundColor, DartObj* focusColor, DartObj* hoverColor, DartObj* heroTag, double* elevation, double* focusElevation, double* hoverElevation, DartObj* splashColor, double* highlightElevation, double* disabledElevation, VoidCallbackFFI* onPressed, DartObj* shape, int* isExtended, int* materialTapTargetSize, int* clipBehavior, int* autofocus, double* extendedIconLabelSpacing, DartObj* extendedPadding, DartObj* extendedTextStyle, DartObj* icon, DartObj label, int* enableFeedback);
  } floatingActionButton;

  struct ThemeSt {
    ThemeObjSt (*theme)(DartObj data, DartObj child);
    ThemeDataObjSt (*of)(DartObj context);
    int (*brightnessOf)(DartObj context);
    int (*maybeBrightnessOf)(DartObj context);
  } theme;

  struct ElevatedButtonSt {
    ElevatedButtonObjSt (*elevatedButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* child);
    ElevatedButtonObjSt (*icon)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* icon, DartObj label, int* iconAlignment);
  } elevatedButton;

  struct OutlinedButtonSt {
    OutlinedButtonObjSt (*outlinedButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* child);
    OutlinedButtonObjSt (*icon)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* icon, DartObj label, int* iconAlignment);
  } outlinedButton;

  struct TextButtonSt {
    TextButtonObjSt (*textButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, int* isSemanticButton, DartObj child);
    TextButtonObjSt (*icon)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* icon, DartObj label, int* iconAlignment);
  } textButton;

  struct NavigatorStateSt {
    DartObj (*navigatorState)(void);
  } navigatorState;

  struct NavigatorSt {
    NavigatorObjSt (*navigator)(char* initialRoute, int* reportsRouteUpdateToEngine, int* clipBehavior, int* requestFocus, char* restorationScopeId, int* routeTraversalEdgeBehavior, int* routeDirectionalTraversalEdgeBehavior);
    DartObj (*pushNamed)(DartObj context, char* routeName, DartObj* arguments);
    char* (*restorablePushNamed)(DartObj context, char* routeName, DartObj* arguments);
    DartObj (*pushReplacementNamed)(DartObj context, char* routeName, DartObj* result, DartObj* arguments);
    char* (*restorablePushReplacementNamed)(DartObj context, char* routeName, DartObj* result, DartObj* arguments);
    DartObj (*popAndPushNamed)(DartObj context, char* routeName, DartObj* result, DartObj* arguments);
    char* (*restorablePopAndPushNamed)(DartObj context, char* routeName, DartObj* result, DartObj* arguments);
    int (*canPop)(DartObj context);
    DartObj (*maybePop)(DartObj context, DartObj* result);
    void (*pop)(DartObj context, DartObj* result);
    DartObj (*of)(DartObj context, int* rootNavigator);
    DartObj (*maybeOf)(DartObj context, int* rootNavigator);
  } navigator;

  struct AlertDialogSt {
    AlertDialogObjSt (*alertDialog)(DartObj* icon, DartObj* iconPadding, DartObj* iconColor, DartObj* title, DartObj* titlePadding, DartObj* titleTextStyle, DartObj* content, DartObj* contentPadding, DartObj* contentTextStyle, ArrayC* actions, DartObj* actionsPadding, int* actionsAlignment, int* actionsOverflowAlignment, int* actionsOverflowDirection, double* actionsOverflowButtonSpacing, DartObj* buttonPadding, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, char* semanticLabel, DartObj* insetPadding, int* clipBehavior, DartObj* shape, DartObj* alignment, DartObj* constraints, int* scrollable);
    AlertDialogObjSt (*adaptive)(DartObj* icon, DartObj* iconPadding, DartObj* iconColor, DartObj* title, DartObj* titlePadding, DartObj* titleTextStyle, DartObj* content, DartObj* contentPadding, DartObj* contentTextStyle, ArrayC* actions, DartObj* actionsPadding, int* actionsAlignment, int* actionsOverflowAlignment, int* actionsOverflowDirection, double* actionsOverflowButtonSpacing, DartObj* buttonPadding, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, char* semanticLabel, DartObj* insetPadding, int* clipBehavior, DartObj* shape, DartObj* alignment, DartObj* constraints, int* scrollable, DartObj* insetAnimationDuration, DartObj* insetAnimationCurve);
  } alertDialog;

  struct TextFieldSt {
    TextFieldObjSt (*textField)(DartObj* groupId, DartObj* decoration, int* textInputAction, int* textCapitalization, DartObj* style, int* textAlign, int* textDirection, int* readOnly, int* showCursor, int* autofocus, char* obscuringCharacter, int* obscureText, int* autocorrect, int* smartDashesType, int* smartQuotesType, int* enableSuggestions, int* maxLines, int* minLines, int* expands, int* maxLength, int* maxLengthEnforcement, ValueChangedForStringFFI* onChanged, VoidCallbackFFI* onEditingComplete, ValueChangedForStringFFI* onSubmitted, int* enabled, int* ignorePointers, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, int* cursorOpacityAnimates, DartObj* cursorColor, DartObj* cursorErrorColor, int* selectionHeightStyle, int* selectionWidthStyle, int* keyboardAppearance, DartObj* scrollPadding, int* dragStartBehavior, int* enableInteractiveSelection, int* selectAllOnFocus, GestureTapCallbackFFI* onTap, int* onTapAlwaysCalled, TapRegionCallbackFFI* onTapOutside, TapRegionUpCallbackFFI* onTapUpOutside, InputCounterWidgetBuilderFFI* buildCounter, char*** autofillHints, int* clipBehavior, char* restorationId, int* scribbleEnabled, int* stylusHandwritingEnabled, int* enableIMEPersonalizedLearning, int* enableInlinePrediction, int* canRequestFocus);
  } textField;

  struct DividerSt {
    DividerObjSt (*divider)(double* height, double* thickness, double* indent, double* endIndent, DartObj* color, DartObj* radius);
    BorderSideObjSt (*createBorderSide)(DartObj context, DartObj* color, double* width);
  } divider;

  struct FilledButtonSt {
    FilledButtonObjSt (*filledButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* child);
    FilledButtonObjSt (*icon)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* icon, DartObj label, int* iconAlignment);
    FilledButtonObjSt (*tonal)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* child);
    FilledButtonObjSt (*tonalIcon)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* clipBehavior, DartObj* icon, DartObj label, int* iconAlignment);
  } filledButton;

  struct OutlineInputBorderSt {
    OutlineInputBorderObjSt (*outlineInputBorder)(DartObj* borderSide, DartObj* borderRadius, double* gapPadding);
  } outlineInputBorder;

  struct SnackBarActionSt {
    SnackBarActionObjSt (*snackBarAction)(DartObj* textColor, DartObj* disabledTextColor, DartObj* backgroundColor, DartObj* disabledBackgroundColor, char* label, VoidCallbackFFI onPressed);
  } snackBarAction;

  struct SnackBarSt {
    SnackBarObjSt (*snackBar)(DartObj content, DartObj* backgroundColor, double* elevation, DartObj* margin, DartObj* padding, double* width, DartObj* shape, int* hitTestBehavior, int* behavior, DartObj* action, double* actionOverflowThreshold, int* showCloseIcon, DartObj* closeIconColor, DartObj* duration, int* persist, DartObj* animation, VoidCallbackFFI* onVisible, int* dismissDirection, int* clipBehavior);
    DartObj (*createAnimationController)(DartObj vsync, DartObj* duration, DartObj* reverseDuration);
  } snackBar;

  struct ScaffoldMessengerSt {
    ScaffoldMessengerObjSt (*scaffoldMessenger)(DartObj child);
    void (*showSnackBar)(DartObj context, DartObj snackBar);
    void (*removeCurrentSnackBar)(DartObj context, int* reason);
    void (*hideCurrentSnackBar)(DartObj context, int* reason);
    void (*clearSnackBars)(DartObj context);
    void (*showMaterialBanner)(DartObj context, DartObj materialBanner);
    void (*removeCurrentMaterialBanner)(DartObj context, int* reason);
    void (*hideCurrentMaterialBanner)(DartObj context, int* reason);
    void (*clearMaterialBanners)(DartObj context);
  } scaffoldMessenger;

  struct CardSt {
    CardObjSt (*card)(DartObj* color, DartObj* shadowColor, DartObj* surfaceTintColor, double* elevation, DartObj* shape, int* borderOnForeground, DartObj* margin, int* clipBehavior, DartObj* child, int* semanticContainer);
    CardObjSt (*filled)(DartObj* color, DartObj* shadowColor, DartObj* surfaceTintColor, double* elevation, DartObj* shape, int* borderOnForeground, DartObj* margin, int* clipBehavior, DartObj* child, int* semanticContainer);
    CardObjSt (*outlined)(DartObj* color, DartObj* shadowColor, DartObj* surfaceTintColor, double* elevation, DartObj* shape, int* borderOnForeground, DartObj* margin, int* clipBehavior, DartObj* child, int* semanticContainer);
  } card;

  struct ChipSt {
    ChipObjSt (*chip)(DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* labelPadding, DartObj* deleteIcon, VoidCallbackFFI* onDeleted, DartObj* deleteIconColor, char* deleteButtonTooltipMessage, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, DartObj* padding, DartObj* visualDensity, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
  } chip;

  struct GestureDetectorSt {
    GestureDetectorObjSt (*gestureDetector)(DartObj* child, GestureTapDownCallbackFFI* onTapDown, GestureTapUpCallbackFFI* onTapUp, GestureTapCallbackFFI* onTap, GestureTapMoveCallbackFFI* onTapMove, GestureTapCancelCallbackFFI* onTapCancel, GestureTapCallbackFFI* onSecondaryTap, GestureTapDownCallbackFFI* onSecondaryTapDown, GestureTapUpCallbackFFI* onSecondaryTapUp, GestureTapCancelCallbackFFI* onSecondaryTapCancel, GestureTapDownCallbackFFI* onTertiaryTapDown, GestureTapUpCallbackFFI* onTertiaryTapUp, GestureTapCancelCallbackFFI* onTertiaryTapCancel, GestureTapDownCallbackFFI* onDoubleTapDown, GestureTapCallbackFFI* onDoubleTap, GestureTapCancelCallbackFFI* onDoubleTapCancel, GestureLongPressDownCallbackFFI* onLongPressDown, GestureLongPressCancelCallbackFFI* onLongPressCancel, GestureLongPressCallbackFFI* onLongPress, GestureLongPressStartCallbackFFI* onLongPressStart, GestureLongPressMoveUpdateCallbackFFI* onLongPressMoveUpdate, GestureLongPressUpCallbackFFI* onLongPressUp, GestureLongPressEndCallbackFFI* onLongPressEnd, GestureLongPressDownCallbackFFI* onSecondaryLongPressDown, GestureLongPressCancelCallbackFFI* onSecondaryLongPressCancel, GestureLongPressCallbackFFI* onSecondaryLongPress, GestureLongPressStartCallbackFFI* onSecondaryLongPressStart, GestureLongPressMoveUpdateCallbackFFI* onSecondaryLongPressMoveUpdate, GestureLongPressUpCallbackFFI* onSecondaryLongPressUp, GestureLongPressEndCallbackFFI* onSecondaryLongPressEnd, GestureLongPressDownCallbackFFI* onTertiaryLongPressDown, GestureLongPressCancelCallbackFFI* onTertiaryLongPressCancel, GestureLongPressCallbackFFI* onTertiaryLongPress, GestureLongPressStartCallbackFFI* onTertiaryLongPressStart, GestureLongPressMoveUpdateCallbackFFI* onTertiaryLongPressMoveUpdate, GestureLongPressUpCallbackFFI* onTertiaryLongPressUp, GestureLongPressEndCallbackFFI* onTertiaryLongPressEnd, GestureDragDownCallbackFFI* onVerticalDragDown, GestureDragStartCallbackFFI* onVerticalDragStart, GestureDragUpdateCallbackFFI* onVerticalDragUpdate, GestureDragEndCallbackFFI* onVerticalDragEnd, GestureDragCancelCallbackFFI* onVerticalDragCancel, GestureDragDownCallbackFFI* onHorizontalDragDown, GestureDragStartCallbackFFI* onHorizontalDragStart, GestureDragUpdateCallbackFFI* onHorizontalDragUpdate, GestureDragEndCallbackFFI* onHorizontalDragEnd, GestureDragCancelCallbackFFI* onHorizontalDragCancel, GestureForcePressStartCallbackFFI* onForcePressStart, GestureForcePressPeakCallbackFFI* onForcePressPeak, GestureForcePressUpdateCallbackFFI* onForcePressUpdate, GestureForcePressEndCallbackFFI* onForcePressEnd, GestureDragDownCallbackFFI* onPanDown, GestureDragStartCallbackFFI* onPanStart, GestureDragUpdateCallbackFFI* onPanUpdate, GestureDragEndCallbackFFI* onPanEnd, GestureDragCancelCallbackFFI* onPanCancel, GestureScaleStartCallbackFFI* onScaleStart, GestureScaleUpdateCallbackFFI* onScaleUpdate, GestureScaleEndCallbackFFI* onScaleEnd, int* behavior, int* excludeFromSemantics, int* dragStartBehavior, int* trackpadScrollCausesScale, DartObj* trackpadScrollToScaleFactor);
  } gestureDetector;

  struct ListTileSt {
    ListTileObjSt (*listTile)(DartObj* leading, DartObj* title, DartObj* subtitle, DartObj* trailing, int* isThreeLine, int* dense, DartObj* visualDensity, DartObj* shape, int* style, DartObj* selectedColor, DartObj* iconColor, DartObj* textColor, DartObj* titleTextStyle, DartObj* subtitleTextStyle, DartObj* leadingAndTrailingTextStyle, DartObj* contentPadding, int* enabled, GestureTapCallbackFFI* onTap, GestureLongPressCallbackFFI* onLongPress, ValueChangedForBoolFFI* onFocusChange, int* selected, DartObj* focusColor, DartObj* hoverColor, DartObj* splashColor, int* autofocus, DartObj* tileColor, DartObj* selectedTileColor, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, int* titleAlignment, int* internalAddSemanticForOnTap);
  } listTile;

  struct WrapSt {
    WrapObjSt (*wrap)(int* direction, int* alignment, double* spacing, int* runAlignment, double* runSpacing, int* crossAxisAlignment, int* textDirection, int* verticalDirection, int* clipBehavior, ArrayC* children);
  } wrap;

  struct SingleChildScrollViewSt {
    SingleChildScrollViewObjSt (*singleChildScrollView)(int* scrollDirection, int* reverse, DartObj* padding, int* primary, DartObj* child, int* dragStartBehavior, int* clipBehavior, int* hitTestBehavior, char* restorationId, int* keyboardDismissBehavior);
  } singleChildScrollView;

  struct LinearProgressIndicatorSt {
    LinearProgressIndicatorObjSt (*linearProgressIndicator)(double* value, DartObj* backgroundColor, DartObj* color, DartObj* valueColor, double* minHeight, char* semanticsLabel, char* semanticsValue, DartObj* borderRadius, DartObj* stopIndicatorColor, double* stopIndicatorRadius, double* trackGap, int* year2023, DartObj* controller);
  } linearProgressIndicator;

  struct CheckboxSt {
    CheckboxObjSt (*checkbox)(int* value, int* tristate, ValueChangedForBoolOptFFI* onChanged, DartObj* activeColor, DartObj* fillColor, DartObj* checkColor, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, DartObj* shape, DartObj* side, int* isError, char* semanticLabel);
    CheckboxObjSt (*adaptive)(int* value, int* tristate, ValueChangedForBoolOptFFI* onChanged, DartObj* activeColor, DartObj* fillColor, DartObj* checkColor, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, DartObj* shape, DartObj* side, int* isError, char* semanticLabel);
  } checkbox;

  struct SwitchSt {
    SwitchObjSt (*switch_)(int value, ValueChangedForBoolFFI* onChanged, DartObj* activeColor, DartObj* activeThumbColor, DartObj* activeTrackColor, DartObj* inactiveThumbColor, DartObj* inactiveTrackColor, DartObj* thumbColor, DartObj* trackColor, DartObj* trackOutlineColor, double* trackOutlineWidth, DartObj* thumbIcon, int* materialTapTargetSize, int* dragStartBehavior, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, ValueChangedForBoolFFI* onFocusChange, int* autofocus, DartObj* padding);
    SwitchObjSt (*adaptive)(int value, ValueChangedForBoolFFI* onChanged, DartObj* activeColor, DartObj* activeThumbColor, DartObj* activeTrackColor, DartObj* inactiveThumbColor, DartObj* inactiveTrackColor, int* materialTapTargetSize, DartObj* thumbColor, DartObj* trackColor, DartObj* trackOutlineColor, double* trackOutlineWidth, DartObj* thumbIcon, int* dragStartBehavior, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, ValueChangedForBoolFFI* onFocusChange, int* autofocus, DartObj* padding, int* applyCupertinoTheme);
  } switch_;

  struct SliderSt {
    SliderObjSt (*slider)(double value, double* secondaryTrackValue, ValueChangedForDoubleFFI* onChanged, ValueChangedForDoubleFFI* onChangeStart, ValueChangedForDoubleFFI* onChangeEnd, double* min, double* max, int* divisions, char* label, DartObj* activeColor, DartObj* inactiveColor, DartObj* secondaryActiveColor, DartObj* thumbColor, DartObj* overlayColor, SemanticFormatterCallbackFFI* semanticFormatterCallback, int* autofocus, int* allowedInteraction, DartObj* padding, int* showValueIndicator, int* year2023);
    SliderObjSt (*adaptive)(double value, double* secondaryTrackValue, ValueChangedForDoubleFFI* onChanged, ValueChangedForDoubleFFI* onChangeStart, ValueChangedForDoubleFFI* onChangeEnd, double* min, double* max, int* divisions, char* label, DartObj* activeColor, DartObj* inactiveColor, DartObj* secondaryActiveColor, DartObj* thumbColor, DartObj* overlayColor, SemanticFormatterCallbackFFI* semanticFormatterCallback, int* autofocus, int* allowedInteraction, int* showValueIndicator, int* year2023);
  } slider;

  struct DrawerSt {
    DrawerObjSt (*drawer)(DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, double* width, DartObj* child, char* semanticLabel, int* clipBehavior);
  } drawer;

  struct TooltipSt {
    TooltipObjSt (*tooltip)(char* message, DartObj* richMessage, double* height, DartObj* constraints, DartObj* padding, DartObj* margin, double* verticalOffset, int* preferBelow, int* excludeFromSemantics, DartObj* decoration, DartObj* textStyle, int* textAlign, DartObj* waitDuration, DartObj* showDuration, DartObj* exitDuration, int* enableTapToDismiss, int* triggerMode, int* enableFeedback, TooltipTriggeredCallbackFFI* onTriggered, int* ignorePointer, DartObj* child);
    int (*dismissAllToolTips)(void);
  } tooltip;

  struct TabSt {
    TabObjSt (*tab)(char* text, DartObj* icon, DartObj* iconMargin, double* height, DartObj* child);
  } tab;

  struct TabBarSt {
    TabBarObjSt (*tabBar)(ArrayC tabs, int* isScrollable, DartObj* padding, DartObj* indicatorColor, int* automaticIndicatorColorAdjustment, double* indicatorWeight, DartObj* indicatorPadding, DartObj* indicator, int* indicatorSize, DartObj* dividerColor, double* dividerHeight, DartObj* labelColor, DartObj* labelStyle, DartObj* labelPadding, DartObj* unselectedLabelColor, DartObj* unselectedLabelStyle, int* dragStartBehavior, DartObj* overlayColor, int* enableFeedback, ValueChangedForIntFFI* onTap, TabValueChangedForBoolFFI* onHover, TabValueChangedForBoolFFI* onFocusChange, DartObj* splashBorderRadius, int* tabAlignment, int* indicatorAnimation);
    TabBarObjSt (*secondary)(ArrayC tabs, int* isScrollable, DartObj* padding, DartObj* indicatorColor, int* automaticIndicatorColorAdjustment, double* indicatorWeight, DartObj* indicatorPadding, DartObj* indicator, int* indicatorSize, DartObj* dividerColor, double* dividerHeight, DartObj* labelColor, DartObj* labelStyle, DartObj* labelPadding, DartObj* unselectedLabelColor, DartObj* unselectedLabelStyle, int* dragStartBehavior, DartObj* overlayColor, int* enableFeedback, ValueChangedForIntFFI* onTap, TabValueChangedForBoolFFI* onHover, TabValueChangedForBoolFFI* onFocusChange, DartObj* splashBorderRadius, int* tabAlignment, int* indicatorAnimation);
  } tabBar;

  struct TabBarViewSt {
    TabBarViewObjSt (*tabBarView)(ArrayC children, int* dragStartBehavior, double* viewportFraction, int* clipBehavior);
  } tabBarView;

  struct DefaultTabControllerSt {
    DefaultTabControllerObjSt (*defaultTabController)(int length, int* initialIndex, DartObj child, DartObj* animationDuration);
  } defaultTabController;

  struct CheckboxListTileSt {
    CheckboxListTileObjSt (*checkboxListTile)(int* value, ValueChangedForBoolOptFFI* onChanged, DartObj* activeColor, DartObj* fillColor, DartObj* checkColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, DartObj* shape, DartObj* side, int* isError, int* enabled, DartObj* tileColor, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* secondary, int* selected, int* controlAffinity, DartObj* contentPadding, int* tristate, DartObj* checkboxShape, DartObj* selectedTileColor, ValueChangedForBoolFFI* onFocusChange, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, char* checkboxSemanticLabel, double* checkboxScaleFactor, int* titleAlignment, int* internalAddSemanticForOnTap);
    CheckboxListTileObjSt (*adaptive)(int* value, ValueChangedForBoolOptFFI* onChanged, DartObj* activeColor, DartObj* fillColor, DartObj* checkColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, DartObj* shape, DartObj* side, int* isError, int* enabled, DartObj* tileColor, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* secondary, int* selected, int* controlAffinity, DartObj* contentPadding, int* tristate, DartObj* checkboxShape, DartObj* selectedTileColor, ValueChangedForBoolFFI* onFocusChange, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, char* checkboxSemanticLabel, double* checkboxScaleFactor, int* titleAlignment, int* internalAddSemanticForOnTap);
  } checkboxListTile;

  struct SwitchListTileSt {
    SwitchListTileObjSt (*switchListTile)(int value, ValueChangedForBoolFFI* onChanged, DartObj* activeColor, DartObj* activeThumbColor, DartObj* activeTrackColor, DartObj* inactiveThumbColor, DartObj* inactiveTrackColor, DartObj* thumbColor, DartObj* trackColor, DartObj* trackOutlineColor, DartObj* thumbIcon, int* materialTapTargetSize, int* dragStartBehavior, DartObj* overlayColor, double* splashRadius, ValueChangedForBoolFFI* onFocusChange, int* autofocus, DartObj* tileColor, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* contentPadding, DartObj* secondary, int* selected, int* controlAffinity, DartObj* shape, DartObj* selectedTileColor, DartObj* visualDensity, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, DartObj* hoverColor, int* internalAddSemanticForOnTap);
    SwitchListTileObjSt (*adaptive)(int value, ValueChangedForBoolFFI* onChanged, DartObj* activeColor, DartObj* activeThumbColor, DartObj* activeTrackColor, DartObj* inactiveThumbColor, DartObj* inactiveTrackColor, DartObj* thumbColor, DartObj* trackColor, DartObj* trackOutlineColor, DartObj* thumbIcon, int* materialTapTargetSize, int* dragStartBehavior, DartObj* overlayColor, double* splashRadius, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* applyCupertinoTheme, DartObj* tileColor, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* contentPadding, DartObj* secondary, int* selected, int* controlAffinity, DartObj* shape, DartObj* selectedTileColor, DartObj* visualDensity, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, DartObj* hoverColor, int* internalAddSemanticForOnTap);
  } switchListTile;

  struct BadgeSt {
    BadgeObjSt (*badge)(DartObj* backgroundColor, DartObj* textColor, double* smallSize, double* largeSize, DartObj* textStyle, DartObj* padding, DartObj* alignment, DartObj* offset, DartObj* label, int* isLabelVisible, DartObj* child);
    BadgeObjSt (*count)(DartObj* backgroundColor, DartObj* textColor, double* smallSize, double* largeSize, DartObj* textStyle, DartObj* padding, DartObj* alignment, DartObj* offset, int count, int* maxCount, int* isLabelVisible, DartObj* child);
  } badge;

  struct SelectableTextSt {
    SelectableTextObjSt (*selectableText)(char* data, DartObj* style, int* textAlign, int* textDirection, double* textScaleFactor, int* showCursor, int* autofocus, int* minLines, int* maxLines, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, DartObj* cursorColor, DartObj* selectionColor, int* selectionHeightStyle, int* selectionWidthStyle, int* dragStartBehavior, int* enableInteractiveSelection, GestureTapCallbackFFI* onTap, char* semanticsLabel, int* textWidthBasis);
    SelectableTextObjSt (*rich)(DartObj textSpan, DartObj* style, int* textAlign, int* textDirection, double* textScaleFactor, int* showCursor, int* autofocus, int* minLines, int* maxLines, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, DartObj* cursorColor, DartObj* selectionColor, int* selectionHeightStyle, int* selectionWidthStyle, int* dragStartBehavior, int* enableInteractiveSelection, GestureTapCallbackFFI* onTap, char* semanticsLabel, int* textWidthBasis);
  } selectableText;

  struct InkWellSt {
    InkWellObjSt (*inkWell)(DartObj* child, GestureTapCallbackFFI* onTap, GestureTapCallbackFFI* onDoubleTap, GestureLongPressCallbackFFI* onLongPress, GestureLongPressUpCallbackFFI* onLongPressUp, GestureTapDownCallbackFFI* onTapDown, GestureTapUpCallbackFFI* onTapUp, GestureTapCallbackFFI* onTapCancel, GestureTapCallbackFFI* onSecondaryTap, GestureTapUpCallbackFFI* onSecondaryTapUp, GestureTapDownCallbackFFI* onSecondaryTapDown, GestureTapCallbackFFI* onSecondaryTapCancel, ValueChangedForBoolFFI* onHighlightChanged, ValueChangedForBoolFFI* onHover, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* overlayColor, DartObj* splashColor, double* radius, DartObj* borderRadius, DartObj* customBorder, int* enableFeedback, int* excludeFromSemantics, int* canRequestFocus, ValueChangedForBoolFFI* onFocusChange, int* autofocus, DartObj* hoverDuration);
  } inkWell;

  struct InkResponseSt {
    InkResponseObjSt (*inkResponse)(DartObj* child, GestureTapCallbackFFI* onTap, GestureTapDownCallbackFFI* onTapDown, GestureTapUpCallbackFFI* onTapUp, GestureTapCallbackFFI* onTapCancel, GestureTapCallbackFFI* onDoubleTap, GestureLongPressCallbackFFI* onLongPress, GestureLongPressUpCallbackFFI* onLongPressUp, GestureTapCallbackFFI* onSecondaryTap, GestureTapUpCallbackFFI* onSecondaryTapUp, GestureTapDownCallbackFFI* onSecondaryTapDown, GestureTapCallbackFFI* onSecondaryTapCancel, ValueChangedForBoolFFI* onHighlightChanged, ValueChangedForBoolFFI* onHover, int* containedInkWell, int* highlightShape, double* radius, DartObj* borderRadius, DartObj* customBorder, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* overlayColor, DartObj* splashColor, int* enableFeedback, int* excludeFromSemantics, int* canRequestFocus, ValueChangedForBoolFFI* onFocusChange, int* autofocus, DartObj* hoverDuration);
  } inkResponse;

  struct DataTableSt {
    DataTableObjSt (*dataTable)(ArrayC columns, int* sortColumnIndex, int* sortAscending, ValueSetterForBoolOptFFI* onSelectAll, DartObj* decoration, DartObj* dataRowColor, double* dataRowHeight, double* dataRowMinHeight, double* dataRowMaxHeight, DartObj* dataTextStyle, DartObj* headingRowColor, double* headingRowHeight, DartObj* headingTextStyle, double* horizontalMargin, double* columnSpacing, int* showCheckboxColumn, int* showBottomBorder, double* dividerThickness, ArrayC rows, double* checkboxHorizontalMargin, int* clipBehavior);
  } dataTable;

  struct DataColumnSt {
    DataColumnObjSt (*dataColumn)(DartObj label, char* tooltip, int* numeric, DataColumnSortCallbackFFI* onSort, int* headingRowAlignment);
  } dataColumn;

  struct DataRowSt {
    DataRowObjSt (*dataRow)(int* selected, ValueChangedForBoolOptFFI* onSelectChanged, GestureLongPressCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, DartObj* color, ArrayC cells);
    DataRowObjSt (*byIndex)(int* index, int* selected, ValueChangedForBoolOptFFI* onSelectChanged, GestureLongPressCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHover, DartObj* color, ArrayC cells);
  } dataRow;

  struct DataCellSt {
    DataCellObjSt (*dataCell)(DartObj child, int* placeholder, int* showEditIcon, GestureTapCallbackFFI* onTap, GestureLongPressCallbackFFI* onLongPress, GestureTapDownCallbackFFI* onTapDown, GestureTapCallbackFFI* onDoubleTap, GestureTapCancelCallbackFFI* onTapCancel);
  } dataCell;

  struct DropdownMenuEntrySt {
    DartObj (*dropdownMenuEntry)(DartObj value, char* label, DartObj* labelWidget, DartObj* leadingIcon, DartObj* trailingIcon, int* enabled);
  } dropdownMenuEntry;

  struct DropdownMenuItemSt {
    DropdownMenuItemObjSt (*dropdownMenuItem)(VoidCallbackFFI* onTap, DartObj* value, int* enabled, DartObj* alignment, DartObj child);
  } dropdownMenuItem;

  struct DropdownButtonSt {
    DropdownButtonObjSt (*dropdownButton)(ArrayC* items, DropdownButtonBuilderFFI* selectedItemBuilder, DartObj* value, DartObj* hint, DartObj* disabledHint, ValueChangedForTOptFFI* onChanged, VoidCallbackFFI* onTap, int* elevation, DartObj* style, DartObj* underline, DartObj* icon, DartObj* iconDisabledColor, DartObj* iconEnabledColor, double* iconSize, int* isDense, int* isExpanded, double* itemHeight, double* menuWidth, DartObj* focusColor, int* autofocus, DartObj* dropdownColor, double* menuMaxHeight, int* enableFeedback, DartObj* alignment, DartObj* borderRadius, DartObj* padding, int* barrierDismissible);
  } dropdownButton;

  struct RadioSt {
    RadioObjSt (*radio)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, DartObj* activeColor, DartObj* fillColor, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, int* enabled, DartObj* backgroundColor, DartObj* side, double* innerRadius);
    RadioObjSt (*adaptive)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, DartObj* activeColor, DartObj* fillColor, DartObj* focusColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* visualDensity, int* autofocus, int* useCupertinoCheckmarkStyle, int* enabled, DartObj* backgroundColor, DartObj* side, double* innerRadius);
  } radio;

  struct RadioGroupSt {
    RadioGroupObjSt (*radioGroup)(DartObj* groupValue, ValueChangedForTOptFFI onChanged, DartObj child);
  } radioGroup;

  struct RadioListTileSt {
    RadioListTileObjSt (*radioListTile)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, DartObj* activeColor, DartObj* fillColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* secondary, int* selected, int* controlAffinity, int* autofocus, DartObj* contentPadding, DartObj* shape, DartObj* tileColor, DartObj* selectedTileColor, DartObj* visualDensity, ValueChangedForBoolFFI* onFocusChange, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, double* radioScaleFactor, int* titleAlignment, int* enabled, int* internalAddSemanticForOnTap, DartObj* radioBackgroundColor, DartObj* radioSide, double* radioInnerRadius);
    RadioListTileObjSt (*adaptive)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, DartObj* activeColor, DartObj* fillColor, DartObj* hoverColor, DartObj* overlayColor, double* splashRadius, int* materialTapTargetSize, DartObj* title, DartObj* subtitle, int* isThreeLine, int* dense, DartObj* secondary, int* selected, int* controlAffinity, int* autofocus, DartObj* contentPadding, DartObj* shape, DartObj* tileColor, DartObj* selectedTileColor, DartObj* visualDensity, ValueChangedForBoolFFI* onFocusChange, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, double* radioScaleFactor, int* enabled, int* useCupertinoCheckmarkStyle, int* titleAlignment, int* internalAddSemanticForOnTap, DartObj* radioBackgroundColor, DartObj* radioSide, double* radioInnerRadius);
  } radioListTile;

  struct ExpansionTileSt {
    ExpansionTileObjSt (*expansionTile)(DartObj* leading, DartObj title, DartObj* subtitle, ValueChangedForBoolFFI* onExpansionChanged, ArrayC* children, DartObj* trailing, int* showTrailingIcon, int* initiallyExpanded, int* maintainState, DartObj* tilePadding, int* expandedCrossAxisAlignment, DartObj* expandedAlignment, DartObj* childrenPadding, DartObj* backgroundColor, DartObj* collapsedBackgroundColor, DartObj* textColor, DartObj* collapsedTextColor, DartObj* iconColor, DartObj* collapsedIconColor, DartObj* shape, DartObj* collapsedShape, int* clipBehavior, int* controlAffinity, int* dense, DartObj* splashColor, DartObj* visualDensity, double* minTileHeight, int* enableFeedback, int* enabled, int* internalAddSemanticForOnTap);
  } expansionTile;

  struct ExpansionPanelSt {
    DartObj (*expansionPanel)(ExpansionPanelHeaderBuilderFFI headerBuilder, DartObj body, int* isExpanded, int* canTapOnHeader, DartObj* backgroundColor, DartObj* splashColor, DartObj* highlightColor);
  } expansionPanel;

  struct ExpansionPanelListSt {
    ExpansionPanelListObjSt (*expansionPanelList)(ArrayC* children, ExpansionPanelCallbackFFI* expansionCallback, DartObj* animationDuration, DartObj* dividerColor, double* elevation, DartObj* expandIconColor, double* materialGapSize);
    ExpansionPanelListObjSt (*radio)(ArrayC* children, ExpansionPanelCallbackFFI* expansionCallback, DartObj* animationDuration, DartObj* initialOpenPanelValue, DartObj* dividerColor, double* elevation, DartObj* expandIconColor, double* materialGapSize);
  } expansionPanelList;

  struct ExpansionPanelRadioSt {
    DartObj (*expansionPanelRadio)(DartObj value, ExpansionPanelHeaderBuilderFFI headerBuilder, DartObj body, int* canTapOnHeader, DartObj* backgroundColor, DartObj* splashColor, DartObj* highlightColor);
  } expansionPanelRadio;

  struct NavigationRailSt {
    NavigationRailObjSt (*navigationRail)(DartObj* backgroundColor, int* extended, DartObj* leading, DartObj* trailing, ArrayC destinations, int* selectedIndex, ValueChangedForIntFFI* onDestinationSelected, double* elevation, double* groupAlignment, int* labelType, DartObj* unselectedLabelTextStyle, DartObj* selectedLabelTextStyle, DartObj* unselectedIconTheme, DartObj* selectedIconTheme, double* minWidth, double* minExtendedWidth, int* useIndicator, DartObj* indicatorColor, DartObj* indicatorShape, int* leadingAtTop, int* trailingAtBottom, int* scrollable, int* mainAxisAlignment);
    DartObj (*extendedAnimation)(DartObj context);
  } navigationRail;

  struct NavigationRailDestinationSt {
    DartObj (*navigationRailDestination)(DartObj icon, DartObj* selectedIcon, DartObj* indicatorColor, DartObj* indicatorShape, DartObj label, DartObj* padding, int* disabled);
  } navigationRailDestination;

  struct NavigationBarSt {
    NavigationBarObjSt (*navigationBar)(DartObj* animationDuration, int* selectedIndex, ArrayC destinations, ValueChangedForIntFFI* onDestinationSelected, DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* indicatorColor, DartObj* indicatorShape, double* height, int* labelBehavior, DartObj* overlayColor, DartObj* labelTextStyle, DartObj* labelPadding, int* maintainBottomViewPadding);
  } navigationBar;

  struct NavigationDestinationSt {
    NavigationDestinationObjSt (*navigationDestination)(DartObj icon, DartObj* selectedIcon, char* label, char* tooltip, int* enabled);
  } navigationDestination;

  struct NavigationDrawerSt {
    NavigationDrawerObjSt (*navigationDrawer)(ArrayC children, DartObj* header, DartObj* footer, DartObj* backgroundColor, DartObj* shadowColor, DartObj* surfaceTintColor, double* elevation, DartObj* indicatorColor, DartObj* indicatorShape, ValueChangedForIntFFI* onDestinationSelected, int* selectedIndex, DartObj* tilePadding);
  } navigationDrawer;

  struct NavigationDrawerDestinationSt {
    NavigationDrawerDestinationObjSt (*navigationDrawerDestination)(DartObj* backgroundColor, DartObj icon, DartObj* selectedIcon, DartObj label, int* enabled);
  } navigationDrawerDestination;

  struct PopupMenuButtonSt {
    PopupMenuButtonObjSt (*popupMenuButton)(PopupMenuItemBuilderForTFFI itemBuilder, DartObj* initialValue, VoidCallbackFFI* onOpened, PopupMenuItemSelectedForTFFI* onSelected, PopupMenuCanceledFFI* onCanceled, char* tooltip, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* padding, DartObj* menuPadding, DartObj* child, DartObj* borderRadius, double* splashRadius, DartObj* icon, double* iconSize, DartObj* offset, int* enabled, DartObj* shape, DartObj* color, DartObj* iconColor, int* enableFeedback, DartObj* constraints, int* position, int* clipBehavior, int* useRootNavigator, int* requestFocus);
  } popupMenuButton;

  struct PopupMenuItemSt {
    PopupMenuItemObjSt (*popupMenuItem)(DartObj* value, VoidCallbackFFI* onTap, int* enabled, double* height, DartObj* padding, DartObj* textStyle, DartObj* labelTextStyle, DartObj* child);
  } popupMenuItem;

  struct PopupMenuDividerSt {
    PopupMenuDividerObjSt (*popupMenuDivider)(double* height, double* thickness, double* indent, double* endIndent, DartObj* radius, DartObj* color);
  } popupMenuDivider;

  struct CheckedPopupMenuItemSt {
    CheckedPopupMenuItemObjSt (*checkedPopupMenuItem)(DartObj* value, int* checked, int* enabled, DartObj* padding, double* height, DartObj* labelTextStyle, DartObj* child, VoidCallbackFFI* onTap);
  } checkedPopupMenuItem;

  struct CircleAvatarSt {
    CircleAvatarObjSt (*circleAvatar)(DartObj* child, DartObj* backgroundColor, DartObj* foregroundColor, double* radius, double* minRadius, double* maxRadius);
  } circleAvatar;

  struct ScrollbarSt {
    ScrollbarObjSt (*scrollbar)(DartObj child, int* thumbVisibility, int* trackVisibility, double* thickness, DartObj* radius, int* interactive, int* scrollbarOrientation);
  } scrollbar;

  struct MenuBarSt {
    MenuBarObjSt (*menuBar)(int* clipBehavior, ArrayC children);
  } menuBar;

  struct MenuAnchorSt {
    MenuAnchorObjSt (*menuAnchor)(DartObj* alignmentOffset, DartObj* reservedPadding, int* clipBehavior, int* anchorTapClosesMenu, int* consumeOutsideTap, VoidCallbackFFI* onOpen, VoidCallbackFFI* onClose, int* crossAxisUnconstrained, int* useRootOverlay, int* animated, ValueChangedForAnimationStatusFFI* onAnimationStatusChanged, ArrayC menuChildren, DartObj* child);
  } menuAnchor;

  struct SubmenuButtonSt {
    SubmenuButtonObjSt (*submenuButton)(ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, VoidCallbackFFI* onOpen, VoidCallbackFFI* onClose, DartObj* alignmentOffset, int* clipBehavior, DartObj* leadingIcon, DartObj* trailingIcon, DartObj* submenuIcon, int* useRootOverlay, DartObj* hoverOpenDelay, int* animated, ValueChangedForAnimationStatusFFI* onAnimationStatusChanged, ArrayC menuChildren, DartObj* child);
  } submenuButton;

  struct MenuItemButtonSt {
    MenuItemButtonObjSt (*menuItemButton)(VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onHover, int* requestFocusOnHover, ValueChangedForBoolFFI* onFocusChange, int* autofocus, char* semanticsLabel, int* clipBehavior, DartObj* leadingIcon, DartObj* trailingIcon, int* closeOnActivate, int* overflowAxis, DartObj* child);
  } menuItemButton;

  struct CheckboxMenuButtonSt {
    CheckboxMenuButtonObjSt (*checkboxMenuButton)(int* value, int* tristate, int* isError, ValueChangedForBoolOptFFI* onChanged, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* clipBehavior, DartObj* trailingIcon, int* closeOnActivate, DartObj* child);
  } checkboxMenuButton;

  struct RadioMenuButtonSt {
    RadioMenuButtonObjSt (*radioMenuButton)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, ValueChangedForBoolFFI* onHover, ValueChangedForBoolFFI* onFocusChange, int* clipBehavior, DartObj* trailingIcon, int* closeOnActivate, DartObj* child);
  } radioMenuButton;

  struct DatePickerDialogSt {
    DatePickerDialogObjSt (*datePickerDialog)(DartObj* initialDate, DartObj firstDate, DartObj lastDate, DartObj* currentDate, int* initialEntryMode, SelectableDayPredicateFFI* selectableDayPredicate, char* cancelText, char* confirmText, char* helpText, int* initialCalendarMode, char* errorFormatText, char* errorInvalidText, char* fieldHintText, char* fieldLabelText, char* restorationId, ValueChangedForDatePickerEntryModeFFI* onDatePickerModeChange, DartObj* switchToInputEntryModeIcon, DartObj* switchToCalendarEntryModeIcon, DartObj* insetPadding);
  } datePickerDialog;

  struct CalendarDatePickerSt {
    CalendarDatePickerObjSt (*calendarDatePicker)(DartObj* initialDate, DartObj firstDate, DartObj lastDate, DartObj* currentDate, ValueChangedForDateTimeFFI onDateChanged, ValueChangedForDateTimeFFI* onDisplayedMonthChanged, int* initialCalendarMode, SelectableDayPredicateFFI* selectableDayPredicate);
  } calendarDatePicker;

  struct TimePickerDialogSt {
    TimePickerDialogObjSt (*timePickerDialog)(DartObj initialTime, char* cancelText, char* confirmText, char* helpText, char* errorInvalidText, char* hourLabelText, char* minuteLabelText, char* restorationId, int* initialEntryMode, int* orientation, EntryModeChangeCallbackFFI* onEntryModeChanged, DartObj* switchToInputEntryModeIcon, DartObj* switchToTimerEntryModeIcon, int* emptyInitialInput);
  } timePickerDialog;

  struct DateRangePickerDialogSt {
    DateRangePickerDialogObjSt (*dateRangePickerDialog)(DartObj firstDate, DartObj lastDate, DartObj* currentDate, int* initialEntryMode, char* helpText, char* cancelText, char* confirmText, char* saveText, char* errorInvalidRangeText, char* errorFormatText, char* errorInvalidText, char* fieldStartHintText, char* fieldEndHintText, char* fieldStartLabelText, char* fieldEndLabelText, char* restorationId, DartObj* switchToInputEntryModeIcon, DartObj* switchToCalendarEntryModeIcon, SelectableDayForRangePredicateFFI* selectableDayPredicate);
  } dateRangePickerDialog;

  struct YearPickerSt {
    YearPickerObjSt (*yearPicker)(DartObj* currentDate, DartObj firstDate, DartObj lastDate, DartObj* initialDate, DartObj* selectedDate, ValueChangedForDateTimeFFI onChanged, int* dragStartBehavior);
  } yearPicker;

  struct InputDatePickerFormFieldSt {
    InputDatePickerFormFieldObjSt (*inputDatePickerFormField)(DartObj* initialDate, DartObj firstDate, DartObj lastDate, ValueChangedForDateTimeFFI* onDateSubmitted, ValueChangedForDateTimeFFI* onDateSaved, SelectableDayPredicateFFI* selectableDayPredicate, char* errorFormatText, char* errorInvalidText, char* fieldHintText, char* fieldLabelText, int* autofocus, int* acceptEmptyDate);
  } inputDatePickerFormField;

  struct SearchBarSt {
    SearchBarObjSt (*searchBar)(char* hintText, DartObj* leading, ArrayC* trailing, GestureTapCallbackFFI* onTap, TapRegionCallbackFFI* onTapOutside, ValueChangedForStringFFI* onChanged, ValueChangedForStringFFI* onSubmitted, DartObj* constraints, double* elevation, DartObj* backgroundColor, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* overlayColor, DartObj* side, DartObj* shape, DartObj* padding, DartObj* textStyle, DartObj* hintStyle, int* textCapitalization, int* enabled, int* autoFocus, int* textInputAction, DartObj* scrollPadding, int* readOnly, int* smartDashesType, int* smartQuotesType);
  } searchBar;

  struct CupertinoAppSt {
    CupertinoAppObjSt (*cupertinoApp)(DartObj* home, DartObj* theme, char* initialRoute, TransitionBuilderFFI* builder, char* title, GenerateAppTitleFFI* onGenerateTitle, DartObj* color, int* showPerformanceOverlay, int* checkerboardRasterCacheImages, int* checkerboardOffscreenLayers, int* showSemanticsDebugger, int* debugShowCheckedModeBanner, char* restorationScopeId, int* useInheritedMediaQuery);
    CupertinoAppObjSt (*router)(DartObj* theme, TransitionBuilderFFI* builder, char* title, GenerateAppTitleFFI* onGenerateTitle, DartObj* color, int* showPerformanceOverlay, int* checkerboardRasterCacheImages, int* checkerboardOffscreenLayers, int* showSemanticsDebugger, int* debugShowCheckedModeBanner, char* restorationScopeId, int* useInheritedMediaQuery);
  } cupertinoApp;

  struct CupertinoThemeDataSt {
    CupertinoThemeDataObjSt (*cupertinoThemeData)(int* brightness, DartObj* primaryColor, DartObj* primaryContrastingColor, DartObj* textTheme, DartObj* barBackgroundColor, DartObj* scaffoldBackgroundColor, DartObj* selectionHandleColor, int* applyThemeToAll);
    CupertinoThemeDataObjSt (*raw)(int brightness, DartObj primaryColor, DartObj primaryContrastingColor, DartObj textTheme, DartObj barBackgroundColor, DartObj scaffoldBackgroundColor, DartObj selectionHandleColor, int applyThemeToAll);
  } cupertinoThemeData;

  struct CupertinoPageScaffoldSt {
    CupertinoPageScaffoldObjSt (*cupertinoPageScaffold)(DartObj* navigationBar, DartObj* backgroundColor, int* resizeToAvoidBottomInset, DartObj child);
  } cupertinoPageScaffold;

  struct CupertinoNavigationBarSt {
    CupertinoNavigationBarObjSt (*cupertinoNavigationBar)(DartObj* leading, int* automaticallyImplyLeading, int* automaticallyImplyMiddle, char* previousPageTitle, DartObj* middle, DartObj* trailing, DartObj* border, DartObj* backgroundColor, int* automaticBackgroundVisibility, int* enableBackgroundFilterBlur, int* brightness, int* transitionBetweenRoutes, DartObj* bottom);
    CupertinoNavigationBarObjSt (*large)(DartObj* largeTitle, DartObj* leading, int* automaticallyImplyLeading, int* automaticallyImplyTitle, char* previousPageTitle, DartObj* trailing, DartObj* border, DartObj* backgroundColor, int* automaticBackgroundVisibility, int* enableBackgroundFilterBlur, int* brightness, int* transitionBetweenRoutes, DartObj* bottom);
  } cupertinoNavigationBar;

  struct CupertinoSliverNavigationBarSt {
    CupertinoSliverNavigationBarObjSt (*cupertinoSliverNavigationBar)(DartObj* largeTitle, DartObj* leading, int* automaticallyImplyLeading, int* automaticallyImplyTitle, int* alwaysShowMiddle, char* previousPageTitle, DartObj* middle, DartObj* trailing, DartObj* border, DartObj* backgroundColor, int* automaticBackgroundVisibility, int* enableBackgroundFilterBlur, int* brightness, int* transitionBetweenRoutes, int* stretch, DartObj* bottom, int* bottomMode);
    CupertinoSliverNavigationBarObjSt (*search)(DartObj searchField, DartObj* largeTitle, DartObj* leading, int* automaticallyImplyLeading, int* automaticallyImplyTitle, int* alwaysShowMiddle, char* previousPageTitle, DartObj* middle, DartObj* trailing, DartObj* border, DartObj* backgroundColor, int* automaticBackgroundVisibility, int* enableBackgroundFilterBlur, int* brightness, int* transitionBetweenRoutes, int* stretch, int* bottomMode, ValueChangedForBoolFFI* onSearchableBottomTap);
  } cupertinoSliverNavigationBar;

  struct CupertinoTabViewSt {
    CupertinoTabViewObjSt (*cupertinoTabView)(WidgetBuilderFFI* builder, char* defaultTitle, char* restorationScopeId);
  } cupertinoTabView;

  struct CupertinoButtonSt {
    CupertinoButtonObjSt (*cupertinoButton)(DartObj child, int* sizeStyle, DartObj* padding, DartObj* color, DartObj* foregroundColor, DartObj* disabledColor, double* minSize, DartObj* minimumSize, double* pressedOpacity, DartObj* borderRadius, DartObj* alignment, DartObj* focusColor, ValueChangedForBoolFFI* onFocusChange, int* autofocus, VoidCallbackFFI* onLongPress, VoidCallbackFFI* onPressed);
    CupertinoButtonObjSt (*tinted)(DartObj child, int* sizeStyle, DartObj* padding, DartObj* color, DartObj* foregroundColor, DartObj* disabledColor, double* minSize, DartObj* minimumSize, double* pressedOpacity, DartObj* borderRadius, DartObj* alignment, DartObj* focusColor, ValueChangedForBoolFFI* onFocusChange, int* autofocus, VoidCallbackFFI* onLongPress, VoidCallbackFFI* onPressed);
    CupertinoButtonObjSt (*filled)(DartObj child, int* sizeStyle, DartObj* padding, DartObj* color, DartObj* disabledColor, DartObj* foregroundColor, double* minSize, DartObj* minimumSize, double* pressedOpacity, DartObj* borderRadius, DartObj* alignment, DartObj* focusColor, ValueChangedForBoolFFI* onFocusChange, int* autofocus, VoidCallbackFFI* onLongPress, VoidCallbackFFI* onPressed);
    double (*tapMoveSlop)(void);
  } cupertinoButton;

  struct CupertinoSwitchSt {
    CupertinoSwitchObjSt (*cupertinoSwitch)(int value, ValueChangedForBoolFFI* onChanged, DartObj* activeColor, DartObj* trackColor, DartObj* activeTrackColor, DartObj* inactiveTrackColor, DartObj* thumbColor, DartObj* inactiveThumbColor, int* applyTheme, DartObj* focusColor, DartObj* onLabelColor, DartObj* offLabelColor, DartObj* trackOutlineColor, double* trackOutlineWidth, DartObj* thumbIcon, ValueChangedForBoolFFI* onFocusChange, int* autofocus, int* dragStartBehavior);
  } cupertinoSwitch;

  struct CupertinoSliderSt {
    CupertinoSliderObjSt (*cupertinoSlider)(double value, ValueChangedForDoubleFFI* onChanged, ValueChangedForDoubleFFI* onChangeStart, ValueChangedForDoubleFFI* onChangeEnd, double* min, double* max, int* divisions, DartObj* activeColor, DartObj* thumbColor);
  } cupertinoSlider;

  struct CupertinoSearchTextFieldSt {
    CupertinoSearchTextFieldObjSt (*cupertinoSearchTextField)(ValueChangedForStringFFI* onChanged, ValueChangedForStringFFI* onSubmitted, DartObj* style, char* placeholder, DartObj* placeholderStyle, DartObj* decoration, DartObj* backgroundColor, DartObj* borderRadius, DartObj* padding, DartObj* itemColor, double* itemSize, DartObj* prefixInsets, DartObj* prefixIcon, DartObj* suffixInsets, DartObj* suffixIcon, int* suffixMode, VoidCallbackFFI* onSuffixTap, char* restorationId, int* smartQuotesType, int* smartDashesType, int* enableIMEPersonalizedLearning, int* autofocus, VoidCallbackFFI* onTap, int* autocorrect, int* enabled, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, int* cursorOpacityAnimates, DartObj* cursorColor);
  } cupertinoSearchTextField;

  struct CupertinoActivityIndicatorSt {
    CupertinoActivityIndicatorObjSt (*cupertinoActivityIndicator)(DartObj* color, int* animating, double* radius);
    CupertinoActivityIndicatorObjSt (*partiallyRevealed)(DartObj* color, double* radius, double* progress);
  } cupertinoActivityIndicator;

  struct CupertinoListSectionSt {
    CupertinoListSectionObjSt (*cupertinoListSection)(ArrayC* children, DartObj* header, DartObj* footer, DartObj* margin, DartObj* backgroundColor, DartObj* decoration, int* clipBehavior, double* dividerMargin, double* additionalDividerMargin, double* topMargin, int* hasLeading, DartObj* separatorColor);
    CupertinoListSectionObjSt (*insetGrouped)(ArrayC* children, DartObj* header, DartObj* footer, DartObj* margin, DartObj* backgroundColor, DartObj* decoration, int* clipBehavior, double* dividerMargin, double* additionalDividerMargin, double* topMargin, int* hasLeading, DartObj* separatorColor);
  } cupertinoListSection;

  struct CupertinoListTileSt {
    CupertinoListTileObjSt (*cupertinoListTile)(DartObj title, DartObj* subtitle, DartObj* additionalInfo, DartObj* leading, DartObj* trailing, VoidCallbackFFI* onTap, DartObj* backgroundColor, DartObj* backgroundColorActivated, DartObj* padding, double* leadingSize, double* leadingToTitle);
    CupertinoListTileObjSt (*notched)(DartObj title, DartObj* subtitle, DartObj* additionalInfo, DartObj* leading, DartObj* trailing, VoidCallbackFFI* onTap, DartObj* backgroundColor, DartObj* backgroundColorActivated, DartObj* padding, double* leadingSize, double* leadingToTitle);
  } cupertinoListTile;

  struct CupertinoListTileChevronSt {
    CupertinoListTileChevronObjSt (*cupertinoListTileChevron)(void);
  } cupertinoListTileChevron;

  struct CupertinoFormSectionSt {
    CupertinoFormSectionObjSt (*cupertinoFormSection)(ArrayC children, DartObj* header, DartObj* footer, DartObj* margin, DartObj* backgroundColor, DartObj* decoration, int* clipBehavior);
    CupertinoFormSectionObjSt (*insetGrouped)(ArrayC children, DartObj* header, DartObj* footer, DartObj* margin, DartObj* backgroundColor, DartObj* decoration, int* clipBehavior);
  } cupertinoFormSection;

  struct CupertinoFormRowSt {
    CupertinoFormRowObjSt (*cupertinoFormRow)(DartObj child, DartObj* prefix, DartObj* padding, DartObj* helper, DartObj* error);
  } cupertinoFormRow;

  struct CupertinoPickerSt {
    CupertinoPickerObjSt (*cupertinoPicker)(double* diameterRatio, DartObj* backgroundColor, double* offAxisFraction, int* useMagnifier, double* magnification, double* squeeze, int* changeReportingBehavior, double itemExtent, ValueChangedForIntFFI* onSelectedItemChanged, ArrayC children, DartObj* selectionOverlay, int* looping);
    CupertinoPickerObjSt (*builder)(double* diameterRatio, DartObj* backgroundColor, double* offAxisFraction, int* useMagnifier, double* magnification, double* squeeze, int* changeReportingBehavior, double itemExtent, ValueChangedForIntFFI* onSelectedItemChanged, NullableIndexedWidgetBuilderFFI itemBuilder, int* childCount, DartObj* selectionOverlay);
  } cupertinoPicker;

  struct CupertinoAlertDialogSt {
    CupertinoAlertDialogObjSt (*cupertinoAlertDialog)(DartObj* title, DartObj* content, ArrayC* actions, DartObj* insetAnimationDuration, DartObj* insetAnimationCurve);
  } cupertinoAlertDialog;

  struct CupertinoActionSheetSt {
    CupertinoActionSheetObjSt (*cupertinoActionSheet)(DartObj* title, DartObj* message, ArrayC* actions, DartObj* cancelButton);
  } cupertinoActionSheet;

  struct CupertinoDialogActionSt {
    CupertinoDialogActionObjSt (*cupertinoDialogAction)(VoidCallbackFFI* onPressed, int* isDefaultAction, int* isDestructiveAction, DartObj* textStyle, DartObj child);
  } cupertinoDialogAction;

  struct CupertinoActionSheetActionSt {
    CupertinoActionSheetActionObjSt (*cupertinoActionSheetAction)(VoidCallbackFFI onPressed, int* isDefaultAction, int* isDestructiveAction, DartObj* focusColor, DartObj child);
  } cupertinoActionSheetAction;

  struct CupertinoTextFieldSt {
    CupertinoTextFieldObjSt (*cupertinoTextField)(DartObj* groupId, DartObj* decoration, DartObj* padding, char* placeholder, DartObj* placeholderStyle, DartObj* prefix, int* prefixMode, DartObj* suffix, int* suffixMode, int* crossAxisAlignment, int* clearButtonMode, char* clearButtonSemanticLabel, int* textInputAction, int* textCapitalization, DartObj* style, int* textAlign, int* textDirection, int* readOnly, int* showCursor, int* autofocus, char* obscuringCharacter, int* obscureText, int* autocorrect, int* smartDashesType, int* smartQuotesType, int* enableSuggestions, int* maxLines, int* minLines, int* expands, int* maxLength, int* maxLengthEnforcement, ValueChangedForStringFFI* onChanged, VoidCallbackFFI* onEditingComplete, ValueChangedForStringFFI* onSubmitted, TapRegionCallbackFFI* onTapOutside, TapRegionCallbackFFI* onTapUpOutside, int* enabled, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, int* cursorOpacityAnimates, DartObj* cursorColor, int* selectionHeightStyle, int* selectionWidthStyle, int* keyboardAppearance, DartObj* scrollPadding, int* dragStartBehavior, int* enableInteractiveSelection, int* selectAllOnFocus, GestureTapCallbackFFI* onTap, char*** autofillHints, int* clipBehavior, char* restorationId, int* scribbleEnabled, int* stylusHandwritingEnabled, int* enableIMEPersonalizedLearning, int* enableInlinePrediction);
    CupertinoTextFieldObjSt (*borderless)(DartObj* groupId, DartObj* decoration, DartObj* padding, char* placeholder, DartObj* placeholderStyle, DartObj* prefix, int* prefixMode, DartObj* suffix, int* suffixMode, int* crossAxisAlignment, int* clearButtonMode, char* clearButtonSemanticLabel, int* textInputAction, int* textCapitalization, DartObj* style, int* textAlign, int* textDirection, int* readOnly, int* showCursor, int* autofocus, char* obscuringCharacter, int* obscureText, int* autocorrect, int* smartDashesType, int* smartQuotesType, int* enableSuggestions, int* maxLines, int* minLines, int* expands, int* maxLength, int* maxLengthEnforcement, ValueChangedForStringFFI* onChanged, VoidCallbackFFI* onEditingComplete, ValueChangedForStringFFI* onSubmitted, TapRegionCallbackFFI* onTapOutside, TapRegionCallbackFFI* onTapUpOutside, int* enabled, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, int* cursorOpacityAnimates, DartObj* cursorColor, int* selectionHeightStyle, int* selectionWidthStyle, int* keyboardAppearance, DartObj* scrollPadding, int* dragStartBehavior, int* enableInteractiveSelection, int* selectAllOnFocus, GestureTapCallbackFFI* onTap, char*** autofillHints, int* clipBehavior, char* restorationId, int* scribbleEnabled, int* stylusHandwritingEnabled, int* enableIMEPersonalizedLearning, int* enableInlinePrediction);
  } cupertinoTextField;

  struct CupertinoCheckboxSt {
    CupertinoCheckboxObjSt (*cupertinoCheckbox)(int* value, int* tristate, ValueChangedForBoolOptFFI* onChanged, DartObj* activeColor, DartObj* inactiveColor, DartObj* fillColor, DartObj* checkColor, DartObj* focusColor, int* autofocus, DartObj* side, DartObj* shape, DartObj* tapTargetSize, char* semanticLabel);
  } cupertinoCheckbox;

  struct CupertinoExpansionTileSt {
    CupertinoExpansionTileObjSt (*cupertinoExpansionTile)(DartObj title, DartObj child, int* transitionMode);
  } cupertinoExpansionTile;

  struct CupertinoTimerPickerSt {
    CupertinoTimerPickerObjSt (*cupertinoTimerPicker)(int* mode, DartObj* initialTimerDuration, int* minuteInterval, int* secondInterval, DartObj* alignment, DartObj* backgroundColor, double* itemExtent, ValueChangedForDurationFFI onTimerDurationChanged, int* changeReportingBehavior, SelectionOverlayBuilderFFI* selectionOverlayBuilder);
  } cupertinoTimerPicker;

  struct CupertinoNavigationBarBackButtonSt {
    CupertinoNavigationBarBackButtonObjSt (*cupertinoNavigationBarBackButton)(DartObj* color, char* previousPageTitle, VoidCallbackFFI* onPressed);
  } cupertinoNavigationBarBackButton;

  struct CupertinoTabBarSt {
    CupertinoTabBarObjSt (*cupertinoTabBar)(ArrayC items, ValueChangedForIntFFI* onTap, int* currentIndex, DartObj* backgroundColor, DartObj* activeColor, DartObj* inactiveColor, double* iconSize, double* height, DartObj* border);
  } cupertinoTabBar;

  struct BottomNavigationBarItemSt {
    DartObj (*bottomNavigationBarItem)(DartObj icon, char* label, DartObj* activeIcon, DartObj* backgroundColor, char* tooltip, char* semanticsLabel);
  } bottomNavigationBarItem;

  struct CupertinoTabScaffoldSt {
    CupertinoTabScaffoldObjSt (*cupertinoTabScaffold)(DartObj tabBar, IndexedWidgetBuilderFFI tabBuilder, DartObj* backgroundColor, int* resizeToAvoidBottomInset, char* restorationId);
  } cupertinoTabScaffold;

  struct CupertinoContextMenuSt {
    CupertinoContextMenuObjSt (*cupertinoContextMenu)(ArrayC actions, DartObj child, int* enableHapticFeedback);
    CupertinoContextMenuObjSt (*builder)(ArrayC actions, CupertinoContextMenuBuilderFFI builder, int* enableHapticFeedback);
  } cupertinoContextMenu;

  struct CupertinoContextMenuActionSt {
    CupertinoContextMenuActionObjSt (*cupertinoContextMenuAction)(DartObj child, int* isDefaultAction, int* isDestructiveAction, VoidCallbackFFI* onPressed, DartObj* trailingIcon);
  } cupertinoContextMenuAction;

  struct LayoutBuilderSt {
    LayoutBuilderObjSt (*layoutBuilder)(DartObjCallbackDartObjBoxConstraintsObjStFFI builder);
  } layoutBuilder;

  struct OrientationBuilderSt {
    OrientationBuilderObjSt (*orientationBuilder)(OrientationWidgetBuilderFFI builder);
  } orientationBuilder;

  struct PreferredSizeSt {
    PreferredSizeObjSt (*preferredSize)(DartObj preferredSize, DartObj child);
  } preferredSize;

  struct IconThemeSt {
    IconThemeObjSt (*iconTheme)(DartObj data, DartObj child);
    DartObj (*merge)(DartObj data, DartObj child);
    IconThemeDataObjSt (*of)(DartObj context);
  } iconTheme;

  struct BackButtonSt {
    BackButtonObjSt (*backButton)(DartObj* color, VoidCallbackFFI* onPressed);
  } backButton;

  struct CloseButtonSt {
    CloseButtonObjSt (*closeButton)(DartObj* color, VoidCallbackFFI* onPressed);
  } closeButton;

  struct DrawerButtonSt {
    DrawerButtonObjSt (*drawerButton)(DartObj* color, VoidCallbackFFI* onPressed);
  } drawerButton;

  struct EndDrawerButtonSt {
    EndDrawerButtonObjSt (*endDrawerButton)(DartObj* color, VoidCallbackFFI* onPressed);
  } endDrawerButton;

  struct BackButtonIconSt {
    BackButtonIconObjSt (*backButtonIcon)(void);
  } backButtonIcon;

  struct CloseButtonIconSt {
    CloseButtonIconObjSt (*closeButtonIcon)(void);
  } closeButtonIcon;

  struct DrawerButtonIconSt {
    DrawerButtonIconObjSt (*drawerButtonIcon)(void);
  } drawerButtonIcon;

  struct EndDrawerButtonIconSt {
    EndDrawerButtonIconObjSt (*endDrawerButtonIcon)(void);
  } endDrawerButtonIcon;

  struct AnimatedThemeSt {
    AnimatedThemeObjSt (*animatedTheme)(DartObj data, DartObj* curve, DartObj* duration, VoidCallbackFFI* onEnd, DartObj child);
  } animatedTheme;

  struct AboutDialogSt {
    AboutDialogObjSt (*aboutDialog)(char* applicationName, char* applicationVersion, DartObj* applicationIcon, char* applicationLegalese, ArrayC* children);
    AboutDialogObjSt (*adaptive)(char* applicationName, char* applicationVersion, DartObj* applicationIcon, char* applicationLegalese, ArrayC* children);
  } aboutDialog;

  struct FocusSt {
    FocusObjSt (*focus)(DartObj child, int* autofocus, ValueChangedForBoolFFI* onFocusChange, int* canRequestFocus, int* skipTraversal, int* descendantsAreFocusable, int* descendantsAreTraversable, int* includeSemantics, char* debugLabel);
    int (*isAt)(DartObj context);
  } focus;

  struct FocusScopeSt {
    FocusScopeObjSt (*focusScope)(DartObj child, int* autofocus, ValueChangedForBoolFFI* onFocusChange, int* canRequestFocus, int* skipTraversal, char* debugLabel, int* includeSemantics, int* descendantsAreFocusable, int* descendantsAreTraversable);
  } focusScope;

  struct FormSt {
    FormObjSt (*form)(DartObj child, int* canPop, PopInvokedCallbackFFI* onPopInvoked, PopInvokedWithResultCallbackForObjectOptFFI* onPopInvokedWithResult, WillPopCallbackFFI* onWillPop, VoidCallbackFFI* onChanged, int* autovalidateMode);
  } form;

  struct PrimaryScrollControllerSt {
    PrimaryScrollControllerObjSt (*none)(DartObj child);
    int (*shouldInherit)(DartObj context, int scrollDirection);
  } primaryScrollController;

  struct StatefulBuilderSt {
    StatefulBuilderObjSt (*statefulBuilder)(StatefulWidgetBuilderFFI builder);
  } statefulBuilder;

  struct TableCellSt {
    TableCellObjSt (*tableCell)(int* verticalAlignment, DartObj child);
  } tableCell;

  struct ImageSt {
    ImageObjSt (*network)(char* src, double* scale, ImageFrameBuilderFFI* frameBuilder, char* semanticLabel, int* excludeFromSemantics, double* width, double* height, DartObj* color, DartObj* opacity, int* colorBlendMode, int* fit, DartObj* alignment, int* repeat, int* matchTextDirection, int* gaplessPlayback, int* filterQuality, int* isAntiAlias, int* cacheWidth, int* cacheHeight, int* useLogicalCacheSize, int* webHtmlElementStrategy);
    ImageObjSt (*asset)(char* name, ImageFrameBuilderFFI* frameBuilder, char* semanticLabel, int* excludeFromSemantics, double* scale, double* width, double* height, DartObj* color, DartObj* opacity, int* colorBlendMode, int* fit, DartObj* alignment, int* repeat, int* matchTextDirection, int* gaplessPlayback, int* isAntiAlias, char* package, int* filterQuality, int* cacheWidth, int* cacheHeight, int* useLogicalCacheSize);
  } image;

  struct ButtonBarSt {
    ButtonBarObjSt (*buttonBar)(int* alignment, int* mainAxisSize, int* buttonTextTheme, double* buttonMinWidth, double* buttonHeight, DartObj* buttonPadding, int* buttonAlignedDropdown, int* layoutBehavior, int* overflowDirection, double* overflowButtonSpacing, ArrayC* children);
  } buttonBar;

  struct BottomSheetSt {
    BottomSheetObjSt (*bottomSheet)(DartObj* animationController, int* enableDrag, int* showDragHandle, DartObj* dragHandleColor, DartObj* dragHandleSize, BottomSheetDragStartHandlerFFI* onDragStart, BottomSheetDragEndHandlerFFI* onDragEnd, DartObj* backgroundColor, DartObj* shadowColor, double* elevation, DartObj* shape, int* clipBehavior, DartObj* constraints, VoidCallbackFFI onClosing, WidgetBuilderFFI builder);
    DartObj (*createAnimationController)(DartObj vsync);
  } bottomSheet;

  struct RangeValuesSt {
    RangeValuesObjSt (*rangeValues)(double start, double end);
  } rangeValues;

  struct DropdownMenuThemeSt {
    DropdownMenuThemeObjSt (*dropdownMenuTheme)(DartObj data, DartObj child);
    DropdownMenuThemeDataObjSt (*of)(DartObj context);
    DropdownMenuThemeDataObjSt (*maybeOf)(DartObj context);
  } dropdownMenuTheme;

  struct DrawerControllerSt {
    DrawerControllerObjSt (*drawerController)(DartObj child, int alignment, int* isDrawerOpen, DrawerCallbackFFI* drawerCallback, int* dragStartBehavior, DartObj* scrimColor, double* edgeDragWidth, int* enableOpenDragGesture, int* drawerBarrierDismissible);
    DrawerControllerObjSt (*maybeOf)(DartObj context);
    DrawerControllerObjSt (*of)(DartObj context);
  } drawerController;

  struct AppBarThemeSt {
    AppBarThemeObjSt (*appBarTheme)(DartObj* color, DartObj* backgroundColor, DartObj* foregroundColor, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* iconTheme, DartObj* actionsIconTheme, int* centerTitle, double* titleSpacing, double* leadingWidth, double* toolbarHeight, DartObj* toolbarTextStyle, DartObj* titleTextStyle, DartObj* actionsPadding, DartObj* data, DartObj* child);
    AppBarThemeDataObjSt (*of)(DartObj context);
    AppBarThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
  } appBarTheme;

  struct CardThemeSt {
    CardThemeObjSt (*cardTheme)(int* clipBehavior, DartObj* color, DartObj* surfaceTintColor, DartObj* shadowColor, double* elevation, DartObj* margin, DartObj* shape, DartObj* data, DartObj* child);
    CardThemeDataObjSt (*of)(DartObj context);
    CardThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
  } cardTheme;

  struct DialogThemeSt {
    DialogThemeObjSt (*dialogTheme)(DartObj* backgroundColor, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* shape, DartObj* alignment, DartObj* iconColor, DartObj* titleTextStyle, DartObj* contentTextStyle, DartObj* actionsPadding, DartObj* barrierColor, DartObj* insetPadding, int* clipBehavior, DartObj* data, DartObj* child);
    DialogThemeDataObjSt (*of)(DartObj context);
    DialogThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
  } dialogTheme;

  struct DividerThemeSt {
    DividerThemeObjSt (*dividerTheme)(DartObj data, DartObj child);
    DividerThemeDataObjSt (*of)(DartObj context);
  } dividerTheme;

  struct ChipThemeSt {
    ChipThemeObjSt (*chipTheme)(DartObj data, DartObj child);
    ChipThemeDataObjSt (*of)(DartObj context);
  } chipTheme;

  struct CheckboxThemeSt {
    CheckboxThemeObjSt (*checkboxTheme)(DartObj data, DartObj child);
    CheckboxThemeDataObjSt (*of)(DartObj context);
  } checkboxTheme;

  struct RadioThemeSt {
    RadioThemeObjSt (*radioTheme)(DartObj data, DartObj child);
    RadioThemeDataObjSt (*of)(DartObj context);
  } radioTheme;

  struct SwitchThemeSt {
    SwitchThemeObjSt (*switchTheme)(DartObj data, DartObj child);
    SwitchThemeDataObjSt (*of)(DartObj context);
  } switchTheme;

  struct SliderThemeSt {
    SliderThemeObjSt (*sliderTheme)(DartObj data, DartObj child);
    SliderThemeDataObjSt (*of)(DartObj context);
  } sliderTheme;

  struct TabBarThemeSt {
    TabBarThemeObjSt (*tabBarTheme)(DartObj* indicator, DartObj* indicatorColor, int* indicatorSize, DartObj* dividerColor, double* dividerHeight, DartObj* labelColor, DartObj* labelPadding, DartObj* labelStyle, DartObj* unselectedLabelColor, DartObj* unselectedLabelStyle, DartObj* overlayColor, int* tabAlignment, int* indicatorAnimation, DartObj* data, DartObj* child);
    TabBarThemeDataObjSt (*of)(DartObj context);
    TabBarThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
  } tabBarTheme;

  struct TooltipThemeSt {
    TooltipThemeObjSt (*tooltipTheme)(DartObj data, DartObj child);
    TooltipThemeDataObjSt (*of)(DartObj context);
  } tooltipTheme;

  struct SnackBarThemeSt {
    SnackBarThemeObjSt (*snackBarTheme)(DartObj data, DartObj child);
    SnackBarThemeDataObjSt (*of)(DartObj context);
  } snackBarTheme;

  struct BadgeThemeSt {
    BadgeThemeObjSt (*badgeTheme)(DartObj data, DartObj child);
    BadgeThemeDataObjSt (*of)(DartObj context);
  } badgeTheme;

  struct ProgressIndicatorThemeSt {
    ProgressIndicatorThemeObjSt (*progressIndicatorTheme)(DartObj data, DartObj child);
    ProgressIndicatorThemeDataObjSt (*of)(DartObj context);
  } progressIndicatorTheme;

  struct PopupMenuThemeSt {
    PopupMenuThemeObjSt (*popupMenuTheme)(DartObj data, DartObj child);
    PopupMenuThemeDataObjSt (*of)(DartObj context);
  } popupMenuTheme;

  struct BottomNavigationBarThemeSt {
    BottomNavigationBarThemeObjSt (*bottomNavigationBarTheme)(DartObj data, DartObj child);
    BottomNavigationBarThemeDataObjSt (*of)(DartObj context);
  } bottomNavigationBarTheme;

  struct DrawerThemeSt {
    DrawerThemeObjSt (*drawerTheme)(DartObj data, DartObj child);
    DrawerThemeDataObjSt (*of)(DartObj context);
  } drawerTheme;

  struct NavigationBarThemeSt {
    NavigationBarThemeObjSt (*navigationBarTheme)(DartObj data, DartObj child);
    NavigationBarThemeDataObjSt (*of)(DartObj context);
  } navigationBarTheme;

  struct NavigationDrawerThemeSt {
    NavigationDrawerThemeObjSt (*navigationDrawerTheme)(DartObj data, DartObj child);
    NavigationDrawerThemeDataObjSt (*of)(DartObj context);
  } navigationDrawerTheme;

  struct NavigationRailThemeSt {
    NavigationRailThemeObjSt (*navigationRailTheme)(DartObj data, DartObj child);
    NavigationRailThemeDataObjSt (*of)(DartObj context);
  } navigationRailTheme;

  struct MenuThemeSt {
    MenuThemeObjSt (*menuTheme)(DartObj data, DartObj child);
    MenuThemeDataObjSt (*of)(DartObj context);
  } menuTheme;

  struct MenuBarThemeSt {
    MenuBarThemeObjSt (*menuBarTheme)(DartObj data, DartObj child);
    MenuBarThemeDataObjSt (*of)(DartObj context);
  } menuBarTheme;

  struct MenuButtonThemeSt {
    MenuButtonThemeObjSt (*menuButtonTheme)(DartObj data, DartObj child);
    MenuButtonThemeDataObjSt (*of)(DartObj context);
  } menuButtonTheme;

  struct SearchBarThemeSt {
    SearchBarThemeObjSt (*searchBarTheme)(DartObj data, DartObj child);
    SearchBarThemeDataObjSt (*of)(DartObj context);
  } searchBarTheme;

  struct SearchViewThemeSt {
    SearchViewThemeObjSt (*searchViewTheme)(DartObj data, DartObj child);
    SearchViewThemeDataObjSt (*of)(DartObj context);
  } searchViewTheme;

  struct ExpansionTileThemeSt {
    ExpansionTileThemeObjSt (*expansionTileTheme)(DartObj data, DartObj child);
    ExpansionTileThemeDataObjSt (*of)(DartObj context);
  } expansionTileTheme;

  struct TextSelectionThemeSt {
    TextSelectionThemeObjSt (*textSelectionTheme)(DartObj data, DartObj child);
    TextSelectionThemeDataObjSt (*of)(DartObj context);
  } textSelectionTheme;

  struct DatePickerThemeSt {
    DatePickerThemeObjSt (*datePickerTheme)(DartObj data, DartObj child);
    DatePickerThemeDataObjSt (*of)(DartObj context);
    DatePickerThemeDataObjSt (*maybeOf)(DartObj context);
    DatePickerThemeDataObjSt (*defaults)(DartObj context);
  } datePickerTheme;

  struct TimePickerThemeSt {
    TimePickerThemeObjSt (*timePickerTheme)(DartObj data, DartObj child);
    TimePickerThemeDataObjSt (*of)(DartObj context);
  } timePickerTheme;

  struct ElevatedButtonThemeSt {
    ElevatedButtonThemeObjSt (*elevatedButtonTheme)(DartObj data, DartObj child);
    ElevatedButtonThemeDataObjSt (*of)(DartObj context);
  } elevatedButtonTheme;

  struct TextButtonThemeSt {
    TextButtonThemeObjSt (*textButtonTheme)(DartObj data, DartObj child);
    TextButtonThemeDataObjSt (*of)(DartObj context);
  } textButtonTheme;

  struct OutlinedButtonThemeSt {
    OutlinedButtonThemeObjSt (*outlinedButtonTheme)(DartObj data, DartObj child);
    OutlinedButtonThemeDataObjSt (*of)(DartObj context);
  } outlinedButtonTheme;

  struct FilledButtonThemeSt {
    FilledButtonThemeObjSt (*filledButtonTheme)(DartObj data, DartObj child);
    FilledButtonThemeDataObjSt (*of)(DartObj context);
  } filledButtonTheme;

  struct IconButtonThemeSt {
    IconButtonThemeObjSt (*iconButtonTheme)(DartObj data, DartObj child);
    IconButtonThemeDataObjSt (*of)(DartObj context);
  } iconButtonTheme;

  struct FloatingActionButtonThemeSt {
    FloatingActionButtonThemeObjSt (*floatingActionButtonTheme)(DartObj data, DartObj child);
    FloatingActionButtonThemeDataObjSt (*of)(DartObj context);
  } floatingActionButtonTheme;

  struct SegmentedButtonThemeSt {
    SegmentedButtonThemeObjSt (*segmentedButtonTheme)(DartObj data, DartObj child);
    SegmentedButtonThemeDataObjSt (*of)(DartObj context);
    SegmentedButtonThemeDataObjSt (*maybeOf)(DartObj context);
  } segmentedButtonTheme;

  struct DataTableThemeSt {
    DataTableThemeObjSt (*dataTableTheme)(DartObj data, DartObj child);
    DataTableThemeDataObjSt (*of)(DartObj context);
  } dataTableTheme;

  struct ToggleButtonsThemeSt {
    ToggleButtonsThemeObjSt (*toggleButtonsTheme)(DartObj data, DartObj child);
    ToggleButtonsThemeDataObjSt (*of)(DartObj context);
  } toggleButtonsTheme;

  struct ActionIconThemeSt {
    ActionIconThemeObjSt (*actionIconTheme)(DartObj data, DartObj child);
    ActionIconThemeDataObjSt (*of)(DartObj context);
  } actionIconTheme;

  struct CarouselViewThemeSt {
    CarouselViewThemeObjSt (*carouselViewTheme)(DartObj data, DartObj child);
    CarouselViewThemeDataObjSt (*of)(DartObj context);
  } carouselViewTheme;

  struct BottomAppBarThemeSt {
    BottomAppBarThemeObjSt (*bottomAppBarTheme)(DartObj* color, double* elevation, double* height, DartObj* surfaceTintColor, DartObj* shadowColor, DartObj* padding, DartObj* data, DartObj* child);
    BottomAppBarThemeDataObjSt (*of)(DartObj context);
    BottomAppBarThemeObjSt (*lerp)(DartObj a, DartObj b, double t);
  } bottomAppBarTheme;

  struct ButtonThemeSt {
    ButtonThemeObjSt (*buttonTheme)(int* textTheme, int* layoutBehavior, double* minWidth, double* height, DartObj* padding, DartObj* shape, int* alignedDropdown, DartObj* buttonColor, DartObj* disabledColor, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, DartObj* colorScheme, int* materialTapTargetSize, DartObj child);
    ButtonThemeObjSt (*fromButtonThemeData)(DartObj data, DartObj child);
    ButtonThemeDataObjSt (*of)(DartObj context);
  } buttonTheme;

  struct MaterialButtonSt {
    MaterialButtonObjSt (*materialButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHighlightChanged, int* textTheme, DartObj* textColor, DartObj* disabledTextColor, DartObj* color, DartObj* disabledColor, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, int* colorBrightness, double* elevation, double* focusElevation, double* hoverElevation, double* highlightElevation, double* disabledElevation, DartObj* padding, DartObj* visualDensity, DartObj* shape, int* clipBehavior, int* autofocus, int* materialTapTargetSize, DartObj* animationDuration, double* minWidth, double* height, int* enableFeedback, DartObj* child);
  } materialButton;

  struct RawMaterialButtonSt {
    RawMaterialButtonObjSt (*rawMaterialButton)(VoidCallbackFFI* onPressed, VoidCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHighlightChanged, DartObj* textStyle, DartObj* fillColor, DartObj* focusColor, DartObj* hoverColor, DartObj* highlightColor, DartObj* splashColor, double* elevation, double* focusElevation, double* hoverElevation, double* highlightElevation, double* disabledElevation, DartObj* padding, DartObj* visualDensity, DartObj* constraints, DartObj* shape, DartObj* animationDuration, int* clipBehavior, int* autofocus, int* materialTapTargetSize, DartObj* child, int* enableFeedback);
  } rawMaterialButton;

  struct PageStorageSt {
    PageStorageObjSt (*pageStorage)(DartObj bucket, DartObj child);
    DartObj (*maybeOf)(DartObj context);
    DartObj (*of)(DartObj context);
  } pageStorage;

  struct PageStorageBucketSt {
    DartObj (*pageStorageBucket)(void);
  } pageStorageBucket;

  struct PositionedTransitionSt {
    PositionedTransitionObjSt (*positionedTransition)(DartObj rect, DartObj child);
  } positionedTransition;

  struct DecoratedBoxTransitionSt {
    DecoratedBoxTransitionObjSt (*decoratedBoxTransition)(DartObj decoration, int* position, DartObj child);
  } decoratedBoxTransition;

  struct RelativePositionedTransitionSt {
    RelativePositionedTransitionObjSt (*relativePositionedTransition)(DartObj rect, DartObj size, DartObj child);
  } relativePositionedTransition;

  struct DecoratedSliverSt {
    DecoratedSliverObjSt (*decoratedSliver)(DartObj decoration, int* position, DartObj* sliver);
  } decoratedSliver;

  struct SliverListSt {
    SliverListObjSt (*builder)(NullableIndexedWidgetBuilderFFI itemBuilder, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, int* semanticIndexOffset);
    SliverListObjSt (*separated)(NullableIndexedWidgetBuilderFFI itemBuilder, NullableIndexedWidgetBuilderFFI separatorBuilder, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes);
    SliverListObjSt (*list)(ArrayC children, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes);
  } sliverList;

  struct SliverGridSt {
    SliverGridObjSt (*builder)(DartObj gridDelegate, NullableIndexedWidgetBuilderFFI itemBuilder, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, int* semanticIndexOffset);
    SliverGridObjSt (*count)(int crossAxisCount, double* mainAxisSpacing, double* crossAxisSpacing, double* childAspectRatio, ArrayC* children);
    SliverGridObjSt (*extent)(double maxCrossAxisExtent, double* mainAxisSpacing, double* crossAxisSpacing, double* childAspectRatio, ArrayC* children);
    SliverGridObjSt (*list)(DartObj gridDelegate, ArrayC children, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, int* semanticIndexOffset);
  } sliverGrid;

  struct SliverAnimatedOpacitySt {
    SliverAnimatedOpacityObjSt (*sliverAnimatedOpacity)(DartObj* sliver, double opacity, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd, int* alwaysIncludeSemantics);
  } sliverAnimatedOpacity;

  struct PinnedHeaderSliverSt {
    PinnedHeaderSliverObjSt (*pinnedHeaderSliver)(DartObj* child);
  } pinnedHeaderSliver;

  struct FocusTraversalGroupSt {
    FocusTraversalGroupObjSt (*focusTraversalGroup)(int* descendantsAreFocusable, int* descendantsAreTraversable, DartObj child);
  } focusTraversalGroup;

  struct SliverFadeTransitionSt {
    SliverFadeTransitionObjSt (*sliverFadeTransition)(DartObj opacity, int* alwaysIncludeSemantics, DartObj* sliver);
  } sliverFadeTransition;

  struct SliverFixedExtentListSt {
    SliverFixedExtentListObjSt (*builder)(NullableIndexedWidgetBuilderFFI itemBuilder, double itemExtent, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes, int* semanticIndexOffset);
    SliverFixedExtentListObjSt (*list)(ArrayC children, double itemExtent, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes);
  } sliverFixedExtentList;

  struct SliverPrototypeExtentListSt {
    SliverPrototypeExtentListObjSt (*builder)(NullableIndexedWidgetBuilderFFI itemBuilder, DartObj prototypeItem, int* itemCount, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes);
    SliverPrototypeExtentListObjSt (*list)(ArrayC children, DartObj prototypeItem, int* addAutomaticKeepAlives, int* addRepaintBoundaries, int* addSemanticIndexes);
  } sliverPrototypeExtentList;

  struct SliverResizingHeaderSt {
    SliverResizingHeaderObjSt (*sliverResizingHeader)(DartObj* minExtentPrototype, DartObj* maxExtentPrototype, DartObj* child);
  } sliverResizingHeader;

  struct SliverFloatingHeaderSt {
    SliverFloatingHeaderObjSt (*sliverFloatingHeader)(int* snapMode, DartObj child);
  } sliverFloatingHeader;

  struct SliverSemanticsSt {
    SliverSemanticsObjSt (*sliverSemantics)(DartObj sliver, int* container, int* explicitChildNodes, int* excludeSemantics, int* blockUserActions, int* enabled, int* checked, int* mixed, int* selected, int* toggled, int* button, int* slider, int* keyboardKey, int* link, int* header, int* headingLevel, int* textField, int* readOnly, int* focusable, int* focused, int* accessibilityFocusBlockType, int* inMutuallyExclusiveGroup, int* obscured, int* multiline, int* scopesRoute, int* namesRoute, int* hidden, int* image, int* liveRegion, int* expanded, int* isRequired, int* maxValueLength, int* currentValueLength, char* identifier, DartObj* traversalParentIdentifier, DartObj* traversalChildIdentifier, char* label, char* value, char* increasedValue, char* decreasedValue, char* hint, char* tooltip, char* onTapHint, char* onLongPressHint, int* textDirection, VoidCallbackFFI* onTap, VoidCallbackFFI* onLongPress, VoidCallbackFFI* onScrollLeft, VoidCallbackFFI* onScrollRight, VoidCallbackFFI* onScrollUp, VoidCallbackFFI* onScrollDown, VoidCallbackFFI* onIncrease, VoidCallbackFFI* onDecrease, VoidCallbackFFI* onCopy, VoidCallbackFFI* onCut, VoidCallbackFFI* onPaste, VoidCallbackFFI* onDismiss, MoveCursorHandlerFFI* onMoveCursorForwardByCharacter, MoveCursorHandlerFFI* onMoveCursorBackwardByCharacter, SetTextHandlerFFI* onSetText, VoidCallbackFFI* onDidGainAccessibilityFocus, VoidCallbackFFI* onDidLoseAccessibilityFocus, VoidCallbackFFI* onFocus, VoidCallbackFFI* onExpand, VoidCallbackFFI* onCollapse, int* role, int* validationResult, int* hitTestBehavior, int* inputType, char* minValue, char* maxValue);
  } sliverSemantics;

  struct SliverAppBarSt {
    SliverAppBarObjSt (*sliverAppBar)(DartObj* leading, int* automaticallyImplyLeading, DartObj* title, ArrayC* actions, int* automaticallyImplyActions, DartObj* flexibleSpace, DartObj* bottom, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, int* forceElevated, DartObj* backgroundColor, DartObj* foregroundColor, DartObj* iconTheme, DartObj* actionsIconTheme, int* primary, int* centerTitle, int* excludeHeaderSemantics, double* titleSpacing, double* collapsedHeight, double* expandedHeight, int* floating, int* pinned, int* snap, int* stretch, double* stretchTriggerOffset, AsyncCallbackFFI* onStretchTrigger, DartObj* shape, double* toolbarHeight, double* leadingWidth, DartObj* toolbarTextStyle, DartObj* titleTextStyle, int* forceMaterialTransparency, int* useDefaultSemanticsOrder, int* clipBehavior, DartObj* actionsPadding);
    SliverAppBarObjSt (*medium)(DartObj* leading, int* automaticallyImplyLeading, DartObj* title, ArrayC* actions, int* automaticallyImplyActions, DartObj* flexibleSpace, DartObj* bottom, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, int* forceElevated, DartObj* backgroundColor, DartObj* foregroundColor, DartObj* iconTheme, DartObj* actionsIconTheme, int* primary, int* centerTitle, int* excludeHeaderSemantics, double* titleSpacing, double* collapsedHeight, double* expandedHeight, int* floating, int* pinned, int* snap, int* stretch, double* stretchTriggerOffset, AsyncCallbackFFI* onStretchTrigger, DartObj* shape, double* leadingWidth, DartObj* toolbarTextStyle, DartObj* titleTextStyle, int* forceMaterialTransparency, int* useDefaultSemanticsOrder, int* clipBehavior, DartObj* actionsPadding);
    SliverAppBarObjSt (*large)(DartObj* leading, int* automaticallyImplyLeading, DartObj* title, ArrayC* actions, int* automaticallyImplyActions, DartObj* flexibleSpace, DartObj* bottom, double* elevation, double* scrolledUnderElevation, DartObj* shadowColor, DartObj* surfaceTintColor, int* forceElevated, DartObj* backgroundColor, DartObj* foregroundColor, DartObj* iconTheme, DartObj* actionsIconTheme, int* primary, int* centerTitle, int* excludeHeaderSemantics, double* titleSpacing, double* collapsedHeight, double* expandedHeight, int* floating, int* pinned, int* snap, int* stretch, double* stretchTriggerOffset, AsyncCallbackFFI* onStretchTrigger, DartObj* shape, double* leadingWidth, DartObj* toolbarTextStyle, DartObj* titleTextStyle, int* forceMaterialTransparency, int* useDefaultSemanticsOrder, int* clipBehavior, DartObj* actionsPadding);
  } sliverAppBar;

  struct FadeInImageSt {
    FadeInImageObjSt (*assetNetwork)(char* placeholder, char* image, double* placeholderScale, double* imageScale, int* excludeFromSemantics, char* imageSemanticLabel, DartObj* fadeOutDuration, DartObj* fadeOutCurve, DartObj* fadeInDuration, DartObj* fadeInCurve, double* width, double* height, int* fit, DartObj* color, int* colorBlendMode, DartObj* placeholderColor, int* placeholderColorBlendMode, int* placeholderFit, int* filterQuality, int* placeholderFilterQuality, DartObj* alignment, int* repeat, int* matchTextDirection, int* transition, int* placeholderCacheWidth, int* placeholderCacheHeight, int* imageCacheWidth, int* imageCacheHeight, int* useLogicalCacheSize);
  } fadeInImage;

  struct NavigatorPopHandlerSt {
    NavigatorPopHandlerObjSt (*navigatorPopHandler)(VoidCallbackFFI* onPop, PopResultCallbackForTFFI* onPopWithResult, int* enabled, DartObj child);
  } navigatorPopHandler;

  struct RawImageSt {
    RawImageObjSt (*rawImage)(char* debugImageLabel, double* width, double* height, double* scale, DartObj* color, DartObj* opacity, int* colorBlendMode, int* fit, DartObj* alignment, int* repeat, int* matchTextDirection, int* invertColors, int* filterQuality, int* isAntiAlias, int* blendMode);
  } rawImage;

  struct StepperSt {
    StepperObjSt (*stepper)(ArrayC steps, int* type, int* currentStep, ValueChangedForIntFFI* onStepTapped, VoidCallbackFFI* onStepContinue, VoidCallbackFFI* onStepCancel, double* elevation, DartObj* margin, DartObj* connectorColor, double* connectorThickness, StepIconBuilderFFI* stepIconBuilder, double* stepIconHeight, double* stepIconWidth, DartObj* stepIconMargin, int* clipBehavior, DartObj* headerPadding, DartObj* contentPadding);
  } stepper;

  struct StepSt {
    StepObjSt (*step)(DartObj title, DartObj* subtitle, DartObj content, int* state, int* isActive, DartObj* label);
  } step;

  struct TabPageSelectorSt {
    TabPageSelectorObjSt (*tabPageSelector)(double* indicatorSize, DartObj* color, DartObj* selectedColor, int* borderStyle);
  } tabPageSelector;

  struct CarouselViewSt {
    CarouselViewObjSt (*carouselView)(DartObj* padding, DartObj* backgroundColor, double* elevation, DartObj* shape, int* itemClipBehavior, DartObj* overlayColor, int* itemSnapping, double* shrinkExtent, int* scrollDirection, int* reverse, ValueChangedForIntFFI* onTap, int* enableSplash, int* infinite, double itemExtent, ArrayC children, ValueChangedForIntFFI* onIndexChanged);
    CarouselViewObjSt (*builder)(DartObj* padding, DartObj* backgroundColor, double* elevation, DartObj* shape, int* itemClipBehavior, DartObj* overlayColor, int* itemSnapping, double* shrinkExtent, int* scrollDirection, int* reverse, ValueChangedForIntFFI* onTap, int* enableSplash, double itemExtent, NullableIndexedWidgetBuilderFFI* itemBuilder, int* itemCount, ValueChangedForIntFFI* onIndexChanged, int* infinite);
  } carouselView;

  struct MergeableMaterialSt {
    MergeableMaterialObjSt (*mergeableMaterial)(int* mainAxis, double* elevation, int* hasDividers, ArrayC* children, DartObj* dividerColor);
  } mergeableMaterial;

  struct DesktopTextSelectionToolbarSt {
    DesktopTextSelectionToolbarObjSt (*desktopTextSelectionToolbar)(DartObj anchor, ArrayC children);
  } desktopTextSelectionToolbar;

  struct DesktopTextSelectionToolbarButtonSt {
    DesktopTextSelectionToolbarButtonObjSt (*desktopTextSelectionToolbarButton)(VoidCallbackFFI* onPressed, DartObj child);
    DesktopTextSelectionToolbarButtonObjSt (*text)(DartObj context, VoidCallbackFFI* onPressed, char* text);
  } desktopTextSelectionToolbarButton;

  struct TextSelectionToolbarSt {
    TextSelectionToolbarObjSt (*textSelectionToolbar)(DartObj anchorAbove, DartObj anchorBelow, ToolbarBuilderFFI* toolbarBuilder, ArrayC children);
  } textSelectionToolbar;

  struct TextSelectionToolbarTextButtonSt {
    TextSelectionToolbarTextButtonObjSt (*textSelectionToolbarTextButton)(DartObj child, DartObj padding, VoidCallbackFFI* onPressed, DartObj* alignment);
    DartObj (*getPadding)(int index, int total);
  } textSelectionToolbarTextButton;

  struct RefreshIndicatorSt {
    RefreshIndicatorObjSt (*refreshIndicator)(double* displacement, double* edgeOffset, RefreshCallbackFFI onRefresh, DartObj* color, DartObj* backgroundColor, char* semanticsLabel, char* semanticsValue, double* strokeWidth, int* triggerMode, double* elevation, DartObj child);
    RefreshIndicatorObjSt (*adaptive)(double* displacement, double* edgeOffset, RefreshCallbackFFI onRefresh, DartObj* color, DartObj* backgroundColor, char* semanticsLabel, char* semanticsValue, double* strokeWidth, int* triggerMode, double* elevation, DartObj child);
    RefreshIndicatorObjSt (*noSpinner)(RefreshCallbackFFI onRefresh, ValueChangedForRefreshIndicatorStatusOptFFI* onStatusChange, char* semanticsLabel, char* semanticsValue, int* triggerMode, double* elevation, DartObj child);
  } refreshIndicator;

  struct BackButtonListenerSt {
    BackButtonListenerObjSt (*backButtonListener)(DartObj child, ValueGetterForFutureFFI onBackButtonPressed);
  } backButtonListener;

  struct FocusableActionDetectorSt {
    FocusableActionDetectorObjSt (*focusableActionDetector)(int* enabled, int* autofocus, int* descendantsAreFocusable, int* descendantsAreTraversable, int* skipTraversal, ValueChangedForBoolFFI* onShowFocusHighlight, ValueChangedForBoolFFI* onShowHoverHighlight, ValueChangedForBoolFFI* onFocusChange, int* includeFocusSemantics, DartObj child);
  } focusableActionDetector;

  struct HeroControllerScopeSt {
    HeroControllerScopeObjSt (*none)(DartObj child);
  } heroControllerScope;

  struct RawMagnifierSt {
    RawMagnifierObjSt (*rawMagnifier)(DartObj* child, int* clipBehavior, DartObj* focalPointOffset, double* magnificationScale, DartObj size);
  } rawMagnifier;

  struct RawScrollbarSt {
    RawScrollbarObjSt (*rawScrollbar)(DartObj child, int* thumbVisibility, DartObj* shape, DartObj* radius, double* thickness, DartObj* thumbColor, double* minThumbLength, double* minOverscrollLength, int* trackVisibility, DartObj* trackRadius, DartObj* trackColor, DartObj* trackBorderColor, DartObj* fadeDuration, DartObj* timeToFade, DartObj* pressDuration, int* interactive, int* scrollbarOrientation, double* mainAxisMargin, double* crossAxisMargin, DartObj* padding);
  } rawScrollbar;

  struct RawChipSt {
    RawChipObjSt (*rawChip)(DartObj* defaultProperties, DartObj* avatar, DartObj label, DartObj* labelStyle, DartObj* padding, DartObj* visualDensity, DartObj* labelPadding, DartObj* deleteIcon, VoidCallbackFFI* onDeleted, DartObj* deleteIconColor, char* deleteButtonTooltipMessage, VoidCallbackFFI* onPressed, ValueChangedForBoolFFI* onSelected, double* pressElevation, int* tapEnabled, int* selected, int* isEnabled, DartObj* disabledColor, DartObj* selectedColor, char* tooltip, DartObj* side, DartObj* shape, int* clipBehavior, int* autofocus, DartObj* color, DartObj* backgroundColor, int* materialTapTargetSize, double* elevation, DartObj* shadowColor, DartObj* surfaceTintColor, DartObj* iconTheme, DartObj* selectedShadowColor, int* showCheckmark, DartObj* checkmarkColor, DartObj* avatarBorder, DartObj* avatarBoxConstraints, DartObj* deleteIconBoxConstraints);
  } rawChip;

  struct CupertinoRadioSt {
    CupertinoRadioObjSt (*cupertinoRadio)(DartObj value, DartObj* groupValue, ValueChangedForTOptFFI* onChanged, int* toggleable, DartObj* activeColor, DartObj* inactiveColor, DartObj* fillColor, DartObj* focusColor, int* autofocus, int* useCheckmarkStyle, int* enabled);
  } cupertinoRadio;

  struct CupertinoTextFormFieldRowSt {
    CupertinoTextFormFieldRowObjSt (*cupertinoTextFormFieldRow)(DartObj* prefix, DartObj* padding, char* initialValue, DartObj* decoration, int* textCapitalization, int* textInputAction, DartObj* style, int* textDirection, int* textAlign, int* autofocus, int* readOnly, int* showCursor, char* obscuringCharacter, int* obscureText, int* autocorrect, int* smartDashesType, int* smartQuotesType, int* enableSuggestions, int* maxLines, int* minLines, int* expands, int* maxLength, ValueChangedForStringFFI* onChanged, GestureTapCallbackFFI* onTap, VoidCallbackFFI* onEditingComplete, ValueChangedForStringFFI* onFieldSubmitted, FormFieldSetterForStringFFI* onSaved, FormFieldValidatorForStringFFI* validator, int* enabled, double* cursorWidth, double* cursorHeight, DartObj* cursorColor, int* keyboardAppearance, DartObj* scrollPadding, int* enableInteractiveSelection, char*** autofillHints, int* autovalidateMode, char* placeholder, DartObj* placeholderStyle, int* selectionHeightStyle, int* selectionWidthStyle, char* restorationId);
  } cupertinoTextFormFieldRow;

  struct SizedOverflowBoxSt {
    SizedOverflowBoxObjSt (*sizedOverflowBox)(DartObj size, DartObj* alignment, DartObj* child);
  } sizedOverflowBox;

  struct CupertinoDynamicColorSt {
    CupertinoDynamicColorObjSt (*cupertinoDynamicColor)(char* debugLabel, DartObj color, DartObj darkColor, DartObj highContrastColor, DartObj darkHighContrastColor, DartObj elevatedColor, DartObj darkElevatedColor, DartObj highContrastElevatedColor, DartObj darkHighContrastElevatedColor);
    CupertinoDynamicColorObjSt (*withBrightnessAndContrast)(char* debugLabel, DartObj color, DartObj darkColor, DartObj highContrastColor, DartObj darkHighContrastColor);
    CupertinoDynamicColorObjSt (*withBrightness)(char* debugLabel, DartObj color, DartObj darkColor);
    DartObj (*resolve)(DartObj resolvable, DartObj context);
    DartObj (*maybeResolve)(DartObj resolvable, DartObj context);
  } cupertinoDynamicColor;

  struct TableRowSt {
    TableRowObjSt (*tableRow)(DartObj* decoration, ArrayC* children);
  } tableRow;

  struct CupertinoIconThemeDataSt {
    CupertinoIconThemeDataObjSt (*cupertinoIconThemeData)(double* size, double* fill, double* weight, double* grade, double* opticalSize, DartObj* color, double* opacity, ArrayC* shadows, int* applyTextScaling);
  } cupertinoIconThemeData;

  struct NestedScrollViewSt {
    NestedScrollViewObjSt (*nestedScrollView)(int* scrollDirection, int* reverse, NestedScrollViewHeaderSliversBuilderFFI headerSliverBuilder, DartObj body, int* dragStartBehavior, int* floatHeaderSlivers, int* clipBehavior, int* hitTestBehavior, char* restorationId);
  } nestedScrollView;

  struct AnimatedPhysicalModelSt {
    AnimatedPhysicalModelObjSt (*animatedPhysicalModel)(DartObj child, int* shape, int* clipBehavior, DartObj* borderRadius, double* elevation, DartObj color, int* animateColor, DartObj shadowColor, int* animateShadowColor, DartObj* curve, DartObj duration, VoidCallbackFFI* onEnd);
  } animatedPhysicalModel;

  struct CupertinoDesktopTextSelectionToolbarSt {
    CupertinoDesktopTextSelectionToolbarObjSt (*cupertinoDesktopTextSelectionToolbar)(DartObj anchor, ArrayC children);
  } cupertinoDesktopTextSelectionToolbar;

  struct CupertinoFocusHaloSt {
    CupertinoFocusHaloObjSt (*withRect)(DartObj child);
    CupertinoFocusHaloObjSt (*withRRect)(DartObj child, DartObj borderRadius);
    CupertinoFocusHaloObjSt (*withRoundedSuperellipse)(DartObj child, DartObj borderRadius);
  } cupertinoFocusHalo;

  struct CupertinoLinearActivityIndicatorSt {
    CupertinoLinearActivityIndicatorObjSt (*cupertinoLinearActivityIndicator)(double progress, double* height, DartObj* color);
  } cupertinoLinearActivityIndicator;

  struct CupertinoPageScaffoldBackgroundColorSt {
    CupertinoPageScaffoldBackgroundColorObjSt (*cupertinoPageScaffoldBackgroundColor)(DartObj child, DartObj color);
    DartObj (*maybeOf)(DartObj context);
  } cupertinoPageScaffoldBackgroundColor;

  struct CupertinoPickerDefaultSelectionOverlaySt {
    CupertinoPickerDefaultSelectionOverlayObjSt (*cupertinoPickerDefaultSelectionOverlay)(DartObj* background, int* capStartEdge, int* capEndEdge);
  } cupertinoPickerDefaultSelectionOverlay;

  struct CupertinoUserInterfaceLevelSt {
    CupertinoUserInterfaceLevelObjSt (*cupertinoUserInterfaceLevel)(int data, DartObj child);
    int (*of)(DartObj context);
    int (*maybeOf)(DartObj context);
  } cupertinoUserInterfaceLevel;

  struct DisableWidgetInspectorScopeSt {
    DisableWidgetInspectorScopeObjSt (*disableWidgetInspectorScope)(DartObj child);
  } disableWidgetInspectorScope;

  struct DragBoundarySt {
    DragBoundaryObjSt (*dragBoundary)(DartObj child);
  } dragBoundary;

  struct DropdownButtonHideUnderlineSt {
    DropdownButtonHideUnderlineObjSt (*dropdownButtonHideUnderline)(DartObj child);
    int (*at)(DartObj context);
  } dropdownButtonHideUnderline;

  struct EnableWidgetInspectorScopeSt {
    EnableWidgetInspectorScopeObjSt (*enableWidgetInspectorScope)(DartObj child);
  } enableWidgetInspectorScope;

  struct FlexibleSpaceBarSettingsSt {
    FlexibleSpaceBarSettingsObjSt (*flexibleSpaceBarSettings)(double toolbarOpacity, double minExtent, double maxExtent, double currentExtent, DartObj child, int* isScrolledUnder, int* hasLeading);
  } flexibleSpaceBarSettings;

  struct DeviceOrientationBuilderSt {
    DeviceOrientationBuilderObjSt (*deviceOrientationBuilder)(OrientationWidgetBuilderFFI builder);
  } deviceOrientationBuilder;

  struct KeyedSubtreeSt {
    KeyedSubtreeObjSt (*keyedSubtree)(DartObj child);
    KeyedSubtreeObjSt (*wrap)(DartObj child, int childIndex);
  } keyedSubtree;

  struct LicensePageSt {
    LicensePageObjSt (*licensePage)(char* applicationName, char* applicationVersion, DartObj* applicationIcon, char* applicationLegalese);
  } licensePage;

  struct LongPressDraggableSt {
    LongPressDraggableObjSt (*longPressDraggable)(DartObj child, DartObj feedback, DartObj* data, int* axis, DartObj* childWhenDragging, DartObj* feedbackOffset, DragAnchorStrategyFFI* dragAnchorStrategy, int* maxSimultaneousDrags, VoidCallbackFFI* onDragStarted, DragUpdateCallbackFFI* onDragUpdate, DraggableCanceledCallbackFFI* onDraggableCanceled, DragEndCallbackFFI* onDragEnd, VoidCallbackFFI* onDragCompleted, int* hapticFeedbackOnStart, int* ignoringFeedbackSemantics, int* ignoringFeedbackPointer, DartObj* delay, AllowedButtonsFilterFFI* allowedButtonsFilter, int* hitTestBehavior, int* rootOverlay);
  } longPressDraggable;

  struct MenuAcceleratorCallbackBindingSt {
    MenuAcceleratorCallbackBindingObjSt (*menuAcceleratorCallbackBinding)(VoidCallbackFFI* onInvoke, int* hasSubmenu, DartObj child);
    MenuAcceleratorCallbackBindingObjSt (*maybeOf)(DartObj context);
    MenuAcceleratorCallbackBindingObjSt (*of)(DartObj context);
  } menuAcceleratorCallbackBinding;

  struct PerformanceOverlaySt {
    PerformanceOverlayObjSt (*performanceOverlay)(int* optionsMask);
    PerformanceOverlayObjSt (*allEnabled)(void);
  } performanceOverlay;

  struct PopScopeSt {
    PopScopeObjSt (*popScope)(DartObj child, int* canPop, PopInvokedWithResultCallbackForTFFI* onPopInvokedWithResult, PopInvokedCallbackFFI* onPopInvoked);
  } popScope;

  struct SelectionContainerSt {
    SelectionContainerObjSt (*disabled)(DartObj child);
  } selectionContainer;

  struct SensitiveContentSt {
    SensitiveContentObjSt (*sensitiveContent)(int sensitivity, DartObj child);
  } sensitiveContent;

  struct ShortcutRegistrarSt {
    ShortcutRegistrarObjSt (*shortcutRegistrar)(DartObj child);
  } shortcutRegistrar;

  struct StretchEffectSt {
    StretchEffectObjSt (*stretchEffect)(double* stretchStrength, int axis, DartObj child);
  } stretchEffect;

  struct TooltipVisibilitySt {
    TooltipVisibilityObjSt (*tooltipVisibility)(int visible, DartObj child);
    int (*of)(DartObj context);
  } tooltipVisibility;

  struct BackdropGroupSt {
    BackdropGroupObjSt (*backdropGroup)(DartObj child);
    BackdropGroupObjSt (*of)(DartObj context);
  } backdropGroup;

  struct BottomNavigationBarSt {
    BottomNavigationBarObjSt (*bottomNavigationBar)(ArrayC items, ValueChangedForIntFFI* onTap, int* currentIndex, double* elevation, int* type, DartObj* fixedColor, DartObj* backgroundColor, double* iconSize, DartObj* selectedItemColor, DartObj* unselectedItemColor, DartObj* selectedIconTheme, DartObj* unselectedIconTheme, double* selectedFontSize, double* unselectedFontSize, DartObj* selectedLabelStyle, DartObj* unselectedLabelStyle, int* showSelectedLabels, int* showUnselectedLabels, int* enableFeedback, int* landscapeLayout, int* useLegacyColorScheme);
  } bottomNavigationBar;

  struct ClipPathSt {
    ClipPathObjSt (*clipPath)(int* clipBehavior, DartObj* child);
    DartObj (*shape)(DartObj shape, int* clipBehavior, DartObj* child);
  } clipPath;

  struct CupertinoMagnifierSt {
    CupertinoMagnifierObjSt (*cupertinoMagnifier)(DartObj* size, DartObj* borderRadius, DartObj* additionalFocalPointOffset, ArrayC* shadows, int* clipBehavior, DartObj* borderSide, DartObj* inOutAnimation, double* magnificationScale);
  } cupertinoMagnifier;

  struct GlowingOverscrollIndicatorSt {
    GlowingOverscrollIndicatorObjSt (*glowingOverscrollIndicator)(int* showLeading, int* showTrailing, int axisDirection, DartObj color, DartObj* child);
  } glowingOverscrollIndicator;

  struct MagnifierSt {
    MagnifierObjSt (*magnifier)(DartObj* additionalFocalPointOffset, DartObj* borderRadius, DartObj* filmColor, ArrayC* shadows, int* clipBehavior, DartObj* size);
  } magnifier;

  struct MaterialBannerThemeSt {
    MaterialBannerThemeObjSt (*materialBannerTheme)(DartObj* data, DartObj child);
    MaterialBannerThemeDataObjSt (*of)(DartObj context);
  } materialBannerTheme;

  struct OverlaySt {
    OverlayObjSt (*overlay)(int* clipBehavior, int* alwaysSizeToContent);
    DartObj (*wrap)(int* clipBehavior, int* alwaysSizeToContent, DartObj child);
  } overlay;

  struct SliverClipRRectSt {
    SliverClipRRectObjSt (*sliverClipRRect)(DartObj sliver, DartObj* borderRadius, int* clipBehavior, int* clipOverlap);
  } sliverClipRRect;

  struct SliverClipRectSt {
    SliverClipRectObjSt (*sliverClipRect)(DartObj sliver, int* clipBehavior, int* clipOverlap);
  } sliverClipRect;

  struct TableRowInkWellSt {
    TableRowInkWellObjSt (*tableRowInkWell)(DartObj* child, GestureTapCallbackFFI* onTap, GestureTapCallbackFFI* onDoubleTap, GestureLongPressCallbackFFI* onLongPress, ValueChangedForBoolFFI* onHighlightChanged, ValueChangedForBoolFFI* onHover, GestureTapCallbackFFI* onSecondaryTap, GestureTapDownCallbackFFI* onSecondaryTapDown, DartObj* overlayColor);
  } tableRowInkWell;

  struct UnmanagedRestorationScopeSt {
    UnmanagedRestorationScopeObjSt (*unmanagedRestorationScope)(DartObj child);
  } unmanagedRestorationScope;

  struct CupertinoMenuDividerSt {
    CupertinoMenuDividerObjSt (*cupertinoMenuDivider)(DartObj* color);
  } cupertinoMenuDivider;

  struct CupertinoTextSelectionToolbarSt {
    CupertinoTextSelectionToolbarObjSt (*cupertinoTextSelectionToolbar)(DartObj anchorAbove, DartObj anchorBelow, ArrayC children, CupertinoToolbarBuilderFFI* toolbarBuilder);
  } cupertinoTextSelectionToolbar;

  struct OffstageSt {
    OffstageObjSt (*offstage)(int* offstage, DartObj* child);
  } offstage;

  struct CupertinoTextSelectionToolbarButtonSt {
    CupertinoTextSelectionToolbarButtonObjSt (*cupertinoTextSelectionToolbarButton)(VoidCallbackFFI* onPressed, DartObj child);
    CupertinoTextSelectionToolbarButtonObjSt (*text)(VoidCallbackFFI* onPressed, char* text);
    CupertinoTextSelectionToolbarButtonObjSt (*buttonItem)(DartObj buttonItem);
    char* (*getButtonLabel)(DartObj context, DartObj buttonItem);
  } cupertinoTextSelectionToolbarButton;

  struct ContextMenuButtonItemSt {
    ContextMenuButtonItemObjSt (*contextMenuButtonItem)(VoidCallbackFFI* onPressed, int* type, char* label);
  } contextMenuButtonItem;

  struct CupertinoDesktopTextSelectionToolbarButtonSt {
    CupertinoDesktopTextSelectionToolbarButtonObjSt (*cupertinoDesktopTextSelectionToolbarButton)(VoidCallbackFFI* onPressed, DartObj child);
    CupertinoDesktopTextSelectionToolbarButtonObjSt (*text)(VoidCallbackFFI* onPressed, char* text);
    CupertinoDesktopTextSelectionToolbarButtonObjSt (*buttonItem)(DartObj buttonItem);
  } cupertinoDesktopTextSelectionToolbarButton;

  struct CupertinoMenuItemSt {
    CupertinoMenuItemObjSt (*cupertinoMenuItem)(DartObj child, DartObj* subtitle, DartObj* leading, double* leadingWidth, DartObj* leadingMidpointAlignment, DartObj* trailing, double* trailingWidth, DartObj* trailingMidpointAlignment, DartObj* padding, DartObj* constraints, int* autofocus, ValueChangedForBoolFFI* onFocusChange, ValueChangedForBoolFFI* onHover, VoidCallbackFFI* onPressed, DartObj* decoration, int* behavior, int* requestCloseOnActivate, int* requestFocusOnHover, int* isDestructiveAction);
  } cupertinoMenuItem;

  struct CustomPaintSt {
    CustomPaintObjSt (*customPaint)(DartObj* size, int* isComplex, int* willChange, DartObj* child);
  } customPaint;

  struct InputDecorationThemeSt {
    InputDecorationThemeObjSt (*inputDecorationTheme)(DartObj* labelStyle, DartObj* floatingLabelStyle, DartObj* helperStyle, int* helperMaxLines, DartObj* hintStyle, DartObj* hintFadeDuration, int* hintMaxLines, DartObj* errorStyle, int* errorMaxLines, int* floatingLabelBehavior, int* isDense, DartObj* contentPadding, int* isCollapsed, DartObj* iconColor, DartObj* prefixStyle, DartObj* prefixIconColor, DartObj* prefixIconConstraints, DartObj* suffixStyle, DartObj* suffixIconColor, DartObj* suffixIconConstraints, DartObj* counterStyle, int* filled, DartObj* fillColor, DartObj* activeIndicatorBorder, DartObj* outlineBorder, DartObj* focusColor, DartObj* hoverColor, DartObj* errorBorder, DartObj* focusedBorder, DartObj* focusedErrorBorder, DartObj* disabledBorder, DartObj* enabledBorder, DartObj* border, int* alignLabelWithHint, DartObj* constraints, DartObj* visualDensity, DartObj* child);
  } inputDecorationTheme;

  struct ListTileThemeSt {
    ListTileThemeObjSt (*listTileTheme)(int* dense, DartObj* shape, int* style, DartObj* selectedColor, DartObj* iconColor, DartObj* textColor, DartObj* contentPadding, DartObj* tileColor, DartObj* selectedTileColor, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, int* controlAffinity, DartObj child);
    DartObj (*merge)(int* dense, DartObj* shape, int* style, DartObj* selectedColor, DartObj* iconColor, DartObj* textColor, DartObj* titleTextStyle, DartObj* subtitleTextStyle, DartObj* leadingAndTrailingTextStyle, DartObj* contentPadding, DartObj* tileColor, DartObj* selectedTileColor, int* enableFeedback, double* horizontalTitleGap, double* minVerticalPadding, double* minLeadingWidth, double* minTileHeight, int* titleAlignment, DartObj* visualDensity, int* controlAffinity, int* isThreeLine, DartObj child);
  } listTileTheme;

  struct RawGestureDetectorSt {
    RawGestureDetectorObjSt (*rawGestureDetector)(DartObj* child, int* behavior, int* excludeFromSemantics);
  } rawGestureDetector;

  struct CupertinoMenuAnchorSt {
    CupertinoMenuAnchorObjSt (*cupertinoMenuAnchor)(VoidCallbackFFI* onOpen, VoidCallbackFFI* onClose, CupertinoMenuAnimationStatusChangedCallbackFFI* onAnimationStatusChanged, DartObj* constraints, int* constrainCrossAxis, int* consumeOutsideTaps, int* enableSwipe, int* enableLongPressToOpen, int* useRootOverlay, DartObj* overlayPadding, ArrayC menuChildren, DartObj* child);
    int (*maybeHasLeadingOf)(DartObj context);
  } cupertinoMenuAnchor;

  struct DropdownButtonFormFieldSt {
    DropdownButtonFormFieldObjSt (*dropdownButtonFormField)(ArrayC* items, DropdownButtonBuilderFFI* selectedItemBuilder, DartObj* value, DartObj* initialValue, DartObj* hint, DartObj* disabledHint, ValueChangedForTOptFFI* onChanged, VoidCallbackFFI* onTap, int* elevation, DartObj* style, DartObj* icon, DartObj* iconDisabledColor, DartObj* iconEnabledColor, double* iconSize, int* isDense, int* isExpanded, double* itemHeight, DartObj* focusColor, int* autofocus, DartObj* dropdownColor, DartObj* decoration, FormFieldSetterForTFFI* onSaved, FormFieldValidatorForTFFI* validator, FormFieldErrorBuilderFFI* errorBuilder, char* forceErrorText, int* autovalidateMode, double* menuMaxHeight, int* enableFeedback, DartObj* alignment, DartObj* borderRadius, DartObj* padding, int* barrierDismissible);
  } dropdownButtonFormField;

  struct SliverReorderableListSt {
    SliverReorderableListObjSt (*sliverReorderableList)(IndexedWidgetBuilderFFI itemBuilder, int itemCount, ReorderCallbackFFI* onReorder, ReorderCallbackFFI* onReorderItem, VoidCallbackintFFI* onReorderStart, VoidCallbackintFFI* onReorderEnd, double* itemExtent, DartObj* prototypeItem, ReorderItemProxyDecoratorFFI* proxyDecorator, double* autoScrollerVelocityScalar);
  } sliverReorderableList;

  struct ReorderableListSt {
    ReorderableListObjSt (*reorderableList)(IndexedWidgetBuilderFFI itemBuilder, int itemCount, ReorderCallbackFFI* onReorder, ReorderCallbackFFI* onReorderItem, VoidCallbackintFFI* onReorderStart, VoidCallbackintFFI* onReorderEnd, double* itemExtent, DartObj* prototypeItem, ReorderItemProxyDecoratorFFI* proxyDecorator, DartObj* padding, int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, double* anchor, double* cacheExtent, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, double* autoScrollerVelocityScalar);
  } reorderableList;

  struct ReorderableListViewSt {
    ReorderableListViewObjSt (*reorderableListView)(ArrayC children, ReorderCallbackFFI* onReorder, ReorderCallbackFFI* onReorderItem, VoidCallbackintFFI* onReorderStart, VoidCallbackintFFI* onReorderEnd, double* itemExtent, DartObj* prototypeItem, ReorderItemProxyDecoratorFFI* proxyDecorator, int* buildDefaultDragHandles, DartObj* padding, DartObj* header, DartObj* footer, int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, double* anchor, double* cacheExtent, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, double* autoScrollerVelocityScalar);
    ReorderableListViewObjSt (*builder)(IndexedWidgetBuilderFFI itemBuilder, int itemCount, ReorderCallbackFFI* onReorder, ReorderCallbackFFI* onReorderItem, VoidCallbackintFFI* onReorderStart, VoidCallbackintFFI* onReorderEnd, double* itemExtent, DartObj* prototypeItem, ReorderItemProxyDecoratorFFI* proxyDecorator, int* buildDefaultDragHandles, DartObj* padding, DartObj* header, DartObj* footer, int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, double* anchor, double* cacheExtent, int* dragStartBehavior, int* keyboardDismissBehavior, char* restorationId, int* clipBehavior, double* autoScrollerVelocityScalar);
  } reorderableListView;

  struct AnimatedListSt {
    AnimatedListObjSt (*animatedList)(AnimatedItemBuilderFFI itemBuilder, int* initialItemCount, int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, int* clipBehavior);
    AnimatedListObjSt (*separated)(AnimatedItemBuilderFFI itemBuilder, AnimatedItemBuilderFFI separatorBuilder, AnimatedItemBuilderFFI removedSeparatorBuilder, int* initialItemCount, int* scrollDirection, int* reverse, int* primary, int* shrinkWrap, DartObj* padding, int* clipBehavior);
  } animatedList;

  struct SliverAnimatedListSt {
    SliverAnimatedListObjSt (*sliverAnimatedList)(AnimatedItemBuilderFFI itemBuilder, int* initialItemCount);
  } sliverAnimatedList;

  struct RawTooltipSt {
    RawTooltipObjSt (*rawTooltip)(char* semanticsTooltip, TooltipComponentBuilderFFI tooltipBuilder, DartObj* hoverDelay, DartObj* touchDelay, DartObj* dismissDelay, int* enableTapToDismiss, int* triggerMode, int* enableFeedback, TooltipTriggeredCallbackFFI* onTriggered, int* ignorePointer, DartObj child);
    int (*dismissAllToolTips)(void);
  } rawTooltip;

  struct TextSelectionGestureDetectorSt {
    TextSelectionGestureDetectorObjSt (*textSelectionGestureDetector)(VoidCallbackFFI* onTapTrackStart, VoidCallbackFFI* onTapTrackReset, GestureTapDragDownCallbackFFI* onTapDown, GestureForcePressStartCallbackFFI* onForcePressStart, GestureForcePressEndCallbackFFI* onForcePressEnd, GestureTapCallbackFFI* onSecondaryTap, GestureTapDownCallbackFFI* onSecondaryTapDown, GestureTapDragUpCallbackFFI* onSingleTapUp, GestureCancelCallbackFFI* onSingleTapCancel, GestureTapCallbackFFI* onUserTap, GestureLongPressStartCallbackFFI* onSingleLongTapStart, GestureLongPressMoveUpdateCallbackFFI* onSingleLongTapMoveUpdate, GestureLongPressEndCallbackFFI* onSingleLongTapEnd, GestureLongPressCancelCallbackFFI* onSingleLongTapCancel, GestureTapDragDownCallbackFFI* onDoubleTapDown, GestureTapDragDownCallbackFFI* onTripleTapDown, GestureTapDragStartCallbackFFI* onDragSelectionStart, GestureTapDragUpdateCallbackFFI* onDragSelectionUpdate, GestureTapDragEndCallbackFFI* onDragSelectionEnd, int* onUserTapAlwaysCalled, int* behavior, DartObj child);
  } textSelectionGestureDetector;

  struct TextFormFieldSt {
    TextFormFieldObjSt (*textFormField)(DartObj* groupId, char* initialValue, char* forceErrorText, DartObj* decoration, int* textCapitalization, int* textInputAction, DartObj* style, int* textDirection, int* textAlign, int* autofocus, int* readOnly, int* showCursor, char* obscuringCharacter, int* obscureText, int* autocorrect, int* smartDashesType, int* smartQuotesType, int* enableSuggestions, int* maxLengthEnforcement, int* maxLines, int* minLines, int* expands, int* maxLength, ValueChangedForStringFFI* onChanged, GestureTapCallbackFFI* onTap, int* onTapAlwaysCalled, TapRegionCallbackFFI* onTapOutside, TapRegionUpCallbackFFI* onTapUpOutside, VoidCallbackFFI* onEditingComplete, ValueChangedForStringFFI* onFieldSubmitted, FormFieldSetterForStringFFI* onSaved, FormFieldValidatorForStringFFI* validator, FormFieldErrorBuilderFFI* errorBuilder, int* enabled, int* ignorePointers, double* cursorWidth, double* cursorHeight, DartObj* cursorRadius, DartObj* cursorColor, DartObj* cursorErrorColor, int* keyboardAppearance, DartObj* scrollPadding, int* enableInteractiveSelection, int* selectAllOnFocus, InputCounterWidgetBuilderFFI* buildCounter, char*** autofillHints, int* autovalidateMode, char* restorationId, int* enableIMEPersonalizedLearning, int* cursorOpacityAnimates, int* selectionHeightStyle, int* selectionWidthStyle, int* dragStartBehavior, int* clipBehavior, int* scribbleEnabled, int* stylusHandwritingEnabled, int* canRequestFocus);
  } textFormField;

  struct CallbackActionSt {
    DartObj (*callbackAction)(OnInvokeCallbackForTFFI onInvoke);
  } callbackAction;

  struct ActionListenerSt {
    ActionListenerObjSt (*actionListener)(ActionListenerCallbackFFI listener, DartObj action, DartObj child);
  } actionListener;

  struct TextSelectionToolbarAnchorsSt {
    TextSelectionToolbarAnchorsObjSt (*textSelectionToolbarAnchors)(DartObj primaryAnchor, DartObj* secondaryAnchor);
  } textSelectionToolbarAnchors;

  struct CupertinoAdaptiveTextSelectionToolbarSt {
    CupertinoAdaptiveTextSelectionToolbarObjSt (*cupertinoAdaptiveTextSelectionToolbar)(ArrayC* children, DartObj anchors);
    CupertinoAdaptiveTextSelectionToolbarObjSt (*buttonItems)(ArrayC* buttonItems, DartObj anchors);
    CupertinoAdaptiveTextSelectionToolbarObjSt (*editable)(int clipboardStatus, VoidCallbackFFI* onCopy, VoidCallbackFFI* onCut, VoidCallbackFFI* onPaste, VoidCallbackFFI* onSelectAll, VoidCallbackFFI* onLookUp, VoidCallbackFFI* onSearchWeb, VoidCallbackFFI* onShare, VoidCallbackFFI* onLiveTextInput, DartObj anchors);
  } cupertinoAdaptiveTextSelectionToolbar;

  struct SpellCheckSuggestionsToolbarSt {
    SpellCheckSuggestionsToolbarObjSt (*spellCheckSuggestionsToolbar)(DartObj anchor, ArrayC buttonItems);
    DartObj (*getToolbarAnchor)(DartObj anchors);
  } spellCheckSuggestionsToolbar;

  struct SliverGridDelegateWithFixedCrossAxisCountSt {
    DartObj (*sliverGridDelegateWithFixedCrossAxisCount)(int crossAxisCount, double* mainAxisSpacing, double* crossAxisSpacing, double* childAspectRatio, double* mainAxisExtent);
  } sliverGridDelegateWithFixedCrossAxisCount;

  struct SliverAnimatedGridSt {
    SliverAnimatedGridObjSt (*sliverAnimatedGrid)(AnimatedItemBuilderFFI itemBuilder, DartObj gridDelegate, int* initialItemCount);
  } sliverAnimatedGrid;

  struct AnimatedGridSt {
    AnimatedGridObjSt (*animatedGrid)(AnimatedItemBuilderFFI itemBuilder, DartObj gridDelegate, int* initialItemCount, int* scrollDirection, int* reverse, int* primary, DartObj* padding, int* clipBehavior);
  } animatedGrid;

  struct ButtonBarThemeSt {
    ButtonBarThemeObjSt (*buttonBarTheme)(DartObj data, DartObj child);
    ButtonBarThemeDataObjSt (*of)(DartObj context);
  } buttonBarTheme;

  struct DesktopTextSelectionToolbarLayoutDelegateSt {
    DartObj (*desktopTextSelectionToolbarLayoutDelegate)(DartObj anchor);
  } desktopTextSelectionToolbarLayoutDelegate;

  struct CustomSingleChildLayoutSt {
    CustomSingleChildLayoutObjSt (*customSingleChildLayout)(DartObj delegate, DartObj* child);
  } customSingleChildLayout;

  struct NumericFocusOrderSt {
    NumericFocusOrderObjSt (*numericFocusOrder)(double order);
  } numericFocusOrder;

  struct FocusTraversalOrderSt {
    FocusTraversalOrderObjSt (*focusTraversalOrder)(DartObj order, DartObj child);
    DartObj (*of)(DartObj context);
    DartObj (*maybeOf)(DartObj context);
  } focusTraversalOrder;

  struct SubStateSt {
    SubStateObjSt (*subState)(VoidCallbackFFI initStateFn, VoidCallbackDartObjFFI didUpdateWidgetFn, VoidCallbackFFI reassembleFn, VoidCallbackFFI deactivateFn, VoidCallbackFFI activateFn, VoidCallbackFFI disposeFn, DartObjCallbackDartObjFFI buildFn, VoidCallbackFFI didChangeDependenciesFn);
  } subState;

  struct SubStatefulWidgetSt {
    SubStatefulWidgetObjSt (*subStatefulWidget)(DartObjCallbackFFI createStateFn);
  } subStatefulWidget;

  struct SubStatelessWidgetSt {
    SubStatelessWidgetObjSt (*subStatelessWidget)(DartObjCallbackDartObjFFI buildFn);
  } subStatelessWidget;

  struct SubAnimatedStateSt {
    SubAnimatedStateObjSt (*subAnimatedState)(VoidCallbackFFI initStateFn, VoidCallbackDartObjFFI didUpdateWidgetFn, VoidCallbackFFI reassembleFn, VoidCallbackFFI deactivateFn, VoidCallbackFFI activateFn, VoidCallbackFFI disposeFn, DartObjCallbackDartObjFFI buildFn, VoidCallbackFFI didChangeDependenciesFn);
    DartObj (*animationController)(DartObj self, DartObj duration);
  } subAnimatedState;

} WidgetFactories;
