package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
public class EWT {
  public static Future showDialog(BuildContextI context, Function<BuildContext, Widget> builder) {
    int _ret = NativeObj.Base.factories().dialogShowDialog(context.build(),
      builder,
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty());
    if (_ret <= 0) throw new RuntimeException("Failed to created widget Future<T?>");
    return new Future() { public int getId() { return _ret; } };
  }
  public static Future<DateTime> showDatePicker(BuildContextI context, DateTimeI firstDate, DateTimeI lastDate) {
    int _ret = NativeObj.Base.factories().date_pickerShowDatePicker(context.build(),
      Optional.empty(),
      firstDate.build(),
      lastDate.build(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty());
    if (_ret <= 0) throw new RuntimeException("Failed to created widget Future<DateTime?>");
    return new Future() { public int getId() { return _ret; } };
  }
  public static Future<TimeOfDay> showTimePicker(BuildContextI context, TimeOfDayI initialTime) {
    int _ret = NativeObj.Base.factories().time_pickerShowTimePicker(context.build(),
      initialTime.build(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty());
    if (_ret <= 0) throw new RuntimeException("Failed to created widget Future<TimeOfDay?>");
    return new Future() { public int getId() { return _ret; } };
  }
  public static Future showDateRangePicker(BuildContextI context, DateTimeI firstDate, DateTimeI lastDate) {
    int _ret = NativeObj.Base.factories().date_pickerShowDateRangePicker(context.build(),
      firstDate.build(),
      lastDate.build(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty());
    if (_ret <= 0) throw new RuntimeException("Failed to created widget Future<DateTimeRange<DateTime>?>");
    return new Future() { public int getId() { return _ret; } };
  }
  public static String widgetTypeOf(int id) {
    return NativeObj.Base.factories().type_registry_helpersWidgetTypeOf(id);
  }
  public static TextStyleTextStyleBuilder TextStyle() {
    return TextStyleTextStyleBuilder.textStyleTextStyle();
  }

  public static ColorColorBuilder Color(int value) {
    return ColorColorBuilder.colorColor(value);
  }
  public static ColorFromBuilder Color_from(double alpha, double red, double green, double blue) {
    return ColorFromBuilder.colorFrom(alpha, red, green, blue);
  }
  public static ColorFromARGBBuilder Color_fromARGB(int a, int r, int g, int b) {
    return ColorFromARGBBuilder.colorFromARGB(a, r, g, b);
  }
  public static ColorFromRGBOBuilder Color_fromRGBO(int r, int g, int b, double opacity) {
    return ColorFromRGBOBuilder.colorFromRGBO(r, g, b, opacity);
  }

  public static OffsetOffsetBuilder Offset(double dx, double dy) {
    return OffsetOffsetBuilder.offsetOffset(dx, dy);
  }
  public static OffsetFromDirectionBuilder Offset_fromDirection(double direction) {
    return OffsetFromDirectionBuilder.offsetFromDirection(direction);
  }

  public static DateTimeDateTimeBuilder DateTime(int year) {
    return DateTimeDateTimeBuilder.dateTimeDateTime(year);
  }
  public static DateTimeUtcBuilder DateTime_utc(int year) {
    return DateTimeUtcBuilder.dateTimeUtc(year);
  }
  public static DateTimeNowBuilder DateTime_now() {
    return DateTimeNowBuilder.dateTimeNow();
  }
  public static DateTimeTimestampBuilder DateTime_timestamp() {
    return DateTimeTimestampBuilder.dateTimeTimestamp();
  }
  public static DateTimeFromMillisecondsSinceEpochBuilder DateTime_fromMillisecondsSinceEpoch(int millisecondsSinceEpoch) {
    return DateTimeFromMillisecondsSinceEpochBuilder.dateTimeFromMillisecondsSinceEpoch(millisecondsSinceEpoch);
  }
  public static DateTimeFromMicrosecondsSinceEpochBuilder DateTime_fromMicrosecondsSinceEpoch(int microsecondsSinceEpoch) {
    return DateTimeFromMicrosecondsSinceEpochBuilder.dateTimeFromMicrosecondsSinceEpoch(microsecondsSinceEpoch);
  }

  public static IconIconBuilder Icon(IconDataI icon) {
    return IconIconBuilder.iconIcon(icon);
  }

  public static TimeOfDayTimeOfDayBuilder TimeOfDay(int hour, int minute) {
    return TimeOfDayTimeOfDayBuilder.timeOfDayTimeOfDay(hour, minute);
  }
  public static TimeOfDayFromDateTimeBuilder TimeOfDay_fromDateTime(DateTimeI time) {
    return TimeOfDayFromDateTimeBuilder.timeOfDayFromDateTime(time);
  }
  public static TimeOfDayNowBuilder TimeOfDay_now() {
    return TimeOfDayNowBuilder.timeOfDayNow();
  }

  public static FontWeightFontWeightBuilder FontWeight(int value) {
    return FontWeightFontWeightBuilder.fontWeightFontWeight(value);
  }

  public static ShadowShadowBuilder Shadow() {
    return ShadowShadowBuilder.shadowShadow();
  }

  public static TextDecorationCombineBuilder TextDecoration_combine(List<TextDecorationI> decorations) {
    return TextDecorationCombineBuilder.textDecorationCombine(decorations);
  }

  public static IconDataIconDataBuilder IconData(int codePoint) {
    return IconDataIconDataBuilder.iconDataIconData(codePoint);
  }

  public static TextTextBuilder Text(String data) {
    return TextTextBuilder.textText(data);
  }
  public static TextRichBuilder Text_rich(InlineSpanI textSpan) {
    return TextRichBuilder.textRich(textSpan);
  }

  public static TextSpanTextSpanBuilder TextSpan() {
    return TextSpanTextSpanBuilder.textSpanTextSpan();
  }

  public static PointerEnterEventPointerEnterEventBuilder PointerEnterEvent() {
    return PointerEnterEventPointerEnterEventBuilder.pointerEnterEventPointerEnterEvent();
  }
  public static PointerEnterEventFromMouseEventBuilder PointerEnterEvent_fromMouseEvent(PointerEventI event) {
    return PointerEnterEventFromMouseEventBuilder.pointerEnterEventFromMouseEvent(event);
  }

  public static PointerExitEventPointerExitEventBuilder PointerExitEvent() {
    return PointerExitEventPointerExitEventBuilder.pointerExitEventPointerExitEvent();
  }
  public static PointerExitEventFromMouseEventBuilder PointerExitEvent_fromMouseEvent(PointerEventI event) {
    return PointerExitEventFromMouseEventBuilder.pointerExitEventFromMouseEvent(event);
  }

  public static DurationDurationBuilder Duration() {
    return DurationDurationBuilder.durationDuration();
  }

  public static RichTextRichTextBuilder RichText(InlineSpanI text) {
    return RichTextRichTextBuilder.richTextRichText(text);
  }

  public static CenterCenterBuilder Center() {
    return CenterCenterBuilder.centerCenter();
  }

  public static AlignAlignBuilder Align() {
    return AlignAlignBuilder.alignAlign();
  }

  public static ColumnColumnBuilder Column() {
    return ColumnColumnBuilder.columnColumn();
  }

  public static FlexFlexBuilder Flex(Axis direction) {
    return FlexFlexBuilder.flexFlex(direction);
  }

  public static RowRowBuilder Row() {
    return RowRowBuilder.rowRow();
  }

  public static EwtGraphViewEwtGraphViewBuilder EwtGraphView(List<WidgetI> nodes) {
    return EwtGraphViewEwtGraphViewBuilder.ewtGraphViewEwtGraphView(nodes);
  }

  public static EwtMapViewEwtMapViewBuilder EwtMapView(List<WidgetI> markers) {
    return EwtMapViewEwtMapViewBuilder.ewtMapViewEwtMapView(markers);
  }

  public static EwtValueEwtValueBuilder EwtValue(String text) {
    return EwtValueEwtValueBuilder.ewtValueEwtValue(text);
  }

  public static TransformRotateBuilder Transform_rotate(double angle) {
    return TransformRotateBuilder.transformRotate(angle);
  }
  public static TransformTranslateBuilder Transform_translate(OffsetI offset) {
    return TransformTranslateBuilder.transformTranslate(offset);
  }
  public static TransformScaleBuilder Transform_scale() {
    return TransformScaleBuilder.transformScale();
  }
  public static TransformFlipBuilder Transform_flip() {
    return TransformFlipBuilder.transformFlip();
  }

  public static OpacityOpacityBuilder Opacity(double opacity) {
    return OpacityOpacityBuilder.opacityOpacity(opacity);
  }

  public static StackStackBuilder Stack() {
    return StackStackBuilder.stackStack();
  }

  public static BoxConstraintsBoxConstraintsBuilder BoxConstraints() {
    return BoxConstraintsBoxConstraintsBuilder.boxConstraintsBoxConstraints();
  }
  public static BoxConstraintsTightBuilder BoxConstraints_tight(SizeI size) {
    return BoxConstraintsTightBuilder.boxConstraintsTight(size);
  }
  public static BoxConstraintsTightForBuilder BoxConstraints_tightFor() {
    return BoxConstraintsTightForBuilder.boxConstraintsTightFor();
  }
  public static BoxConstraintsTightForFiniteBuilder BoxConstraints_tightForFinite() {
    return BoxConstraintsTightForFiniteBuilder.boxConstraintsTightForFinite();
  }
  public static BoxConstraintsLooseBuilder BoxConstraints_loose(SizeI size) {
    return BoxConstraintsLooseBuilder.boxConstraintsLoose(size);
  }
  public static BoxConstraintsExpandBuilder BoxConstraints_expand() {
    return BoxConstraintsExpandBuilder.boxConstraintsExpand();
  }

  public static SizeSizeBuilder Size(double width, double height) {
    return SizeSizeBuilder.sizeSize(width, height);
  }
  public static SizeCopyBuilder Size_copy(SizeI source) {
    return SizeCopyBuilder.sizeCopy(source);
  }
  public static SizeSquareBuilder Size_square(double dimension) {
    return SizeSquareBuilder.sizeSquare(dimension);
  }
  public static SizeFromWidthBuilder Size_fromWidth(double width) {
    return SizeFromWidthBuilder.sizeFromWidth(width);
  }
  public static SizeFromHeightBuilder Size_fromHeight(double height) {
    return SizeFromHeightBuilder.sizeFromHeight(height);
  }
  public static SizeFromRadiusBuilder Size_fromRadius(double radius) {
    return SizeFromRadiusBuilder.sizeFromRadius(radius);
  }

  public static ContainerContainerBuilder Container() {
    return ContainerContainerBuilder.containerContainer();
  }

  public static StackParentDataStackParentDataBuilder StackParentData() {
    return StackParentDataStackParentDataBuilder.stackParentDataStackParentData();
  }

  public static BoxParentDataBoxParentDataBuilder BoxParentData() {
    return BoxParentDataBoxParentDataBuilder.boxParentDataBoxParentData();
  }

  public static ParentDataParentDataBuilder ParentData() {
    return ParentDataParentDataBuilder.parentDataParentData();
  }

  public static FlexParentDataFlexParentDataBuilder FlexParentData() {
    return FlexParentDataFlexParentDataBuilder.flexParentDataFlexParentData();
  }

  public static PositionedPositionedBuilder Positioned() {
    return PositionedPositionedBuilder.positionedPositioned();
  }
  public static PositionedFillBuilder Positioned_fill() {
    return PositionedFillBuilder.positionedFill();
  }
  public static PositionedDirectionalBuilder Positioned_directional(TextDirection textDirection) {
    return PositionedDirectionalBuilder.positionedDirectional(textDirection);
  }

  public static BoxDecorationBoxDecorationBuilder BoxDecoration() {
    return BoxDecorationBoxDecorationBuilder.boxDecorationBoxDecoration();
  }

  public static BoxShadowBoxShadowBuilder BoxShadow() {
    return BoxShadowBoxShadowBuilder.boxShadowBoxShadow();
  }

  public static RadiusCircularBuilder Radius_circular(double radius) {
    return RadiusCircularBuilder.radiusCircular(radius);
  }
  public static RadiusEllipticalBuilder Radius_elliptical(double x, double y) {
    return RadiusEllipticalBuilder.radiusElliptical(x, y);
  }

  public static BorderRadiusAllBuilder BorderRadius_all(RadiusI radius) {
    return BorderRadiusAllBuilder.borderRadiusAll(radius);
  }
  public static BorderRadiusCircularBuilder BorderRadius_circular(double radius) {
    return BorderRadiusCircularBuilder.borderRadiusCircular(radius);
  }
  public static BorderRadiusVerticalBuilder BorderRadius_vertical() {
    return BorderRadiusVerticalBuilder.borderRadiusVertical();
  }
  public static BorderRadiusHorizontalBuilder BorderRadius_horizontal() {
    return BorderRadiusHorizontalBuilder.borderRadiusHorizontal();
  }
  public static BorderRadiusOnlyBuilder BorderRadius_only() {
    return BorderRadiusOnlyBuilder.borderRadiusOnly();
  }

  public static PaddingPaddingBuilder Padding(EdgeInsetsGeometryI padding) {
    return PaddingPaddingBuilder.paddingPadding(padding);
  }

  public static EdgeInsetsFromLTRBBuilder EdgeInsets_fromLTRB(double left, double top, double right, double bottom) {
    return EdgeInsetsFromLTRBBuilder.edgeInsetsFromLTRB(left, top, right, bottom);
  }
  public static EdgeInsetsAllBuilder EdgeInsets_all(double value) {
    return EdgeInsetsAllBuilder.edgeInsetsAll(value);
  }
  public static EdgeInsetsOnlyBuilder EdgeInsets_only() {
    return EdgeInsetsOnlyBuilder.edgeInsetsOnly();
  }
  public static EdgeInsetsSymmetricBuilder EdgeInsets_symmetric() {
    return EdgeInsetsSymmetricBuilder.edgeInsetsSymmetric();
  }

  public static BorderSideBorderSideBuilder BorderSide() {
    return BorderSideBorderSideBuilder.borderSideBorderSide();
  }

  public static BorderBorderBuilder Border() {
    return BorderBorderBuilder.borderBorder();
  }
  public static BorderFromBorderSideBuilder Border_fromBorderSide(BorderSideI side) {
    return BorderFromBorderSideBuilder.borderFromBorderSide(side);
  }
  public static BorderSymmetricBuilder Border_symmetric() {
    return BorderSymmetricBuilder.borderSymmetric();
  }
  public static BorderAllBuilder Border_all() {
    return BorderAllBuilder.borderAll();
  }

  public static RoundedRectangleBorderRoundedRectangleBorderBuilder RoundedRectangleBorder() {
    return RoundedRectangleBorderRoundedRectangleBorderBuilder.roundedRectangleBorderRoundedRectangleBorder();
  }

  public static AnimationControllerAnimationControllerBuilder AnimationController() {
    return AnimationControllerAnimationControllerBuilder.animationControllerAnimationController();
  }
  public static AnimationControllerUnboundedBuilder AnimationController_unbounded() {
    return AnimationControllerUnboundedBuilder.animationControllerUnbounded();
  }

  public static AnimatedBuilderAnimatedBuilderBuilder AnimatedBuilder(ListenableI animation, BiFunction<BuildContext, Widget, Widget> builder) {
    return AnimatedBuilderAnimatedBuilderBuilder.animatedBuilderAnimatedBuilder(animation, builder);
  }

  public static ListenableBuilderListenableBuilderBuilder ListenableBuilder(ListenableI listenable, BiFunction<BuildContext, Widget, Widget> builder) {
    return ListenableBuilderListenableBuilderBuilder.listenableBuilderListenableBuilder(listenable, builder);
  }

  public static VelocityVelocityBuilder Velocity(OffsetI pixelsPerSecond) {
    return VelocityVelocityBuilder.velocityVelocity(pixelsPerSecond);
  }

  public static TapDownDetailsTapDownDetailsBuilder TapDownDetails() {
    return TapDownDetailsTapDownDetailsBuilder.tapDownDetailsTapDownDetails();
  }

  public static TapUpDetailsTapUpDetailsBuilder TapUpDetails() {
    return TapUpDetailsTapUpDetailsBuilder.tapUpDetailsTapUpDetails();
  }

  public static TapMoveDetailsTapMoveDetailsBuilder TapMoveDetails(PointerDeviceKind kind) {
    return TapMoveDetailsTapMoveDetailsBuilder.tapMoveDetailsTapMoveDetails(kind);
  }

  public static TapDragDownDetailsTapDragDownDetailsBuilder TapDragDownDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragDownDetailsTapDragDownDetailsBuilder.tapDragDownDetailsTapDragDownDetails(globalPosition, localPosition);
  }

  public static TapDragUpDetailsTapDragUpDetailsBuilder TapDragUpDetails(OffsetI globalPosition, OffsetI localPosition, PointerDeviceKind kind, int consecutiveTapCount) {
    return TapDragUpDetailsTapDragUpDetailsBuilder.tapDragUpDetailsTapDragUpDetails(globalPosition, localPosition, kind, consecutiveTapCount);
  }

  public static TapDragStartDetailsTapDragStartDetailsBuilder TapDragStartDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragStartDetailsTapDragStartDetailsBuilder.tapDragStartDetailsTapDragStartDetails(globalPosition, localPosition);
  }

  public static TapDragUpdateDetailsTapDragUpdateDetailsBuilder TapDragUpdateDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragUpdateDetailsTapDragUpdateDetailsBuilder.tapDragUpdateDetailsTapDragUpdateDetails(globalPosition, localPosition);
  }

  public static TapDragEndDetailsTapDragEndDetailsBuilder TapDragEndDetails() {
    return TapDragEndDetailsTapDragEndDetailsBuilder.tapDragEndDetailsTapDragEndDetails();
  }

  public static LongPressDownDetailsLongPressDownDetailsBuilder LongPressDownDetails() {
    return LongPressDownDetailsLongPressDownDetailsBuilder.longPressDownDetailsLongPressDownDetails();
  }

  public static LongPressStartDetailsLongPressStartDetailsBuilder LongPressStartDetails() {
    return LongPressStartDetailsLongPressStartDetailsBuilder.longPressStartDetailsLongPressStartDetails();
  }

  public static LongPressMoveUpdateDetailsLongPressMoveUpdateDetailsBuilder LongPressMoveUpdateDetails() {
    return LongPressMoveUpdateDetailsLongPressMoveUpdateDetailsBuilder.longPressMoveUpdateDetailsLongPressMoveUpdateDetails();
  }

  public static LongPressEndDetailsLongPressEndDetailsBuilder LongPressEndDetails() {
    return LongPressEndDetailsLongPressEndDetailsBuilder.longPressEndDetailsLongPressEndDetails();
  }

  public static DragDownDetailsDragDownDetailsBuilder DragDownDetails() {
    return DragDownDetailsDragDownDetailsBuilder.dragDownDetailsDragDownDetails();
  }

  public static DragStartDetailsDragStartDetailsBuilder DragStartDetails() {
    return DragStartDetailsDragStartDetailsBuilder.dragStartDetailsDragStartDetails();
  }

  public static DragUpdateDetailsDragUpdateDetailsBuilder DragUpdateDetails(OffsetI globalPosition) {
    return DragUpdateDetailsDragUpdateDetailsBuilder.dragUpdateDetailsDragUpdateDetails(globalPosition);
  }

  public static DragEndDetailsDragEndDetailsBuilder DragEndDetails() {
    return DragEndDetailsDragEndDetailsBuilder.dragEndDetailsDragEndDetails();
  }

  public static ScaleStartDetailsScaleStartDetailsBuilder ScaleStartDetails() {
    return ScaleStartDetailsScaleStartDetailsBuilder.scaleStartDetailsScaleStartDetails();
  }

  public static ScaleUpdateDetailsScaleUpdateDetailsBuilder ScaleUpdateDetails() {
    return ScaleUpdateDetailsScaleUpdateDetailsBuilder.scaleUpdateDetailsScaleUpdateDetails();
  }

  public static ScaleEndDetailsScaleEndDetailsBuilder ScaleEndDetails() {
    return ScaleEndDetailsScaleEndDetailsBuilder.scaleEndDetailsScaleEndDetails();
  }

  public static ForcePressDetailsForcePressDetailsBuilder ForcePressDetails(OffsetI globalPosition) {
    return ForcePressDetailsForcePressDetailsBuilder.forcePressDetailsForcePressDetails(globalPosition);
  }

  public static DraggableDetailsDraggableDetailsBuilder DraggableDetails() {
    return DraggableDetailsDraggableDetailsBuilder.draggableDetailsDraggableDetails();
  }

  public static <T extends NativeObj> DragTargetDetailsDragTargetDetailsBuilder<T> DragTargetDetails(NativeObj data, OffsetI offset) {
    return DragTargetDetailsDragTargetDetailsBuilder.dragTargetDetailsDragTargetDetails(data, offset);
  }

  public static PointerDownEventPointerDownEventBuilder PointerDownEvent() {
    return PointerDownEventPointerDownEventBuilder.pointerDownEventPointerDownEvent();
  }

  public static PointerUpEventPointerUpEventBuilder PointerUpEvent() {
    return PointerUpEventPointerUpEventBuilder.pointerUpEventPointerUpEvent();
  }

  public static PointerHoverEventPointerHoverEventBuilder PointerHoverEvent() {
    return PointerHoverEventPointerHoverEventBuilder.pointerHoverEventPointerHoverEvent();
  }

  public static CubicCubicBuilder Cubic(double a, double b, double c, double d) {
    return CubicCubicBuilder.cubicCubic(a, b, c, d);
  }

  public static ThreePointCubicThreePointCubicBuilder ThreePointCubic(OffsetI a1, OffsetI b1, OffsetI midpoint, OffsetI a2, OffsetI b2) {
    return ThreePointCubicThreePointCubicBuilder.threePointCubicThreePointCubic(a1, b1, midpoint, a2, b2);
  }

  public static ElasticOutCurveElasticOutCurveBuilder ElasticOutCurve() {
    return ElasticOutCurveElasticOutCurveBuilder.elasticOutCurveElasticOutCurve();
  }

  public static ElasticInCurveElasticInCurveBuilder ElasticInCurve() {
    return ElasticInCurveElasticInCurveBuilder.elasticInCurveElasticInCurve();
  }

  public static ElasticInOutCurveElasticInOutCurveBuilder ElasticInOutCurve() {
    return ElasticInOutCurveElasticInOutCurveBuilder.elasticInOutCurveElasticInOutCurve();
  }

  public static CurvedAnimationCurvedAnimationBuilder CurvedAnimation(AnimationI parent, CurveI curve) {
    return CurvedAnimationCurvedAnimationBuilder.curvedAnimationCurvedAnimation(parent, curve);
  }

  public static SizedBoxSizedBoxBuilder SizedBox() {
    return SizedBoxSizedBoxBuilder.sizedBoxSizedBox();
  }
  public static SizedBoxExpandBuilder SizedBox_expand() {
    return SizedBoxExpandBuilder.sizedBoxExpand();
  }
  public static SizedBoxShrinkBuilder SizedBox_shrink() {
    return SizedBoxShrinkBuilder.sizedBoxShrink();
  }
  public static SizedBoxFromSizeBuilder SizedBox_fromSize() {
    return SizedBoxFromSizeBuilder.sizedBoxFromSize();
  }
  public static SizedBoxSquareBuilder SizedBox_square() {
    return SizedBoxSquareBuilder.sizedBoxSquare();
  }

  public static AlignmentAlignmentBuilder Alignment(double x, double y) {
    return AlignmentAlignmentBuilder.alignmentAlignment(x, y);
  }

  public static AlignmentDirectionalAlignmentDirectionalBuilder AlignmentDirectional(double start, double y) {
    return AlignmentDirectionalAlignmentDirectionalBuilder.alignmentDirectionalAlignmentDirectional(start, y);
  }

  public static MouseRegionMouseRegionBuilder MouseRegion() {
    return MouseRegionMouseRegionBuilder.mouseRegionMouseRegion();
  }

  public static ExpandedExpandedBuilder Expanded() {
    return ExpandedExpandedBuilder.expandedExpanded();
  }

  public static FlexibleFlexibleBuilder Flexible() {
    return FlexibleFlexibleBuilder.flexibleFlexible();
  }

  public static SafeAreaSafeAreaBuilder SafeArea() {
    return SafeAreaSafeAreaBuilder.safeAreaSafeArea();
  }

  public static RotationTransitionRotationTransitionBuilder RotationTransition(AnimationI turns) {
    return RotationTransitionRotationTransitionBuilder.rotationTransitionRotationTransition(turns);
  }

  public static FadeTransitionFadeTransitionBuilder FadeTransition(AnimationI opacity) {
    return FadeTransitionFadeTransitionBuilder.fadeTransitionFadeTransition(opacity);
  }

  public static ScaleTransitionScaleTransitionBuilder ScaleTransition(AnimationI scale) {
    return ScaleTransitionScaleTransitionBuilder.scaleTransitionScaleTransition(scale);
  }

  public static AspectRatioAspectRatioBuilder AspectRatio(double aspectRatio) {
    return AspectRatioAspectRatioBuilder.aspectRatioAspectRatio(aspectRatio);
  }

  public static ClipOvalClipOvalBuilder ClipOval() {
    return ClipOvalClipOvalBuilder.clipOvalClipOval();
  }

  public static ClipRRectClipRRectBuilder ClipRRect() {
    return ClipRRectClipRRectBuilder.clipRRectClipRRect();
  }

  public static ClipRectClipRectBuilder ClipRect() {
    return ClipRectClipRectBuilder.clipRectClipRect();
  }

  public static ClipRSuperellipseClipRSuperellipseBuilder ClipRSuperellipse() {
    return ClipRSuperellipseClipRSuperellipseBuilder.clipRSuperellipseClipRSuperellipse();
  }

  public static ColoredBoxColoredBoxBuilder ColoredBox(ColorI color) {
    return ColoredBoxColoredBoxBuilder.coloredBoxColoredBox(color);
  }

  public static ConstrainedBoxConstrainedBoxBuilder ConstrainedBox(BoxConstraintsI constraints) {
    return ConstrainedBoxConstrainedBoxBuilder.constrainedBoxConstrainedBox(constraints);
  }

  public static DecoratedBoxDecoratedBoxBuilder DecoratedBox(DecorationI decoration) {
    return DecoratedBoxDecoratedBoxBuilder.decoratedBoxDecoratedBox(decoration);
  }

  public static FittedBoxFittedBoxBuilder FittedBox() {
    return FittedBoxFittedBoxBuilder.fittedBoxFittedBox();
  }

  public static FractionallySizedBoxFractionallySizedBoxBuilder FractionallySizedBox() {
    return FractionallySizedBoxFractionallySizedBoxBuilder.fractionallySizedBoxFractionallySizedBox();
  }

  public static IntrinsicHeightIntrinsicHeightBuilder IntrinsicHeight() {
    return IntrinsicHeightIntrinsicHeightBuilder.intrinsicHeightIntrinsicHeight();
  }

  public static IntrinsicWidthIntrinsicWidthBuilder IntrinsicWidth() {
    return IntrinsicWidthIntrinsicWidthBuilder.intrinsicWidthIntrinsicWidth();
  }

  public static LimitedBoxLimitedBoxBuilder LimitedBox() {
    return LimitedBoxLimitedBoxBuilder.limitedBoxLimitedBox();
  }

  public static PlaceholderPlaceholderBuilder Placeholder() {
    return PlaceholderPlaceholderBuilder.placeholderPlaceholder();
  }

  public static SpacerSpacerBuilder Spacer() {
    return SpacerSpacerBuilder.spacerSpacer();
  }

  public static VisibilityVisibilityBuilder Visibility(WidgetI child) {
    return VisibilityVisibilityBuilder.visibilityVisibility(child);
  }
  public static VisibilityMaintainBuilder Visibility_maintain(WidgetI child) {
    return VisibilityMaintainBuilder.visibilityMaintain(child);
  }

  public static RotatedBoxRotatedBoxBuilder RotatedBox(int quarterTurns) {
    return RotatedBoxRotatedBoxBuilder.rotatedBoxRotatedBox(quarterTurns);
  }

  public static BaselineBaselineBuilder Baseline(double baseline, TextBaseline baselineType) {
    return BaselineBaselineBuilder.baselineBaseline(baseline, baselineType);
  }

  public static DefaultTextStyleDefaultTextStyleBuilder DefaultTextStyle(TextStyleI style) {
    return DefaultTextStyleDefaultTextStyleBuilder.defaultTextStyleDefaultTextStyle(style);
  }
  public static DefaultTextStyleFallbackBuilder DefaultTextStyle_fallback() {
    return DefaultTextStyleFallbackBuilder.defaultTextStyleFallback();
  }

  public static DirectionalityDirectionalityBuilder Directionality(TextDirection textDirection, WidgetI child) {
    return DirectionalityDirectionalityBuilder.directionalityDirectionality(textDirection, child);
  }

  public static OverflowBoxOverflowBoxBuilder OverflowBox() {
    return OverflowBoxOverflowBoxBuilder.overflowBoxOverflowBox();
  }

  public static AbsorbPointerAbsorbPointerBuilder AbsorbPointer() {
    return AbsorbPointerAbsorbPointerBuilder.absorbPointerAbsorbPointer();
  }

  public static IgnorePointerIgnorePointerBuilder IgnorePointer() {
    return IgnorePointerIgnorePointerBuilder.ignorePointerIgnorePointer();
  }

  public static RepaintBoundaryRepaintBoundaryBuilder RepaintBoundary() {
    return RepaintBoundaryRepaintBoundaryBuilder.repaintBoundaryRepaintBoundary();
  }
  public static RepaintBoundaryWrapBuilder RepaintBoundary_wrap(WidgetI child, int childIndex) {
    return RepaintBoundaryWrapBuilder.repaintBoundaryWrap(child, childIndex);
  }

  public static FractionalTranslationFractionalTranslationBuilder FractionalTranslation(OffsetI translation) {
    return FractionalTranslationFractionalTranslationBuilder.fractionalTranslationFractionalTranslation(translation);
  }

  public static UnconstrainedBoxUnconstrainedBoxBuilder UnconstrainedBox() {
    return UnconstrainedBoxUnconstrainedBoxBuilder.unconstrainedBoxUnconstrainedBox();
  }

  public static FlutterLogoFlutterLogoBuilder FlutterLogo() {
    return FlutterLogoFlutterLogoBuilder.flutterLogoFlutterLogo();
  }

  public static PhysicalModelPhysicalModelBuilder PhysicalModel() {
    return PhysicalModelPhysicalModelBuilder.physicalModelPhysicalModel();
  }

  public static BannerBannerBuilder Banner() {
    return BannerBannerBuilder.bannerBanner();
  }

  public static AnimatedContainerAnimatedContainerBuilder AnimatedContainer() {
    return AnimatedContainerAnimatedContainerBuilder.animatedContainerAnimatedContainer();
  }

  public static AnimatedOpacityAnimatedOpacityBuilder AnimatedOpacity() {
    return AnimatedOpacityAnimatedOpacityBuilder.animatedOpacityAnimatedOpacity();
  }

  public static AnimatedPaddingAnimatedPaddingBuilder AnimatedPadding(EdgeInsetsGeometryI padding) {
    return AnimatedPaddingAnimatedPaddingBuilder.animatedPaddingAnimatedPadding(padding);
  }

  public static AnimatedAlignAnimatedAlignBuilder AnimatedAlign(AlignmentGeometryI alignment) {
    return AnimatedAlignAnimatedAlignBuilder.animatedAlignAnimatedAlign(alignment);
  }

  public static ListViewListViewBuilder ListView() {
    return ListViewListViewBuilder.listViewListView();
  }
  public static ListViewBuilderBuilder ListView_builder() {
    return ListViewBuilderBuilder.listViewBuilder();
  }
  public static ListViewSeparatedBuilder ListView_separated() {
    return ListViewSeparatedBuilder.listViewSeparated();
  }

  public static GridViewGridViewBuilder GridView() {
    return GridViewGridViewBuilder.gridViewGridView();
  }
  public static GridViewBuilderBuilder GridView_builder() {
    return GridViewBuilderBuilder.gridViewBuilder();
  }
  public static GridViewCountBuilder GridView_count() {
    return GridViewCountBuilder.gridViewCount();
  }
  public static GridViewExtentBuilder GridView_extent() {
    return GridViewExtentBuilder.gridViewExtent();
  }

  public static PageViewPageViewBuilder PageView() {
    return PageViewPageViewBuilder.pageViewPageView();
  }
  public static PageViewBuilderBuilder PageView_builder() {
    return PageViewBuilderBuilder.pageViewBuilder();
  }

  public static ListWheelScrollViewListWheelScrollViewBuilder ListWheelScrollView() {
    return ListWheelScrollViewListWheelScrollViewBuilder.listWheelScrollViewListWheelScrollView();
  }

  public static AnimatedSizeAnimatedSizeBuilder AnimatedSize() {
    return AnimatedSizeAnimatedSizeBuilder.animatedSizeAnimatedSize();
  }

  public static AnimatedScaleAnimatedScaleBuilder AnimatedScale() {
    return AnimatedScaleAnimatedScaleBuilder.animatedScaleAnimatedScale();
  }

  public static AnimatedRotationAnimatedRotationBuilder AnimatedRotation() {
    return AnimatedRotationAnimatedRotationBuilder.animatedRotationAnimatedRotation();
  }

  public static AnimatedSlideAnimatedSlideBuilder AnimatedSlide() {
    return AnimatedSlideAnimatedSlideBuilder.animatedSlideAnimatedSlide();
  }

  public static AnimatedCrossFadeAnimatedCrossFadeBuilder AnimatedCrossFade(WidgetI firstChild, WidgetI secondChild) {
    return AnimatedCrossFadeAnimatedCrossFadeBuilder.animatedCrossFadeAnimatedCrossFade(firstChild, secondChild);
  }

  public static SlideTransitionSlideTransitionBuilder SlideTransition(AnimationI position) {
    return SlideTransitionSlideTransitionBuilder.slideTransitionSlideTransition(position);
  }

  public static SizeTransitionSizeTransitionBuilder SizeTransition() {
    return SizeTransitionSizeTransitionBuilder.sizeTransitionSizeTransition();
  }

  public static IndexedStackIndexedStackBuilder IndexedStack() {
    return IndexedStackIndexedStackBuilder.indexedStackIndexedStack();
  }

  public static InteractiveViewerInteractiveViewerBuilder InteractiveViewer() {
    return InteractiveViewerInteractiveViewerBuilder.interactiveViewerInteractiveViewer();
  }

  public static <T extends NativeObj> DraggableDraggableBuilder<T> Draggable(WidgetI child, WidgetI feedback) {
    return DraggableDraggableBuilder.draggableDraggable(child, feedback);
  }

  public static <T extends NativeObj> DragTargetDragTargetBuilder<T> DragTarget(TriFunction<BuildContext, List<NativeObj>, List<NativeObj>, Widget> builder) {
    return DragTargetDragTargetBuilder.dragTargetDragTarget(builder);
  }

  public static HeroHeroBuilder Hero(NativeObj.I tag) {
    return HeroHeroBuilder.heroHero(tag);
  }

  public static AnimatedSwitcherAnimatedSwitcherBuilder AnimatedSwitcher() {
    return AnimatedSwitcherAnimatedSwitcherBuilder.animatedSwitcherAnimatedSwitcher();
  }

  public static ColorFilterModeBuilder ColorFilter_mode(ColorI color, BlendMode blendMode) {
    return ColorFilterModeBuilder.colorFilterMode(color, blendMode);
  }
  public static ColorFilterLinearToSrgbGammaBuilder ColorFilter_linearToSrgbGamma() {
    return ColorFilterLinearToSrgbGammaBuilder.colorFilterLinearToSrgbGamma();
  }
  public static ColorFilterSrgbToLinearGammaBuilder ColorFilter_srgbToLinearGamma() {
    return ColorFilterSrgbToLinearGammaBuilder.colorFilterSrgbToLinearGamma();
  }
  public static ColorFilterSaturationBuilder ColorFilter_saturation(double saturation) {
    return ColorFilterSaturationBuilder.colorFilterSaturation(saturation);
  }

  public static BackdropFilterBackdropFilterBuilder BackdropFilter() {
    return BackdropFilterBackdropFilterBuilder.backdropFilterBackdropFilter();
  }
  public static BackdropFilterGroupedBuilder BackdropFilter_grouped() {
    return BackdropFilterGroupedBuilder.backdropFilterGrouped();
  }

  public static ImageFilterBlurBuilder ImageFilter_blur() {
    return ImageFilterBlurBuilder.imageFilterBlur();
  }
  public static ImageFilterDilateBuilder ImageFilter_dilate() {
    return ImageFilterDilateBuilder.imageFilterDilate();
  }
  public static ImageFilterErodeBuilder ImageFilter_erode() {
    return ImageFilterErodeBuilder.imageFilterErode();
  }
  public static ImageFilterComposeBuilder ImageFilter_compose(ImageFilterI outer, ImageFilterI inner) {
    return ImageFilterComposeBuilder.imageFilterCompose(outer, inner);
  }

  public static ColorFilteredColorFilteredBuilder ColorFiltered(ColorFilterI colorFilter) {
    return ColorFilteredColorFilteredBuilder.colorFilteredColorFiltered(colorFilter);
  }

  public static ImageFilteredImageFilteredBuilder ImageFiltered(ImageFilterI imageFilter) {
    return ImageFilteredImageFilteredBuilder.imageFilteredImageFiltered(imageFilter);
  }

  public static HeroModeHeroModeBuilder HeroMode(WidgetI child) {
    return HeroModeHeroModeBuilder.heroModeHeroMode(child);
  }

  public static BlockSemanticsBlockSemanticsBuilder BlockSemantics() {
    return BlockSemanticsBlockSemanticsBuilder.blockSemanticsBlockSemantics();
  }

  public static MergeSemanticsMergeSemanticsBuilder MergeSemantics() {
    return MergeSemanticsMergeSemanticsBuilder.mergeSemanticsMergeSemantics();
  }

  public static ExcludeSemanticsExcludeSemanticsBuilder ExcludeSemantics() {
    return ExcludeSemanticsExcludeSemanticsBuilder.excludeSemanticsExcludeSemantics();
  }

  public static IndexedSemanticsIndexedSemanticsBuilder IndexedSemantics(int index) {
    return IndexedSemanticsIndexedSemanticsBuilder.indexedSemanticsIndexedSemantics(index);
  }

  public static AutomaticKeepAliveAutomaticKeepAliveBuilder AutomaticKeepAlive(WidgetI child) {
    return AutomaticKeepAliveAutomaticKeepAliveBuilder.automaticKeepAliveAutomaticKeepAlive(child);
  }

  public static SliverToBoxAdapterSliverToBoxAdapterBuilder SliverToBoxAdapter() {
    return SliverToBoxAdapterSliverToBoxAdapterBuilder.sliverToBoxAdapterSliverToBoxAdapter();
  }

  public static ListBodyListBodyBuilder ListBody() {
    return ListBodyListBodyBuilder.listBodyListBody();
  }

  public static TitleTitleBuilder Title() {
    return TitleTitleBuilder.titleTitle();
  }

  public static GridPaperGridPaperBuilder GridPaper() {
    return GridPaperGridPaperBuilder.gridPaperGridPaper();
  }

  public static NavigationToolbarNavigationToolbarBuilder NavigationToolbar() {
    return NavigationToolbarNavigationToolbarBuilder.navigationToolbarNavigationToolbar();
  }

  public static CheckedModeBannerCheckedModeBannerBuilder CheckedModeBanner(WidgetI child) {
    return CheckedModeBannerCheckedModeBannerBuilder.checkedModeBannerCheckedModeBanner(child);
  }

  public static IgnoreBaselineIgnoreBaselineBuilder IgnoreBaseline() {
    return IgnoreBaselineIgnoreBaselineBuilder.ignoreBaselineIgnoreBaseline();
  }

  public static TickerModeTickerModeBuilder TickerMode(boolean enabled, WidgetI child) {
    return TickerModeTickerModeBuilder.tickerModeTickerMode(enabled, child);
  }

  public static TapRegionSurfaceTapRegionSurfaceBuilder TapRegionSurface(WidgetI child) {
    return TapRegionSurfaceTapRegionSurfaceBuilder.tapRegionSurfaceTapRegionSurface(child);
  }

  public static LookupBoundaryLookupBoundaryBuilder LookupBoundary(WidgetI child) {
    return LookupBoundaryLookupBoundaryBuilder.lookupBoundaryLookupBoundary(child);
  }

  public static SemanticsDebuggerSemanticsDebuggerBuilder SemanticsDebugger(WidgetI child) {
    return SemanticsDebuggerSemanticsDebuggerBuilder.semanticsDebuggerSemanticsDebugger(child);
  }

  public static ExcludeFocusExcludeFocusBuilder ExcludeFocus() {
    return ExcludeFocusExcludeFocusBuilder.excludeFocusExcludeFocus();
  }

  public static ExcludeFocusTraversalExcludeFocusTraversalBuilder ExcludeFocusTraversal() {
    return ExcludeFocusTraversalExcludeFocusTraversalBuilder.excludeFocusTraversalExcludeFocusTraversal();
  }

  public static AutofillGroupAutofillGroupBuilder AutofillGroup(WidgetI child) {
    return AutofillGroupAutofillGroupBuilder.autofillGroupAutofillGroup(child);
  }

  public static PositionedDirectionalPositionedDirectionalBuilder PositionedDirectional() {
    return PositionedDirectionalPositionedDirectionalBuilder.positionedDirectionalPositionedDirectional();
  }

  public static VerticalDividerVerticalDividerBuilder VerticalDivider() {
    return VerticalDividerVerticalDividerBuilder.verticalDividerVerticalDivider();
  }

  public static ExpandIconExpandIconBuilder ExpandIcon() {
    return ExpandIconExpandIconBuilder.expandIconExpandIcon();
  }

  public static SliverPaddingSliverPaddingBuilder SliverPadding(EdgeInsetsGeometryI padding) {
    return SliverPaddingSliverPaddingBuilder.sliverPaddingSliverPadding(padding);
  }

  public static SliverOpacitySliverOpacityBuilder SliverOpacity(double opacity) {
    return SliverOpacitySliverOpacityBuilder.sliverOpacitySliverOpacity(opacity);
  }

  public static SliverIgnorePointerSliverIgnorePointerBuilder SliverIgnorePointer() {
    return SliverIgnorePointerSliverIgnorePointerBuilder.sliverIgnorePointerSliverIgnorePointer();
  }

  public static SliverOffstageSliverOffstageBuilder SliverOffstage() {
    return SliverOffstageSliverOffstageBuilder.sliverOffstageSliverOffstage();
  }

  public static SliverSafeAreaSliverSafeAreaBuilder SliverSafeArea() {
    return SliverSafeAreaSliverSafeAreaBuilder.sliverSafeAreaSliverSafeArea();
  }

  public static SliverVisibilitySliverVisibilityBuilder SliverVisibility(WidgetI sliver) {
    return SliverVisibilitySliverVisibilityBuilder.sliverVisibilitySliverVisibility(sliver);
  }
  public static SliverVisibilityMaintainBuilder SliverVisibility_maintain(WidgetI sliver) {
    return SliverVisibilityMaintainBuilder.sliverVisibilityMaintain(sliver);
  }

  public static SliverMainAxisGroupSliverMainAxisGroupBuilder SliverMainAxisGroup(List<WidgetI> slivers) {
    return SliverMainAxisGroupSliverMainAxisGroupBuilder.sliverMainAxisGroupSliverMainAxisGroup(slivers);
  }

  public static SliverCrossAxisGroupSliverCrossAxisGroupBuilder SliverCrossAxisGroup(List<WidgetI> slivers) {
    return SliverCrossAxisGroupSliverCrossAxisGroupBuilder.sliverCrossAxisGroupSliverCrossAxisGroup(slivers);
  }

  public static SliverFillRemainingSliverFillRemainingBuilder SliverFillRemaining() {
    return SliverFillRemainingSliverFillRemainingBuilder.sliverFillRemainingSliverFillRemaining();
  }

  public static SliverEnsureSemanticsSliverEnsureSemanticsBuilder SliverEnsureSemantics(WidgetI sliver) {
    return SliverEnsureSemanticsSliverEnsureSemanticsBuilder.sliverEnsureSemanticsSliverEnsureSemantics(sliver);
  }

  public static SliverConstrainedCrossAxisSliverConstrainedCrossAxisBuilder SliverConstrainedCrossAxis(double maxExtent, WidgetI sliver) {
    return SliverConstrainedCrossAxisSliverConstrainedCrossAxisBuilder.sliverConstrainedCrossAxisSliverConstrainedCrossAxis(maxExtent, sliver);
  }

  public static CustomScrollViewCustomScrollViewBuilder CustomScrollView() {
    return CustomScrollViewCustomScrollViewBuilder.customScrollViewCustomScrollView();
  }

  public static DrawerHeaderDrawerHeaderBuilder DrawerHeader() {
    return DrawerHeaderDrawerHeaderBuilder.drawerHeaderDrawerHeader();
  }

  public static SelectionAreaSelectionAreaBuilder SelectionArea(WidgetI child) {
    return SelectionAreaSelectionAreaBuilder.selectionAreaSelectionArea(child);
  }

  public static SizeChangedLayoutNotifierSizeChangedLayoutNotifierBuilder SizeChangedLayoutNotifier() {
    return SizeChangedLayoutNotifierSizeChangedLayoutNotifierBuilder.sizeChangedLayoutNotifierSizeChangedLayoutNotifier();
  }

  public static DraggableScrollableActuatorDraggableScrollableActuatorBuilder DraggableScrollableActuator(WidgetI child) {
    return DraggableScrollableActuatorDraggableScrollableActuatorBuilder.draggableScrollableActuatorDraggableScrollableActuator(child);
  }

  public static ScrollNotificationObserverScrollNotificationObserverBuilder ScrollNotificationObserver(WidgetI child) {
    return ScrollNotificationObserverScrollNotificationObserverBuilder.scrollNotificationObserverScrollNotificationObserver(child);
  }

  public static ModalBarrierModalBarrierBuilder ModalBarrier() {
    return ModalBarrierModalBarrierBuilder.modalBarrierModalBarrier();
  }

  public static ListenerListenerBuilder Listener() {
    return ListenerListenerBuilder.listenerListener();
  }

  public static OverflowBarOverflowBarBuilder OverflowBar() {
    return OverflowBarOverflowBarBuilder.overflowBarOverflowBar();
  }

  public static DefaultSelectionStyleDefaultSelectionStyleBuilder DefaultSelectionStyle() {
    return DefaultSelectionStyleDefaultSelectionStyleBuilder.defaultSelectionStyleDefaultSelectionStyle();
  }
  public static DefaultSelectionStyleFallbackBuilder DefaultSelectionStyle_fallback() {
    return DefaultSelectionStyleFallbackBuilder.defaultSelectionStyleFallback();
  }

  public static InkInkBuilder Ink() {
    return InkInkBuilder.inkInk();
  }

  public static BottomAppBarBottomAppBarBuilder BottomAppBar() {
    return BottomAppBarBottomAppBarBuilder.bottomAppBarBottomAppBar();
  }

  public static ChoiceChipChoiceChipBuilder ChoiceChip() {
    return ChoiceChipChoiceChipBuilder.choiceChipChoiceChip();
  }
  public static ChoiceChipElevatedBuilder ChoiceChip_elevated() {
    return ChoiceChipElevatedBuilder.choiceChipElevated();
  }

  public static VisualDensityVisualDensityBuilder VisualDensity() {
    return VisualDensityVisualDensityBuilder.visualDensityVisualDensity();
  }

  public static IconThemeDataIconThemeDataBuilder IconThemeData() {
    return IconThemeDataIconThemeDataBuilder.iconThemeDataIconThemeData();
  }
  public static IconThemeDataFallbackBuilder IconThemeData_fallback() {
    return IconThemeDataFallbackBuilder.iconThemeDataFallback();
  }

  public static FilterChipFilterChipBuilder FilterChip() {
    return FilterChipFilterChipBuilder.filterChipFilterChip();
  }
  public static FilterChipElevatedBuilder FilterChip_elevated() {
    return FilterChipElevatedBuilder.filterChipElevated();
  }

  public static ActionChipActionChipBuilder ActionChip() {
    return ActionChipActionChipBuilder.actionChipActionChip();
  }
  public static ActionChipElevatedBuilder ActionChip_elevated() {
    return ActionChipElevatedBuilder.actionChipElevated();
  }

  public static SimpleDialogSimpleDialogBuilder SimpleDialog() {
    return SimpleDialogSimpleDialogBuilder.simpleDialogSimpleDialog();
  }

  public static SimpleDialogOptionSimpleDialogOptionBuilder SimpleDialogOption() {
    return SimpleDialogOptionSimpleDialogOptionBuilder.simpleDialogOptionSimpleDialogOption();
  }

  public static CircleBorderCircleBorderBuilder CircleBorder() {
    return CircleBorderCircleBorderBuilder.circleBorderCircleBorder();
  }

  public static StadiumBorderStadiumBorderBuilder StadiumBorder() {
    return StadiumBorderStadiumBorderBuilder.stadiumBorderStadiumBorder();
  }

  public static BeveledRectangleBorderBeveledRectangleBorderBuilder BeveledRectangleBorder() {
    return BeveledRectangleBorderBeveledRectangleBorderBuilder.beveledRectangleBorderBeveledRectangleBorder();
  }

  public static ContinuousRectangleBorderContinuousRectangleBorderBuilder ContinuousRectangleBorder() {
    return ContinuousRectangleBorderContinuousRectangleBorderBuilder.continuousRectangleBorderContinuousRectangleBorder();
  }

  public static LinearBorderLinearBorderBuilder LinearBorder() {
    return LinearBorderLinearBorderBuilder.linearBorderLinearBorder();
  }
  public static LinearBorderStartBuilder LinearBorder_start() {
    return LinearBorderStartBuilder.linearBorderStart();
  }
  public static LinearBorderEndBuilder LinearBorder_end() {
    return LinearBorderEndBuilder.linearBorderEnd();
  }
  public static LinearBorderTopBuilder LinearBorder_top() {
    return LinearBorderTopBuilder.linearBorderTop();
  }
  public static LinearBorderBottomBuilder LinearBorder_bottom() {
    return LinearBorderBottomBuilder.linearBorderBottom();
  }

  public static StarBorderStarBorderBuilder StarBorder() {
    return StarBorderStarBorderBuilder.starBorderStarBorder();
  }
  public static StarBorderPolygonBuilder StarBorder_polygon() {
    return StarBorderPolygonBuilder.starBorderPolygon();
  }

  public static MaterialBannerMaterialBannerBuilder MaterialBanner(WidgetI content) {
    return MaterialBannerMaterialBannerBuilder.materialBannerMaterialBanner(content);
  }

  public static TabPageSelectorIndicatorTabPageSelectorIndicatorBuilder TabPageSelectorIndicator(ColorI backgroundColor, ColorI borderColor, double size) {
    return TabPageSelectorIndicatorTabPageSelectorIndicatorBuilder.tabPageSelectorIndicatorTabPageSelectorIndicator(backgroundColor, borderColor, size);
  }

  public static ReorderableDragStartListenerReorderableDragStartListenerBuilder ReorderableDragStartListener(WidgetI child, int index) {
    return ReorderableDragStartListenerReorderableDragStartListenerBuilder.reorderableDragStartListenerReorderableDragStartListener(child, index);
  }

  public static ReorderableDelayedDragStartListenerReorderableDelayedDragStartListenerBuilder ReorderableDelayedDragStartListener(WidgetI child, int index) {
    return ReorderableDelayedDragStartListenerReorderableDelayedDragStartListenerBuilder.reorderableDelayedDragStartListenerReorderableDelayedDragStartListener(child, index);
  }

  public static AboutListTileAboutListTileBuilder AboutListTile() {
    return AboutListTileAboutListTileBuilder.aboutListTileAboutListTile();
  }

  public static DialogDialogBuilder Dialog() {
    return DialogDialogBuilder.dialogDialog();
  }
  public static DialogFullscreenBuilder Dialog_fullscreen() {
    return DialogFullscreenBuilder.dialogFullscreen();
  }

  public static GridTileGridTileBuilder GridTile() {
    return GridTileGridTileBuilder.gridTileGridTile();
  }

  public static GridTileBarGridTileBarBuilder GridTileBar() {
    return GridTileBarGridTileBarBuilder.gridTileBarGridTileBar();
  }

  public static RefreshProgressIndicatorRefreshProgressIndicatorBuilder RefreshProgressIndicator() {
    return RefreshProgressIndicatorRefreshProgressIndicatorBuilder.refreshProgressIndicatorRefreshProgressIndicator();
  }

  public static CircularProgressIndicatorCircularProgressIndicatorBuilder CircularProgressIndicator() {
    return CircularProgressIndicatorCircularProgressIndicatorBuilder.circularProgressIndicatorCircularProgressIndicator();
  }
  public static CircularProgressIndicatorAdaptiveBuilder CircularProgressIndicator_adaptive() {
    return CircularProgressIndicatorAdaptiveBuilder.circularProgressIndicatorAdaptive();
  }

  public static InputDecoratorInputDecoratorBuilder InputDecorator(InputDecorationI decoration) {
    return InputDecoratorInputDecoratorBuilder.inputDecoratorInputDecorator(decoration);
  }

  public static InputDecorationInputDecorationBuilder InputDecoration() {
    return InputDecorationInputDecorationBuilder.inputDecorationInputDecoration();
  }
  public static InputDecorationCollapsedBuilder InputDecoration_collapsed() {
    return InputDecorationCollapsedBuilder.inputDecorationCollapsed();
  }

  public static UserAccountsDrawerHeaderUserAccountsDrawerHeaderBuilder UserAccountsDrawerHeader() {
    return UserAccountsDrawerHeaderUserAccountsDrawerHeaderBuilder.userAccountsDrawerHeaderUserAccountsDrawerHeader();
  }

  public static InputChipInputChipBuilder InputChip() {
    return InputChipInputChipBuilder.inputChipInputChip();
  }

  public static AlignTransitionAlignTransitionBuilder AlignTransition(AnimationI alignment, WidgetI child) {
    return AlignTransitionAlignTransitionBuilder.alignTransitionAlignTransition(alignment, child);
  }

  public static AnimatedDefaultTextStyleAnimatedDefaultTextStyleBuilder AnimatedDefaultTextStyle(WidgetI child, TextStyleI style) {
    return AnimatedDefaultTextStyleAnimatedDefaultTextStyleBuilder.animatedDefaultTextStyleAnimatedDefaultTextStyle(child, style);
  }

  public static AnimatedFractionallySizedBoxAnimatedFractionallySizedBoxBuilder AnimatedFractionallySizedBox() {
    return AnimatedFractionallySizedBoxAnimatedFractionallySizedBoxBuilder.animatedFractionallySizedBoxAnimatedFractionallySizedBox();
  }

  public static AnimatedPositionedAnimatedPositionedBuilder AnimatedPositioned(WidgetI child) {
    return AnimatedPositionedAnimatedPositionedBuilder.animatedPositionedAnimatedPositioned(child);
  }

  public static AnimatedPositionedDirectionalAnimatedPositionedDirectionalBuilder AnimatedPositionedDirectional(WidgetI child) {
    return AnimatedPositionedDirectionalAnimatedPositionedDirectionalBuilder.animatedPositionedDirectionalAnimatedPositionedDirectional(child);
  }

  public static DisplayFeatureSubScreenDisplayFeatureSubScreenBuilder DisplayFeatureSubScreen() {
    return DisplayFeatureSubScreenDisplayFeatureSubScreenBuilder.displayFeatureSubScreenDisplayFeatureSubScreen();
  }

  public static ErrorWidgetErrorWidgetBuilder ErrorWidget(NativeObj.I exception) {
    return ErrorWidgetErrorWidgetBuilder.errorWidgetErrorWidget(exception);
  }
  public static ErrorWidgetWithDetailsBuilder ErrorWidget_withDetails() {
    return ErrorWidgetWithDetailsBuilder.errorWidgetWithDetails();
  }

  public static RestorationScopeRestorationScopeBuilder RestorationScope() {
    return RestorationScopeRestorationScopeBuilder.restorationScopeRestorationScope();
  }

  public static RootRestorationScopeRootRestorationScopeBuilder RootRestorationScope() {
    return RootRestorationScopeRootRestorationScopeBuilder.rootRestorationScopeRootRestorationScope();
  }

  public static StretchingOverscrollIndicatorStretchingOverscrollIndicatorBuilder StretchingOverscrollIndicator(AxisDirection axisDirection) {
    return StretchingOverscrollIndicatorStretchingOverscrollIndicatorBuilder.stretchingOverscrollIndicatorStretchingOverscrollIndicator(axisDirection);
  }

  public static TapRegionTapRegionBuilder TapRegion() {
    return TapRegionTapRegionBuilder.tapRegionTapRegion();
  }

  public static TextFieldTapRegionTextFieldTapRegionBuilder TextFieldTapRegion() {
    return TextFieldTapRegionTextFieldTapRegionBuilder.textFieldTapRegionTextFieldTapRegion();
  }

  public static ColorSchemeColorSchemeBuilder ColorScheme(Brightness brightness, ColorI primary, ColorI onPrimary) {
    return ColorSchemeColorSchemeBuilder.colorSchemeColorScheme(brightness, primary, onPrimary);
  }
  public static ColorSchemeFromSeedBuilder ColorScheme_fromSeed(ColorI seedColor) {
    return ColorSchemeFromSeedBuilder.colorSchemeFromSeed(seedColor);
  }
  public static ColorSchemeLightBuilder ColorScheme_light() {
    return ColorSchemeLightBuilder.colorSchemeLight();
  }
  public static ColorSchemeDarkBuilder ColorScheme_dark() {
    return ColorSchemeDarkBuilder.colorSchemeDark();
  }
  public static ColorSchemeHighContrastLightBuilder ColorScheme_highContrastLight() {
    return ColorSchemeHighContrastLightBuilder.colorSchemeHighContrastLight();
  }
  public static ColorSchemeHighContrastDarkBuilder ColorScheme_highContrastDark() {
    return ColorSchemeHighContrastDarkBuilder.colorSchemeHighContrastDark();
  }
  public static ColorSchemeFromSwatchBuilder ColorScheme_fromSwatch() {
    return ColorSchemeFromSwatchBuilder.colorSchemeFromSwatch();
  }

  public static MaterialColorMaterialColorBuilder MaterialColor(int primary, Map<Integer, Color> swatch) {
    return MaterialColorMaterialColorBuilder.materialColorMaterialColor(primary, swatch);
  }

  public static TextThemeTextThemeBuilder TextTheme() {
    return TextThemeTextThemeBuilder.textThemeTextTheme();
  }

  public static ThemeDataThemeDataBuilder ThemeData() {
    return ThemeDataThemeDataBuilder.themeDataThemeData();
  }
  public static ThemeDataFromBuilder ThemeData_from(ColorSchemeI colorScheme) {
    return ThemeDataFromBuilder.themeDataFrom(colorScheme);
  }
  public static ThemeDataLightBuilder ThemeData_light() {
    return ThemeDataLightBuilder.themeDataLight();
  }
  public static ThemeDataDarkBuilder ThemeData_dark() {
    return ThemeDataDarkBuilder.themeDataDark();
  }
  public static ThemeDataFallbackBuilder ThemeData_fallback() {
    return ThemeDataFallbackBuilder.themeDataFallback();
  }

  public static NoDefaultCupertinoThemeDataNoDefaultCupertinoThemeDataBuilder NoDefaultCupertinoThemeData() {
    return NoDefaultCupertinoThemeDataNoDefaultCupertinoThemeDataBuilder.noDefaultCupertinoThemeDataNoDefaultCupertinoThemeData();
  }

  public static ActionIconThemeDataActionIconThemeDataBuilder ActionIconThemeData() {
    return ActionIconThemeDataActionIconThemeDataBuilder.actionIconThemeDataActionIconThemeData();
  }

  public static BadgeThemeDataBadgeThemeDataBuilder BadgeThemeData() {
    return BadgeThemeDataBadgeThemeDataBuilder.badgeThemeDataBadgeThemeData();
  }

  public static MaterialBannerThemeDataMaterialBannerThemeDataBuilder MaterialBannerThemeData() {
    return MaterialBannerThemeDataMaterialBannerThemeDataBuilder.materialBannerThemeDataMaterialBannerThemeData();
  }

  public static BottomAppBarThemeDataBottomAppBarThemeDataBuilder BottomAppBarThemeData() {
    return BottomAppBarThemeDataBottomAppBarThemeDataBuilder.bottomAppBarThemeDataBottomAppBarThemeData();
  }

  public static BottomNavigationBarThemeDataBottomNavigationBarThemeDataBuilder BottomNavigationBarThemeData() {
    return BottomNavigationBarThemeDataBottomNavigationBarThemeDataBuilder.bottomNavigationBarThemeDataBottomNavigationBarThemeData();
  }

  public static BottomSheetThemeDataBottomSheetThemeDataBuilder BottomSheetThemeData() {
    return BottomSheetThemeDataBottomSheetThemeDataBuilder.bottomSheetThemeDataBottomSheetThemeData();
  }

  public static ButtonThemeDataButtonThemeDataBuilder ButtonThemeData() {
    return ButtonThemeDataButtonThemeDataBuilder.buttonThemeDataButtonThemeData();
  }

  public static CardThemeDataCardThemeDataBuilder CardThemeData() {
    return CardThemeDataCardThemeDataBuilder.cardThemeDataCardThemeData();
  }

  public static CarouselViewThemeDataCarouselViewThemeDataBuilder CarouselViewThemeData() {
    return CarouselViewThemeDataCarouselViewThemeDataBuilder.carouselViewThemeDataCarouselViewThemeData();
  }

  public static CheckboxThemeDataCheckboxThemeDataBuilder CheckboxThemeData() {
    return CheckboxThemeDataCheckboxThemeDataBuilder.checkboxThemeDataCheckboxThemeData();
  }

  public static ChipThemeDataChipThemeDataBuilder ChipThemeData() {
    return ChipThemeDataChipThemeDataBuilder.chipThemeDataChipThemeData();
  }
  public static ChipThemeDataFromDefaultsBuilder ChipThemeData_fromDefaults() {
    return ChipThemeDataFromDefaultsBuilder.chipThemeDataFromDefaults();
  }

  public static DataTableThemeDataDataTableThemeDataBuilder DataTableThemeData() {
    return DataTableThemeDataDataTableThemeDataBuilder.dataTableThemeDataDataTableThemeData();
  }

  public static DatePickerThemeDataDatePickerThemeDataBuilder DatePickerThemeData() {
    return DatePickerThemeDataDatePickerThemeDataBuilder.datePickerThemeDataDatePickerThemeData();
  }

  public static DialogThemeDataDialogThemeDataBuilder DialogThemeData() {
    return DialogThemeDataDialogThemeDataBuilder.dialogThemeDataDialogThemeData();
  }

  public static DividerThemeDataDividerThemeDataBuilder DividerThemeData() {
    return DividerThemeDataDividerThemeDataBuilder.dividerThemeDataDividerThemeData();
  }

  public static DrawerThemeDataDrawerThemeDataBuilder DrawerThemeData() {
    return DrawerThemeDataDrawerThemeDataBuilder.drawerThemeDataDrawerThemeData();
  }

  public static DropdownMenuThemeDataDropdownMenuThemeDataBuilder DropdownMenuThemeData() {
    return DropdownMenuThemeDataDropdownMenuThemeDataBuilder.dropdownMenuThemeDataDropdownMenuThemeData();
  }

  public static ElevatedButtonThemeDataElevatedButtonThemeDataBuilder ElevatedButtonThemeData() {
    return ElevatedButtonThemeDataElevatedButtonThemeDataBuilder.elevatedButtonThemeDataElevatedButtonThemeData();
  }

  public static ExpansionTileThemeDataExpansionTileThemeDataBuilder ExpansionTileThemeData() {
    return ExpansionTileThemeDataExpansionTileThemeDataBuilder.expansionTileThemeDataExpansionTileThemeData();
  }

  public static FilledButtonThemeDataFilledButtonThemeDataBuilder FilledButtonThemeData() {
    return FilledButtonThemeDataFilledButtonThemeDataBuilder.filledButtonThemeDataFilledButtonThemeData();
  }

  public static FloatingActionButtonThemeDataFloatingActionButtonThemeDataBuilder FloatingActionButtonThemeData() {
    return FloatingActionButtonThemeDataFloatingActionButtonThemeDataBuilder.floatingActionButtonThemeDataFloatingActionButtonThemeData();
  }

  public static IconButtonThemeDataIconButtonThemeDataBuilder IconButtonThemeData() {
    return IconButtonThemeDataIconButtonThemeDataBuilder.iconButtonThemeDataIconButtonThemeData();
  }

  public static MenuBarThemeDataMenuBarThemeDataBuilder MenuBarThemeData() {
    return MenuBarThemeDataMenuBarThemeDataBuilder.menuBarThemeDataMenuBarThemeData();
  }

  public static MenuButtonThemeDataMenuButtonThemeDataBuilder MenuButtonThemeData() {
    return MenuButtonThemeDataMenuButtonThemeDataBuilder.menuButtonThemeDataMenuButtonThemeData();
  }

  public static MenuThemeDataMenuThemeDataBuilder MenuThemeData() {
    return MenuThemeDataMenuThemeDataBuilder.menuThemeDataMenuThemeData();
  }

  public static NavigationBarThemeDataNavigationBarThemeDataBuilder NavigationBarThemeData() {
    return NavigationBarThemeDataNavigationBarThemeDataBuilder.navigationBarThemeDataNavigationBarThemeData();
  }

  public static NavigationDrawerThemeDataNavigationDrawerThemeDataBuilder NavigationDrawerThemeData() {
    return NavigationDrawerThemeDataNavigationDrawerThemeDataBuilder.navigationDrawerThemeDataNavigationDrawerThemeData();
  }

  public static NavigationRailThemeDataNavigationRailThemeDataBuilder NavigationRailThemeData() {
    return NavigationRailThemeDataNavigationRailThemeDataBuilder.navigationRailThemeDataNavigationRailThemeData();
  }

  public static OutlinedButtonThemeDataOutlinedButtonThemeDataBuilder OutlinedButtonThemeData() {
    return OutlinedButtonThemeDataOutlinedButtonThemeDataBuilder.outlinedButtonThemeDataOutlinedButtonThemeData();
  }

  public static PopupMenuThemeDataPopupMenuThemeDataBuilder PopupMenuThemeData() {
    return PopupMenuThemeDataPopupMenuThemeDataBuilder.popupMenuThemeDataPopupMenuThemeData();
  }

  public static ProgressIndicatorThemeDataProgressIndicatorThemeDataBuilder ProgressIndicatorThemeData() {
    return ProgressIndicatorThemeDataProgressIndicatorThemeDataBuilder.progressIndicatorThemeDataProgressIndicatorThemeData();
  }

  public static RadioThemeDataRadioThemeDataBuilder RadioThemeData() {
    return RadioThemeDataRadioThemeDataBuilder.radioThemeDataRadioThemeData();
  }

  public static SearchBarThemeDataSearchBarThemeDataBuilder SearchBarThemeData() {
    return SearchBarThemeDataSearchBarThemeDataBuilder.searchBarThemeDataSearchBarThemeData();
  }

  public static SearchViewThemeDataSearchViewThemeDataBuilder SearchViewThemeData() {
    return SearchViewThemeDataSearchViewThemeDataBuilder.searchViewThemeDataSearchViewThemeData();
  }

  public static SegmentedButtonThemeDataSegmentedButtonThemeDataBuilder SegmentedButtonThemeData() {
    return SegmentedButtonThemeDataSegmentedButtonThemeDataBuilder.segmentedButtonThemeDataSegmentedButtonThemeData();
  }

  public static SliderThemeDataSliderThemeDataBuilder SliderThemeData() {
    return SliderThemeDataSliderThemeDataBuilder.sliderThemeDataSliderThemeData();
  }
  public static SliderThemeDataFromPrimaryColorsBuilder SliderThemeData_fromPrimaryColors(ColorI primaryColor, ColorI primaryColorDark, ColorI primaryColorLight, TextStyleI valueIndicatorTextStyle) {
    return SliderThemeDataFromPrimaryColorsBuilder.sliderThemeDataFromPrimaryColors(primaryColor, primaryColorDark, primaryColorLight, valueIndicatorTextStyle);
  }

  public static SnackBarThemeDataSnackBarThemeDataBuilder SnackBarThemeData() {
    return SnackBarThemeDataSnackBarThemeDataBuilder.snackBarThemeDataSnackBarThemeData();
  }

  public static SwitchThemeDataSwitchThemeDataBuilder SwitchThemeData() {
    return SwitchThemeDataSwitchThemeDataBuilder.switchThemeDataSwitchThemeData();
  }

  public static TabBarThemeDataTabBarThemeDataBuilder TabBarThemeData() {
    return TabBarThemeDataTabBarThemeDataBuilder.tabBarThemeDataTabBarThemeData();
  }

  public static TextButtonThemeDataTextButtonThemeDataBuilder TextButtonThemeData() {
    return TextButtonThemeDataTextButtonThemeDataBuilder.textButtonThemeDataTextButtonThemeData();
  }

  public static TextSelectionThemeDataTextSelectionThemeDataBuilder TextSelectionThemeData() {
    return TextSelectionThemeDataTextSelectionThemeDataBuilder.textSelectionThemeDataTextSelectionThemeData();
  }

  public static TimePickerThemeDataTimePickerThemeDataBuilder TimePickerThemeData() {
    return TimePickerThemeDataTimePickerThemeDataBuilder.timePickerThemeDataTimePickerThemeData();
  }

  public static ToggleButtonsThemeDataToggleButtonsThemeDataBuilder ToggleButtonsThemeData() {
    return ToggleButtonsThemeDataToggleButtonsThemeDataBuilder.toggleButtonsThemeDataToggleButtonsThemeData();
  }

  public static TooltipThemeDataTooltipThemeDataBuilder TooltipThemeData() {
    return TooltipThemeDataTooltipThemeDataBuilder.tooltipThemeDataTooltipThemeData();
  }

  public static ButtonBarThemeDataButtonBarThemeDataBuilder ButtonBarThemeData() {
    return ButtonBarThemeDataButtonBarThemeDataBuilder.buttonBarThemeDataButtonBarThemeData();
  }

  public static AppBarThemeDataAppBarThemeDataBuilder AppBarThemeData() {
    return AppBarThemeDataAppBarThemeDataBuilder.appBarThemeDataAppBarThemeData();
  }

  public static CupertinoTextThemeDataCupertinoTextThemeDataBuilder CupertinoTextThemeData() {
    return CupertinoTextThemeDataCupertinoTextThemeDataBuilder.cupertinoTextThemeDataCupertinoTextThemeData();
  }

  public static MaterialAccentColorMaterialAccentColorBuilder MaterialAccentColor(int primary, Map<Integer, Color> swatch) {
    return MaterialAccentColorMaterialAccentColorBuilder.materialAccentColorMaterialAccentColor(primary, swatch);
  }

  public static MaterialMaterialBuilder Material() {
    return MaterialMaterialBuilder.materialMaterial();
  }

  public static IconButtonIconButtonBuilder IconButton() {
    return IconButtonIconButtonBuilder.iconButtonIconButton();
  }
  public static IconButtonFilledBuilder IconButton_filled() {
    return IconButtonFilledBuilder.iconButtonFilled();
  }
  public static IconButtonFilledTonalBuilder IconButton_filledTonal() {
    return IconButtonFilledTonalBuilder.iconButtonFilledTonal();
  }
  public static IconButtonOutlinedBuilder IconButton_outlined() {
    return IconButtonOutlinedBuilder.iconButtonOutlined();
  }

  public static AppBarAppBarBuilder AppBar() {
    return AppBarAppBarBuilder.appBarAppBar();
  }

  public static ScaffoldScaffoldBuilder Scaffold() {
    return ScaffoldScaffoldBuilder.scaffoldScaffold();
  }

  public static MaterialAppMaterialAppBuilder MaterialApp() {
    return MaterialAppMaterialAppBuilder.materialAppMaterialApp();
  }
  public static MaterialAppRouterBuilder MaterialApp_router() {
    return MaterialAppRouterBuilder.materialAppRouter();
  }

  public static FloatingActionButtonFloatingActionButtonBuilder FloatingActionButton() {
    return FloatingActionButtonFloatingActionButtonBuilder.floatingActionButtonFloatingActionButton();
  }
  public static FloatingActionButtonSmallBuilder FloatingActionButton_small() {
    return FloatingActionButtonSmallBuilder.floatingActionButtonSmall();
  }
  public static FloatingActionButtonLargeBuilder FloatingActionButton_large() {
    return FloatingActionButtonLargeBuilder.floatingActionButtonLarge();
  }
  public static FloatingActionButtonExtendedBuilder FloatingActionButton_extended() {
    return FloatingActionButtonExtendedBuilder.floatingActionButtonExtended();
  }

  public static ThemeThemeBuilder Theme(ThemeDataI data, WidgetI child) {
    return ThemeThemeBuilder.themeTheme(data, child);
  }

  public static ElevatedButtonElevatedButtonBuilder ElevatedButton() {
    return ElevatedButtonElevatedButtonBuilder.elevatedButtonElevatedButton();
  }
  public static ElevatedButtonIconBuilder ElevatedButton_icon() {
    return ElevatedButtonIconBuilder.elevatedButtonIcon();
  }

  public static OutlinedButtonOutlinedButtonBuilder OutlinedButton() {
    return OutlinedButtonOutlinedButtonBuilder.outlinedButtonOutlinedButton();
  }
  public static OutlinedButtonIconBuilder OutlinedButton_icon() {
    return OutlinedButtonIconBuilder.outlinedButtonIcon();
  }

  public static TextButtonTextButtonBuilder TextButton() {
    return TextButtonTextButtonBuilder.textButtonTextButton();
  }
  public static TextButtonIconBuilder TextButton_icon() {
    return TextButtonIconBuilder.textButtonIcon();
  }

  public static NavigatorStateNavigatorStateBuilder NavigatorState() {
    return NavigatorStateNavigatorStateBuilder.navigatorStateNavigatorState();
  }

  public static NavigatorNavigatorBuilder Navigator() {
    return NavigatorNavigatorBuilder.navigatorNavigator();
  }

  public static AlertDialogAlertDialogBuilder AlertDialog() {
    return AlertDialogAlertDialogBuilder.alertDialogAlertDialog();
  }
  public static AlertDialogAdaptiveBuilder AlertDialog_adaptive() {
    return AlertDialogAdaptiveBuilder.alertDialogAdaptive();
  }

  public static TextFieldTextFieldBuilder TextField() {
    return TextFieldTextFieldBuilder.textFieldTextField();
  }

  public static DividerDividerBuilder Divider() {
    return DividerDividerBuilder.dividerDivider();
  }

  public static FilledButtonFilledButtonBuilder FilledButton() {
    return FilledButtonFilledButtonBuilder.filledButtonFilledButton();
  }
  public static FilledButtonIconBuilder FilledButton_icon() {
    return FilledButtonIconBuilder.filledButtonIcon();
  }
  public static FilledButtonTonalBuilder FilledButton_tonal() {
    return FilledButtonTonalBuilder.filledButtonTonal();
  }
  public static FilledButtonTonalIconBuilder FilledButton_tonalIcon() {
    return FilledButtonTonalIconBuilder.filledButtonTonalIcon();
  }

  public static OutlineInputBorderOutlineInputBorderBuilder OutlineInputBorder() {
    return OutlineInputBorderOutlineInputBorderBuilder.outlineInputBorderOutlineInputBorder();
  }

  public static SnackBarActionSnackBarActionBuilder SnackBarAction() {
    return SnackBarActionSnackBarActionBuilder.snackBarActionSnackBarAction();
  }

  public static SnackBarSnackBarBuilder SnackBar(WidgetI content) {
    return SnackBarSnackBarBuilder.snackBarSnackBar(content);
  }

  public static ScaffoldMessengerScaffoldMessengerBuilder ScaffoldMessenger(WidgetI child) {
    return ScaffoldMessengerScaffoldMessengerBuilder.scaffoldMessengerScaffoldMessenger(child);
  }

  public static CardCardBuilder Card() {
    return CardCardBuilder.cardCard();
  }
  public static CardFilledBuilder Card_filled() {
    return CardFilledBuilder.cardFilled();
  }
  public static CardOutlinedBuilder Card_outlined() {
    return CardOutlinedBuilder.cardOutlined();
  }

  public static ChipChipBuilder Chip() {
    return ChipChipBuilder.chipChip();
  }

  public static GestureDetectorGestureDetectorBuilder GestureDetector() {
    return GestureDetectorGestureDetectorBuilder.gestureDetectorGestureDetector();
  }

  public static ListTileListTileBuilder ListTile() {
    return ListTileListTileBuilder.listTileListTile();
  }

  public static WrapWrapBuilder Wrap() {
    return WrapWrapBuilder.wrapWrap();
  }

  public static SingleChildScrollViewSingleChildScrollViewBuilder SingleChildScrollView() {
    return SingleChildScrollViewSingleChildScrollViewBuilder.singleChildScrollViewSingleChildScrollView();
  }

  public static LinearProgressIndicatorLinearProgressIndicatorBuilder LinearProgressIndicator() {
    return LinearProgressIndicatorLinearProgressIndicatorBuilder.linearProgressIndicatorLinearProgressIndicator();
  }

  public static CheckboxCheckboxBuilder Checkbox() {
    return CheckboxCheckboxBuilder.checkboxCheckbox();
  }
  public static CheckboxAdaptiveBuilder Checkbox_adaptive() {
    return CheckboxAdaptiveBuilder.checkboxAdaptive();
  }

  public static Switch_Switch_Builder Switch(boolean value) {
    return Switch_Switch_Builder.switch_Switch_(value);
  }
  public static Switch_AdaptiveBuilder Switch_adaptive(boolean value) {
    return Switch_AdaptiveBuilder.switch_Adaptive(value);
  }

  public static SliderSliderBuilder Slider(double value) {
    return SliderSliderBuilder.sliderSlider(value);
  }
  public static SliderAdaptiveBuilder Slider_adaptive(double value) {
    return SliderAdaptiveBuilder.sliderAdaptive(value);
  }

  public static DrawerDrawerBuilder Drawer() {
    return DrawerDrawerBuilder.drawerDrawer();
  }

  public static TooltipTooltipBuilder Tooltip() {
    return TooltipTooltipBuilder.tooltipTooltip();
  }

  public static TabTabBuilder Tab() {
    return TabTabBuilder.tabTab();
  }

  public static TabBarTabBarBuilder TabBar(List<WidgetI> tabs) {
    return TabBarTabBarBuilder.tabBarTabBar(tabs);
  }
  public static TabBarSecondaryBuilder TabBar_secondary(List<WidgetI> tabs) {
    return TabBarSecondaryBuilder.tabBarSecondary(tabs);
  }

  public static TabBarViewTabBarViewBuilder TabBarView(List<WidgetI> children) {
    return TabBarViewTabBarViewBuilder.tabBarViewTabBarView(children);
  }

  public static DefaultTabControllerDefaultTabControllerBuilder DefaultTabController(int length) {
    return DefaultTabControllerDefaultTabControllerBuilder.defaultTabControllerDefaultTabController(length);
  }

  public static CheckboxListTileCheckboxListTileBuilder CheckboxListTile() {
    return CheckboxListTileCheckboxListTileBuilder.checkboxListTileCheckboxListTile();
  }
  public static CheckboxListTileAdaptiveBuilder CheckboxListTile_adaptive() {
    return CheckboxListTileAdaptiveBuilder.checkboxListTileAdaptive();
  }

  public static SwitchListTileSwitchListTileBuilder SwitchListTile(boolean value) {
    return SwitchListTileSwitchListTileBuilder.switchListTileSwitchListTile(value);
  }
  public static SwitchListTileAdaptiveBuilder SwitchListTile_adaptive(boolean value) {
    return SwitchListTileAdaptiveBuilder.switchListTileAdaptive(value);
  }

  public static BadgeBadgeBuilder Badge() {
    return BadgeBadgeBuilder.badgeBadge();
  }
  public static BadgeCountBuilder Badge_count() {
    return BadgeCountBuilder.badgeCount();
  }

  public static SelectableTextSelectableTextBuilder SelectableText(String data) {
    return SelectableTextSelectableTextBuilder.selectableTextSelectableText(data);
  }
  public static SelectableTextRichBuilder SelectableText_rich(TextSpanI textSpan) {
    return SelectableTextRichBuilder.selectableTextRich(textSpan);
  }

  public static InkWellInkWellBuilder InkWell() {
    return InkWellInkWellBuilder.inkWellInkWell();
  }

  public static InkResponseInkResponseBuilder InkResponse() {
    return InkResponseInkResponseBuilder.inkResponseInkResponse();
  }

  public static DataTableDataTableBuilder DataTable(List<DataColumnI> columns) {
    return DataTableDataTableBuilder.dataTableDataTable(columns);
  }

  public static DataColumnDataColumnBuilder DataColumn(WidgetI label) {
    return DataColumnDataColumnBuilder.dataColumnDataColumn(label);
  }

  public static DataRowDataRowBuilder DataRow() {
    return DataRowDataRowBuilder.dataRowDataRow();
  }
  public static DataRowByIndexBuilder DataRow_byIndex() {
    return DataRowByIndexBuilder.dataRowByIndex();
  }

  public static DataCellDataCellBuilder DataCell(WidgetI child) {
    return DataCellDataCellBuilder.dataCellDataCell(child);
  }

  public static <T extends NativeObj> DropdownMenuEntryDropdownMenuEntryBuilder<T> DropdownMenuEntry(NativeObj value, String label) {
    return DropdownMenuEntryDropdownMenuEntryBuilder.dropdownMenuEntryDropdownMenuEntry(value, label);
  }

  public static <T extends NativeObj> DropdownMenuItemDropdownMenuItemBuilder<T> DropdownMenuItem() {
    return DropdownMenuItemDropdownMenuItemBuilder.dropdownMenuItemDropdownMenuItem();
  }

  public static <T extends NativeObj> DropdownButtonDropdownButtonBuilder<T> DropdownButton() {
    return DropdownButtonDropdownButtonBuilder.dropdownButtonDropdownButton();
  }

  public static <T extends NativeObj> RadioRadioBuilder<T> Radio(NativeObj value) {
    return RadioRadioBuilder.radioRadio(value);
  }
  public static <T extends NativeObj> RadioAdaptiveBuilder<T> Radio_adaptive(NativeObj value) {
    return RadioAdaptiveBuilder.radioAdaptive(value);
  }

  public static <T extends NativeObj> RadioGroupRadioGroupBuilder<T> RadioGroup() {
    return RadioGroupRadioGroupBuilder.radioGroupRadioGroup();
  }

  public static <T extends NativeObj> RadioListTileRadioListTileBuilder<T> RadioListTile(NativeObj value) {
    return RadioListTileRadioListTileBuilder.radioListTileRadioListTile(value);
  }
  public static <T extends NativeObj> RadioListTileAdaptiveBuilder<T> RadioListTile_adaptive(NativeObj value) {
    return RadioListTileAdaptiveBuilder.radioListTileAdaptive(value);
  }

  public static ExpansionTileExpansionTileBuilder ExpansionTile() {
    return ExpansionTileExpansionTileBuilder.expansionTileExpansionTile();
  }

  public static ExpansionPanelExpansionPanelBuilder ExpansionPanel(BiFunction<BuildContext, Boolean, Widget> headerBuilder, WidgetI body) {
    return ExpansionPanelExpansionPanelBuilder.expansionPanelExpansionPanel(headerBuilder, body);
  }

  public static ExpansionPanelListExpansionPanelListBuilder ExpansionPanelList() {
    return ExpansionPanelListExpansionPanelListBuilder.expansionPanelListExpansionPanelList();
  }
  public static ExpansionPanelListRadioBuilder ExpansionPanelList_radio() {
    return ExpansionPanelListRadioBuilder.expansionPanelListRadio();
  }

  public static ExpansionPanelRadioExpansionPanelRadioBuilder ExpansionPanelRadio(NativeObj.I value, BiFunction<BuildContext, Boolean, Widget> headerBuilder, WidgetI body) {
    return ExpansionPanelRadioExpansionPanelRadioBuilder.expansionPanelRadioExpansionPanelRadio(value, headerBuilder, body);
  }

  public static NavigationRailNavigationRailBuilder NavigationRail() {
    return NavigationRailNavigationRailBuilder.navigationRailNavigationRail();
  }

  public static NavigationRailDestinationNavigationRailDestinationBuilder NavigationRailDestination(WidgetI icon) {
    return NavigationRailDestinationNavigationRailDestinationBuilder.navigationRailDestinationNavigationRailDestination(icon);
  }

  public static NavigationBarNavigationBarBuilder NavigationBar() {
    return NavigationBarNavigationBarBuilder.navigationBarNavigationBar();
  }

  public static NavigationDestinationNavigationDestinationBuilder NavigationDestination(WidgetI icon) {
    return NavigationDestinationNavigationDestinationBuilder.navigationDestinationNavigationDestination(icon);
  }

  public static NavigationDrawerNavigationDrawerBuilder NavigationDrawer(List<WidgetI> children) {
    return NavigationDrawerNavigationDrawerBuilder.navigationDrawerNavigationDrawer(children);
  }

  public static NavigationDrawerDestinationNavigationDrawerDestinationBuilder NavigationDrawerDestination() {
    return NavigationDrawerDestinationNavigationDrawerDestinationBuilder.navigationDrawerDestinationNavigationDrawerDestination();
  }

  public static <T extends NativeObj> PopupMenuButtonPopupMenuButtonBuilder<T> PopupMenuButton(Function<BuildContext, List<PopupMenuEntry>> itemBuilder) {
    return PopupMenuButtonPopupMenuButtonBuilder.popupMenuButtonPopupMenuButton(itemBuilder);
  }

  public static <T extends NativeObj> PopupMenuItemPopupMenuItemBuilder<T> PopupMenuItem() {
    return PopupMenuItemPopupMenuItemBuilder.popupMenuItemPopupMenuItem();
  }

  public static PopupMenuDividerPopupMenuDividerBuilder PopupMenuDivider() {
    return PopupMenuDividerPopupMenuDividerBuilder.popupMenuDividerPopupMenuDivider();
  }

  public static <T extends NativeObj> CheckedPopupMenuItemCheckedPopupMenuItemBuilder<T> CheckedPopupMenuItem() {
    return CheckedPopupMenuItemCheckedPopupMenuItemBuilder.checkedPopupMenuItemCheckedPopupMenuItem();
  }

  public static CircleAvatarCircleAvatarBuilder CircleAvatar() {
    return CircleAvatarCircleAvatarBuilder.circleAvatarCircleAvatar();
  }

  public static ScrollbarScrollbarBuilder Scrollbar(WidgetI child) {
    return ScrollbarScrollbarBuilder.scrollbarScrollbar(child);
  }

  public static MenuBarMenuBarBuilder MenuBar() {
    return MenuBarMenuBarBuilder.menuBarMenuBar();
  }

  public static MenuAnchorMenuAnchorBuilder MenuAnchor() {
    return MenuAnchorMenuAnchorBuilder.menuAnchorMenuAnchor();
  }

  public static SubmenuButtonSubmenuButtonBuilder SubmenuButton() {
    return SubmenuButtonSubmenuButtonBuilder.submenuButtonSubmenuButton();
  }

  public static MenuItemButtonMenuItemButtonBuilder MenuItemButton() {
    return MenuItemButtonMenuItemButtonBuilder.menuItemButtonMenuItemButton();
  }

  public static CheckboxMenuButtonCheckboxMenuButtonBuilder CheckboxMenuButton() {
    return CheckboxMenuButtonCheckboxMenuButtonBuilder.checkboxMenuButtonCheckboxMenuButton();
  }

  public static <T extends NativeObj> RadioMenuButtonRadioMenuButtonBuilder<T> RadioMenuButton(NativeObj value) {
    return RadioMenuButtonRadioMenuButtonBuilder.radioMenuButtonRadioMenuButton(value);
  }

  public static DatePickerDialogDatePickerDialogBuilder DatePickerDialog() {
    return DatePickerDialogDatePickerDialogBuilder.datePickerDialogDatePickerDialog();
  }

  public static CalendarDatePickerCalendarDatePickerBuilder CalendarDatePicker() {
    return CalendarDatePickerCalendarDatePickerBuilder.calendarDatePickerCalendarDatePicker();
  }

  public static TimePickerDialogTimePickerDialogBuilder TimePickerDialog(TimeOfDayI initialTime) {
    return TimePickerDialogTimePickerDialogBuilder.timePickerDialogTimePickerDialog(initialTime);
  }

  public static DateRangePickerDialogDateRangePickerDialogBuilder DateRangePickerDialog(DateTimeI firstDate, DateTimeI lastDate) {
    return DateRangePickerDialogDateRangePickerDialogBuilder.dateRangePickerDialogDateRangePickerDialog(firstDate, lastDate);
  }

  public static YearPickerYearPickerBuilder YearPicker() {
    return YearPickerYearPickerBuilder.yearPickerYearPicker();
  }

  public static InputDatePickerFormFieldInputDatePickerFormFieldBuilder InputDatePickerFormField() {
    return InputDatePickerFormFieldInputDatePickerFormFieldBuilder.inputDatePickerFormFieldInputDatePickerFormField();
  }

  public static SearchBarSearchBarBuilder SearchBar() {
    return SearchBarSearchBarBuilder.searchBarSearchBar();
  }

  public static CupertinoAppCupertinoAppBuilder CupertinoApp() {
    return CupertinoAppCupertinoAppBuilder.cupertinoAppCupertinoApp();
  }
  public static CupertinoAppRouterBuilder CupertinoApp_router() {
    return CupertinoAppRouterBuilder.cupertinoAppRouter();
  }

  public static CupertinoThemeDataCupertinoThemeDataBuilder CupertinoThemeData() {
    return CupertinoThemeDataCupertinoThemeDataBuilder.cupertinoThemeDataCupertinoThemeData();
  }
  public static CupertinoThemeDataRawBuilder CupertinoThemeData_raw(Brightness brightness, ColorI primaryColor, ColorI primaryContrastingColor, CupertinoTextThemeDataI textTheme, ColorI barBackgroundColor, ColorI scaffoldBackgroundColor, ColorI selectionHandleColor, boolean applyThemeToAll) {
    return CupertinoThemeDataRawBuilder.cupertinoThemeDataRaw(brightness, primaryColor, primaryContrastingColor, textTheme, barBackgroundColor, scaffoldBackgroundColor, selectionHandleColor, applyThemeToAll);
  }

  public static CupertinoPageScaffoldCupertinoPageScaffoldBuilder CupertinoPageScaffold() {
    return CupertinoPageScaffoldCupertinoPageScaffoldBuilder.cupertinoPageScaffoldCupertinoPageScaffold();
  }

  public static CupertinoNavigationBarCupertinoNavigationBarBuilder CupertinoNavigationBar() {
    return CupertinoNavigationBarCupertinoNavigationBarBuilder.cupertinoNavigationBarCupertinoNavigationBar();
  }
  public static CupertinoNavigationBarLargeBuilder CupertinoNavigationBar_large() {
    return CupertinoNavigationBarLargeBuilder.cupertinoNavigationBarLarge();
  }

  public static CupertinoSliverNavigationBarCupertinoSliverNavigationBarBuilder CupertinoSliverNavigationBar() {
    return CupertinoSliverNavigationBarCupertinoSliverNavigationBarBuilder.cupertinoSliverNavigationBarCupertinoSliverNavigationBar();
  }
  public static CupertinoSliverNavigationBarSearchBuilder CupertinoSliverNavigationBar_search(WidgetI searchField) {
    return CupertinoSliverNavigationBarSearchBuilder.cupertinoSliverNavigationBarSearch(searchField);
  }

  public static CupertinoTabViewCupertinoTabViewBuilder CupertinoTabView() {
    return CupertinoTabViewCupertinoTabViewBuilder.cupertinoTabViewCupertinoTabView();
  }

  public static CupertinoButtonCupertinoButtonBuilder CupertinoButton(WidgetI child) {
    return CupertinoButtonCupertinoButtonBuilder.cupertinoButtonCupertinoButton(child);
  }
  public static CupertinoButtonTintedBuilder CupertinoButton_tinted(WidgetI child) {
    return CupertinoButtonTintedBuilder.cupertinoButtonTinted(child);
  }
  public static CupertinoButtonFilledBuilder CupertinoButton_filled(WidgetI child) {
    return CupertinoButtonFilledBuilder.cupertinoButtonFilled(child);
  }

  public static CupertinoSwitchCupertinoSwitchBuilder CupertinoSwitch(boolean value) {
    return CupertinoSwitchCupertinoSwitchBuilder.cupertinoSwitchCupertinoSwitch(value);
  }

  public static CupertinoSliderCupertinoSliderBuilder CupertinoSlider(double value) {
    return CupertinoSliderCupertinoSliderBuilder.cupertinoSliderCupertinoSlider(value);
  }

  public static CupertinoSearchTextFieldCupertinoSearchTextFieldBuilder CupertinoSearchTextField() {
    return CupertinoSearchTextFieldCupertinoSearchTextFieldBuilder.cupertinoSearchTextFieldCupertinoSearchTextField();
  }

  public static CupertinoActivityIndicatorCupertinoActivityIndicatorBuilder CupertinoActivityIndicator() {
    return CupertinoActivityIndicatorCupertinoActivityIndicatorBuilder.cupertinoActivityIndicatorCupertinoActivityIndicator();
  }
  public static CupertinoActivityIndicatorPartiallyRevealedBuilder CupertinoActivityIndicator_partiallyRevealed() {
    return CupertinoActivityIndicatorPartiallyRevealedBuilder.cupertinoActivityIndicatorPartiallyRevealed();
  }

  public static CupertinoListSectionCupertinoListSectionBuilder CupertinoListSection() {
    return CupertinoListSectionCupertinoListSectionBuilder.cupertinoListSectionCupertinoListSection();
  }
  public static CupertinoListSectionInsetGroupedBuilder CupertinoListSection_insetGrouped() {
    return CupertinoListSectionInsetGroupedBuilder.cupertinoListSectionInsetGrouped();
  }

  public static CupertinoListTileCupertinoListTileBuilder CupertinoListTile(WidgetI title) {
    return CupertinoListTileCupertinoListTileBuilder.cupertinoListTileCupertinoListTile(title);
  }
  public static CupertinoListTileNotchedBuilder CupertinoListTile_notched(WidgetI title) {
    return CupertinoListTileNotchedBuilder.cupertinoListTileNotched(title);
  }

  public static CupertinoListTileChevronCupertinoListTileChevronBuilder CupertinoListTileChevron() {
    return CupertinoListTileChevronCupertinoListTileChevronBuilder.cupertinoListTileChevronCupertinoListTileChevron();
  }

  public static CupertinoFormSectionCupertinoFormSectionBuilder CupertinoFormSection(List<WidgetI> children) {
    return CupertinoFormSectionCupertinoFormSectionBuilder.cupertinoFormSectionCupertinoFormSection(children);
  }
  public static CupertinoFormSectionInsetGroupedBuilder CupertinoFormSection_insetGrouped(List<WidgetI> children) {
    return CupertinoFormSectionInsetGroupedBuilder.cupertinoFormSectionInsetGrouped(children);
  }

  public static CupertinoFormRowCupertinoFormRowBuilder CupertinoFormRow(WidgetI child) {
    return CupertinoFormRowCupertinoFormRowBuilder.cupertinoFormRowCupertinoFormRow(child);
  }

  public static CupertinoPickerCupertinoPickerBuilder CupertinoPicker() {
    return CupertinoPickerCupertinoPickerBuilder.cupertinoPickerCupertinoPicker();
  }
  public static CupertinoPickerBuilderBuilder CupertinoPicker_builder() {
    return CupertinoPickerBuilderBuilder.cupertinoPickerBuilder();
  }

  public static CupertinoAlertDialogCupertinoAlertDialogBuilder CupertinoAlertDialog() {
    return CupertinoAlertDialogCupertinoAlertDialogBuilder.cupertinoAlertDialogCupertinoAlertDialog();
  }

  public static CupertinoActionSheetCupertinoActionSheetBuilder CupertinoActionSheet() {
    return CupertinoActionSheetCupertinoActionSheetBuilder.cupertinoActionSheetCupertinoActionSheet();
  }

  public static CupertinoDialogActionCupertinoDialogActionBuilder CupertinoDialogAction() {
    return CupertinoDialogActionCupertinoDialogActionBuilder.cupertinoDialogActionCupertinoDialogAction();
  }

  public static CupertinoActionSheetActionCupertinoActionSheetActionBuilder CupertinoActionSheetAction(Runnable onPressed) {
    return CupertinoActionSheetActionCupertinoActionSheetActionBuilder.cupertinoActionSheetActionCupertinoActionSheetAction(onPressed);
  }

  public static CupertinoTextFieldCupertinoTextFieldBuilder CupertinoTextField() {
    return CupertinoTextFieldCupertinoTextFieldBuilder.cupertinoTextFieldCupertinoTextField();
  }
  public static CupertinoTextFieldBorderlessBuilder CupertinoTextField_borderless() {
    return CupertinoTextFieldBorderlessBuilder.cupertinoTextFieldBorderless();
  }

  public static CupertinoCheckboxCupertinoCheckboxBuilder CupertinoCheckbox() {
    return CupertinoCheckboxCupertinoCheckboxBuilder.cupertinoCheckboxCupertinoCheckbox();
  }

  public static CupertinoExpansionTileCupertinoExpansionTileBuilder CupertinoExpansionTile(WidgetI title, WidgetI child) {
    return CupertinoExpansionTileCupertinoExpansionTileBuilder.cupertinoExpansionTileCupertinoExpansionTile(title, child);
  }

  public static CupertinoTimerPickerCupertinoTimerPickerBuilder CupertinoTimerPicker() {
    return CupertinoTimerPickerCupertinoTimerPickerBuilder.cupertinoTimerPickerCupertinoTimerPicker();
  }

  public static CupertinoNavigationBarBackButtonCupertinoNavigationBarBackButtonBuilder CupertinoNavigationBarBackButton() {
    return CupertinoNavigationBarBackButtonCupertinoNavigationBarBackButtonBuilder.cupertinoNavigationBarBackButtonCupertinoNavigationBarBackButton();
  }

  public static CupertinoTabBarCupertinoTabBarBuilder CupertinoTabBar(List<BottomNavigationBarItemI> items) {
    return CupertinoTabBarCupertinoTabBarBuilder.cupertinoTabBarCupertinoTabBar(items);
  }

  public static BottomNavigationBarItemBottomNavigationBarItemBuilder BottomNavigationBarItem(WidgetI icon) {
    return BottomNavigationBarItemBottomNavigationBarItemBuilder.bottomNavigationBarItemBottomNavigationBarItem(icon);
  }

  public static CupertinoTabScaffoldCupertinoTabScaffoldBuilder CupertinoTabScaffold(CupertinoTabBarI tabBar, BiFunction<BuildContext, Integer, Widget> tabBuilder) {
    return CupertinoTabScaffoldCupertinoTabScaffoldBuilder.cupertinoTabScaffoldCupertinoTabScaffold(tabBar, tabBuilder);
  }

  public static CupertinoContextMenuCupertinoContextMenuBuilder CupertinoContextMenu(List<WidgetI> actions, WidgetI child) {
    return CupertinoContextMenuCupertinoContextMenuBuilder.cupertinoContextMenuCupertinoContextMenu(actions, child);
  }
  public static CupertinoContextMenuBuilderBuilder CupertinoContextMenu_builder(List<WidgetI> actions, BiFunction<BuildContext, Animation, Widget> builder) {
    return CupertinoContextMenuBuilderBuilder.cupertinoContextMenuBuilder(actions, builder);
  }

  public static CupertinoContextMenuActionCupertinoContextMenuActionBuilder CupertinoContextMenuAction(WidgetI child) {
    return CupertinoContextMenuActionCupertinoContextMenuActionBuilder.cupertinoContextMenuActionCupertinoContextMenuAction(child);
  }

  public static LayoutBuilderLayoutBuilderBuilder LayoutBuilder(BiFunction<BuildContext, BoxConstraints, Widget> builder) {
    return LayoutBuilderLayoutBuilderBuilder.layoutBuilderLayoutBuilder(builder);
  }

  public static OrientationBuilderOrientationBuilderBuilder OrientationBuilder(BiFunction<BuildContext, Orientation, Widget> builder) {
    return OrientationBuilderOrientationBuilderBuilder.orientationBuilderOrientationBuilder(builder);
  }

  public static PreferredSizePreferredSizeBuilder PreferredSize(SizeI preferredSize, WidgetI child) {
    return PreferredSizePreferredSizeBuilder.preferredSizePreferredSize(preferredSize, child);
  }

  public static IconThemeIconThemeBuilder IconTheme(IconThemeDataI data, WidgetI child) {
    return IconThemeIconThemeBuilder.iconThemeIconTheme(data, child);
  }

  public static BackButtonBackButtonBuilder BackButton() {
    return BackButtonBackButtonBuilder.backButtonBackButton();
  }

  public static CloseButtonCloseButtonBuilder CloseButton() {
    return CloseButtonCloseButtonBuilder.closeButtonCloseButton();
  }

  public static DrawerButtonDrawerButtonBuilder DrawerButton() {
    return DrawerButtonDrawerButtonBuilder.drawerButtonDrawerButton();
  }

  public static EndDrawerButtonEndDrawerButtonBuilder EndDrawerButton() {
    return EndDrawerButtonEndDrawerButtonBuilder.endDrawerButtonEndDrawerButton();
  }

  public static BackButtonIconBackButtonIconBuilder BackButtonIcon() {
    return BackButtonIconBackButtonIconBuilder.backButtonIconBackButtonIcon();
  }

  public static CloseButtonIconCloseButtonIconBuilder CloseButtonIcon() {
    return CloseButtonIconCloseButtonIconBuilder.closeButtonIconCloseButtonIcon();
  }

  public static DrawerButtonIconDrawerButtonIconBuilder DrawerButtonIcon() {
    return DrawerButtonIconDrawerButtonIconBuilder.drawerButtonIconDrawerButtonIcon();
  }

  public static EndDrawerButtonIconEndDrawerButtonIconBuilder EndDrawerButtonIcon() {
    return EndDrawerButtonIconEndDrawerButtonIconBuilder.endDrawerButtonIconEndDrawerButtonIcon();
  }

  public static AnimatedThemeAnimatedThemeBuilder AnimatedTheme(ThemeDataI data) {
    return AnimatedThemeAnimatedThemeBuilder.animatedThemeAnimatedTheme(data);
  }

  public static AboutDialogAboutDialogBuilder AboutDialog() {
    return AboutDialogAboutDialogBuilder.aboutDialogAboutDialog();
  }
  public static AboutDialogAdaptiveBuilder AboutDialog_adaptive() {
    return AboutDialogAdaptiveBuilder.aboutDialogAdaptive();
  }

  public static FocusFocusBuilder Focus(WidgetI child) {
    return FocusFocusBuilder.focusFocus(child);
  }

  public static FocusScopeFocusScopeBuilder FocusScope(WidgetI child) {
    return FocusScopeFocusScopeBuilder.focusScopeFocusScope(child);
  }

  public static FormFormBuilder Form(WidgetI child) {
    return FormFormBuilder.formForm(child);
  }

  public static PrimaryScrollControllerNoneBuilder PrimaryScrollController_none(WidgetI child) {
    return PrimaryScrollControllerNoneBuilder.primaryScrollControllerNone(child);
  }

  public static StatefulBuilderStatefulBuilderBuilder StatefulBuilder(BiFunction<BuildContext, Consumer<Runnable>, Widget> builder) {
    return StatefulBuilderStatefulBuilderBuilder.statefulBuilderStatefulBuilder(builder);
  }

  public static TableCellTableCellBuilder TableCell() {
    return TableCellTableCellBuilder.tableCellTableCell();
  }

  public static ImageNetworkBuilder Image_network(String src) {
    return ImageNetworkBuilder.imageNetwork(src);
  }
  public static ImageAssetBuilder Image_asset(String name) {
    return ImageAssetBuilder.imageAsset(name);
  }

  public static ButtonBarButtonBarBuilder ButtonBar() {
    return ButtonBarButtonBarBuilder.buttonBarButtonBar();
  }

  public static BottomSheetBottomSheetBuilder BottomSheet() {
    return BottomSheetBottomSheetBuilder.bottomSheetBottomSheet();
  }

  public static RangeValuesRangeValuesBuilder RangeValues(double start, double end) {
    return RangeValuesRangeValuesBuilder.rangeValuesRangeValues(start, end);
  }

  public static DropdownMenuThemeDropdownMenuThemeBuilder DropdownMenuTheme(DropdownMenuThemeDataI data, WidgetI child) {
    return DropdownMenuThemeDropdownMenuThemeBuilder.dropdownMenuThemeDropdownMenuTheme(data, child);
  }

  public static DrawerControllerDrawerControllerBuilder DrawerController(WidgetI child, DrawerAlignment alignment) {
    return DrawerControllerDrawerControllerBuilder.drawerControllerDrawerController(child, alignment);
  }

  public static AppBarThemeAppBarThemeBuilder AppBarTheme() {
    return AppBarThemeAppBarThemeBuilder.appBarThemeAppBarTheme();
  }

  public static CardThemeCardThemeBuilder CardTheme() {
    return CardThemeCardThemeBuilder.cardThemeCardTheme();
  }

  public static DialogThemeDialogThemeBuilder DialogTheme() {
    return DialogThemeDialogThemeBuilder.dialogThemeDialogTheme();
  }

  public static DividerThemeDividerThemeBuilder DividerTheme(DividerThemeDataI data, WidgetI child) {
    return DividerThemeDividerThemeBuilder.dividerThemeDividerTheme(data, child);
  }

  public static ChipThemeChipThemeBuilder ChipTheme(ChipThemeDataI data, WidgetI child) {
    return ChipThemeChipThemeBuilder.chipThemeChipTheme(data, child);
  }

  public static CheckboxThemeCheckboxThemeBuilder CheckboxTheme(CheckboxThemeDataI data, WidgetI child) {
    return CheckboxThemeCheckboxThemeBuilder.checkboxThemeCheckboxTheme(data, child);
  }

  public static RadioThemeRadioThemeBuilder RadioTheme(RadioThemeDataI data, WidgetI child) {
    return RadioThemeRadioThemeBuilder.radioThemeRadioTheme(data, child);
  }

  public static SwitchThemeSwitchThemeBuilder SwitchTheme(SwitchThemeDataI data, WidgetI child) {
    return SwitchThemeSwitchThemeBuilder.switchThemeSwitchTheme(data, child);
  }

  public static SliderThemeSliderThemeBuilder SliderTheme(SliderThemeDataI data, WidgetI child) {
    return SliderThemeSliderThemeBuilder.sliderThemeSliderTheme(data, child);
  }

  public static TabBarThemeTabBarThemeBuilder TabBarTheme() {
    return TabBarThemeTabBarThemeBuilder.tabBarThemeTabBarTheme();
  }

  public static TooltipThemeTooltipThemeBuilder TooltipTheme(TooltipThemeDataI data, WidgetI child) {
    return TooltipThemeTooltipThemeBuilder.tooltipThemeTooltipTheme(data, child);
  }

  public static SnackBarThemeSnackBarThemeBuilder SnackBarTheme(SnackBarThemeDataI data, WidgetI child) {
    return SnackBarThemeSnackBarThemeBuilder.snackBarThemeSnackBarTheme(data, child);
  }

  public static BadgeThemeBadgeThemeBuilder BadgeTheme(BadgeThemeDataI data, WidgetI child) {
    return BadgeThemeBadgeThemeBuilder.badgeThemeBadgeTheme(data, child);
  }

  public static ProgressIndicatorThemeProgressIndicatorThemeBuilder ProgressIndicatorTheme(ProgressIndicatorThemeDataI data, WidgetI child) {
    return ProgressIndicatorThemeProgressIndicatorThemeBuilder.progressIndicatorThemeProgressIndicatorTheme(data, child);
  }

  public static PopupMenuThemePopupMenuThemeBuilder PopupMenuTheme(PopupMenuThemeDataI data, WidgetI child) {
    return PopupMenuThemePopupMenuThemeBuilder.popupMenuThemePopupMenuTheme(data, child);
  }

  public static BottomNavigationBarThemeBottomNavigationBarThemeBuilder BottomNavigationBarTheme(BottomNavigationBarThemeDataI data, WidgetI child) {
    return BottomNavigationBarThemeBottomNavigationBarThemeBuilder.bottomNavigationBarThemeBottomNavigationBarTheme(data, child);
  }

  public static DrawerThemeDrawerThemeBuilder DrawerTheme(DrawerThemeDataI data, WidgetI child) {
    return DrawerThemeDrawerThemeBuilder.drawerThemeDrawerTheme(data, child);
  }

  public static NavigationBarThemeNavigationBarThemeBuilder NavigationBarTheme(NavigationBarThemeDataI data, WidgetI child) {
    return NavigationBarThemeNavigationBarThemeBuilder.navigationBarThemeNavigationBarTheme(data, child);
  }

  public static NavigationDrawerThemeNavigationDrawerThemeBuilder NavigationDrawerTheme(NavigationDrawerThemeDataI data, WidgetI child) {
    return NavigationDrawerThemeNavigationDrawerThemeBuilder.navigationDrawerThemeNavigationDrawerTheme(data, child);
  }

  public static NavigationRailThemeNavigationRailThemeBuilder NavigationRailTheme(NavigationRailThemeDataI data, WidgetI child) {
    return NavigationRailThemeNavigationRailThemeBuilder.navigationRailThemeNavigationRailTheme(data, child);
  }

  public static MenuThemeMenuThemeBuilder MenuTheme(MenuThemeDataI data, WidgetI child) {
    return MenuThemeMenuThemeBuilder.menuThemeMenuTheme(data, child);
  }

  public static MenuBarThemeMenuBarThemeBuilder MenuBarTheme(MenuBarThemeDataI data, WidgetI child) {
    return MenuBarThemeMenuBarThemeBuilder.menuBarThemeMenuBarTheme(data, child);
  }

  public static MenuButtonThemeMenuButtonThemeBuilder MenuButtonTheme(MenuButtonThemeDataI data, WidgetI child) {
    return MenuButtonThemeMenuButtonThemeBuilder.menuButtonThemeMenuButtonTheme(data, child);
  }

  public static SearchBarThemeSearchBarThemeBuilder SearchBarTheme(SearchBarThemeDataI data, WidgetI child) {
    return SearchBarThemeSearchBarThemeBuilder.searchBarThemeSearchBarTheme(data, child);
  }

  public static SearchViewThemeSearchViewThemeBuilder SearchViewTheme(SearchViewThemeDataI data, WidgetI child) {
    return SearchViewThemeSearchViewThemeBuilder.searchViewThemeSearchViewTheme(data, child);
  }

  public static ExpansionTileThemeExpansionTileThemeBuilder ExpansionTileTheme(ExpansionTileThemeDataI data, WidgetI child) {
    return ExpansionTileThemeExpansionTileThemeBuilder.expansionTileThemeExpansionTileTheme(data, child);
  }

  public static TextSelectionThemeTextSelectionThemeBuilder TextSelectionTheme(TextSelectionThemeDataI data, WidgetI child) {
    return TextSelectionThemeTextSelectionThemeBuilder.textSelectionThemeTextSelectionTheme(data, child);
  }

  public static DatePickerThemeDatePickerThemeBuilder DatePickerTheme(DatePickerThemeDataI data, WidgetI child) {
    return DatePickerThemeDatePickerThemeBuilder.datePickerThemeDatePickerTheme(data, child);
  }

  public static TimePickerThemeTimePickerThemeBuilder TimePickerTheme(TimePickerThemeDataI data, WidgetI child) {
    return TimePickerThemeTimePickerThemeBuilder.timePickerThemeTimePickerTheme(data, child);
  }

  public static ElevatedButtonThemeElevatedButtonThemeBuilder ElevatedButtonTheme(ElevatedButtonThemeDataI data, WidgetI child) {
    return ElevatedButtonThemeElevatedButtonThemeBuilder.elevatedButtonThemeElevatedButtonTheme(data, child);
  }

  public static TextButtonThemeTextButtonThemeBuilder TextButtonTheme(TextButtonThemeDataI data, WidgetI child) {
    return TextButtonThemeTextButtonThemeBuilder.textButtonThemeTextButtonTheme(data, child);
  }

  public static OutlinedButtonThemeOutlinedButtonThemeBuilder OutlinedButtonTheme(OutlinedButtonThemeDataI data, WidgetI child) {
    return OutlinedButtonThemeOutlinedButtonThemeBuilder.outlinedButtonThemeOutlinedButtonTheme(data, child);
  }

  public static FilledButtonThemeFilledButtonThemeBuilder FilledButtonTheme(FilledButtonThemeDataI data, WidgetI child) {
    return FilledButtonThemeFilledButtonThemeBuilder.filledButtonThemeFilledButtonTheme(data, child);
  }

  public static IconButtonThemeIconButtonThemeBuilder IconButtonTheme(IconButtonThemeDataI data, WidgetI child) {
    return IconButtonThemeIconButtonThemeBuilder.iconButtonThemeIconButtonTheme(data, child);
  }

  public static FloatingActionButtonThemeFloatingActionButtonThemeBuilder FloatingActionButtonTheme(FloatingActionButtonThemeDataI data, WidgetI child) {
    return FloatingActionButtonThemeFloatingActionButtonThemeBuilder.floatingActionButtonThemeFloatingActionButtonTheme(data, child);
  }

  public static SegmentedButtonThemeSegmentedButtonThemeBuilder SegmentedButtonTheme(SegmentedButtonThemeDataI data, WidgetI child) {
    return SegmentedButtonThemeSegmentedButtonThemeBuilder.segmentedButtonThemeSegmentedButtonTheme(data, child);
  }

  public static DataTableThemeDataTableThemeBuilder DataTableTheme(DataTableThemeDataI data, WidgetI child) {
    return DataTableThemeDataTableThemeBuilder.dataTableThemeDataTableTheme(data, child);
  }

  public static ToggleButtonsThemeToggleButtonsThemeBuilder ToggleButtonsTheme(ToggleButtonsThemeDataI data, WidgetI child) {
    return ToggleButtonsThemeToggleButtonsThemeBuilder.toggleButtonsThemeToggleButtonsTheme(data, child);
  }

  public static ActionIconThemeActionIconThemeBuilder ActionIconTheme(ActionIconThemeDataI data, WidgetI child) {
    return ActionIconThemeActionIconThemeBuilder.actionIconThemeActionIconTheme(data, child);
  }

  public static CarouselViewThemeCarouselViewThemeBuilder CarouselViewTheme(CarouselViewThemeDataI data, WidgetI child) {
    return CarouselViewThemeCarouselViewThemeBuilder.carouselViewThemeCarouselViewTheme(data, child);
  }

  public static BottomAppBarThemeBottomAppBarThemeBuilder BottomAppBarTheme() {
    return BottomAppBarThemeBottomAppBarThemeBuilder.bottomAppBarThemeBottomAppBarTheme();
  }

  public static ButtonThemeButtonThemeBuilder ButtonTheme() {
    return ButtonThemeButtonThemeBuilder.buttonThemeButtonTheme();
  }
  public static ButtonThemeFromButtonThemeDataBuilder ButtonTheme_fromButtonThemeData(ButtonThemeDataI data, WidgetI child) {
    return ButtonThemeFromButtonThemeDataBuilder.buttonThemeFromButtonThemeData(data, child);
  }

  public static MaterialButtonMaterialButtonBuilder MaterialButton() {
    return MaterialButtonMaterialButtonBuilder.materialButtonMaterialButton();
  }

  public static RawMaterialButtonRawMaterialButtonBuilder RawMaterialButton() {
    return RawMaterialButtonRawMaterialButtonBuilder.rawMaterialButtonRawMaterialButton();
  }

  public static PageStoragePageStorageBuilder PageStorage(PageStorageBucketI bucket, WidgetI child) {
    return PageStoragePageStorageBuilder.pageStoragePageStorage(bucket, child);
  }

  public static PageStorageBucketPageStorageBucketBuilder PageStorageBucket() {
    return PageStorageBucketPageStorageBucketBuilder.pageStorageBucketPageStorageBucket();
  }

  public static PositionedTransitionPositionedTransitionBuilder PositionedTransition(AnimationI rect, WidgetI child) {
    return PositionedTransitionPositionedTransitionBuilder.positionedTransitionPositionedTransition(rect, child);
  }

  public static DecoratedBoxTransitionDecoratedBoxTransitionBuilder DecoratedBoxTransition(AnimationI decoration) {
    return DecoratedBoxTransitionDecoratedBoxTransitionBuilder.decoratedBoxTransitionDecoratedBoxTransition(decoration);
  }

  public static RelativePositionedTransitionRelativePositionedTransitionBuilder RelativePositionedTransition(AnimationI rect, SizeI size, WidgetI child) {
    return RelativePositionedTransitionRelativePositionedTransitionBuilder.relativePositionedTransitionRelativePositionedTransition(rect, size, child);
  }

  public static DecoratedSliverDecoratedSliverBuilder DecoratedSliver(DecorationI decoration) {
    return DecoratedSliverDecoratedSliverBuilder.decoratedSliverDecoratedSliver(decoration);
  }

  public static SliverListBuilderBuilder SliverList_builder(BiFunction<BuildContext, Integer, Widget> itemBuilder) {
    return SliverListBuilderBuilder.sliverListBuilder(itemBuilder);
  }
  public static SliverListSeparatedBuilder SliverList_separated(BiFunction<BuildContext, Integer, Widget> itemBuilder, BiFunction<BuildContext, Integer, Widget> separatorBuilder) {
    return SliverListSeparatedBuilder.sliverListSeparated(itemBuilder, separatorBuilder);
  }
  public static SliverListListBuilder SliverList_list(List<WidgetI> children) {
    return SliverListListBuilder.sliverListList(children);
  }

  public static SliverGridBuilderBuilder SliverGrid_builder(SliverGridDelegateI gridDelegate, BiFunction<BuildContext, Integer, Widget> itemBuilder) {
    return SliverGridBuilderBuilder.sliverGridBuilder(gridDelegate, itemBuilder);
  }
  public static SliverGridCountBuilder SliverGrid_count(int crossAxisCount) {
    return SliverGridCountBuilder.sliverGridCount(crossAxisCount);
  }
  public static SliverGridExtentBuilder SliverGrid_extent(double maxCrossAxisExtent) {
    return SliverGridExtentBuilder.sliverGridExtent(maxCrossAxisExtent);
  }
  public static SliverGridListBuilder SliverGrid_list(SliverGridDelegateI gridDelegate, List<WidgetI> children) {
    return SliverGridListBuilder.sliverGridList(gridDelegate, children);
  }

  public static SliverAnimatedOpacitySliverAnimatedOpacityBuilder SliverAnimatedOpacity() {
    return SliverAnimatedOpacitySliverAnimatedOpacityBuilder.sliverAnimatedOpacitySliverAnimatedOpacity();
  }

  public static PinnedHeaderSliverPinnedHeaderSliverBuilder PinnedHeaderSliver() {
    return PinnedHeaderSliverPinnedHeaderSliverBuilder.pinnedHeaderSliverPinnedHeaderSliver();
  }

  public static FocusTraversalGroupFocusTraversalGroupBuilder FocusTraversalGroup() {
    return FocusTraversalGroupFocusTraversalGroupBuilder.focusTraversalGroupFocusTraversalGroup();
  }

  public static SliverFadeTransitionSliverFadeTransitionBuilder SliverFadeTransition(AnimationI opacity) {
    return SliverFadeTransitionSliverFadeTransitionBuilder.sliverFadeTransitionSliverFadeTransition(opacity);
  }

  public static SliverFixedExtentListBuilderBuilder SliverFixedExtentList_builder(BiFunction<BuildContext, Integer, Widget> itemBuilder, double itemExtent) {
    return SliverFixedExtentListBuilderBuilder.sliverFixedExtentListBuilder(itemBuilder, itemExtent);
  }
  public static SliverFixedExtentListListBuilder SliverFixedExtentList_list(List<WidgetI> children, double itemExtent) {
    return SliverFixedExtentListListBuilder.sliverFixedExtentListList(children, itemExtent);
  }

  public static SliverPrototypeExtentListBuilderBuilder SliverPrototypeExtentList_builder(BiFunction<BuildContext, Integer, Widget> itemBuilder, WidgetI prototypeItem) {
    return SliverPrototypeExtentListBuilderBuilder.sliverPrototypeExtentListBuilder(itemBuilder, prototypeItem);
  }
  public static SliverPrototypeExtentListListBuilder SliverPrototypeExtentList_list(List<WidgetI> children, WidgetI prototypeItem) {
    return SliverPrototypeExtentListListBuilder.sliverPrototypeExtentListList(children, prototypeItem);
  }

  public static SliverResizingHeaderSliverResizingHeaderBuilder SliverResizingHeader() {
    return SliverResizingHeaderSliverResizingHeaderBuilder.sliverResizingHeaderSliverResizingHeader();
  }

  public static SliverFloatingHeaderSliverFloatingHeaderBuilder SliverFloatingHeader() {
    return SliverFloatingHeaderSliverFloatingHeaderBuilder.sliverFloatingHeaderSliverFloatingHeader();
  }

  public static SliverSemanticsSliverSemanticsBuilder SliverSemantics(WidgetI sliver) {
    return SliverSemanticsSliverSemanticsBuilder.sliverSemanticsSliverSemantics(sliver);
  }

  public static SliverAppBarSliverAppBarBuilder SliverAppBar() {
    return SliverAppBarSliverAppBarBuilder.sliverAppBarSliverAppBar();
  }
  public static SliverAppBarMediumBuilder SliverAppBar_medium() {
    return SliverAppBarMediumBuilder.sliverAppBarMedium();
  }
  public static SliverAppBarLargeBuilder SliverAppBar_large() {
    return SliverAppBarLargeBuilder.sliverAppBarLarge();
  }

  public static FadeInImageAssetNetworkBuilder FadeInImage_assetNetwork(String placeholder, String image) {
    return FadeInImageAssetNetworkBuilder.fadeInImageAssetNetwork(placeholder, image);
  }

  public static <T extends NativeObj> NavigatorPopHandlerNavigatorPopHandlerBuilder<T> NavigatorPopHandler() {
    return NavigatorPopHandlerNavigatorPopHandlerBuilder.navigatorPopHandlerNavigatorPopHandler();
  }

  public static RawImageRawImageBuilder RawImage() {
    return RawImageRawImageBuilder.rawImageRawImage();
  }

  public static StepperStepperBuilder Stepper(List<StepI> steps) {
    return StepperStepperBuilder.stepperStepper(steps);
  }

  public static StepStepBuilder Step(WidgetI title) {
    return StepStepBuilder.stepStep(title);
  }

  public static TabPageSelectorTabPageSelectorBuilder TabPageSelector() {
    return TabPageSelectorTabPageSelectorBuilder.tabPageSelectorTabPageSelector();
  }

  public static CarouselViewCarouselViewBuilder CarouselView() {
    return CarouselViewCarouselViewBuilder.carouselViewCarouselView();
  }
  public static CarouselViewBuilderBuilder CarouselView_builder() {
    return CarouselViewBuilderBuilder.carouselViewBuilder();
  }

  public static MergeableMaterialMergeableMaterialBuilder MergeableMaterial() {
    return MergeableMaterialMergeableMaterialBuilder.mergeableMaterialMergeableMaterial();
  }

  public static DesktopTextSelectionToolbarDesktopTextSelectionToolbarBuilder DesktopTextSelectionToolbar(OffsetI anchor, List<WidgetI> children) {
    return DesktopTextSelectionToolbarDesktopTextSelectionToolbarBuilder.desktopTextSelectionToolbarDesktopTextSelectionToolbar(anchor, children);
  }

  public static DesktopTextSelectionToolbarButtonDesktopTextSelectionToolbarButtonBuilder DesktopTextSelectionToolbarButton() {
    return DesktopTextSelectionToolbarButtonDesktopTextSelectionToolbarButtonBuilder.desktopTextSelectionToolbarButtonDesktopTextSelectionToolbarButton();
  }
  public static DesktopTextSelectionToolbarButtonTextBuilder DesktopTextSelectionToolbarButton_text(BuildContextI context) {
    return DesktopTextSelectionToolbarButtonTextBuilder.desktopTextSelectionToolbarButtonText(context);
  }

  public static TextSelectionToolbarTextSelectionToolbarBuilder TextSelectionToolbar(OffsetI anchorAbove, OffsetI anchorBelow) {
    return TextSelectionToolbarTextSelectionToolbarBuilder.textSelectionToolbarTextSelectionToolbar(anchorAbove, anchorBelow);
  }

  public static TextSelectionToolbarTextButtonTextSelectionToolbarTextButtonBuilder TextSelectionToolbarTextButton(WidgetI child, EdgeInsetsGeometryI padding) {
    return TextSelectionToolbarTextButtonTextSelectionToolbarTextButtonBuilder.textSelectionToolbarTextButtonTextSelectionToolbarTextButton(child, padding);
  }

  public static RefreshIndicatorRefreshIndicatorBuilder RefreshIndicator() {
    return RefreshIndicatorRefreshIndicatorBuilder.refreshIndicatorRefreshIndicator();
  }
  public static RefreshIndicatorAdaptiveBuilder RefreshIndicator_adaptive() {
    return RefreshIndicatorAdaptiveBuilder.refreshIndicatorAdaptive();
  }
  public static RefreshIndicatorNoSpinnerBuilder RefreshIndicator_noSpinner(Supplier<Future<Void>> onRefresh) {
    return RefreshIndicatorNoSpinnerBuilder.refreshIndicatorNoSpinner(onRefresh);
  }

  public static BackButtonListenerBackButtonListenerBuilder BackButtonListener(WidgetI child, Supplier<Future<Boolean>> onBackButtonPressed) {
    return BackButtonListenerBackButtonListenerBuilder.backButtonListenerBackButtonListener(child, onBackButtonPressed);
  }

  public static FocusableActionDetectorFocusableActionDetectorBuilder FocusableActionDetector() {
    return FocusableActionDetectorFocusableActionDetectorBuilder.focusableActionDetectorFocusableActionDetector();
  }

  public static HeroControllerScopeNoneBuilder HeroControllerScope_none(WidgetI child) {
    return HeroControllerScopeNoneBuilder.heroControllerScopeNone(child);
  }

  public static RawMagnifierRawMagnifierBuilder RawMagnifier() {
    return RawMagnifierRawMagnifierBuilder.rawMagnifierRawMagnifier();
  }

  public static RawScrollbarRawScrollbarBuilder RawScrollbar(WidgetI child) {
    return RawScrollbarRawScrollbarBuilder.rawScrollbarRawScrollbar(child);
  }

  public static RawChipRawChipBuilder RawChip() {
    return RawChipRawChipBuilder.rawChipRawChip();
  }

  public static <T extends NativeObj> CupertinoRadioCupertinoRadioBuilder<T> CupertinoRadio(NativeObj value) {
    return CupertinoRadioCupertinoRadioBuilder.cupertinoRadioCupertinoRadio(value);
  }

  public static CupertinoTextFormFieldRowCupertinoTextFormFieldRowBuilder CupertinoTextFormFieldRow() {
    return CupertinoTextFormFieldRowCupertinoTextFormFieldRowBuilder.cupertinoTextFormFieldRowCupertinoTextFormFieldRow();
  }

  public static SizedOverflowBoxSizedOverflowBoxBuilder SizedOverflowBox(SizeI size) {
    return SizedOverflowBoxSizedOverflowBoxBuilder.sizedOverflowBoxSizedOverflowBox(size);
  }

  public static CupertinoDynamicColorCupertinoDynamicColorBuilder CupertinoDynamicColor() {
    return CupertinoDynamicColorCupertinoDynamicColorBuilder.cupertinoDynamicColorCupertinoDynamicColor();
  }
  public static CupertinoDynamicColorWithBrightnessAndContrastBuilder CupertinoDynamicColor_withBrightnessAndContrast() {
    return CupertinoDynamicColorWithBrightnessAndContrastBuilder.cupertinoDynamicColorWithBrightnessAndContrast();
  }
  public static CupertinoDynamicColorWithBrightnessBuilder CupertinoDynamicColor_withBrightness() {
    return CupertinoDynamicColorWithBrightnessBuilder.cupertinoDynamicColorWithBrightness();
  }

  public static TableRowTableRowBuilder TableRow() {
    return TableRowTableRowBuilder.tableRowTableRow();
  }

  public static CupertinoIconThemeDataCupertinoIconThemeDataBuilder CupertinoIconThemeData() {
    return CupertinoIconThemeDataCupertinoIconThemeDataBuilder.cupertinoIconThemeDataCupertinoIconThemeData();
  }

  public static NestedScrollViewNestedScrollViewBuilder NestedScrollView() {
    return NestedScrollViewNestedScrollViewBuilder.nestedScrollViewNestedScrollView();
  }

  public static AnimatedPhysicalModelAnimatedPhysicalModelBuilder AnimatedPhysicalModel(WidgetI child) {
    return AnimatedPhysicalModelAnimatedPhysicalModelBuilder.animatedPhysicalModelAnimatedPhysicalModel(child);
  }

  public static CupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbarBuilder CupertinoDesktopTextSelectionToolbar(OffsetI anchor, List<WidgetI> children) {
    return CupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbarBuilder.cupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbar(anchor, children);
  }

  public static CupertinoFocusHaloWithRectBuilder CupertinoFocusHalo_withRect(WidgetI child) {
    return CupertinoFocusHaloWithRectBuilder.cupertinoFocusHaloWithRect(child);
  }
  public static CupertinoFocusHaloWithRRectBuilder CupertinoFocusHalo_withRRect(WidgetI child, BorderRadiusGeometryI borderRadius) {
    return CupertinoFocusHaloWithRRectBuilder.cupertinoFocusHaloWithRRect(child, borderRadius);
  }
  public static CupertinoFocusHaloWithRoundedSuperellipseBuilder CupertinoFocusHalo_withRoundedSuperellipse(WidgetI child, BorderRadiusGeometryI borderRadius) {
    return CupertinoFocusHaloWithRoundedSuperellipseBuilder.cupertinoFocusHaloWithRoundedSuperellipse(child, borderRadius);
  }

  public static CupertinoLinearActivityIndicatorCupertinoLinearActivityIndicatorBuilder CupertinoLinearActivityIndicator(double progress) {
    return CupertinoLinearActivityIndicatorCupertinoLinearActivityIndicatorBuilder.cupertinoLinearActivityIndicatorCupertinoLinearActivityIndicator(progress);
  }

  public static CupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColorBuilder CupertinoPageScaffoldBackgroundColor(WidgetI child, ColorI color) {
    return CupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColorBuilder.cupertinoPageScaffoldBackgroundColorCupertinoPageScaffoldBackgroundColor(child, color);
  }

  public static CupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlayBuilder CupertinoPickerDefaultSelectionOverlay() {
    return CupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlayBuilder.cupertinoPickerDefaultSelectionOverlayCupertinoPickerDefaultSelectionOverlay();
  }

  public static CupertinoUserInterfaceLevelCupertinoUserInterfaceLevelBuilder CupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData data, WidgetI child) {
    return CupertinoUserInterfaceLevelCupertinoUserInterfaceLevelBuilder.cupertinoUserInterfaceLevelCupertinoUserInterfaceLevel(data, child);
  }

  public static DisableWidgetInspectorScopeDisableWidgetInspectorScopeBuilder DisableWidgetInspectorScope(WidgetI child) {
    return DisableWidgetInspectorScopeDisableWidgetInspectorScopeBuilder.disableWidgetInspectorScopeDisableWidgetInspectorScope(child);
  }

  public static DragBoundaryDragBoundaryBuilder DragBoundary(WidgetI child) {
    return DragBoundaryDragBoundaryBuilder.dragBoundaryDragBoundary(child);
  }

  public static DropdownButtonHideUnderlineDropdownButtonHideUnderlineBuilder DropdownButtonHideUnderline(WidgetI child) {
    return DropdownButtonHideUnderlineDropdownButtonHideUnderlineBuilder.dropdownButtonHideUnderlineDropdownButtonHideUnderline(child);
  }

  public static EnableWidgetInspectorScopeEnableWidgetInspectorScopeBuilder EnableWidgetInspectorScope(WidgetI child) {
    return EnableWidgetInspectorScopeEnableWidgetInspectorScopeBuilder.enableWidgetInspectorScopeEnableWidgetInspectorScope(child);
  }

  public static FlexibleSpaceBarSettingsFlexibleSpaceBarSettingsBuilder FlexibleSpaceBarSettings(double toolbarOpacity, double minExtent, double maxExtent, double currentExtent, WidgetI child) {
    return FlexibleSpaceBarSettingsFlexibleSpaceBarSettingsBuilder.flexibleSpaceBarSettingsFlexibleSpaceBarSettings(toolbarOpacity, minExtent, maxExtent, currentExtent, child);
  }

  public static DeviceOrientationBuilderDeviceOrientationBuilderBuilder DeviceOrientationBuilder(BiFunction<BuildContext, Orientation, Widget> builder) {
    return DeviceOrientationBuilderDeviceOrientationBuilderBuilder.deviceOrientationBuilderDeviceOrientationBuilder(builder);
  }

  public static KeyedSubtreeKeyedSubtreeBuilder KeyedSubtree(WidgetI child) {
    return KeyedSubtreeKeyedSubtreeBuilder.keyedSubtreeKeyedSubtree(child);
  }
  public static KeyedSubtreeWrapBuilder KeyedSubtree_wrap(WidgetI child, int childIndex) {
    return KeyedSubtreeWrapBuilder.keyedSubtreeWrap(child, childIndex);
  }

  public static LicensePageLicensePageBuilder LicensePage() {
    return LicensePageLicensePageBuilder.licensePageLicensePage();
  }

  public static <T extends NativeObj> LongPressDraggableLongPressDraggableBuilder<T> LongPressDraggable(WidgetI child, WidgetI feedback) {
    return LongPressDraggableLongPressDraggableBuilder.longPressDraggableLongPressDraggable(child, feedback);
  }

  public static MenuAcceleratorCallbackBindingMenuAcceleratorCallbackBindingBuilder MenuAcceleratorCallbackBinding() {
    return MenuAcceleratorCallbackBindingMenuAcceleratorCallbackBindingBuilder.menuAcceleratorCallbackBindingMenuAcceleratorCallbackBinding();
  }

  public static PerformanceOverlayPerformanceOverlayBuilder PerformanceOverlay() {
    return PerformanceOverlayPerformanceOverlayBuilder.performanceOverlayPerformanceOverlay();
  }
  public static PerformanceOverlayAllEnabledBuilder PerformanceOverlay_allEnabled() {
    return PerformanceOverlayAllEnabledBuilder.performanceOverlayAllEnabled();
  }

  public static <T extends NativeObj> PopScopePopScopeBuilder<T> PopScope(WidgetI child) {
    return PopScopePopScopeBuilder.popScopePopScope(child);
  }

  public static SelectionContainerDisabledBuilder SelectionContainer_disabled(WidgetI child) {
    return SelectionContainerDisabledBuilder.selectionContainerDisabled(child);
  }

  public static SensitiveContentSensitiveContentBuilder SensitiveContent(ContentSensitivity sensitivity, WidgetI child) {
    return SensitiveContentSensitiveContentBuilder.sensitiveContentSensitiveContent(sensitivity, child);
  }

  public static ShortcutRegistrarShortcutRegistrarBuilder ShortcutRegistrar(WidgetI child) {
    return ShortcutRegistrarShortcutRegistrarBuilder.shortcutRegistrarShortcutRegistrar(child);
  }

  public static StretchEffectStretchEffectBuilder StretchEffect() {
    return StretchEffectStretchEffectBuilder.stretchEffectStretchEffect();
  }

  public static TooltipVisibilityTooltipVisibilityBuilder TooltipVisibility(boolean visible, WidgetI child) {
    return TooltipVisibilityTooltipVisibilityBuilder.tooltipVisibilityTooltipVisibility(visible, child);
  }

  public static BackdropGroupBackdropGroupBuilder BackdropGroup(WidgetI child) {
    return BackdropGroupBackdropGroupBuilder.backdropGroupBackdropGroup(child);
  }

  public static BottomNavigationBarBottomNavigationBarBuilder BottomNavigationBar(List<BottomNavigationBarItemI> items) {
    return BottomNavigationBarBottomNavigationBarBuilder.bottomNavigationBarBottomNavigationBar(items);
  }

  public static ClipPathClipPathBuilder ClipPath() {
    return ClipPathClipPathBuilder.clipPathClipPath();
  }

  public static CupertinoMagnifierCupertinoMagnifierBuilder CupertinoMagnifier() {
    return CupertinoMagnifierCupertinoMagnifierBuilder.cupertinoMagnifierCupertinoMagnifier();
  }

  public static GlowingOverscrollIndicatorGlowingOverscrollIndicatorBuilder GlowingOverscrollIndicator() {
    return GlowingOverscrollIndicatorGlowingOverscrollIndicatorBuilder.glowingOverscrollIndicatorGlowingOverscrollIndicator();
  }

  public static MagnifierMagnifierBuilder Magnifier() {
    return MagnifierMagnifierBuilder.magnifierMagnifier();
  }

  public static MaterialBannerThemeMaterialBannerThemeBuilder MaterialBannerTheme() {
    return MaterialBannerThemeMaterialBannerThemeBuilder.materialBannerThemeMaterialBannerTheme();
  }

  public static OverlayOverlayBuilder Overlay() {
    return OverlayOverlayBuilder.overlayOverlay();
  }

  public static SliverClipRRectSliverClipRRectBuilder SliverClipRRect(WidgetI sliver) {
    return SliverClipRRectSliverClipRRectBuilder.sliverClipRRectSliverClipRRect(sliver);
  }

  public static SliverClipRectSliverClipRectBuilder SliverClipRect(WidgetI sliver) {
    return SliverClipRectSliverClipRectBuilder.sliverClipRectSliverClipRect(sliver);
  }

  public static TableRowInkWellTableRowInkWellBuilder TableRowInkWell() {
    return TableRowInkWellTableRowInkWellBuilder.tableRowInkWellTableRowInkWell();
  }

  public static UnmanagedRestorationScopeUnmanagedRestorationScopeBuilder UnmanagedRestorationScope(WidgetI child) {
    return UnmanagedRestorationScopeUnmanagedRestorationScopeBuilder.unmanagedRestorationScopeUnmanagedRestorationScope(child);
  }

  public static CupertinoMenuDividerCupertinoMenuDividerBuilder CupertinoMenuDivider() {
    return CupertinoMenuDividerCupertinoMenuDividerBuilder.cupertinoMenuDividerCupertinoMenuDivider();
  }

  public static CupertinoTextSelectionToolbarCupertinoTextSelectionToolbarBuilder CupertinoTextSelectionToolbar(OffsetI anchorAbove, OffsetI anchorBelow, List<WidgetI> children) {
    return CupertinoTextSelectionToolbarCupertinoTextSelectionToolbarBuilder.cupertinoTextSelectionToolbarCupertinoTextSelectionToolbar(anchorAbove, anchorBelow, children);
  }

  public static OffstageOffstageBuilder Offstage() {
    return OffstageOffstageBuilder.offstageOffstage();
  }

  public static CupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButtonBuilder CupertinoTextSelectionToolbarButton() {
    return CupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButtonBuilder.cupertinoTextSelectionToolbarButtonCupertinoTextSelectionToolbarButton();
  }
  public static CupertinoTextSelectionToolbarButtonTextBuilder CupertinoTextSelectionToolbarButton_text() {
    return CupertinoTextSelectionToolbarButtonTextBuilder.cupertinoTextSelectionToolbarButtonText();
  }
  public static CupertinoTextSelectionToolbarButtonButtonItemBuilder CupertinoTextSelectionToolbarButton_buttonItem(ContextMenuButtonItemI buttonItem) {
    return CupertinoTextSelectionToolbarButtonButtonItemBuilder.cupertinoTextSelectionToolbarButtonButtonItem(buttonItem);
  }

  public static ContextMenuButtonItemContextMenuButtonItemBuilder ContextMenuButtonItem() {
    return ContextMenuButtonItemContextMenuButtonItemBuilder.contextMenuButtonItemContextMenuButtonItem();
  }

  public static CupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButtonBuilder CupertinoDesktopTextSelectionToolbarButton() {
    return CupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButtonBuilder.cupertinoDesktopTextSelectionToolbarButtonCupertinoDesktopTextSelectionToolbarButton();
  }
  public static CupertinoDesktopTextSelectionToolbarButtonTextBuilder CupertinoDesktopTextSelectionToolbarButton_text() {
    return CupertinoDesktopTextSelectionToolbarButtonTextBuilder.cupertinoDesktopTextSelectionToolbarButtonText();
  }
  public static CupertinoDesktopTextSelectionToolbarButtonButtonItemBuilder CupertinoDesktopTextSelectionToolbarButton_buttonItem(ContextMenuButtonItemI buttonItem) {
    return CupertinoDesktopTextSelectionToolbarButtonButtonItemBuilder.cupertinoDesktopTextSelectionToolbarButtonButtonItem(buttonItem);
  }

  public static CupertinoMenuItemCupertinoMenuItemBuilder CupertinoMenuItem(WidgetI child) {
    return CupertinoMenuItemCupertinoMenuItemBuilder.cupertinoMenuItemCupertinoMenuItem(child);
  }

  public static CustomPaintCustomPaintBuilder CustomPaint() {
    return CustomPaintCustomPaintBuilder.customPaintCustomPaint();
  }

  public static InputDecorationThemeInputDecorationThemeBuilder InputDecorationTheme() {
    return InputDecorationThemeInputDecorationThemeBuilder.inputDecorationThemeInputDecorationTheme();
  }

  public static ListTileThemeListTileThemeBuilder ListTileTheme() {
    return ListTileThemeListTileThemeBuilder.listTileThemeListTileTheme();
  }

  public static RawGestureDetectorRawGestureDetectorBuilder RawGestureDetector() {
    return RawGestureDetectorRawGestureDetectorBuilder.rawGestureDetectorRawGestureDetector();
  }

  public static CupertinoMenuAnchorCupertinoMenuAnchorBuilder CupertinoMenuAnchor() {
    return CupertinoMenuAnchorCupertinoMenuAnchorBuilder.cupertinoMenuAnchorCupertinoMenuAnchor();
  }

  public static <T extends NativeObj> DropdownButtonFormFieldDropdownButtonFormFieldBuilder<T> DropdownButtonFormField() {
    return DropdownButtonFormFieldDropdownButtonFormFieldBuilder.dropdownButtonFormFieldDropdownButtonFormField();
  }

  public static SliverReorderableListSliverReorderableListBuilder SliverReorderableList(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return SliverReorderableListSliverReorderableListBuilder.sliverReorderableListSliverReorderableList(itemBuilder, itemCount);
  }

  public static ReorderableListReorderableListBuilder ReorderableList(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return ReorderableListReorderableListBuilder.reorderableListReorderableList(itemBuilder, itemCount);
  }

  public static ReorderableListViewReorderableListViewBuilder ReorderableListView(List<WidgetI> children) {
    return ReorderableListViewReorderableListViewBuilder.reorderableListViewReorderableListView(children);
  }
  public static ReorderableListViewBuilderBuilder ReorderableListView_builder(BiFunction<BuildContext, Integer, Widget> itemBuilder, int itemCount) {
    return ReorderableListViewBuilderBuilder.reorderableListViewBuilder(itemBuilder, itemCount);
  }

  public static AnimatedListAnimatedListBuilder AnimatedList(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder) {
    return AnimatedListAnimatedListBuilder.animatedListAnimatedList(itemBuilder);
  }
  public static AnimatedListSeparatedBuilder AnimatedList_separated(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, TriFunction<BuildContext, Integer, Animation, Widget> separatorBuilder, TriFunction<BuildContext, Integer, Animation, Widget> removedSeparatorBuilder) {
    return AnimatedListSeparatedBuilder.animatedListSeparated(itemBuilder, separatorBuilder, removedSeparatorBuilder);
  }

  public static SliverAnimatedListSliverAnimatedListBuilder SliverAnimatedList(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder) {
    return SliverAnimatedListSliverAnimatedListBuilder.sliverAnimatedListSliverAnimatedList(itemBuilder);
  }

  public static RawTooltipRawTooltipBuilder RawTooltip() {
    return RawTooltipRawTooltipBuilder.rawTooltipRawTooltip();
  }

  public static TextSelectionGestureDetectorTextSelectionGestureDetectorBuilder TextSelectionGestureDetector() {
    return TextSelectionGestureDetectorTextSelectionGestureDetectorBuilder.textSelectionGestureDetectorTextSelectionGestureDetector();
  }

  public static ActivateIntentActivateIntentBuilder ActivateIntent() {
    return ActivateIntentActivateIntentBuilder.activateIntentActivateIntent();
  }

  public static <T extends Intent> CallbackActionCallbackActionBuilder<T> CallbackAction(Function<NativeObj, NativeObj> onInvoke) {
    return CallbackActionCallbackActionBuilder.callbackActionCallbackAction(onInvoke);
  }

  public static ActionListenerActionListenerBuilder ActionListener(Consumer<Action> listener, ActionI action, WidgetI child) {
    return ActionListenerActionListenerBuilder.actionListenerActionListener(listener, action, child);
  }

  public static TextSelectionToolbarAnchorsTextSelectionToolbarAnchorsBuilder TextSelectionToolbarAnchors(OffsetI primaryAnchor) {
    return TextSelectionToolbarAnchorsTextSelectionToolbarAnchorsBuilder.textSelectionToolbarAnchorsTextSelectionToolbarAnchors(primaryAnchor);
  }

  public static CupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbarBuilder CupertinoAdaptiveTextSelectionToolbar() {
    return CupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbarBuilder.cupertinoAdaptiveTextSelectionToolbarCupertinoAdaptiveTextSelectionToolbar();
  }
  public static CupertinoAdaptiveTextSelectionToolbarButtonItemsBuilder CupertinoAdaptiveTextSelectionToolbar_buttonItems() {
    return CupertinoAdaptiveTextSelectionToolbarButtonItemsBuilder.cupertinoAdaptiveTextSelectionToolbarButtonItems();
  }
  public static CupertinoAdaptiveTextSelectionToolbarEditableBuilder CupertinoAdaptiveTextSelectionToolbar_editable(ClipboardStatus clipboardStatus) {
    return CupertinoAdaptiveTextSelectionToolbarEditableBuilder.cupertinoAdaptiveTextSelectionToolbarEditable(clipboardStatus);
  }

  public static SpellCheckSuggestionsToolbarSpellCheckSuggestionsToolbarBuilder SpellCheckSuggestionsToolbar(OffsetI anchor, List<ContextMenuButtonItemI> buttonItems) {
    return SpellCheckSuggestionsToolbarSpellCheckSuggestionsToolbarBuilder.spellCheckSuggestionsToolbarSpellCheckSuggestionsToolbar(anchor, buttonItems);
  }

  public static SliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCountBuilder SliverGridDelegateWithFixedCrossAxisCount(int crossAxisCount) {
    return SliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCountBuilder.sliverGridDelegateWithFixedCrossAxisCountSliverGridDelegateWithFixedCrossAxisCount(crossAxisCount);
  }

  public static SliverAnimatedGridSliverAnimatedGridBuilder SliverAnimatedGrid(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, SliverGridDelegateI gridDelegate) {
    return SliverAnimatedGridSliverAnimatedGridBuilder.sliverAnimatedGridSliverAnimatedGrid(itemBuilder, gridDelegate);
  }

  public static AnimatedGridAnimatedGridBuilder AnimatedGrid(TriFunction<BuildContext, Integer, Animation, Widget> itemBuilder, SliverGridDelegateI gridDelegate) {
    return AnimatedGridAnimatedGridBuilder.animatedGridAnimatedGrid(itemBuilder, gridDelegate);
  }

  public static ButtonBarThemeButtonBarThemeBuilder ButtonBarTheme(ButtonBarThemeDataI data, WidgetI child) {
    return ButtonBarThemeButtonBarThemeBuilder.buttonBarThemeButtonBarTheme(data, child);
  }

  public static DesktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegateBuilder DesktopTextSelectionToolbarLayoutDelegate(OffsetI anchor) {
    return DesktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegateBuilder.desktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegate(anchor);
  }

  public static CustomSingleChildLayoutCustomSingleChildLayoutBuilder CustomSingleChildLayout(SingleChildLayoutDelegateI delegate) {
    return CustomSingleChildLayoutCustomSingleChildLayoutBuilder.customSingleChildLayoutCustomSingleChildLayout(delegate);
  }

  public static NumericFocusOrderNumericFocusOrderBuilder NumericFocusOrder(double order) {
    return NumericFocusOrderNumericFocusOrderBuilder.numericFocusOrderNumericFocusOrder(order);
  }

  public static FocusTraversalOrderFocusTraversalOrderBuilder FocusTraversalOrder(FocusOrderI order, WidgetI child) {
    return FocusTraversalOrderFocusTraversalOrderBuilder.focusTraversalOrderFocusTraversalOrder(order, child);
  }

  /** Creates an {@code Animation<Offset>} that interpolates from {@code begin} to {@code end}
   *  driven by {@code parent}. Web-only; see {@link OffsetAnimation}. */
  public static OffsetAnimation OffsetTween(OffsetI begin, OffsetI end, AnimationI parent) {
    return OffsetAnimation.create(begin.build(), end.build(), parent.build());
  }
}
