package dev.equo.ewt;
import dev.equo.ewt.util.*;
import dev.equo.ewt.web.EwtNode;
import java.util.*;
import java.util.function.*;
public class SerializingWidgetConstructors implements WidgetConstructors {
  private int nextId = 1;
  private int nextCallbackId = 1;
  private final Map<Integer, EwtNode> byId = new HashMap<>();
  public Map<Integer, EwtNode> nodes() { return byId; }
  private final Map<Integer, Object> callbacks = new HashMap<>();
  public Map<Integer, Object> callbacks() { return callbacks; }
  final Map<Integer, Function<BuildContext, Widget>> deferredStateless = new java.util.LinkedHashMap<>();
  final Map<Integer, Supplier<State>> deferredStateful = new java.util.LinkedHashMap<>();
  public EwtNode rootNode(int rootWidgetId) { EwtNode n = byId.get(rootWidgetId);
    if (n == null) throw new IllegalStateException("No recorded node for id " + rootWidgetId); return n; }
  private void record(int id, String type, Map<String,Object> p) { byId.put(id, new EwtNode(id, type, p, java.util.List.of())); }
  public int recordAccessor(String type, int receiverId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    EwtNode recv = byId.get(receiverId);
    if (recv != null) p.put("receiver", recv);
    record(id, type, p);
    return id;
  }
  // java-11 split: no arena to release (foreign-free serializer); no-op close for AutoCloseable callers.
  public void close() {}
  @Override
  public int textStyleTextStyle(Optional<Boolean> inherit, Optional<Color> color, Optional<Color> backgroundColor, OptionalDouble fontSize, Optional<FontWeight> fontWeight, Optional<FontStyle> fontStyle, OptionalDouble letterSpacing, OptionalDouble wordSpacing, Optional<TextBaseline> textBaseline, OptionalDouble height, Optional<TextLeadingDistribution> leadingDistribution, Optional<List<Shadow>> shadows, Optional<TextDecoration> decoration, Optional<Color> decorationColor, Optional<TextDecorationStyle> decorationStyle, OptionalDouble decorationThickness, Optional<String> debugLabel, Optional<String> fontFamily, Optional<List<String>> fontFamilyFallback, Optional<String> _package, Optional<TextOverflow> overflow) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    inherit.ifPresent(v -> p.put("inherit", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (fontSize.isPresent()) { p.put("fontSize", fontSize.getAsDouble()); }
    fontWeight.ifPresent(v -> p.put("fontWeight", byId.get(v.getId())));
    fontStyle.ifPresent(v -> p.put("fontStyle", v.ordinal()));
    if (letterSpacing.isPresent()) { p.put("letterSpacing", letterSpacing.getAsDouble()); }
    if (wordSpacing.isPresent()) { p.put("wordSpacing", wordSpacing.getAsDouble()); }
    textBaseline.ifPresent(v -> p.put("textBaseline", v.ordinal()));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    leadingDistribution.ifPresent(v -> p.put("leadingDistribution", v.ordinal()));
    shadows.ifPresent(v -> p.put("shadows", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    decorationColor.ifPresent(v -> p.put("decorationColor", byId.get(v.getId())));
    decorationStyle.ifPresent(v -> p.put("decorationStyle", v.ordinal()));
    if (decorationThickness.isPresent()) { p.put("decorationThickness", decorationThickness.getAsDouble()); }
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    fontFamily.ifPresent(v -> p.put("fontFamily", v));
    fontFamilyFallback.ifPresent(v -> p.put("fontFamilyFallback", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    _package.ifPresent(v -> p.put("package", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    record(id, "textStyleTextStyle", p);
    return id;
  }
  @Override
  public int textStyleLerp(TextStyle a, TextStyle b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "textStyleLerp", p);
    return id;
  }

  @Override
  public int colorColor(int value) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    record(id, "colorColor", p);
    return id;
  }
  @Override
  public int colorFrom(double alpha, double red, double green, double blue, Optional<ColorSpace> colorSpace) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("alpha", alpha);
    p.put("red", red);
    p.put("green", green);
    p.put("blue", blue);
    colorSpace.ifPresent(v -> p.put("colorSpace", v.ordinal()));
    record(id, "colorFrom", p);
    return id;
  }
  @Override
  public int colorFromARGB(int a, int r, int g, int b) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", a);
    p.put("r", r);
    p.put("g", g);
    p.put("b", b);
    record(id, "colorFromARGB", p);
    return id;
  }
  @Override
  public int colorFromRGBO(int r, int g, int b, double opacity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("r", r);
    p.put("g", g);
    p.put("b", b);
    p.put("opacity", opacity);
    record(id, "colorFromRGBO", p);
    return id;
  }
  @Override
  public int colorLerp(Color x, Color y, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("x", byId.get(x.getId()));
    p.put("y", byId.get(y.getId()));
    p.put("t", t);
    record(id, "colorLerp", p);
    return id;
  }
  @Override
  public int colorAlphaBlend(Color foreground, Color background) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("foreground", byId.get(foreground.getId()));
    p.put("background", byId.get(background.getId()));
    record(id, "colorAlphaBlend", p);
    return id;
  }
  @Override
  public int colorGetAlphaFromOpacity(double opacity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("opacity", opacity);
    record(id, "colorGetAlphaFromOpacity", p);
    return id;
  }

  @Override
  public int offsetOffset(double dx, double dy) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("dx", dx);
    p.put("dy", dy);
    record(id, "offsetOffset", p);
    return id;
  }
  @Override
  public int offsetFromDirection(double direction, OptionalDouble distance) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("direction", direction);
    if (distance.isPresent()) { p.put("distance", distance.getAsDouble()); }
    record(id, "offsetFromDirection", p);
    return id;
  }
  @Override
  public int offsetLerp(Offset a, Offset b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "offsetLerp", p);
    return id;
  }
  @Override
  public double offsetDx(Offset self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "offsetDx", p);
    return id;
  }
  @Override
  public double offsetDy(Offset self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "offsetDy", p);
    return id;
  }

  @Override
  public int dateTimeDateTime(int year, OptionalInt month, OptionalInt day, OptionalInt hour, OptionalInt minute, OptionalInt second, OptionalInt millisecond, OptionalInt microsecond) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("year", year);
    if (month.isPresent()) { p.put("month", month.getAsInt()); }
    if (day.isPresent()) { p.put("day", day.getAsInt()); }
    if (hour.isPresent()) { p.put("hour", hour.getAsInt()); }
    if (minute.isPresent()) { p.put("minute", minute.getAsInt()); }
    if (second.isPresent()) { p.put("second", second.getAsInt()); }
    if (millisecond.isPresent()) { p.put("millisecond", millisecond.getAsInt()); }
    if (microsecond.isPresent()) { p.put("microsecond", microsecond.getAsInt()); }
    record(id, "dateTimeDateTime", p);
    return id;
  }
  @Override
  public int dateTimeUtc(int year, OptionalInt month, OptionalInt day, OptionalInt hour, OptionalInt minute, OptionalInt second, OptionalInt millisecond, OptionalInt microsecond) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("year", year);
    if (month.isPresent()) { p.put("month", month.getAsInt()); }
    if (day.isPresent()) { p.put("day", day.getAsInt()); }
    if (hour.isPresent()) { p.put("hour", hour.getAsInt()); }
    if (minute.isPresent()) { p.put("minute", minute.getAsInt()); }
    if (second.isPresent()) { p.put("second", second.getAsInt()); }
    if (millisecond.isPresent()) { p.put("millisecond", millisecond.getAsInt()); }
    if (microsecond.isPresent()) { p.put("microsecond", microsecond.getAsInt()); }
    record(id, "dateTimeUtc", p);
    return id;
  }
  @Override
  public int dateTimeNow() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "dateTimeNow", p);
    return id;
  }
  @Override
  public int dateTimeTimestamp() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "dateTimeTimestamp", p);
    return id;
  }
  @Override
  public int dateTimeFromMillisecondsSinceEpoch(int millisecondsSinceEpoch, Optional<Boolean> isUtc) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("millisecondsSinceEpoch", millisecondsSinceEpoch);
    isUtc.ifPresent(v -> p.put("isUtc", v));
    record(id, "dateTimeFromMillisecondsSinceEpoch", p);
    return id;
  }
  @Override
  public int dateTimeFromMicrosecondsSinceEpoch(int microsecondsSinceEpoch, Optional<Boolean> isUtc) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("microsecondsSinceEpoch", microsecondsSinceEpoch);
    isUtc.ifPresent(v -> p.put("isUtc", v));
    record(id, "dateTimeFromMicrosecondsSinceEpoch", p);
    return id;
  }
  @Override
  public int dateTimeParse(String formattedString) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("formattedString", formattedString);
    record(id, "dateTimeParse", p);
    return id;
  }
  @Override
  public int dateTimeTryParse(String formattedString) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("formattedString", formattedString);
    record(id, "dateTimeTryParse", p);
    return id;
  }
  @Override
  public int dateTimeYear(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeYear", p);
    return id;
  }
  @Override
  public int dateTimeMonth(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeMonth", p);
    return id;
  }
  @Override
  public int dateTimeDay(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeDay", p);
    return id;
  }
  @Override
  public int dateTimeHour(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeHour", p);
    return id;
  }
  @Override
  public int dateTimeMinute(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeMinute", p);
    return id;
  }
  @Override
  public int dateTimeSecond(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeSecond", p);
    return id;
  }
  @Override
  public int dateTimeMillisecondsSinceEpoch(DateTime self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dateTimeMillisecondsSinceEpoch", p);
    return id;
  }

  @Override
  public int iconIcon(IconData icon, OptionalDouble size, OptionalDouble fill, OptionalDouble weight, OptionalDouble grade, OptionalDouble opticalSize, Optional<Color> color, Optional<List<Shadow>> shadows, Optional<String> semanticLabel, Optional<TextDirection> textDirection, Optional<Boolean> applyTextScaling, Optional<BlendMode> blendMode, Optional<FontWeight> fontWeight) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("icon", byId.get(icon.getId()));
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (fill.isPresent()) { p.put("fill", fill.getAsDouble()); }
    if (weight.isPresent()) { p.put("weight", weight.getAsDouble()); }
    if (grade.isPresent()) { p.put("grade", grade.getAsDouble()); }
    if (opticalSize.isPresent()) { p.put("opticalSize", opticalSize.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadows.ifPresent(v -> p.put("shadows", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    applyTextScaling.ifPresent(v -> p.put("applyTextScaling", v));
    blendMode.ifPresent(v -> p.put("blendMode", v.ordinal()));
    fontWeight.ifPresent(v -> p.put("fontWeight", byId.get(v.getId())));
    record(id, "iconIcon", p);
    return id;
  }

  @Override
  public int timeOfDayTimeOfDay(int hour, int minute) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("hour", hour);
    p.put("minute", minute);
    record(id, "timeOfDayTimeOfDay", p);
    return id;
  }
  @Override
  public int timeOfDayFromDateTime(DateTime time) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("time", byId.get(time.getId()));
    record(id, "timeOfDayFromDateTime", p);
    return id;
  }
  @Override
  public int timeOfDayNow() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "timeOfDayNow", p);
    return id;
  }

  @Override
  public int fontWeightFontWeight(int value) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    record(id, "fontWeightFontWeight", p);
    return id;
  }
  @Override
  public int fontWeightLerp(FontWeight a, FontWeight b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "fontWeightLerp", p);
    return id;
  }

  @Override
  public int shadowShadow(Optional<Color> color, Optional<Offset> offset, OptionalDouble blurRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    if (blurRadius.isPresent()) { p.put("blurRadius", blurRadius.getAsDouble()); }
    record(id, "shadowShadow", p);
    return id;
  }
  @Override
  public double shadowConvertRadiusToSigma(double radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("radius", radius);
    record(id, "shadowConvertRadiusToSigma", p);
    return id;
  }
  @Override
  public int shadowLerp(Shadow a, Shadow b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "shadowLerp", p);
    return id;
  }

  @Override
  public int textDecorationCombine(List<TextDecoration> decorations) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("decorations", decorations.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "textDecorationCombine", p);
    return id;
  }
  @Override
  public int textDecorationNone() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "textDecorationNone", p);
    return id;
  }
  @Override
  public int textDecorationUnderline() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "textDecorationUnderline", p);
    return id;
  }
  @Override
  public int textDecorationOverline() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "textDecorationOverline", p);
    return id;
  }
  @Override
  public int textDecorationLineThrough() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "textDecorationLineThrough", p);
    return id;
  }

  @Override
  public int iconDataIconData(int codePoint, Optional<String> fontFamily, Optional<String> fontPackage, Optional<Boolean> matchTextDirection, Optional<List<String>> fontFamilyFallback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("codePoint", codePoint);
    fontFamily.ifPresent(v -> p.put("fontFamily", v));
    fontPackage.ifPresent(v -> p.put("fontPackage", v));
    matchTextDirection.ifPresent(v -> p.put("matchTextDirection", v));
    fontFamilyFallback.ifPresent(v -> p.put("fontFamilyFallback", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    record(id, "iconDataIconData", p);
    return id;
  }

  @Override
  public int textText(String data, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalDouble textScaleFactor, OptionalInt maxLines, Optional<String> semanticsLabel, Optional<String> semanticsIdentifier, Optional<TextWidthBasis> textWidthBasis, Optional<Hyphens> hyphens, Optional<Color> selectionColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", data);
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (textScaleFactor.isPresent()) { p.put("textScaleFactor", textScaleFactor.getAsDouble()); }
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsIdentifier.ifPresent(v -> p.put("semanticsIdentifier", v));
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    hyphens.ifPresent(v -> p.put("hyphens", v.ordinal()));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    record(id, "textText", p);
    return id;
  }
  @Override
  public int textRich(InlineSpan textSpan, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalDouble textScaleFactor, OptionalInt maxLines, Optional<String> semanticsLabel, Optional<String> semanticsIdentifier, Optional<TextWidthBasis> textWidthBasis, Optional<Hyphens> hyphens, Optional<Color> selectionColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("textSpan", byId.get(textSpan.getId()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (textScaleFactor.isPresent()) { p.put("textScaleFactor", textScaleFactor.getAsDouble()); }
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsIdentifier.ifPresent(v -> p.put("semanticsIdentifier", v));
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    hyphens.ifPresent(v -> p.put("hyphens", v.ordinal()));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    record(id, "textRich", p);
    return id;
  }

  @Override
  public int textSpanTextSpan(Optional<String> text, Optional<List<InlineSpan>> children, Optional<TextStyle> style, Optional<Consumer<PointerEnterEvent>> onEnter, Optional<Consumer<PointerExitEvent>> onExit, Optional<String> semanticsLabel, Optional<String> semanticsIdentifier, Optional<Boolean> spellOut) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    text.ifPresent(v -> p.put("text", v));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    if (onEnter != null) { p.put("onEnter", nextCallbackId++); }
    if (onExit != null) { p.put("onExit", nextCallbackId++); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsIdentifier.ifPresent(v -> p.put("semanticsIdentifier", v));
    spellOut.ifPresent(v -> p.put("spellOut", v));
    record(id, "textSpanTextSpan", p);
    return id;
  }

  @Override
  public int pointerEnterEventPointerEnterEvent(OptionalInt viewId, Optional<Duration> timeStamp, OptionalInt pointer, Optional<PointerDeviceKind> kind, OptionalInt device, Optional<Offset> position, Optional<Offset> delta, OptionalInt buttons, Optional<Boolean> obscured, OptionalDouble pressureMin, OptionalDouble pressureMax, OptionalDouble distance, OptionalDouble distanceMax, OptionalDouble size, OptionalDouble radiusMajor, OptionalDouble radiusMinor, OptionalDouble radiusMin, OptionalDouble radiusMax, OptionalDouble orientation, OptionalDouble tilt, Optional<Boolean> down, Optional<Boolean> synthesized, OptionalInt embedderId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (viewId.isPresent()) { p.put("viewId", viewId.getAsInt()); }
    timeStamp.ifPresent(v -> p.put("timeStamp", byId.get(v.getId())));
    if (pointer.isPresent()) { p.put("pointer", pointer.getAsInt()); }
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    if (device.isPresent()) { p.put("device", device.getAsInt()); }
    position.ifPresent(v -> p.put("position", byId.get(v.getId())));
    delta.ifPresent(v -> p.put("delta", byId.get(v.getId())));
    if (buttons.isPresent()) { p.put("buttons", buttons.getAsInt()); }
    obscured.ifPresent(v -> p.put("obscured", v));
    if (pressureMin.isPresent()) { p.put("pressureMin", pressureMin.getAsDouble()); }
    if (pressureMax.isPresent()) { p.put("pressureMax", pressureMax.getAsDouble()); }
    if (distance.isPresent()) { p.put("distance", distance.getAsDouble()); }
    if (distanceMax.isPresent()) { p.put("distanceMax", distanceMax.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (radiusMajor.isPresent()) { p.put("radiusMajor", radiusMajor.getAsDouble()); }
    if (radiusMinor.isPresent()) { p.put("radiusMinor", radiusMinor.getAsDouble()); }
    if (radiusMin.isPresent()) { p.put("radiusMin", radiusMin.getAsDouble()); }
    if (radiusMax.isPresent()) { p.put("radiusMax", radiusMax.getAsDouble()); }
    if (orientation.isPresent()) { p.put("orientation", orientation.getAsDouble()); }
    if (tilt.isPresent()) { p.put("tilt", tilt.getAsDouble()); }
    down.ifPresent(v -> p.put("down", v));
    synthesized.ifPresent(v -> p.put("synthesized", v));
    if (embedderId.isPresent()) { p.put("embedderId", embedderId.getAsInt()); }
    record(id, "pointerEnterEventPointerEnterEvent", p);
    return id;
  }
  @Override
  public int pointerEnterEventFromMouseEvent(PointerEvent event) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("event", byId.get(event.getId()));
    record(id, "pointerEnterEventFromMouseEvent", p);
    return id;
  }

  @Override
  public int pointerExitEventPointerExitEvent(OptionalInt viewId, Optional<Duration> timeStamp, Optional<PointerDeviceKind> kind, OptionalInt pointer, OptionalInt device, Optional<Offset> position, Optional<Offset> delta, OptionalInt buttons, Optional<Boolean> obscured, OptionalDouble pressureMin, OptionalDouble pressureMax, OptionalDouble distance, OptionalDouble distanceMax, OptionalDouble size, OptionalDouble radiusMajor, OptionalDouble radiusMinor, OptionalDouble radiusMin, OptionalDouble radiusMax, OptionalDouble orientation, OptionalDouble tilt, Optional<Boolean> down, Optional<Boolean> synthesized, OptionalInt embedderId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (viewId.isPresent()) { p.put("viewId", viewId.getAsInt()); }
    timeStamp.ifPresent(v -> p.put("timeStamp", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    if (pointer.isPresent()) { p.put("pointer", pointer.getAsInt()); }
    if (device.isPresent()) { p.put("device", device.getAsInt()); }
    position.ifPresent(v -> p.put("position", byId.get(v.getId())));
    delta.ifPresent(v -> p.put("delta", byId.get(v.getId())));
    if (buttons.isPresent()) { p.put("buttons", buttons.getAsInt()); }
    obscured.ifPresent(v -> p.put("obscured", v));
    if (pressureMin.isPresent()) { p.put("pressureMin", pressureMin.getAsDouble()); }
    if (pressureMax.isPresent()) { p.put("pressureMax", pressureMax.getAsDouble()); }
    if (distance.isPresent()) { p.put("distance", distance.getAsDouble()); }
    if (distanceMax.isPresent()) { p.put("distanceMax", distanceMax.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (radiusMajor.isPresent()) { p.put("radiusMajor", radiusMajor.getAsDouble()); }
    if (radiusMinor.isPresent()) { p.put("radiusMinor", radiusMinor.getAsDouble()); }
    if (radiusMin.isPresent()) { p.put("radiusMin", radiusMin.getAsDouble()); }
    if (radiusMax.isPresent()) { p.put("radiusMax", radiusMax.getAsDouble()); }
    if (orientation.isPresent()) { p.put("orientation", orientation.getAsDouble()); }
    if (tilt.isPresent()) { p.put("tilt", tilt.getAsDouble()); }
    down.ifPresent(v -> p.put("down", v));
    synthesized.ifPresent(v -> p.put("synthesized", v));
    if (embedderId.isPresent()) { p.put("embedderId", embedderId.getAsInt()); }
    record(id, "pointerExitEventPointerExitEvent", p);
    return id;
  }
  @Override
  public int pointerExitEventFromMouseEvent(PointerEvent event) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("event", byId.get(event.getId()));
    record(id, "pointerExitEventFromMouseEvent", p);
    return id;
  }

  @Override
  public int durationDuration(OptionalInt days, OptionalInt hours, OptionalInt minutes, OptionalInt seconds, OptionalInt milliseconds, OptionalInt microseconds) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (days.isPresent()) { p.put("days", days.getAsInt()); }
    if (hours.isPresent()) { p.put("hours", hours.getAsInt()); }
    if (minutes.isPresent()) { p.put("minutes", minutes.getAsInt()); }
    if (seconds.isPresent()) { p.put("seconds", seconds.getAsInt()); }
    if (milliseconds.isPresent()) { p.put("milliseconds", milliseconds.getAsInt()); }
    if (microseconds.isPresent()) { p.put("microseconds", microseconds.getAsInt()); }
    record(id, "durationDuration", p);
    return id;
  }

  @Override
  public int pointerEventPosition(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventPosition", p);
    return id;
  }
  @Override
  public int pointerEventDelta(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventDelta", p);
    return id;
  }
  @Override
  public int pointerEventPointer(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventPointer", p);
    return id;
  }
  @Override
  public int pointerEventButtons(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventButtons", p);
    return id;
  }
  @Override
  public int pointerEventDown(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventDown", p);
    return id;
  }
  @Override
  public double pointerEventPressure(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventPressure", p);
    return id;
  }
  @Override
  public double pointerEventDistance(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventDistance", p);
    return id;
  }
  @Override
  public double pointerEventSize(PointerEvent self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "pointerEventSize", p);
    return id;
  }

  @Override
  public int richTextRichText(InlineSpan text, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalDouble textScaleFactor, OptionalInt maxLines, Optional<TextWidthBasis> textWidthBasis, Optional<Hyphens> hyphens, Optional<Color> selectionColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("text", byId.get(text.getId()));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (textScaleFactor.isPresent()) { p.put("textScaleFactor", textScaleFactor.getAsDouble()); }
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    hyphens.ifPresent(v -> p.put("hyphens", v.ordinal()));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    record(id, "richTextRichText", p);
    return id;
  }

  @Override
  public int centerCenter(OptionalDouble widthFactor, OptionalDouble heightFactor, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "centerCenter", p);
    return id;
  }

  @Override
  public int alignAlign(Optional<AlignmentGeometry> alignment, OptionalDouble widthFactor, OptionalDouble heightFactor, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "alignAlign", p);
    return id;
  }

  @Override
  public int columnColumn(Optional<MainAxisAlignment> mainAxisAlignment, Optional<MainAxisSize> mainAxisSize, Optional<CrossAxisAlignment> crossAxisAlignment, Optional<TextDirection> textDirection, Optional<VerticalDirection> verticalDirection, Optional<TextBaseline> textBaseline, OptionalDouble spacing, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    mainAxisAlignment.ifPresent(v -> p.put("mainAxisAlignment", v.ordinal()));
    mainAxisSize.ifPresent(v -> p.put("mainAxisSize", v.ordinal()));
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    verticalDirection.ifPresent(v -> p.put("verticalDirection", v.ordinal()));
    textBaseline.ifPresent(v -> p.put("textBaseline", v.ordinal()));
    if (spacing.isPresent()) { p.put("spacing", spacing.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "columnColumn", p);
    return id;
  }

  @Override
  public int flexFlex(Axis direction, Optional<MainAxisAlignment> mainAxisAlignment, Optional<MainAxisSize> mainAxisSize, Optional<CrossAxisAlignment> crossAxisAlignment, Optional<TextDirection> textDirection, Optional<VerticalDirection> verticalDirection, Optional<TextBaseline> textBaseline, Optional<Clip> clipBehavior, OptionalDouble spacing, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("direction", direction.ordinal());
    mainAxisAlignment.ifPresent(v -> p.put("mainAxisAlignment", v.ordinal()));
    mainAxisSize.ifPresent(v -> p.put("mainAxisSize", v.ordinal()));
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    verticalDirection.ifPresent(v -> p.put("verticalDirection", v.ordinal()));
    textBaseline.ifPresent(v -> p.put("textBaseline", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (spacing.isPresent()) { p.put("spacing", spacing.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "flexFlex", p);
    return id;
  }

  @Override
  public int rowRow(Optional<MainAxisAlignment> mainAxisAlignment, Optional<MainAxisSize> mainAxisSize, Optional<CrossAxisAlignment> crossAxisAlignment, Optional<TextDirection> textDirection, Optional<VerticalDirection> verticalDirection, Optional<TextBaseline> textBaseline, OptionalDouble spacing, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    mainAxisAlignment.ifPresent(v -> p.put("mainAxisAlignment", v.ordinal()));
    mainAxisSize.ifPresent(v -> p.put("mainAxisSize", v.ordinal()));
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    verticalDirection.ifPresent(v -> p.put("verticalDirection", v.ordinal()));
    textBaseline.ifPresent(v -> p.put("textBaseline", v.ordinal()));
    if (spacing.isPresent()) { p.put("spacing", spacing.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "rowRow", p);
    return id;
  }

  @Override
  public int ewtGraphViewEwtGraphView(List<Widget> nodes, Optional<String> edges, Optional<String> positions, Optional<Consumer<String>> onNodeMoved, OptionalDouble nodeWidth, OptionalDouble nodeHeight) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("nodes", nodes.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    edges.ifPresent(v -> p.put("edges", v));
    positions.ifPresent(v -> p.put("positions", v));
    if (onNodeMoved.isPresent()) { int __cb_onNodeMoved = nextCallbackId++; p.put("onNodeMoved", __cb_onNodeMoved); java.util.function.Consumer<String> __h_onNodeMoved = onNodeMoved.get(); callbacks.put(__cb_onNodeMoved, (java.util.function.Consumer<Object>)(v -> __h_onNodeMoved.accept((String) v))); }
    if (nodeWidth.isPresent()) { p.put("nodeWidth", nodeWidth.getAsDouble()); }
    if (nodeHeight.isPresent()) { p.put("nodeHeight", nodeHeight.getAsDouble()); }
    record(id, "ewtGraphViewEwtGraphView", p);
    return id;
  }

  @Override
  public int ewtMapViewEwtMapView(List<Widget> markers, Optional<String> markerCoords, Optional<String> tileUrl, Optional<String> camera, Optional<Consumer<String>> onCameraMoved, Optional<Consumer<String>> onMarkerTap, Optional<Consumer<String>> onFeatureTap, Optional<String> polygons, Optional<String> polylines, Optional<Consumer<String>> onMapTap, OptionalInt selected, Optional<String> geojson, OptionalDouble minZoom, OptionalDouble maxZoom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("markers", markers.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    markerCoords.ifPresent(v -> p.put("markerCoords", v));
    tileUrl.ifPresent(v -> p.put("tileUrl", v));
    camera.ifPresent(v -> p.put("camera", v));
    if (onCameraMoved.isPresent()) { int __cb_onCameraMoved = nextCallbackId++; p.put("onCameraMoved", __cb_onCameraMoved); java.util.function.Consumer<String> __h_onCameraMoved = onCameraMoved.get(); callbacks.put(__cb_onCameraMoved, (java.util.function.Consumer<Object>)(v -> __h_onCameraMoved.accept((String) v))); }
    if (onMarkerTap.isPresent()) { int __cb_onMarkerTap = nextCallbackId++; p.put("onMarkerTap", __cb_onMarkerTap); java.util.function.Consumer<String> __h_onMarkerTap = onMarkerTap.get(); callbacks.put(__cb_onMarkerTap, (java.util.function.Consumer<Object>)(v -> __h_onMarkerTap.accept((String) v))); }
    if (onFeatureTap.isPresent()) { int __cb_onFeatureTap = nextCallbackId++; p.put("onFeatureTap", __cb_onFeatureTap); java.util.function.Consumer<String> __h_onFeatureTap = onFeatureTap.get(); callbacks.put(__cb_onFeatureTap, (java.util.function.Consumer<Object>)(v -> __h_onFeatureTap.accept((String) v))); }
    polygons.ifPresent(v -> p.put("polygons", v));
    polylines.ifPresent(v -> p.put("polylines", v));
    if (onMapTap.isPresent()) { int __cb_onMapTap = nextCallbackId++; p.put("onMapTap", __cb_onMapTap); java.util.function.Consumer<String> __h_onMapTap = onMapTap.get(); callbacks.put(__cb_onMapTap, (java.util.function.Consumer<Object>)(v -> __h_onMapTap.accept((String) v))); }
    if (selected.isPresent()) { p.put("selected", selected.getAsInt()); }
    geojson.ifPresent(v -> p.put("geojson", v));
    if (minZoom.isPresent()) { p.put("minZoom", minZoom.getAsDouble()); }
    if (maxZoom.isPresent()) { p.put("maxZoom", maxZoom.getAsDouble()); }
    record(id, "ewtMapViewEwtMapView", p);
    return id;
  }

  @Override
  public int transformRotate(double angle, Optional<Offset> origin, Optional<AlignmentGeometry> alignment, Optional<Boolean> transformHitTests, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("angle", angle);
    origin.ifPresent(v -> p.put("origin", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "transformRotate", p);
    return id;
  }
  @Override
  public int transformTranslate(Offset offset, Optional<Boolean> transformHitTests, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("offset", byId.get(offset.getId()));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "transformTranslate", p);
    return id;
  }
  @Override
  public int transformScale(OptionalDouble scale, OptionalDouble scaleX, OptionalDouble scaleY, Optional<Offset> origin, Optional<AlignmentGeometry> alignment, Optional<Boolean> transformHitTests, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (scale.isPresent()) { p.put("scale", scale.getAsDouble()); }
    if (scaleX.isPresent()) { p.put("scaleX", scaleX.getAsDouble()); }
    if (scaleY.isPresent()) { p.put("scaleY", scaleY.getAsDouble()); }
    origin.ifPresent(v -> p.put("origin", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "transformScale", p);
    return id;
  }
  @Override
  public int transformFlip(Optional<Boolean> flipX, Optional<Boolean> flipY, Optional<Offset> origin, Optional<Boolean> transformHitTests, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    flipX.ifPresent(v -> p.put("flipX", v));
    flipY.ifPresent(v -> p.put("flipY", v));
    origin.ifPresent(v -> p.put("origin", byId.get(v.getId())));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "transformFlip", p);
    return id;
  }

  @Override
  public int opacityOpacity(double opacity, Optional<Boolean> alwaysIncludeSemantics, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("opacity", opacity);
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "opacityOpacity", p);
    return id;
  }

  @Override
  public int stackStack(Optional<AlignmentGeometry> alignment, Optional<TextDirection> textDirection, Optional<StackFit> fit, Optional<Clip> clipBehavior, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "stackStack", p);
    return id;
  }

  @Override
  public int boxConstraintsBoxConstraints(OptionalDouble minWidth, OptionalDouble maxWidth, OptionalDouble minHeight, OptionalDouble maxHeight) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (maxWidth.isPresent()) { p.put("maxWidth", maxWidth.getAsDouble()); }
    if (minHeight.isPresent()) { p.put("minHeight", minHeight.getAsDouble()); }
    if (maxHeight.isPresent()) { p.put("maxHeight", maxHeight.getAsDouble()); }
    record(id, "boxConstraintsBoxConstraints", p);
    return id;
  }
  @Override
  public int boxConstraintsTightFor(OptionalDouble width, OptionalDouble height) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    record(id, "boxConstraintsTightFor", p);
    return id;
  }
  @Override
  public int boxConstraintsTightForFinite(OptionalDouble width, OptionalDouble height) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    record(id, "boxConstraintsTightForFinite", p);
    return id;
  }
  @Override
  public int boxConstraintsExpand(OptionalDouble width, OptionalDouble height) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    record(id, "boxConstraintsExpand", p);
    return id;
  }
  @Override
  public int boxConstraintsLerp(BoxConstraints a, BoxConstraints b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "boxConstraintsLerp", p);
    return id;
  }

  @Override
  public int containerContainer(Optional<AlignmentGeometry> alignment, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Boolean> isAntiAlias, Optional<Decoration> decoration, Optional<Decoration> foregroundDecoration, OptionalDouble width, OptionalDouble height, Optional<BoxConstraints> constraints, Optional<EdgeInsetsGeometry> margin, Optional<AlignmentGeometry> transformAlignment, Optional<Widget> child, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    isAntiAlias.ifPresent(v -> p.put("isAntiAlias", v));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    foregroundDecoration.ifPresent(v -> p.put("foregroundDecoration", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    transformAlignment.ifPresent(v -> p.put("transformAlignment", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "containerContainer", p);
    return id;
  }

  @Override
  public int edgeInsetsGeometryInfinity() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "edgeInsetsGeometryInfinity", p);
    return id;
  }

  @Override
  public int stackParentDataStackParentData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "stackParentDataStackParentData", p);
    return id;
  }

  @Override
  public int boxParentDataBoxParentData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "boxParentDataBoxParentData", p);
    return id;
  }

  @Override
  public int parentDataParentData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "parentDataParentData", p);
    return id;
  }

  @Override
  public int flexParentDataFlexParentData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "flexParentDataFlexParentData", p);
    return id;
  }

  @Override
  public int positionedPositioned(OptionalDouble left, OptionalDouble top, OptionalDouble right, OptionalDouble bottom, OptionalDouble width, OptionalDouble height, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (left.isPresent()) { p.put("left", left.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (right.isPresent()) { p.put("right", right.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "positionedPositioned", p);
    return id;
  }
  @Override
  public int positionedFill(OptionalDouble left, OptionalDouble top, OptionalDouble right, OptionalDouble bottom, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (left.isPresent()) { p.put("left", left.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (right.isPresent()) { p.put("right", right.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "positionedFill", p);
    return id;
  }
  @Override
  public int positionedDirectional(TextDirection textDirection, OptionalDouble start, OptionalDouble top, OptionalDouble end, OptionalDouble bottom, OptionalDouble width, OptionalDouble height, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("textDirection", textDirection.ordinal());
    if (start.isPresent()) { p.put("start", start.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (end.isPresent()) { p.put("end", end.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "positionedDirectional", p);
    return id;
  }

  @Override
  public int boxDecorationBoxDecoration(Optional<Color> color, Optional<BoxBorder> border, Optional<BorderRadiusGeometry> borderRadius, Optional<List<BoxShadow>> boxShadow, Optional<BlendMode> backgroundBlendMode, Optional<BoxShape> shape) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    boxShadow.ifPresent(v -> p.put("boxShadow", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    backgroundBlendMode.ifPresent(v -> p.put("backgroundBlendMode", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", v.ordinal()));
    record(id, "boxDecorationBoxDecoration", p);
    return id;
  }
  @Override
  public int boxDecorationLerp(BoxDecoration a, BoxDecoration b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "boxDecorationLerp", p);
    return id;
  }

  @Override
  public int boxShadowBoxShadow(Optional<Color> color, Optional<Offset> offset, OptionalDouble blurRadius, OptionalDouble spreadRadius, Optional<BlurStyle> blurStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    if (blurRadius.isPresent()) { p.put("blurRadius", blurRadius.getAsDouble()); }
    if (spreadRadius.isPresent()) { p.put("spreadRadius", spreadRadius.getAsDouble()); }
    blurStyle.ifPresent(v -> p.put("blurStyle", v.ordinal()));
    record(id, "boxShadowBoxShadow", p);
    return id;
  }
  @Override
  public int boxShadowLerp(BoxShadow a, BoxShadow b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "boxShadowLerp", p);
    return id;
  }

  @Override
  public int radiusCircular(double radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("radius", radius);
    record(id, "radiusCircular", p);
    return id;
  }
  @Override
  public int radiusElliptical(double x, double y) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("x", x);
    p.put("y", y);
    record(id, "radiusElliptical", p);
    return id;
  }
  @Override
  public int radiusLerp(Radius a, Radius b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "radiusLerp", p);
    return id;
  }

  @Override
  public int borderRadiusAll(Radius radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("radius", byId.get(radius.getId()));
    record(id, "borderRadiusAll", p);
    return id;
  }
  @Override
  public int borderRadiusCircular(double radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("radius", radius);
    record(id, "borderRadiusCircular", p);
    return id;
  }
  @Override
  public int borderRadiusVertical(Optional<Radius> top, Optional<Radius> bottom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    top.ifPresent(v -> p.put("top", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    record(id, "borderRadiusVertical", p);
    return id;
  }
  @Override
  public int borderRadiusHorizontal(Optional<Radius> left, Optional<Radius> right) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    left.ifPresent(v -> p.put("left", byId.get(v.getId())));
    right.ifPresent(v -> p.put("right", byId.get(v.getId())));
    record(id, "borderRadiusHorizontal", p);
    return id;
  }
  @Override
  public int borderRadiusOnly(Optional<Radius> topLeft, Optional<Radius> topRight, Optional<Radius> bottomLeft, Optional<Radius> bottomRight) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    topLeft.ifPresent(v -> p.put("topLeft", byId.get(v.getId())));
    topRight.ifPresent(v -> p.put("topRight", byId.get(v.getId())));
    bottomLeft.ifPresent(v -> p.put("bottomLeft", byId.get(v.getId())));
    bottomRight.ifPresent(v -> p.put("bottomRight", byId.get(v.getId())));
    record(id, "borderRadiusOnly", p);
    return id;
  }
  @Override
  public int borderRadiusLerp(BorderRadius a, BorderRadius b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "borderRadiusLerp", p);
    return id;
  }

  @Override
  public int paddingPadding(EdgeInsetsGeometry padding, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("padding", byId.get(padding.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "paddingPadding", p);
    return id;
  }

  @Override
  public int edgeInsetsFromLTRB(double left, double top, double right, double bottom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("left", left);
    p.put("top", top);
    p.put("right", right);
    p.put("bottom", bottom);
    record(id, "edgeInsetsFromLTRB", p);
    return id;
  }
  @Override
  public int edgeInsetsAll(double value) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    record(id, "edgeInsetsAll", p);
    return id;
  }
  @Override
  public int edgeInsetsOnly(OptionalDouble left, OptionalDouble top, OptionalDouble right, OptionalDouble bottom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (left.isPresent()) { p.put("left", left.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (right.isPresent()) { p.put("right", right.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    record(id, "edgeInsetsOnly", p);
    return id;
  }
  @Override
  public int edgeInsetsSymmetric(OptionalDouble vertical, OptionalDouble horizontal) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (vertical.isPresent()) { p.put("vertical", vertical.getAsDouble()); }
    if (horizontal.isPresent()) { p.put("horizontal", horizontal.getAsDouble()); }
    record(id, "edgeInsetsSymmetric", p);
    return id;
  }
  @Override
  public int edgeInsetsLerp(EdgeInsets a, EdgeInsets b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "edgeInsetsLerp", p);
    return id;
  }

  @Override
  public int borderSideBorderSide(Optional<Color> color, OptionalDouble width, Optional<BorderStyle> style, OptionalDouble strokeAlign) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    style.ifPresent(v -> p.put("style", v.ordinal()));
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    record(id, "borderSideBorderSide", p);
    return id;
  }
  @Override
  public int borderSideMerge(BorderSide a, BorderSide b) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    record(id, "borderSideMerge", p);
    return id;
  }
  @Override
  public int borderSideCanMerge(BorderSide a, BorderSide b) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    record(id, "borderSideCanMerge", p);
    return id;
  }
  @Override
  public int borderSideLerp(BorderSide a, BorderSide b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "borderSideLerp", p);
    return id;
  }

  @Override
  public int borderBorder(Optional<BorderSide> top, Optional<BorderSide> right, Optional<BorderSide> bottom, Optional<BorderSide> left) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    top.ifPresent(v -> p.put("top", byId.get(v.getId())));
    right.ifPresent(v -> p.put("right", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    left.ifPresent(v -> p.put("left", byId.get(v.getId())));
    record(id, "borderBorder", p);
    return id;
  }
  @Override
  public int borderFromBorderSide(BorderSide side) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("side", byId.get(side.getId()));
    record(id, "borderFromBorderSide", p);
    return id;
  }
  @Override
  public int borderSymmetric(Optional<BorderSide> vertical, Optional<BorderSide> horizontal) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    vertical.ifPresent(v -> p.put("vertical", byId.get(v.getId())));
    horizontal.ifPresent(v -> p.put("horizontal", byId.get(v.getId())));
    record(id, "borderSymmetric", p);
    return id;
  }
  @Override
  public int borderAll(Optional<Color> color, OptionalDouble width, Optional<BorderStyle> style, OptionalDouble strokeAlign) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    style.ifPresent(v -> p.put("style", v.ordinal()));
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    record(id, "borderAll", p);
    return id;
  }
  @Override
  public int borderMerge(Border a, Border b) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    record(id, "borderMerge", p);
    return id;
  }
  @Override
  public int borderLerp(Border a, Border b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "borderLerp", p);
    return id;
  }

  @Override
  public int roundedRectangleBorderRoundedRectangleBorder(Optional<BorderSide> side, Optional<BorderRadiusGeometry> borderRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    record(id, "roundedRectangleBorderRoundedRectangleBorder", p);
    return id;
  }

  @Override
  public int animationControllerAnimationController(OptionalDouble value, Optional<Duration> duration, Optional<Duration> reverseDuration, Optional<String> debugLabel, OptionalDouble lowerBound, OptionalDouble upperBound, Optional<AnimationBehavior> animationBehavior, TickerProvider vsync) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    if (lowerBound.isPresent()) { p.put("lowerBound", lowerBound.getAsDouble()); }
    if (upperBound.isPresent()) { p.put("upperBound", upperBound.getAsDouble()); }
    animationBehavior.ifPresent(v -> p.put("animationBehavior", v.ordinal()));
    p.put("vsync", byId.get(vsync.getId()));
    record(id, "animationControllerAnimationController", p);
    return id;
  }
  @Override
  public int animationControllerUnbounded(OptionalDouble value, Optional<Duration> duration, Optional<Duration> reverseDuration, Optional<String> debugLabel, TickerProvider vsync, Optional<AnimationBehavior> animationBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    p.put("vsync", byId.get(vsync.getId()));
    animationBehavior.ifPresent(v -> p.put("animationBehavior", v.ordinal()));
    record(id, "animationControllerUnbounded", p);
    return id;
  }
  @Override
  public int animationControllerForward(AnimationController self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "animationControllerForward", p);
    return id;
  }
  @Override
  public int animationControllerReverse(AnimationController self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "animationControllerReverse", p);
    return id;
  }
  @Override
  public int animationControllerRepeat(AnimationController self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "animationControllerRepeat", p);
    return id;
  }
  @Override
  public int animationControllerToggle(AnimationController self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "animationControllerToggle", p);
    return id;
  }
  @Override
  public int animationControllerFling(AnimationController self, double velocity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    p.put("velocity", velocity);
    record(id, "animationControllerFling", p);
    return id;
  }
  @Override
  public int animationControllerAnimateTo(AnimationController self, double target, Duration duration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    p.put("target", target);
    p.put("duration", byId.get(duration.getId()));
    record(id, "animationControllerAnimateTo", p);
    return id;
  }
  @Override
  public int animationControllerAnimateBack(AnimationController self, double target, Duration duration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    p.put("target", target);
    p.put("duration", byId.get(duration.getId()));
    record(id, "animationControllerAnimateBack", p);
    return id;
  }

  @Override
  public int animatedBuilderAnimatedBuilder(Listenable animation, BiFunction<BuildContext, Widget, Widget> builder, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("animation", byId.get(animation.getId()));
    p.put("builder", nextCallbackId++);
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "animatedBuilderAnimatedBuilder", p);
    return id;
  }

  @Override
  public int listenableBuilderListenableBuilder(Listenable listenable, BiFunction<BuildContext, Widget, Widget> builder, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("listenable", byId.get(listenable.getId()));
    p.put("builder", nextCallbackId++);
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "listenableBuilderListenableBuilder", p);
    return id;
  }

  @Override
  public int velocityVelocity(Offset pixelsPerSecond) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("pixelsPerSecond", byId.get(pixelsPerSecond.getId()));
    record(id, "velocityVelocity", p);
    return id;
  }

  @Override
  public int tapDownDetailsTapDownDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<PointerDeviceKind> kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    record(id, "tapDownDetailsTapDownDetails", p);
    return id;
  }
  @Override
  public int tapDownDetailsGlobalPosition(TapDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapDownDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int tapDownDetailsLocalPosition(TapDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapDownDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int tapUpDetailsTapUpDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, PointerDeviceKind kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    p.put("kind", kind.ordinal());
    record(id, "tapUpDetailsTapUpDetails", p);
    return id;
  }
  @Override
  public int tapUpDetailsGlobalPosition(TapUpDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapUpDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int tapUpDetailsLocalPosition(TapUpDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapUpDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int tapMoveDetailsTapMoveDetails(PointerDeviceKind kind, Optional<Offset> globalPosition, Optional<Offset> delta, Optional<Offset> localPosition) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("kind", kind.ordinal());
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    delta.ifPresent(v -> p.put("delta", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    record(id, "tapMoveDetailsTapMoveDetails", p);
    return id;
  }
  @Override
  public int tapMoveDetailsGlobalPosition(TapMoveDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapMoveDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int tapMoveDetailsLocalPosition(TapMoveDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapMoveDetailsLocalPosition", p);
    return id;
  }
  @Override
  public int tapMoveDetailsDelta(TapMoveDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "tapMoveDetailsDelta", p);
    return id;
  }

  @Override
  public int longPressDownDetailsLongPressDownDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<PointerDeviceKind> kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    record(id, "longPressDownDetailsLongPressDownDetails", p);
    return id;
  }
  @Override
  public int longPressDownDetailsGlobalPosition(LongPressDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressDownDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int longPressDownDetailsLocalPosition(LongPressDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressDownDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int longPressStartDetailsLongPressStartDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    record(id, "longPressStartDetailsLongPressStartDetails", p);
    return id;
  }
  @Override
  public int longPressStartDetailsGlobalPosition(LongPressStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressStartDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int longPressStartDetailsLocalPosition(LongPressStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressStartDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int longPressMoveUpdateDetailsLongPressMoveUpdateDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<Offset> offsetFromOrigin, Optional<Offset> localOffsetFromOrigin) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    offsetFromOrigin.ifPresent(v -> p.put("offsetFromOrigin", byId.get(v.getId())));
    localOffsetFromOrigin.ifPresent(v -> p.put("localOffsetFromOrigin", byId.get(v.getId())));
    record(id, "longPressMoveUpdateDetailsLongPressMoveUpdateDetails", p);
    return id;
  }
  @Override
  public int longPressMoveUpdateDetailsGlobalPosition(LongPressMoveUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressMoveUpdateDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int longPressMoveUpdateDetailsLocalPosition(LongPressMoveUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressMoveUpdateDetailsLocalPosition", p);
    return id;
  }
  @Override
  public int longPressMoveUpdateDetailsOffsetFromOrigin(LongPressMoveUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressMoveUpdateDetailsOffsetFromOrigin", p);
    return id;
  }
  @Override
  public int longPressMoveUpdateDetailsLocalOffsetFromOrigin(LongPressMoveUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressMoveUpdateDetailsLocalOffsetFromOrigin", p);
    return id;
  }

  @Override
  public int longPressEndDetailsLongPressEndDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<Velocity> velocity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    velocity.ifPresent(v -> p.put("velocity", byId.get(v.getId())));
    record(id, "longPressEndDetailsLongPressEndDetails", p);
    return id;
  }
  @Override
  public int longPressEndDetailsGlobalPosition(LongPressEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressEndDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int longPressEndDetailsLocalPosition(LongPressEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressEndDetailsLocalPosition", p);
    return id;
  }
  @Override
  public int longPressEndDetailsVelocity(LongPressEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "longPressEndDetailsVelocity", p);
    return id;
  }

  @Override
  public int dragDownDetailsDragDownDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    record(id, "dragDownDetailsDragDownDetails", p);
    return id;
  }
  @Override
  public int dragDownDetailsGlobalPosition(DragDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragDownDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int dragDownDetailsLocalPosition(DragDownDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragDownDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int dragStartDetailsDragStartDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<Duration> sourceTimeStamp, Optional<PointerDeviceKind> kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    sourceTimeStamp.ifPresent(v -> p.put("sourceTimeStamp", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    record(id, "dragStartDetailsDragStartDetails", p);
    return id;
  }
  @Override
  public int dragStartDetailsGlobalPosition(DragStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragStartDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int dragStartDetailsLocalPosition(DragStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragStartDetailsLocalPosition", p);
    return id;
  }

  @Override
  public int dragUpdateDetailsDragUpdateDetails(Offset globalPosition, Optional<Offset> localPosition, Optional<Duration> sourceTimeStamp, Optional<Offset> delta, OptionalDouble primaryDelta, Optional<PointerDeviceKind> kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("globalPosition", byId.get(globalPosition.getId()));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    sourceTimeStamp.ifPresent(v -> p.put("sourceTimeStamp", byId.get(v.getId())));
    delta.ifPresent(v -> p.put("delta", byId.get(v.getId())));
    if (primaryDelta.isPresent()) { p.put("primaryDelta", primaryDelta.getAsDouble()); }
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    record(id, "dragUpdateDetailsDragUpdateDetails", p);
    return id;
  }
  @Override
  public int dragUpdateDetailsGlobalPosition(DragUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragUpdateDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int dragUpdateDetailsLocalPosition(DragUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragUpdateDetailsLocalPosition", p);
    return id;
  }
  @Override
  public int dragUpdateDetailsDelta(DragUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragUpdateDetailsDelta", p);
    return id;
  }

  @Override
  public int dragEndDetailsDragEndDetails(Optional<Offset> globalPosition, Optional<Offset> localPosition, Optional<Velocity> velocity, OptionalDouble primaryVelocity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    globalPosition.ifPresent(v -> p.put("globalPosition", byId.get(v.getId())));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    velocity.ifPresent(v -> p.put("velocity", byId.get(v.getId())));
    if (primaryVelocity.isPresent()) { p.put("primaryVelocity", primaryVelocity.getAsDouble()); }
    record(id, "dragEndDetailsDragEndDetails", p);
    return id;
  }
  @Override
  public int dragEndDetailsGlobalPosition(DragEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragEndDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int dragEndDetailsLocalPosition(DragEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragEndDetailsLocalPosition", p);
    return id;
  }
  @Override
  public int dragEndDetailsVelocity(DragEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "dragEndDetailsVelocity", p);
    return id;
  }

  @Override
  public int scaleStartDetailsScaleStartDetails(Optional<Offset> focalPoint, Optional<Offset> localFocalPoint, OptionalInt pointerCount, Optional<Duration> sourceTimeStamp, Optional<PointerDeviceKind> kind) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    focalPoint.ifPresent(v -> p.put("focalPoint", byId.get(v.getId())));
    localFocalPoint.ifPresent(v -> p.put("localFocalPoint", byId.get(v.getId())));
    if (pointerCount.isPresent()) { p.put("pointerCount", pointerCount.getAsInt()); }
    sourceTimeStamp.ifPresent(v -> p.put("sourceTimeStamp", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    record(id, "scaleStartDetailsScaleStartDetails", p);
    return id;
  }
  @Override
  public int scaleStartDetailsFocalPoint(ScaleStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleStartDetailsFocalPoint", p);
    return id;
  }
  @Override
  public int scaleStartDetailsLocalFocalPoint(ScaleStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleStartDetailsLocalFocalPoint", p);
    return id;
  }
  @Override
  public int scaleStartDetailsPointerCount(ScaleStartDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleStartDetailsPointerCount", p);
    return id;
  }

  @Override
  public int scaleUpdateDetailsScaleUpdateDetails(Optional<Offset> focalPoint, Optional<Offset> localFocalPoint, OptionalDouble scale, OptionalDouble horizontalScale, OptionalDouble verticalScale, OptionalDouble rotation, OptionalInt pointerCount, Optional<Offset> focalPointDelta, Optional<Duration> sourceTimeStamp) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    focalPoint.ifPresent(v -> p.put("focalPoint", byId.get(v.getId())));
    localFocalPoint.ifPresent(v -> p.put("localFocalPoint", byId.get(v.getId())));
    if (scale.isPresent()) { p.put("scale", scale.getAsDouble()); }
    if (horizontalScale.isPresent()) { p.put("horizontalScale", horizontalScale.getAsDouble()); }
    if (verticalScale.isPresent()) { p.put("verticalScale", verticalScale.getAsDouble()); }
    if (rotation.isPresent()) { p.put("rotation", rotation.getAsDouble()); }
    if (pointerCount.isPresent()) { p.put("pointerCount", pointerCount.getAsInt()); }
    focalPointDelta.ifPresent(v -> p.put("focalPointDelta", byId.get(v.getId())));
    sourceTimeStamp.ifPresent(v -> p.put("sourceTimeStamp", byId.get(v.getId())));
    record(id, "scaleUpdateDetailsScaleUpdateDetails", p);
    return id;
  }
  @Override
  public int scaleUpdateDetailsFocalPoint(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsFocalPoint", p);
    return id;
  }
  @Override
  public int scaleUpdateDetailsLocalFocalPoint(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsLocalFocalPoint", p);
    return id;
  }
  @Override
  public int scaleUpdateDetailsFocalPointDelta(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsFocalPointDelta", p);
    return id;
  }
  @Override
  public double scaleUpdateDetailsScale(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsScale", p);
    return id;
  }
  @Override
  public double scaleUpdateDetailsHorizontalScale(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsHorizontalScale", p);
    return id;
  }
  @Override
  public double scaleUpdateDetailsVerticalScale(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsVerticalScale", p);
    return id;
  }
  @Override
  public double scaleUpdateDetailsRotation(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsRotation", p);
    return id;
  }
  @Override
  public int scaleUpdateDetailsPointerCount(ScaleUpdateDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleUpdateDetailsPointerCount", p);
    return id;
  }

  @Override
  public int scaleEndDetailsScaleEndDetails(Optional<Velocity> velocity, OptionalDouble scaleVelocity, OptionalInt pointerCount) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    velocity.ifPresent(v -> p.put("velocity", byId.get(v.getId())));
    if (scaleVelocity.isPresent()) { p.put("scaleVelocity", scaleVelocity.getAsDouble()); }
    if (pointerCount.isPresent()) { p.put("pointerCount", pointerCount.getAsInt()); }
    record(id, "scaleEndDetailsScaleEndDetails", p);
    return id;
  }
  @Override
  public int scaleEndDetailsVelocity(ScaleEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleEndDetailsVelocity", p);
    return id;
  }
  @Override
  public double scaleEndDetailsScaleVelocity(ScaleEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleEndDetailsScaleVelocity", p);
    return id;
  }
  @Override
  public int scaleEndDetailsPointerCount(ScaleEndDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "scaleEndDetailsPointerCount", p);
    return id;
  }

  @Override
  public int forcePressDetailsForcePressDetails(Offset globalPosition, Optional<Offset> localPosition, double pressure) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("globalPosition", byId.get(globalPosition.getId()));
    localPosition.ifPresent(v -> p.put("localPosition", byId.get(v.getId())));
    p.put("pressure", pressure);
    record(id, "forcePressDetailsForcePressDetails", p);
    return id;
  }
  @Override
  public int forcePressDetailsGlobalPosition(ForcePressDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "forcePressDetailsGlobalPosition", p);
    return id;
  }
  @Override
  public int forcePressDetailsLocalPosition(ForcePressDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "forcePressDetailsLocalPosition", p);
    return id;
  }
  @Override
  public double forcePressDetailsPressure(ForcePressDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "forcePressDetailsPressure", p);
    return id;
  }

  @Override
  public int draggableDetailsDraggableDetails(Optional<Boolean> wasAccepted, Velocity velocity, Offset offset) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    wasAccepted.ifPresent(v -> p.put("wasAccepted", v));
    p.put("velocity", byId.get(velocity.getId()));
    p.put("offset", byId.get(offset.getId()));
    record(id, "draggableDetailsDraggableDetails", p);
    return id;
  }
  @Override
  public int draggableDetailsWasAccepted(DraggableDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "draggableDetailsWasAccepted", p);
    return id;
  }
  @Override
  public int draggableDetailsVelocity(DraggableDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "draggableDetailsVelocity", p);
    return id;
  }
  @Override
  public int draggableDetailsOffset(DraggableDetails self) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("self", byId.get(self.getId()));
    record(id, "draggableDetailsOffset", p);
    return id;
  }

  @Override
  public <T> int dragTargetDetailsDragTargetDetails(NativeObj data, Offset offset) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", data);
    p.put("offset", byId.get(offset.getId()));
    record(id, "dragTargetDetailsDragTargetDetails", p);
    return id;
  }

  @Override
  public int pointerDownEventPointerDownEvent(OptionalInt viewId, Optional<Duration> timeStamp, OptionalInt pointer, Optional<PointerDeviceKind> kind, OptionalInt device, Optional<Offset> position, OptionalInt buttons, Optional<Boolean> obscured, OptionalDouble pressure, OptionalDouble pressureMin, OptionalDouble pressureMax, OptionalDouble distanceMax, OptionalDouble size, OptionalDouble radiusMajor, OptionalDouble radiusMinor, OptionalDouble radiusMin, OptionalDouble radiusMax, OptionalDouble orientation, OptionalDouble tilt, OptionalInt embedderId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (viewId.isPresent()) { p.put("viewId", viewId.getAsInt()); }
    timeStamp.ifPresent(v -> p.put("timeStamp", byId.get(v.getId())));
    if (pointer.isPresent()) { p.put("pointer", pointer.getAsInt()); }
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    if (device.isPresent()) { p.put("device", device.getAsInt()); }
    position.ifPresent(v -> p.put("position", byId.get(v.getId())));
    if (buttons.isPresent()) { p.put("buttons", buttons.getAsInt()); }
    obscured.ifPresent(v -> p.put("obscured", v));
    if (pressure.isPresent()) { p.put("pressure", pressure.getAsDouble()); }
    if (pressureMin.isPresent()) { p.put("pressureMin", pressureMin.getAsDouble()); }
    if (pressureMax.isPresent()) { p.put("pressureMax", pressureMax.getAsDouble()); }
    if (distanceMax.isPresent()) { p.put("distanceMax", distanceMax.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (radiusMajor.isPresent()) { p.put("radiusMajor", radiusMajor.getAsDouble()); }
    if (radiusMinor.isPresent()) { p.put("radiusMinor", radiusMinor.getAsDouble()); }
    if (radiusMin.isPresent()) { p.put("radiusMin", radiusMin.getAsDouble()); }
    if (radiusMax.isPresent()) { p.put("radiusMax", radiusMax.getAsDouble()); }
    if (orientation.isPresent()) { p.put("orientation", orientation.getAsDouble()); }
    if (tilt.isPresent()) { p.put("tilt", tilt.getAsDouble()); }
    if (embedderId.isPresent()) { p.put("embedderId", embedderId.getAsInt()); }
    record(id, "pointerDownEventPointerDownEvent", p);
    return id;
  }

  @Override
  public int pointerUpEventPointerUpEvent(OptionalInt viewId, Optional<Duration> timeStamp, OptionalInt pointer, Optional<PointerDeviceKind> kind, OptionalInt device, Optional<Offset> position, OptionalInt buttons, Optional<Boolean> obscured, OptionalDouble pressure, OptionalDouble pressureMin, OptionalDouble pressureMax, OptionalDouble distance, OptionalDouble distanceMax, OptionalDouble size, OptionalDouble radiusMajor, OptionalDouble radiusMinor, OptionalDouble radiusMin, OptionalDouble radiusMax, OptionalDouble orientation, OptionalDouble tilt, OptionalInt embedderId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (viewId.isPresent()) { p.put("viewId", viewId.getAsInt()); }
    timeStamp.ifPresent(v -> p.put("timeStamp", byId.get(v.getId())));
    if (pointer.isPresent()) { p.put("pointer", pointer.getAsInt()); }
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    if (device.isPresent()) { p.put("device", device.getAsInt()); }
    position.ifPresent(v -> p.put("position", byId.get(v.getId())));
    if (buttons.isPresent()) { p.put("buttons", buttons.getAsInt()); }
    obscured.ifPresent(v -> p.put("obscured", v));
    if (pressure.isPresent()) { p.put("pressure", pressure.getAsDouble()); }
    if (pressureMin.isPresent()) { p.put("pressureMin", pressureMin.getAsDouble()); }
    if (pressureMax.isPresent()) { p.put("pressureMax", pressureMax.getAsDouble()); }
    if (distance.isPresent()) { p.put("distance", distance.getAsDouble()); }
    if (distanceMax.isPresent()) { p.put("distanceMax", distanceMax.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (radiusMajor.isPresent()) { p.put("radiusMajor", radiusMajor.getAsDouble()); }
    if (radiusMinor.isPresent()) { p.put("radiusMinor", radiusMinor.getAsDouble()); }
    if (radiusMin.isPresent()) { p.put("radiusMin", radiusMin.getAsDouble()); }
    if (radiusMax.isPresent()) { p.put("radiusMax", radiusMax.getAsDouble()); }
    if (orientation.isPresent()) { p.put("orientation", orientation.getAsDouble()); }
    if (tilt.isPresent()) { p.put("tilt", tilt.getAsDouble()); }
    if (embedderId.isPresent()) { p.put("embedderId", embedderId.getAsInt()); }
    record(id, "pointerUpEventPointerUpEvent", p);
    return id;
  }

  @Override
  public int pointerHoverEventPointerHoverEvent(OptionalInt viewId, Optional<Duration> timeStamp, Optional<PointerDeviceKind> kind, OptionalInt pointer, OptionalInt device, Optional<Offset> position, Optional<Offset> delta, OptionalInt buttons, Optional<Boolean> obscured, OptionalDouble pressureMin, OptionalDouble pressureMax, OptionalDouble distance, OptionalDouble distanceMax, OptionalDouble size, OptionalDouble radiusMajor, OptionalDouble radiusMinor, OptionalDouble radiusMin, OptionalDouble radiusMax, OptionalDouble orientation, OptionalDouble tilt, Optional<Boolean> synthesized, OptionalInt embedderId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (viewId.isPresent()) { p.put("viewId", viewId.getAsInt()); }
    timeStamp.ifPresent(v -> p.put("timeStamp", byId.get(v.getId())));
    kind.ifPresent(v -> p.put("kind", v.ordinal()));
    if (pointer.isPresent()) { p.put("pointer", pointer.getAsInt()); }
    if (device.isPresent()) { p.put("device", device.getAsInt()); }
    position.ifPresent(v -> p.put("position", byId.get(v.getId())));
    delta.ifPresent(v -> p.put("delta", byId.get(v.getId())));
    if (buttons.isPresent()) { p.put("buttons", buttons.getAsInt()); }
    obscured.ifPresent(v -> p.put("obscured", v));
    if (pressureMin.isPresent()) { p.put("pressureMin", pressureMin.getAsDouble()); }
    if (pressureMax.isPresent()) { p.put("pressureMax", pressureMax.getAsDouble()); }
    if (distance.isPresent()) { p.put("distance", distance.getAsDouble()); }
    if (distanceMax.isPresent()) { p.put("distanceMax", distanceMax.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (radiusMajor.isPresent()) { p.put("radiusMajor", radiusMajor.getAsDouble()); }
    if (radiusMinor.isPresent()) { p.put("radiusMinor", radiusMinor.getAsDouble()); }
    if (radiusMin.isPresent()) { p.put("radiusMin", radiusMin.getAsDouble()); }
    if (radiusMax.isPresent()) { p.put("radiusMax", radiusMax.getAsDouble()); }
    if (orientation.isPresent()) { p.put("orientation", orientation.getAsDouble()); }
    if (tilt.isPresent()) { p.put("tilt", tilt.getAsDouble()); }
    synthesized.ifPresent(v -> p.put("synthesized", v));
    if (embedderId.isPresent()) { p.put("embedderId", embedderId.getAsInt()); }
    record(id, "pointerHoverEventPointerHoverEvent", p);
    return id;
  }

  @Override
  public int cubicCubic(double a, double b, double c, double d) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", a);
    p.put("b", b);
    p.put("c", c);
    p.put("d", d);
    record(id, "cubicCubic", p);
    return id;
  }

  @Override
  public int threePointCubicThreePointCubic(Offset a1, Offset b1, Offset midpoint, Offset a2, Offset b2) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a1", byId.get(a1.getId()));
    p.put("b1", byId.get(b1.getId()));
    p.put("midpoint", byId.get(midpoint.getId()));
    p.put("a2", byId.get(a2.getId()));
    p.put("b2", byId.get(b2.getId()));
    record(id, "threePointCubicThreePointCubic", p);
    return id;
  }

  @Override
  public int elasticOutCurveElasticOutCurve(OptionalDouble period) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (period.isPresent()) { p.put("period", period.getAsDouble()); }
    record(id, "elasticOutCurveElasticOutCurve", p);
    return id;
  }

  @Override
  public int elasticInCurveElasticInCurve(OptionalDouble period) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (period.isPresent()) { p.put("period", period.getAsDouble()); }
    record(id, "elasticInCurveElasticInCurve", p);
    return id;
  }

  @Override
  public int elasticInOutCurveElasticInOutCurve(OptionalDouble period) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (period.isPresent()) { p.put("period", period.getAsDouble()); }
    record(id, "elasticInOutCurveElasticInOutCurve", p);
    return id;
  }

  @Override
  public int curvesLinear() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "curvesLinear", p);
    return id;
  }
  @Override
  public int curvesDecelerate() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "curvesDecelerate", p);
    return id;
  }
  @Override
  public int curvesBounceIn() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "curvesBounceIn", p);
    return id;
  }
  @Override
  public int curvesBounceOut() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "curvesBounceOut", p);
    return id;
  }
  @Override
  public int curvesBounceInOut() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "curvesBounceInOut", p);
    return id;
  }

  @Override
  public int curvedAnimationCurvedAnimation(Animation parent, Curve curve, Optional<Curve> reverseCurve) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("parent", byId.get(parent.getId()));
    p.put("curve", byId.get(curve.getId()));
    reverseCurve.ifPresent(v -> p.put("reverseCurve", byId.get(v.getId())));
    record(id, "curvedAnimationCurvedAnimation", p);
    return id;
  }

  @Override
  public int sizedBoxSizedBox(OptionalDouble width, OptionalDouble height, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizedBoxSizedBox", p);
    return id;
  }
  @Override
  public int sizedBoxExpand(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizedBoxExpand", p);
    return id;
  }
  @Override
  public int sizedBoxShrink(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizedBoxShrink", p);
    return id;
  }
  @Override
  public int sizedBoxFromSize(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizedBoxFromSize", p);
    return id;
  }
  @Override
  public int sizedBoxSquare(Optional<Widget> child, OptionalDouble dimension) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (dimension.isPresent()) { p.put("dimension", dimension.getAsDouble()); }
    record(id, "sizedBoxSquare", p);
    return id;
  }

  @Override
  public int alignmentAlignment(double x, double y) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("x", x);
    p.put("y", y);
    record(id, "alignmentAlignment", p);
    return id;
  }
  @Override
  public int alignmentLerp(Alignment a, Alignment b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "alignmentLerp", p);
    return id;
  }

  @Override
  public int alignmentDirectionalAlignmentDirectional(double start, double y) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("start", start);
    p.put("y", y);
    record(id, "alignmentDirectionalAlignmentDirectional", p);
    return id;
  }
  @Override
  public int alignmentDirectionalLerp(AlignmentDirectional a, AlignmentDirectional b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "alignmentDirectionalLerp", p);
    return id;
  }

  @Override
  public int mouseRegionMouseRegion(Optional<Consumer<PointerEnterEvent>> onEnter, Optional<Consumer<PointerExitEvent>> onExit, Optional<Consumer<PointerHoverEvent>> onHover, Optional<Boolean> opaque, Optional<HitTestBehavior> hitTestBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onEnter != null) { p.put("onEnter", nextCallbackId++); }
    if (onExit != null) { p.put("onExit", nextCallbackId++); }
    if (onHover != null) { p.put("onHover", nextCallbackId++); }
    opaque.ifPresent(v -> p.put("opaque", v));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "mouseRegionMouseRegion", p);
    return id;
  }

  @Override
  public int expandedExpanded(OptionalInt flex, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (flex.isPresent()) { p.put("flex", flex.getAsInt()); }
    p.put("child", byId.get(child.getId()));
    record(id, "expandedExpanded", p);
    return id;
  }

  @Override
  public int flexibleFlexible(OptionalInt flex, Optional<FlexFit> fit, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (flex.isPresent()) { p.put("flex", flex.getAsInt()); }
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "flexibleFlexible", p);
    return id;
  }

  @Override
  public int safeAreaSafeArea(Optional<Boolean> left, Optional<Boolean> top, Optional<Boolean> right, Optional<Boolean> bottom, Optional<EdgeInsets> minimum, Optional<Boolean> maintainBottomViewPadding, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    left.ifPresent(v -> p.put("left", v));
    top.ifPresent(v -> p.put("top", v));
    right.ifPresent(v -> p.put("right", v));
    bottom.ifPresent(v -> p.put("bottom", v));
    minimum.ifPresent(v -> p.put("minimum", byId.get(v.getId())));
    maintainBottomViewPadding.ifPresent(v -> p.put("maintainBottomViewPadding", v));
    p.put("child", byId.get(child.getId()));
    record(id, "safeAreaSafeArea", p);
    return id;
  }

  @Override
  public int rotationTransitionRotationTransition(Animation turns, Optional<Alignment> alignment, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("turns", byId.get(turns.getId()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "rotationTransitionRotationTransition", p);
    return id;
  }

  @Override
  public int fadeTransitionFadeTransition(Animation opacity, Optional<Boolean> alwaysIncludeSemantics, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("opacity", byId.get(opacity.getId()));
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "fadeTransitionFadeTransition", p);
    return id;
  }

  @Override
  public int scaleTransitionScaleTransition(Animation scale, Optional<Alignment> alignment, Optional<FilterQuality> filterQuality, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("scale", byId.get(scale.getId()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "scaleTransitionScaleTransition", p);
    return id;
  }

  @Override
  public int aspectRatioAspectRatio(double aspectRatio, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("aspectRatio", aspectRatio);
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "aspectRatioAspectRatio", p);
    return id;
  }

  @Override
  public int clipOvalClipOval(Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "clipOvalClipOval", p);
    return id;
  }

  @Override
  public int clipRRectClipRRect(Optional<BorderRadiusGeometry> borderRadius, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "clipRRectClipRRect", p);
    return id;
  }

  @Override
  public int clipRectClipRect(Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "clipRectClipRect", p);
    return id;
  }

  @Override
  public int clipRSuperellipseClipRSuperellipse(Optional<BorderRadiusGeometry> borderRadius, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "clipRSuperellipseClipRSuperellipse", p);
    return id;
  }

  @Override
  public int coloredBoxColoredBox(Color color, Optional<Boolean> isAntiAlias, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("color", byId.get(color.getId()));
    isAntiAlias.ifPresent(v -> p.put("isAntiAlias", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "coloredBoxColoredBox", p);
    return id;
  }

  @Override
  public int constrainedBoxConstrainedBox(BoxConstraints constraints, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("constraints", byId.get(constraints.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "constrainedBoxConstrainedBox", p);
    return id;
  }

  @Override
  public int decoratedBoxDecoratedBox(Decoration decoration, Optional<DecorationPosition> position, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("decoration", byId.get(decoration.getId()));
    position.ifPresent(v -> p.put("position", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "decoratedBoxDecoratedBox", p);
    return id;
  }

  @Override
  public int fittedBoxFittedBox(Optional<BoxFit> fit, Optional<AlignmentGeometry> alignment, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "fittedBoxFittedBox", p);
    return id;
  }

  @Override
  public int fractionallySizedBoxFractionallySizedBox(Optional<AlignmentGeometry> alignment, OptionalDouble widthFactor, OptionalDouble heightFactor, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "fractionallySizedBoxFractionallySizedBox", p);
    return id;
  }

  @Override
  public int intrinsicHeightIntrinsicHeight(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "intrinsicHeightIntrinsicHeight", p);
    return id;
  }

  @Override
  public int intrinsicWidthIntrinsicWidth(OptionalDouble stepWidth, OptionalDouble stepHeight, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (stepWidth.isPresent()) { p.put("stepWidth", stepWidth.getAsDouble()); }
    if (stepHeight.isPresent()) { p.put("stepHeight", stepHeight.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "intrinsicWidthIntrinsicWidth", p);
    return id;
  }

  @Override
  public int limitedBoxLimitedBox(OptionalDouble maxWidth, OptionalDouble maxHeight, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (maxWidth.isPresent()) { p.put("maxWidth", maxWidth.getAsDouble()); }
    if (maxHeight.isPresent()) { p.put("maxHeight", maxHeight.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "limitedBoxLimitedBox", p);
    return id;
  }

  @Override
  public int placeholderPlaceholder(Optional<Color> color, OptionalDouble strokeWidth, OptionalDouble fallbackWidth, OptionalDouble fallbackHeight, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    if (fallbackWidth.isPresent()) { p.put("fallbackWidth", fallbackWidth.getAsDouble()); }
    if (fallbackHeight.isPresent()) { p.put("fallbackHeight", fallbackHeight.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "placeholderPlaceholder", p);
    return id;
  }

  @Override
  public int spacerSpacer(OptionalInt flex) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (flex.isPresent()) { p.put("flex", flex.getAsInt()); }
    record(id, "spacerSpacer", p);
    return id;
  }

  @Override
  public int visibilityVisibility(Widget child, Optional<Widget> replacement, Optional<Boolean> visible, Optional<Boolean> maintainState, Optional<Boolean> maintainAnimation, Optional<Boolean> maintainSize, Optional<Boolean> maintainSemantics, Optional<Boolean> maintainInteractivity, Optional<Boolean> maintainFocusability) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    replacement.ifPresent(v -> p.put("replacement", byId.get(v.getId())));
    visible.ifPresent(v -> p.put("visible", v));
    maintainState.ifPresent(v -> p.put("maintainState", v));
    maintainAnimation.ifPresent(v -> p.put("maintainAnimation", v));
    maintainSize.ifPresent(v -> p.put("maintainSize", v));
    maintainSemantics.ifPresent(v -> p.put("maintainSemantics", v));
    maintainInteractivity.ifPresent(v -> p.put("maintainInteractivity", v));
    maintainFocusability.ifPresent(v -> p.put("maintainFocusability", v));
    record(id, "visibilityVisibility", p);
    return id;
  }
  @Override
  public int visibilityMaintain(Widget child, Optional<Boolean> visible) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    visible.ifPresent(v -> p.put("visible", v));
    record(id, "visibilityMaintain", p);
    return id;
  }
  @Override
  public int visibilityOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "visibilityOf", p);
    return id;
  }

  @Override
  public int rotatedBoxRotatedBox(int quarterTurns, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("quarterTurns", quarterTurns);
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "rotatedBoxRotatedBox", p);
    return id;
  }

  @Override
  public int baselineBaseline(double baseline, TextBaseline baselineType, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("baseline", baseline);
    p.put("baselineType", baselineType.ordinal());
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "baselineBaseline", p);
    return id;
  }

  @Override
  public int defaultTextStyleDefaultTextStyle(TextStyle style, Optional<TextAlign> textAlign, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalInt maxLines, Optional<TextWidthBasis> textWidthBasis, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("style", byId.get(style.getId()));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "defaultTextStyleDefaultTextStyle", p);
    return id;
  }
  @Override
  public int defaultTextStyleFallback() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "defaultTextStyleFallback", p);
    return id;
  }
  @Override
  public int defaultTextStyleMerge(Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalInt maxLines, Optional<TextWidthBasis> textWidthBasis, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "defaultTextStyleMerge", p);
    return id;
  }
  @Override
  public int defaultTextStyleOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "defaultTextStyleOf", p);
    return id;
  }

  @Override
  public int directionalityDirectionality(TextDirection textDirection, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("textDirection", textDirection.ordinal());
    p.put("child", byId.get(child.getId()));
    record(id, "directionalityDirectionality", p);
    return id;
  }
  @Override
  public int directionalityOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "directionalityOf", p);
    return id;
  }
  @Override
  public int directionalityMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "directionalityMaybeOf", p);
    return id;
  }

  @Override
  public int overflowBoxOverflowBox(Optional<AlignmentGeometry> alignment, OptionalDouble minWidth, OptionalDouble maxWidth, OptionalDouble minHeight, OptionalDouble maxHeight, Optional<OverflowBoxFit> fit, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (maxWidth.isPresent()) { p.put("maxWidth", maxWidth.getAsDouble()); }
    if (minHeight.isPresent()) { p.put("minHeight", minHeight.getAsDouble()); }
    if (maxHeight.isPresent()) { p.put("maxHeight", maxHeight.getAsDouble()); }
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "overflowBoxOverflowBox", p);
    return id;
  }

  @Override
  public int absorbPointerAbsorbPointer(Optional<Boolean> absorbing, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    absorbing.ifPresent(v -> p.put("absorbing", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "absorbPointerAbsorbPointer", p);
    return id;
  }

  @Override
  public int ignorePointerIgnorePointer(Optional<Boolean> ignoring, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    ignoring.ifPresent(v -> p.put("ignoring", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "ignorePointerIgnorePointer", p);
    return id;
  }

  @Override
  public int repaintBoundaryRepaintBoundary(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "repaintBoundaryRepaintBoundary", p);
    return id;
  }
  @Override
  public int repaintBoundaryWrap(Widget child, int childIndex) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("childIndex", childIndex);
    record(id, "repaintBoundaryWrap", p);
    return id;
  }

  @Override
  public int fractionalTranslationFractionalTranslation(Offset translation, Optional<Boolean> transformHitTests, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("translation", byId.get(translation.getId()));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "fractionalTranslationFractionalTranslation", p);
    return id;
  }

  @Override
  public int unconstrainedBoxUnconstrainedBox(Optional<Widget> child, Optional<TextDirection> textDirection, Optional<AlignmentGeometry> alignment, Optional<Axis> constrainedAxis, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    constrainedAxis.ifPresent(v -> p.put("constrainedAxis", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "unconstrainedBoxUnconstrainedBox", p);
    return id;
  }

  @Override
  public int flutterLogoFlutterLogo(OptionalDouble size, Optional<Color> textColor, Optional<FlutterLogoStyle> style, Optional<Duration> duration, Optional<Curve> curve) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    style.ifPresent(v -> p.put("style", v.ordinal()));
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    record(id, "flutterLogoFlutterLogo", p);
    return id;
  }

  @Override
  public int physicalModelPhysicalModel(Optional<BoxShape> shape, Optional<Clip> clipBehavior, Optional<BorderRadius> borderRadius, OptionalDouble elevation, Color color, Optional<Color> shadowColor, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    shape.ifPresent(v -> p.put("shape", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    p.put("color", byId.get(color.getId()));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "physicalModelPhysicalModel", p);
    return id;
  }

  @Override
  public int bannerBanner(Optional<Widget> child, String message, Optional<TextDirection> textDirection, BannerLocation location, Optional<TextDirection> layoutDirection, Optional<Color> color, Optional<BoxShadow> shadow) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("message", message);
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    p.put("location", location.ordinal());
    layoutDirection.ifPresent(v -> p.put("layoutDirection", v.ordinal()));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    record(id, "bannerBanner", p);
    return id;
  }

  @Override
  public int animatedContainerAnimatedContainer(Optional<AlignmentGeometry> alignment, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Decoration> decoration, Optional<Decoration> foregroundDecoration, OptionalDouble width, OptionalDouble height, Optional<BoxConstraints> constraints, Optional<EdgeInsetsGeometry> margin, Optional<AlignmentGeometry> transformAlignment, Optional<Widget> child, Optional<Clip> clipBehavior, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    foregroundDecoration.ifPresent(v -> p.put("foregroundDecoration", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    transformAlignment.ifPresent(v -> p.put("transformAlignment", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedContainerAnimatedContainer", p);
    return id;
  }

  @Override
  public int animatedOpacityAnimatedOpacity(Optional<Widget> child, double opacity, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd, Optional<Boolean> alwaysIncludeSemantics) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("opacity", opacity);
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    record(id, "animatedOpacityAnimatedOpacity", p);
    return id;
  }

  @Override
  public int animatedPaddingAnimatedPadding(EdgeInsetsGeometry padding, Optional<Widget> child, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("padding", byId.get(padding.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedPaddingAnimatedPadding", p);
    return id;
  }

  @Override
  public int animatedAlignAnimatedAlign(AlignmentGeometry alignment, Optional<Widget> child, OptionalDouble heightFactor, OptionalDouble widthFactor, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("alignment", byId.get(alignment.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedAlignAnimatedAlign", p);
    return id;
  }

  @Override
  public int listViewListView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometry> padding, OptionalDouble itemExtent, Optional<Widget> prototypeItem, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<Widget>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (itemExtent.isPresent()) { p.put("itemExtent", itemExtent.getAsDouble()); }
    prototypeItem.ifPresent(v -> p.put("prototypeItem", byId.get(v.getId())));
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (semanticChildCount.isPresent()) { p.put("semanticChildCount", semanticChildCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "listViewListView", p);
    return id;
  }
  @Override
  public int listViewBuilder(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometry> padding, OptionalDouble itemExtent, Optional<Widget> prototypeItem, BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (itemCount.isPresent()) {
      java.util.List<Object> __children = new java.util.ArrayList<>();
      BuildContext __ctx = EwtWebCapture.stubContext();
      for (int __i = 0; __i < itemCount.getAsInt(); __i++) {
        Widget __w = itemBuilder.apply(__ctx, __i);
        if (__w == null) break;
        __children.add(byId.get(__w.getId()));
      }
      p.put("children", __children);
    }
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (itemExtent.isPresent()) { p.put("itemExtent", itemExtent.getAsDouble()); }
    prototypeItem.ifPresent(v -> p.put("prototypeItem", byId.get(v.getId())));
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    if (semanticChildCount.isPresent()) { p.put("semanticChildCount", semanticChildCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "listViewListView", p);
    return id;
  }
  @Override
  public int listViewSeparated(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometry> padding, BiFunction<BuildContext, Integer, Widget> itemBuilder, BiFunction<BuildContext, Integer, Widget> separatorBuilder, int itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    p.put("itemBuilder", nextCallbackId++);
    p.put("separatorBuilder", nextCallbackId++);
    p.put("itemCount", itemCount);
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "listViewSeparated", p);
    return id;
  }

  @Override
  public int gridViewCount(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometry> padding, int crossAxisCount, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, OptionalDouble mainAxisExtent, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<Widget>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    p.put("crossAxisCount", crossAxisCount);
    if (mainAxisSpacing.isPresent()) { p.put("mainAxisSpacing", mainAxisSpacing.getAsDouble()); }
    if (crossAxisSpacing.isPresent()) { p.put("crossAxisSpacing", crossAxisSpacing.getAsDouble()); }
    if (childAspectRatio.isPresent()) { p.put("childAspectRatio", childAspectRatio.getAsDouble()); }
    if (mainAxisExtent.isPresent()) { p.put("mainAxisExtent", mainAxisExtent.getAsDouble()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (semanticChildCount.isPresent()) { p.put("semanticChildCount", semanticChildCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "gridViewCount", p);
    return id;
  }
  @Override
  public int gridViewExtent(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, Optional<EdgeInsetsGeometry> padding, double maxCrossAxisExtent, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, OptionalDouble mainAxisExtent, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalDouble cacheExtent, Optional<List<Widget>> children, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    p.put("maxCrossAxisExtent", maxCrossAxisExtent);
    if (mainAxisSpacing.isPresent()) { p.put("mainAxisSpacing", mainAxisSpacing.getAsDouble()); }
    if (crossAxisSpacing.isPresent()) { p.put("crossAxisSpacing", crossAxisSpacing.getAsDouble()); }
    if (childAspectRatio.isPresent()) { p.put("childAspectRatio", childAspectRatio.getAsDouble()); }
    if (mainAxisExtent.isPresent()) { p.put("mainAxisExtent", mainAxisExtent.getAsDouble()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (semanticChildCount.isPresent()) { p.put("semanticChildCount", semanticChildCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "gridViewExtent", p);
    return id;
  }

  @Override
  public int pageViewPageView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> pageSnapping, Optional<Consumer<Integer>> onPageChanged, Optional<List<Widget>> children, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> allowImplicitScrolling, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior, Optional<Boolean> padEnds) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    pageSnapping.ifPresent(v -> p.put("pageSnapping", v));
    if (onPageChanged.isPresent()) { int __cb_onPageChanged = nextCallbackId++; p.put("onPageChanged", __cb_onPageChanged); java.util.function.Consumer<Integer> __h_onPageChanged = onPageChanged.get(); callbacks.put(__cb_onPageChanged, (java.util.function.Consumer<Object>)(v -> __h_onPageChanged.accept(((Number) v).intValue()))); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    allowImplicitScrolling.ifPresent(v -> p.put("allowImplicitScrolling", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    padEnds.ifPresent(v -> p.put("padEnds", v));
    record(id, "pageViewPageView", p);
    return id;
  }
  @Override
  public int pageViewBuilder(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> pageSnapping, Optional<Consumer<Integer>> onPageChanged, BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt itemCount, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> allowImplicitScrolling, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior, Optional<Boolean> padEnds) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    pageSnapping.ifPresent(v -> p.put("pageSnapping", v));
    if (onPageChanged.isPresent()) { int __cb_onPageChanged = nextCallbackId++; p.put("onPageChanged", __cb_onPageChanged); java.util.function.Consumer<Integer> __h_onPageChanged = onPageChanged.get(); callbacks.put(__cb_onPageChanged, (java.util.function.Consumer<Object>)(v -> __h_onPageChanged.accept(((Number) v).intValue()))); }
    p.put("itemBuilder", nextCallbackId++);
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    allowImplicitScrolling.ifPresent(v -> p.put("allowImplicitScrolling", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    padEnds.ifPresent(v -> p.put("padEnds", v));
    record(id, "pageViewBuilder", p);
    return id;
  }

  @Override
  public int listWheelScrollViewListWheelScrollView(OptionalDouble diameterRatio, OptionalDouble perspective, OptionalDouble offAxisFraction, Optional<Boolean> useMagnifier, OptionalDouble magnification, OptionalDouble overAndUnderCenterOpacity, double itemExtent, OptionalDouble squeeze, Optional<Consumer<Integer>> onSelectedItemChanged, Optional<Boolean> renderChildrenOutsideViewport, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior, Optional<String> restorationId, Optional<DragStartBehavior> dragStartBehavior, Optional<ChangeReportingBehavior> changeReportingBehavior, List<Widget> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (diameterRatio.isPresent()) { p.put("diameterRatio", diameterRatio.getAsDouble()); }
    if (perspective.isPresent()) { p.put("perspective", perspective.getAsDouble()); }
    if (offAxisFraction.isPresent()) { p.put("offAxisFraction", offAxisFraction.getAsDouble()); }
    useMagnifier.ifPresent(v -> p.put("useMagnifier", v));
    if (magnification.isPresent()) { p.put("magnification", magnification.getAsDouble()); }
    if (overAndUnderCenterOpacity.isPresent()) { p.put("overAndUnderCenterOpacity", overAndUnderCenterOpacity.getAsDouble()); }
    p.put("itemExtent", itemExtent);
    if (squeeze.isPresent()) { p.put("squeeze", squeeze.getAsDouble()); }
    if (onSelectedItemChanged.isPresent()) { int __cb_onSelectedItemChanged = nextCallbackId++; p.put("onSelectedItemChanged", __cb_onSelectedItemChanged); java.util.function.Consumer<Integer> __h_onSelectedItemChanged = onSelectedItemChanged.get(); callbacks.put(__cb_onSelectedItemChanged, (java.util.function.Consumer<Object>)(v -> __h_onSelectedItemChanged.accept(((Number) v).intValue()))); }
    renderChildrenOutsideViewport.ifPresent(v -> p.put("renderChildrenOutsideViewport", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    changeReportingBehavior.ifPresent(v -> p.put("changeReportingBehavior", v.ordinal()));
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "listWheelScrollViewListWheelScrollView", p);
    return id;
  }

  @Override
  public int animatedSizeAnimatedSize(Optional<Widget> child, Optional<AlignmentGeometry> alignment, Optional<Curve> curve, Duration duration, Optional<Duration> reverseDuration, Optional<Clip> clipBehavior, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedSizeAnimatedSize", p);
    return id;
  }

  @Override
  public int animatedScaleAnimatedScale(Optional<Widget> child, double scale, Optional<Alignment> alignment, Optional<FilterQuality> filterQuality, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("scale", scale);
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedScaleAnimatedScale", p);
    return id;
  }

  @Override
  public int animatedRotationAnimatedRotation(Optional<Widget> child, double turns, Optional<Alignment> alignment, Optional<FilterQuality> filterQuality, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("turns", turns);
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedRotationAnimatedRotation", p);
    return id;
  }

  @Override
  public int animatedSlideAnimatedSlide(Optional<Widget> child, Offset offset, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("offset", byId.get(offset.getId()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedSlideAnimatedSlide", p);
    return id;
  }

  @Override
  public int animatedCrossFadeAnimatedCrossFade(Widget firstChild, Widget secondChild, Optional<Curve> firstCurve, Optional<Curve> secondCurve, Optional<Curve> sizeCurve, Optional<AlignmentGeometry> alignment, CrossFadeState crossFadeState, Duration duration, Optional<Duration> reverseDuration, Optional<Boolean> excludeBottomFocus, Optional<Clip> clipBehavior, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("firstChild", byId.get(firstChild.getId()));
    p.put("secondChild", byId.get(secondChild.getId()));
    firstCurve.ifPresent(v -> p.put("firstCurve", byId.get(v.getId())));
    secondCurve.ifPresent(v -> p.put("secondCurve", byId.get(v.getId())));
    sizeCurve.ifPresent(v -> p.put("sizeCurve", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    p.put("crossFadeState", crossFadeState.ordinal());
    p.put("duration", byId.get(duration.getId()));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    excludeBottomFocus.ifPresent(v -> p.put("excludeBottomFocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedCrossFadeAnimatedCrossFade", p);
    return id;
  }

  @Override
  public int slideTransitionSlideTransition(Animation position, Optional<Boolean> transformHitTests, Optional<TextDirection> textDirection, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("position", byId.get(position.getId()));
    transformHitTests.ifPresent(v -> p.put("transformHitTests", v));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "slideTransitionSlideTransition", p);
    return id;
  }

  @Override
  public int sizeTransitionSizeTransition(Optional<Axis> axis, Animation sizeFactor, OptionalDouble axisAlignment, Optional<AlignmentGeometry> alignment, OptionalDouble fixedCrossAxisSizeFactor, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    axis.ifPresent(v -> p.put("axis", v.ordinal()));
    p.put("sizeFactor", byId.get(sizeFactor.getId()));
    if (axisAlignment.isPresent()) { p.put("axisAlignment", axisAlignment.getAsDouble()); }
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (fixedCrossAxisSizeFactor.isPresent()) { p.put("fixedCrossAxisSizeFactor", fixedCrossAxisSizeFactor.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizeTransitionSizeTransition", p);
    return id;
  }

  @Override
  public int indexedStackIndexedStack(Optional<AlignmentGeometry> alignment, Optional<TextDirection> textDirection, Optional<Clip> clipBehavior, Optional<StackFit> sizing, OptionalInt index, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    sizing.ifPresent(v -> p.put("sizing", v.ordinal()));
    if (index.isPresent()) { p.put("index", index.getAsInt()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "indexedStackIndexedStack", p);
    return id;
  }

  @Override
  public int interactiveViewerInteractiveViewer(Optional<Clip> clipBehavior, Optional<PanAxis> panAxis, Optional<EdgeInsets> boundaryMargin, Optional<Boolean> constrained, OptionalDouble maxScale, OptionalDouble minScale, OptionalDouble interactionEndFrictionCoefficient, Optional<Consumer<ScaleEndDetails>> onInteractionEnd, Optional<Consumer<ScaleStartDetails>> onInteractionStart, Optional<Consumer<ScaleUpdateDetails>> onInteractionUpdate, Optional<Boolean> panEnabled, Optional<Boolean> scaleEnabled, OptionalDouble scaleFactor, Optional<Alignment> alignment, Optional<Boolean> trackpadScrollCausesScale, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    panAxis.ifPresent(v -> p.put("panAxis", v.ordinal()));
    boundaryMargin.ifPresent(v -> p.put("boundaryMargin", byId.get(v.getId())));
    constrained.ifPresent(v -> p.put("constrained", v));
    if (maxScale.isPresent()) { p.put("maxScale", maxScale.getAsDouble()); }
    if (minScale.isPresent()) { p.put("minScale", minScale.getAsDouble()); }
    if (interactionEndFrictionCoefficient.isPresent()) { p.put("interactionEndFrictionCoefficient", interactionEndFrictionCoefficient.getAsDouble()); }
    if (onInteractionEnd != null) { p.put("onInteractionEnd", nextCallbackId++); }
    if (onInteractionStart != null) { p.put("onInteractionStart", nextCallbackId++); }
    if (onInteractionUpdate != null) { p.put("onInteractionUpdate", nextCallbackId++); }
    panEnabled.ifPresent(v -> p.put("panEnabled", v));
    scaleEnabled.ifPresent(v -> p.put("scaleEnabled", v));
    if (scaleFactor.isPresent()) { p.put("scaleFactor", scaleFactor.getAsDouble()); }
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    trackpadScrollCausesScale.ifPresent(v -> p.put("trackpadScrollCausesScale", v));
    p.put("child", byId.get(child.getId()));
    record(id, "interactiveViewerInteractiveViewer", p);
    return id;
  }

  @Override
  public <T extends NativeObj> int draggableDraggable(Widget child, Widget feedback, Optional<NativeObj> data, Optional<Axis> axis, Optional<Widget> childWhenDragging, Optional<Offset> feedbackOffset, Optional<TriFunction<Draggable, BuildContext, Offset, Offset>> dragAnchorStrategy, Optional<Axis> affinity, OptionalInt maxSimultaneousDrags, Optional<Runnable> onDragStarted, Optional<Consumer<DragUpdateDetails>> onDragUpdate, Optional<BiConsumer<Velocity, Offset>> onDraggableCanceled, Optional<Consumer<DraggableDetails>> onDragEnd, Optional<Runnable> onDragCompleted, Optional<Boolean> ignoringFeedbackSemantics, Optional<Boolean> ignoringFeedbackPointer, Optional<Boolean> rootOverlay, Optional<HitTestBehavior> hitTestBehavior, Optional<Function<Integer, Boolean>> allowedButtonsFilter) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("feedback", byId.get(feedback.getId()));
    p.put("data", data);
    axis.ifPresent(v -> p.put("axis", v.ordinal()));
    childWhenDragging.ifPresent(v -> p.put("childWhenDragging", byId.get(v.getId())));
    feedbackOffset.ifPresent(v -> p.put("feedbackOffset", byId.get(v.getId())));
    if (dragAnchorStrategy != null) { p.put("dragAnchorStrategy", nextCallbackId++); }
    affinity.ifPresent(v -> p.put("affinity", v.ordinal()));
    if (maxSimultaneousDrags.isPresent()) { p.put("maxSimultaneousDrags", maxSimultaneousDrags.getAsInt()); }
    if (onDragStarted.isPresent()) { int __cb_onDragStarted = nextCallbackId++; p.put("onDragStarted", __cb_onDragStarted); callbacks.put(__cb_onDragStarted, onDragStarted.get()); }
    if (onDragUpdate != null) { p.put("onDragUpdate", nextCallbackId++); }
    if (onDraggableCanceled != null) { p.put("onDraggableCanceled", nextCallbackId++); }
    if (onDragEnd != null) { p.put("onDragEnd", nextCallbackId++); }
    if (onDragCompleted.isPresent()) { int __cb_onDragCompleted = nextCallbackId++; p.put("onDragCompleted", __cb_onDragCompleted); callbacks.put(__cb_onDragCompleted, onDragCompleted.get()); }
    ignoringFeedbackSemantics.ifPresent(v -> p.put("ignoringFeedbackSemantics", v));
    ignoringFeedbackPointer.ifPresent(v -> p.put("ignoringFeedbackPointer", v));
    rootOverlay.ifPresent(v -> p.put("rootOverlay", v));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    if (allowedButtonsFilter != null) { p.put("allowedButtonsFilter", nextCallbackId++); }
    record(id, "draggableDraggable", p);
    return id;
  }

  @Override
  public <T extends NativeObj> int dragTargetDragTarget(TriFunction<BuildContext, List<NativeObj>, List<NativeObj>, Widget> builder, Optional<Function<NativeObj, Boolean>> onWillAccept, Optional<Function<DragTargetDetails, Boolean>> onWillAcceptWithDetails, Optional<Consumer<NativeObj>> onAccept, Optional<Consumer<DragTargetDetails>> onAcceptWithDetails, Optional<Consumer<NativeObj>> onLeave, Optional<Consumer<DragTargetDetails>> onMove, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    Widget __child = builder.apply(EwtWebCapture.stubContext(), java.util.List.of(), java.util.List.of());
    p.put("child", byId.get(__child.getId()));
    if (onWillAccept != null) { p.put("onWillAccept", nextCallbackId++); }
    if (onWillAcceptWithDetails != null) { p.put("onWillAcceptWithDetails", nextCallbackId++); }
    if (onAccept != null) { p.put("onAccept", nextCallbackId++); }
    if (onAcceptWithDetails != null) { p.put("onAcceptWithDetails", nextCallbackId++); }
    if (onLeave != null) { p.put("onLeave", nextCallbackId++); }
    if (onMove != null) { p.put("onMove", nextCallbackId++); }
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "dragTargetDragTarget", p);
    return id;
  }

  @Override
  public int heroHero(NativeObj tag, Optional<PentaFunction<BuildContext, Animation, HeroFlightDirection, BuildContext, BuildContext, Widget>> flightShuttleBuilder, Optional<Boolean> transitionOnUserGestures, Optional<Curve> curve, Optional<Curve> reverseCurve, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("tag", byId.get(tag.getId()));
    if (flightShuttleBuilder != null) { p.put("flightShuttleBuilder", nextCallbackId++); }
    transitionOnUserGestures.ifPresent(v -> p.put("transitionOnUserGestures", v));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    reverseCurve.ifPresent(v -> p.put("reverseCurve", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "heroHero", p);
    return id;
  }

  @Override
  public int animatedSwitcherAnimatedSwitcher(Optional<Widget> child, Duration duration, Optional<Duration> reverseDuration, Optional<Curve> switchInCurve, Optional<Curve> switchOutCurve, Optional<BiFunction<Widget, Animation, Widget>> transitionBuilder, Optional<BiFunction<Widget, List<Widget>, Widget>> layoutBuilder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    switchInCurve.ifPresent(v -> p.put("switchInCurve", byId.get(v.getId())));
    switchOutCurve.ifPresent(v -> p.put("switchOutCurve", byId.get(v.getId())));
    if (transitionBuilder != null) { p.put("transitionBuilder", nextCallbackId++); }
    if (layoutBuilder != null) { p.put("layoutBuilder", nextCallbackId++); }
    record(id, "animatedSwitcherAnimatedSwitcher", p);
    return id;
  }
  @Override
  public int animatedSwitcherDefaultTransitionBuilder(Widget child, Animation animation) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("animation", byId.get(animation.getId()));
    record(id, "animatedSwitcherDefaultTransitionBuilder", p);
    return id;
  }
  @Override
  public int animatedSwitcherDefaultLayoutBuilder(Widget currentChild, List<Widget> previousChildren) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("currentChild", byId.get(currentChild.getId()));
    p.put("previousChildren", previousChildren.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "animatedSwitcherDefaultLayoutBuilder", p);
    return id;
  }

  @Override
  public int colorFilterMode(Color color, BlendMode blendMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("color", byId.get(color.getId()));
    p.put("blendMode", blendMode.ordinal());
    record(id, "colorFilterMode", p);
    return id;
  }
  @Override
  public int colorFilterLinearToSrgbGamma() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "colorFilterLinearToSrgbGamma", p);
    return id;
  }
  @Override
  public int colorFilterSrgbToLinearGamma() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "colorFilterSrgbToLinearGamma", p);
    return id;
  }
  @Override
  public int colorFilterSaturation(double saturation) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("saturation", saturation);
    record(id, "colorFilterSaturation", p);
    return id;
  }

  @Override
  public int backdropFilterBackdropFilter(Optional<ImageFilter> filter, Optional<Widget> child, Optional<BlendMode> blendMode, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    filter.ifPresent(v -> p.put("filter", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    blendMode.ifPresent(v -> p.put("blendMode", v.ordinal()));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "backdropFilterBackdropFilter", p);
    return id;
  }
  @Override
  public int backdropFilterGrouped(Optional<ImageFilter> filter, Optional<Widget> child, Optional<BlendMode> blendMode, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    filter.ifPresent(v -> p.put("filter", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    blendMode.ifPresent(v -> p.put("blendMode", v.ordinal()));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "backdropFilterGrouped", p);
    return id;
  }

  @Override
  public int imageFilterBlur(OptionalDouble sigmaX, OptionalDouble sigmaY, Optional<TileMode> tileMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (sigmaX.isPresent()) { p.put("sigmaX", sigmaX.getAsDouble()); }
    if (sigmaY.isPresent()) { p.put("sigmaY", sigmaY.getAsDouble()); }
    tileMode.ifPresent(v -> p.put("tileMode", v.ordinal()));
    record(id, "imageFilterBlur", p);
    return id;
  }
  @Override
  public int imageFilterDilate(OptionalDouble radiusX, OptionalDouble radiusY) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (radiusX.isPresent()) { p.put("radiusX", radiusX.getAsDouble()); }
    if (radiusY.isPresent()) { p.put("radiusY", radiusY.getAsDouble()); }
    record(id, "imageFilterDilate", p);
    return id;
  }
  @Override
  public int imageFilterErode(OptionalDouble radiusX, OptionalDouble radiusY) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (radiusX.isPresent()) { p.put("radiusX", radiusX.getAsDouble()); }
    if (radiusY.isPresent()) { p.put("radiusY", radiusY.getAsDouble()); }
    record(id, "imageFilterErode", p);
    return id;
  }
  @Override
  public int imageFilterCompose(ImageFilter outer, ImageFilter inner) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("outer", byId.get(outer.getId()));
    p.put("inner", byId.get(inner.getId()));
    record(id, "imageFilterCompose", p);
    return id;
  }

  @Override
  public int colorFilteredColorFiltered(ColorFilter colorFilter, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("colorFilter", byId.get(colorFilter.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "colorFilteredColorFiltered", p);
    return id;
  }

  @Override
  public int imageFilteredImageFiltered(ImageFilter imageFilter, Optional<Widget> child, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("imageFilter", byId.get(imageFilter.getId()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "imageFilteredImageFiltered", p);
    return id;
  }

  @Override
  public int heroModeHeroMode(Widget child, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "heroModeHeroMode", p);
    return id;
  }

  @Override
  public int blockSemanticsBlockSemantics(Optional<Boolean> blocking, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    blocking.ifPresent(v -> p.put("blocking", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "blockSemanticsBlockSemantics", p);
    return id;
  }

  @Override
  public int mergeSemanticsMergeSemantics(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "mergeSemanticsMergeSemantics", p);
    return id;
  }

  @Override
  public int excludeSemanticsExcludeSemantics(Optional<Boolean> excluding, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    excluding.ifPresent(v -> p.put("excluding", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "excludeSemanticsExcludeSemantics", p);
    return id;
  }

  @Override
  public int indexedSemanticsIndexedSemantics(int index, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("index", index);
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "indexedSemanticsIndexedSemantics", p);
    return id;
  }

  @Override
  public int automaticKeepAliveAutomaticKeepAlive(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "automaticKeepAliveAutomaticKeepAlive", p);
    return id;
  }

  @Override
  public int sliverToBoxAdapterSliverToBoxAdapter(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sliverToBoxAdapterSliverToBoxAdapter", p);
    return id;
  }

  @Override
  public int listBodyListBody(Optional<Axis> mainAxis, Optional<Boolean> reverse, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    mainAxis.ifPresent(v -> p.put("mainAxis", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "listBodyListBody", p);
    return id;
  }

  @Override
  public int gridPaperGridPaper(Optional<Color> color, OptionalDouble interval, OptionalInt divisions, OptionalInt subdivisions, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (interval.isPresent()) { p.put("interval", interval.getAsDouble()); }
    if (divisions.isPresent()) { p.put("divisions", divisions.getAsInt()); }
    if (subdivisions.isPresent()) { p.put("subdivisions", subdivisions.getAsInt()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "gridPaperGridPaper", p);
    return id;
  }

  @Override
  public int navigationToolbarNavigationToolbar(Optional<Widget> leading, Optional<Widget> middle, Optional<Widget> trailing, Optional<Boolean> centerMiddle, OptionalDouble middleSpacing) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    middle.ifPresent(v -> p.put("middle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    centerMiddle.ifPresent(v -> p.put("centerMiddle", v));
    if (middleSpacing.isPresent()) { p.put("middleSpacing", middleSpacing.getAsDouble()); }
    record(id, "navigationToolbarNavigationToolbar", p);
    return id;
  }

  @Override
  public int checkedModeBannerCheckedModeBanner(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "checkedModeBannerCheckedModeBanner", p);
    return id;
  }

  @Override
  public int ignoreBaselineIgnoreBaseline(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "ignoreBaselineIgnoreBaseline", p);
    return id;
  }

  @Override
  public int tickerModeTickerMode(boolean enabled, Widget child, Optional<Boolean> forceFrames) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("enabled", enabled);
    p.put("child", byId.get(child.getId()));
    forceFrames.ifPresent(v -> p.put("forceFrames", v));
    record(id, "tickerModeTickerMode", p);
    return id;
  }
  @Override
  public int tickerModeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "tickerModeOf", p);
    return id;
  }
  @Override
  public int tickerModeGetNotifier(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "tickerModeGetNotifier", p);
    return id;
  }
  @Override
  public int tickerModeGetValuesNotifier(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "tickerModeGetValuesNotifier", p);
    return id;
  }
  @Override
  public int tickerModeMerge(Optional<Boolean> enabled, Optional<Boolean> forceFrames, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    enabled.ifPresent(v -> p.put("enabled", v));
    forceFrames.ifPresent(v -> p.put("forceFrames", v));
    p.put("child", byId.get(child.getId()));
    record(id, "tickerModeMerge", p);
    return id;
  }

  @Override
  public int tapRegionSurfaceTapRegionSurface(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "tapRegionSurfaceTapRegionSurface", p);
    return id;
  }

  @Override
  public int lookupBoundaryLookupBoundary(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "lookupBoundaryLookupBoundary", p);
    return id;
  }
  @Override
  public <T extends InheritedWidget> int lookupBoundaryDependOnInheritedWidgetOfExactType(BuildContext context, Optional<NativeObj> aspect) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    aspect.ifPresent(v -> p.put("aspect", byId.get(v.getId())));
    record(id, "lookupBoundaryDependOnInheritedWidgetOfExactType", p);
    return id;
  }
  @Override
  public <T extends InheritedWidget> int lookupBoundaryGetInheritedWidgetOfExactType(BuildContext context, Optional<NativeObj> aspect) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    aspect.ifPresent(v -> p.put("aspect", byId.get(v.getId())));
    record(id, "lookupBoundaryGetInheritedWidgetOfExactType", p);
    return id;
  }
  @Override
  public <T extends Widget> int lookupBoundaryFindAncestorWidgetOfExactType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryFindAncestorWidgetOfExactType", p);
    return id;
  }
  @Override
  public <T extends State<StatefulWidget>> int lookupBoundaryFindAncestorStateOfType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryFindAncestorStateOfType", p);
    return id;
  }
  @Override
  public <T extends State<StatefulWidget>> int lookupBoundaryFindRootAncestorStateOfType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryFindRootAncestorStateOfType", p);
    return id;
  }
  @Override
  public <T extends RenderObject> int lookupBoundaryFindAncestorRenderObjectOfType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryFindAncestorRenderObjectOfType", p);
    return id;
  }
  @Override
  public int lookupBoundaryDebugIsHidingAncestorWidgetOfExactType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryDebugIsHidingAncestorWidgetOfExactType", p);
    return id;
  }
  @Override
  public int lookupBoundaryDebugIsHidingAncestorStateOfType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryDebugIsHidingAncestorStateOfType", p);
    return id;
  }
  @Override
  public int lookupBoundaryDebugIsHidingAncestorRenderObjectOfType(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "lookupBoundaryDebugIsHidingAncestorRenderObjectOfType", p);
    return id;
  }

  @Override
  public int semanticsDebuggerSemanticsDebugger(Widget child, Optional<TextStyle> labelStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    record(id, "semanticsDebuggerSemanticsDebugger", p);
    return id;
  }

  @Override
  public int excludeFocusExcludeFocus(Optional<Boolean> excluding, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    excluding.ifPresent(v -> p.put("excluding", v));
    p.put("child", byId.get(child.getId()));
    record(id, "excludeFocusExcludeFocus", p);
    return id;
  }

  @Override
  public int excludeFocusTraversalExcludeFocusTraversal(Optional<Boolean> excluding, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    excluding.ifPresent(v -> p.put("excluding", v));
    p.put("child", byId.get(child.getId()));
    record(id, "excludeFocusTraversalExcludeFocusTraversal", p);
    return id;
  }

  @Override
  public int autofillGroupAutofillGroup(Widget child, Optional<AutofillContextAction> onDisposeAction) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    onDisposeAction.ifPresent(v -> p.put("onDisposeAction", v.ordinal()));
    record(id, "autofillGroupAutofillGroup", p);
    return id;
  }

  @Override
  public int positionedDirectionalPositionedDirectional(OptionalDouble start, OptionalDouble top, OptionalDouble end, OptionalDouble bottom, OptionalDouble width, OptionalDouble height, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (start.isPresent()) { p.put("start", start.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (end.isPresent()) { p.put("end", end.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "positionedDirectionalPositionedDirectional", p);
    return id;
  }

  @Override
  public int verticalDividerVerticalDivider(OptionalDouble width, OptionalDouble thickness, OptionalDouble indent, OptionalDouble endIndent, Optional<Color> color, Optional<BorderRadiusGeometry> radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    if (indent.isPresent()) { p.put("indent", indent.getAsDouble()); }
    if (endIndent.isPresent()) { p.put("endIndent", endIndent.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    record(id, "verticalDividerVerticalDivider", p);
    return id;
  }

  @Override
  public int expandIconExpandIcon(Optional<Boolean> isExpanded, OptionalDouble size, Optional<Consumer<Boolean>> onPressed, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Color> disabledColor, Optional<Color> expandedColor, Optional<Color> splashColor, Optional<Color> highlightColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    isExpanded.ifPresent(v -> p.put("isExpanded", v));
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); java.util.function.Consumer<Boolean> __h_onPressed = onPressed.get(); callbacks.put(__cb_onPressed, (java.util.function.Consumer<Object>)(v -> __h_onPressed.accept((Boolean) v))); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    expandedColor.ifPresent(v -> p.put("expandedColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    record(id, "expandIconExpandIcon", p);
    return id;
  }

  @Override
  public int sliverPaddingSliverPadding(EdgeInsetsGeometry padding, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("padding", byId.get(padding.getId()));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "sliverPaddingSliverPadding", p);
    return id;
  }

  @Override
  public int sliverOpacitySliverOpacity(double opacity, Optional<Boolean> alwaysIncludeSemantics, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("opacity", opacity);
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "sliverOpacitySliverOpacity", p);
    return id;
  }

  @Override
  public int sliverIgnorePointerSliverIgnorePointer(Optional<Boolean> ignoring, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    ignoring.ifPresent(v -> p.put("ignoring", v));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "sliverIgnorePointerSliverIgnorePointer", p);
    return id;
  }

  @Override
  public int sliverOffstageSliverOffstage(Optional<Boolean> offstage, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    offstage.ifPresent(v -> p.put("offstage", v));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "sliverOffstageSliverOffstage", p);
    return id;
  }

  @Override
  public int sliverSafeAreaSliverSafeArea(Optional<Boolean> left, Optional<Boolean> top, Optional<Boolean> right, Optional<Boolean> bottom, Optional<EdgeInsets> minimum, Widget sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    left.ifPresent(v -> p.put("left", v));
    top.ifPresent(v -> p.put("top", v));
    right.ifPresent(v -> p.put("right", v));
    bottom.ifPresent(v -> p.put("bottom", v));
    minimum.ifPresent(v -> p.put("minimum", byId.get(v.getId())));
    p.put("sliver", byId.get(sliver.getId()));
    record(id, "sliverSafeAreaSliverSafeArea", p);
    return id;
  }

  @Override
  public int sliverVisibilitySliverVisibility(Widget sliver, Optional<Widget> replacementSliver, Optional<Boolean> visible, Optional<Boolean> maintainState, Optional<Boolean> maintainAnimation, Optional<Boolean> maintainSize, Optional<Boolean> maintainSemantics, Optional<Boolean> maintainInteractivity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("sliver", byId.get(sliver.getId()));
    replacementSliver.ifPresent(v -> p.put("replacementSliver", byId.get(v.getId())));
    visible.ifPresent(v -> p.put("visible", v));
    maintainState.ifPresent(v -> p.put("maintainState", v));
    maintainAnimation.ifPresent(v -> p.put("maintainAnimation", v));
    maintainSize.ifPresent(v -> p.put("maintainSize", v));
    maintainSemantics.ifPresent(v -> p.put("maintainSemantics", v));
    maintainInteractivity.ifPresent(v -> p.put("maintainInteractivity", v));
    record(id, "sliverVisibilitySliverVisibility", p);
    return id;
  }
  @Override
  public int sliverVisibilityMaintain(Widget sliver, Optional<Widget> replacementSliver, Optional<Boolean> visible) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("sliver", byId.get(sliver.getId()));
    replacementSliver.ifPresent(v -> p.put("replacementSliver", byId.get(v.getId())));
    visible.ifPresent(v -> p.put("visible", v));
    record(id, "sliverVisibilityMaintain", p);
    return id;
  }

  @Override
  public int sliverMainAxisGroupSliverMainAxisGroup(List<Widget> slivers) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("slivers", slivers.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "sliverMainAxisGroupSliverMainAxisGroup", p);
    return id;
  }

  @Override
  public int sliverCrossAxisGroupSliverCrossAxisGroup(List<Widget> slivers) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("slivers", slivers.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "sliverCrossAxisGroupSliverCrossAxisGroup", p);
    return id;
  }

  @Override
  public int sliverFillRemainingSliverFillRemaining(Optional<Widget> child, Optional<Boolean> hasScrollBody, Optional<Boolean> fillOverscroll) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    hasScrollBody.ifPresent(v -> p.put("hasScrollBody", v));
    fillOverscroll.ifPresent(v -> p.put("fillOverscroll", v));
    record(id, "sliverFillRemainingSliverFillRemaining", p);
    return id;
  }

  @Override
  public int sliverEnsureSemanticsSliverEnsureSemantics(Widget sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("sliver", byId.get(sliver.getId()));
    record(id, "sliverEnsureSemanticsSliverEnsureSemantics", p);
    return id;
  }

  @Override
  public int sliverConstrainedCrossAxisSliverConstrainedCrossAxis(double maxExtent, Widget sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("maxExtent", maxExtent);
    p.put("sliver", byId.get(sliver.getId()));
    record(id, "sliverConstrainedCrossAxisSliverConstrainedCrossAxis", p);
    return id;
  }

  @Override
  public int customScrollViewCustomScrollView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Boolean> primary, Optional<Boolean> shrinkWrap, OptionalDouble anchor, OptionalDouble cacheExtent, Optional<SliverPaintOrder> paintOrder, Optional<List<Widget>> slivers, OptionalInt semanticChildCount, Optional<DragStartBehavior> dragStartBehavior, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior, Optional<String> restorationId, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    primary.ifPresent(v -> p.put("primary", v));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    if (anchor.isPresent()) { p.put("anchor", anchor.getAsDouble()); }
    if (cacheExtent.isPresent()) { p.put("cacheExtent", cacheExtent.getAsDouble()); }
    paintOrder.ifPresent(v -> p.put("paintOrder", v.ordinal()));
    slivers.ifPresent(v -> p.put("slivers", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (semanticChildCount.isPresent()) { p.put("semanticChildCount", semanticChildCount.getAsInt()); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    record(id, "customScrollViewCustomScrollView", p);
    return id;
  }

  @Override
  public int drawerHeaderDrawerHeader(Optional<Decoration> decoration, Optional<EdgeInsetsGeometry> margin, Optional<EdgeInsetsGeometry> padding, Optional<Duration> duration, Optional<Curve> curve, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "drawerHeaderDrawerHeader", p);
    return id;
  }

  @Override
  public int selectionAreaSelectionArea(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "selectionAreaSelectionArea", p);
    return id;
  }

  @Override
  public int sizeChangedLayoutNotifierSizeChangedLayoutNotifier(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sizeChangedLayoutNotifierSizeChangedLayoutNotifier", p);
    return id;
  }

  @Override
  public int draggableScrollableActuatorDraggableScrollableActuator(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "draggableScrollableActuatorDraggableScrollableActuator", p);
    return id;
  }
  @Override
  public int draggableScrollableActuatorReset(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "draggableScrollableActuatorReset", p);
    return id;
  }

  @Override
  public int scrollNotificationObserverScrollNotificationObserver(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "scrollNotificationObserverScrollNotificationObserver", p);
    return id;
  }

  @Override
  public int modalBarrierModalBarrier(Optional<Color> color, Optional<Boolean> dismissible, Optional<Runnable> onDismiss, Optional<String> semanticsLabel, Optional<Boolean> barrierSemanticsDismissible, Optional<String> semanticsOnTapHint) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    dismissible.ifPresent(v -> p.put("dismissible", v));
    if (onDismiss.isPresent()) { int __cb_onDismiss = nextCallbackId++; p.put("onDismiss", __cb_onDismiss); callbacks.put(__cb_onDismiss, onDismiss.get()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    barrierSemanticsDismissible.ifPresent(v -> p.put("barrierSemanticsDismissible", v));
    semanticsOnTapHint.ifPresent(v -> p.put("semanticsOnTapHint", v));
    record(id, "modalBarrierModalBarrier", p);
    return id;
  }

  @Override
  public int listenerListener(Optional<Consumer<PointerDownEvent>> onPointerDown, Optional<Consumer<PointerUpEvent>> onPointerUp, Optional<Consumer<PointerHoverEvent>> onPointerHover, Optional<HitTestBehavior> behavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPointerDown != null) { p.put("onPointerDown", nextCallbackId++); }
    if (onPointerUp != null) { p.put("onPointerUp", nextCallbackId++); }
    if (onPointerHover != null) { p.put("onPointerHover", nextCallbackId++); }
    behavior.ifPresent(v -> p.put("behavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "listenerListener", p);
    return id;
  }

  @Override
  public int overflowBarOverflowBar(OptionalDouble spacing, Optional<MainAxisAlignment> alignment, OptionalDouble overflowSpacing, Optional<OverflowBarAlignment> overflowAlignment, Optional<VerticalDirection> overflowDirection, Optional<TextDirection> textDirection, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (spacing.isPresent()) { p.put("spacing", spacing.getAsDouble()); }
    alignment.ifPresent(v -> p.put("alignment", v.ordinal()));
    if (overflowSpacing.isPresent()) { p.put("overflowSpacing", overflowSpacing.getAsDouble()); }
    overflowAlignment.ifPresent(v -> p.put("overflowAlignment", v.ordinal()));
    overflowDirection.ifPresent(v -> p.put("overflowDirection", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "overflowBarOverflowBar", p);
    return id;
  }

  @Override
  public int defaultSelectionStyleDefaultSelectionStyle(Optional<Color> cursorColor, Optional<Color> selectionColor, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "defaultSelectionStyleDefaultSelectionStyle", p);
    return id;
  }
  @Override
  public int defaultSelectionStyleFallback() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "defaultSelectionStyleFallback", p);
    return id;
  }
  @Override
  public int defaultSelectionStyleMerge(Optional<Color> cursorColor, Optional<Color> selectionColor, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "defaultSelectionStyleMerge", p);
    return id;
  }
  @Override
  public int defaultSelectionStyleOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "defaultSelectionStyleOf", p);
    return id;
  }

  @Override
  public int inkInk(Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Decoration> decoration, OptionalDouble width, OptionalDouble height, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "inkInk", p);
    return id;
  }

  @Override
  public int bottomAppBarBottomAppBar(Optional<Color> color, OptionalDouble elevation, Optional<Clip> clipBehavior, OptionalDouble notchMargin, Optional<Widget> child, Optional<EdgeInsetsGeometry> padding, Optional<Color> surfaceTintColor, Optional<Color> shadowColor, OptionalDouble height) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (notchMargin.isPresent()) { p.put("notchMargin", notchMargin.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    record(id, "bottomAppBarBottomAppBar", p);
    return id;
  }

  @Override
  public int choiceChipChoiceChip(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Consumer<Boolean>> onSelected, OptionalDouble pressElevation, boolean selected, Optional<Color> selectedColor, Optional<Color> disabledColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    p.put("selected", selected);
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    record(id, "choiceChipChoiceChip", p);
    return id;
  }
  @Override
  public int choiceChipElevated(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Consumer<Boolean>> onSelected, OptionalDouble pressElevation, boolean selected, Optional<Color> selectedColor, Optional<Color> disabledColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    p.put("selected", selected);
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    record(id, "choiceChipElevated", p);
    return id;
  }

  @Override
  public int visualDensityVisualDensity(OptionalDouble horizontal, OptionalDouble vertical) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (horizontal.isPresent()) { p.put("horizontal", horizontal.getAsDouble()); }
    if (vertical.isPresent()) { p.put("vertical", vertical.getAsDouble()); }
    record(id, "visualDensityVisualDensity", p);
    return id;
  }
  @Override
  public int visualDensityDefaultDensityForPlatform(TargetPlatform platform) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("platform", platform.ordinal());
    record(id, "visualDensityDefaultDensityForPlatform", p);
    return id;
  }
  @Override
  public int visualDensityLerp(VisualDensity a, VisualDensity b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "visualDensityLerp", p);
    return id;
  }

  @Override
  public int iconThemeDataIconThemeData(OptionalDouble size, OptionalDouble fill, OptionalDouble weight, OptionalDouble grade, OptionalDouble opticalSize, Optional<Color> color, OptionalDouble opacity, Optional<List<Shadow>> shadows, Optional<Boolean> applyTextScaling) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (fill.isPresent()) { p.put("fill", fill.getAsDouble()); }
    if (weight.isPresent()) { p.put("weight", weight.getAsDouble()); }
    if (grade.isPresent()) { p.put("grade", grade.getAsDouble()); }
    if (opticalSize.isPresent()) { p.put("opticalSize", opticalSize.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (opacity.isPresent()) { p.put("opacity", opacity.getAsDouble()); }
    shadows.ifPresent(v -> p.put("shadows", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    applyTextScaling.ifPresent(v -> p.put("applyTextScaling", v));
    record(id, "iconThemeDataIconThemeData", p);
    return id;
  }
  @Override
  public int iconThemeDataFallback() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "iconThemeDataFallback", p);
    return id;
  }
  @Override
  public int iconThemeDataLerp(IconThemeData a, IconThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "iconThemeDataLerp", p);
    return id;
  }

  @Override
  public int filterChipFilterChip(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Boolean> selected, Optional<Consumer<Boolean>> onSelected, Optional<Widget> deleteIcon, Optional<Runnable> onDeleted, Optional<Color> deleteIconColor, Optional<String> deleteButtonTooltipMessage, OptionalDouble pressElevation, Optional<Color> disabledColor, Optional<Color> selectedColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    deleteIcon.ifPresent(v -> p.put("deleteIcon", byId.get(v.getId())));
    if (onDeleted.isPresent()) { int __cb_onDeleted = nextCallbackId++; p.put("onDeleted", __cb_onDeleted); callbacks.put(__cb_onDeleted, onDeleted.get()); }
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    deleteButtonTooltipMessage.ifPresent(v -> p.put("deleteButtonTooltipMessage", v));
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "filterChipFilterChip", p);
    return id;
  }
  @Override
  public int filterChipElevated(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Boolean> selected, Optional<Consumer<Boolean>> onSelected, Optional<Widget> deleteIcon, Optional<Runnable> onDeleted, Optional<Color> deleteIconColor, Optional<String> deleteButtonTooltipMessage, OptionalDouble pressElevation, Optional<Color> disabledColor, Optional<Color> selectedColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    deleteIcon.ifPresent(v -> p.put("deleteIcon", byId.get(v.getId())));
    if (onDeleted.isPresent()) { int __cb_onDeleted = nextCallbackId++; p.put("onDeleted", __cb_onDeleted); callbacks.put(__cb_onDeleted, onDeleted.get()); }
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    deleteButtonTooltipMessage.ifPresent(v -> p.put("deleteButtonTooltipMessage", v));
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "filterChipElevated", p);
    return id;
  }

  @Override
  public int actionChipActionChip(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Runnable> onPressed, OptionalDouble pressElevation, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<Color> disabledColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<BoxConstraints> avatarBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    record(id, "actionChipActionChip", p);
    return id;
  }
  @Override
  public int actionChipElevated(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Runnable> onPressed, OptionalDouble pressElevation, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<Color> disabledColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<BoxConstraints> avatarBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    record(id, "actionChipElevated", p);
    return id;
  }

  @Override
  public int simpleDialogSimpleDialog(Optional<Widget> title, Optional<EdgeInsetsGeometry> titlePadding, Optional<TextStyle> titleTextStyle, Optional<List<Widget>> children, Optional<EdgeInsetsGeometry> contentPadding, Optional<TextStyle> contentTextStyle, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<String> semanticLabel, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<BoxConstraints> constraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    titlePadding.ifPresent(v -> p.put("titlePadding", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    record(id, "simpleDialogSimpleDialog", p);
    return id;
  }

  @Override
  public int simpleDialogOptionSimpleDialogOption(Optional<Runnable> onPressed, Optional<EdgeInsets> padding, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "simpleDialogOptionSimpleDialogOption", p);
    return id;
  }

  @Override
  public int circleBorderCircleBorder(Optional<BorderSide> side, OptionalDouble eccentricity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (eccentricity.isPresent()) { p.put("eccentricity", eccentricity.getAsDouble()); }
    record(id, "circleBorderCircleBorder", p);
    return id;
  }

  @Override
  public int stadiumBorderStadiumBorder(Optional<BorderSide> side) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    record(id, "stadiumBorderStadiumBorder", p);
    return id;
  }

  @Override
  public int beveledRectangleBorderBeveledRectangleBorder(Optional<BorderSide> side, Optional<BorderRadiusGeometry> borderRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    record(id, "beveledRectangleBorderBeveledRectangleBorder", p);
    return id;
  }

  @Override
  public int continuousRectangleBorderContinuousRectangleBorder(Optional<BorderSide> side, Optional<BorderRadiusGeometry> borderRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    record(id, "continuousRectangleBorderContinuousRectangleBorder", p);
    return id;
  }

  @Override
  public int linearBorderLinearBorder(Optional<BorderSide> side) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    record(id, "linearBorderLinearBorder", p);
    return id;
  }
  @Override
  public int linearBorderStart(Optional<BorderSide> side, OptionalDouble alignment, OptionalDouble size) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (alignment.isPresent()) { p.put("alignment", alignment.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    record(id, "linearBorderStart", p);
    return id;
  }
  @Override
  public int linearBorderEnd(Optional<BorderSide> side, OptionalDouble alignment, OptionalDouble size) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (alignment.isPresent()) { p.put("alignment", alignment.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    record(id, "linearBorderEnd", p);
    return id;
  }
  @Override
  public int linearBorderTop(Optional<BorderSide> side, OptionalDouble alignment, OptionalDouble size) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (alignment.isPresent()) { p.put("alignment", alignment.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    record(id, "linearBorderTop", p);
    return id;
  }
  @Override
  public int linearBorderBottom(Optional<BorderSide> side, OptionalDouble alignment, OptionalDouble size) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (alignment.isPresent()) { p.put("alignment", alignment.getAsDouble()); }
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    record(id, "linearBorderBottom", p);
    return id;
  }

  @Override
  public int starBorderStarBorder(Optional<BorderSide> side, OptionalDouble points, OptionalDouble innerRadiusRatio, OptionalDouble pointRounding, OptionalDouble valleyRounding, OptionalDouble rotation, OptionalDouble squash) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (points.isPresent()) { p.put("points", points.getAsDouble()); }
    if (innerRadiusRatio.isPresent()) { p.put("innerRadiusRatio", innerRadiusRatio.getAsDouble()); }
    if (pointRounding.isPresent()) { p.put("pointRounding", pointRounding.getAsDouble()); }
    if (valleyRounding.isPresent()) { p.put("valleyRounding", valleyRounding.getAsDouble()); }
    if (rotation.isPresent()) { p.put("rotation", rotation.getAsDouble()); }
    if (squash.isPresent()) { p.put("squash", squash.getAsDouble()); }
    record(id, "starBorderStarBorder", p);
    return id;
  }
  @Override
  public int starBorderPolygon(Optional<BorderSide> side, OptionalDouble sides, OptionalDouble pointRounding, OptionalDouble rotation, OptionalDouble squash) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (sides.isPresent()) { p.put("sides", sides.getAsDouble()); }
    if (pointRounding.isPresent()) { p.put("pointRounding", pointRounding.getAsDouble()); }
    if (rotation.isPresent()) { p.put("rotation", rotation.getAsDouble()); }
    if (squash.isPresent()) { p.put("squash", squash.getAsDouble()); }
    record(id, "starBorderPolygon", p);
    return id;
  }

  @Override
  public int materialBannerMaterialBanner(Widget content, Optional<TextStyle> contentTextStyle, List<Widget> actions, OptionalDouble elevation, Optional<Widget> leading, Optional<Color> backgroundColor, Optional<Color> surfaceTintColor, Optional<Color> shadowColor, Optional<Color> dividerColor, Optional<EdgeInsetsGeometry> padding, Optional<EdgeInsetsGeometry> margin, Optional<EdgeInsetsGeometry> leadingPadding, Optional<Boolean> forceActionsBelow, Optional<OverflowBarAlignment> overflowAlignment, Optional<Animation> animation, Optional<Runnable> onVisible, OptionalDouble minActionBarHeight) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("content", byId.get(content.getId()));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    p.put("actions", actions.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    leadingPadding.ifPresent(v -> p.put("leadingPadding", byId.get(v.getId())));
    forceActionsBelow.ifPresent(v -> p.put("forceActionsBelow", v));
    overflowAlignment.ifPresent(v -> p.put("overflowAlignment", v.ordinal()));
    animation.ifPresent(v -> p.put("animation", byId.get(v.getId())));
    if (onVisible.isPresent()) { int __cb_onVisible = nextCallbackId++; p.put("onVisible", __cb_onVisible); callbacks.put(__cb_onVisible, onVisible.get()); }
    if (minActionBarHeight.isPresent()) { p.put("minActionBarHeight", minActionBarHeight.getAsDouble()); }
    record(id, "materialBannerMaterialBanner", p);
    return id;
  }
  @Override
  public int materialBannerCreateAnimationController(TickerProvider vsync) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("vsync", byId.get(vsync.getId()));
    record(id, "materialBannerCreateAnimationController", p);
    return id;
  }

  @Override
  public int tabPageSelectorIndicatorTabPageSelectorIndicator(Color backgroundColor, Color borderColor, double size, Optional<BorderStyle> borderStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("backgroundColor", byId.get(backgroundColor.getId()));
    p.put("borderColor", byId.get(borderColor.getId()));
    p.put("size", size);
    borderStyle.ifPresent(v -> p.put("borderStyle", v.ordinal()));
    record(id, "tabPageSelectorIndicatorTabPageSelectorIndicator", p);
    return id;
  }

  @Override
  public int reorderableDragStartListenerReorderableDragStartListener(Widget child, int index, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("index", index);
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "reorderableDragStartListenerReorderableDragStartListener", p);
    return id;
  }

  @Override
  public int reorderableDelayedDragStartListenerReorderableDelayedDragStartListener(Widget child, int index, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("index", index);
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "reorderableDelayedDragStartListenerReorderableDelayedDragStartListener", p);
    return id;
  }

  @Override
  public int aboutListTileAboutListTile(Optional<Widget> icon, Optional<Widget> child, Optional<String> applicationName, Optional<String> applicationVersion, Optional<Widget> applicationIcon, Optional<String> applicationLegalese, Optional<List<Widget>> aboutBoxChildren, Optional<Boolean> dense) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    applicationName.ifPresent(v -> p.put("applicationName", v));
    applicationVersion.ifPresent(v -> p.put("applicationVersion", v));
    applicationIcon.ifPresent(v -> p.put("applicationIcon", byId.get(v.getId())));
    applicationLegalese.ifPresent(v -> p.put("applicationLegalese", v));
    aboutBoxChildren.ifPresent(v -> p.put("aboutBoxChildren", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    dense.ifPresent(v -> p.put("dense", v));
    record(id, "aboutListTileAboutListTile", p);
    return id;
  }

  @Override
  public int dialogDialog(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Duration> insetAnimationDuration, Optional<Curve> insetAnimationCurve, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<Widget> child, Optional<SemanticsRole> semanticsRole, Optional<BoxConstraints> constraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    insetAnimationDuration.ifPresent(v -> p.put("insetAnimationDuration", byId.get(v.getId())));
    insetAnimationCurve.ifPresent(v -> p.put("insetAnimationCurve", byId.get(v.getId())));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticsRole.ifPresent(v -> p.put("semanticsRole", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    record(id, "dialogDialog", p);
    return id;
  }
  @Override
  public int dialogFullscreen(Optional<Color> backgroundColor, Optional<Duration> insetAnimationDuration, Optional<Curve> insetAnimationCurve, Optional<Widget> child, Optional<SemanticsRole> semanticsRole) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    insetAnimationDuration.ifPresent(v -> p.put("insetAnimationDuration", byId.get(v.getId())));
    insetAnimationCurve.ifPresent(v -> p.put("insetAnimationCurve", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticsRole.ifPresent(v -> p.put("semanticsRole", v.ordinal()));
    record(id, "dialogFullscreen", p);
    return id;
  }

  @Override
  public int gridTileGridTile(Optional<Widget> header, Optional<Widget> footer, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "gridTileGridTile", p);
    return id;
  }

  @Override
  public int gridTileBarGridTileBar(Optional<Color> backgroundColor, Optional<Widget> leading, Optional<Widget> title, Optional<Widget> subtitle, Optional<Widget> trailing) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    record(id, "gridTileBarGridTileBar", p);
    return id;
  }

  @Override
  public int refreshProgressIndicatorRefreshProgressIndicator(OptionalDouble value, Optional<Color> backgroundColor, Optional<Color> color, Optional<Animation> valueColor, OptionalDouble strokeWidth, OptionalDouble strokeAlign, Optional<String> semanticsLabel, Optional<String> semanticsValue, Optional<StrokeCap> strokeCap, OptionalDouble elevation, Optional<EdgeInsetsGeometry> indicatorMargin, Optional<EdgeInsetsGeometry> indicatorPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    valueColor.ifPresent(v -> p.put("valueColor", byId.get(v.getId())));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    strokeCap.ifPresent(v -> p.put("strokeCap", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    indicatorMargin.ifPresent(v -> p.put("indicatorMargin", byId.get(v.getId())));
    indicatorPadding.ifPresent(v -> p.put("indicatorPadding", byId.get(v.getId())));
    record(id, "refreshProgressIndicatorRefreshProgressIndicator", p);
    return id;
  }

  @Override
  public int circularProgressIndicatorCircularProgressIndicator(OptionalDouble value, Optional<Color> backgroundColor, Optional<Color> color, Optional<Animation> valueColor, OptionalDouble strokeWidth, OptionalDouble strokeAlign, Optional<String> semanticsLabel, Optional<String> semanticsValue, Optional<StrokeCap> strokeCap, Optional<BoxConstraints> constraints, OptionalDouble trackGap, Optional<Boolean> year2023, Optional<EdgeInsetsGeometry> padding, Optional<AnimationController> controller) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    valueColor.ifPresent(v -> p.put("valueColor", byId.get(v.getId())));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    strokeCap.ifPresent(v -> p.put("strokeCap", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    if (trackGap.isPresent()) { p.put("trackGap", trackGap.getAsDouble()); }
    year2023.ifPresent(v -> p.put("year2023", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    controller.ifPresent(v -> p.put("controller", byId.get(v.getId())));
    record(id, "circularProgressIndicatorCircularProgressIndicator", p);
    return id;
  }
  @Override
  public int circularProgressIndicatorAdaptive(OptionalDouble value, Optional<Color> backgroundColor, Optional<Animation> valueColor, OptionalDouble strokeWidth, Optional<String> semanticsLabel, Optional<String> semanticsValue, Optional<StrokeCap> strokeCap, OptionalDouble strokeAlign, Optional<BoxConstraints> constraints, OptionalDouble trackGap, Optional<Boolean> year2023, Optional<EdgeInsetsGeometry> padding, Optional<AnimationController> controller) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    valueColor.ifPresent(v -> p.put("valueColor", byId.get(v.getId())));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    strokeCap.ifPresent(v -> p.put("strokeCap", v.ordinal()));
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    if (trackGap.isPresent()) { p.put("trackGap", trackGap.getAsDouble()); }
    year2023.ifPresent(v -> p.put("year2023", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    controller.ifPresent(v -> p.put("controller", byId.get(v.getId())));
    record(id, "circularProgressIndicatorAdaptive", p);
    return id;
  }

  @Override
  public int inputDecoratorInputDecorator(InputDecoration decoration, Optional<TextStyle> baseStyle, Optional<TextAlign> textAlign, Optional<Boolean> isFocused, Optional<Boolean> isHovering, Optional<Boolean> expands, Optional<Boolean> isEmpty, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("decoration", byId.get(decoration.getId()));
    baseStyle.ifPresent(v -> p.put("baseStyle", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    isFocused.ifPresent(v -> p.put("isFocused", v));
    isHovering.ifPresent(v -> p.put("isHovering", v));
    expands.ifPresent(v -> p.put("expands", v));
    isEmpty.ifPresent(v -> p.put("isEmpty", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "inputDecoratorInputDecorator", p);
    return id;
  }
  @Override
  public int inputDecoratorContainerOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "inputDecoratorContainerOf", p);
    return id;
  }

  @Override
  public int inputDecorationInputDecoration(Optional<Widget> icon, Optional<Color> iconColor, Optional<Widget> label, Optional<String> labelText, Optional<TextStyle> labelStyle, Optional<TextStyle> floatingLabelStyle, Optional<Widget> helper, Optional<String> helperText, Optional<TextStyle> helperStyle, OptionalInt helperMaxLines, Optional<String> hintText, Optional<Widget> hint, Optional<TextStyle> hintStyle, Optional<TextDirection> hintTextDirection, OptionalInt hintMaxLines, Optional<Duration> hintFadeDuration, Optional<Boolean> maintainHintHeight, Optional<Boolean> maintainHintSize, Optional<Boolean> maintainLabelSize, Optional<Widget> error, Optional<String> errorText, Optional<TextStyle> errorStyle, OptionalInt errorMaxLines, Optional<FloatingLabelBehavior> floatingLabelBehavior, Optional<Boolean> isCollapsed, Optional<Boolean> isDense, Optional<EdgeInsetsGeometry> contentPadding, Optional<Widget> prefixIcon, Optional<BoxConstraints> prefixIconConstraints, Optional<Widget> prefix, Optional<String> prefixText, Optional<TextStyle> prefixStyle, Optional<Color> prefixIconColor, Optional<Widget> suffixIcon, Optional<Widget> suffix, Optional<String> suffixText, Optional<TextStyle> suffixStyle, Optional<Color> suffixIconColor, Optional<BoxConstraints> suffixIconConstraints, Optional<Widget> counter, Optional<String> counterText, Optional<TextStyle> counterStyle, Optional<Boolean> filled, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<InputBorder> errorBorder, Optional<InputBorder> focusedBorder, Optional<InputBorder> focusedErrorBorder, Optional<InputBorder> disabledBorder, Optional<InputBorder> enabledBorder, Optional<InputBorder> border, Optional<Boolean> enabled, Optional<String> semanticCounterText, Optional<Boolean> alignLabelWithHint, Optional<BoxConstraints> constraints, Optional<VisualDensity> visualDensity) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    label.ifPresent(v -> p.put("label", byId.get(v.getId())));
    labelText.ifPresent(v -> p.put("labelText", v));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    floatingLabelStyle.ifPresent(v -> p.put("floatingLabelStyle", byId.get(v.getId())));
    helper.ifPresent(v -> p.put("helper", byId.get(v.getId())));
    helperText.ifPresent(v -> p.put("helperText", v));
    helperStyle.ifPresent(v -> p.put("helperStyle", byId.get(v.getId())));
    if (helperMaxLines.isPresent()) { p.put("helperMaxLines", helperMaxLines.getAsInt()); }
    hintText.ifPresent(v -> p.put("hintText", v));
    hint.ifPresent(v -> p.put("hint", byId.get(v.getId())));
    hintStyle.ifPresent(v -> p.put("hintStyle", byId.get(v.getId())));
    hintTextDirection.ifPresent(v -> p.put("hintTextDirection", v.ordinal()));
    if (hintMaxLines.isPresent()) { p.put("hintMaxLines", hintMaxLines.getAsInt()); }
    hintFadeDuration.ifPresent(v -> p.put("hintFadeDuration", byId.get(v.getId())));
    maintainHintHeight.ifPresent(v -> p.put("maintainHintHeight", v));
    maintainHintSize.ifPresent(v -> p.put("maintainHintSize", v));
    maintainLabelSize.ifPresent(v -> p.put("maintainLabelSize", v));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    errorText.ifPresent(v -> p.put("errorText", v));
    errorStyle.ifPresent(v -> p.put("errorStyle", byId.get(v.getId())));
    if (errorMaxLines.isPresent()) { p.put("errorMaxLines", errorMaxLines.getAsInt()); }
    floatingLabelBehavior.ifPresent(v -> p.put("floatingLabelBehavior", v.ordinal()));
    isCollapsed.ifPresent(v -> p.put("isCollapsed", v));
    isDense.ifPresent(v -> p.put("isDense", v));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    prefixIcon.ifPresent(v -> p.put("prefixIcon", byId.get(v.getId())));
    prefixIconConstraints.ifPresent(v -> p.put("prefixIconConstraints", byId.get(v.getId())));
    prefix.ifPresent(v -> p.put("prefix", byId.get(v.getId())));
    prefixText.ifPresent(v -> p.put("prefixText", v));
    prefixStyle.ifPresent(v -> p.put("prefixStyle", byId.get(v.getId())));
    prefixIconColor.ifPresent(v -> p.put("prefixIconColor", byId.get(v.getId())));
    suffixIcon.ifPresent(v -> p.put("suffixIcon", byId.get(v.getId())));
    suffix.ifPresent(v -> p.put("suffix", byId.get(v.getId())));
    suffixText.ifPresent(v -> p.put("suffixText", v));
    suffixStyle.ifPresent(v -> p.put("suffixStyle", byId.get(v.getId())));
    suffixIconColor.ifPresent(v -> p.put("suffixIconColor", byId.get(v.getId())));
    suffixIconConstraints.ifPresent(v -> p.put("suffixIconConstraints", byId.get(v.getId())));
    counter.ifPresent(v -> p.put("counter", byId.get(v.getId())));
    counterText.ifPresent(v -> p.put("counterText", v));
    counterStyle.ifPresent(v -> p.put("counterStyle", byId.get(v.getId())));
    filled.ifPresent(v -> p.put("filled", v));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    errorBorder.ifPresent(v -> p.put("errorBorder", byId.get(v.getId())));
    focusedBorder.ifPresent(v -> p.put("focusedBorder", byId.get(v.getId())));
    focusedErrorBorder.ifPresent(v -> p.put("focusedErrorBorder", byId.get(v.getId())));
    disabledBorder.ifPresent(v -> p.put("disabledBorder", byId.get(v.getId())));
    enabledBorder.ifPresent(v -> p.put("enabledBorder", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    semanticCounterText.ifPresent(v -> p.put("semanticCounterText", v));
    alignLabelWithHint.ifPresent(v -> p.put("alignLabelWithHint", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    record(id, "inputDecorationInputDecoration", p);
    return id;
  }
  @Override
  public int inputDecorationCollapsed(Optional<String> hintText, Optional<FloatingLabelBehavior> floatingLabelBehavior, Optional<TextStyle> hintStyle, Optional<Widget> hint, Optional<TextDirection> hintTextDirection, OptionalInt hintMaxLines, Optional<Duration> hintFadeDuration, Optional<Boolean> maintainHintHeight, Optional<Boolean> maintainHintSize, Optional<Boolean> maintainLabelSize, Optional<Boolean> filled, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<InputBorder> border, Optional<Boolean> enabled, Optional<BoxConstraints> constraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    hintText.ifPresent(v -> p.put("hintText", v));
    floatingLabelBehavior.ifPresent(v -> p.put("floatingLabelBehavior", v.ordinal()));
    hintStyle.ifPresent(v -> p.put("hintStyle", byId.get(v.getId())));
    hint.ifPresent(v -> p.put("hint", byId.get(v.getId())));
    hintTextDirection.ifPresent(v -> p.put("hintTextDirection", v.ordinal()));
    if (hintMaxLines.isPresent()) { p.put("hintMaxLines", hintMaxLines.getAsInt()); }
    hintFadeDuration.ifPresent(v -> p.put("hintFadeDuration", byId.get(v.getId())));
    maintainHintHeight.ifPresent(v -> p.put("maintainHintHeight", v));
    maintainHintSize.ifPresent(v -> p.put("maintainHintSize", v));
    maintainLabelSize.ifPresent(v -> p.put("maintainLabelSize", v));
    filled.ifPresent(v -> p.put("filled", v));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    record(id, "inputDecorationCollapsed", p);
    return id;
  }

  @Override
  public int inputBorderNone() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "inputBorderNone", p);
    return id;
  }

  @Override
  public int userAccountsDrawerHeaderUserAccountsDrawerHeader(Optional<Decoration> decoration, Optional<EdgeInsetsGeometry> margin, Optional<Widget> currentAccountPicture, Optional<List<Widget>> otherAccountsPictures, Optional<Widget> accountName, Optional<Widget> accountEmail, Optional<Runnable> onDetailsPressed, Optional<Color> arrowColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    currentAccountPicture.ifPresent(v -> p.put("currentAccountPicture", byId.get(v.getId())));
    otherAccountsPictures.ifPresent(v -> p.put("otherAccountsPictures", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    accountName.ifPresent(v -> p.put("accountName", byId.get(v.getId())));
    accountEmail.ifPresent(v -> p.put("accountEmail", byId.get(v.getId())));
    if (onDetailsPressed.isPresent()) { int __cb_onDetailsPressed = nextCallbackId++; p.put("onDetailsPressed", __cb_onDetailsPressed); callbacks.put(__cb_onDetailsPressed, onDetailsPressed.get()); }
    arrowColor.ifPresent(v -> p.put("arrowColor", byId.get(v.getId())));
    record(id, "userAccountsDrawerHeaderUserAccountsDrawerHeader", p);
    return id;
  }

  @Override
  public int inputChipInputChip(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Boolean> selected, Optional<Boolean> isEnabled, Optional<Consumer<Boolean>> onSelected, Optional<Widget> deleteIcon, Optional<Runnable> onDeleted, Optional<Color> deleteIconColor, Optional<String> deleteButtonTooltipMessage, Optional<Runnable> onPressed, OptionalDouble pressElevation, Optional<Color> disabledColor, Optional<Color> selectedColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    isEnabled.ifPresent(v -> p.put("isEnabled", v));
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    deleteIcon.ifPresent(v -> p.put("deleteIcon", byId.get(v.getId())));
    if (onDeleted.isPresent()) { int __cb_onDeleted = nextCallbackId++; p.put("onDeleted", __cb_onDeleted); callbacks.put(__cb_onDeleted, onDeleted.get()); }
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    deleteButtonTooltipMessage.ifPresent(v -> p.put("deleteButtonTooltipMessage", v));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "inputChipInputChip", p);
    return id;
  }

  @Override
  public int alignTransitionAlignTransition(Animation alignment, Widget child, OptionalDouble widthFactor, OptionalDouble heightFactor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("alignment", byId.get(alignment.getId()));
    p.put("child", byId.get(child.getId()));
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    record(id, "alignTransitionAlignTransition", p);
    return id;
  }

  @Override
  public int animatedDefaultTextStyleAnimatedDefaultTextStyle(Widget child, TextStyle style, Optional<TextAlign> textAlign, Optional<Boolean> softWrap, Optional<TextOverflow> overflow, OptionalInt maxLines, Optional<TextWidthBasis> textWidthBasis, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("style", byId.get(style.getId()));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    softWrap.ifPresent(v -> p.put("softWrap", v));
    overflow.ifPresent(v -> p.put("overflow", v.ordinal()));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedDefaultTextStyleAnimatedDefaultTextStyle", p);
    return id;
  }

  @Override
  public int animatedFractionallySizedBoxAnimatedFractionallySizedBox(Optional<AlignmentGeometry> alignment, Optional<Widget> child, OptionalDouble heightFactor, OptionalDouble widthFactor, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (heightFactor.isPresent()) { p.put("heightFactor", heightFactor.getAsDouble()); }
    if (widthFactor.isPresent()) { p.put("widthFactor", widthFactor.getAsDouble()); }
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedFractionallySizedBoxAnimatedFractionallySizedBox", p);
    return id;
  }

  @Override
  public int animatedPositionedAnimatedPositioned(Widget child, OptionalDouble left, OptionalDouble top, OptionalDouble right, OptionalDouble bottom, OptionalDouble width, OptionalDouble height, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    if (left.isPresent()) { p.put("left", left.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (right.isPresent()) { p.put("right", right.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedPositionedAnimatedPositioned", p);
    return id;
  }

  @Override
  public int animatedPositionedDirectionalAnimatedPositionedDirectional(Widget child, OptionalDouble start, OptionalDouble top, OptionalDouble end, OptionalDouble bottom, OptionalDouble width, OptionalDouble height, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    if (start.isPresent()) { p.put("start", start.getAsDouble()); }
    if (top.isPresent()) { p.put("top", top.getAsDouble()); }
    if (end.isPresent()) { p.put("end", end.getAsDouble()); }
    if (bottom.isPresent()) { p.put("bottom", bottom.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    record(id, "animatedPositionedDirectionalAnimatedPositionedDirectional", p);
    return id;
  }

  @Override
  public int displayFeatureSubScreenDisplayFeatureSubScreen(Optional<Offset> anchorPoint, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    anchorPoint.ifPresent(v -> p.put("anchorPoint", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "displayFeatureSubScreenDisplayFeatureSubScreen", p);
    return id;
  }

  @Override
  public int errorWidgetErrorWidget(NativeObj exception) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("exception", byId.get(exception.getId()));
    record(id, "errorWidgetErrorWidget", p);
    return id;
  }
  @Override
  public int errorWidgetWithDetails(Optional<String> message) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    message.ifPresent(v -> p.put("message", v));
    record(id, "errorWidgetWithDetails", p);
    return id;
  }

  @Override
  public int restorationScopeRestorationScope(Optional<String> restorationId, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    restorationId.ifPresent(v -> p.put("restorationId", v));
    p.put("child", byId.get(child.getId()));
    record(id, "restorationScopeRestorationScope", p);
    return id;
  }

  @Override
  public int rootRestorationScopeRootRestorationScope(Optional<String> restorationId, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    restorationId.ifPresent(v -> p.put("restorationId", v));
    p.put("child", byId.get(child.getId()));
    record(id, "rootRestorationScopeRootRestorationScope", p);
    return id;
  }

  @Override
  public int stretchingOverscrollIndicatorStretchingOverscrollIndicator(AxisDirection axisDirection, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("axisDirection", axisDirection.ordinal());
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "stretchingOverscrollIndicatorStretchingOverscrollIndicator", p);
    return id;
  }

  @Override
  public int tapRegionTapRegion(Optional<Widget> child, Optional<Boolean> enabled, Optional<HitTestBehavior> behavior, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerDownEvent>> onTapInside, Optional<Consumer<PointerUpEvent>> onTapUpOutside, Optional<Consumer<PointerUpEvent>> onTapUpInside, Optional<NativeObj> groupId, Optional<Boolean> consumeOutsideTaps, Optional<String> debugLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    behavior.ifPresent(v -> p.put("behavior", v.ordinal()));
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onTapInside != null) { p.put("onTapInside", nextCallbackId++); }
    if (onTapUpOutside != null) { p.put("onTapUpOutside", nextCallbackId++); }
    if (onTapUpInside != null) { p.put("onTapUpInside", nextCallbackId++); }
    groupId.ifPresent(v -> p.put("groupId", byId.get(v.getId())));
    consumeOutsideTaps.ifPresent(v -> p.put("consumeOutsideTaps", v));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    record(id, "tapRegionTapRegion", p);
    return id;
  }

  @Override
  public int textFieldTapRegionTextFieldTapRegion(Optional<Widget> child, Optional<Boolean> enabled, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerDownEvent>> onTapInside, Optional<Consumer<PointerUpEvent>> onTapUpOutside, Optional<Consumer<PointerUpEvent>> onTapUpInside, Optional<Boolean> consumeOutsideTaps, Optional<String> debugLabel, Optional<NativeObj> groupId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onTapInside != null) { p.put("onTapInside", nextCallbackId++); }
    if (onTapUpOutside != null) { p.put("onTapUpOutside", nextCallbackId++); }
    if (onTapUpInside != null) { p.put("onTapUpInside", nextCallbackId++); }
    consumeOutsideTaps.ifPresent(v -> p.put("consumeOutsideTaps", v));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    groupId.ifPresent(v -> p.put("groupId", byId.get(v.getId())));
    record(id, "textFieldTapRegionTextFieldTapRegion", p);
    return id;
  }

  @Override
  public int colorSchemeColorScheme(Brightness brightness, Color primary, Color onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Color secondary, Color onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Color error, Color onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Color surface, Color onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("brightness", brightness.ordinal());
    p.put("primary", byId.get(primary.getId()));
    p.put("onPrimary", byId.get(onPrimary.getId()));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    p.put("secondary", byId.get(secondary.getId()));
    p.put("onSecondary", byId.get(onSecondary.getId()));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    p.put("error", byId.get(error.getId()));
    p.put("onError", byId.get(onError.getId()));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    p.put("surface", byId.get(surface.getId()));
    p.put("onSurface", byId.get(onSurface.getId()));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeColorScheme", p);
    return id;
  }
  @Override
  public int colorSchemeFromSeed(Color seedColor, Optional<Brightness> brightness, Optional<DynamicSchemeVariant> dynamicSchemeVariant, OptionalDouble contrastLevel, Optional<Color> primary, Optional<Color> onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Optional<Color> secondary, Optional<Color> onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Optional<Color> error, Optional<Color> onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> surface, Optional<Color> onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("seedColor", byId.get(seedColor.getId()));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    dynamicSchemeVariant.ifPresent(v -> p.put("dynamicSchemeVariant", v.ordinal()));
    if (contrastLevel.isPresent()) { p.put("contrastLevel", contrastLevel.getAsDouble()); }
    primary.ifPresent(v -> p.put("primary", byId.get(v.getId())));
    onPrimary.ifPresent(v -> p.put("onPrimary", byId.get(v.getId())));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    onSecondary.ifPresent(v -> p.put("onSecondary", byId.get(v.getId())));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    onError.ifPresent(v -> p.put("onError", byId.get(v.getId())));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    surface.ifPresent(v -> p.put("surface", byId.get(v.getId())));
    onSurface.ifPresent(v -> p.put("onSurface", byId.get(v.getId())));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeFromSeed", p);
    return id;
  }
  @Override
  public int colorSchemeLight(Optional<Brightness> brightness, Optional<Color> primary, Optional<Color> onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Optional<Color> secondary, Optional<Color> onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Optional<Color> error, Optional<Color> onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Optional<Color> surface, Optional<Color> onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primary.ifPresent(v -> p.put("primary", byId.get(v.getId())));
    onPrimary.ifPresent(v -> p.put("onPrimary", byId.get(v.getId())));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    onSecondary.ifPresent(v -> p.put("onSecondary", byId.get(v.getId())));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    onError.ifPresent(v -> p.put("onError", byId.get(v.getId())));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    surface.ifPresent(v -> p.put("surface", byId.get(v.getId())));
    onSurface.ifPresent(v -> p.put("onSurface", byId.get(v.getId())));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeLight", p);
    return id;
  }
  @Override
  public int colorSchemeDark(Optional<Brightness> brightness, Optional<Color> primary, Optional<Color> onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Optional<Color> secondary, Optional<Color> onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Optional<Color> error, Optional<Color> onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Optional<Color> surface, Optional<Color> onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primary.ifPresent(v -> p.put("primary", byId.get(v.getId())));
    onPrimary.ifPresent(v -> p.put("onPrimary", byId.get(v.getId())));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    onSecondary.ifPresent(v -> p.put("onSecondary", byId.get(v.getId())));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    onError.ifPresent(v -> p.put("onError", byId.get(v.getId())));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    surface.ifPresent(v -> p.put("surface", byId.get(v.getId())));
    onSurface.ifPresent(v -> p.put("onSurface", byId.get(v.getId())));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeDark", p);
    return id;
  }
  @Override
  public int colorSchemeHighContrastLight(Optional<Brightness> brightness, Optional<Color> primary, Optional<Color> onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Optional<Color> secondary, Optional<Color> onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Optional<Color> error, Optional<Color> onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Optional<Color> surface, Optional<Color> onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primary.ifPresent(v -> p.put("primary", byId.get(v.getId())));
    onPrimary.ifPresent(v -> p.put("onPrimary", byId.get(v.getId())));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    onSecondary.ifPresent(v -> p.put("onSecondary", byId.get(v.getId())));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    onError.ifPresent(v -> p.put("onError", byId.get(v.getId())));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    surface.ifPresent(v -> p.put("surface", byId.get(v.getId())));
    onSurface.ifPresent(v -> p.put("onSurface", byId.get(v.getId())));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeHighContrastLight", p);
    return id;
  }
  @Override
  public int colorSchemeHighContrastDark(Optional<Brightness> brightness, Optional<Color> primary, Optional<Color> onPrimary, Optional<Color> primaryContainer, Optional<Color> onPrimaryContainer, Optional<Color> primaryFixed, Optional<Color> primaryFixedDim, Optional<Color> onPrimaryFixed, Optional<Color> onPrimaryFixedVariant, Optional<Color> secondary, Optional<Color> onSecondary, Optional<Color> secondaryContainer, Optional<Color> onSecondaryContainer, Optional<Color> secondaryFixed, Optional<Color> secondaryFixedDim, Optional<Color> onSecondaryFixed, Optional<Color> onSecondaryFixedVariant, Optional<Color> tertiary, Optional<Color> onTertiary, Optional<Color> tertiaryContainer, Optional<Color> onTertiaryContainer, Optional<Color> tertiaryFixed, Optional<Color> tertiaryFixedDim, Optional<Color> onTertiaryFixed, Optional<Color> onTertiaryFixedVariant, Optional<Color> error, Optional<Color> onError, Optional<Color> errorContainer, Optional<Color> onErrorContainer, Optional<Color> surface, Optional<Color> onSurface, Optional<Color> surfaceDim, Optional<Color> surfaceBright, Optional<Color> surfaceContainerLowest, Optional<Color> surfaceContainerLow, Optional<Color> surfaceContainer, Optional<Color> surfaceContainerHigh, Optional<Color> surfaceContainerHighest, Optional<Color> onSurfaceVariant, Optional<Color> outline, Optional<Color> outlineVariant, Optional<Color> shadow, Optional<Color> scrim, Optional<Color> inverseSurface, Optional<Color> onInverseSurface, Optional<Color> inversePrimary, Optional<Color> surfaceTint, Optional<Color> background, Optional<Color> onBackground, Optional<Color> surfaceVariant) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primary.ifPresent(v -> p.put("primary", byId.get(v.getId())));
    onPrimary.ifPresent(v -> p.put("onPrimary", byId.get(v.getId())));
    primaryContainer.ifPresent(v -> p.put("primaryContainer", byId.get(v.getId())));
    onPrimaryContainer.ifPresent(v -> p.put("onPrimaryContainer", byId.get(v.getId())));
    primaryFixed.ifPresent(v -> p.put("primaryFixed", byId.get(v.getId())));
    primaryFixedDim.ifPresent(v -> p.put("primaryFixedDim", byId.get(v.getId())));
    onPrimaryFixed.ifPresent(v -> p.put("onPrimaryFixed", byId.get(v.getId())));
    onPrimaryFixedVariant.ifPresent(v -> p.put("onPrimaryFixedVariant", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    onSecondary.ifPresent(v -> p.put("onSecondary", byId.get(v.getId())));
    secondaryContainer.ifPresent(v -> p.put("secondaryContainer", byId.get(v.getId())));
    onSecondaryContainer.ifPresent(v -> p.put("onSecondaryContainer", byId.get(v.getId())));
    secondaryFixed.ifPresent(v -> p.put("secondaryFixed", byId.get(v.getId())));
    secondaryFixedDim.ifPresent(v -> p.put("secondaryFixedDim", byId.get(v.getId())));
    onSecondaryFixed.ifPresent(v -> p.put("onSecondaryFixed", byId.get(v.getId())));
    onSecondaryFixedVariant.ifPresent(v -> p.put("onSecondaryFixedVariant", byId.get(v.getId())));
    tertiary.ifPresent(v -> p.put("tertiary", byId.get(v.getId())));
    onTertiary.ifPresent(v -> p.put("onTertiary", byId.get(v.getId())));
    tertiaryContainer.ifPresent(v -> p.put("tertiaryContainer", byId.get(v.getId())));
    onTertiaryContainer.ifPresent(v -> p.put("onTertiaryContainer", byId.get(v.getId())));
    tertiaryFixed.ifPresent(v -> p.put("tertiaryFixed", byId.get(v.getId())));
    tertiaryFixedDim.ifPresent(v -> p.put("tertiaryFixedDim", byId.get(v.getId())));
    onTertiaryFixed.ifPresent(v -> p.put("onTertiaryFixed", byId.get(v.getId())));
    onTertiaryFixedVariant.ifPresent(v -> p.put("onTertiaryFixedVariant", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    onError.ifPresent(v -> p.put("onError", byId.get(v.getId())));
    errorContainer.ifPresent(v -> p.put("errorContainer", byId.get(v.getId())));
    onErrorContainer.ifPresent(v -> p.put("onErrorContainer", byId.get(v.getId())));
    surface.ifPresent(v -> p.put("surface", byId.get(v.getId())));
    onSurface.ifPresent(v -> p.put("onSurface", byId.get(v.getId())));
    surfaceDim.ifPresent(v -> p.put("surfaceDim", byId.get(v.getId())));
    surfaceBright.ifPresent(v -> p.put("surfaceBright", byId.get(v.getId())));
    surfaceContainerLowest.ifPresent(v -> p.put("surfaceContainerLowest", byId.get(v.getId())));
    surfaceContainerLow.ifPresent(v -> p.put("surfaceContainerLow", byId.get(v.getId())));
    surfaceContainer.ifPresent(v -> p.put("surfaceContainer", byId.get(v.getId())));
    surfaceContainerHigh.ifPresent(v -> p.put("surfaceContainerHigh", byId.get(v.getId())));
    surfaceContainerHighest.ifPresent(v -> p.put("surfaceContainerHighest", byId.get(v.getId())));
    onSurfaceVariant.ifPresent(v -> p.put("onSurfaceVariant", byId.get(v.getId())));
    outline.ifPresent(v -> p.put("outline", byId.get(v.getId())));
    outlineVariant.ifPresent(v -> p.put("outlineVariant", byId.get(v.getId())));
    shadow.ifPresent(v -> p.put("shadow", byId.get(v.getId())));
    scrim.ifPresent(v -> p.put("scrim", byId.get(v.getId())));
    inverseSurface.ifPresent(v -> p.put("inverseSurface", byId.get(v.getId())));
    onInverseSurface.ifPresent(v -> p.put("onInverseSurface", byId.get(v.getId())));
    inversePrimary.ifPresent(v -> p.put("inversePrimary", byId.get(v.getId())));
    surfaceTint.ifPresent(v -> p.put("surfaceTint", byId.get(v.getId())));
    background.ifPresent(v -> p.put("background", byId.get(v.getId())));
    onBackground.ifPresent(v -> p.put("onBackground", byId.get(v.getId())));
    surfaceVariant.ifPresent(v -> p.put("surfaceVariant", byId.get(v.getId())));
    record(id, "colorSchemeHighContrastDark", p);
    return id;
  }
  @Override
  public int colorSchemeFromSwatch(Optional<MaterialColor> primarySwatch, Optional<Color> accentColor, Optional<Color> cardColor, Optional<Color> backgroundColor, Optional<Color> errorColor, Optional<Brightness> brightness) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    primarySwatch.ifPresent(v -> p.put("primarySwatch", byId.get(v.getId())));
    accentColor.ifPresent(v -> p.put("accentColor", byId.get(v.getId())));
    cardColor.ifPresent(v -> p.put("cardColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    errorColor.ifPresent(v -> p.put("errorColor", byId.get(v.getId())));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    record(id, "colorSchemeFromSwatch", p);
    return id;
  }
  @Override
  public int colorSchemeLerp(ColorScheme a, ColorScheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "colorSchemeLerp", p);
    return id;
  }
  @Override
  public int colorSchemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "colorSchemeOf", p);
    return id;
  }

  @Override
  public int materialColorMaterialColor(int primary, Map<Integer, Color> swatch) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("primary", primary);
    p.put("swatch", swatch.entrySet().stream().collect(java.util.stream.Collectors.toMap(en -> String.valueOf(en.getKey()), en -> byId.get(en.getValue().getId()))));
    record(id, "materialColorMaterialColor", p);
    return id;
  }

  @Override
  public <T> int colorSwatchLerp(ColorSwatch a, ColorSwatch b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "colorSwatchLerp", p);
    return id;
  }

  @Override
  public int textThemeTextTheme(Optional<TextStyle> displayLarge, Optional<TextStyle> displayMedium, Optional<TextStyle> displaySmall, Optional<TextStyle> headlineLarge, Optional<TextStyle> headlineMedium, Optional<TextStyle> headlineSmall, Optional<TextStyle> titleLarge, Optional<TextStyle> titleMedium, Optional<TextStyle> titleSmall, Optional<TextStyle> bodyLarge, Optional<TextStyle> bodyMedium, Optional<TextStyle> bodySmall, Optional<TextStyle> labelLarge, Optional<TextStyle> labelMedium, Optional<TextStyle> labelSmall) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    displayLarge.ifPresent(v -> p.put("displayLarge", byId.get(v.getId())));
    displayMedium.ifPresent(v -> p.put("displayMedium", byId.get(v.getId())));
    displaySmall.ifPresent(v -> p.put("displaySmall", byId.get(v.getId())));
    headlineLarge.ifPresent(v -> p.put("headlineLarge", byId.get(v.getId())));
    headlineMedium.ifPresent(v -> p.put("headlineMedium", byId.get(v.getId())));
    headlineSmall.ifPresent(v -> p.put("headlineSmall", byId.get(v.getId())));
    titleLarge.ifPresent(v -> p.put("titleLarge", byId.get(v.getId())));
    titleMedium.ifPresent(v -> p.put("titleMedium", byId.get(v.getId())));
    titleSmall.ifPresent(v -> p.put("titleSmall", byId.get(v.getId())));
    bodyLarge.ifPresent(v -> p.put("bodyLarge", byId.get(v.getId())));
    bodyMedium.ifPresent(v -> p.put("bodyMedium", byId.get(v.getId())));
    bodySmall.ifPresent(v -> p.put("bodySmall", byId.get(v.getId())));
    labelLarge.ifPresent(v -> p.put("labelLarge", byId.get(v.getId())));
    labelMedium.ifPresent(v -> p.put("labelMedium", byId.get(v.getId())));
    labelSmall.ifPresent(v -> p.put("labelSmall", byId.get(v.getId())));
    record(id, "textThemeTextTheme", p);
    return id;
  }
  @Override
  public int textThemeLerp(TextTheme a, TextTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "textThemeLerp", p);
    return id;
  }
  @Override
  public int textThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "textThemeOf", p);
    return id;
  }
  @Override
  public int textThemePrimaryOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "textThemePrimaryOf", p);
    return id;
  }

  @Override
  public int themeDataThemeData(Optional<Boolean> applyElevationOverlayColor, Optional<NoDefaultCupertinoThemeData> cupertinoOverrideTheme, Optional<NativeObj> inputDecorationTheme, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<TargetPlatform> platform, Optional<Boolean> useMaterial3, Optional<Boolean> useSystemColors, Optional<VisualDensity> visualDensity, Optional<ColorScheme> colorScheme, Optional<Brightness> brightness, Optional<Color> colorSchemeSeed, Optional<Color> canvasColor, Optional<Color> cardColor, Optional<Color> disabledColor, Optional<Color> dividerColor, Optional<Color> focusColor, Optional<Color> highlightColor, Optional<Color> hintColor, Optional<Color> hoverColor, Optional<Color> primaryColor, Optional<Color> primaryColorDark, Optional<Color> primaryColorLight, Optional<MaterialColor> primarySwatch, Optional<Color> scaffoldBackgroundColor, Optional<Color> secondaryHeaderColor, Optional<Color> shadowColor, Optional<Color> splashColor, Optional<Color> unselectedWidgetColor, Optional<String> fontFamily, Optional<List<String>> fontFamilyFallback, Optional<String> _package, Optional<IconThemeData> iconTheme, Optional<IconThemeData> primaryIconTheme, Optional<TextTheme> primaryTextTheme, Optional<TextTheme> textTheme, Optional<ActionIconThemeData> actionIconTheme, Optional<NativeObj> appBarTheme, Optional<BadgeThemeData> badgeTheme, Optional<BottomAppBarThemeData> bottomAppBarTheme, Optional<BottomNavigationBarThemeData> bottomNavigationBarTheme, Optional<BottomSheetThemeData> bottomSheetTheme, Optional<ButtonThemeData> buttonTheme, Optional<CardThemeData> cardTheme, Optional<CarouselViewThemeData> carouselViewTheme, Optional<CheckboxThemeData> checkboxTheme, Optional<ChipThemeData> chipTheme, Optional<DataTableThemeData> dataTableTheme, Optional<DatePickerThemeData> datePickerTheme, Optional<DialogThemeData> dialogTheme, Optional<DividerThemeData> dividerTheme, Optional<DrawerThemeData> drawerTheme, Optional<DropdownMenuThemeData> dropdownMenuTheme, Optional<ElevatedButtonThemeData> elevatedButtonTheme, Optional<ExpansionTileThemeData> expansionTileTheme, Optional<FilledButtonThemeData> filledButtonTheme, Optional<FloatingActionButtonThemeData> floatingActionButtonTheme, Optional<IconButtonThemeData> iconButtonTheme, Optional<MenuBarThemeData> menuBarTheme, Optional<MenuButtonThemeData> menuButtonTheme, Optional<MenuThemeData> menuTheme, Optional<NavigationBarThemeData> navigationBarTheme, Optional<NavigationDrawerThemeData> navigationDrawerTheme, Optional<NavigationRailThemeData> navigationRailTheme, Optional<OutlinedButtonThemeData> outlinedButtonTheme, Optional<PopupMenuThemeData> popupMenuTheme, Optional<ProgressIndicatorThemeData> progressIndicatorTheme, Optional<RadioThemeData> radioTheme, Optional<SearchBarThemeData> searchBarTheme, Optional<SearchViewThemeData> searchViewTheme, Optional<SegmentedButtonThemeData> segmentedButtonTheme, Optional<SliderThemeData> sliderTheme, Optional<SnackBarThemeData> snackBarTheme, Optional<SwitchThemeData> switchTheme, Optional<TabBarThemeData> tabBarTheme, Optional<TextButtonThemeData> textButtonTheme, Optional<TextSelectionThemeData> textSelectionTheme, Optional<TimePickerThemeData> timePickerTheme, Optional<ToggleButtonsThemeData> toggleButtonsTheme, Optional<TooltipThemeData> tooltipTheme, Optional<Color> dialogBackgroundColor, Optional<Color> indicatorColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    applyElevationOverlayColor.ifPresent(v -> p.put("applyElevationOverlayColor", v));
    cupertinoOverrideTheme.ifPresent(v -> p.put("cupertinoOverrideTheme", byId.get(v.getId())));
    inputDecorationTheme.ifPresent(v -> p.put("inputDecorationTheme", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    platform.ifPresent(v -> p.put("platform", v.ordinal()));
    useMaterial3.ifPresent(v -> p.put("useMaterial3", v));
    useSystemColors.ifPresent(v -> p.put("useSystemColors", v));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    colorScheme.ifPresent(v -> p.put("colorScheme", byId.get(v.getId())));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    colorSchemeSeed.ifPresent(v -> p.put("colorSchemeSeed", byId.get(v.getId())));
    canvasColor.ifPresent(v -> p.put("canvasColor", byId.get(v.getId())));
    cardColor.ifPresent(v -> p.put("cardColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    hintColor.ifPresent(v -> p.put("hintColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    primaryColor.ifPresent(v -> p.put("primaryColor", byId.get(v.getId())));
    primaryColorDark.ifPresent(v -> p.put("primaryColorDark", byId.get(v.getId())));
    primaryColorLight.ifPresent(v -> p.put("primaryColorLight", byId.get(v.getId())));
    primarySwatch.ifPresent(v -> p.put("primarySwatch", byId.get(v.getId())));
    scaffoldBackgroundColor.ifPresent(v -> p.put("scaffoldBackgroundColor", byId.get(v.getId())));
    secondaryHeaderColor.ifPresent(v -> p.put("secondaryHeaderColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    unselectedWidgetColor.ifPresent(v -> p.put("unselectedWidgetColor", byId.get(v.getId())));
    fontFamily.ifPresent(v -> p.put("fontFamily", v));
    fontFamilyFallback.ifPresent(v -> p.put("fontFamilyFallback", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    _package.ifPresent(v -> p.put("package", v));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    primaryIconTheme.ifPresent(v -> p.put("primaryIconTheme", byId.get(v.getId())));
    primaryTextTheme.ifPresent(v -> p.put("primaryTextTheme", byId.get(v.getId())));
    textTheme.ifPresent(v -> p.put("textTheme", byId.get(v.getId())));
    actionIconTheme.ifPresent(v -> p.put("actionIconTheme", byId.get(v.getId())));
    appBarTheme.ifPresent(v -> p.put("appBarTheme", byId.get(v.getId())));
    badgeTheme.ifPresent(v -> p.put("badgeTheme", byId.get(v.getId())));
    bottomAppBarTheme.ifPresent(v -> p.put("bottomAppBarTheme", byId.get(v.getId())));
    bottomNavigationBarTheme.ifPresent(v -> p.put("bottomNavigationBarTheme", byId.get(v.getId())));
    bottomSheetTheme.ifPresent(v -> p.put("bottomSheetTheme", byId.get(v.getId())));
    buttonTheme.ifPresent(v -> p.put("buttonTheme", byId.get(v.getId())));
    cardTheme.ifPresent(v -> p.put("cardTheme", byId.get(v.getId())));
    carouselViewTheme.ifPresent(v -> p.put("carouselViewTheme", byId.get(v.getId())));
    checkboxTheme.ifPresent(v -> p.put("checkboxTheme", byId.get(v.getId())));
    chipTheme.ifPresent(v -> p.put("chipTheme", byId.get(v.getId())));
    dataTableTheme.ifPresent(v -> p.put("dataTableTheme", byId.get(v.getId())));
    datePickerTheme.ifPresent(v -> p.put("datePickerTheme", byId.get(v.getId())));
    dialogTheme.ifPresent(v -> p.put("dialogTheme", byId.get(v.getId())));
    dividerTheme.ifPresent(v -> p.put("dividerTheme", byId.get(v.getId())));
    drawerTheme.ifPresent(v -> p.put("drawerTheme", byId.get(v.getId())));
    dropdownMenuTheme.ifPresent(v -> p.put("dropdownMenuTheme", byId.get(v.getId())));
    elevatedButtonTheme.ifPresent(v -> p.put("elevatedButtonTheme", byId.get(v.getId())));
    expansionTileTheme.ifPresent(v -> p.put("expansionTileTheme", byId.get(v.getId())));
    filledButtonTheme.ifPresent(v -> p.put("filledButtonTheme", byId.get(v.getId())));
    floatingActionButtonTheme.ifPresent(v -> p.put("floatingActionButtonTheme", byId.get(v.getId())));
    iconButtonTheme.ifPresent(v -> p.put("iconButtonTheme", byId.get(v.getId())));
    menuBarTheme.ifPresent(v -> p.put("menuBarTheme", byId.get(v.getId())));
    menuButtonTheme.ifPresent(v -> p.put("menuButtonTheme", byId.get(v.getId())));
    menuTheme.ifPresent(v -> p.put("menuTheme", byId.get(v.getId())));
    navigationBarTheme.ifPresent(v -> p.put("navigationBarTheme", byId.get(v.getId())));
    navigationDrawerTheme.ifPresent(v -> p.put("navigationDrawerTheme", byId.get(v.getId())));
    navigationRailTheme.ifPresent(v -> p.put("navigationRailTheme", byId.get(v.getId())));
    outlinedButtonTheme.ifPresent(v -> p.put("outlinedButtonTheme", byId.get(v.getId())));
    popupMenuTheme.ifPresent(v -> p.put("popupMenuTheme", byId.get(v.getId())));
    progressIndicatorTheme.ifPresent(v -> p.put("progressIndicatorTheme", byId.get(v.getId())));
    radioTheme.ifPresent(v -> p.put("radioTheme", byId.get(v.getId())));
    searchBarTheme.ifPresent(v -> p.put("searchBarTheme", byId.get(v.getId())));
    searchViewTheme.ifPresent(v -> p.put("searchViewTheme", byId.get(v.getId())));
    segmentedButtonTheme.ifPresent(v -> p.put("segmentedButtonTheme", byId.get(v.getId())));
    sliderTheme.ifPresent(v -> p.put("sliderTheme", byId.get(v.getId())));
    snackBarTheme.ifPresent(v -> p.put("snackBarTheme", byId.get(v.getId())));
    switchTheme.ifPresent(v -> p.put("switchTheme", byId.get(v.getId())));
    tabBarTheme.ifPresent(v -> p.put("tabBarTheme", byId.get(v.getId())));
    textButtonTheme.ifPresent(v -> p.put("textButtonTheme", byId.get(v.getId())));
    textSelectionTheme.ifPresent(v -> p.put("textSelectionTheme", byId.get(v.getId())));
    timePickerTheme.ifPresent(v -> p.put("timePickerTheme", byId.get(v.getId())));
    toggleButtonsTheme.ifPresent(v -> p.put("toggleButtonsTheme", byId.get(v.getId())));
    tooltipTheme.ifPresent(v -> p.put("tooltipTheme", byId.get(v.getId())));
    dialogBackgroundColor.ifPresent(v -> p.put("dialogBackgroundColor", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    record(id, "themeDataThemeData", p);
    return id;
  }
  @Override
  public int themeDataFrom(ColorScheme colorScheme, Optional<TextTheme> textTheme, Optional<Boolean> useMaterial3) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("colorScheme", byId.get(colorScheme.getId()));
    textTheme.ifPresent(v -> p.put("textTheme", byId.get(v.getId())));
    useMaterial3.ifPresent(v -> p.put("useMaterial3", v));
    record(id, "themeDataFrom", p);
    return id;
  }
  @Override
  public int themeDataLight(Optional<Boolean> useMaterial3) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    useMaterial3.ifPresent(v -> p.put("useMaterial3", v));
    record(id, "themeDataLight", p);
    return id;
  }
  @Override
  public int themeDataDark(Optional<Boolean> useMaterial3) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    useMaterial3.ifPresent(v -> p.put("useMaterial3", v));
    record(id, "themeDataDark", p);
    return id;
  }
  @Override
  public int themeDataFallback(Optional<Boolean> useMaterial3) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    useMaterial3.ifPresent(v -> p.put("useMaterial3", v));
    record(id, "themeDataFallback", p);
    return id;
  }
  @Override
  public int themeDataLocalize(ThemeData baseTheme, TextTheme localTextGeometry) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("baseTheme", byId.get(baseTheme.getId()));
    p.put("localTextGeometry", byId.get(localTextGeometry.getId()));
    record(id, "themeDataLocalize", p);
    return id;
  }
  @Override
  public int themeDataEstimateBrightnessForColor(Color color) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("color", byId.get(color.getId()));
    record(id, "themeDataEstimateBrightnessForColor", p);
    return id;
  }
  @Override
  public int themeDataLerp(ThemeData a, ThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "themeDataLerp", p);
    return id;
  }

  @Override
  public int noDefaultCupertinoThemeDataNoDefaultCupertinoThemeData(Optional<Brightness> brightness, Optional<Color> primaryColor, Optional<Color> primaryContrastingColor, Optional<CupertinoTextThemeData> textTheme, Optional<Color> barBackgroundColor, Optional<Color> scaffoldBackgroundColor, Optional<Color> selectionHandleColor, Optional<Boolean> applyThemeToAll) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primaryColor.ifPresent(v -> p.put("primaryColor", byId.get(v.getId())));
    primaryContrastingColor.ifPresent(v -> p.put("primaryContrastingColor", byId.get(v.getId())));
    textTheme.ifPresent(v -> p.put("textTheme", byId.get(v.getId())));
    barBackgroundColor.ifPresent(v -> p.put("barBackgroundColor", byId.get(v.getId())));
    scaffoldBackgroundColor.ifPresent(v -> p.put("scaffoldBackgroundColor", byId.get(v.getId())));
    selectionHandleColor.ifPresent(v -> p.put("selectionHandleColor", byId.get(v.getId())));
    applyThemeToAll.ifPresent(v -> p.put("applyThemeToAll", v));
    record(id, "noDefaultCupertinoThemeDataNoDefaultCupertinoThemeData", p);
    return id;
  }

  @Override
  public int actionIconThemeDataActionIconThemeData(Optional<Function<BuildContext, Widget>> backButtonIconBuilder, Optional<Function<BuildContext, Widget>> closeButtonIconBuilder, Optional<Function<BuildContext, Widget>> drawerButtonIconBuilder, Optional<Function<BuildContext, Widget>> endDrawerButtonIconBuilder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (backButtonIconBuilder != null) { p.put("backButtonIconBuilder", nextCallbackId++); }
    if (closeButtonIconBuilder != null) { p.put("closeButtonIconBuilder", nextCallbackId++); }
    if (drawerButtonIconBuilder != null) { p.put("drawerButtonIconBuilder", nextCallbackId++); }
    if (endDrawerButtonIconBuilder != null) { p.put("endDrawerButtonIconBuilder", nextCallbackId++); }
    record(id, "actionIconThemeDataActionIconThemeData", p);
    return id;
  }
  @Override
  public int actionIconThemeDataLerp(ActionIconThemeData a, ActionIconThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "actionIconThemeDataLerp", p);
    return id;
  }

  @Override
  public int badgeThemeDataBadgeThemeData(Optional<Color> backgroundColor, Optional<Color> textColor, OptionalDouble smallSize, OptionalDouble largeSize, Optional<TextStyle> textStyle, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, Optional<Offset> offset) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    if (smallSize.isPresent()) { p.put("smallSize", smallSize.getAsDouble()); }
    if (largeSize.isPresent()) { p.put("largeSize", largeSize.getAsDouble()); }
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    record(id, "badgeThemeDataBadgeThemeData", p);
    return id;
  }
  @Override
  public int badgeThemeDataLerp(BadgeThemeData a, BadgeThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "badgeThemeDataLerp", p);
    return id;
  }

  @Override
  public int bottomAppBarThemeDataBottomAppBarThemeData(Optional<Color> color, OptionalDouble elevation, OptionalDouble height, Optional<Color> surfaceTintColor, Optional<Color> shadowColor, Optional<EdgeInsetsGeometry> padding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    record(id, "bottomAppBarThemeDataBottomAppBarThemeData", p);
    return id;
  }
  @Override
  public int bottomAppBarThemeDataLerp(BottomAppBarThemeData a, BottomAppBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "bottomAppBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int bottomNavigationBarThemeDataBottomNavigationBarThemeData(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<IconThemeData> selectedIconTheme, Optional<IconThemeData> unselectedIconTheme, Optional<Color> selectedItemColor, Optional<Color> unselectedItemColor, Optional<TextStyle> selectedLabelStyle, Optional<TextStyle> unselectedLabelStyle, Optional<Boolean> showSelectedLabels, Optional<Boolean> showUnselectedLabels, Optional<BottomNavigationBarType> type, Optional<Boolean> enableFeedback, Optional<BottomNavigationBarLandscapeLayout> landscapeLayout) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    selectedIconTheme.ifPresent(v -> p.put("selectedIconTheme", byId.get(v.getId())));
    unselectedIconTheme.ifPresent(v -> p.put("unselectedIconTheme", byId.get(v.getId())));
    selectedItemColor.ifPresent(v -> p.put("selectedItemColor", byId.get(v.getId())));
    unselectedItemColor.ifPresent(v -> p.put("unselectedItemColor", byId.get(v.getId())));
    selectedLabelStyle.ifPresent(v -> p.put("selectedLabelStyle", byId.get(v.getId())));
    unselectedLabelStyle.ifPresent(v -> p.put("unselectedLabelStyle", byId.get(v.getId())));
    showSelectedLabels.ifPresent(v -> p.put("showSelectedLabels", v));
    showUnselectedLabels.ifPresent(v -> p.put("showUnselectedLabels", v));
    type.ifPresent(v -> p.put("type", v.ordinal()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    landscapeLayout.ifPresent(v -> p.put("landscapeLayout", v.ordinal()));
    record(id, "bottomNavigationBarThemeDataBottomNavigationBarThemeData", p);
    return id;
  }
  @Override
  public int bottomNavigationBarThemeDataLerp(BottomNavigationBarThemeData a, BottomNavigationBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "bottomNavigationBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int bottomSheetThemeDataBottomSheetThemeData(Optional<Color> backgroundColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<Color> modalBackgroundColor, Optional<Color> modalBarrierColor, Optional<Color> shadowColor, OptionalDouble modalElevation, Optional<ShapeBorder> shape, Optional<Boolean> showDragHandle, Optional<Color> dragHandleColor, Optional<Clip> clipBehavior, Optional<BoxConstraints> constraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    modalBackgroundColor.ifPresent(v -> p.put("modalBackgroundColor", byId.get(v.getId())));
    modalBarrierColor.ifPresent(v -> p.put("modalBarrierColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    if (modalElevation.isPresent()) { p.put("modalElevation", modalElevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    showDragHandle.ifPresent(v -> p.put("showDragHandle", v));
    dragHandleColor.ifPresent(v -> p.put("dragHandleColor", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    record(id, "bottomSheetThemeDataBottomSheetThemeData", p);
    return id;
  }
  @Override
  public int bottomSheetThemeDataLerp(BottomSheetThemeData a, BottomSheetThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "bottomSheetThemeDataLerp", p);
    return id;
  }

  @Override
  public int buttonThemeDataButtonThemeData(Optional<ButtonTextTheme> textTheme, OptionalDouble minWidth, OptionalDouble height, Optional<EdgeInsetsGeometry> padding, Optional<ShapeBorder> shape, Optional<ButtonBarLayoutBehavior> layoutBehavior, Optional<Boolean> alignedDropdown, Optional<Color> buttonColor, Optional<Color> disabledColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<ColorScheme> colorScheme, Optional<MaterialTapTargetSize> materialTapTargetSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    textTheme.ifPresent(v -> p.put("textTheme", v.ordinal()));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    layoutBehavior.ifPresent(v -> p.put("layoutBehavior", v.ordinal()));
    alignedDropdown.ifPresent(v -> p.put("alignedDropdown", v));
    buttonColor.ifPresent(v -> p.put("buttonColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    colorScheme.ifPresent(v -> p.put("colorScheme", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    record(id, "buttonThemeDataButtonThemeData", p);
    return id;
  }

  @Override
  public int cardThemeDataCardThemeData(Optional<Clip> clipBehavior, Optional<Color> color, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<EdgeInsetsGeometry> margin, Optional<ShapeBorder> shape) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    record(id, "cardThemeDataCardThemeData", p);
    return id;
  }
  @Override
  public int cardThemeDataLerp(CardThemeData a, CardThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "cardThemeDataLerp", p);
    return id;
  }

  @Override
  public int carouselViewThemeDataCarouselViewThemeData(OptionalDouble elevation, Optional<Color> backgroundColor, Optional<Color> overlayColor, Optional<OutlinedBorder> shape, Optional<EdgeInsets> padding, Optional<Clip> itemClipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    itemClipBehavior.ifPresent(v -> p.put("itemClipBehavior", v.ordinal()));
    record(id, "carouselViewThemeDataCarouselViewThemeData", p);
    return id;
  }
  @Override
  public int carouselViewThemeDataLerp(CarouselViewThemeData a, CarouselViewThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "carouselViewThemeDataLerp", p);
    return id;
  }

  @Override
  public int checkboxThemeDataCheckboxThemeData(Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<OutlinedBorder> shape, Optional<BorderSide> side) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    record(id, "checkboxThemeDataCheckboxThemeData", p);
    return id;
  }
  @Override
  public int checkboxThemeDataLerp(CheckboxThemeData a, CheckboxThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "checkboxThemeDataLerp", p);
    return id;
  }

  @Override
  public int chipThemeDataChipThemeData(Optional<Color> color, Optional<Color> backgroundColor, Optional<Color> deleteIconColor, Optional<Color> disabledColor, Optional<Color> selectedColor, Optional<Color> secondarySelectedColor, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<EdgeInsetsGeometry> labelPadding, Optional<EdgeInsetsGeometry> padding, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<TextStyle> labelStyle, Optional<TextStyle> secondaryLabelStyle, Optional<Brightness> brightness, OptionalDouble elevation, OptionalDouble pressElevation, Optional<IconThemeData> iconTheme, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    secondarySelectedColor.ifPresent(v -> p.put("secondarySelectedColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    secondaryLabelStyle.ifPresent(v -> p.put("secondaryLabelStyle", byId.get(v.getId())));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "chipThemeDataChipThemeData", p);
    return id;
  }
  @Override
  public int chipThemeDataFromDefaults(Optional<Brightness> brightness, Optional<Color> primaryColor, Color secondaryColor, TextStyle labelStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primaryColor.ifPresent(v -> p.put("primaryColor", byId.get(v.getId())));
    p.put("secondaryColor", byId.get(secondaryColor.getId()));
    p.put("labelStyle", byId.get(labelStyle.getId()));
    record(id, "chipThemeDataFromDefaults", p);
    return id;
  }
  @Override
  public int chipThemeDataLerp(ChipThemeData a, ChipThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "chipThemeDataLerp", p);
    return id;
  }

  @Override
  public int dataTableThemeDataDataTableThemeData(Optional<Decoration> decoration, Optional<Color> dataRowColor, OptionalDouble dataRowHeight, OptionalDouble dataRowMinHeight, OptionalDouble dataRowMaxHeight, Optional<TextStyle> dataTextStyle, Optional<Color> headingRowColor, OptionalDouble headingRowHeight, Optional<TextStyle> headingTextStyle, OptionalDouble horizontalMargin, OptionalDouble columnSpacing, OptionalDouble dividerThickness, OptionalDouble checkboxHorizontalMargin, Optional<MainAxisAlignment> headingRowAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    dataRowColor.ifPresent(v -> p.put("dataRowColor", byId.get(v.getId())));
    if (dataRowHeight.isPresent()) { p.put("dataRowHeight", dataRowHeight.getAsDouble()); }
    if (dataRowMinHeight.isPresent()) { p.put("dataRowMinHeight", dataRowMinHeight.getAsDouble()); }
    if (dataRowMaxHeight.isPresent()) { p.put("dataRowMaxHeight", dataRowMaxHeight.getAsDouble()); }
    dataTextStyle.ifPresent(v -> p.put("dataTextStyle", byId.get(v.getId())));
    headingRowColor.ifPresent(v -> p.put("headingRowColor", byId.get(v.getId())));
    if (headingRowHeight.isPresent()) { p.put("headingRowHeight", headingRowHeight.getAsDouble()); }
    headingTextStyle.ifPresent(v -> p.put("headingTextStyle", byId.get(v.getId())));
    if (horizontalMargin.isPresent()) { p.put("horizontalMargin", horizontalMargin.getAsDouble()); }
    if (columnSpacing.isPresent()) { p.put("columnSpacing", columnSpacing.getAsDouble()); }
    if (dividerThickness.isPresent()) { p.put("dividerThickness", dividerThickness.getAsDouble()); }
    if (checkboxHorizontalMargin.isPresent()) { p.put("checkboxHorizontalMargin", checkboxHorizontalMargin.getAsDouble()); }
    headingRowAlignment.ifPresent(v -> p.put("headingRowAlignment", v.ordinal()));
    record(id, "dataTableThemeDataDataTableThemeData", p);
    return id;
  }
  @Override
  public int dataTableThemeDataLerp(DataTableThemeData a, DataTableThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "dataTableThemeDataLerp", p);
    return id;
  }

  @Override
  public int datePickerThemeDataDatePickerThemeData(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<Color> headerBackgroundColor, Optional<Color> headerForegroundColor, Optional<TextStyle> headerHeadlineStyle, Optional<TextStyle> headerHelpStyle, Optional<TextStyle> weekdayStyle, Optional<TextStyle> dayStyle, Optional<Color> dayForegroundColor, Optional<Color> dayBackgroundColor, Optional<Color> dayOverlayColor, Optional<OutlinedBorder> dayShape, Optional<Color> todayForegroundColor, Optional<Color> todayBackgroundColor, Optional<BorderSide> todayBorder, Optional<TextStyle> yearStyle, Optional<Color> yearForegroundColor, Optional<Color> yearBackgroundColor, Optional<Color> yearOverlayColor, Optional<OutlinedBorder> yearShape, Optional<Color> rangePickerBackgroundColor, OptionalDouble rangePickerElevation, Optional<Color> rangePickerShadowColor, Optional<Color> rangePickerSurfaceTintColor, Optional<ShapeBorder> rangePickerShape, Optional<Color> rangePickerHeaderBackgroundColor, Optional<Color> rangePickerHeaderForegroundColor, Optional<TextStyle> rangePickerHeaderHeadlineStyle, Optional<TextStyle> rangePickerHeaderHelpStyle, Optional<Color> rangeSelectionBackgroundColor, Optional<Color> rangeSelectionOverlayColor, Optional<Color> dividerColor, Optional<NativeObj> inputDecorationTheme, Optional<TextStyle> toggleButtonTextStyle, Optional<Color> subHeaderForegroundColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    headerBackgroundColor.ifPresent(v -> p.put("headerBackgroundColor", byId.get(v.getId())));
    headerForegroundColor.ifPresent(v -> p.put("headerForegroundColor", byId.get(v.getId())));
    headerHeadlineStyle.ifPresent(v -> p.put("headerHeadlineStyle", byId.get(v.getId())));
    headerHelpStyle.ifPresent(v -> p.put("headerHelpStyle", byId.get(v.getId())));
    weekdayStyle.ifPresent(v -> p.put("weekdayStyle", byId.get(v.getId())));
    dayStyle.ifPresent(v -> p.put("dayStyle", byId.get(v.getId())));
    dayForegroundColor.ifPresent(v -> p.put("dayForegroundColor", byId.get(v.getId())));
    dayBackgroundColor.ifPresent(v -> p.put("dayBackgroundColor", byId.get(v.getId())));
    dayOverlayColor.ifPresent(v -> p.put("dayOverlayColor", byId.get(v.getId())));
    dayShape.ifPresent(v -> p.put("dayShape", byId.get(v.getId())));
    todayForegroundColor.ifPresent(v -> p.put("todayForegroundColor", byId.get(v.getId())));
    todayBackgroundColor.ifPresent(v -> p.put("todayBackgroundColor", byId.get(v.getId())));
    todayBorder.ifPresent(v -> p.put("todayBorder", byId.get(v.getId())));
    yearStyle.ifPresent(v -> p.put("yearStyle", byId.get(v.getId())));
    yearForegroundColor.ifPresent(v -> p.put("yearForegroundColor", byId.get(v.getId())));
    yearBackgroundColor.ifPresent(v -> p.put("yearBackgroundColor", byId.get(v.getId())));
    yearOverlayColor.ifPresent(v -> p.put("yearOverlayColor", byId.get(v.getId())));
    yearShape.ifPresent(v -> p.put("yearShape", byId.get(v.getId())));
    rangePickerBackgroundColor.ifPresent(v -> p.put("rangePickerBackgroundColor", byId.get(v.getId())));
    if (rangePickerElevation.isPresent()) { p.put("rangePickerElevation", rangePickerElevation.getAsDouble()); }
    rangePickerShadowColor.ifPresent(v -> p.put("rangePickerShadowColor", byId.get(v.getId())));
    rangePickerSurfaceTintColor.ifPresent(v -> p.put("rangePickerSurfaceTintColor", byId.get(v.getId())));
    rangePickerShape.ifPresent(v -> p.put("rangePickerShape", byId.get(v.getId())));
    rangePickerHeaderBackgroundColor.ifPresent(v -> p.put("rangePickerHeaderBackgroundColor", byId.get(v.getId())));
    rangePickerHeaderForegroundColor.ifPresent(v -> p.put("rangePickerHeaderForegroundColor", byId.get(v.getId())));
    rangePickerHeaderHeadlineStyle.ifPresent(v -> p.put("rangePickerHeaderHeadlineStyle", byId.get(v.getId())));
    rangePickerHeaderHelpStyle.ifPresent(v -> p.put("rangePickerHeaderHelpStyle", byId.get(v.getId())));
    rangeSelectionBackgroundColor.ifPresent(v -> p.put("rangeSelectionBackgroundColor", byId.get(v.getId())));
    rangeSelectionOverlayColor.ifPresent(v -> p.put("rangeSelectionOverlayColor", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    inputDecorationTheme.ifPresent(v -> p.put("inputDecorationTheme", byId.get(v.getId())));
    toggleButtonTextStyle.ifPresent(v -> p.put("toggleButtonTextStyle", byId.get(v.getId())));
    subHeaderForegroundColor.ifPresent(v -> p.put("subHeaderForegroundColor", byId.get(v.getId())));
    record(id, "datePickerThemeDataDatePickerThemeData", p);
    return id;
  }
  @Override
  public int datePickerThemeDataLerp(DatePickerThemeData a, DatePickerThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "datePickerThemeDataLerp", p);
    return id;
  }

  @Override
  public int dialogThemeDataDialogThemeData(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<Color> iconColor, Optional<TextStyle> titleTextStyle, Optional<TextStyle> contentTextStyle, Optional<EdgeInsetsGeometry> actionsPadding, Optional<Color> barrierColor, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<BoxConstraints> constraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    barrierColor.ifPresent(v -> p.put("barrierColor", byId.get(v.getId())));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    record(id, "dialogThemeDataDialogThemeData", p);
    return id;
  }
  @Override
  public int dialogThemeDataLerp(DialogThemeData a, DialogThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "dialogThemeDataLerp", p);
    return id;
  }

  @Override
  public int dividerThemeDataDividerThemeData(Optional<Color> color, OptionalDouble space, OptionalDouble thickness, OptionalDouble indent, OptionalDouble endIndent, Optional<BorderRadiusGeometry> radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (space.isPresent()) { p.put("space", space.getAsDouble()); }
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    if (indent.isPresent()) { p.put("indent", indent.getAsDouble()); }
    if (endIndent.isPresent()) { p.put("endIndent", endIndent.getAsDouble()); }
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    record(id, "dividerThemeDataDividerThemeData", p);
    return id;
  }
  @Override
  public int dividerThemeDataLerp(DividerThemeData a, DividerThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "dividerThemeDataLerp", p);
    return id;
  }

  @Override
  public int drawerThemeDataDrawerThemeData(Optional<Color> backgroundColor, Optional<Color> scrimColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<ShapeBorder> endShape, OptionalDouble width, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    scrimColor.ifPresent(v -> p.put("scrimColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    endShape.ifPresent(v -> p.put("endShape", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "drawerThemeDataDrawerThemeData", p);
    return id;
  }
  @Override
  public int drawerThemeDataLerp(DrawerThemeData a, DrawerThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "drawerThemeDataLerp", p);
    return id;
  }

  @Override
  public int dropdownMenuThemeDataDropdownMenuThemeData(Optional<TextStyle> textStyle, Optional<NativeObj> inputDecorationTheme, Optional<Color> disabledColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    inputDecorationTheme.ifPresent(v -> p.put("inputDecorationTheme", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    record(id, "dropdownMenuThemeDataDropdownMenuThemeData", p);
    return id;
  }
  @Override
  public int dropdownMenuThemeDataLerp(DropdownMenuThemeData a, DropdownMenuThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "dropdownMenuThemeDataLerp", p);
    return id;
  }

  @Override
  public int elevatedButtonThemeDataElevatedButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "elevatedButtonThemeDataElevatedButtonThemeData", p);
    return id;
  }
  @Override
  public int elevatedButtonThemeDataLerp(ElevatedButtonThemeData a, ElevatedButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "elevatedButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int expansionTileThemeDataExpansionTileThemeData(Optional<Color> backgroundColor, Optional<Color> collapsedBackgroundColor, Optional<EdgeInsetsGeometry> tilePadding, Optional<AlignmentGeometry> expandedAlignment, Optional<EdgeInsetsGeometry> childrenPadding, Optional<Color> iconColor, Optional<Color> collapsedIconColor, Optional<Color> textColor, Optional<Color> collapsedTextColor, Optional<ShapeBorder> shape, Optional<ShapeBorder> collapsedShape, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    collapsedBackgroundColor.ifPresent(v -> p.put("collapsedBackgroundColor", byId.get(v.getId())));
    tilePadding.ifPresent(v -> p.put("tilePadding", byId.get(v.getId())));
    expandedAlignment.ifPresent(v -> p.put("expandedAlignment", byId.get(v.getId())));
    childrenPadding.ifPresent(v -> p.put("childrenPadding", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    collapsedIconColor.ifPresent(v -> p.put("collapsedIconColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    collapsedTextColor.ifPresent(v -> p.put("collapsedTextColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    collapsedShape.ifPresent(v -> p.put("collapsedShape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "expansionTileThemeDataExpansionTileThemeData", p);
    return id;
  }
  @Override
  public int expansionTileThemeDataLerp(ExpansionTileThemeData a, ExpansionTileThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "expansionTileThemeDataLerp", p);
    return id;
  }

  @Override
  public int filledButtonThemeDataFilledButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "filledButtonThemeDataFilledButtonThemeData", p);
    return id;
  }
  @Override
  public int filledButtonThemeDataLerp(FilledButtonThemeData a, FilledButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "filledButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int floatingActionButtonThemeDataFloatingActionButtonThemeData(Optional<Color> foregroundColor, Optional<Color> backgroundColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> splashColor, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble disabledElevation, OptionalDouble highlightElevation, Optional<ShapeBorder> shape, Optional<Boolean> enableFeedback, OptionalDouble iconSize, Optional<BoxConstraints> sizeConstraints, Optional<BoxConstraints> smallSizeConstraints, Optional<BoxConstraints> largeSizeConstraints, Optional<BoxConstraints> extendedSizeConstraints, OptionalDouble extendedIconLabelSpacing, Optional<EdgeInsetsGeometry> extendedPadding, Optional<TextStyle> extendedTextStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    sizeConstraints.ifPresent(v -> p.put("sizeConstraints", byId.get(v.getId())));
    smallSizeConstraints.ifPresent(v -> p.put("smallSizeConstraints", byId.get(v.getId())));
    largeSizeConstraints.ifPresent(v -> p.put("largeSizeConstraints", byId.get(v.getId())));
    extendedSizeConstraints.ifPresent(v -> p.put("extendedSizeConstraints", byId.get(v.getId())));
    if (extendedIconLabelSpacing.isPresent()) { p.put("extendedIconLabelSpacing", extendedIconLabelSpacing.getAsDouble()); }
    extendedPadding.ifPresent(v -> p.put("extendedPadding", byId.get(v.getId())));
    extendedTextStyle.ifPresent(v -> p.put("extendedTextStyle", byId.get(v.getId())));
    record(id, "floatingActionButtonThemeDataFloatingActionButtonThemeData", p);
    return id;
  }
  @Override
  public int floatingActionButtonThemeDataLerp(FloatingActionButtonThemeData a, FloatingActionButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "floatingActionButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int iconButtonThemeDataIconButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "iconButtonThemeDataIconButtonThemeData", p);
    return id;
  }
  @Override
  public int iconButtonThemeDataLerp(IconButtonThemeData a, IconButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "iconButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int menuBarThemeDataMenuBarThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "menuBarThemeDataMenuBarThemeData", p);
    return id;
  }
  @Override
  public int menuBarThemeDataLerp(MenuBarThemeData a, MenuBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "menuBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int menuButtonThemeDataMenuButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "menuButtonThemeDataMenuButtonThemeData", p);
    return id;
  }
  @Override
  public int menuButtonThemeDataLerp(MenuButtonThemeData a, MenuButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "menuButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int menuThemeDataMenuThemeData(Optional<Widget> submenuIcon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    submenuIcon.ifPresent(v -> p.put("submenuIcon", byId.get(v.getId())));
    record(id, "menuThemeDataMenuThemeData", p);
    return id;
  }
  @Override
  public int menuThemeDataLerp(MenuThemeData a, MenuThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "menuThemeDataLerp", p);
    return id;
  }

  @Override
  public int navigationBarThemeDataNavigationBarThemeData(OptionalDouble height, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, Optional<TextStyle> labelTextStyle, Optional<IconThemeData> iconTheme, Optional<NavigationDestinationLabelBehavior> labelBehavior, Optional<Color> overlayColor, Optional<EdgeInsetsGeometry> labelPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    labelBehavior.ifPresent(v -> p.put("labelBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    record(id, "navigationBarThemeDataNavigationBarThemeData", p);
    return id;
  }
  @Override
  public int navigationBarThemeDataLerp(NavigationBarThemeData a, NavigationBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "navigationBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int navigationDrawerThemeDataNavigationDrawerThemeData(OptionalDouble tileHeight, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, Optional<TextStyle> labelTextStyle, Optional<IconThemeData> iconTheme) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (tileHeight.isPresent()) { p.put("tileHeight", tileHeight.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    record(id, "navigationDrawerThemeDataNavigationDrawerThemeData", p);
    return id;
  }
  @Override
  public int navigationDrawerThemeDataLerp(NavigationDrawerThemeData a, NavigationDrawerThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "navigationDrawerThemeDataLerp", p);
    return id;
  }

  @Override
  public int navigationRailThemeDataNavigationRailThemeData(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<TextStyle> unselectedLabelTextStyle, Optional<TextStyle> selectedLabelTextStyle, Optional<IconThemeData> unselectedIconTheme, Optional<IconThemeData> selectedIconTheme, OptionalDouble groupAlignment, Optional<NavigationRailLabelType> labelType, Optional<Boolean> useIndicator, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, OptionalDouble minWidth, OptionalDouble minExtendedWidth) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    unselectedLabelTextStyle.ifPresent(v -> p.put("unselectedLabelTextStyle", byId.get(v.getId())));
    selectedLabelTextStyle.ifPresent(v -> p.put("selectedLabelTextStyle", byId.get(v.getId())));
    unselectedIconTheme.ifPresent(v -> p.put("unselectedIconTheme", byId.get(v.getId())));
    selectedIconTheme.ifPresent(v -> p.put("selectedIconTheme", byId.get(v.getId())));
    if (groupAlignment.isPresent()) { p.put("groupAlignment", groupAlignment.getAsDouble()); }
    labelType.ifPresent(v -> p.put("labelType", v.ordinal()));
    useIndicator.ifPresent(v -> p.put("useIndicator", v));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (minExtendedWidth.isPresent()) { p.put("minExtendedWidth", minExtendedWidth.getAsDouble()); }
    record(id, "navigationRailThemeDataNavigationRailThemeData", p);
    return id;
  }
  @Override
  public int navigationRailThemeDataLerp(NavigationRailThemeData a, NavigationRailThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "navigationRailThemeDataLerp", p);
    return id;
  }

  @Override
  public int outlinedButtonThemeDataOutlinedButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "outlinedButtonThemeDataOutlinedButtonThemeData", p);
    return id;
  }
  @Override
  public int outlinedButtonThemeDataLerp(OutlinedButtonThemeData a, OutlinedButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "outlinedButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int popupMenuThemeDataPopupMenuThemeData(Optional<Color> color, Optional<ShapeBorder> shape, Optional<EdgeInsetsGeometry> menuPadding, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<TextStyle> textStyle, Optional<TextStyle> labelTextStyle, Optional<Boolean> enableFeedback, Optional<PopupMenuPosition> position, Optional<Color> iconColor, OptionalDouble iconSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    menuPadding.ifPresent(v -> p.put("menuPadding", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    position.ifPresent(v -> p.put("position", v.ordinal()));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    record(id, "popupMenuThemeDataPopupMenuThemeData", p);
    return id;
  }
  @Override
  public int popupMenuThemeDataLerp(PopupMenuThemeData a, PopupMenuThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "popupMenuThemeDataLerp", p);
    return id;
  }

  @Override
  public int progressIndicatorThemeDataProgressIndicatorThemeData(Optional<Color> color, Optional<Color> linearTrackColor, OptionalDouble linearMinHeight, Optional<Color> circularTrackColor, Optional<Color> refreshBackgroundColor, Optional<BorderRadiusGeometry> borderRadius, Optional<Color> stopIndicatorColor, OptionalDouble stopIndicatorRadius, OptionalDouble strokeWidth, OptionalDouble strokeAlign, Optional<StrokeCap> strokeCap, Optional<BoxConstraints> constraints, OptionalDouble trackGap, Optional<EdgeInsetsGeometry> circularTrackPadding, Optional<Boolean> year2023, Optional<AnimationController> controller) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    linearTrackColor.ifPresent(v -> p.put("linearTrackColor", byId.get(v.getId())));
    if (linearMinHeight.isPresent()) { p.put("linearMinHeight", linearMinHeight.getAsDouble()); }
    circularTrackColor.ifPresent(v -> p.put("circularTrackColor", byId.get(v.getId())));
    refreshBackgroundColor.ifPresent(v -> p.put("refreshBackgroundColor", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    stopIndicatorColor.ifPresent(v -> p.put("stopIndicatorColor", byId.get(v.getId())));
    if (stopIndicatorRadius.isPresent()) { p.put("stopIndicatorRadius", stopIndicatorRadius.getAsDouble()); }
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    if (strokeAlign.isPresent()) { p.put("strokeAlign", strokeAlign.getAsDouble()); }
    strokeCap.ifPresent(v -> p.put("strokeCap", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    if (trackGap.isPresent()) { p.put("trackGap", trackGap.getAsDouble()); }
    circularTrackPadding.ifPresent(v -> p.put("circularTrackPadding", byId.get(v.getId())));
    year2023.ifPresent(v -> p.put("year2023", v));
    controller.ifPresent(v -> p.put("controller", byId.get(v.getId())));
    record(id, "progressIndicatorThemeDataProgressIndicatorThemeData", p);
    return id;
  }
  @Override
  public int progressIndicatorThemeDataLerp(ProgressIndicatorThemeData a, ProgressIndicatorThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "progressIndicatorThemeDataLerp", p);
    return id;
  }

  @Override
  public int radioThemeDataRadioThemeData(Optional<Color> fillColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Color> backgroundColor, Optional<BorderSide> side, OptionalDouble innerRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (innerRadius.isPresent()) { p.put("innerRadius", innerRadius.getAsDouble()); }
    record(id, "radioThemeDataRadioThemeData", p);
    return id;
  }
  @Override
  public int radioThemeDataLerp(RadioThemeData a, RadioThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "radioThemeDataLerp", p);
    return id;
  }

  @Override
  public int searchBarThemeDataSearchBarThemeData(OptionalDouble elevation, Optional<Color> backgroundColor, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> overlayColor, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<EdgeInsetsGeometry> padding, Optional<TextStyle> textStyle, Optional<TextStyle> hintStyle, Optional<BoxConstraints> constraints, Optional<TextCapitalization> textCapitalization) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    hintStyle.ifPresent(v -> p.put("hintStyle", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    record(id, "searchBarThemeDataSearchBarThemeData", p);
    return id;
  }
  @Override
  public int searchBarThemeDataLerp(SearchBarThemeData a, SearchBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "searchBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int searchViewThemeDataSearchViewThemeData(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> surfaceTintColor, Optional<BoxConstraints> constraints, Optional<EdgeInsetsGeometry> padding, Optional<EdgeInsetsGeometry> barPadding, Optional<Boolean> shrinkWrap, Optional<BorderSide> side, Optional<OutlinedBorder> shape, OptionalDouble headerHeight, Optional<TextStyle> headerTextStyle, Optional<TextStyle> headerHintStyle, Optional<Color> dividerColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    barPadding.ifPresent(v -> p.put("barPadding", byId.get(v.getId())));
    shrinkWrap.ifPresent(v -> p.put("shrinkWrap", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    if (headerHeight.isPresent()) { p.put("headerHeight", headerHeight.getAsDouble()); }
    headerTextStyle.ifPresent(v -> p.put("headerTextStyle", byId.get(v.getId())));
    headerHintStyle.ifPresent(v -> p.put("headerHintStyle", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    record(id, "searchViewThemeDataSearchViewThemeData", p);
    return id;
  }
  @Override
  public int searchViewThemeDataLerp(SearchViewThemeData a, SearchViewThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "searchViewThemeDataLerp", p);
    return id;
  }

  @Override
  public int segmentedButtonThemeDataSegmentedButtonThemeData(Optional<Widget> selectedIcon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    record(id, "segmentedButtonThemeDataSegmentedButtonThemeData", p);
    return id;
  }
  @Override
  public int segmentedButtonThemeDataLerp(SegmentedButtonThemeData a, SegmentedButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "segmentedButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int sliderThemeDataSliderThemeData(OptionalDouble trackHeight, Optional<Color> activeTrackColor, Optional<Color> inactiveTrackColor, Optional<Color> secondaryActiveTrackColor, Optional<Color> disabledActiveTrackColor, Optional<Color> disabledInactiveTrackColor, Optional<Color> disabledSecondaryActiveTrackColor, Optional<Color> activeTickMarkColor, Optional<Color> inactiveTickMarkColor, Optional<Color> disabledActiveTickMarkColor, Optional<Color> disabledInactiveTickMarkColor, Optional<Color> thumbColor, Optional<Color> overlappingShapeStrokeColor, Optional<Color> disabledThumbColor, Optional<Color> overlayColor, Optional<Color> valueIndicatorColor, Optional<Color> valueIndicatorStrokeColor, Optional<SliderComponentShape> overlayShape, Optional<SliderComponentShape> thumbShape, Optional<SliderComponentShape> valueIndicatorShape, Optional<ShowValueIndicator> showValueIndicator, Optional<TextStyle> valueIndicatorTextStyle, OptionalDouble minThumbSeparation, Optional<SliderInteraction> allowedInteraction, Optional<EdgeInsetsGeometry> padding, OptionalDouble trackGap, Optional<Boolean> year2023) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (trackHeight.isPresent()) { p.put("trackHeight", trackHeight.getAsDouble()); }
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    secondaryActiveTrackColor.ifPresent(v -> p.put("secondaryActiveTrackColor", byId.get(v.getId())));
    disabledActiveTrackColor.ifPresent(v -> p.put("disabledActiveTrackColor", byId.get(v.getId())));
    disabledInactiveTrackColor.ifPresent(v -> p.put("disabledInactiveTrackColor", byId.get(v.getId())));
    disabledSecondaryActiveTrackColor.ifPresent(v -> p.put("disabledSecondaryActiveTrackColor", byId.get(v.getId())));
    activeTickMarkColor.ifPresent(v -> p.put("activeTickMarkColor", byId.get(v.getId())));
    inactiveTickMarkColor.ifPresent(v -> p.put("inactiveTickMarkColor", byId.get(v.getId())));
    disabledActiveTickMarkColor.ifPresent(v -> p.put("disabledActiveTickMarkColor", byId.get(v.getId())));
    disabledInactiveTickMarkColor.ifPresent(v -> p.put("disabledInactiveTickMarkColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    overlappingShapeStrokeColor.ifPresent(v -> p.put("overlappingShapeStrokeColor", byId.get(v.getId())));
    disabledThumbColor.ifPresent(v -> p.put("disabledThumbColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    valueIndicatorColor.ifPresent(v -> p.put("valueIndicatorColor", byId.get(v.getId())));
    valueIndicatorStrokeColor.ifPresent(v -> p.put("valueIndicatorStrokeColor", byId.get(v.getId())));
    overlayShape.ifPresent(v -> p.put("overlayShape", byId.get(v.getId())));
    thumbShape.ifPresent(v -> p.put("thumbShape", byId.get(v.getId())));
    valueIndicatorShape.ifPresent(v -> p.put("valueIndicatorShape", byId.get(v.getId())));
    showValueIndicator.ifPresent(v -> p.put("showValueIndicator", v.ordinal()));
    valueIndicatorTextStyle.ifPresent(v -> p.put("valueIndicatorTextStyle", byId.get(v.getId())));
    if (minThumbSeparation.isPresent()) { p.put("minThumbSeparation", minThumbSeparation.getAsDouble()); }
    allowedInteraction.ifPresent(v -> p.put("allowedInteraction", v.ordinal()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (trackGap.isPresent()) { p.put("trackGap", trackGap.getAsDouble()); }
    year2023.ifPresent(v -> p.put("year2023", v));
    record(id, "sliderThemeDataSliderThemeData", p);
    return id;
  }
  @Override
  public int sliderThemeDataFromPrimaryColors(Color primaryColor, Color primaryColorDark, Color primaryColorLight, TextStyle valueIndicatorTextStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("primaryColor", byId.get(primaryColor.getId()));
    p.put("primaryColorDark", byId.get(primaryColorDark.getId()));
    p.put("primaryColorLight", byId.get(primaryColorLight.getId()));
    p.put("valueIndicatorTextStyle", byId.get(valueIndicatorTextStyle.getId()));
    record(id, "sliderThemeDataFromPrimaryColors", p);
    return id;
  }
  @Override
  public int sliderThemeDataLerp(SliderThemeData a, SliderThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "sliderThemeDataLerp", p);
    return id;
  }

  @Override
  public int snackBarThemeDataSnackBarThemeData(Optional<Color> backgroundColor, Optional<Color> actionTextColor, Optional<Color> disabledActionTextColor, Optional<TextStyle> contentTextStyle, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<SnackBarBehavior> behavior, OptionalDouble width, Optional<EdgeInsets> insetPadding, Optional<Boolean> showCloseIcon, Optional<Color> closeIconColor, OptionalDouble actionOverflowThreshold, Optional<Color> actionBackgroundColor, Optional<Color> disabledActionBackgroundColor, Optional<DismissDirection> dismissDirection) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    actionTextColor.ifPresent(v -> p.put("actionTextColor", byId.get(v.getId())));
    disabledActionTextColor.ifPresent(v -> p.put("disabledActionTextColor", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    behavior.ifPresent(v -> p.put("behavior", v.ordinal()));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    showCloseIcon.ifPresent(v -> p.put("showCloseIcon", v));
    closeIconColor.ifPresent(v -> p.put("closeIconColor", byId.get(v.getId())));
    if (actionOverflowThreshold.isPresent()) { p.put("actionOverflowThreshold", actionOverflowThreshold.getAsDouble()); }
    actionBackgroundColor.ifPresent(v -> p.put("actionBackgroundColor", byId.get(v.getId())));
    disabledActionBackgroundColor.ifPresent(v -> p.put("disabledActionBackgroundColor", byId.get(v.getId())));
    dismissDirection.ifPresent(v -> p.put("dismissDirection", v.ordinal()));
    record(id, "snackBarThemeDataSnackBarThemeData", p);
    return id;
  }
  @Override
  public int snackBarThemeDataLerp(SnackBarThemeData a, SnackBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "snackBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int switchThemeDataSwitchThemeData(Optional<Color> thumbColor, Optional<Color> trackColor, Optional<Color> trackOutlineColor, OptionalDouble trackOutlineWidth, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<Icon> thumbIcon, Optional<EdgeInsetsGeometry> padding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    if (trackOutlineWidth.isPresent()) { p.put("trackOutlineWidth", trackOutlineWidth.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    record(id, "switchThemeDataSwitchThemeData", p);
    return id;
  }
  @Override
  public int switchThemeDataLerp(SwitchThemeData a, SwitchThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "switchThemeDataLerp", p);
    return id;
  }

  @Override
  public int tabBarThemeDataTabBarThemeData(Optional<Decoration> indicator, Optional<Color> indicatorColor, Optional<TabBarIndicatorSize> indicatorSize, Optional<Color> dividerColor, OptionalDouble dividerHeight, Optional<Color> labelColor, Optional<EdgeInsetsGeometry> labelPadding, Optional<TextStyle> labelStyle, Optional<Color> unselectedLabelColor, Optional<TextStyle> unselectedLabelStyle, Optional<Color> overlayColor, Optional<TabAlignment> tabAlignment, Optional<TabIndicatorAnimation> indicatorAnimation, Optional<BorderRadius> splashBorderRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    indicator.ifPresent(v -> p.put("indicator", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorSize.ifPresent(v -> p.put("indicatorSize", v.ordinal()));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (dividerHeight.isPresent()) { p.put("dividerHeight", dividerHeight.getAsDouble()); }
    labelColor.ifPresent(v -> p.put("labelColor", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    unselectedLabelColor.ifPresent(v -> p.put("unselectedLabelColor", byId.get(v.getId())));
    unselectedLabelStyle.ifPresent(v -> p.put("unselectedLabelStyle", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    tabAlignment.ifPresent(v -> p.put("tabAlignment", v.ordinal()));
    indicatorAnimation.ifPresent(v -> p.put("indicatorAnimation", v.ordinal()));
    splashBorderRadius.ifPresent(v -> p.put("splashBorderRadius", byId.get(v.getId())));
    record(id, "tabBarThemeDataTabBarThemeData", p);
    return id;
  }
  @Override
  public int tabBarThemeDataLerp(TabBarThemeData a, TabBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "tabBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int textButtonThemeDataTextButtonThemeData() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "textButtonThemeDataTextButtonThemeData", p);
    return id;
  }
  @Override
  public int textButtonThemeDataLerp(TextButtonThemeData a, TextButtonThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "textButtonThemeDataLerp", p);
    return id;
  }

  @Override
  public int textSelectionThemeDataTextSelectionThemeData(Optional<Color> cursorColor, Optional<Color> selectionColor, Optional<Color> selectionHandleColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    selectionHandleColor.ifPresent(v -> p.put("selectionHandleColor", byId.get(v.getId())));
    record(id, "textSelectionThemeDataTextSelectionThemeData", p);
    return id;
  }
  @Override
  public int textSelectionThemeDataLerp(TextSelectionThemeData a, TextSelectionThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "textSelectionThemeDataLerp", p);
    return id;
  }

  @Override
  public int timePickerThemeDataTimePickerThemeData(Optional<Color> backgroundColor, Optional<BorderSide> dayPeriodBorderSide, Optional<Color> dayPeriodColor, Optional<OutlinedBorder> dayPeriodShape, Optional<Color> dayPeriodTextColor, Optional<TextStyle> dayPeriodTextStyle, Optional<Color> dialBackgroundColor, Optional<Color> dialHandColor, Optional<Color> dialTextColor, Optional<TextStyle> dialTextStyle, OptionalDouble elevation, Optional<Color> entryModeIconColor, Optional<TextStyle> helpTextStyle, Optional<Color> hourMinuteColor, Optional<ShapeBorder> hourMinuteShape, Optional<Color> hourMinuteTextColor, Optional<TextStyle> hourMinuteTextStyle, Optional<NativeObj> inputDecorationTheme, Optional<EdgeInsetsGeometry> padding, Optional<ShapeBorder> shape, Optional<Color> timeSelectorSeparatorColor, Optional<TextStyle> timeSelectorSeparatorTextStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    dayPeriodBorderSide.ifPresent(v -> p.put("dayPeriodBorderSide", byId.get(v.getId())));
    dayPeriodColor.ifPresent(v -> p.put("dayPeriodColor", byId.get(v.getId())));
    dayPeriodShape.ifPresent(v -> p.put("dayPeriodShape", byId.get(v.getId())));
    dayPeriodTextColor.ifPresent(v -> p.put("dayPeriodTextColor", byId.get(v.getId())));
    dayPeriodTextStyle.ifPresent(v -> p.put("dayPeriodTextStyle", byId.get(v.getId())));
    dialBackgroundColor.ifPresent(v -> p.put("dialBackgroundColor", byId.get(v.getId())));
    dialHandColor.ifPresent(v -> p.put("dialHandColor", byId.get(v.getId())));
    dialTextColor.ifPresent(v -> p.put("dialTextColor", byId.get(v.getId())));
    dialTextStyle.ifPresent(v -> p.put("dialTextStyle", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    entryModeIconColor.ifPresent(v -> p.put("entryModeIconColor", byId.get(v.getId())));
    helpTextStyle.ifPresent(v -> p.put("helpTextStyle", byId.get(v.getId())));
    hourMinuteColor.ifPresent(v -> p.put("hourMinuteColor", byId.get(v.getId())));
    hourMinuteShape.ifPresent(v -> p.put("hourMinuteShape", byId.get(v.getId())));
    hourMinuteTextColor.ifPresent(v -> p.put("hourMinuteTextColor", byId.get(v.getId())));
    hourMinuteTextStyle.ifPresent(v -> p.put("hourMinuteTextStyle", byId.get(v.getId())));
    inputDecorationTheme.ifPresent(v -> p.put("inputDecorationTheme", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    timeSelectorSeparatorColor.ifPresent(v -> p.put("timeSelectorSeparatorColor", byId.get(v.getId())));
    timeSelectorSeparatorTextStyle.ifPresent(v -> p.put("timeSelectorSeparatorTextStyle", byId.get(v.getId())));
    record(id, "timePickerThemeDataTimePickerThemeData", p);
    return id;
  }
  @Override
  public int timePickerThemeDataLerp(TimePickerThemeData a, TimePickerThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "timePickerThemeDataLerp", p);
    return id;
  }

  @Override
  public int toggleButtonsThemeDataToggleButtonsThemeData(Optional<TextStyle> textStyle, Optional<BoxConstraints> constraints, Optional<Color> color, Optional<Color> selectedColor, Optional<Color> disabledColor, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> highlightColor, Optional<Color> hoverColor, Optional<Color> splashColor, Optional<Color> borderColor, Optional<Color> selectedBorderColor, Optional<Color> disabledBorderColor, Optional<BorderRadius> borderRadius, OptionalDouble borderWidth) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    borderColor.ifPresent(v -> p.put("borderColor", byId.get(v.getId())));
    selectedBorderColor.ifPresent(v -> p.put("selectedBorderColor", byId.get(v.getId())));
    disabledBorderColor.ifPresent(v -> p.put("disabledBorderColor", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    if (borderWidth.isPresent()) { p.put("borderWidth", borderWidth.getAsDouble()); }
    record(id, "toggleButtonsThemeDataToggleButtonsThemeData", p);
    return id;
  }
  @Override
  public int toggleButtonsThemeDataLerp(ToggleButtonsThemeData a, ToggleButtonsThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "toggleButtonsThemeDataLerp", p);
    return id;
  }

  @Override
  public int tooltipThemeDataTooltipThemeData(OptionalDouble height, Optional<BoxConstraints> constraints, Optional<EdgeInsetsGeometry> padding, Optional<EdgeInsetsGeometry> margin, OptionalDouble verticalOffset, Optional<Boolean> preferBelow, Optional<Boolean> excludeFromSemantics, Optional<Decoration> decoration, Optional<TextStyle> textStyle, Optional<TextAlign> textAlign, Optional<Duration> waitDuration, Optional<Duration> showDuration, Optional<Duration> exitDuration, Optional<TooltipTriggerMode> triggerMode, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    if (verticalOffset.isPresent()) { p.put("verticalOffset", verticalOffset.getAsDouble()); }
    preferBelow.ifPresent(v -> p.put("preferBelow", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    waitDuration.ifPresent(v -> p.put("waitDuration", byId.get(v.getId())));
    showDuration.ifPresent(v -> p.put("showDuration", byId.get(v.getId())));
    exitDuration.ifPresent(v -> p.put("exitDuration", byId.get(v.getId())));
    triggerMode.ifPresent(v -> p.put("triggerMode", v.ordinal()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "tooltipThemeDataTooltipThemeData", p);
    return id;
  }
  @Override
  public int tooltipThemeDataLerp(TooltipThemeData a, TooltipThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "tooltipThemeDataLerp", p);
    return id;
  }

  @Override
  public int appBarThemeDataAppBarThemeData(Optional<Color> backgroundColor, Optional<Color> foregroundColor, Optional<Color> color, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> centerTitle, OptionalDouble titleSpacing, OptionalDouble leadingWidth, OptionalDouble toolbarHeight, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<EdgeInsetsGeometry> actionsPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    if (toolbarHeight.isPresent()) { p.put("toolbarHeight", toolbarHeight.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    record(id, "appBarThemeDataAppBarThemeData", p);
    return id;
  }
  @Override
  public int appBarThemeDataLerp(AppBarThemeData a, AppBarThemeData b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "appBarThemeDataLerp", p);
    return id;
  }

  @Override
  public int cupertinoTextThemeDataCupertinoTextThemeData(Optional<Color> primaryColor, Optional<TextStyle> textStyle, Optional<TextStyle> actionTextStyle, Optional<TextStyle> actionSmallTextStyle, Optional<TextStyle> tabLabelTextStyle, Optional<TextStyle> navTitleTextStyle, Optional<TextStyle> navLargeTitleTextStyle, Optional<TextStyle> navActionTextStyle, Optional<TextStyle> pickerTextStyle, Optional<TextStyle> dateTimePickerTextStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    primaryColor.ifPresent(v -> p.put("primaryColor", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    actionTextStyle.ifPresent(v -> p.put("actionTextStyle", byId.get(v.getId())));
    actionSmallTextStyle.ifPresent(v -> p.put("actionSmallTextStyle", byId.get(v.getId())));
    tabLabelTextStyle.ifPresent(v -> p.put("tabLabelTextStyle", byId.get(v.getId())));
    navTitleTextStyle.ifPresent(v -> p.put("navTitleTextStyle", byId.get(v.getId())));
    navLargeTitleTextStyle.ifPresent(v -> p.put("navLargeTitleTextStyle", byId.get(v.getId())));
    navActionTextStyle.ifPresent(v -> p.put("navActionTextStyle", byId.get(v.getId())));
    pickerTextStyle.ifPresent(v -> p.put("pickerTextStyle", byId.get(v.getId())));
    dateTimePickerTextStyle.ifPresent(v -> p.put("dateTimePickerTextStyle", byId.get(v.getId())));
    record(id, "cupertinoTextThemeDataCupertinoTextThemeData", p);
    return id;
  }

  @Override
  public int materialAccentColorMaterialAccentColor(int primary, Map<Integer, Color> swatch) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("primary", primary);
    p.put("swatch", swatch.entrySet().stream().collect(java.util.stream.Collectors.toMap(en -> String.valueOf(en.getKey()), en -> byId.get(en.getValue().getId()))));
    record(id, "materialAccentColorMaterialAccentColor", p);
    return id;
  }

  @Override
  public int materialMaterial(Optional<MaterialType> type, OptionalDouble elevation, Optional<Color> color, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<TextStyle> textStyle, Optional<BorderRadiusGeometry> borderRadius, Optional<ShapeBorder> shape, Optional<Boolean> borderOnForeground, Optional<Clip> clipBehavior, Optional<Duration> animationDuration, Optional<Widget> child, Optional<Boolean> animateColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    type.ifPresent(v -> p.put("type", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    borderOnForeground.ifPresent(v -> p.put("borderOnForeground", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    animateColor.ifPresent(v -> p.put("animateColor", v));
    record(id, "materialMaterial", p);
    return id;
  }

  @Override
  public int iconButtonIconButton(OptionalDouble iconSize, Optional<VisualDensity> visualDensity, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, OptionalDouble splashRadius, Optional<Color> color, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<Color> disabledColor, Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onLongPress, Optional<Boolean> autofocus, Optional<String> tooltip, Optional<Boolean> enableFeedback, Optional<BoxConstraints> constraints, Optional<Boolean> isSelected, Optional<Widget> selectedIcon, Widget icon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    isSelected.ifPresent(v -> p.put("isSelected", v));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("icon", byId.get(icon.getId()));
    record(id, "iconButtonIconButton", p);
    return id;
  }
  @Override
  public int iconButtonFilled(OptionalDouble iconSize, Optional<VisualDensity> visualDensity, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, OptionalDouble splashRadius, Optional<Color> color, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<Color> disabledColor, Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onLongPress, Optional<Boolean> autofocus, Optional<String> tooltip, Optional<Boolean> enableFeedback, Optional<BoxConstraints> constraints, Optional<Boolean> isSelected, Optional<Widget> selectedIcon, Widget icon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    isSelected.ifPresent(v -> p.put("isSelected", v));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("icon", byId.get(icon.getId()));
    record(id, "iconButtonFilled", p);
    return id;
  }
  @Override
  public int iconButtonFilledTonal(OptionalDouble iconSize, Optional<VisualDensity> visualDensity, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, OptionalDouble splashRadius, Optional<Color> color, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<Color> disabledColor, Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onLongPress, Optional<Boolean> autofocus, Optional<String> tooltip, Optional<Boolean> enableFeedback, Optional<BoxConstraints> constraints, Optional<Boolean> isSelected, Optional<Widget> selectedIcon, Widget icon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    isSelected.ifPresent(v -> p.put("isSelected", v));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("icon", byId.get(icon.getId()));
    record(id, "iconButtonFilledTonal", p);
    return id;
  }
  @Override
  public int iconButtonOutlined(OptionalDouble iconSize, Optional<VisualDensity> visualDensity, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, OptionalDouble splashRadius, Optional<Color> color, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<Color> disabledColor, Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onHover, Optional<Runnable> onLongPress, Optional<Boolean> autofocus, Optional<String> tooltip, Optional<Boolean> enableFeedback, Optional<BoxConstraints> constraints, Optional<Boolean> isSelected, Optional<Widget> selectedIcon, Widget icon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    isSelected.ifPresent(v -> p.put("isSelected", v));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("icon", byId.get(icon.getId()));
    record(id, "iconButtonOutlined", p);
    return id;
  }

  @Override
  public int appBarAppBar(Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Widget> title, Optional<List<Widget>> actions, Optional<Boolean> automaticallyImplyActions, Optional<Widget> flexibleSpace, Optional<PreferredSizeWidget> bottom, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<Color> backgroundColor, Optional<Color> foregroundColor, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> primary, Optional<Boolean> centerTitle, Optional<Boolean> excludeHeaderSemantics, OptionalDouble titleSpacing, OptionalDouble toolbarOpacity, OptionalDouble bottomOpacity, OptionalDouble toolbarHeight, OptionalDouble leadingWidth, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<Boolean> forceMaterialTransparency, Optional<Boolean> useDefaultSemanticsOrder, Optional<Clip> clipBehavior, Optional<EdgeInsetsGeometry> actionsPadding, Optional<Boolean> animateColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    automaticallyImplyActions.ifPresent(v -> p.put("automaticallyImplyActions", v));
    flexibleSpace.ifPresent(v -> p.put("flexibleSpace", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    primary.ifPresent(v -> p.put("primary", v));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    excludeHeaderSemantics.ifPresent(v -> p.put("excludeHeaderSemantics", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (toolbarOpacity.isPresent()) { p.put("toolbarOpacity", toolbarOpacity.getAsDouble()); }
    if (bottomOpacity.isPresent()) { p.put("bottomOpacity", bottomOpacity.getAsDouble()); }
    if (toolbarHeight.isPresent()) { p.put("toolbarHeight", toolbarHeight.getAsDouble()); }
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    forceMaterialTransparency.ifPresent(v -> p.put("forceMaterialTransparency", v));
    useDefaultSemanticsOrder.ifPresent(v -> p.put("useDefaultSemanticsOrder", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    animateColor.ifPresent(v -> p.put("animateColor", v));
    record(id, "appBarAppBar", p);
    return id;
  }

  @Override
  public int scaffoldScaffold(Optional<PreferredSizeWidget> appBar, Optional<Widget> body, Optional<Widget> floatingActionButton, Optional<List<Widget>> persistentFooterButtons, Optional<AlignmentDirectional> persistentFooterAlignment, Optional<BoxDecoration> persistentFooterDecoration, Optional<Widget> drawer, Optional<Consumer<Boolean>> onDrawerChanged, Optional<Widget> endDrawer, Optional<Consumer<Boolean>> onEndDrawerChanged, Optional<Widget> bottomNavigationBar, Optional<Widget> bottomSheet, Optional<Color> backgroundColor, Optional<Boolean> resizeToAvoidBottomInset, Optional<Boolean> primary, Optional<DragStartBehavior> drawerDragStartBehavior, Optional<Boolean> extendBody, Optional<Boolean> drawerBarrierDismissible, Optional<Boolean> extendBodyBehindAppBar, Optional<Color> drawerScrimColor, Optional<BiFunction<BuildContext, Animation, Widget>> bottomSheetScrimBuilder, OptionalDouble drawerEdgeDragWidth, Optional<Boolean> drawerEnableOpenDragGesture, Optional<Boolean> endDrawerEnableOpenDragGesture, Optional<String> restorationId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    appBar.ifPresent(v -> p.put("appBar", byId.get(v.getId())));
    body.ifPresent(v -> p.put("body", byId.get(v.getId())));
    floatingActionButton.ifPresent(v -> p.put("floatingActionButton", byId.get(v.getId())));
    persistentFooterButtons.ifPresent(v -> p.put("persistentFooterButtons", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    persistentFooterAlignment.ifPresent(v -> p.put("persistentFooterAlignment", byId.get(v.getId())));
    persistentFooterDecoration.ifPresent(v -> p.put("persistentFooterDecoration", byId.get(v.getId())));
    drawer.ifPresent(v -> p.put("drawer", byId.get(v.getId())));
    if (onDrawerChanged.isPresent()) { int __cb_onDrawerChanged = nextCallbackId++; p.put("onDrawerChanged", __cb_onDrawerChanged); java.util.function.Consumer<Boolean> __h_onDrawerChanged = onDrawerChanged.get(); callbacks.put(__cb_onDrawerChanged, (java.util.function.Consumer<Object>)(v -> __h_onDrawerChanged.accept((Boolean) v))); }
    endDrawer.ifPresent(v -> p.put("endDrawer", byId.get(v.getId())));
    if (onEndDrawerChanged.isPresent()) { int __cb_onEndDrawerChanged = nextCallbackId++; p.put("onEndDrawerChanged", __cb_onEndDrawerChanged); java.util.function.Consumer<Boolean> __h_onEndDrawerChanged = onEndDrawerChanged.get(); callbacks.put(__cb_onEndDrawerChanged, (java.util.function.Consumer<Object>)(v -> __h_onEndDrawerChanged.accept((Boolean) v))); }
    bottomNavigationBar.ifPresent(v -> p.put("bottomNavigationBar", byId.get(v.getId())));
    bottomSheet.ifPresent(v -> p.put("bottomSheet", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    resizeToAvoidBottomInset.ifPresent(v -> p.put("resizeToAvoidBottomInset", v));
    primary.ifPresent(v -> p.put("primary", v));
    drawerDragStartBehavior.ifPresent(v -> p.put("drawerDragStartBehavior", v.ordinal()));
    extendBody.ifPresent(v -> p.put("extendBody", v));
    drawerBarrierDismissible.ifPresent(v -> p.put("drawerBarrierDismissible", v));
    extendBodyBehindAppBar.ifPresent(v -> p.put("extendBodyBehindAppBar", v));
    drawerScrimColor.ifPresent(v -> p.put("drawerScrimColor", byId.get(v.getId())));
    if (bottomSheetScrimBuilder != null) { p.put("bottomSheetScrimBuilder", nextCallbackId++); }
    if (drawerEdgeDragWidth.isPresent()) { p.put("drawerEdgeDragWidth", drawerEdgeDragWidth.getAsDouble()); }
    drawerEnableOpenDragGesture.ifPresent(v -> p.put("drawerEnableOpenDragGesture", v));
    endDrawerEnableOpenDragGesture.ifPresent(v -> p.put("endDrawerEnableOpenDragGesture", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    record(id, "scaffoldScaffold", p);
    return id;
  }
  @Override
  public int scaffoldGeometryOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "scaffoldGeometryOf", p);
    return id;
  }
  @Override
  public int scaffoldHasDrawer(BuildContext context, Optional<Boolean> registerForUpdates) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    registerForUpdates.ifPresent(v -> p.put("registerForUpdates", v));
    record(id, "scaffoldHasDrawer", p);
    return id;
  }

  @Override
  public int materialAppMaterialApp(Optional<Widget> home, Optional<String> initialRoute, Optional<BiFunction<BuildContext, Widget, Widget>> builder, Optional<String> title, Optional<Function<BuildContext, String>> onGenerateTitle, Optional<Color> color, Optional<ThemeData> theme, Optional<ThemeData> darkTheme, Optional<ThemeData> highContrastTheme, Optional<ThemeData> highContrastDarkTheme, Optional<ThemeMode> themeMode, Optional<Duration> themeAnimationDuration, Optional<Curve> themeAnimationCurve, Optional<Boolean> debugShowMaterialGrid, Optional<Boolean> showPerformanceOverlay, Optional<Boolean> checkerboardRasterCacheImages, Optional<Boolean> checkerboardOffscreenLayers, Optional<Boolean> showSemanticsDebugger, Optional<Boolean> debugShowCheckedModeBanner, Optional<String> restorationScopeId, Optional<Boolean> useInheritedMediaQuery) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    home.ifPresent(v -> p.put("home", byId.get(v.getId())));
    initialRoute.ifPresent(v -> p.put("initialRoute", v));
    if (builder != null) { p.put("builder", nextCallbackId++); }
    title.ifPresent(v -> p.put("title", v));
    if (onGenerateTitle != null) { p.put("onGenerateTitle", nextCallbackId++); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    theme.ifPresent(v -> p.put("theme", byId.get(v.getId())));
    darkTheme.ifPresent(v -> p.put("darkTheme", byId.get(v.getId())));
    highContrastTheme.ifPresent(v -> p.put("highContrastTheme", byId.get(v.getId())));
    highContrastDarkTheme.ifPresent(v -> p.put("highContrastDarkTheme", byId.get(v.getId())));
    themeMode.ifPresent(v -> p.put("themeMode", v.ordinal()));
    themeAnimationDuration.ifPresent(v -> p.put("themeAnimationDuration", byId.get(v.getId())));
    themeAnimationCurve.ifPresent(v -> p.put("themeAnimationCurve", byId.get(v.getId())));
    debugShowMaterialGrid.ifPresent(v -> p.put("debugShowMaterialGrid", v));
    showPerformanceOverlay.ifPresent(v -> p.put("showPerformanceOverlay", v));
    checkerboardRasterCacheImages.ifPresent(v -> p.put("checkerboardRasterCacheImages", v));
    checkerboardOffscreenLayers.ifPresent(v -> p.put("checkerboardOffscreenLayers", v));
    showSemanticsDebugger.ifPresent(v -> p.put("showSemanticsDebugger", v));
    debugShowCheckedModeBanner.ifPresent(v -> p.put("debugShowCheckedModeBanner", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    useInheritedMediaQuery.ifPresent(v -> p.put("useInheritedMediaQuery", v));
    record(id, "materialAppMaterialApp", p);
    return id;
  }
  @Override
  public int materialAppRouter(Optional<BiFunction<BuildContext, Widget, Widget>> builder, Optional<String> title, Optional<Function<BuildContext, String>> onGenerateTitle, Optional<Color> color, Optional<ThemeData> theme, Optional<ThemeData> darkTheme, Optional<ThemeData> highContrastTheme, Optional<ThemeData> highContrastDarkTheme, Optional<ThemeMode> themeMode, Optional<Duration> themeAnimationDuration, Optional<Curve> themeAnimationCurve, Optional<Boolean> debugShowMaterialGrid, Optional<Boolean> showPerformanceOverlay, Optional<Boolean> checkerboardRasterCacheImages, Optional<Boolean> checkerboardOffscreenLayers, Optional<Boolean> showSemanticsDebugger, Optional<Boolean> debugShowCheckedModeBanner, Optional<String> restorationScopeId, Optional<Boolean> useInheritedMediaQuery) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (builder != null) { p.put("builder", nextCallbackId++); }
    title.ifPresent(v -> p.put("title", v));
    if (onGenerateTitle != null) { p.put("onGenerateTitle", nextCallbackId++); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    theme.ifPresent(v -> p.put("theme", byId.get(v.getId())));
    darkTheme.ifPresent(v -> p.put("darkTheme", byId.get(v.getId())));
    highContrastTheme.ifPresent(v -> p.put("highContrastTheme", byId.get(v.getId())));
    highContrastDarkTheme.ifPresent(v -> p.put("highContrastDarkTheme", byId.get(v.getId())));
    themeMode.ifPresent(v -> p.put("themeMode", v.ordinal()));
    themeAnimationDuration.ifPresent(v -> p.put("themeAnimationDuration", byId.get(v.getId())));
    themeAnimationCurve.ifPresent(v -> p.put("themeAnimationCurve", byId.get(v.getId())));
    debugShowMaterialGrid.ifPresent(v -> p.put("debugShowMaterialGrid", v));
    showPerformanceOverlay.ifPresent(v -> p.put("showPerformanceOverlay", v));
    checkerboardRasterCacheImages.ifPresent(v -> p.put("checkerboardRasterCacheImages", v));
    checkerboardOffscreenLayers.ifPresent(v -> p.put("checkerboardOffscreenLayers", v));
    showSemanticsDebugger.ifPresent(v -> p.put("showSemanticsDebugger", v));
    debugShowCheckedModeBanner.ifPresent(v -> p.put("debugShowCheckedModeBanner", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    useInheritedMediaQuery.ifPresent(v -> p.put("useInheritedMediaQuery", v));
    record(id, "materialAppRouter", p);
    return id;
  }

  @Override
  public int floatingActionButtonFloatingActionButton(Optional<Widget> child, Optional<String> tooltip, Optional<Color> foregroundColor, Optional<Color> backgroundColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> splashColor, Optional<NativeObj> heroTag, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<Runnable> onPressed, Optional<Boolean> mini, Optional<ShapeBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Boolean> isExtended, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    heroTag.ifPresent(v -> p.put("heroTag", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    mini.ifPresent(v -> p.put("mini", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    isExtended.ifPresent(v -> p.put("isExtended", v));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "floatingActionButtonFloatingActionButton", p);
    return id;
  }
  @Override
  public int floatingActionButtonSmall(Optional<Widget> child, Optional<String> tooltip, Optional<Color> foregroundColor, Optional<Color> backgroundColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> splashColor, Optional<NativeObj> heroTag, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<Runnable> onPressed, Optional<ShapeBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    heroTag.ifPresent(v -> p.put("heroTag", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "floatingActionButtonSmall", p);
    return id;
  }
  @Override
  public int floatingActionButtonLarge(Optional<Widget> child, Optional<String> tooltip, Optional<Color> foregroundColor, Optional<Color> backgroundColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> splashColor, Optional<NativeObj> heroTag, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<Runnable> onPressed, Optional<ShapeBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    heroTag.ifPresent(v -> p.put("heroTag", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "floatingActionButtonLarge", p);
    return id;
  }
  @Override
  public int floatingActionButtonExtended(Optional<String> tooltip, Optional<Color> foregroundColor, Optional<Color> backgroundColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<NativeObj> heroTag, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, Optional<Color> splashColor, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<Runnable> onPressed, Optional<ShapeBorder> shape, Optional<Boolean> isExtended, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, OptionalDouble extendedIconLabelSpacing, Optional<EdgeInsetsGeometry> extendedPadding, Optional<TextStyle> extendedTextStyle, Optional<Widget> icon, Widget label, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    tooltip.ifPresent(v -> p.put("tooltip", v));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    heroTag.ifPresent(v -> p.put("heroTag", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    isExtended.ifPresent(v -> p.put("isExtended", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (extendedIconLabelSpacing.isPresent()) { p.put("extendedIconLabelSpacing", extendedIconLabelSpacing.getAsDouble()); }
    extendedPadding.ifPresent(v -> p.put("extendedPadding", byId.get(v.getId())));
    extendedTextStyle.ifPresent(v -> p.put("extendedTextStyle", byId.get(v.getId())));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "floatingActionButtonExtended", p);
    return id;
  }

  @Override
  public int themeTheme(ThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "themeTheme", p);
    return id;
  }
  @Override
  public int themeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "themeOf", p);
    return id;
  }
  @Override
  public int themeBrightnessOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "themeBrightnessOf", p);
    return id;
  }
  @Override
  public int themeMaybeBrightnessOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "themeMaybeBrightnessOf", p);
    return id;
  }

  @Override
  public int elevatedButtonElevatedButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "elevatedButtonElevatedButton", p);
    return id;
  }
  @Override
  public int elevatedButtonIcon(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> icon, Widget label, Optional<IconAlignment> iconAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    iconAlignment.ifPresent(v -> p.put("iconAlignment", v.ordinal()));
    record(id, "elevatedButtonIcon", p);
    return id;
  }

  @Override
  public int outlinedButtonOutlinedButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "outlinedButtonOutlinedButton", p);
    return id;
  }
  @Override
  public int outlinedButtonIcon(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> icon, Widget label, Optional<IconAlignment> iconAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    iconAlignment.ifPresent(v -> p.put("iconAlignment", v.ordinal()));
    record(id, "outlinedButtonIcon", p);
    return id;
  }

  @Override
  public int textButtonTextButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Boolean> isSemanticButton, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    isSemanticButton.ifPresent(v -> p.put("isSemanticButton", v));
    p.put("child", byId.get(child.getId()));
    record(id, "textButtonTextButton", p);
    return id;
  }
  @Override
  public int textButtonIcon(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> icon, Widget label, Optional<IconAlignment> iconAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    iconAlignment.ifPresent(v -> p.put("iconAlignment", v.ordinal()));
    record(id, "textButtonIcon", p);
    return id;
  }

  @Override
  public int navigatorStateNavigatorState() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "navigatorStateNavigatorState", p);
    return id;
  }

  @Override
  public int navigatorNavigator(Optional<String> initialRoute, Optional<Boolean> reportsRouteUpdateToEngine, Optional<Clip> clipBehavior, Optional<Boolean> requestFocus, Optional<String> restorationScopeId, Optional<TraversalEdgeBehavior> routeTraversalEdgeBehavior, Optional<TraversalEdgeBehavior> routeDirectionalTraversalEdgeBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    initialRoute.ifPresent(v -> p.put("initialRoute", v));
    reportsRouteUpdateToEngine.ifPresent(v -> p.put("reportsRouteUpdateToEngine", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    requestFocus.ifPresent(v -> p.put("requestFocus", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    routeTraversalEdgeBehavior.ifPresent(v -> p.put("routeTraversalEdgeBehavior", v.ordinal()));
    routeDirectionalTraversalEdgeBehavior.ifPresent(v -> p.put("routeDirectionalTraversalEdgeBehavior", v.ordinal()));
    record(id, "navigatorNavigator", p);
    return id;
  }
  @Override
  public <T extends NativeObj> int navigatorPushNamed(BuildContext context, String routeName, Optional<NativeObj> arguments) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    p.put("routeName", routeName);
    arguments.ifPresent(v -> p.put("arguments", byId.get(v.getId())));
    record(id, "navigatorPushNamed", p);
    return id;
  }
  @Override
  public <TO extends NativeObj, T extends NativeObj> int navigatorPushReplacementNamed(BuildContext context, String routeName, Optional<NativeObj> result, Optional<NativeObj> arguments) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    p.put("routeName", routeName);
    p.put("result", result);
    arguments.ifPresent(v -> p.put("arguments", byId.get(v.getId())));
    record(id, "navigatorPushReplacementNamed", p);
    return id;
  }
  @Override
  public <TO extends NativeObj, T extends NativeObj> int navigatorPopAndPushNamed(BuildContext context, String routeName, Optional<NativeObj> result, Optional<NativeObj> arguments) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    p.put("routeName", routeName);
    p.put("result", result);
    arguments.ifPresent(v -> p.put("arguments", byId.get(v.getId())));
    record(id, "navigatorPopAndPushNamed", p);
    return id;
  }
  @Override
  public int navigatorCanPop(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "navigatorCanPop", p);
    return id;
  }
  @Override
  public <T extends NativeObj> int navigatorMaybePop(BuildContext context, Optional<NativeObj> result) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    p.put("result", result);
    record(id, "navigatorMaybePop", p);
    return id;
  }
  @Override
  public int navigatorOf(BuildContext context, Optional<Boolean> rootNavigator) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    rootNavigator.ifPresent(v -> p.put("rootNavigator", v));
    record(id, "navigatorOf", p);
    return id;
  }
  @Override
  public int navigatorMaybeOf(BuildContext context, Optional<Boolean> rootNavigator) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    rootNavigator.ifPresent(v -> p.put("rootNavigator", v));
    record(id, "navigatorMaybeOf", p);
    return id;
  }

  @Override
  public int alertDialogAlertDialog(Optional<Widget> icon, Optional<EdgeInsetsGeometry> iconPadding, Optional<Color> iconColor, Optional<Widget> title, Optional<EdgeInsetsGeometry> titlePadding, Optional<TextStyle> titleTextStyle, Optional<Widget> content, Optional<EdgeInsetsGeometry> contentPadding, Optional<TextStyle> contentTextStyle, Optional<List<Widget>> actions, Optional<EdgeInsetsGeometry> actionsPadding, Optional<MainAxisAlignment> actionsAlignment, Optional<OverflowBarAlignment> actionsOverflowAlignment, Optional<VerticalDirection> actionsOverflowDirection, OptionalDouble actionsOverflowButtonSpacing, Optional<EdgeInsetsGeometry> buttonPadding, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<String> semanticLabel, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<BoxConstraints> constraints, Optional<Boolean> scrollable) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    iconPadding.ifPresent(v -> p.put("iconPadding", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    titlePadding.ifPresent(v -> p.put("titlePadding", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    content.ifPresent(v -> p.put("content", byId.get(v.getId())));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    actionsAlignment.ifPresent(v -> p.put("actionsAlignment", v.ordinal()));
    actionsOverflowAlignment.ifPresent(v -> p.put("actionsOverflowAlignment", v.ordinal()));
    actionsOverflowDirection.ifPresent(v -> p.put("actionsOverflowDirection", v.ordinal()));
    if (actionsOverflowButtonSpacing.isPresent()) { p.put("actionsOverflowButtonSpacing", actionsOverflowButtonSpacing.getAsDouble()); }
    buttonPadding.ifPresent(v -> p.put("buttonPadding", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    scrollable.ifPresent(v -> p.put("scrollable", v));
    record(id, "alertDialogAlertDialog", p);
    return id;
  }
  @Override
  public int alertDialogAdaptive(Optional<Widget> icon, Optional<EdgeInsetsGeometry> iconPadding, Optional<Color> iconColor, Optional<Widget> title, Optional<EdgeInsetsGeometry> titlePadding, Optional<TextStyle> titleTextStyle, Optional<Widget> content, Optional<EdgeInsetsGeometry> contentPadding, Optional<TextStyle> contentTextStyle, Optional<List<Widget>> actions, Optional<EdgeInsetsGeometry> actionsPadding, Optional<MainAxisAlignment> actionsAlignment, Optional<OverflowBarAlignment> actionsOverflowAlignment, Optional<VerticalDirection> actionsOverflowDirection, OptionalDouble actionsOverflowButtonSpacing, Optional<EdgeInsetsGeometry> buttonPadding, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<String> semanticLabel, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<BoxConstraints> constraints, Optional<Boolean> scrollable, Optional<Duration> insetAnimationDuration, Optional<Curve> insetAnimationCurve) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    iconPadding.ifPresent(v -> p.put("iconPadding", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    titlePadding.ifPresent(v -> p.put("titlePadding", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    content.ifPresent(v -> p.put("content", byId.get(v.getId())));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    actionsAlignment.ifPresent(v -> p.put("actionsAlignment", v.ordinal()));
    actionsOverflowAlignment.ifPresent(v -> p.put("actionsOverflowAlignment", v.ordinal()));
    actionsOverflowDirection.ifPresent(v -> p.put("actionsOverflowDirection", v.ordinal()));
    if (actionsOverflowButtonSpacing.isPresent()) { p.put("actionsOverflowButtonSpacing", actionsOverflowButtonSpacing.getAsDouble()); }
    buttonPadding.ifPresent(v -> p.put("buttonPadding", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    scrollable.ifPresent(v -> p.put("scrollable", v));
    insetAnimationDuration.ifPresent(v -> p.put("insetAnimationDuration", byId.get(v.getId())));
    insetAnimationCurve.ifPresent(v -> p.put("insetAnimationCurve", byId.get(v.getId())));
    record(id, "alertDialogAdaptive", p);
    return id;
  }

  @Override
  public int textFieldTextField(Optional<NativeObj> groupId, Optional<InputDecoration> decoration, Optional<TextInputAction> textInputAction, Optional<TextCapitalization> textCapitalization, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> readOnly, Optional<Boolean> showCursor, Optional<Boolean> autofocus, Optional<String> obscuringCharacter, Optional<Boolean> obscureText, Optional<Boolean> autocorrect, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType, Optional<Boolean> enableSuggestions, OptionalInt maxLines, OptionalInt minLines, Optional<Boolean> expands, OptionalInt maxLength, Optional<MaxLengthEnforcement> maxLengthEnforcement, Optional<Consumer<String>> onChanged, Optional<Runnable> onEditingComplete, Optional<Consumer<String>> onSubmitted, Optional<Boolean> enabled, Optional<Boolean> ignorePointers, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Boolean> cursorOpacityAnimates, Optional<Color> cursorColor, Optional<Color> cursorErrorColor, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<Brightness> keyboardAppearance, Optional<EdgeInsets> scrollPadding, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> enableInteractiveSelection, Optional<Boolean> selectAllOnFocus, Optional<Runnable> onTap, Optional<Boolean> onTapAlwaysCalled, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerUpEvent>> onTapUpOutside, Optional<QuadFunction<BuildContext, Integer, Boolean, Integer, Widget>> buildCounter, Optional<List<String>> autofillHints, Optional<Clip> clipBehavior, Optional<String> restorationId, Optional<Boolean> scribbleEnabled, Optional<Boolean> stylusHandwritingEnabled, Optional<Boolean> enableIMEPersonalizedLearning, Optional<Boolean> enableInlinePrediction, Optional<Boolean> canRequestFocus) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    groupId.ifPresent(v -> p.put("groupId", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    textInputAction.ifPresent(v -> p.put("textInputAction", v.ordinal()));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    showCursor.ifPresent(v -> p.put("showCursor", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    obscuringCharacter.ifPresent(v -> p.put("obscuringCharacter", v));
    obscureText.ifPresent(v -> p.put("obscureText", v));
    autocorrect.ifPresent(v -> p.put("autocorrect", v));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    enableSuggestions.ifPresent(v -> p.put("enableSuggestions", v));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    expands.ifPresent(v -> p.put("expands", v));
    if (maxLength.isPresent()) { p.put("maxLength", maxLength.getAsInt()); }
    maxLengthEnforcement.ifPresent(v -> p.put("maxLengthEnforcement", v.ordinal()));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onEditingComplete.isPresent()) { int __cb_onEditingComplete = nextCallbackId++; p.put("onEditingComplete", __cb_onEditingComplete); callbacks.put(__cb_onEditingComplete, onEditingComplete.get()); }
    if (onSubmitted.isPresent()) { int __cb_onSubmitted = nextCallbackId++; p.put("onSubmitted", __cb_onSubmitted); java.util.function.Consumer<String> __h_onSubmitted = onSubmitted.get(); callbacks.put(__cb_onSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onSubmitted.accept((String) v))); }
    enabled.ifPresent(v -> p.put("enabled", v));
    ignorePointers.ifPresent(v -> p.put("ignorePointers", v));
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorOpacityAnimates.ifPresent(v -> p.put("cursorOpacityAnimates", v));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    cursorErrorColor.ifPresent(v -> p.put("cursorErrorColor", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    keyboardAppearance.ifPresent(v -> p.put("keyboardAppearance", v.ordinal()));
    scrollPadding.ifPresent(v -> p.put("scrollPadding", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    selectAllOnFocus.ifPresent(v -> p.put("selectAllOnFocus", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    onTapAlwaysCalled.ifPresent(v -> p.put("onTapAlwaysCalled", v));
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onTapUpOutside != null) { p.put("onTapUpOutside", nextCallbackId++); }
    if (buildCounter != null) { p.put("buildCounter", nextCallbackId++); }
    autofillHints.ifPresent(v -> p.put("autofillHints", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    scribbleEnabled.ifPresent(v -> p.put("scribbleEnabled", v));
    stylusHandwritingEnabled.ifPresent(v -> p.put("stylusHandwritingEnabled", v));
    enableIMEPersonalizedLearning.ifPresent(v -> p.put("enableIMEPersonalizedLearning", v));
    enableInlinePrediction.ifPresent(v -> p.put("enableInlinePrediction", v));
    canRequestFocus.ifPresent(v -> p.put("canRequestFocus", v));
    record(id, "textFieldTextField", p);
    return id;
  }

  @Override
  public int dividerDivider(OptionalDouble height, OptionalDouble thickness, OptionalDouble indent, OptionalDouble endIndent, Optional<Color> color, Optional<BorderRadiusGeometry> radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    if (indent.isPresent()) { p.put("indent", indent.getAsDouble()); }
    if (endIndent.isPresent()) { p.put("endIndent", endIndent.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    record(id, "dividerDivider", p);
    return id;
  }
  @Override
  public int dividerCreateBorderSide(BuildContext context, Optional<Color> color, OptionalDouble width) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    record(id, "dividerCreateBorderSide", p);
    return id;
  }

  @Override
  public int filledButtonFilledButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "filledButtonFilledButton", p);
    return id;
  }
  @Override
  public int filledButtonIcon(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> icon, Widget label, Optional<IconAlignment> iconAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    iconAlignment.ifPresent(v -> p.put("iconAlignment", v.ordinal()));
    record(id, "filledButtonIcon", p);
    return id;
  }
  @Override
  public int filledButtonTonal(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "filledButtonTonal", p);
    return id;
  }
  @Override
  public int filledButtonTonalIcon(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Clip> clipBehavior, Optional<Widget> icon, Widget label, Optional<IconAlignment> iconAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    iconAlignment.ifPresent(v -> p.put("iconAlignment", v.ordinal()));
    record(id, "filledButtonTonalIcon", p);
    return id;
  }

  @Override
  public int outlineInputBorderOutlineInputBorder(Optional<BorderSide> borderSide, Optional<BorderRadius> borderRadius, OptionalDouble gapPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    borderSide.ifPresent(v -> p.put("borderSide", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    if (gapPadding.isPresent()) { p.put("gapPadding", gapPadding.getAsDouble()); }
    record(id, "outlineInputBorderOutlineInputBorder", p);
    return id;
  }

  @Override
  public int snackBarActionSnackBarAction(Optional<Color> textColor, Optional<Color> disabledTextColor, Optional<Color> backgroundColor, Optional<Color> disabledBackgroundColor, String label, Runnable onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    disabledTextColor.ifPresent(v -> p.put("disabledTextColor", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    disabledBackgroundColor.ifPresent(v -> p.put("disabledBackgroundColor", byId.get(v.getId())));
    p.put("label", label);
    int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed);
    record(id, "snackBarActionSnackBarAction", p);
    return id;
  }

  @Override
  public int snackBarSnackBar(Widget content, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<EdgeInsetsGeometry> margin, Optional<EdgeInsetsGeometry> padding, OptionalDouble width, Optional<ShapeBorder> shape, Optional<HitTestBehavior> hitTestBehavior, Optional<SnackBarBehavior> behavior, Optional<SnackBarAction> action, OptionalDouble actionOverflowThreshold, Optional<Boolean> showCloseIcon, Optional<Color> closeIconColor, Optional<Duration> duration, Optional<Boolean> persist, Optional<Animation> animation, Optional<Runnable> onVisible, Optional<DismissDirection> dismissDirection, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("content", byId.get(content.getId()));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    behavior.ifPresent(v -> p.put("behavior", v.ordinal()));
    action.ifPresent(v -> p.put("action", byId.get(v.getId())));
    if (actionOverflowThreshold.isPresent()) { p.put("actionOverflowThreshold", actionOverflowThreshold.getAsDouble()); }
    showCloseIcon.ifPresent(v -> p.put("showCloseIcon", v));
    closeIconColor.ifPresent(v -> p.put("closeIconColor", byId.get(v.getId())));
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    persist.ifPresent(v -> p.put("persist", v));
    animation.ifPresent(v -> p.put("animation", byId.get(v.getId())));
    if (onVisible.isPresent()) { int __cb_onVisible = nextCallbackId++; p.put("onVisible", __cb_onVisible); callbacks.put(__cb_onVisible, onVisible.get()); }
    dismissDirection.ifPresent(v -> p.put("dismissDirection", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "snackBarSnackBar", p);
    return id;
  }
  @Override
  public int snackBarCreateAnimationController(TickerProvider vsync, Optional<Duration> duration, Optional<Duration> reverseDuration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("vsync", byId.get(vsync.getId()));
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    reverseDuration.ifPresent(v -> p.put("reverseDuration", byId.get(v.getId())));
    record(id, "snackBarCreateAnimationController", p);
    return id;
  }

  @Override
  public int scaffoldMessengerScaffoldMessenger(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "scaffoldMessengerScaffoldMessenger", p);
    return id;
  }

  @Override
  public int cardCard(Optional<Color> color, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Boolean> borderOnForeground, Optional<EdgeInsetsGeometry> margin, Optional<Clip> clipBehavior, Optional<Widget> child, Optional<Boolean> semanticContainer) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    borderOnForeground.ifPresent(v -> p.put("borderOnForeground", v));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticContainer.ifPresent(v -> p.put("semanticContainer", v));
    record(id, "cardCard", p);
    return id;
  }
  @Override
  public int cardFilled(Optional<Color> color, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Boolean> borderOnForeground, Optional<EdgeInsetsGeometry> margin, Optional<Clip> clipBehavior, Optional<Widget> child, Optional<Boolean> semanticContainer) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    borderOnForeground.ifPresent(v -> p.put("borderOnForeground", v));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticContainer.ifPresent(v -> p.put("semanticContainer", v));
    record(id, "cardFilled", p);
    return id;
  }
  @Override
  public int cardOutlined(Optional<Color> color, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Boolean> borderOnForeground, Optional<EdgeInsetsGeometry> margin, Optional<Clip> clipBehavior, Optional<Widget> child, Optional<Boolean> semanticContainer) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    borderOnForeground.ifPresent(v -> p.put("borderOnForeground", v));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticContainer.ifPresent(v -> p.put("semanticContainer", v));
    record(id, "cardOutlined", p);
    return id;
  }

  @Override
  public int chipChip(Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Widget> deleteIcon, Optional<Runnable> onDeleted, Optional<Color> deleteIconColor, Optional<String> deleteButtonTooltipMessage, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    deleteIcon.ifPresent(v -> p.put("deleteIcon", byId.get(v.getId())));
    if (onDeleted.isPresent()) { int __cb_onDeleted = nextCallbackId++; p.put("onDeleted", __cb_onDeleted); callbacks.put(__cb_onDeleted, onDeleted.get()); }
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    deleteButtonTooltipMessage.ifPresent(v -> p.put("deleteButtonTooltipMessage", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "chipChip", p);
    return id;
  }

  @Override
  public int gestureDetectorGestureDetector(Optional<Widget> child, Optional<Consumer<TapDownDetails>> onTapDown, Optional<Consumer<TapUpDetails>> onTapUp, Optional<Runnable> onTap, Optional<Consumer<TapMoveDetails>> onTapMove, Optional<Runnable> onTapCancel, Optional<Runnable> onSecondaryTap, Optional<Consumer<TapDownDetails>> onSecondaryTapDown, Optional<Consumer<TapUpDetails>> onSecondaryTapUp, Optional<Runnable> onSecondaryTapCancel, Optional<Consumer<TapDownDetails>> onTertiaryTapDown, Optional<Consumer<TapUpDetails>> onTertiaryTapUp, Optional<Runnable> onTertiaryTapCancel, Optional<Consumer<TapDownDetails>> onDoubleTapDown, Optional<Runnable> onDoubleTap, Optional<Runnable> onDoubleTapCancel, Optional<Consumer<LongPressDownDetails>> onLongPressDown, Optional<Runnable> onLongPressCancel, Optional<Runnable> onLongPress, Optional<Consumer<LongPressStartDetails>> onLongPressStart, Optional<Consumer<LongPressMoveUpdateDetails>> onLongPressMoveUpdate, Optional<Runnable> onLongPressUp, Optional<Consumer<LongPressEndDetails>> onLongPressEnd, Optional<Consumer<LongPressDownDetails>> onSecondaryLongPressDown, Optional<Runnable> onSecondaryLongPressCancel, Optional<Runnable> onSecondaryLongPress, Optional<Consumer<LongPressStartDetails>> onSecondaryLongPressStart, Optional<Consumer<LongPressMoveUpdateDetails>> onSecondaryLongPressMoveUpdate, Optional<Runnable> onSecondaryLongPressUp, Optional<Consumer<LongPressEndDetails>> onSecondaryLongPressEnd, Optional<Consumer<LongPressDownDetails>> onTertiaryLongPressDown, Optional<Runnable> onTertiaryLongPressCancel, Optional<Runnable> onTertiaryLongPress, Optional<Consumer<LongPressStartDetails>> onTertiaryLongPressStart, Optional<Consumer<LongPressMoveUpdateDetails>> onTertiaryLongPressMoveUpdate, Optional<Runnable> onTertiaryLongPressUp, Optional<Consumer<LongPressEndDetails>> onTertiaryLongPressEnd, Optional<Consumer<DragDownDetails>> onVerticalDragDown, Optional<Consumer<DragStartDetails>> onVerticalDragStart, Optional<Consumer<DragUpdateDetails>> onVerticalDragUpdate, Optional<Consumer<DragEndDetails>> onVerticalDragEnd, Optional<Runnable> onVerticalDragCancel, Optional<Consumer<DragDownDetails>> onHorizontalDragDown, Optional<Consumer<DragStartDetails>> onHorizontalDragStart, Optional<Consumer<DragUpdateDetails>> onHorizontalDragUpdate, Optional<Consumer<DragEndDetails>> onHorizontalDragEnd, Optional<Runnable> onHorizontalDragCancel, Optional<Consumer<ForcePressDetails>> onForcePressStart, Optional<Consumer<ForcePressDetails>> onForcePressPeak, Optional<Consumer<ForcePressDetails>> onForcePressUpdate, Optional<Consumer<ForcePressDetails>> onForcePressEnd, Optional<Consumer<DragDownDetails>> onPanDown, Optional<Consumer<DragStartDetails>> onPanStart, Optional<Consumer<DragUpdateDetails>> onPanUpdate, Optional<Consumer<DragEndDetails>> onPanEnd, Optional<Runnable> onPanCancel, Optional<Consumer<ScaleStartDetails>> onScaleStart, Optional<Consumer<ScaleUpdateDetails>> onScaleUpdate, Optional<Consumer<ScaleEndDetails>> onScaleEnd, Optional<HitTestBehavior> behavior, Optional<Boolean> excludeFromSemantics, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> trackpadScrollCausesScale, Optional<Offset> trackpadScrollToScaleFactor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (onTapDown != null) { p.put("onTapDown", nextCallbackId++); }
    if (onTapUp != null) { p.put("onTapUp", nextCallbackId++); }
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onTapMove != null) { p.put("onTapMove", nextCallbackId++); }
    if (onTapCancel.isPresent()) { int __cb_onTapCancel = nextCallbackId++; p.put("onTapCancel", __cb_onTapCancel); callbacks.put(__cb_onTapCancel, onTapCancel.get()); }
    if (onSecondaryTap.isPresent()) { int __cb_onSecondaryTap = nextCallbackId++; p.put("onSecondaryTap", __cb_onSecondaryTap); callbacks.put(__cb_onSecondaryTap, onSecondaryTap.get()); }
    if (onSecondaryTapDown != null) { p.put("onSecondaryTapDown", nextCallbackId++); }
    if (onSecondaryTapUp != null) { p.put("onSecondaryTapUp", nextCallbackId++); }
    if (onSecondaryTapCancel.isPresent()) { int __cb_onSecondaryTapCancel = nextCallbackId++; p.put("onSecondaryTapCancel", __cb_onSecondaryTapCancel); callbacks.put(__cb_onSecondaryTapCancel, onSecondaryTapCancel.get()); }
    if (onTertiaryTapDown != null) { p.put("onTertiaryTapDown", nextCallbackId++); }
    if (onTertiaryTapUp != null) { p.put("onTertiaryTapUp", nextCallbackId++); }
    if (onTertiaryTapCancel.isPresent()) { int __cb_onTertiaryTapCancel = nextCallbackId++; p.put("onTertiaryTapCancel", __cb_onTertiaryTapCancel); callbacks.put(__cb_onTertiaryTapCancel, onTertiaryTapCancel.get()); }
    if (onDoubleTapDown != null) { p.put("onDoubleTapDown", nextCallbackId++); }
    if (onDoubleTap.isPresent()) { int __cb_onDoubleTap = nextCallbackId++; p.put("onDoubleTap", __cb_onDoubleTap); callbacks.put(__cb_onDoubleTap, onDoubleTap.get()); }
    if (onDoubleTapCancel.isPresent()) { int __cb_onDoubleTapCancel = nextCallbackId++; p.put("onDoubleTapCancel", __cb_onDoubleTapCancel); callbacks.put(__cb_onDoubleTapCancel, onDoubleTapCancel.get()); }
    if (onLongPressDown != null) { p.put("onLongPressDown", nextCallbackId++); }
    if (onLongPressCancel.isPresent()) { int __cb_onLongPressCancel = nextCallbackId++; p.put("onLongPressCancel", __cb_onLongPressCancel); callbacks.put(__cb_onLongPressCancel, onLongPressCancel.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onLongPressStart != null) { p.put("onLongPressStart", nextCallbackId++); }
    if (onLongPressMoveUpdate != null) { p.put("onLongPressMoveUpdate", nextCallbackId++); }
    if (onLongPressUp.isPresent()) { int __cb_onLongPressUp = nextCallbackId++; p.put("onLongPressUp", __cb_onLongPressUp); callbacks.put(__cb_onLongPressUp, onLongPressUp.get()); }
    if (onLongPressEnd != null) { p.put("onLongPressEnd", nextCallbackId++); }
    if (onSecondaryLongPressDown != null) { p.put("onSecondaryLongPressDown", nextCallbackId++); }
    if (onSecondaryLongPressCancel.isPresent()) { int __cb_onSecondaryLongPressCancel = nextCallbackId++; p.put("onSecondaryLongPressCancel", __cb_onSecondaryLongPressCancel); callbacks.put(__cb_onSecondaryLongPressCancel, onSecondaryLongPressCancel.get()); }
    if (onSecondaryLongPress.isPresent()) { int __cb_onSecondaryLongPress = nextCallbackId++; p.put("onSecondaryLongPress", __cb_onSecondaryLongPress); callbacks.put(__cb_onSecondaryLongPress, onSecondaryLongPress.get()); }
    if (onSecondaryLongPressStart != null) { p.put("onSecondaryLongPressStart", nextCallbackId++); }
    if (onSecondaryLongPressMoveUpdate != null) { p.put("onSecondaryLongPressMoveUpdate", nextCallbackId++); }
    if (onSecondaryLongPressUp.isPresent()) { int __cb_onSecondaryLongPressUp = nextCallbackId++; p.put("onSecondaryLongPressUp", __cb_onSecondaryLongPressUp); callbacks.put(__cb_onSecondaryLongPressUp, onSecondaryLongPressUp.get()); }
    if (onSecondaryLongPressEnd != null) { p.put("onSecondaryLongPressEnd", nextCallbackId++); }
    if (onTertiaryLongPressDown != null) { p.put("onTertiaryLongPressDown", nextCallbackId++); }
    if (onTertiaryLongPressCancel.isPresent()) { int __cb_onTertiaryLongPressCancel = nextCallbackId++; p.put("onTertiaryLongPressCancel", __cb_onTertiaryLongPressCancel); callbacks.put(__cb_onTertiaryLongPressCancel, onTertiaryLongPressCancel.get()); }
    if (onTertiaryLongPress.isPresent()) { int __cb_onTertiaryLongPress = nextCallbackId++; p.put("onTertiaryLongPress", __cb_onTertiaryLongPress); callbacks.put(__cb_onTertiaryLongPress, onTertiaryLongPress.get()); }
    if (onTertiaryLongPressStart != null) { p.put("onTertiaryLongPressStart", nextCallbackId++); }
    if (onTertiaryLongPressMoveUpdate != null) { p.put("onTertiaryLongPressMoveUpdate", nextCallbackId++); }
    if (onTertiaryLongPressUp.isPresent()) { int __cb_onTertiaryLongPressUp = nextCallbackId++; p.put("onTertiaryLongPressUp", __cb_onTertiaryLongPressUp); callbacks.put(__cb_onTertiaryLongPressUp, onTertiaryLongPressUp.get()); }
    if (onTertiaryLongPressEnd != null) { p.put("onTertiaryLongPressEnd", nextCallbackId++); }
    if (onVerticalDragDown != null) { p.put("onVerticalDragDown", nextCallbackId++); }
    if (onVerticalDragStart != null) { p.put("onVerticalDragStart", nextCallbackId++); }
    if (onVerticalDragUpdate != null) { p.put("onVerticalDragUpdate", nextCallbackId++); }
    if (onVerticalDragEnd != null) { p.put("onVerticalDragEnd", nextCallbackId++); }
    if (onVerticalDragCancel.isPresent()) { int __cb_onVerticalDragCancel = nextCallbackId++; p.put("onVerticalDragCancel", __cb_onVerticalDragCancel); callbacks.put(__cb_onVerticalDragCancel, onVerticalDragCancel.get()); }
    if (onHorizontalDragDown != null) { p.put("onHorizontalDragDown", nextCallbackId++); }
    if (onHorizontalDragStart != null) { p.put("onHorizontalDragStart", nextCallbackId++); }
    if (onHorizontalDragUpdate != null) { p.put("onHorizontalDragUpdate", nextCallbackId++); }
    if (onHorizontalDragEnd != null) { p.put("onHorizontalDragEnd", nextCallbackId++); }
    if (onHorizontalDragCancel.isPresent()) { int __cb_onHorizontalDragCancel = nextCallbackId++; p.put("onHorizontalDragCancel", __cb_onHorizontalDragCancel); callbacks.put(__cb_onHorizontalDragCancel, onHorizontalDragCancel.get()); }
    if (onForcePressStart != null) { p.put("onForcePressStart", nextCallbackId++); }
    if (onForcePressPeak != null) { p.put("onForcePressPeak", nextCallbackId++); }
    if (onForcePressUpdate != null) { p.put("onForcePressUpdate", nextCallbackId++); }
    if (onForcePressEnd != null) { p.put("onForcePressEnd", nextCallbackId++); }
    if (onPanDown != null) { p.put("onPanDown", nextCallbackId++); }
    if (onPanStart != null) { p.put("onPanStart", nextCallbackId++); }
    if (onPanUpdate != null) { p.put("onPanUpdate", nextCallbackId++); }
    if (onPanEnd != null) { p.put("onPanEnd", nextCallbackId++); }
    if (onPanCancel.isPresent()) { int __cb_onPanCancel = nextCallbackId++; p.put("onPanCancel", __cb_onPanCancel); callbacks.put(__cb_onPanCancel, onPanCancel.get()); }
    if (onScaleStart != null) { p.put("onScaleStart", nextCallbackId++); }
    if (onScaleUpdate != null) { p.put("onScaleUpdate", nextCallbackId++); }
    if (onScaleEnd != null) { p.put("onScaleEnd", nextCallbackId++); }
    behavior.ifPresent(v -> p.put("behavior", v.ordinal()));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    trackpadScrollCausesScale.ifPresent(v -> p.put("trackpadScrollCausesScale", v));
    trackpadScrollToScaleFactor.ifPresent(v -> p.put("trackpadScrollToScaleFactor", byId.get(v.getId())));
    record(id, "gestureDetectorGestureDetector", p);
    return id;
  }

  @Override
  public int listTileListTile(Optional<Widget> leading, Optional<Widget> title, Optional<Widget> subtitle, Optional<Widget> trailing, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<VisualDensity> visualDensity, Optional<ShapeBorder> shape, Optional<ListTileStyle> style, Optional<Color> selectedColor, Optional<Color> iconColor, Optional<Color> textColor, Optional<TextStyle> titleTextStyle, Optional<TextStyle> subtitleTextStyle, Optional<TextStyle> leadingAndTrailingTextStyle, Optional<EdgeInsetsGeometry> contentPadding, Optional<Boolean> enabled, Optional<Runnable> onTap, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> selected, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> splashColor, Optional<Boolean> autofocus, Optional<Color> tileColor, Optional<Color> selectedTileColor, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, Optional<ListTileTitleAlignment> titleAlignment, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    style.ifPresent(v -> p.put("style", v.ordinal()));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    subtitleTextStyle.ifPresent(v -> p.put("subtitleTextStyle", byId.get(v.getId())));
    leadingAndTrailingTextStyle.ifPresent(v -> p.put("leadingAndTrailingTextStyle", byId.get(v.getId())));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    selected.ifPresent(v -> p.put("selected", v));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    titleAlignment.ifPresent(v -> p.put("titleAlignment", v.ordinal()));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "listTileListTile", p);
    return id;
  }

  @Override
  public int wrapWrap(Optional<Axis> direction, Optional<WrapAlignment> alignment, OptionalDouble spacing, Optional<WrapAlignment> runAlignment, OptionalDouble runSpacing, Optional<WrapCrossAlignment> crossAxisAlignment, Optional<TextDirection> textDirection, Optional<VerticalDirection> verticalDirection, Optional<Clip> clipBehavior, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    direction.ifPresent(v -> p.put("direction", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", v.ordinal()));
    if (spacing.isPresent()) { p.put("spacing", spacing.getAsDouble()); }
    runAlignment.ifPresent(v -> p.put("runAlignment", v.ordinal()));
    if (runSpacing.isPresent()) { p.put("runSpacing", runSpacing.getAsDouble()); }
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    verticalDirection.ifPresent(v -> p.put("verticalDirection", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "wrapWrap", p);
    return id;
  }

  @Override
  public int singleChildScrollViewSingleChildScrollView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<EdgeInsetsGeometry> padding, Optional<Boolean> primary, Optional<Widget> child, Optional<DragStartBehavior> dragStartBehavior, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior, Optional<String> restorationId, Optional<ScrollViewKeyboardDismissBehavior> keyboardDismissBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    primary.ifPresent(v -> p.put("primary", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    keyboardDismissBehavior.ifPresent(v -> p.put("keyboardDismissBehavior", v.ordinal()));
    record(id, "singleChildScrollViewSingleChildScrollView", p);
    return id;
  }

  @Override
  public int linearProgressIndicatorLinearProgressIndicator(OptionalDouble value, Optional<Color> backgroundColor, Optional<Color> color, Optional<Animation> valueColor, OptionalDouble minHeight, Optional<String> semanticsLabel, Optional<String> semanticsValue, Optional<BorderRadiusGeometry> borderRadius, Optional<Color> stopIndicatorColor, OptionalDouble stopIndicatorRadius, OptionalDouble trackGap, Optional<Boolean> year2023, Optional<AnimationController> controller) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (value.isPresent()) { p.put("value", value.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    valueColor.ifPresent(v -> p.put("valueColor", byId.get(v.getId())));
    if (minHeight.isPresent()) { p.put("minHeight", minHeight.getAsDouble()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    stopIndicatorColor.ifPresent(v -> p.put("stopIndicatorColor", byId.get(v.getId())));
    if (stopIndicatorRadius.isPresent()) { p.put("stopIndicatorRadius", stopIndicatorRadius.getAsDouble()); }
    if (trackGap.isPresent()) { p.put("trackGap", trackGap.getAsDouble()); }
    year2023.ifPresent(v -> p.put("year2023", v));
    controller.ifPresent(v -> p.put("controller", byId.get(v.getId())));
    record(id, "linearProgressIndicatorLinearProgressIndicator", p);
    return id;
  }

  @Override
  public int checkboxCheckbox(Optional<Boolean> value, Optional<Boolean> tristate, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<OutlinedBorder> shape, Optional<BorderSide> side, Optional<Boolean> isError, Optional<String> semanticLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    tristate.ifPresent(v -> p.put("tristate", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    isError.ifPresent(v -> p.put("isError", v));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    record(id, "checkboxCheckbox", p);
    return id;
  }
  @Override
  public int checkboxAdaptive(Optional<Boolean> value, Optional<Boolean> tristate, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<OutlinedBorder> shape, Optional<BorderSide> side, Optional<Boolean> isError, Optional<String> semanticLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    tristate.ifPresent(v -> p.put("tristate", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    isError.ifPresent(v -> p.put("isError", v));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    record(id, "checkboxAdaptive", p);
    return id;
  }

  @Override
  public int switch_Switch_(boolean value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> activeThumbColor, Optional<Color> activeTrackColor, Optional<Color> inactiveThumbColor, Optional<Color> inactiveTrackColor, Optional<Color> thumbColor, Optional<Color> trackColor, Optional<Color> trackOutlineColor, OptionalDouble trackOutlineWidth, Optional<Icon> thumbIcon, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<EdgeInsetsGeometry> padding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    activeThumbColor.ifPresent(v -> p.put("activeThumbColor", byId.get(v.getId())));
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveThumbColor.ifPresent(v -> p.put("inactiveThumbColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    if (trackOutlineWidth.isPresent()) { p.put("trackOutlineWidth", trackOutlineWidth.getAsDouble()); }
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    record(id, "switch_Switch_", p);
    return id;
  }
  @Override
  public int switch_Adaptive(boolean value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> activeThumbColor, Optional<Color> activeTrackColor, Optional<Color> inactiveThumbColor, Optional<Color> inactiveTrackColor, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Color> thumbColor, Optional<Color> trackColor, Optional<Color> trackOutlineColor, OptionalDouble trackOutlineWidth, Optional<Icon> thumbIcon, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<EdgeInsetsGeometry> padding, Optional<Boolean> applyCupertinoTheme) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    activeThumbColor.ifPresent(v -> p.put("activeThumbColor", byId.get(v.getId())));
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveThumbColor.ifPresent(v -> p.put("inactiveThumbColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    if (trackOutlineWidth.isPresent()) { p.put("trackOutlineWidth", trackOutlineWidth.getAsDouble()); }
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    applyCupertinoTheme.ifPresent(v -> p.put("applyCupertinoTheme", v));
    record(id, "switch_Adaptive", p);
    return id;
  }

  @Override
  public int sliderSlider(double value, OptionalDouble secondaryTrackValue, Optional<Consumer<Double>> onChanged, Optional<Consumer<Double>> onChangeStart, Optional<Consumer<Double>> onChangeEnd, OptionalDouble min, OptionalDouble max, OptionalInt divisions, Optional<String> label, Optional<Color> activeColor, Optional<Color> inactiveColor, Optional<Color> secondaryActiveColor, Optional<Color> thumbColor, Optional<Color> overlayColor, Optional<Function<Double, String>> semanticFormatterCallback, Optional<Boolean> autofocus, Optional<SliderInteraction> allowedInteraction, Optional<EdgeInsetsGeometry> padding, Optional<ShowValueIndicator> showValueIndicator, Optional<Boolean> year2023) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (secondaryTrackValue.isPresent()) { p.put("secondaryTrackValue", secondaryTrackValue.getAsDouble()); }
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Double> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept(((Number) v).doubleValue()))); }
    if (onChangeStart.isPresent()) { int __cb_onChangeStart = nextCallbackId++; p.put("onChangeStart", __cb_onChangeStart); java.util.function.Consumer<Double> __h_onChangeStart = onChangeStart.get(); callbacks.put(__cb_onChangeStart, (java.util.function.Consumer<Object>)(v -> __h_onChangeStart.accept(((Number) v).doubleValue()))); }
    if (onChangeEnd.isPresent()) { int __cb_onChangeEnd = nextCallbackId++; p.put("onChangeEnd", __cb_onChangeEnd); java.util.function.Consumer<Double> __h_onChangeEnd = onChangeEnd.get(); callbacks.put(__cb_onChangeEnd, (java.util.function.Consumer<Object>)(v -> __h_onChangeEnd.accept(((Number) v).doubleValue()))); }
    if (min.isPresent()) { p.put("min", min.getAsDouble()); }
    if (max.isPresent()) { p.put("max", max.getAsDouble()); }
    if (divisions.isPresent()) { p.put("divisions", divisions.getAsInt()); }
    label.ifPresent(v -> p.put("label", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    inactiveColor.ifPresent(v -> p.put("inactiveColor", byId.get(v.getId())));
    secondaryActiveColor.ifPresent(v -> p.put("secondaryActiveColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (semanticFormatterCallback != null) { p.put("semanticFormatterCallback", nextCallbackId++); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    allowedInteraction.ifPresent(v -> p.put("allowedInteraction", v.ordinal()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    showValueIndicator.ifPresent(v -> p.put("showValueIndicator", v.ordinal()));
    year2023.ifPresent(v -> p.put("year2023", v));
    record(id, "sliderSlider", p);
    return id;
  }
  @Override
  public int sliderAdaptive(double value, OptionalDouble secondaryTrackValue, Optional<Consumer<Double>> onChanged, Optional<Consumer<Double>> onChangeStart, Optional<Consumer<Double>> onChangeEnd, OptionalDouble min, OptionalDouble max, OptionalInt divisions, Optional<String> label, Optional<Color> activeColor, Optional<Color> inactiveColor, Optional<Color> secondaryActiveColor, Optional<Color> thumbColor, Optional<Color> overlayColor, Optional<Function<Double, String>> semanticFormatterCallback, Optional<Boolean> autofocus, Optional<SliderInteraction> allowedInteraction, Optional<ShowValueIndicator> showValueIndicator, Optional<Boolean> year2023) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (secondaryTrackValue.isPresent()) { p.put("secondaryTrackValue", secondaryTrackValue.getAsDouble()); }
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Double> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept(((Number) v).doubleValue()))); }
    if (onChangeStart.isPresent()) { int __cb_onChangeStart = nextCallbackId++; p.put("onChangeStart", __cb_onChangeStart); java.util.function.Consumer<Double> __h_onChangeStart = onChangeStart.get(); callbacks.put(__cb_onChangeStart, (java.util.function.Consumer<Object>)(v -> __h_onChangeStart.accept(((Number) v).doubleValue()))); }
    if (onChangeEnd.isPresent()) { int __cb_onChangeEnd = nextCallbackId++; p.put("onChangeEnd", __cb_onChangeEnd); java.util.function.Consumer<Double> __h_onChangeEnd = onChangeEnd.get(); callbacks.put(__cb_onChangeEnd, (java.util.function.Consumer<Object>)(v -> __h_onChangeEnd.accept(((Number) v).doubleValue()))); }
    if (min.isPresent()) { p.put("min", min.getAsDouble()); }
    if (max.isPresent()) { p.put("max", max.getAsDouble()); }
    if (divisions.isPresent()) { p.put("divisions", divisions.getAsInt()); }
    label.ifPresent(v -> p.put("label", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    inactiveColor.ifPresent(v -> p.put("inactiveColor", byId.get(v.getId())));
    secondaryActiveColor.ifPresent(v -> p.put("secondaryActiveColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (semanticFormatterCallback != null) { p.put("semanticFormatterCallback", nextCallbackId++); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    allowedInteraction.ifPresent(v -> p.put("allowedInteraction", v.ordinal()));
    showValueIndicator.ifPresent(v -> p.put("showValueIndicator", v.ordinal()));
    year2023.ifPresent(v -> p.put("year2023", v));
    record(id, "sliderAdaptive", p);
    return id;
  }

  @Override
  public int drawerDrawer(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, OptionalDouble width, Optional<Widget> child, Optional<String> semanticLabel, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "drawerDrawer", p);
    return id;
  }

  @Override
  public int tooltipTooltip(Optional<String> message, Optional<InlineSpan> richMessage, OptionalDouble height, Optional<BoxConstraints> constraints, Optional<EdgeInsetsGeometry> padding, Optional<EdgeInsetsGeometry> margin, OptionalDouble verticalOffset, Optional<Boolean> preferBelow, Optional<Boolean> excludeFromSemantics, Optional<Decoration> decoration, Optional<TextStyle> textStyle, Optional<TextAlign> textAlign, Optional<Duration> waitDuration, Optional<Duration> showDuration, Optional<Duration> exitDuration, Optional<Boolean> enableTapToDismiss, Optional<TooltipTriggerMode> triggerMode, Optional<Boolean> enableFeedback, Optional<Runnable> onTriggered, Optional<Boolean> ignorePointer, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    message.ifPresent(v -> p.put("message", v));
    richMessage.ifPresent(v -> p.put("richMessage", byId.get(v.getId())));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    if (verticalOffset.isPresent()) { p.put("verticalOffset", verticalOffset.getAsDouble()); }
    preferBelow.ifPresent(v -> p.put("preferBelow", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    waitDuration.ifPresent(v -> p.put("waitDuration", byId.get(v.getId())));
    showDuration.ifPresent(v -> p.put("showDuration", byId.get(v.getId())));
    exitDuration.ifPresent(v -> p.put("exitDuration", byId.get(v.getId())));
    enableTapToDismiss.ifPresent(v -> p.put("enableTapToDismiss", v));
    triggerMode.ifPresent(v -> p.put("triggerMode", v.ordinal()));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (onTriggered.isPresent()) { int __cb_onTriggered = nextCallbackId++; p.put("onTriggered", __cb_onTriggered); callbacks.put(__cb_onTriggered, onTriggered.get()); }
    ignorePointer.ifPresent(v -> p.put("ignorePointer", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "tooltipTooltip", p);
    return id;
  }
  @Override
  public int tooltipDismissAllToolTips() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "tooltipDismissAllToolTips", p);
    return id;
  }

  @Override
  public int tabTab(Optional<String> text, Optional<Widget> icon, Optional<EdgeInsetsGeometry> iconMargin, OptionalDouble height, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    text.ifPresent(v -> p.put("text", v));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    iconMargin.ifPresent(v -> p.put("iconMargin", byId.get(v.getId())));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "tabTab", p);
    return id;
  }

  @Override
  public int tabBarTabBar(List<Widget> tabs, Optional<Boolean> isScrollable, Optional<EdgeInsetsGeometry> padding, Optional<Color> indicatorColor, Optional<Boolean> automaticIndicatorColorAdjustment, OptionalDouble indicatorWeight, Optional<EdgeInsetsGeometry> indicatorPadding, Optional<Decoration> indicator, Optional<TabBarIndicatorSize> indicatorSize, Optional<Color> dividerColor, OptionalDouble dividerHeight, Optional<Color> labelColor, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Color> unselectedLabelColor, Optional<TextStyle> unselectedLabelStyle, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> overlayColor, Optional<Boolean> enableFeedback, Optional<Consumer<Integer>> onTap, Optional<BiConsumer<Boolean, Integer>> onHover, Optional<BiConsumer<Boolean, Integer>> onFocusChange, Optional<BorderRadius> splashBorderRadius, Optional<TabAlignment> tabAlignment, Optional<TabIndicatorAnimation> indicatorAnimation) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("tabs", tabs.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    isScrollable.ifPresent(v -> p.put("isScrollable", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    automaticIndicatorColorAdjustment.ifPresent(v -> p.put("automaticIndicatorColorAdjustment", v));
    if (indicatorWeight.isPresent()) { p.put("indicatorWeight", indicatorWeight.getAsDouble()); }
    indicatorPadding.ifPresent(v -> p.put("indicatorPadding", byId.get(v.getId())));
    indicator.ifPresent(v -> p.put("indicator", byId.get(v.getId())));
    indicatorSize.ifPresent(v -> p.put("indicatorSize", v.ordinal()));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (dividerHeight.isPresent()) { p.put("dividerHeight", dividerHeight.getAsDouble()); }
    labelColor.ifPresent(v -> p.put("labelColor", byId.get(v.getId())));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    unselectedLabelColor.ifPresent(v -> p.put("unselectedLabelColor", byId.get(v.getId())));
    unselectedLabelStyle.ifPresent(v -> p.put("unselectedLabelStyle", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); java.util.function.Consumer<Integer> __h_onTap = onTap.get(); callbacks.put(__cb_onTap, (java.util.function.Consumer<Object>)(v -> __h_onTap.accept(((Number) v).intValue()))); }
    if (onHover != null) { p.put("onHover", nextCallbackId++); }
    if (onFocusChange != null) { p.put("onFocusChange", nextCallbackId++); }
    splashBorderRadius.ifPresent(v -> p.put("splashBorderRadius", byId.get(v.getId())));
    tabAlignment.ifPresent(v -> p.put("tabAlignment", v.ordinal()));
    indicatorAnimation.ifPresent(v -> p.put("indicatorAnimation", v.ordinal()));
    record(id, "tabBarTabBar", p);
    return id;
  }
  @Override
  public int tabBarSecondary(List<Widget> tabs, Optional<Boolean> isScrollable, Optional<EdgeInsetsGeometry> padding, Optional<Color> indicatorColor, Optional<Boolean> automaticIndicatorColorAdjustment, OptionalDouble indicatorWeight, Optional<EdgeInsetsGeometry> indicatorPadding, Optional<Decoration> indicator, Optional<TabBarIndicatorSize> indicatorSize, Optional<Color> dividerColor, OptionalDouble dividerHeight, Optional<Color> labelColor, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Color> unselectedLabelColor, Optional<TextStyle> unselectedLabelStyle, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> overlayColor, Optional<Boolean> enableFeedback, Optional<Consumer<Integer>> onTap, Optional<BiConsumer<Boolean, Integer>> onHover, Optional<BiConsumer<Boolean, Integer>> onFocusChange, Optional<BorderRadius> splashBorderRadius, Optional<TabAlignment> tabAlignment, Optional<TabIndicatorAnimation> indicatorAnimation) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("tabs", tabs.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    isScrollable.ifPresent(v -> p.put("isScrollable", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    automaticIndicatorColorAdjustment.ifPresent(v -> p.put("automaticIndicatorColorAdjustment", v));
    if (indicatorWeight.isPresent()) { p.put("indicatorWeight", indicatorWeight.getAsDouble()); }
    indicatorPadding.ifPresent(v -> p.put("indicatorPadding", byId.get(v.getId())));
    indicator.ifPresent(v -> p.put("indicator", byId.get(v.getId())));
    indicatorSize.ifPresent(v -> p.put("indicatorSize", v.ordinal()));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (dividerHeight.isPresent()) { p.put("dividerHeight", dividerHeight.getAsDouble()); }
    labelColor.ifPresent(v -> p.put("labelColor", byId.get(v.getId())));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    unselectedLabelColor.ifPresent(v -> p.put("unselectedLabelColor", byId.get(v.getId())));
    unselectedLabelStyle.ifPresent(v -> p.put("unselectedLabelStyle", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); java.util.function.Consumer<Integer> __h_onTap = onTap.get(); callbacks.put(__cb_onTap, (java.util.function.Consumer<Object>)(v -> __h_onTap.accept(((Number) v).intValue()))); }
    if (onHover != null) { p.put("onHover", nextCallbackId++); }
    if (onFocusChange != null) { p.put("onFocusChange", nextCallbackId++); }
    splashBorderRadius.ifPresent(v -> p.put("splashBorderRadius", byId.get(v.getId())));
    tabAlignment.ifPresent(v -> p.put("tabAlignment", v.ordinal()));
    indicatorAnimation.ifPresent(v -> p.put("indicatorAnimation", v.ordinal()));
    record(id, "tabBarSecondary", p);
    return id;
  }

  @Override
  public int tabBarViewTabBarView(List<Widget> children, Optional<DragStartBehavior> dragStartBehavior, OptionalDouble viewportFraction, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    if (viewportFraction.isPresent()) { p.put("viewportFraction", viewportFraction.getAsDouble()); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "tabBarViewTabBarView", p);
    return id;
  }

  @Override
  public int defaultTabControllerDefaultTabController(int length, OptionalInt initialIndex, Widget child, Optional<Duration> animationDuration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("length", length);
    if (initialIndex.isPresent()) { p.put("initialIndex", initialIndex.getAsInt()); }
    p.put("child", byId.get(child.getId()));
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    record(id, "defaultTabControllerDefaultTabController", p);
    return id;
  }

  @Override
  public int checkboxListTileCheckboxListTile(Optional<Boolean> value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<ShapeBorder> shape, Optional<BorderSide> side, Optional<Boolean> isError, Optional<Boolean> enabled, Optional<Color> tileColor, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<EdgeInsetsGeometry> contentPadding, Optional<Boolean> tristate, Optional<OutlinedBorder> checkboxShape, Optional<Color> selectedTileColor, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, Optional<String> checkboxSemanticLabel, OptionalDouble checkboxScaleFactor, Optional<ListTileTitleAlignment> titleAlignment, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    isError.ifPresent(v -> p.put("isError", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    tristate.ifPresent(v -> p.put("tristate", v));
    checkboxShape.ifPresent(v -> p.put("checkboxShape", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    checkboxSemanticLabel.ifPresent(v -> p.put("checkboxSemanticLabel", v));
    if (checkboxScaleFactor.isPresent()) { p.put("checkboxScaleFactor", checkboxScaleFactor.getAsDouble()); }
    titleAlignment.ifPresent(v -> p.put("titleAlignment", v.ordinal()));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "checkboxListTileCheckboxListTile", p);
    return id;
  }
  @Override
  public int checkboxListTileAdaptive(Optional<Boolean> value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<ShapeBorder> shape, Optional<BorderSide> side, Optional<Boolean> isError, Optional<Boolean> enabled, Optional<Color> tileColor, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<EdgeInsetsGeometry> contentPadding, Optional<Boolean> tristate, Optional<OutlinedBorder> checkboxShape, Optional<Color> selectedTileColor, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, Optional<String> checkboxSemanticLabel, OptionalDouble checkboxScaleFactor, Optional<ListTileTitleAlignment> titleAlignment, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    isError.ifPresent(v -> p.put("isError", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    tristate.ifPresent(v -> p.put("tristate", v));
    checkboxShape.ifPresent(v -> p.put("checkboxShape", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    checkboxSemanticLabel.ifPresent(v -> p.put("checkboxSemanticLabel", v));
    if (checkboxScaleFactor.isPresent()) { p.put("checkboxScaleFactor", checkboxScaleFactor.getAsDouble()); }
    titleAlignment.ifPresent(v -> p.put("titleAlignment", v.ordinal()));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "checkboxListTileAdaptive", p);
    return id;
  }

  @Override
  public int switchListTileSwitchListTile(boolean value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> activeThumbColor, Optional<Color> activeTrackColor, Optional<Color> inactiveThumbColor, Optional<Color> inactiveTrackColor, Optional<Color> thumbColor, Optional<Color> trackColor, Optional<Color> trackOutlineColor, Optional<Icon> thumbIcon, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Color> tileColor, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<EdgeInsetsGeometry> contentPadding, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<ShapeBorder> shape, Optional<Color> selectedTileColor, Optional<VisualDensity> visualDensity, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, Optional<Color> hoverColor, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    activeThumbColor.ifPresent(v -> p.put("activeThumbColor", byId.get(v.getId())));
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveThumbColor.ifPresent(v -> p.put("inactiveThumbColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "switchListTileSwitchListTile", p);
    return id;
  }
  @Override
  public int switchListTileAdaptive(boolean value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> activeThumbColor, Optional<Color> activeTrackColor, Optional<Color> inactiveThumbColor, Optional<Color> inactiveTrackColor, Optional<Color> thumbColor, Optional<Color> trackColor, Optional<Color> trackOutlineColor, Optional<Icon> thumbIcon, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Boolean> applyCupertinoTheme, Optional<Color> tileColor, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<EdgeInsetsGeometry> contentPadding, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<ShapeBorder> shape, Optional<Color> selectedTileColor, Optional<VisualDensity> visualDensity, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, Optional<Color> hoverColor, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    activeThumbColor.ifPresent(v -> p.put("activeThumbColor", byId.get(v.getId())));
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveThumbColor.ifPresent(v -> p.put("inactiveThumbColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    applyCupertinoTheme.ifPresent(v -> p.put("applyCupertinoTheme", v));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "switchListTileAdaptive", p);
    return id;
  }

  @Override
  public int badgeBadge(Optional<Color> backgroundColor, Optional<Color> textColor, OptionalDouble smallSize, OptionalDouble largeSize, Optional<TextStyle> textStyle, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, Optional<Offset> offset, Optional<Widget> label, Optional<Boolean> isLabelVisible, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    if (smallSize.isPresent()) { p.put("smallSize", smallSize.getAsDouble()); }
    if (largeSize.isPresent()) { p.put("largeSize", largeSize.getAsDouble()); }
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    label.ifPresent(v -> p.put("label", byId.get(v.getId())));
    isLabelVisible.ifPresent(v -> p.put("isLabelVisible", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "badgeBadge", p);
    return id;
  }
  @Override
  public int badgeCount(Optional<Color> backgroundColor, Optional<Color> textColor, OptionalDouble smallSize, OptionalDouble largeSize, Optional<TextStyle> textStyle, Optional<EdgeInsetsGeometry> padding, Optional<AlignmentGeometry> alignment, Optional<Offset> offset, int count, OptionalInt maxCount, Optional<Boolean> isLabelVisible, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    if (smallSize.isPresent()) { p.put("smallSize", smallSize.getAsDouble()); }
    if (largeSize.isPresent()) { p.put("largeSize", largeSize.getAsDouble()); }
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    p.put("count", count);
    if (maxCount.isPresent()) { p.put("maxCount", maxCount.getAsInt()); }
    isLabelVisible.ifPresent(v -> p.put("isLabelVisible", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "badgeCount", p);
    return id;
  }

  @Override
  public int selectableTextSelectableText(String data, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, OptionalDouble textScaleFactor, Optional<Boolean> showCursor, Optional<Boolean> autofocus, OptionalInt minLines, OptionalInt maxLines, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Color> cursorColor, Optional<Color> selectionColor, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> enableInteractiveSelection, Optional<Runnable> onTap, Optional<String> semanticsLabel, Optional<TextWidthBasis> textWidthBasis) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", data);
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    if (textScaleFactor.isPresent()) { p.put("textScaleFactor", textScaleFactor.getAsDouble()); }
    showCursor.ifPresent(v -> p.put("showCursor", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    record(id, "selectableTextSelectableText", p);
    return id;
  }
  @Override
  public int selectableTextRich(TextSpan textSpan, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, OptionalDouble textScaleFactor, Optional<Boolean> showCursor, Optional<Boolean> autofocus, OptionalInt minLines, OptionalInt maxLines, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Color> cursorColor, Optional<Color> selectionColor, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> enableInteractiveSelection, Optional<Runnable> onTap, Optional<String> semanticsLabel, Optional<TextWidthBasis> textWidthBasis) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("textSpan", byId.get(textSpan.getId()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    if (textScaleFactor.isPresent()) { p.put("textScaleFactor", textScaleFactor.getAsDouble()); }
    showCursor.ifPresent(v -> p.put("showCursor", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionColor.ifPresent(v -> p.put("selectionColor", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    textWidthBasis.ifPresent(v -> p.put("textWidthBasis", v.ordinal()));
    record(id, "selectableTextRich", p);
    return id;
  }

  @Override
  public int inkWellInkWell(Optional<Widget> child, Optional<Runnable> onTap, Optional<Runnable> onDoubleTap, Optional<Runnable> onLongPress, Optional<Runnable> onLongPressUp, Optional<Consumer<TapDownDetails>> onTapDown, Optional<Consumer<TapUpDetails>> onTapUp, Optional<Runnable> onTapCancel, Optional<Runnable> onSecondaryTap, Optional<Consumer<TapUpDetails>> onSecondaryTapUp, Optional<Consumer<TapDownDetails>> onSecondaryTapDown, Optional<Runnable> onSecondaryTapCancel, Optional<Consumer<Boolean>> onHighlightChanged, Optional<Consumer<Boolean>> onHover, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> overlayColor, Optional<Color> splashColor, OptionalDouble radius, Optional<BorderRadius> borderRadius, Optional<ShapeBorder> customBorder, Optional<Boolean> enableFeedback, Optional<Boolean> excludeFromSemantics, Optional<Boolean> canRequestFocus, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Duration> hoverDuration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onDoubleTap.isPresent()) { int __cb_onDoubleTap = nextCallbackId++; p.put("onDoubleTap", __cb_onDoubleTap); callbacks.put(__cb_onDoubleTap, onDoubleTap.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onLongPressUp.isPresent()) { int __cb_onLongPressUp = nextCallbackId++; p.put("onLongPressUp", __cb_onLongPressUp); callbacks.put(__cb_onLongPressUp, onLongPressUp.get()); }
    if (onTapDown != null) { p.put("onTapDown", nextCallbackId++); }
    if (onTapUp != null) { p.put("onTapUp", nextCallbackId++); }
    if (onTapCancel.isPresent()) { int __cb_onTapCancel = nextCallbackId++; p.put("onTapCancel", __cb_onTapCancel); callbacks.put(__cb_onTapCancel, onTapCancel.get()); }
    if (onSecondaryTap.isPresent()) { int __cb_onSecondaryTap = nextCallbackId++; p.put("onSecondaryTap", __cb_onSecondaryTap); callbacks.put(__cb_onSecondaryTap, onSecondaryTap.get()); }
    if (onSecondaryTapUp != null) { p.put("onSecondaryTapUp", nextCallbackId++); }
    if (onSecondaryTapDown != null) { p.put("onSecondaryTapDown", nextCallbackId++); }
    if (onSecondaryTapCancel.isPresent()) { int __cb_onSecondaryTapCancel = nextCallbackId++; p.put("onSecondaryTapCancel", __cb_onSecondaryTapCancel); callbacks.put(__cb_onSecondaryTapCancel, onSecondaryTapCancel.get()); }
    if (onHighlightChanged.isPresent()) { int __cb_onHighlightChanged = nextCallbackId++; p.put("onHighlightChanged", __cb_onHighlightChanged); java.util.function.Consumer<Boolean> __h_onHighlightChanged = onHighlightChanged.get(); callbacks.put(__cb_onHighlightChanged, (java.util.function.Consumer<Object>)(v -> __h_onHighlightChanged.accept((Boolean) v))); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    if (radius.isPresent()) { p.put("radius", radius.getAsDouble()); }
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    customBorder.ifPresent(v -> p.put("customBorder", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    canRequestFocus.ifPresent(v -> p.put("canRequestFocus", v));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    hoverDuration.ifPresent(v -> p.put("hoverDuration", byId.get(v.getId())));
    record(id, "inkWellInkWell", p);
    return id;
  }

  @Override
  public int inkResponseInkResponse(Optional<Widget> child, Optional<Runnable> onTap, Optional<Consumer<TapDownDetails>> onTapDown, Optional<Consumer<TapUpDetails>> onTapUp, Optional<Runnable> onTapCancel, Optional<Runnable> onDoubleTap, Optional<Runnable> onLongPress, Optional<Runnable> onLongPressUp, Optional<Runnable> onSecondaryTap, Optional<Consumer<TapUpDetails>> onSecondaryTapUp, Optional<Consumer<TapDownDetails>> onSecondaryTapDown, Optional<Runnable> onSecondaryTapCancel, Optional<Consumer<Boolean>> onHighlightChanged, Optional<Consumer<Boolean>> onHover, Optional<Boolean> containedInkWell, Optional<BoxShape> highlightShape, OptionalDouble radius, Optional<BorderRadius> borderRadius, Optional<ShapeBorder> customBorder, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> overlayColor, Optional<Color> splashColor, Optional<Boolean> enableFeedback, Optional<Boolean> excludeFromSemantics, Optional<Boolean> canRequestFocus, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Duration> hoverDuration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onTapDown != null) { p.put("onTapDown", nextCallbackId++); }
    if (onTapUp != null) { p.put("onTapUp", nextCallbackId++); }
    if (onTapCancel.isPresent()) { int __cb_onTapCancel = nextCallbackId++; p.put("onTapCancel", __cb_onTapCancel); callbacks.put(__cb_onTapCancel, onTapCancel.get()); }
    if (onDoubleTap.isPresent()) { int __cb_onDoubleTap = nextCallbackId++; p.put("onDoubleTap", __cb_onDoubleTap); callbacks.put(__cb_onDoubleTap, onDoubleTap.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onLongPressUp.isPresent()) { int __cb_onLongPressUp = nextCallbackId++; p.put("onLongPressUp", __cb_onLongPressUp); callbacks.put(__cb_onLongPressUp, onLongPressUp.get()); }
    if (onSecondaryTap.isPresent()) { int __cb_onSecondaryTap = nextCallbackId++; p.put("onSecondaryTap", __cb_onSecondaryTap); callbacks.put(__cb_onSecondaryTap, onSecondaryTap.get()); }
    if (onSecondaryTapUp != null) { p.put("onSecondaryTapUp", nextCallbackId++); }
    if (onSecondaryTapDown != null) { p.put("onSecondaryTapDown", nextCallbackId++); }
    if (onSecondaryTapCancel.isPresent()) { int __cb_onSecondaryTapCancel = nextCallbackId++; p.put("onSecondaryTapCancel", __cb_onSecondaryTapCancel); callbacks.put(__cb_onSecondaryTapCancel, onSecondaryTapCancel.get()); }
    if (onHighlightChanged.isPresent()) { int __cb_onHighlightChanged = nextCallbackId++; p.put("onHighlightChanged", __cb_onHighlightChanged); java.util.function.Consumer<Boolean> __h_onHighlightChanged = onHighlightChanged.get(); callbacks.put(__cb_onHighlightChanged, (java.util.function.Consumer<Object>)(v -> __h_onHighlightChanged.accept((Boolean) v))); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    containedInkWell.ifPresent(v -> p.put("containedInkWell", v));
    highlightShape.ifPresent(v -> p.put("highlightShape", v.ordinal()));
    if (radius.isPresent()) { p.put("radius", radius.getAsDouble()); }
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    customBorder.ifPresent(v -> p.put("customBorder", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    canRequestFocus.ifPresent(v -> p.put("canRequestFocus", v));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    hoverDuration.ifPresent(v -> p.put("hoverDuration", byId.get(v.getId())));
    record(id, "inkResponseInkResponse", p);
    return id;
  }

  @Override
  public int dataTableDataTable(List<DataColumn> columns, OptionalInt sortColumnIndex, Optional<Boolean> sortAscending, Optional<Consumer<Boolean>> onSelectAll, Optional<Decoration> decoration, Optional<Color> dataRowColor, OptionalDouble dataRowHeight, OptionalDouble dataRowMinHeight, OptionalDouble dataRowMaxHeight, Optional<TextStyle> dataTextStyle, Optional<Color> headingRowColor, OptionalDouble headingRowHeight, Optional<TextStyle> headingTextStyle, OptionalDouble horizontalMargin, OptionalDouble columnSpacing, Optional<Boolean> showCheckboxColumn, Optional<Boolean> showBottomBorder, OptionalDouble dividerThickness, List<DataRow> rows, OptionalDouble checkboxHorizontalMargin, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("columns", columns.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (sortColumnIndex.isPresent()) { p.put("sortColumnIndex", sortColumnIndex.getAsInt()); }
    sortAscending.ifPresent(v -> p.put("sortAscending", v));
    if (onSelectAll.isPresent()) { int __cb_onSelectAll = nextCallbackId++; p.put("onSelectAll", __cb_onSelectAll); java.util.function.Consumer<Boolean> __h_onSelectAll = onSelectAll.get(); callbacks.put(__cb_onSelectAll, (java.util.function.Consumer<Object>)(v -> __h_onSelectAll.accept((Boolean) v))); }
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    dataRowColor.ifPresent(v -> p.put("dataRowColor", byId.get(v.getId())));
    if (dataRowHeight.isPresent()) { p.put("dataRowHeight", dataRowHeight.getAsDouble()); }
    if (dataRowMinHeight.isPresent()) { p.put("dataRowMinHeight", dataRowMinHeight.getAsDouble()); }
    if (dataRowMaxHeight.isPresent()) { p.put("dataRowMaxHeight", dataRowMaxHeight.getAsDouble()); }
    dataTextStyle.ifPresent(v -> p.put("dataTextStyle", byId.get(v.getId())));
    headingRowColor.ifPresent(v -> p.put("headingRowColor", byId.get(v.getId())));
    if (headingRowHeight.isPresent()) { p.put("headingRowHeight", headingRowHeight.getAsDouble()); }
    headingTextStyle.ifPresent(v -> p.put("headingTextStyle", byId.get(v.getId())));
    if (horizontalMargin.isPresent()) { p.put("horizontalMargin", horizontalMargin.getAsDouble()); }
    if (columnSpacing.isPresent()) { p.put("columnSpacing", columnSpacing.getAsDouble()); }
    showCheckboxColumn.ifPresent(v -> p.put("showCheckboxColumn", v));
    showBottomBorder.ifPresent(v -> p.put("showBottomBorder", v));
    if (dividerThickness.isPresent()) { p.put("dividerThickness", dividerThickness.getAsDouble()); }
    p.put("rows", rows.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (checkboxHorizontalMargin.isPresent()) { p.put("checkboxHorizontalMargin", checkboxHorizontalMargin.getAsDouble()); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "dataTableDataTable", p);
    return id;
  }

  @Override
  public int dataColumnDataColumn(Widget label, Optional<String> tooltip, Optional<Boolean> numeric, Optional<BiConsumer<Integer, Boolean>> onSort, Optional<MainAxisAlignment> headingRowAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("label", byId.get(label.getId()));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    numeric.ifPresent(v -> p.put("numeric", v));
    if (onSort != null) { p.put("onSort", nextCallbackId++); }
    headingRowAlignment.ifPresent(v -> p.put("headingRowAlignment", v.ordinal()));
    record(id, "dataColumnDataColumn", p);
    return id;
  }

  @Override
  public int dataRowDataRow(Optional<Boolean> selected, Optional<Consumer<Boolean>> onSelectChanged, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Color> color, List<DataCell> cells) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    selected.ifPresent(v -> p.put("selected", v));
    if (onSelectChanged.isPresent()) { int __cb_onSelectChanged = nextCallbackId++; p.put("onSelectChanged", __cb_onSelectChanged); java.util.function.Consumer<Boolean> __h_onSelectChanged = onSelectChanged.get(); callbacks.put(__cb_onSelectChanged, (java.util.function.Consumer<Object>)(v -> __h_onSelectChanged.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    p.put("cells", cells.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "dataRowDataRow", p);
    return id;
  }
  @Override
  public int dataRowByIndex(OptionalInt index, Optional<Boolean> selected, Optional<Consumer<Boolean>> onSelectChanged, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHover, Optional<Color> color, List<DataCell> cells) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (index.isPresent()) { p.put("index", index.getAsInt()); }
    selected.ifPresent(v -> p.put("selected", v));
    if (onSelectChanged.isPresent()) { int __cb_onSelectChanged = nextCallbackId++; p.put("onSelectChanged", __cb_onSelectChanged); java.util.function.Consumer<Boolean> __h_onSelectChanged = onSelectChanged.get(); callbacks.put(__cb_onSelectChanged, (java.util.function.Consumer<Object>)(v -> __h_onSelectChanged.accept((Boolean) v))); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    p.put("cells", cells.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "dataRowByIndex", p);
    return id;
  }

  @Override
  public int dataCellDataCell(Widget child, Optional<Boolean> placeholder, Optional<Boolean> showEditIcon, Optional<Runnable> onTap, Optional<Runnable> onLongPress, Optional<Consumer<TapDownDetails>> onTapDown, Optional<Runnable> onDoubleTap, Optional<Runnable> onTapCancel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    placeholder.ifPresent(v -> p.put("placeholder", v));
    showEditIcon.ifPresent(v -> p.put("showEditIcon", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onTapDown != null) { p.put("onTapDown", nextCallbackId++); }
    if (onDoubleTap.isPresent()) { int __cb_onDoubleTap = nextCallbackId++; p.put("onDoubleTap", __cb_onDoubleTap); callbacks.put(__cb_onDoubleTap, onDoubleTap.get()); }
    if (onTapCancel.isPresent()) { int __cb_onTapCancel = nextCallbackId++; p.put("onTapCancel", __cb_onTapCancel); callbacks.put(__cb_onTapCancel, onTapCancel.get()); }
    record(id, "dataCellDataCell", p);
    return id;
  }

  @Override
  public <T> int dropdownMenuEntryDropdownMenuEntry(NativeObj value, String label, Optional<Widget> labelWidget, Optional<Widget> leadingIcon, Optional<Widget> trailingIcon, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("label", label);
    labelWidget.ifPresent(v -> p.put("labelWidget", byId.get(v.getId())));
    leadingIcon.ifPresent(v -> p.put("leadingIcon", byId.get(v.getId())));
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "dropdownMenuEntryDropdownMenuEntry", p);
    return id;
  }

  @Override
  public <T> int dropdownMenuItemDropdownMenuItem(Optional<Runnable> onTap, Optional<NativeObj> value, Optional<Boolean> enabled, Optional<AlignmentGeometry> alignment, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    p.put("value", value);
    enabled.ifPresent(v -> p.put("enabled", v));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "dropdownMenuItemDropdownMenuItem", p);
    return id;
  }

  @Override
  public <T> int dropdownButtonDropdownButton(Optional<List<DropdownMenuItem>> items, Optional<Function<BuildContext, List<Widget>>> selectedItemBuilder, Optional<NativeObj> value, Optional<Widget> hint, Optional<Widget> disabledHint, Optional<Consumer<NativeObj>> onChanged, Optional<Runnable> onTap, OptionalInt elevation, Optional<TextStyle> style, Optional<Widget> underline, Optional<Widget> icon, Optional<Color> iconDisabledColor, Optional<Color> iconEnabledColor, OptionalDouble iconSize, Optional<Boolean> isDense, Optional<Boolean> isExpanded, OptionalDouble itemHeight, OptionalDouble menuWidth, Optional<Color> focusColor, Optional<Boolean> autofocus, Optional<Color> dropdownColor, OptionalDouble menuMaxHeight, Optional<Boolean> enableFeedback, Optional<AlignmentGeometry> alignment, Optional<BorderRadius> borderRadius, Optional<EdgeInsetsGeometry> padding, Optional<Boolean> barrierDismissible) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    items.ifPresent(v -> p.put("items", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (selectedItemBuilder != null) { p.put("selectedItemBuilder", nextCallbackId++); }
    p.put("value", value);
    hint.ifPresent(v -> p.put("hint", byId.get(v.getId())));
    disabledHint.ifPresent(v -> p.put("disabledHint", byId.get(v.getId())));
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsInt()); }
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    underline.ifPresent(v -> p.put("underline", byId.get(v.getId())));
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    iconDisabledColor.ifPresent(v -> p.put("iconDisabledColor", byId.get(v.getId())));
    iconEnabledColor.ifPresent(v -> p.put("iconEnabledColor", byId.get(v.getId())));
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    isDense.ifPresent(v -> p.put("isDense", v));
    isExpanded.ifPresent(v -> p.put("isExpanded", v));
    if (itemHeight.isPresent()) { p.put("itemHeight", itemHeight.getAsDouble()); }
    if (menuWidth.isPresent()) { p.put("menuWidth", menuWidth.getAsDouble()); }
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    dropdownColor.ifPresent(v -> p.put("dropdownColor", byId.get(v.getId())));
    if (menuMaxHeight.isPresent()) { p.put("menuMaxHeight", menuMaxHeight.getAsDouble()); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    barrierDismissible.ifPresent(v -> p.put("barrierDismissible", v));
    record(id, "dropdownButtonDropdownButton", p);
    return id;
  }

  @Override
  public <T> int radioRadio(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<Boolean> enabled, Optional<Color> backgroundColor, Optional<BorderSide> side, OptionalDouble innerRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (innerRadius.isPresent()) { p.put("innerRadius", innerRadius.getAsDouble()); }
    record(id, "radioRadio", p);
    return id;
  }
  @Override
  public <T> int radioAdaptive(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<VisualDensity> visualDensity, Optional<Boolean> autofocus, Optional<Boolean> useCupertinoCheckmarkStyle, Optional<Boolean> enabled, Optional<Color> backgroundColor, Optional<BorderSide> side, OptionalDouble innerRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    useCupertinoCheckmarkStyle.ifPresent(v -> p.put("useCupertinoCheckmarkStyle", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    if (innerRadius.isPresent()) { p.put("innerRadius", innerRadius.getAsDouble()); }
    record(id, "radioAdaptive", p);
    return id;
  }

  @Override
  public <T> int radioListTileRadioListTile(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<Boolean> autofocus, Optional<EdgeInsetsGeometry> contentPadding, Optional<ShapeBorder> shape, Optional<Color> tileColor, Optional<Color> selectedTileColor, Optional<VisualDensity> visualDensity, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, OptionalDouble radioScaleFactor, Optional<ListTileTitleAlignment> titleAlignment, Optional<Boolean> enabled, Optional<Boolean> internalAddSemanticForOnTap, Optional<Color> radioBackgroundColor, Optional<BorderSide> radioSide, OptionalDouble radioInnerRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    if (radioScaleFactor.isPresent()) { p.put("radioScaleFactor", radioScaleFactor.getAsDouble()); }
    titleAlignment.ifPresent(v -> p.put("titleAlignment", v.ordinal()));
    enabled.ifPresent(v -> p.put("enabled", v));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    radioBackgroundColor.ifPresent(v -> p.put("radioBackgroundColor", byId.get(v.getId())));
    radioSide.ifPresent(v -> p.put("radioSide", byId.get(v.getId())));
    if (radioInnerRadius.isPresent()) { p.put("radioInnerRadius", radioInnerRadius.getAsDouble()); }
    record(id, "radioListTileRadioListTile", p);
    return id;
  }
  @Override
  public <T> int radioListTileAdaptive(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Color> activeColor, Optional<Color> fillColor, Optional<Color> hoverColor, Optional<Color> overlayColor, OptionalDouble splashRadius, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Widget> title, Optional<Widget> subtitle, Optional<Boolean> isThreeLine, Optional<Boolean> dense, Optional<Widget> secondary, Optional<Boolean> selected, Optional<ListTileControlAffinity> controlAffinity, Optional<Boolean> autofocus, Optional<EdgeInsetsGeometry> contentPadding, Optional<ShapeBorder> shape, Optional<Color> tileColor, Optional<Color> selectedTileColor, Optional<VisualDensity> visualDensity, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> enableFeedback, OptionalDouble horizontalTitleGap, OptionalDouble minVerticalPadding, OptionalDouble minLeadingWidth, OptionalDouble minTileHeight, OptionalDouble radioScaleFactor, Optional<Boolean> enabled, Optional<Boolean> useCupertinoCheckmarkStyle, Optional<ListTileTitleAlignment> titleAlignment, Optional<Boolean> internalAddSemanticForOnTap, Optional<Color> radioBackgroundColor, Optional<BorderSide> radioSide, OptionalDouble radioInnerRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    isThreeLine.ifPresent(v -> p.put("isThreeLine", v));
    dense.ifPresent(v -> p.put("dense", v));
    secondary.ifPresent(v -> p.put("secondary", byId.get(v.getId())));
    selected.ifPresent(v -> p.put("selected", v));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    tileColor.ifPresent(v -> p.put("tileColor", byId.get(v.getId())));
    selectedTileColor.ifPresent(v -> p.put("selectedTileColor", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    if (horizontalTitleGap.isPresent()) { p.put("horizontalTitleGap", horizontalTitleGap.getAsDouble()); }
    if (minVerticalPadding.isPresent()) { p.put("minVerticalPadding", minVerticalPadding.getAsDouble()); }
    if (minLeadingWidth.isPresent()) { p.put("minLeadingWidth", minLeadingWidth.getAsDouble()); }
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    if (radioScaleFactor.isPresent()) { p.put("radioScaleFactor", radioScaleFactor.getAsDouble()); }
    enabled.ifPresent(v -> p.put("enabled", v));
    useCupertinoCheckmarkStyle.ifPresent(v -> p.put("useCupertinoCheckmarkStyle", v));
    titleAlignment.ifPresent(v -> p.put("titleAlignment", v.ordinal()));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    radioBackgroundColor.ifPresent(v -> p.put("radioBackgroundColor", byId.get(v.getId())));
    radioSide.ifPresent(v -> p.put("radioSide", byId.get(v.getId())));
    if (radioInnerRadius.isPresent()) { p.put("radioInnerRadius", radioInnerRadius.getAsDouble()); }
    record(id, "radioListTileAdaptive", p);
    return id;
  }

  @Override
  public int expansionTileExpansionTile(Optional<Widget> leading, Widget title, Optional<Widget> subtitle, Optional<Consumer<Boolean>> onExpansionChanged, Optional<List<Widget>> children, Optional<Widget> trailing, Optional<Boolean> showTrailingIcon, Optional<Boolean> initiallyExpanded, Optional<Boolean> maintainState, Optional<EdgeInsetsGeometry> tilePadding, Optional<CrossAxisAlignment> expandedCrossAxisAlignment, Optional<AlignmentGeometry> expandedAlignment, Optional<EdgeInsetsGeometry> childrenPadding, Optional<Color> backgroundColor, Optional<Color> collapsedBackgroundColor, Optional<Color> textColor, Optional<Color> collapsedTextColor, Optional<Color> iconColor, Optional<Color> collapsedIconColor, Optional<ShapeBorder> shape, Optional<ShapeBorder> collapsedShape, Optional<Clip> clipBehavior, Optional<ListTileControlAffinity> controlAffinity, Optional<Boolean> dense, Optional<Color> splashColor, Optional<VisualDensity> visualDensity, OptionalDouble minTileHeight, Optional<Boolean> enableFeedback, Optional<Boolean> enabled, Optional<Boolean> internalAddSemanticForOnTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    p.put("title", byId.get(title.getId()));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    if (onExpansionChanged.isPresent()) { int __cb_onExpansionChanged = nextCallbackId++; p.put("onExpansionChanged", __cb_onExpansionChanged); java.util.function.Consumer<Boolean> __h_onExpansionChanged = onExpansionChanged.get(); callbacks.put(__cb_onExpansionChanged, (java.util.function.Consumer<Object>)(v -> __h_onExpansionChanged.accept((Boolean) v))); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    showTrailingIcon.ifPresent(v -> p.put("showTrailingIcon", v));
    initiallyExpanded.ifPresent(v -> p.put("initiallyExpanded", v));
    maintainState.ifPresent(v -> p.put("maintainState", v));
    tilePadding.ifPresent(v -> p.put("tilePadding", byId.get(v.getId())));
    expandedCrossAxisAlignment.ifPresent(v -> p.put("expandedCrossAxisAlignment", v.ordinal()));
    expandedAlignment.ifPresent(v -> p.put("expandedAlignment", byId.get(v.getId())));
    childrenPadding.ifPresent(v -> p.put("childrenPadding", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    collapsedBackgroundColor.ifPresent(v -> p.put("collapsedBackgroundColor", byId.get(v.getId())));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    collapsedTextColor.ifPresent(v -> p.put("collapsedTextColor", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    collapsedIconColor.ifPresent(v -> p.put("collapsedIconColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    collapsedShape.ifPresent(v -> p.put("collapsedShape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    controlAffinity.ifPresent(v -> p.put("controlAffinity", v.ordinal()));
    dense.ifPresent(v -> p.put("dense", v));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    if (minTileHeight.isPresent()) { p.put("minTileHeight", minTileHeight.getAsDouble()); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    internalAddSemanticForOnTap.ifPresent(v -> p.put("internalAddSemanticForOnTap", v));
    record(id, "expansionTileExpansionTile", p);
    return id;
  }

  @Override
  public int expansionPanelExpansionPanel(BiFunction<BuildContext, Boolean, Widget> headerBuilder, Widget body, Optional<Boolean> isExpanded, Optional<Boolean> canTapOnHeader, Optional<Color> backgroundColor, Optional<Color> splashColor, Optional<Color> highlightColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("headerBuilder", nextCallbackId++);
    p.put("body", byId.get(body.getId()));
    isExpanded.ifPresent(v -> p.put("isExpanded", v));
    canTapOnHeader.ifPresent(v -> p.put("canTapOnHeader", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    record(id, "expansionPanelExpansionPanel", p);
    return id;
  }

  @Override
  public int expansionPanelListExpansionPanelList(Optional<List<ExpansionPanel>> children, Optional<BiConsumer<Integer, Boolean>> expansionCallback, Optional<Duration> animationDuration, Optional<Color> dividerColor, OptionalDouble elevation, Optional<Color> expandIconColor, OptionalDouble materialGapSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (expansionCallback != null) { p.put("expansionCallback", nextCallbackId++); }
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    expandIconColor.ifPresent(v -> p.put("expandIconColor", byId.get(v.getId())));
    if (materialGapSize.isPresent()) { p.put("materialGapSize", materialGapSize.getAsDouble()); }
    record(id, "expansionPanelListExpansionPanelList", p);
    return id;
  }
  @Override
  public int expansionPanelListRadio(Optional<List<ExpansionPanel>> children, Optional<BiConsumer<Integer, Boolean>> expansionCallback, Optional<Duration> animationDuration, Optional<NativeObj> initialOpenPanelValue, Optional<Color> dividerColor, OptionalDouble elevation, Optional<Color> expandIconColor, OptionalDouble materialGapSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (expansionCallback != null) { p.put("expansionCallback", nextCallbackId++); }
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    initialOpenPanelValue.ifPresent(v -> p.put("initialOpenPanelValue", byId.get(v.getId())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    expandIconColor.ifPresent(v -> p.put("expandIconColor", byId.get(v.getId())));
    if (materialGapSize.isPresent()) { p.put("materialGapSize", materialGapSize.getAsDouble()); }
    record(id, "expansionPanelListRadio", p);
    return id;
  }

  @Override
  public int expansionPanelRadioExpansionPanelRadio(NativeObj value, BiFunction<BuildContext, Boolean, Widget> headerBuilder, Widget body, Optional<Boolean> canTapOnHeader, Optional<Color> backgroundColor, Optional<Color> splashColor, Optional<Color> highlightColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", byId.get(value.getId()));
    p.put("headerBuilder", nextCallbackId++);
    p.put("body", byId.get(body.getId()));
    canTapOnHeader.ifPresent(v -> p.put("canTapOnHeader", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    record(id, "expansionPanelRadioExpansionPanelRadio", p);
    return id;
  }

  @Override
  public int navigationRailNavigationRail(Optional<Color> backgroundColor, Optional<Boolean> extended, Optional<Widget> leading, Optional<Widget> trailing, List<NavigationRailDestination> destinations, OptionalInt selectedIndex, Optional<Consumer<Integer>> onDestinationSelected, OptionalDouble elevation, OptionalDouble groupAlignment, Optional<NavigationRailLabelType> labelType, Optional<TextStyle> unselectedLabelTextStyle, Optional<TextStyle> selectedLabelTextStyle, Optional<IconThemeData> unselectedIconTheme, Optional<IconThemeData> selectedIconTheme, OptionalDouble minWidth, OptionalDouble minExtendedWidth, Optional<Boolean> useIndicator, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, Optional<Boolean> leadingAtTop, Optional<Boolean> trailingAtBottom, Optional<Boolean> scrollable, Optional<MainAxisAlignment> mainAxisAlignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    extended.ifPresent(v -> p.put("extended", v));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    p.put("destinations", destinations.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (selectedIndex.isPresent()) { p.put("selectedIndex", selectedIndex.getAsInt()); }
    if (onDestinationSelected.isPresent()) { int __cb_onDestinationSelected = nextCallbackId++; p.put("onDestinationSelected", __cb_onDestinationSelected); java.util.function.Consumer<Integer> __h_onDestinationSelected = onDestinationSelected.get(); callbacks.put(__cb_onDestinationSelected, (java.util.function.Consumer<Object>)(v -> __h_onDestinationSelected.accept(((Number) v).intValue()))); }
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (groupAlignment.isPresent()) { p.put("groupAlignment", groupAlignment.getAsDouble()); }
    labelType.ifPresent(v -> p.put("labelType", v.ordinal()));
    unselectedLabelTextStyle.ifPresent(v -> p.put("unselectedLabelTextStyle", byId.get(v.getId())));
    selectedLabelTextStyle.ifPresent(v -> p.put("selectedLabelTextStyle", byId.get(v.getId())));
    unselectedIconTheme.ifPresent(v -> p.put("unselectedIconTheme", byId.get(v.getId())));
    selectedIconTheme.ifPresent(v -> p.put("selectedIconTheme", byId.get(v.getId())));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (minExtendedWidth.isPresent()) { p.put("minExtendedWidth", minExtendedWidth.getAsDouble()); }
    useIndicator.ifPresent(v -> p.put("useIndicator", v));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    leadingAtTop.ifPresent(v -> p.put("leadingAtTop", v));
    trailingAtBottom.ifPresent(v -> p.put("trailingAtBottom", v));
    scrollable.ifPresent(v -> p.put("scrollable", v));
    mainAxisAlignment.ifPresent(v -> p.put("mainAxisAlignment", v.ordinal()));
    record(id, "navigationRailNavigationRail", p);
    return id;
  }
  @Override
  public int navigationRailExtendedAnimation(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "navigationRailExtendedAnimation", p);
    return id;
  }

  @Override
  public int navigationRailDestinationNavigationRailDestination(Widget icon, Optional<Widget> selectedIcon, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, Widget label, Optional<EdgeInsetsGeometry> padding, Optional<Boolean> disabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("icon", byId.get(icon.getId()));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    disabled.ifPresent(v -> p.put("disabled", v));
    record(id, "navigationRailDestinationNavigationRailDestination", p);
    return id;
  }

  @Override
  public int navigationBarNavigationBar(Optional<Duration> animationDuration, OptionalInt selectedIndex, List<Widget> destinations, Optional<Consumer<Integer>> onDestinationSelected, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, OptionalDouble height, Optional<NavigationDestinationLabelBehavior> labelBehavior, Optional<Color> overlayColor, Optional<TextStyle> labelTextStyle, Optional<EdgeInsetsGeometry> labelPadding, Optional<Boolean> maintainBottomViewPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    if (selectedIndex.isPresent()) { p.put("selectedIndex", selectedIndex.getAsInt()); }
    p.put("destinations", destinations.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (onDestinationSelected.isPresent()) { int __cb_onDestinationSelected = nextCallbackId++; p.put("onDestinationSelected", __cb_onDestinationSelected); java.util.function.Consumer<Integer> __h_onDestinationSelected = onDestinationSelected.get(); callbacks.put(__cb_onDestinationSelected, (java.util.function.Consumer<Object>)(v -> __h_onDestinationSelected.accept(((Number) v).intValue()))); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    labelBehavior.ifPresent(v -> p.put("labelBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    maintainBottomViewPadding.ifPresent(v -> p.put("maintainBottomViewPadding", v));
    record(id, "navigationBarNavigationBar", p);
    return id;
  }

  @Override
  public int navigationDestinationNavigationDestination(Widget icon, Optional<Widget> selectedIcon, String label, Optional<String> tooltip, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("icon", byId.get(icon.getId()));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("label", label);
    tooltip.ifPresent(v -> p.put("tooltip", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "navigationDestinationNavigationDestination", p);
    return id;
  }

  @Override
  public int navigationDrawerNavigationDrawer(List<Widget> children, Optional<Widget> header, Optional<Widget> footer, Optional<Color> backgroundColor, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, OptionalDouble elevation, Optional<Color> indicatorColor, Optional<ShapeBorder> indicatorShape, Optional<Consumer<Integer>> onDestinationSelected, OptionalInt selectedIndex, Optional<EdgeInsetsGeometry> tilePadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorShape.ifPresent(v -> p.put("indicatorShape", byId.get(v.getId())));
    if (onDestinationSelected.isPresent()) { int __cb_onDestinationSelected = nextCallbackId++; p.put("onDestinationSelected", __cb_onDestinationSelected); java.util.function.Consumer<Integer> __h_onDestinationSelected = onDestinationSelected.get(); callbacks.put(__cb_onDestinationSelected, (java.util.function.Consumer<Object>)(v -> __h_onDestinationSelected.accept(((Number) v).intValue()))); }
    if (selectedIndex.isPresent()) { p.put("selectedIndex", selectedIndex.getAsInt()); }
    tilePadding.ifPresent(v -> p.put("tilePadding", byId.get(v.getId())));
    record(id, "navigationDrawerNavigationDrawer", p);
    return id;
  }

  @Override
  public int navigationDrawerDestinationNavigationDrawerDestination(Optional<Color> backgroundColor, Widget icon, Optional<Widget> selectedIcon, Widget label, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    p.put("icon", byId.get(icon.getId()));
    selectedIcon.ifPresent(v -> p.put("selectedIcon", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "navigationDrawerDestinationNavigationDrawerDestination", p);
    return id;
  }

  @Override
  public <T> int popupMenuButtonPopupMenuButton(Function<BuildContext, List<PopupMenuEntry>> itemBuilder, Optional<NativeObj> initialValue, Optional<Runnable> onOpened, Optional<Consumer<NativeObj>> onSelected, Optional<Runnable> onCanceled, Optional<String> tooltip, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<EdgeInsetsGeometry> padding, Optional<EdgeInsetsGeometry> menuPadding, Optional<Widget> child, Optional<BorderRadius> borderRadius, OptionalDouble splashRadius, Optional<Widget> icon, OptionalDouble iconSize, Optional<Offset> offset, Optional<Boolean> enabled, Optional<ShapeBorder> shape, Optional<Color> color, Optional<Color> iconColor, Optional<Boolean> enableFeedback, Optional<BoxConstraints> constraints, Optional<PopupMenuPosition> position, Optional<Clip> clipBehavior, Optional<Boolean> useRootNavigator, Optional<Boolean> requestFocus) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("itemBuilder", nextCallbackId++);
    p.put("initialValue", initialValue);
    if (onOpened.isPresent()) { int __cb_onOpened = nextCallbackId++; p.put("onOpened", __cb_onOpened); callbacks.put(__cb_onOpened, onOpened.get()); }
    if (onSelected != null) { p.put("onSelected", nextCallbackId++); }
    if (onCanceled.isPresent()) { int __cb_onCanceled = nextCallbackId++; p.put("onCanceled", __cb_onCanceled); callbacks.put(__cb_onCanceled, onCanceled.get()); }
    tooltip.ifPresent(v -> p.put("tooltip", v));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    menuPadding.ifPresent(v -> p.put("menuPadding", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    if (splashRadius.isPresent()) { p.put("splashRadius", splashRadius.getAsDouble()); }
    icon.ifPresent(v -> p.put("icon", byId.get(v.getId())));
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    offset.ifPresent(v -> p.put("offset", byId.get(v.getId())));
    enabled.ifPresent(v -> p.put("enabled", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    position.ifPresent(v -> p.put("position", v.ordinal()));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    useRootNavigator.ifPresent(v -> p.put("useRootNavigator", v));
    requestFocus.ifPresent(v -> p.put("requestFocus", v));
    record(id, "popupMenuButtonPopupMenuButton", p);
    return id;
  }

  @Override
  public <T> int popupMenuItemPopupMenuItem(Optional<NativeObj> value, Optional<Runnable> onTap, Optional<Boolean> enabled, OptionalDouble height, Optional<EdgeInsets> padding, Optional<TextStyle> textStyle, Optional<TextStyle> labelTextStyle, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    enabled.ifPresent(v -> p.put("enabled", v));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "popupMenuItemPopupMenuItem", p);
    return id;
  }

  @Override
  public int popupMenuDividerPopupMenuDivider(OptionalDouble height, OptionalDouble thickness, OptionalDouble indent, OptionalDouble endIndent, Optional<BorderRadiusGeometry> radius, Optional<Color> color) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    if (indent.isPresent()) { p.put("indent", indent.getAsDouble()); }
    if (endIndent.isPresent()) { p.put("endIndent", endIndent.getAsDouble()); }
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    record(id, "popupMenuDividerPopupMenuDivider", p);
    return id;
  }

  @Override
  public <T> int checkedPopupMenuItemCheckedPopupMenuItem(Optional<NativeObj> value, Optional<Boolean> checked, Optional<Boolean> enabled, Optional<EdgeInsets> padding, OptionalDouble height, Optional<TextStyle> labelTextStyle, Optional<Widget> child, Optional<Runnable> onTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    checked.ifPresent(v -> p.put("checked", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    labelTextStyle.ifPresent(v -> p.put("labelTextStyle", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    record(id, "checkedPopupMenuItemCheckedPopupMenuItem", p);
    return id;
  }

  @Override
  public int circleAvatarCircleAvatar(Optional<Widget> child, Optional<Color> backgroundColor, Optional<Color> foregroundColor, OptionalDouble radius, OptionalDouble minRadius, OptionalDouble maxRadius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    if (radius.isPresent()) { p.put("radius", radius.getAsDouble()); }
    if (minRadius.isPresent()) { p.put("minRadius", minRadius.getAsDouble()); }
    if (maxRadius.isPresent()) { p.put("maxRadius", maxRadius.getAsDouble()); }
    record(id, "circleAvatarCircleAvatar", p);
    return id;
  }

  @Override
  public int scrollbarScrollbar(Widget child, Optional<Boolean> thumbVisibility, Optional<Boolean> trackVisibility, OptionalDouble thickness, Optional<Radius> radius, Optional<Boolean> interactive, Optional<ScrollbarOrientation> scrollbarOrientation) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    thumbVisibility.ifPresent(v -> p.put("thumbVisibility", v));
    trackVisibility.ifPresent(v -> p.put("trackVisibility", v));
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    interactive.ifPresent(v -> p.put("interactive", v));
    scrollbarOrientation.ifPresent(v -> p.put("scrollbarOrientation", v.ordinal()));
    record(id, "scrollbarScrollbar", p);
    return id;
  }

  @Override
  public int menuBarMenuBar(Optional<Clip> clipBehavior, List<Widget> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "menuBarMenuBar", p);
    return id;
  }

  @Override
  public int menuAnchorMenuAnchor(Optional<Offset> alignmentOffset, Optional<EdgeInsetsGeometry> reservedPadding, Optional<Clip> clipBehavior, Optional<Boolean> anchorTapClosesMenu, Optional<Boolean> consumeOutsideTap, Optional<Runnable> onOpen, Optional<Runnable> onClose, Optional<Boolean> crossAxisUnconstrained, Optional<Boolean> useRootOverlay, Optional<Boolean> animated, Optional<Consumer<AnimationStatus>> onAnimationStatusChanged, List<Widget> menuChildren, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignmentOffset.ifPresent(v -> p.put("alignmentOffset", byId.get(v.getId())));
    reservedPadding.ifPresent(v -> p.put("reservedPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    anchorTapClosesMenu.ifPresent(v -> p.put("anchorTapClosesMenu", v));
    consumeOutsideTap.ifPresent(v -> p.put("consumeOutsideTap", v));
    if (onOpen.isPresent()) { int __cb_onOpen = nextCallbackId++; p.put("onOpen", __cb_onOpen); callbacks.put(__cb_onOpen, onOpen.get()); }
    if (onClose.isPresent()) { int __cb_onClose = nextCallbackId++; p.put("onClose", __cb_onClose); callbacks.put(__cb_onClose, onClose.get()); }
    crossAxisUnconstrained.ifPresent(v -> p.put("crossAxisUnconstrained", v));
    useRootOverlay.ifPresent(v -> p.put("useRootOverlay", v));
    animated.ifPresent(v -> p.put("animated", v));
    if (onAnimationStatusChanged != null) { p.put("onAnimationStatusChanged", nextCallbackId++); }
    p.put("menuChildren", menuChildren.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "menuAnchorMenuAnchor", p);
    return id;
  }

  @Override
  public int submenuButtonSubmenuButton(Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Runnable> onOpen, Optional<Runnable> onClose, Optional<Offset> alignmentOffset, Optional<Clip> clipBehavior, Optional<Widget> leadingIcon, Optional<Widget> trailingIcon, Optional<Widget> submenuIcon, Optional<Boolean> useRootOverlay, Optional<Duration> hoverOpenDelay, Optional<Boolean> animated, Optional<Consumer<AnimationStatus>> onAnimationStatusChanged, List<Widget> menuChildren, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    if (onOpen.isPresent()) { int __cb_onOpen = nextCallbackId++; p.put("onOpen", __cb_onOpen); callbacks.put(__cb_onOpen, onOpen.get()); }
    if (onClose.isPresent()) { int __cb_onClose = nextCallbackId++; p.put("onClose", __cb_onClose); callbacks.put(__cb_onClose, onClose.get()); }
    alignmentOffset.ifPresent(v -> p.put("alignmentOffset", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    leadingIcon.ifPresent(v -> p.put("leadingIcon", byId.get(v.getId())));
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    submenuIcon.ifPresent(v -> p.put("submenuIcon", byId.get(v.getId())));
    useRootOverlay.ifPresent(v -> p.put("useRootOverlay", v));
    hoverOpenDelay.ifPresent(v -> p.put("hoverOpenDelay", byId.get(v.getId())));
    animated.ifPresent(v -> p.put("animated", v));
    if (onAnimationStatusChanged != null) { p.put("onAnimationStatusChanged", nextCallbackId++); }
    p.put("menuChildren", menuChildren.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "submenuButtonSubmenuButton", p);
    return id;
  }

  @Override
  public int menuItemButtonMenuItemButton(Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onHover, Optional<Boolean> requestFocusOnHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<String> semanticsLabel, Optional<Clip> clipBehavior, Optional<Widget> leadingIcon, Optional<Widget> trailingIcon, Optional<Boolean> closeOnActivate, Optional<Axis> overflowAxis, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    requestFocusOnHover.ifPresent(v -> p.put("requestFocusOnHover", v));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    leadingIcon.ifPresent(v -> p.put("leadingIcon", byId.get(v.getId())));
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    closeOnActivate.ifPresent(v -> p.put("closeOnActivate", v));
    overflowAxis.ifPresent(v -> p.put("overflowAxis", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "menuItemButtonMenuItemButton", p);
    return id;
  }

  @Override
  public int checkboxMenuButtonCheckboxMenuButton(Optional<Boolean> value, Optional<Boolean> tristate, Optional<Boolean> isError, Optional<Consumer<Boolean>> onChanged, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Clip> clipBehavior, Optional<Widget> trailingIcon, Optional<Boolean> closeOnActivate, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    tristate.ifPresent(v -> p.put("tristate", v));
    isError.ifPresent(v -> p.put("isError", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    closeOnActivate.ifPresent(v -> p.put("closeOnActivate", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "checkboxMenuButtonCheckboxMenuButton", p);
    return id;
  }

  @Override
  public <T> int radioMenuButtonRadioMenuButton(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Consumer<Boolean>> onHover, Optional<Consumer<Boolean>> onFocusChange, Optional<Clip> clipBehavior, Optional<Widget> trailingIcon, Optional<Boolean> closeOnActivate, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    if (onHover.isPresent()) { int __cb_onHover = nextCallbackId++; p.put("onHover", __cb_onHover); java.util.function.Consumer<Boolean> __h_onHover = onHover.get(); callbacks.put(__cb_onHover, (java.util.function.Consumer<Object>)(v -> __h_onHover.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    closeOnActivate.ifPresent(v -> p.put("closeOnActivate", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "radioMenuButtonRadioMenuButton", p);
    return id;
  }

  @Override
  public int datePickerDialogDatePickerDialog(Optional<DateTime> initialDate, DateTime firstDate, DateTime lastDate, Optional<DateTime> currentDate, Optional<DatePickerEntryMode> initialEntryMode, Optional<Function<DateTime, Boolean>> selectableDayPredicate, Optional<String> cancelText, Optional<String> confirmText, Optional<String> helpText, Optional<DatePickerMode> initialCalendarMode, Optional<String> errorFormatText, Optional<String> errorInvalidText, Optional<String> fieldHintText, Optional<String> fieldLabelText, Optional<String> restorationId, Optional<Consumer<DatePickerEntryMode>> onDatePickerModeChange, Optional<Icon> switchToInputEntryModeIcon, Optional<Icon> switchToCalendarEntryModeIcon, Optional<EdgeInsets> insetPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    initialDate.ifPresent(v -> p.put("initialDate", byId.get(v.getId())));
    p.put("firstDate", byId.get(firstDate.getId()));
    p.put("lastDate", byId.get(lastDate.getId()));
    currentDate.ifPresent(v -> p.put("currentDate", byId.get(v.getId())));
    initialEntryMode.ifPresent(v -> p.put("initialEntryMode", v.ordinal()));
    if (selectableDayPredicate != null) { p.put("selectableDayPredicate", nextCallbackId++); }
    cancelText.ifPresent(v -> p.put("cancelText", v));
    confirmText.ifPresent(v -> p.put("confirmText", v));
    helpText.ifPresent(v -> p.put("helpText", v));
    initialCalendarMode.ifPresent(v -> p.put("initialCalendarMode", v.ordinal()));
    errorFormatText.ifPresent(v -> p.put("errorFormatText", v));
    errorInvalidText.ifPresent(v -> p.put("errorInvalidText", v));
    fieldHintText.ifPresent(v -> p.put("fieldHintText", v));
    fieldLabelText.ifPresent(v -> p.put("fieldLabelText", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    if (onDatePickerModeChange != null) { p.put("onDatePickerModeChange", nextCallbackId++); }
    switchToInputEntryModeIcon.ifPresent(v -> p.put("switchToInputEntryModeIcon", byId.get(v.getId())));
    switchToCalendarEntryModeIcon.ifPresent(v -> p.put("switchToCalendarEntryModeIcon", byId.get(v.getId())));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    record(id, "datePickerDialogDatePickerDialog", p);
    return id;
  }

  @Override
  public int calendarDatePickerCalendarDatePicker(Optional<DateTime> initialDate, DateTime firstDate, DateTime lastDate, Optional<DateTime> currentDate, Consumer<DateTime> onDateChanged, Optional<Consumer<DateTime>> onDisplayedMonthChanged, Optional<DatePickerMode> initialCalendarMode, Optional<Function<DateTime, Boolean>> selectableDayPredicate) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    initialDate.ifPresent(v -> p.put("initialDate", byId.get(v.getId())));
    p.put("firstDate", byId.get(firstDate.getId()));
    p.put("lastDate", byId.get(lastDate.getId()));
    currentDate.ifPresent(v -> p.put("currentDate", byId.get(v.getId())));
    p.put("onDateChanged", nextCallbackId++);
    if (onDisplayedMonthChanged != null) { p.put("onDisplayedMonthChanged", nextCallbackId++); }
    initialCalendarMode.ifPresent(v -> p.put("initialCalendarMode", v.ordinal()));
    if (selectableDayPredicate != null) { p.put("selectableDayPredicate", nextCallbackId++); }
    record(id, "calendarDatePickerCalendarDatePicker", p);
    return id;
  }

  @Override
  public int timePickerDialogTimePickerDialog(TimeOfDay initialTime, Optional<String> cancelText, Optional<String> confirmText, Optional<String> helpText, Optional<String> errorInvalidText, Optional<String> hourLabelText, Optional<String> minuteLabelText, Optional<String> restorationId, Optional<TimePickerEntryMode> initialEntryMode, Optional<Orientation> orientation, Optional<Consumer<TimePickerEntryMode>> onEntryModeChanged, Optional<Icon> switchToInputEntryModeIcon, Optional<Icon> switchToTimerEntryModeIcon, Optional<Boolean> emptyInitialInput) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("initialTime", byId.get(initialTime.getId()));
    cancelText.ifPresent(v -> p.put("cancelText", v));
    confirmText.ifPresent(v -> p.put("confirmText", v));
    helpText.ifPresent(v -> p.put("helpText", v));
    errorInvalidText.ifPresent(v -> p.put("errorInvalidText", v));
    hourLabelText.ifPresent(v -> p.put("hourLabelText", v));
    minuteLabelText.ifPresent(v -> p.put("minuteLabelText", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    initialEntryMode.ifPresent(v -> p.put("initialEntryMode", v.ordinal()));
    orientation.ifPresent(v -> p.put("orientation", v.ordinal()));
    if (onEntryModeChanged != null) { p.put("onEntryModeChanged", nextCallbackId++); }
    switchToInputEntryModeIcon.ifPresent(v -> p.put("switchToInputEntryModeIcon", byId.get(v.getId())));
    switchToTimerEntryModeIcon.ifPresent(v -> p.put("switchToTimerEntryModeIcon", byId.get(v.getId())));
    emptyInitialInput.ifPresent(v -> p.put("emptyInitialInput", v));
    record(id, "timePickerDialogTimePickerDialog", p);
    return id;
  }

  @Override
  public int dateRangePickerDialogDateRangePickerDialog(DateTime firstDate, DateTime lastDate, Optional<DateTime> currentDate, Optional<DatePickerEntryMode> initialEntryMode, Optional<String> helpText, Optional<String> cancelText, Optional<String> confirmText, Optional<String> saveText, Optional<String> errorInvalidRangeText, Optional<String> errorFormatText, Optional<String> errorInvalidText, Optional<String> fieldStartHintText, Optional<String> fieldEndHintText, Optional<String> fieldStartLabelText, Optional<String> fieldEndLabelText, Optional<String> restorationId, Optional<Icon> switchToInputEntryModeIcon, Optional<Icon> switchToCalendarEntryModeIcon, Optional<TriFunction<DateTime, DateTime, DateTime, Boolean>> selectableDayPredicate) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("firstDate", byId.get(firstDate.getId()));
    p.put("lastDate", byId.get(lastDate.getId()));
    currentDate.ifPresent(v -> p.put("currentDate", byId.get(v.getId())));
    initialEntryMode.ifPresent(v -> p.put("initialEntryMode", v.ordinal()));
    helpText.ifPresent(v -> p.put("helpText", v));
    cancelText.ifPresent(v -> p.put("cancelText", v));
    confirmText.ifPresent(v -> p.put("confirmText", v));
    saveText.ifPresent(v -> p.put("saveText", v));
    errorInvalidRangeText.ifPresent(v -> p.put("errorInvalidRangeText", v));
    errorFormatText.ifPresent(v -> p.put("errorFormatText", v));
    errorInvalidText.ifPresent(v -> p.put("errorInvalidText", v));
    fieldStartHintText.ifPresent(v -> p.put("fieldStartHintText", v));
    fieldEndHintText.ifPresent(v -> p.put("fieldEndHintText", v));
    fieldStartLabelText.ifPresent(v -> p.put("fieldStartLabelText", v));
    fieldEndLabelText.ifPresent(v -> p.put("fieldEndLabelText", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    switchToInputEntryModeIcon.ifPresent(v -> p.put("switchToInputEntryModeIcon", byId.get(v.getId())));
    switchToCalendarEntryModeIcon.ifPresent(v -> p.put("switchToCalendarEntryModeIcon", byId.get(v.getId())));
    if (selectableDayPredicate != null) { p.put("selectableDayPredicate", nextCallbackId++); }
    record(id, "dateRangePickerDialogDateRangePickerDialog", p);
    return id;
  }

  @Override
  public int yearPickerYearPicker(Optional<DateTime> currentDate, DateTime firstDate, DateTime lastDate, Optional<DateTime> initialDate, Optional<DateTime> selectedDate, Consumer<DateTime> onChanged, Optional<DragStartBehavior> dragStartBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    currentDate.ifPresent(v -> p.put("currentDate", byId.get(v.getId())));
    p.put("firstDate", byId.get(firstDate.getId()));
    p.put("lastDate", byId.get(lastDate.getId()));
    initialDate.ifPresent(v -> p.put("initialDate", byId.get(v.getId())));
    selectedDate.ifPresent(v -> p.put("selectedDate", byId.get(v.getId())));
    p.put("onChanged", nextCallbackId++);
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    record(id, "yearPickerYearPicker", p);
    return id;
  }

  @Override
  public int inputDatePickerFormFieldInputDatePickerFormField(Optional<DateTime> initialDate, DateTime firstDate, DateTime lastDate, Optional<Consumer<DateTime>> onDateSubmitted, Optional<Consumer<DateTime>> onDateSaved, Optional<Function<DateTime, Boolean>> selectableDayPredicate, Optional<String> errorFormatText, Optional<String> errorInvalidText, Optional<String> fieldHintText, Optional<String> fieldLabelText, Optional<Boolean> autofocus, Optional<Boolean> acceptEmptyDate) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    initialDate.ifPresent(v -> p.put("initialDate", byId.get(v.getId())));
    p.put("firstDate", byId.get(firstDate.getId()));
    p.put("lastDate", byId.get(lastDate.getId()));
    if (onDateSubmitted != null) { p.put("onDateSubmitted", nextCallbackId++); }
    if (onDateSaved != null) { p.put("onDateSaved", nextCallbackId++); }
    if (selectableDayPredicate != null) { p.put("selectableDayPredicate", nextCallbackId++); }
    errorFormatText.ifPresent(v -> p.put("errorFormatText", v));
    errorInvalidText.ifPresent(v -> p.put("errorInvalidText", v));
    fieldHintText.ifPresent(v -> p.put("fieldHintText", v));
    fieldLabelText.ifPresent(v -> p.put("fieldLabelText", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    acceptEmptyDate.ifPresent(v -> p.put("acceptEmptyDate", v));
    record(id, "inputDatePickerFormFieldInputDatePickerFormField", p);
    return id;
  }

  @Override
  public int searchBarSearchBar(Optional<String> hintText, Optional<Widget> leading, Optional<List<Widget>> trailing, Optional<Runnable> onTap, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<String>> onChanged, Optional<Consumer<String>> onSubmitted, Optional<BoxConstraints> constraints, OptionalDouble elevation, Optional<Color> backgroundColor, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Color> overlayColor, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<EdgeInsetsGeometry> padding, Optional<TextStyle> textStyle, Optional<TextStyle> hintStyle, Optional<TextCapitalization> textCapitalization, Optional<Boolean> enabled, Optional<Boolean> autoFocus, Optional<TextInputAction> textInputAction, Optional<EdgeInsets> scrollPadding, Optional<Boolean> readOnly, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    hintText.ifPresent(v -> p.put("hintText", v));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onSubmitted.isPresent()) { int __cb_onSubmitted = nextCallbackId++; p.put("onSubmitted", __cb_onSubmitted); java.util.function.Consumer<String> __h_onSubmitted = onSubmitted.get(); callbacks.put(__cb_onSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onSubmitted.accept((String) v))); }
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    hintStyle.ifPresent(v -> p.put("hintStyle", byId.get(v.getId())));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    enabled.ifPresent(v -> p.put("enabled", v));
    autoFocus.ifPresent(v -> p.put("autoFocus", v));
    textInputAction.ifPresent(v -> p.put("textInputAction", v.ordinal()));
    scrollPadding.ifPresent(v -> p.put("scrollPadding", byId.get(v.getId())));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    record(id, "searchBarSearchBar", p);
    return id;
  }

  @Override
  public int cupertinoAppCupertinoApp(Optional<Widget> home, Optional<CupertinoThemeData> theme, Optional<String> initialRoute, Optional<BiFunction<BuildContext, Widget, Widget>> builder, Optional<String> title, Optional<Function<BuildContext, String>> onGenerateTitle, Optional<Color> color, Optional<Boolean> showPerformanceOverlay, Optional<Boolean> checkerboardRasterCacheImages, Optional<Boolean> checkerboardOffscreenLayers, Optional<Boolean> showSemanticsDebugger, Optional<Boolean> debugShowCheckedModeBanner, Optional<String> restorationScopeId, Optional<Boolean> useInheritedMediaQuery) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    home.ifPresent(v -> p.put("home", byId.get(v.getId())));
    theme.ifPresent(v -> p.put("theme", byId.get(v.getId())));
    initialRoute.ifPresent(v -> p.put("initialRoute", v));
    if (builder != null) { p.put("builder", nextCallbackId++); }
    title.ifPresent(v -> p.put("title", v));
    if (onGenerateTitle != null) { p.put("onGenerateTitle", nextCallbackId++); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    showPerformanceOverlay.ifPresent(v -> p.put("showPerformanceOverlay", v));
    checkerboardRasterCacheImages.ifPresent(v -> p.put("checkerboardRasterCacheImages", v));
    checkerboardOffscreenLayers.ifPresent(v -> p.put("checkerboardOffscreenLayers", v));
    showSemanticsDebugger.ifPresent(v -> p.put("showSemanticsDebugger", v));
    debugShowCheckedModeBanner.ifPresent(v -> p.put("debugShowCheckedModeBanner", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    useInheritedMediaQuery.ifPresent(v -> p.put("useInheritedMediaQuery", v));
    record(id, "cupertinoAppCupertinoApp", p);
    return id;
  }
  @Override
  public int cupertinoAppRouter(Optional<CupertinoThemeData> theme, Optional<BiFunction<BuildContext, Widget, Widget>> builder, Optional<String> title, Optional<Function<BuildContext, String>> onGenerateTitle, Optional<Color> color, Optional<Boolean> showPerformanceOverlay, Optional<Boolean> checkerboardRasterCacheImages, Optional<Boolean> checkerboardOffscreenLayers, Optional<Boolean> showSemanticsDebugger, Optional<Boolean> debugShowCheckedModeBanner, Optional<String> restorationScopeId, Optional<Boolean> useInheritedMediaQuery) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    theme.ifPresent(v -> p.put("theme", byId.get(v.getId())));
    if (builder != null) { p.put("builder", nextCallbackId++); }
    title.ifPresent(v -> p.put("title", v));
    if (onGenerateTitle != null) { p.put("onGenerateTitle", nextCallbackId++); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    showPerformanceOverlay.ifPresent(v -> p.put("showPerformanceOverlay", v));
    checkerboardRasterCacheImages.ifPresent(v -> p.put("checkerboardRasterCacheImages", v));
    checkerboardOffscreenLayers.ifPresent(v -> p.put("checkerboardOffscreenLayers", v));
    showSemanticsDebugger.ifPresent(v -> p.put("showSemanticsDebugger", v));
    debugShowCheckedModeBanner.ifPresent(v -> p.put("debugShowCheckedModeBanner", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    useInheritedMediaQuery.ifPresent(v -> p.put("useInheritedMediaQuery", v));
    record(id, "cupertinoAppRouter", p);
    return id;
  }

  @Override
  public int cupertinoThemeDataCupertinoThemeData(Optional<Brightness> brightness, Optional<Color> primaryColor, Optional<Color> primaryContrastingColor, Optional<CupertinoTextThemeData> textTheme, Optional<Color> barBackgroundColor, Optional<Color> scaffoldBackgroundColor, Optional<Color> selectionHandleColor, Optional<Boolean> applyThemeToAll) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    primaryColor.ifPresent(v -> p.put("primaryColor", byId.get(v.getId())));
    primaryContrastingColor.ifPresent(v -> p.put("primaryContrastingColor", byId.get(v.getId())));
    textTheme.ifPresent(v -> p.put("textTheme", byId.get(v.getId())));
    barBackgroundColor.ifPresent(v -> p.put("barBackgroundColor", byId.get(v.getId())));
    scaffoldBackgroundColor.ifPresent(v -> p.put("scaffoldBackgroundColor", byId.get(v.getId())));
    selectionHandleColor.ifPresent(v -> p.put("selectionHandleColor", byId.get(v.getId())));
    applyThemeToAll.ifPresent(v -> p.put("applyThemeToAll", v));
    record(id, "cupertinoThemeDataCupertinoThemeData", p);
    return id;
  }
  @Override
  public int cupertinoThemeDataRaw(Brightness brightness, Color primaryColor, Color primaryContrastingColor, CupertinoTextThemeData textTheme, Color barBackgroundColor, Color scaffoldBackgroundColor, Color selectionHandleColor, boolean applyThemeToAll) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("brightness", brightness.ordinal());
    p.put("primaryColor", byId.get(primaryColor.getId()));
    p.put("primaryContrastingColor", byId.get(primaryContrastingColor.getId()));
    p.put("textTheme", byId.get(textTheme.getId()));
    p.put("barBackgroundColor", byId.get(barBackgroundColor.getId()));
    p.put("scaffoldBackgroundColor", byId.get(scaffoldBackgroundColor.getId()));
    p.put("selectionHandleColor", byId.get(selectionHandleColor.getId()));
    p.put("applyThemeToAll", applyThemeToAll);
    record(id, "cupertinoThemeDataRaw", p);
    return id;
  }

  @Override
  public int cupertinoPageScaffoldCupertinoPageScaffold(Optional<ObstructingPreferredSizeWidget> navigationBar, Optional<Color> backgroundColor, Optional<Boolean> resizeToAvoidBottomInset, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    navigationBar.ifPresent(v -> p.put("navigationBar", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    resizeToAvoidBottomInset.ifPresent(v -> p.put("resizeToAvoidBottomInset", v));
    p.put("child", byId.get(child.getId()));
    record(id, "cupertinoPageScaffoldCupertinoPageScaffold", p);
    return id;
  }

  @Override
  public int cupertinoNavigationBarCupertinoNavigationBar(Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Boolean> automaticallyImplyMiddle, Optional<String> previousPageTitle, Optional<Widget> middle, Optional<Widget> trailing, Optional<Border> border, Optional<Color> backgroundColor, Optional<Boolean> automaticBackgroundVisibility, Optional<Boolean> enableBackgroundFilterBlur, Optional<Brightness> brightness, Optional<Boolean> transitionBetweenRoutes, Optional<PreferredSizeWidget> bottom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    automaticallyImplyMiddle.ifPresent(v -> p.put("automaticallyImplyMiddle", v));
    previousPageTitle.ifPresent(v -> p.put("previousPageTitle", v));
    middle.ifPresent(v -> p.put("middle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    automaticBackgroundVisibility.ifPresent(v -> p.put("automaticBackgroundVisibility", v));
    enableBackgroundFilterBlur.ifPresent(v -> p.put("enableBackgroundFilterBlur", v));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    transitionBetweenRoutes.ifPresent(v -> p.put("transitionBetweenRoutes", v));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    record(id, "cupertinoNavigationBarCupertinoNavigationBar", p);
    return id;
  }
  @Override
  public int cupertinoNavigationBarLarge(Optional<Widget> largeTitle, Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Boolean> automaticallyImplyTitle, Optional<String> previousPageTitle, Optional<Widget> trailing, Optional<Border> border, Optional<Color> backgroundColor, Optional<Boolean> automaticBackgroundVisibility, Optional<Boolean> enableBackgroundFilterBlur, Optional<Brightness> brightness, Optional<Boolean> transitionBetweenRoutes, Optional<PreferredSizeWidget> bottom) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    largeTitle.ifPresent(v -> p.put("largeTitle", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    automaticallyImplyTitle.ifPresent(v -> p.put("automaticallyImplyTitle", v));
    previousPageTitle.ifPresent(v -> p.put("previousPageTitle", v));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    automaticBackgroundVisibility.ifPresent(v -> p.put("automaticBackgroundVisibility", v));
    enableBackgroundFilterBlur.ifPresent(v -> p.put("enableBackgroundFilterBlur", v));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    transitionBetweenRoutes.ifPresent(v -> p.put("transitionBetweenRoutes", v));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    record(id, "cupertinoNavigationBarLarge", p);
    return id;
  }

  @Override
  public int cupertinoSliverNavigationBarCupertinoSliverNavigationBar(Optional<Widget> largeTitle, Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Boolean> automaticallyImplyTitle, Optional<Boolean> alwaysShowMiddle, Optional<String> previousPageTitle, Optional<Widget> middle, Optional<Widget> trailing, Optional<Border> border, Optional<Color> backgroundColor, Optional<Boolean> automaticBackgroundVisibility, Optional<Boolean> enableBackgroundFilterBlur, Optional<Brightness> brightness, Optional<Boolean> transitionBetweenRoutes, Optional<Boolean> stretch, Optional<PreferredSizeWidget> bottom, Optional<NavigationBarBottomMode> bottomMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    largeTitle.ifPresent(v -> p.put("largeTitle", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    automaticallyImplyTitle.ifPresent(v -> p.put("automaticallyImplyTitle", v));
    alwaysShowMiddle.ifPresent(v -> p.put("alwaysShowMiddle", v));
    previousPageTitle.ifPresent(v -> p.put("previousPageTitle", v));
    middle.ifPresent(v -> p.put("middle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    automaticBackgroundVisibility.ifPresent(v -> p.put("automaticBackgroundVisibility", v));
    enableBackgroundFilterBlur.ifPresent(v -> p.put("enableBackgroundFilterBlur", v));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    transitionBetweenRoutes.ifPresent(v -> p.put("transitionBetweenRoutes", v));
    stretch.ifPresent(v -> p.put("stretch", v));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    bottomMode.ifPresent(v -> p.put("bottomMode", v.ordinal()));
    record(id, "cupertinoSliverNavigationBarCupertinoSliverNavigationBar", p);
    return id;
  }
  @Override
  public int cupertinoSliverNavigationBarSearch(Widget searchField, Optional<Widget> largeTitle, Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Boolean> automaticallyImplyTitle, Optional<Boolean> alwaysShowMiddle, Optional<String> previousPageTitle, Optional<Widget> middle, Optional<Widget> trailing, Optional<Border> border, Optional<Color> backgroundColor, Optional<Boolean> automaticBackgroundVisibility, Optional<Boolean> enableBackgroundFilterBlur, Optional<Brightness> brightness, Optional<Boolean> transitionBetweenRoutes, Optional<Boolean> stretch, Optional<NavigationBarBottomMode> bottomMode, Optional<Consumer<Boolean>> onSearchableBottomTap) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("searchField", byId.get(searchField.getId()));
    largeTitle.ifPresent(v -> p.put("largeTitle", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    automaticallyImplyTitle.ifPresent(v -> p.put("automaticallyImplyTitle", v));
    alwaysShowMiddle.ifPresent(v -> p.put("alwaysShowMiddle", v));
    previousPageTitle.ifPresent(v -> p.put("previousPageTitle", v));
    middle.ifPresent(v -> p.put("middle", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    automaticBackgroundVisibility.ifPresent(v -> p.put("automaticBackgroundVisibility", v));
    enableBackgroundFilterBlur.ifPresent(v -> p.put("enableBackgroundFilterBlur", v));
    brightness.ifPresent(v -> p.put("brightness", v.ordinal()));
    transitionBetweenRoutes.ifPresent(v -> p.put("transitionBetweenRoutes", v));
    stretch.ifPresent(v -> p.put("stretch", v));
    bottomMode.ifPresent(v -> p.put("bottomMode", v.ordinal()));
    if (onSearchableBottomTap.isPresent()) { int __cb_onSearchableBottomTap = nextCallbackId++; p.put("onSearchableBottomTap", __cb_onSearchableBottomTap); java.util.function.Consumer<Boolean> __h_onSearchableBottomTap = onSearchableBottomTap.get(); callbacks.put(__cb_onSearchableBottomTap, (java.util.function.Consumer<Object>)(v -> __h_onSearchableBottomTap.accept((Boolean) v))); }
    record(id, "cupertinoSliverNavigationBarSearch", p);
    return id;
  }

  @Override
  public int cupertinoTabViewCupertinoTabView(Optional<Function<BuildContext, Widget>> builder, Optional<String> defaultTitle, Optional<String> restorationScopeId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (builder != null) { p.put("builder", nextCallbackId++); }
    defaultTitle.ifPresent(v -> p.put("defaultTitle", v));
    restorationScopeId.ifPresent(v -> p.put("restorationScopeId", v));
    record(id, "cupertinoTabViewCupertinoTabView", p);
    return id;
  }

  @Override
  public int cupertinoButtonCupertinoButton(Widget child, Optional<CupertinoButtonSize> sizeStyle, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Color> foregroundColor, Optional<Color> disabledColor, OptionalDouble minSize, OptionalDouble pressedOpacity, Optional<BorderRadius> borderRadius, Optional<AlignmentGeometry> alignment, Optional<Color> focusColor, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Runnable> onLongPress, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    sizeStyle.ifPresent(v -> p.put("sizeStyle", v.ordinal()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (minSize.isPresent()) { p.put("minSize", minSize.getAsDouble()); }
    if (pressedOpacity.isPresent()) { p.put("pressedOpacity", pressedOpacity.getAsDouble()); }
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "cupertinoButtonCupertinoButton", p);
    return id;
  }
  @Override
  public int cupertinoButtonTinted(Widget child, Optional<CupertinoButtonSize> sizeStyle, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Color> foregroundColor, Optional<Color> disabledColor, OptionalDouble minSize, OptionalDouble pressedOpacity, Optional<BorderRadius> borderRadius, Optional<AlignmentGeometry> alignment, Optional<Color> focusColor, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Runnable> onLongPress, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    sizeStyle.ifPresent(v -> p.put("sizeStyle", v.ordinal()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    if (minSize.isPresent()) { p.put("minSize", minSize.getAsDouble()); }
    if (pressedOpacity.isPresent()) { p.put("pressedOpacity", pressedOpacity.getAsDouble()); }
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "cupertinoButtonTinted", p);
    return id;
  }
  @Override
  public int cupertinoButtonFilled(Widget child, Optional<CupertinoButtonSize> sizeStyle, Optional<EdgeInsetsGeometry> padding, Optional<Color> color, Optional<Color> disabledColor, Optional<Color> foregroundColor, OptionalDouble minSize, OptionalDouble pressedOpacity, Optional<BorderRadius> borderRadius, Optional<AlignmentGeometry> alignment, Optional<Color> focusColor, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<Runnable> onLongPress, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    sizeStyle.ifPresent(v -> p.put("sizeStyle", v.ordinal()));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    if (minSize.isPresent()) { p.put("minSize", minSize.getAsDouble()); }
    if (pressedOpacity.isPresent()) { p.put("pressedOpacity", pressedOpacity.getAsDouble()); }
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "cupertinoButtonFilled", p);
    return id;
  }
  @Override
  public double cupertinoButtonTapMoveSlop() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "cupertinoButtonTapMoveSlop", p);
    return id;
  }

  @Override
  public int cupertinoSwitchCupertinoSwitch(boolean value, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> trackColor, Optional<Color> activeTrackColor, Optional<Color> inactiveTrackColor, Optional<Color> thumbColor, Optional<Color> inactiveThumbColor, Optional<Boolean> applyTheme, Optional<Color> focusColor, Optional<Color> onLabelColor, Optional<Color> offLabelColor, Optional<Color> trackOutlineColor, OptionalDouble trackOutlineWidth, Optional<Icon> thumbIcon, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> autofocus, Optional<DragStartBehavior> dragStartBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    activeTrackColor.ifPresent(v -> p.put("activeTrackColor", byId.get(v.getId())));
    inactiveTrackColor.ifPresent(v -> p.put("inactiveTrackColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    inactiveThumbColor.ifPresent(v -> p.put("inactiveThumbColor", byId.get(v.getId())));
    applyTheme.ifPresent(v -> p.put("applyTheme", v));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    onLabelColor.ifPresent(v -> p.put("onLabelColor", byId.get(v.getId())));
    offLabelColor.ifPresent(v -> p.put("offLabelColor", byId.get(v.getId())));
    trackOutlineColor.ifPresent(v -> p.put("trackOutlineColor", byId.get(v.getId())));
    if (trackOutlineWidth.isPresent()) { p.put("trackOutlineWidth", trackOutlineWidth.getAsDouble()); }
    thumbIcon.ifPresent(v -> p.put("thumbIcon", byId.get(v.getId())));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    autofocus.ifPresent(v -> p.put("autofocus", v));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    record(id, "cupertinoSwitchCupertinoSwitch", p);
    return id;
  }

  @Override
  public int cupertinoSliderCupertinoSlider(double value, Optional<Consumer<Double>> onChanged, Optional<Consumer<Double>> onChangeStart, Optional<Consumer<Double>> onChangeEnd, OptionalDouble min, OptionalDouble max, OptionalInt divisions, Optional<Color> activeColor, Optional<Color> thumbColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Double> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept(((Number) v).doubleValue()))); }
    if (onChangeStart.isPresent()) { int __cb_onChangeStart = nextCallbackId++; p.put("onChangeStart", __cb_onChangeStart); java.util.function.Consumer<Double> __h_onChangeStart = onChangeStart.get(); callbacks.put(__cb_onChangeStart, (java.util.function.Consumer<Object>)(v -> __h_onChangeStart.accept(((Number) v).doubleValue()))); }
    if (onChangeEnd.isPresent()) { int __cb_onChangeEnd = nextCallbackId++; p.put("onChangeEnd", __cb_onChangeEnd); java.util.function.Consumer<Double> __h_onChangeEnd = onChangeEnd.get(); callbacks.put(__cb_onChangeEnd, (java.util.function.Consumer<Object>)(v -> __h_onChangeEnd.accept(((Number) v).doubleValue()))); }
    if (min.isPresent()) { p.put("min", min.getAsDouble()); }
    if (max.isPresent()) { p.put("max", max.getAsDouble()); }
    if (divisions.isPresent()) { p.put("divisions", divisions.getAsInt()); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    record(id, "cupertinoSliderCupertinoSlider", p);
    return id;
  }

  @Override
  public int cupertinoSearchTextFieldCupertinoSearchTextField(Optional<Consumer<String>> onChanged, Optional<Consumer<String>> onSubmitted, Optional<TextStyle> style, Optional<String> placeholder, Optional<TextStyle> placeholderStyle, Optional<BoxDecoration> decoration, Optional<Color> backgroundColor, Optional<BorderRadius> borderRadius, Optional<EdgeInsetsGeometry> padding, Optional<Color> itemColor, OptionalDouble itemSize, Optional<EdgeInsetsGeometry> prefixInsets, Optional<Widget> prefixIcon, Optional<EdgeInsetsGeometry> suffixInsets, Optional<Icon> suffixIcon, Optional<OverlayVisibilityMode> suffixMode, Optional<Runnable> onSuffixTap, Optional<String> restorationId, Optional<SmartQuotesType> smartQuotesType, Optional<SmartDashesType> smartDashesType, Optional<Boolean> enableIMEPersonalizedLearning, Optional<Boolean> autofocus, Optional<Runnable> onTap, Optional<Boolean> autocorrect, Optional<Boolean> enabled, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Boolean> cursorOpacityAnimates, Optional<Color> cursorColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onSubmitted.isPresent()) { int __cb_onSubmitted = nextCallbackId++; p.put("onSubmitted", __cb_onSubmitted); java.util.function.Consumer<String> __h_onSubmitted = onSubmitted.get(); callbacks.put(__cb_onSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onSubmitted.accept((String) v))); }
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    placeholder.ifPresent(v -> p.put("placeholder", v));
    placeholderStyle.ifPresent(v -> p.put("placeholderStyle", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    borderRadius.ifPresent(v -> p.put("borderRadius", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    itemColor.ifPresent(v -> p.put("itemColor", byId.get(v.getId())));
    if (itemSize.isPresent()) { p.put("itemSize", itemSize.getAsDouble()); }
    prefixInsets.ifPresent(v -> p.put("prefixInsets", byId.get(v.getId())));
    prefixIcon.ifPresent(v -> p.put("prefixIcon", byId.get(v.getId())));
    suffixInsets.ifPresent(v -> p.put("suffixInsets", byId.get(v.getId())));
    suffixIcon.ifPresent(v -> p.put("suffixIcon", byId.get(v.getId())));
    suffixMode.ifPresent(v -> p.put("suffixMode", v.ordinal()));
    if (onSuffixTap.isPresent()) { int __cb_onSuffixTap = nextCallbackId++; p.put("onSuffixTap", __cb_onSuffixTap); callbacks.put(__cb_onSuffixTap, onSuffixTap.get()); }
    restorationId.ifPresent(v -> p.put("restorationId", v));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    enableIMEPersonalizedLearning.ifPresent(v -> p.put("enableIMEPersonalizedLearning", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    autocorrect.ifPresent(v -> p.put("autocorrect", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorOpacityAnimates.ifPresent(v -> p.put("cursorOpacityAnimates", v));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    record(id, "cupertinoSearchTextFieldCupertinoSearchTextField", p);
    return id;
  }

  @Override
  public int cupertinoActivityIndicatorCupertinoActivityIndicator(Optional<Color> color, Optional<Boolean> animating, OptionalDouble radius) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    animating.ifPresent(v -> p.put("animating", v));
    if (radius.isPresent()) { p.put("radius", radius.getAsDouble()); }
    record(id, "cupertinoActivityIndicatorCupertinoActivityIndicator", p);
    return id;
  }
  @Override
  public int cupertinoActivityIndicatorPartiallyRevealed(Optional<Color> color, OptionalDouble radius, OptionalDouble progress) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (radius.isPresent()) { p.put("radius", radius.getAsDouble()); }
    if (progress.isPresent()) { p.put("progress", progress.getAsDouble()); }
    record(id, "cupertinoActivityIndicatorPartiallyRevealed", p);
    return id;
  }

  @Override
  public int cupertinoListSectionCupertinoListSection(Optional<List<Widget>> children, Optional<Widget> header, Optional<Widget> footer, Optional<EdgeInsetsGeometry> margin, Optional<Color> backgroundColor, Optional<BoxDecoration> decoration, Optional<Clip> clipBehavior, OptionalDouble dividerMargin, OptionalDouble additionalDividerMargin, OptionalDouble topMargin, Optional<Boolean> hasLeading, Optional<Color> separatorColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (dividerMargin.isPresent()) { p.put("dividerMargin", dividerMargin.getAsDouble()); }
    if (additionalDividerMargin.isPresent()) { p.put("additionalDividerMargin", additionalDividerMargin.getAsDouble()); }
    if (topMargin.isPresent()) { p.put("topMargin", topMargin.getAsDouble()); }
    hasLeading.ifPresent(v -> p.put("hasLeading", v));
    separatorColor.ifPresent(v -> p.put("separatorColor", byId.get(v.getId())));
    record(id, "cupertinoListSectionCupertinoListSection", p);
    return id;
  }
  @Override
  public int cupertinoListSectionInsetGrouped(Optional<List<Widget>> children, Optional<Widget> header, Optional<Widget> footer, Optional<EdgeInsetsGeometry> margin, Optional<Color> backgroundColor, Optional<BoxDecoration> decoration, Optional<Clip> clipBehavior, OptionalDouble dividerMargin, OptionalDouble additionalDividerMargin, OptionalDouble topMargin, Optional<Boolean> hasLeading, Optional<Color> separatorColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    if (dividerMargin.isPresent()) { p.put("dividerMargin", dividerMargin.getAsDouble()); }
    if (additionalDividerMargin.isPresent()) { p.put("additionalDividerMargin", additionalDividerMargin.getAsDouble()); }
    if (topMargin.isPresent()) { p.put("topMargin", topMargin.getAsDouble()); }
    hasLeading.ifPresent(v -> p.put("hasLeading", v));
    separatorColor.ifPresent(v -> p.put("separatorColor", byId.get(v.getId())));
    record(id, "cupertinoListSectionInsetGrouped", p);
    return id;
  }

  @Override
  public int cupertinoListTileCupertinoListTile(Widget title, Optional<Widget> subtitle, Optional<Widget> additionalInfo, Optional<Widget> leading, Optional<Widget> trailing, Optional<Runnable> onTap, Optional<Color> backgroundColor, Optional<Color> backgroundColorActivated, Optional<EdgeInsetsGeometry> padding, OptionalDouble leadingSize, OptionalDouble leadingToTitle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("title", byId.get(title.getId()));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    additionalInfo.ifPresent(v -> p.put("additionalInfo", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    backgroundColorActivated.ifPresent(v -> p.put("backgroundColorActivated", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (leadingSize.isPresent()) { p.put("leadingSize", leadingSize.getAsDouble()); }
    if (leadingToTitle.isPresent()) { p.put("leadingToTitle", leadingToTitle.getAsDouble()); }
    record(id, "cupertinoListTileCupertinoListTile", p);
    return id;
  }
  @Override
  public int cupertinoListTileNotched(Widget title, Optional<Widget> subtitle, Optional<Widget> additionalInfo, Optional<Widget> leading, Optional<Widget> trailing, Optional<Runnable> onTap, Optional<Color> backgroundColor, Optional<Color> backgroundColorActivated, Optional<EdgeInsetsGeometry> padding, OptionalDouble leadingSize, OptionalDouble leadingToTitle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("title", byId.get(title.getId()));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    additionalInfo.ifPresent(v -> p.put("additionalInfo", byId.get(v.getId())));
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    trailing.ifPresent(v -> p.put("trailing", byId.get(v.getId())));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    backgroundColorActivated.ifPresent(v -> p.put("backgroundColorActivated", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    if (leadingSize.isPresent()) { p.put("leadingSize", leadingSize.getAsDouble()); }
    if (leadingToTitle.isPresent()) { p.put("leadingToTitle", leadingToTitle.getAsDouble()); }
    record(id, "cupertinoListTileNotched", p);
    return id;
  }

  @Override
  public int cupertinoListTileChevronCupertinoListTileChevron() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "cupertinoListTileChevronCupertinoListTileChevron", p);
    return id;
  }

  @Override
  public int cupertinoFormSectionCupertinoFormSection(List<Widget> children, Optional<Widget> header, Optional<Widget> footer, Optional<EdgeInsetsGeometry> margin, Optional<Color> backgroundColor, Optional<BoxDecoration> decoration, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "cupertinoFormSectionCupertinoFormSection", p);
    return id;
  }
  @Override
  public int cupertinoFormSectionInsetGrouped(List<Widget> children, Optional<Widget> header, Optional<Widget> footer, Optional<EdgeInsetsGeometry> margin, Optional<Color> backgroundColor, Optional<BoxDecoration> decoration, Optional<Clip> clipBehavior) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    header.ifPresent(v -> p.put("header", byId.get(v.getId())));
    footer.ifPresent(v -> p.put("footer", byId.get(v.getId())));
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    record(id, "cupertinoFormSectionInsetGrouped", p);
    return id;
  }

  @Override
  public int cupertinoFormRowCupertinoFormRow(Widget child, Optional<Widget> prefix, Optional<EdgeInsetsGeometry> padding, Optional<Widget> helper, Optional<Widget> error) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    prefix.ifPresent(v -> p.put("prefix", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    helper.ifPresent(v -> p.put("helper", byId.get(v.getId())));
    error.ifPresent(v -> p.put("error", byId.get(v.getId())));
    record(id, "cupertinoFormRowCupertinoFormRow", p);
    return id;
  }

  @Override
  public int cupertinoPickerCupertinoPicker(OptionalDouble diameterRatio, Optional<Color> backgroundColor, OptionalDouble offAxisFraction, Optional<Boolean> useMagnifier, OptionalDouble magnification, OptionalDouble squeeze, Optional<ChangeReportingBehavior> changeReportingBehavior, double itemExtent, Optional<Consumer<Integer>> onSelectedItemChanged, List<Widget> children, Optional<Widget> selectionOverlay, Optional<Boolean> looping) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (diameterRatio.isPresent()) { p.put("diameterRatio", diameterRatio.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (offAxisFraction.isPresent()) { p.put("offAxisFraction", offAxisFraction.getAsDouble()); }
    useMagnifier.ifPresent(v -> p.put("useMagnifier", v));
    if (magnification.isPresent()) { p.put("magnification", magnification.getAsDouble()); }
    if (squeeze.isPresent()) { p.put("squeeze", squeeze.getAsDouble()); }
    changeReportingBehavior.ifPresent(v -> p.put("changeReportingBehavior", v.ordinal()));
    p.put("itemExtent", itemExtent);
    if (onSelectedItemChanged.isPresent()) { int __cb_onSelectedItemChanged = nextCallbackId++; p.put("onSelectedItemChanged", __cb_onSelectedItemChanged); java.util.function.Consumer<Integer> __h_onSelectedItemChanged = onSelectedItemChanged.get(); callbacks.put(__cb_onSelectedItemChanged, (java.util.function.Consumer<Object>)(v -> __h_onSelectedItemChanged.accept(((Number) v).intValue()))); }
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    selectionOverlay.ifPresent(v -> p.put("selectionOverlay", byId.get(v.getId())));
    looping.ifPresent(v -> p.put("looping", v));
    record(id, "cupertinoPickerCupertinoPicker", p);
    return id;
  }
  @Override
  public int cupertinoPickerBuilder(OptionalDouble diameterRatio, Optional<Color> backgroundColor, OptionalDouble offAxisFraction, Optional<Boolean> useMagnifier, OptionalDouble magnification, OptionalDouble squeeze, Optional<ChangeReportingBehavior> changeReportingBehavior, double itemExtent, Optional<Consumer<Integer>> onSelectedItemChanged, BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt childCount, Optional<Widget> selectionOverlay) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (diameterRatio.isPresent()) { p.put("diameterRatio", diameterRatio.getAsDouble()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (offAxisFraction.isPresent()) { p.put("offAxisFraction", offAxisFraction.getAsDouble()); }
    useMagnifier.ifPresent(v -> p.put("useMagnifier", v));
    if (magnification.isPresent()) { p.put("magnification", magnification.getAsDouble()); }
    if (squeeze.isPresent()) { p.put("squeeze", squeeze.getAsDouble()); }
    changeReportingBehavior.ifPresent(v -> p.put("changeReportingBehavior", v.ordinal()));
    p.put("itemExtent", itemExtent);
    if (onSelectedItemChanged.isPresent()) { int __cb_onSelectedItemChanged = nextCallbackId++; p.put("onSelectedItemChanged", __cb_onSelectedItemChanged); java.util.function.Consumer<Integer> __h_onSelectedItemChanged = onSelectedItemChanged.get(); callbacks.put(__cb_onSelectedItemChanged, (java.util.function.Consumer<Object>)(v -> __h_onSelectedItemChanged.accept(((Number) v).intValue()))); }
    p.put("itemBuilder", nextCallbackId++);
    if (childCount.isPresent()) { p.put("childCount", childCount.getAsInt()); }
    selectionOverlay.ifPresent(v -> p.put("selectionOverlay", byId.get(v.getId())));
    record(id, "cupertinoPickerBuilder", p);
    return id;
  }

  @Override
  public int cupertinoAlertDialogCupertinoAlertDialog(Optional<Widget> title, Optional<Widget> content, Optional<List<Widget>> actions, Optional<Duration> insetAnimationDuration, Optional<Curve> insetAnimationCurve) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    content.ifPresent(v -> p.put("content", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    insetAnimationDuration.ifPresent(v -> p.put("insetAnimationDuration", byId.get(v.getId())));
    insetAnimationCurve.ifPresent(v -> p.put("insetAnimationCurve", byId.get(v.getId())));
    record(id, "cupertinoAlertDialogCupertinoAlertDialog", p);
    return id;
  }

  @Override
  public int cupertinoActionSheetCupertinoActionSheet(Optional<Widget> title, Optional<Widget> message, Optional<List<Widget>> actions, Optional<Widget> cancelButton) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    message.ifPresent(v -> p.put("message", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    cancelButton.ifPresent(v -> p.put("cancelButton", byId.get(v.getId())));
    record(id, "cupertinoActionSheetCupertinoActionSheet", p);
    return id;
  }

  @Override
  public int cupertinoDialogActionCupertinoDialogAction(Optional<Runnable> onPressed, Optional<Boolean> isDefaultAction, Optional<Boolean> isDestructiveAction, Optional<TextStyle> textStyle, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    isDefaultAction.ifPresent(v -> p.put("isDefaultAction", v));
    isDestructiveAction.ifPresent(v -> p.put("isDestructiveAction", v));
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "cupertinoDialogActionCupertinoDialogAction", p);
    return id;
  }

  @Override
  public int cupertinoActionSheetActionCupertinoActionSheetAction(Runnable onPressed, Optional<Boolean> isDefaultAction, Optional<Boolean> isDestructiveAction, Optional<Color> focusColor, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed);
    isDefaultAction.ifPresent(v -> p.put("isDefaultAction", v));
    isDestructiveAction.ifPresent(v -> p.put("isDestructiveAction", v));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    p.put("child", byId.get(child.getId()));
    record(id, "cupertinoActionSheetActionCupertinoActionSheetAction", p);
    return id;
  }

  @Override
  public int cupertinoTextFieldCupertinoTextField(Optional<NativeObj> groupId, Optional<BoxDecoration> decoration, Optional<EdgeInsetsGeometry> padding, Optional<String> placeholder, Optional<TextStyle> placeholderStyle, Optional<Widget> prefix, Optional<OverlayVisibilityMode> prefixMode, Optional<Widget> suffix, Optional<OverlayVisibilityMode> suffixMode, Optional<CrossAxisAlignment> crossAxisAlignment, Optional<OverlayVisibilityMode> clearButtonMode, Optional<String> clearButtonSemanticLabel, Optional<TextInputAction> textInputAction, Optional<TextCapitalization> textCapitalization, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> readOnly, Optional<Boolean> showCursor, Optional<Boolean> autofocus, Optional<String> obscuringCharacter, Optional<Boolean> obscureText, Optional<Boolean> autocorrect, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType, Optional<Boolean> enableSuggestions, OptionalInt maxLines, OptionalInt minLines, Optional<Boolean> expands, OptionalInt maxLength, Optional<MaxLengthEnforcement> maxLengthEnforcement, Optional<Consumer<String>> onChanged, Optional<Runnable> onEditingComplete, Optional<Consumer<String>> onSubmitted, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerDownEvent>> onTapUpOutside, Optional<Boolean> enabled, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Boolean> cursorOpacityAnimates, Optional<Color> cursorColor, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<Brightness> keyboardAppearance, Optional<EdgeInsets> scrollPadding, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> enableInteractiveSelection, Optional<Boolean> selectAllOnFocus, Optional<Runnable> onTap, Optional<List<String>> autofillHints, Optional<Clip> clipBehavior, Optional<String> restorationId, Optional<Boolean> scribbleEnabled, Optional<Boolean> stylusHandwritingEnabled, Optional<Boolean> enableIMEPersonalizedLearning, Optional<Boolean> enableInlinePrediction) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    groupId.ifPresent(v -> p.put("groupId", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    placeholder.ifPresent(v -> p.put("placeholder", v));
    placeholderStyle.ifPresent(v -> p.put("placeholderStyle", byId.get(v.getId())));
    prefix.ifPresent(v -> p.put("prefix", byId.get(v.getId())));
    prefixMode.ifPresent(v -> p.put("prefixMode", v.ordinal()));
    suffix.ifPresent(v -> p.put("suffix", byId.get(v.getId())));
    suffixMode.ifPresent(v -> p.put("suffixMode", v.ordinal()));
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    clearButtonMode.ifPresent(v -> p.put("clearButtonMode", v.ordinal()));
    clearButtonSemanticLabel.ifPresent(v -> p.put("clearButtonSemanticLabel", v));
    textInputAction.ifPresent(v -> p.put("textInputAction", v.ordinal()));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    showCursor.ifPresent(v -> p.put("showCursor", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    obscuringCharacter.ifPresent(v -> p.put("obscuringCharacter", v));
    obscureText.ifPresent(v -> p.put("obscureText", v));
    autocorrect.ifPresent(v -> p.put("autocorrect", v));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    enableSuggestions.ifPresent(v -> p.put("enableSuggestions", v));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    expands.ifPresent(v -> p.put("expands", v));
    if (maxLength.isPresent()) { p.put("maxLength", maxLength.getAsInt()); }
    maxLengthEnforcement.ifPresent(v -> p.put("maxLengthEnforcement", v.ordinal()));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onEditingComplete.isPresent()) { int __cb_onEditingComplete = nextCallbackId++; p.put("onEditingComplete", __cb_onEditingComplete); callbacks.put(__cb_onEditingComplete, onEditingComplete.get()); }
    if (onSubmitted.isPresent()) { int __cb_onSubmitted = nextCallbackId++; p.put("onSubmitted", __cb_onSubmitted); java.util.function.Consumer<String> __h_onSubmitted = onSubmitted.get(); callbacks.put(__cb_onSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onSubmitted.accept((String) v))); }
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onTapUpOutside != null) { p.put("onTapUpOutside", nextCallbackId++); }
    enabled.ifPresent(v -> p.put("enabled", v));
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorOpacityAnimates.ifPresent(v -> p.put("cursorOpacityAnimates", v));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    keyboardAppearance.ifPresent(v -> p.put("keyboardAppearance", v.ordinal()));
    scrollPadding.ifPresent(v -> p.put("scrollPadding", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    selectAllOnFocus.ifPresent(v -> p.put("selectAllOnFocus", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    autofillHints.ifPresent(v -> p.put("autofillHints", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    scribbleEnabled.ifPresent(v -> p.put("scribbleEnabled", v));
    stylusHandwritingEnabled.ifPresent(v -> p.put("stylusHandwritingEnabled", v));
    enableIMEPersonalizedLearning.ifPresent(v -> p.put("enableIMEPersonalizedLearning", v));
    enableInlinePrediction.ifPresent(v -> p.put("enableInlinePrediction", v));
    record(id, "cupertinoTextFieldCupertinoTextField", p);
    return id;
  }
  @Override
  public int cupertinoTextFieldBorderless(Optional<NativeObj> groupId, Optional<BoxDecoration> decoration, Optional<EdgeInsetsGeometry> padding, Optional<String> placeholder, Optional<TextStyle> placeholderStyle, Optional<Widget> prefix, Optional<OverlayVisibilityMode> prefixMode, Optional<Widget> suffix, Optional<OverlayVisibilityMode> suffixMode, Optional<CrossAxisAlignment> crossAxisAlignment, Optional<OverlayVisibilityMode> clearButtonMode, Optional<String> clearButtonSemanticLabel, Optional<TextInputAction> textInputAction, Optional<TextCapitalization> textCapitalization, Optional<TextStyle> style, Optional<TextAlign> textAlign, Optional<TextDirection> textDirection, Optional<Boolean> readOnly, Optional<Boolean> showCursor, Optional<Boolean> autofocus, Optional<String> obscuringCharacter, Optional<Boolean> obscureText, Optional<Boolean> autocorrect, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType, Optional<Boolean> enableSuggestions, OptionalInt maxLines, OptionalInt minLines, Optional<Boolean> expands, OptionalInt maxLength, Optional<MaxLengthEnforcement> maxLengthEnforcement, Optional<Consumer<String>> onChanged, Optional<Runnable> onEditingComplete, Optional<Consumer<String>> onSubmitted, Optional<Consumer<PointerDownEvent>> onTapOutside, Optional<Consumer<PointerDownEvent>> onTapUpOutside, Optional<Boolean> enabled, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Radius> cursorRadius, Optional<Boolean> cursorOpacityAnimates, Optional<Color> cursorColor, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<Brightness> keyboardAppearance, Optional<EdgeInsets> scrollPadding, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> enableInteractiveSelection, Optional<Boolean> selectAllOnFocus, Optional<Runnable> onTap, Optional<List<String>> autofillHints, Optional<Clip> clipBehavior, Optional<String> restorationId, Optional<Boolean> scribbleEnabled, Optional<Boolean> stylusHandwritingEnabled, Optional<Boolean> enableIMEPersonalizedLearning, Optional<Boolean> enableInlinePrediction) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    groupId.ifPresent(v -> p.put("groupId", byId.get(v.getId())));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    placeholder.ifPresent(v -> p.put("placeholder", v));
    placeholderStyle.ifPresent(v -> p.put("placeholderStyle", byId.get(v.getId())));
    prefix.ifPresent(v -> p.put("prefix", byId.get(v.getId())));
    prefixMode.ifPresent(v -> p.put("prefixMode", v.ordinal()));
    suffix.ifPresent(v -> p.put("suffix", byId.get(v.getId())));
    suffixMode.ifPresent(v -> p.put("suffixMode", v.ordinal()));
    crossAxisAlignment.ifPresent(v -> p.put("crossAxisAlignment", v.ordinal()));
    clearButtonMode.ifPresent(v -> p.put("clearButtonMode", v.ordinal()));
    clearButtonSemanticLabel.ifPresent(v -> p.put("clearButtonSemanticLabel", v));
    textInputAction.ifPresent(v -> p.put("textInputAction", v.ordinal()));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    showCursor.ifPresent(v -> p.put("showCursor", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    obscuringCharacter.ifPresent(v -> p.put("obscuringCharacter", v));
    obscureText.ifPresent(v -> p.put("obscureText", v));
    autocorrect.ifPresent(v -> p.put("autocorrect", v));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    enableSuggestions.ifPresent(v -> p.put("enableSuggestions", v));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    expands.ifPresent(v -> p.put("expands", v));
    if (maxLength.isPresent()) { p.put("maxLength", maxLength.getAsInt()); }
    maxLengthEnforcement.ifPresent(v -> p.put("maxLengthEnforcement", v.ordinal()));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onEditingComplete.isPresent()) { int __cb_onEditingComplete = nextCallbackId++; p.put("onEditingComplete", __cb_onEditingComplete); callbacks.put(__cb_onEditingComplete, onEditingComplete.get()); }
    if (onSubmitted.isPresent()) { int __cb_onSubmitted = nextCallbackId++; p.put("onSubmitted", __cb_onSubmitted); java.util.function.Consumer<String> __h_onSubmitted = onSubmitted.get(); callbacks.put(__cb_onSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onSubmitted.accept((String) v))); }
    if (onTapOutside != null) { p.put("onTapOutside", nextCallbackId++); }
    if (onTapUpOutside != null) { p.put("onTapUpOutside", nextCallbackId++); }
    enabled.ifPresent(v -> p.put("enabled", v));
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorRadius.ifPresent(v -> p.put("cursorRadius", byId.get(v.getId())));
    cursorOpacityAnimates.ifPresent(v -> p.put("cursorOpacityAnimates", v));
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    keyboardAppearance.ifPresent(v -> p.put("keyboardAppearance", v.ordinal()));
    scrollPadding.ifPresent(v -> p.put("scrollPadding", byId.get(v.getId())));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    selectAllOnFocus.ifPresent(v -> p.put("selectAllOnFocus", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    autofillHints.ifPresent(v -> p.put("autofillHints", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    scribbleEnabled.ifPresent(v -> p.put("scribbleEnabled", v));
    stylusHandwritingEnabled.ifPresent(v -> p.put("stylusHandwritingEnabled", v));
    enableIMEPersonalizedLearning.ifPresent(v -> p.put("enableIMEPersonalizedLearning", v));
    enableInlinePrediction.ifPresent(v -> p.put("enableInlinePrediction", v));
    record(id, "cupertinoTextFieldBorderless", p);
    return id;
  }

  @Override
  public int cupertinoCheckboxCupertinoCheckbox(Optional<Boolean> value, Optional<Boolean> tristate, Optional<Consumer<Boolean>> onChanged, Optional<Color> activeColor, Optional<Color> inactiveColor, Optional<Color> fillColor, Optional<Color> checkColor, Optional<Color> focusColor, Optional<Boolean> autofocus, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<String> semanticLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    value.ifPresent(v -> p.put("value", v));
    tristate.ifPresent(v -> p.put("tristate", v));
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<Boolean> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((Boolean) v))); }
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    inactiveColor.ifPresent(v -> p.put("inactiveColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    checkColor.ifPresent(v -> p.put("checkColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    record(id, "cupertinoCheckboxCupertinoCheckbox", p);
    return id;
  }

  @Override
  public int cupertinoExpansionTileCupertinoExpansionTile(Widget title, Widget child, Optional<ExpansionTileTransitionMode> transitionMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("title", byId.get(title.getId()));
    p.put("child", byId.get(child.getId()));
    transitionMode.ifPresent(v -> p.put("transitionMode", v.ordinal()));
    record(id, "cupertinoExpansionTileCupertinoExpansionTile", p);
    return id;
  }

  @Override
  public int cupertinoTimerPickerCupertinoTimerPicker(Optional<CupertinoTimerPickerMode> mode, Optional<Duration> initialTimerDuration, OptionalInt minuteInterval, OptionalInt secondInterval, Optional<AlignmentGeometry> alignment, Optional<Color> backgroundColor, OptionalDouble itemExtent, Consumer<Duration> onTimerDurationChanged, Optional<ChangeReportingBehavior> changeReportingBehavior, Optional<TriFunction<BuildContext, Integer, Integer, Widget>> selectionOverlayBuilder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    mode.ifPresent(v -> p.put("mode", v.ordinal()));
    initialTimerDuration.ifPresent(v -> p.put("initialTimerDuration", byId.get(v.getId())));
    if (minuteInterval.isPresent()) { p.put("minuteInterval", minuteInterval.getAsInt()); }
    if (secondInterval.isPresent()) { p.put("secondInterval", secondInterval.getAsInt()); }
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (itemExtent.isPresent()) { p.put("itemExtent", itemExtent.getAsDouble()); }
    p.put("onTimerDurationChanged", nextCallbackId++);
    changeReportingBehavior.ifPresent(v -> p.put("changeReportingBehavior", v.ordinal()));
    if (selectionOverlayBuilder != null) { p.put("selectionOverlayBuilder", nextCallbackId++); }
    record(id, "cupertinoTimerPickerCupertinoTimerPicker", p);
    return id;
  }

  @Override
  public int cupertinoNavigationBarBackButtonCupertinoNavigationBarBackButton(Optional<Color> color, Optional<String> previousPageTitle, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    previousPageTitle.ifPresent(v -> p.put("previousPageTitle", v));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "cupertinoNavigationBarBackButtonCupertinoNavigationBarBackButton", p);
    return id;
  }

  @Override
  public int cupertinoTabBarCupertinoTabBar(List<BottomNavigationBarItem> items, Optional<Consumer<Integer>> onTap, OptionalInt currentIndex, Optional<Color> backgroundColor, Optional<Color> activeColor, Optional<Color> inactiveColor, OptionalDouble iconSize, OptionalDouble height, Optional<Border> border) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("items", items.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); java.util.function.Consumer<Integer> __h_onTap = onTap.get(); callbacks.put(__cb_onTap, (java.util.function.Consumer<Object>)(v -> __h_onTap.accept(((Number) v).intValue()))); }
    if (currentIndex.isPresent()) { p.put("currentIndex", currentIndex.getAsInt()); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    inactiveColor.ifPresent(v -> p.put("inactiveColor", byId.get(v.getId())));
    if (iconSize.isPresent()) { p.put("iconSize", iconSize.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    border.ifPresent(v -> p.put("border", byId.get(v.getId())));
    record(id, "cupertinoTabBarCupertinoTabBar", p);
    return id;
  }

  @Override
  public int bottomNavigationBarItemBottomNavigationBarItem(Widget icon, Optional<String> label, Optional<Widget> activeIcon, Optional<Color> backgroundColor, Optional<String> tooltip, Optional<String> semanticsLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("icon", byId.get(icon.getId()));
    label.ifPresent(v -> p.put("label", v));
    activeIcon.ifPresent(v -> p.put("activeIcon", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    record(id, "bottomNavigationBarItemBottomNavigationBarItem", p);
    return id;
  }

  @Override
  public int cupertinoTabScaffoldCupertinoTabScaffold(CupertinoTabBar tabBar, BiFunction<BuildContext, Integer, Widget> tabBuilder, Optional<Color> backgroundColor, Optional<Boolean> resizeToAvoidBottomInset, Optional<String> restorationId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("tabBar", byId.get(tabBar.getId()));
    p.put("tabBuilder", nextCallbackId++);
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    resizeToAvoidBottomInset.ifPresent(v -> p.put("resizeToAvoidBottomInset", v));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    record(id, "cupertinoTabScaffoldCupertinoTabScaffold", p);
    return id;
  }

  @Override
  public int cupertinoContextMenuCupertinoContextMenu(List<Widget> actions, Widget child, Optional<Boolean> enableHapticFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("actions", actions.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    p.put("child", byId.get(child.getId()));
    enableHapticFeedback.ifPresent(v -> p.put("enableHapticFeedback", v));
    record(id, "cupertinoContextMenuCupertinoContextMenu", p);
    return id;
  }
  @Override
  public int cupertinoContextMenuBuilder(List<Widget> actions, BiFunction<BuildContext, Animation, Widget> builder, Optional<Boolean> enableHapticFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("actions", actions.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    p.put("builder", nextCallbackId++);
    enableHapticFeedback.ifPresent(v -> p.put("enableHapticFeedback", v));
    record(id, "cupertinoContextMenuBuilder", p);
    return id;
  }

  @Override
  public int cupertinoContextMenuActionCupertinoContextMenuAction(Widget child, Optional<Boolean> isDefaultAction, Optional<Boolean> isDestructiveAction, Optional<Runnable> onPressed, Optional<IconData> trailingIcon) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    isDefaultAction.ifPresent(v -> p.put("isDefaultAction", v));
    isDestructiveAction.ifPresent(v -> p.put("isDestructiveAction", v));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    trailingIcon.ifPresent(v -> p.put("trailingIcon", byId.get(v.getId())));
    record(id, "cupertinoContextMenuActionCupertinoContextMenuAction", p);
    return id;
  }

  @Override
  public int layoutBuilderLayoutBuilder(BiFunction<BuildContext, BoxConstraints, Widget> builder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("builder", nextCallbackId++);
    record(id, "layoutBuilderLayoutBuilder", p);
    return id;
  }

  @Override
  public int orientationBuilderOrientationBuilder(BiFunction<BuildContext, Orientation, Widget> builder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("builder", nextCallbackId++);
    record(id, "orientationBuilderOrientationBuilder", p);
    return id;
  }

  @Override
  public int iconThemeIconTheme(IconThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "iconThemeIconTheme", p);
    return id;
  }
  @Override
  public int iconThemeMerge(IconThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "iconThemeMerge", p);
    return id;
  }
  @Override
  public int iconThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "iconThemeOf", p);
    return id;
  }

  @Override
  public int backButtonBackButton(Optional<Color> color, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "backButtonBackButton", p);
    return id;
  }

  @Override
  public int closeButtonCloseButton(Optional<Color> color, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "closeButtonCloseButton", p);
    return id;
  }

  @Override
  public int drawerButtonDrawerButton(Optional<Color> color, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "drawerButtonDrawerButton", p);
    return id;
  }

  @Override
  public int endDrawerButtonEndDrawerButton(Optional<Color> color, Optional<Runnable> onPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    record(id, "endDrawerButtonEndDrawerButton", p);
    return id;
  }

  @Override
  public int backButtonIconBackButtonIcon() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "backButtonIconBackButtonIcon", p);
    return id;
  }

  @Override
  public int closeButtonIconCloseButtonIcon() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "closeButtonIconCloseButtonIcon", p);
    return id;
  }

  @Override
  public int drawerButtonIconDrawerButtonIcon() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "drawerButtonIconDrawerButtonIcon", p);
    return id;
  }

  @Override
  public int endDrawerButtonIconEndDrawerButtonIcon() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "endDrawerButtonIconEndDrawerButtonIcon", p);
    return id;
  }

  @Override
  public int animatedThemeAnimatedTheme(ThemeData data, Optional<Curve> curve, Optional<Duration> duration, Optional<Runnable> onEnd, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    duration.ifPresent(v -> p.put("duration", byId.get(v.getId())));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    p.put("child", byId.get(child.getId()));
    record(id, "animatedThemeAnimatedTheme", p);
    return id;
  }

  @Override
  public int aboutDialogAboutDialog(Optional<String> applicationName, Optional<String> applicationVersion, Optional<Widget> applicationIcon, Optional<String> applicationLegalese, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    applicationName.ifPresent(v -> p.put("applicationName", v));
    applicationVersion.ifPresent(v -> p.put("applicationVersion", v));
    applicationIcon.ifPresent(v -> p.put("applicationIcon", byId.get(v.getId())));
    applicationLegalese.ifPresent(v -> p.put("applicationLegalese", v));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "aboutDialogAboutDialog", p);
    return id;
  }
  @Override
  public int aboutDialogAdaptive(Optional<String> applicationName, Optional<String> applicationVersion, Optional<Widget> applicationIcon, Optional<String> applicationLegalese, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    applicationName.ifPresent(v -> p.put("applicationName", v));
    applicationVersion.ifPresent(v -> p.put("applicationVersion", v));
    applicationIcon.ifPresent(v -> p.put("applicationIcon", byId.get(v.getId())));
    applicationLegalese.ifPresent(v -> p.put("applicationLegalese", v));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "aboutDialogAdaptive", p);
    return id;
  }

  @Override
  public int focusFocus(Widget child, Optional<Boolean> autofocus, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> canRequestFocus, Optional<Boolean> skipTraversal, Optional<Boolean> descendantsAreFocusable, Optional<Boolean> descendantsAreTraversable, Optional<Boolean> includeSemantics, Optional<String> debugLabel) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    canRequestFocus.ifPresent(v -> p.put("canRequestFocus", v));
    skipTraversal.ifPresent(v -> p.put("skipTraversal", v));
    descendantsAreFocusable.ifPresent(v -> p.put("descendantsAreFocusable", v));
    descendantsAreTraversable.ifPresent(v -> p.put("descendantsAreTraversable", v));
    includeSemantics.ifPresent(v -> p.put("includeSemantics", v));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    record(id, "focusFocus", p);
    return id;
  }
  @Override
  public int focusIsAt(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "focusIsAt", p);
    return id;
  }

  @Override
  public int focusScopeFocusScope(Widget child, Optional<Boolean> autofocus, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> canRequestFocus, Optional<Boolean> skipTraversal, Optional<String> debugLabel, Optional<Boolean> includeSemantics, Optional<Boolean> descendantsAreFocusable, Optional<Boolean> descendantsAreTraversable) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    canRequestFocus.ifPresent(v -> p.put("canRequestFocus", v));
    skipTraversal.ifPresent(v -> p.put("skipTraversal", v));
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    includeSemantics.ifPresent(v -> p.put("includeSemantics", v));
    descendantsAreFocusable.ifPresent(v -> p.put("descendantsAreFocusable", v));
    descendantsAreTraversable.ifPresent(v -> p.put("descendantsAreTraversable", v));
    record(id, "focusScopeFocusScope", p);
    return id;
  }

  @Override
  public int formForm(Widget child, Optional<Boolean> canPop, Optional<Consumer<Boolean>> onPopInvoked, Optional<BiConsumer<Boolean, NativeObj>> onPopInvokedWithResult, Optional<Supplier<Future<Boolean>>> onWillPop, Optional<Runnable> onChanged, Optional<AutovalidateMode> autovalidateMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    canPop.ifPresent(v -> p.put("canPop", v));
    if (onPopInvoked.isPresent()) { int __cb_onPopInvoked = nextCallbackId++; p.put("onPopInvoked", __cb_onPopInvoked); java.util.function.Consumer<Boolean> __h_onPopInvoked = onPopInvoked.get(); callbacks.put(__cb_onPopInvoked, (java.util.function.Consumer<Object>)(v -> __h_onPopInvoked.accept((Boolean) v))); }
    if (onPopInvokedWithResult != null) { p.put("onPopInvokedWithResult", nextCallbackId++); }
    if (onWillPop.isPresent()) { int __cb_onWillPop = nextCallbackId++; p.put("onWillPop", __cb_onWillPop); callbacks.put(__cb_onWillPop, onWillPop.get()); }
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); callbacks.put(__cb_onChanged, onChanged.get()); }
    autovalidateMode.ifPresent(v -> p.put("autovalidateMode", v.ordinal()));
    record(id, "formForm", p);
    return id;
  }

  @Override
  public int primaryScrollControllerNone(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "primaryScrollControllerNone", p);
    return id;
  }
  @Override
  public int primaryScrollControllerShouldInherit(BuildContext context, Axis scrollDirection) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    p.put("scrollDirection", scrollDirection.ordinal());
    record(id, "primaryScrollControllerShouldInherit", p);
    return id;
  }

  @Override
  public int statefulBuilderStatefulBuilder(BiFunction<BuildContext, Consumer<Runnable>, Widget> builder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("builder", nextCallbackId++);
    record(id, "statefulBuilderStatefulBuilder", p);
    return id;
  }

  @Override
  public int tableCellTableCell(Optional<TableCellVerticalAlignment> verticalAlignment, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    verticalAlignment.ifPresent(v -> p.put("verticalAlignment", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "tableCellTableCell", p);
    return id;
  }

  @Override
  public int imageNetwork(String src, OptionalDouble scale, Optional<QuadFunction<BuildContext, Widget, Integer, Boolean, Widget>> frameBuilder, Optional<String> semanticLabel, Optional<Boolean> excludeFromSemantics, OptionalDouble width, OptionalDouble height, Optional<Color> color, Optional<Animation> opacity, Optional<BlendMode> colorBlendMode, Optional<BoxFit> fit, Optional<AlignmentGeometry> alignment, Optional<ImageRepeat> repeat, Optional<Boolean> matchTextDirection, Optional<Boolean> gaplessPlayback, Optional<FilterQuality> filterQuality, Optional<Boolean> isAntiAlias, OptionalInt cacheWidth, OptionalInt cacheHeight, Optional<Boolean> useLogicalCacheSize, Optional<WebHtmlElementStrategy> webHtmlElementStrategy) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("src", src);
    if (scale.isPresent()) { p.put("scale", scale.getAsDouble()); }
    if (frameBuilder != null) { p.put("frameBuilder", nextCallbackId++); }
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    opacity.ifPresent(v -> p.put("opacity", byId.get(v.getId())));
    colorBlendMode.ifPresent(v -> p.put("colorBlendMode", v.ordinal()));
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    repeat.ifPresent(v -> p.put("repeat", v.ordinal()));
    matchTextDirection.ifPresent(v -> p.put("matchTextDirection", v));
    gaplessPlayback.ifPresent(v -> p.put("gaplessPlayback", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    isAntiAlias.ifPresent(v -> p.put("isAntiAlias", v));
    if (cacheWidth.isPresent()) { p.put("cacheWidth", cacheWidth.getAsInt()); }
    if (cacheHeight.isPresent()) { p.put("cacheHeight", cacheHeight.getAsInt()); }
    useLogicalCacheSize.ifPresent(v -> p.put("useLogicalCacheSize", v));
    webHtmlElementStrategy.ifPresent(v -> p.put("webHtmlElementStrategy", v.ordinal()));
    record(id, "imageNetwork", p);
    return id;
  }
  @Override
  public int imageAsset(String name, Optional<QuadFunction<BuildContext, Widget, Integer, Boolean, Widget>> frameBuilder, Optional<String> semanticLabel, Optional<Boolean> excludeFromSemantics, OptionalDouble scale, OptionalDouble width, OptionalDouble height, Optional<Color> color, Optional<Animation> opacity, Optional<BlendMode> colorBlendMode, Optional<BoxFit> fit, Optional<AlignmentGeometry> alignment, Optional<ImageRepeat> repeat, Optional<Boolean> matchTextDirection, Optional<Boolean> gaplessPlayback, Optional<Boolean> isAntiAlias, Optional<String> _package, Optional<FilterQuality> filterQuality, OptionalInt cacheWidth, OptionalInt cacheHeight, Optional<Boolean> useLogicalCacheSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("name", name);
    if (frameBuilder != null) { p.put("frameBuilder", nextCallbackId++); }
    semanticLabel.ifPresent(v -> p.put("semanticLabel", v));
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    if (scale.isPresent()) { p.put("scale", scale.getAsDouble()); }
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    opacity.ifPresent(v -> p.put("opacity", byId.get(v.getId())));
    colorBlendMode.ifPresent(v -> p.put("colorBlendMode", v.ordinal()));
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    repeat.ifPresent(v -> p.put("repeat", v.ordinal()));
    matchTextDirection.ifPresent(v -> p.put("matchTextDirection", v));
    gaplessPlayback.ifPresent(v -> p.put("gaplessPlayback", v));
    isAntiAlias.ifPresent(v -> p.put("isAntiAlias", v));
    _package.ifPresent(v -> p.put("package", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    if (cacheWidth.isPresent()) { p.put("cacheWidth", cacheWidth.getAsInt()); }
    if (cacheHeight.isPresent()) { p.put("cacheHeight", cacheHeight.getAsInt()); }
    useLogicalCacheSize.ifPresent(v -> p.put("useLogicalCacheSize", v));
    record(id, "imageAsset", p);
    return id;
  }

  @Override
  public int buttonBarButtonBar(Optional<MainAxisAlignment> alignment, Optional<MainAxisSize> mainAxisSize, Optional<ButtonTextTheme> buttonTextTheme, OptionalDouble buttonMinWidth, OptionalDouble buttonHeight, Optional<EdgeInsetsGeometry> buttonPadding, Optional<Boolean> buttonAlignedDropdown, Optional<ButtonBarLayoutBehavior> layoutBehavior, Optional<VerticalDirection> overflowDirection, OptionalDouble overflowButtonSpacing, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    alignment.ifPresent(v -> p.put("alignment", v.ordinal()));
    mainAxisSize.ifPresent(v -> p.put("mainAxisSize", v.ordinal()));
    buttonTextTheme.ifPresent(v -> p.put("buttonTextTheme", v.ordinal()));
    if (buttonMinWidth.isPresent()) { p.put("buttonMinWidth", buttonMinWidth.getAsDouble()); }
    if (buttonHeight.isPresent()) { p.put("buttonHeight", buttonHeight.getAsDouble()); }
    buttonPadding.ifPresent(v -> p.put("buttonPadding", byId.get(v.getId())));
    buttonAlignedDropdown.ifPresent(v -> p.put("buttonAlignedDropdown", v));
    layoutBehavior.ifPresent(v -> p.put("layoutBehavior", v.ordinal()));
    overflowDirection.ifPresent(v -> p.put("overflowDirection", v.ordinal()));
    if (overflowButtonSpacing.isPresent()) { p.put("overflowButtonSpacing", overflowButtonSpacing.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "buttonBarButtonBar", p);
    return id;
  }

  @Override
  public int bottomSheetBottomSheet(Optional<AnimationController> animationController, Optional<Boolean> enableDrag, Optional<Boolean> showDragHandle, Optional<Color> dragHandleColor, Optional<Consumer<DragStartDetails>> onDragStart, Optional<BiConsumer<DragEndDetails, Boolean>> onDragEnd, Optional<Color> backgroundColor, Optional<Color> shadowColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Clip> clipBehavior, Optional<BoxConstraints> constraints, Runnable onClosing, Function<BuildContext, Widget> builder) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    animationController.ifPresent(v -> p.put("animationController", byId.get(v.getId())));
    enableDrag.ifPresent(v -> p.put("enableDrag", v));
    showDragHandle.ifPresent(v -> p.put("showDragHandle", v));
    dragHandleColor.ifPresent(v -> p.put("dragHandleColor", byId.get(v.getId())));
    if (onDragStart != null) { p.put("onDragStart", nextCallbackId++); }
    if (onDragEnd != null) { p.put("onDragEnd", nextCallbackId++); }
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    int __cb_onClosing = nextCallbackId++; p.put("onClosing", __cb_onClosing); callbacks.put(__cb_onClosing, onClosing);
    p.put("builder", nextCallbackId++);
    record(id, "bottomSheetBottomSheet", p);
    return id;
  }
  @Override
  public int bottomSheetCreateAnimationController(TickerProvider vsync) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("vsync", byId.get(vsync.getId()));
    record(id, "bottomSheetCreateAnimationController", p);
    return id;
  }

  @Override
  public int rangeValuesRangeValues(double start, double end) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("start", start);
    p.put("end", end);
    record(id, "rangeValuesRangeValues", p);
    return id;
  }

  @Override
  public int dropdownMenuThemeDropdownMenuTheme(DropdownMenuThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "dropdownMenuThemeDropdownMenuTheme", p);
    return id;
  }
  @Override
  public int dropdownMenuThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "dropdownMenuThemeOf", p);
    return id;
  }
  @Override
  public int dropdownMenuThemeMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "dropdownMenuThemeMaybeOf", p);
    return id;
  }

  @Override
  public int drawerControllerDrawerController(Widget child, DrawerAlignment alignment, Optional<Boolean> isDrawerOpen, Optional<Consumer<Boolean>> drawerCallback, Optional<DragStartBehavior> dragStartBehavior, Optional<Color> scrimColor, OptionalDouble edgeDragWidth, Optional<Boolean> enableOpenDragGesture, Optional<Boolean> drawerBarrierDismissible) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("alignment", alignment.ordinal());
    isDrawerOpen.ifPresent(v -> p.put("isDrawerOpen", v));
    if (drawerCallback.isPresent()) { int __cb_drawerCallback = nextCallbackId++; p.put("drawerCallback", __cb_drawerCallback); java.util.function.Consumer<Boolean> __h_drawerCallback = drawerCallback.get(); callbacks.put(__cb_drawerCallback, (java.util.function.Consumer<Object>)(v -> __h_drawerCallback.accept((Boolean) v))); }
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    scrimColor.ifPresent(v -> p.put("scrimColor", byId.get(v.getId())));
    if (edgeDragWidth.isPresent()) { p.put("edgeDragWidth", edgeDragWidth.getAsDouble()); }
    enableOpenDragGesture.ifPresent(v -> p.put("enableOpenDragGesture", v));
    drawerBarrierDismissible.ifPresent(v -> p.put("drawerBarrierDismissible", v));
    record(id, "drawerControllerDrawerController", p);
    return id;
  }
  @Override
  public int drawerControllerMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "drawerControllerMaybeOf", p);
    return id;
  }
  @Override
  public int drawerControllerOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "drawerControllerOf", p);
    return id;
  }

  @Override
  public int appBarThemeAppBarTheme(Optional<Color> color, Optional<Color> backgroundColor, Optional<Color> foregroundColor, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> centerTitle, OptionalDouble titleSpacing, OptionalDouble leadingWidth, OptionalDouble toolbarHeight, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<EdgeInsetsGeometry> actionsPadding, Optional<AppBarThemeData> data, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    if (toolbarHeight.isPresent()) { p.put("toolbarHeight", toolbarHeight.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    data.ifPresent(v -> p.put("data", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "appBarThemeAppBarTheme", p);
    return id;
  }
  @Override
  public int appBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "appBarThemeOf", p);
    return id;
  }
  @Override
  public int appBarThemeLerp(AppBarTheme a, AppBarTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "appBarThemeLerp", p);
    return id;
  }

  @Override
  public int cardThemeCardTheme(Optional<Clip> clipBehavior, Optional<Color> color, Optional<Color> surfaceTintColor, Optional<Color> shadowColor, OptionalDouble elevation, Optional<EdgeInsetsGeometry> margin, Optional<ShapeBorder> shape, Optional<CardThemeData> data, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    data.ifPresent(v -> p.put("data", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "cardThemeCardTheme", p);
    return id;
  }
  @Override
  public int cardThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "cardThemeOf", p);
    return id;
  }
  @Override
  public int cardThemeLerp(CardTheme a, CardTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "cardThemeLerp", p);
    return id;
  }

  @Override
  public int dialogThemeDialogTheme(Optional<Color> backgroundColor, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<ShapeBorder> shape, Optional<AlignmentGeometry> alignment, Optional<Color> iconColor, Optional<TextStyle> titleTextStyle, Optional<TextStyle> contentTextStyle, Optional<EdgeInsetsGeometry> actionsPadding, Optional<Color> barrierColor, Optional<EdgeInsets> insetPadding, Optional<Clip> clipBehavior, Optional<DialogThemeData> data, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    iconColor.ifPresent(v -> p.put("iconColor", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    contentTextStyle.ifPresent(v -> p.put("contentTextStyle", byId.get(v.getId())));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    barrierColor.ifPresent(v -> p.put("barrierColor", byId.get(v.getId())));
    insetPadding.ifPresent(v -> p.put("insetPadding", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    data.ifPresent(v -> p.put("data", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "dialogThemeDialogTheme", p);
    return id;
  }
  @Override
  public int dialogThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "dialogThemeOf", p);
    return id;
  }
  @Override
  public int dialogThemeLerp(DialogTheme a, DialogTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "dialogThemeLerp", p);
    return id;
  }

  @Override
  public int dividerThemeDividerTheme(DividerThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "dividerThemeDividerTheme", p);
    return id;
  }
  @Override
  public int dividerThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "dividerThemeOf", p);
    return id;
  }

  @Override
  public int chipThemeChipTheme(ChipThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "chipThemeChipTheme", p);
    return id;
  }
  @Override
  public int chipThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "chipThemeOf", p);
    return id;
  }

  @Override
  public int checkboxThemeCheckboxTheme(CheckboxThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "checkboxThemeCheckboxTheme", p);
    return id;
  }
  @Override
  public int checkboxThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "checkboxThemeOf", p);
    return id;
  }

  @Override
  public int radioThemeRadioTheme(RadioThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "radioThemeRadioTheme", p);
    return id;
  }
  @Override
  public int radioThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "radioThemeOf", p);
    return id;
  }

  @Override
  public int switchThemeSwitchTheme(SwitchThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "switchThemeSwitchTheme", p);
    return id;
  }
  @Override
  public int switchThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "switchThemeOf", p);
    return id;
  }

  @Override
  public int sliderThemeSliderTheme(SliderThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "sliderThemeSliderTheme", p);
    return id;
  }
  @Override
  public int sliderThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "sliderThemeOf", p);
    return id;
  }

  @Override
  public int tabBarThemeTabBarTheme(Optional<Decoration> indicator, Optional<Color> indicatorColor, Optional<TabBarIndicatorSize> indicatorSize, Optional<Color> dividerColor, OptionalDouble dividerHeight, Optional<Color> labelColor, Optional<EdgeInsetsGeometry> labelPadding, Optional<TextStyle> labelStyle, Optional<Color> unselectedLabelColor, Optional<TextStyle> unselectedLabelStyle, Optional<Color> overlayColor, Optional<TabAlignment> tabAlignment, Optional<TabIndicatorAnimation> indicatorAnimation, Optional<TabBarThemeData> data, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    indicator.ifPresent(v -> p.put("indicator", byId.get(v.getId())));
    indicatorColor.ifPresent(v -> p.put("indicatorColor", byId.get(v.getId())));
    indicatorSize.ifPresent(v -> p.put("indicatorSize", v.ordinal()));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    if (dividerHeight.isPresent()) { p.put("dividerHeight", dividerHeight.getAsDouble()); }
    labelColor.ifPresent(v -> p.put("labelColor", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    unselectedLabelColor.ifPresent(v -> p.put("unselectedLabelColor", byId.get(v.getId())));
    unselectedLabelStyle.ifPresent(v -> p.put("unselectedLabelStyle", byId.get(v.getId())));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    tabAlignment.ifPresent(v -> p.put("tabAlignment", v.ordinal()));
    indicatorAnimation.ifPresent(v -> p.put("indicatorAnimation", v.ordinal()));
    data.ifPresent(v -> p.put("data", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "tabBarThemeTabBarTheme", p);
    return id;
  }
  @Override
  public int tabBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "tabBarThemeOf", p);
    return id;
  }
  @Override
  public int tabBarThemeLerp(TabBarTheme a, TabBarTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "tabBarThemeLerp", p);
    return id;
  }

  @Override
  public int tooltipThemeTooltipTheme(TooltipThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "tooltipThemeTooltipTheme", p);
    return id;
  }
  @Override
  public int tooltipThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "tooltipThemeOf", p);
    return id;
  }

  @Override
  public int snackBarThemeSnackBarTheme(SnackBarThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "snackBarThemeSnackBarTheme", p);
    return id;
  }
  @Override
  public int snackBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "snackBarThemeOf", p);
    return id;
  }

  @Override
  public int badgeThemeBadgeTheme(BadgeThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "badgeThemeBadgeTheme", p);
    return id;
  }
  @Override
  public int badgeThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "badgeThemeOf", p);
    return id;
  }

  @Override
  public int progressIndicatorThemeProgressIndicatorTheme(ProgressIndicatorThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "progressIndicatorThemeProgressIndicatorTheme", p);
    return id;
  }
  @Override
  public int progressIndicatorThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "progressIndicatorThemeOf", p);
    return id;
  }

  @Override
  public int popupMenuThemePopupMenuTheme(PopupMenuThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "popupMenuThemePopupMenuTheme", p);
    return id;
  }
  @Override
  public int popupMenuThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "popupMenuThemeOf", p);
    return id;
  }

  @Override
  public int bottomNavigationBarThemeBottomNavigationBarTheme(BottomNavigationBarThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "bottomNavigationBarThemeBottomNavigationBarTheme", p);
    return id;
  }
  @Override
  public int bottomNavigationBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "bottomNavigationBarThemeOf", p);
    return id;
  }

  @Override
  public int drawerThemeDrawerTheme(DrawerThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "drawerThemeDrawerTheme", p);
    return id;
  }
  @Override
  public int drawerThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "drawerThemeOf", p);
    return id;
  }

  @Override
  public int navigationBarThemeNavigationBarTheme(NavigationBarThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "navigationBarThemeNavigationBarTheme", p);
    return id;
  }
  @Override
  public int navigationBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "navigationBarThemeOf", p);
    return id;
  }

  @Override
  public int navigationDrawerThemeNavigationDrawerTheme(NavigationDrawerThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "navigationDrawerThemeNavigationDrawerTheme", p);
    return id;
  }
  @Override
  public int navigationDrawerThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "navigationDrawerThemeOf", p);
    return id;
  }

  @Override
  public int navigationRailThemeNavigationRailTheme(NavigationRailThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "navigationRailThemeNavigationRailTheme", p);
    return id;
  }
  @Override
  public int navigationRailThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "navigationRailThemeOf", p);
    return id;
  }

  @Override
  public int menuThemeMenuTheme(MenuThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "menuThemeMenuTheme", p);
    return id;
  }
  @Override
  public int menuThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "menuThemeOf", p);
    return id;
  }

  @Override
  public int menuBarThemeMenuBarTheme(MenuBarThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "menuBarThemeMenuBarTheme", p);
    return id;
  }
  @Override
  public int menuBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "menuBarThemeOf", p);
    return id;
  }

  @Override
  public int menuButtonThemeMenuButtonTheme(MenuButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "menuButtonThemeMenuButtonTheme", p);
    return id;
  }
  @Override
  public int menuButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "menuButtonThemeOf", p);
    return id;
  }

  @Override
  public int searchBarThemeSearchBarTheme(SearchBarThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "searchBarThemeSearchBarTheme", p);
    return id;
  }
  @Override
  public int searchBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "searchBarThemeOf", p);
    return id;
  }

  @Override
  public int searchViewThemeSearchViewTheme(SearchViewThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "searchViewThemeSearchViewTheme", p);
    return id;
  }
  @Override
  public int searchViewThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "searchViewThemeOf", p);
    return id;
  }

  @Override
  public int expansionTileThemeExpansionTileTheme(ExpansionTileThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "expansionTileThemeExpansionTileTheme", p);
    return id;
  }
  @Override
  public int expansionTileThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "expansionTileThemeOf", p);
    return id;
  }

  @Override
  public int textSelectionThemeTextSelectionTheme(TextSelectionThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "textSelectionThemeTextSelectionTheme", p);
    return id;
  }
  @Override
  public int textSelectionThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "textSelectionThemeOf", p);
    return id;
  }

  @Override
  public int datePickerThemeDatePickerTheme(DatePickerThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "datePickerThemeDatePickerTheme", p);
    return id;
  }
  @Override
  public int datePickerThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "datePickerThemeOf", p);
    return id;
  }
  @Override
  public int datePickerThemeMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "datePickerThemeMaybeOf", p);
    return id;
  }
  @Override
  public int datePickerThemeDefaults(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "datePickerThemeDefaults", p);
    return id;
  }

  @Override
  public int timePickerThemeTimePickerTheme(TimePickerThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "timePickerThemeTimePickerTheme", p);
    return id;
  }
  @Override
  public int timePickerThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "timePickerThemeOf", p);
    return id;
  }

  @Override
  public int elevatedButtonThemeElevatedButtonTheme(ElevatedButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "elevatedButtonThemeElevatedButtonTheme", p);
    return id;
  }
  @Override
  public int elevatedButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "elevatedButtonThemeOf", p);
    return id;
  }

  @Override
  public int textButtonThemeTextButtonTheme(TextButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "textButtonThemeTextButtonTheme", p);
    return id;
  }
  @Override
  public int textButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "textButtonThemeOf", p);
    return id;
  }

  @Override
  public int outlinedButtonThemeOutlinedButtonTheme(OutlinedButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "outlinedButtonThemeOutlinedButtonTheme", p);
    return id;
  }
  @Override
  public int outlinedButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "outlinedButtonThemeOf", p);
    return id;
  }

  @Override
  public int filledButtonThemeFilledButtonTheme(FilledButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "filledButtonThemeFilledButtonTheme", p);
    return id;
  }
  @Override
  public int filledButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "filledButtonThemeOf", p);
    return id;
  }

  @Override
  public int iconButtonThemeIconButtonTheme(IconButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "iconButtonThemeIconButtonTheme", p);
    return id;
  }
  @Override
  public int iconButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "iconButtonThemeOf", p);
    return id;
  }

  @Override
  public int floatingActionButtonThemeFloatingActionButtonTheme(FloatingActionButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "floatingActionButtonThemeFloatingActionButtonTheme", p);
    return id;
  }
  @Override
  public int floatingActionButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "floatingActionButtonThemeOf", p);
    return id;
  }

  @Override
  public int segmentedButtonThemeSegmentedButtonTheme(SegmentedButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "segmentedButtonThemeSegmentedButtonTheme", p);
    return id;
  }
  @Override
  public int segmentedButtonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "segmentedButtonThemeOf", p);
    return id;
  }
  @Override
  public int segmentedButtonThemeMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "segmentedButtonThemeMaybeOf", p);
    return id;
  }

  @Override
  public int dataTableThemeDataTableTheme(DataTableThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "dataTableThemeDataTableTheme", p);
    return id;
  }
  @Override
  public int dataTableThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "dataTableThemeOf", p);
    return id;
  }

  @Override
  public int toggleButtonsThemeToggleButtonsTheme(ToggleButtonsThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "toggleButtonsThemeToggleButtonsTheme", p);
    return id;
  }
  @Override
  public int toggleButtonsThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "toggleButtonsThemeOf", p);
    return id;
  }

  @Override
  public int actionIconThemeActionIconTheme(ActionIconThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "actionIconThemeActionIconTheme", p);
    return id;
  }
  @Override
  public int actionIconThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "actionIconThemeOf", p);
    return id;
  }

  @Override
  public int carouselViewThemeCarouselViewTheme(CarouselViewThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "carouselViewThemeCarouselViewTheme", p);
    return id;
  }
  @Override
  public int carouselViewThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "carouselViewThemeOf", p);
    return id;
  }

  @Override
  public int bottomAppBarThemeBottomAppBarTheme(Optional<Color> color, OptionalDouble elevation, OptionalDouble height, Optional<Color> surfaceTintColor, Optional<Color> shadowColor, Optional<EdgeInsetsGeometry> padding, Optional<BottomAppBarThemeData> data, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    data.ifPresent(v -> p.put("data", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "bottomAppBarThemeBottomAppBarTheme", p);
    return id;
  }
  @Override
  public int bottomAppBarThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "bottomAppBarThemeOf", p);
    return id;
  }
  @Override
  public int bottomAppBarThemeLerp(BottomAppBarTheme a, BottomAppBarTheme b, double t) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("a", byId.get(a.getId()));
    p.put("b", byId.get(b.getId()));
    p.put("t", t);
    record(id, "bottomAppBarThemeLerp", p);
    return id;
  }

  @Override
  public int buttonThemeButtonTheme(Optional<ButtonTextTheme> textTheme, Optional<ButtonBarLayoutBehavior> layoutBehavior, OptionalDouble minWidth, OptionalDouble height, Optional<EdgeInsetsGeometry> padding, Optional<ShapeBorder> shape, Optional<Boolean> alignedDropdown, Optional<Color> buttonColor, Optional<Color> disabledColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<ColorScheme> colorScheme, Optional<MaterialTapTargetSize> materialTapTargetSize, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    textTheme.ifPresent(v -> p.put("textTheme", v.ordinal()));
    layoutBehavior.ifPresent(v -> p.put("layoutBehavior", v.ordinal()));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    alignedDropdown.ifPresent(v -> p.put("alignedDropdown", v));
    buttonColor.ifPresent(v -> p.put("buttonColor", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    colorScheme.ifPresent(v -> p.put("colorScheme", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "buttonThemeButtonTheme", p);
    return id;
  }
  @Override
  public int buttonThemeFromButtonThemeData(ButtonThemeData data, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("data", byId.get(data.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "buttonThemeFromButtonThemeData", p);
    return id;
  }
  @Override
  public int buttonThemeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "buttonThemeOf", p);
    return id;
  }

  @Override
  public int materialButtonMaterialButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHighlightChanged, Optional<ButtonTextTheme> textTheme, Optional<Color> textColor, Optional<Color> disabledTextColor, Optional<Color> color, Optional<Color> disabledColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, Optional<Brightness> colorBrightness, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<ShapeBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Duration> animationDuration, OptionalDouble minWidth, OptionalDouble height, Optional<Boolean> enableFeedback, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHighlightChanged.isPresent()) { int __cb_onHighlightChanged = nextCallbackId++; p.put("onHighlightChanged", __cb_onHighlightChanged); java.util.function.Consumer<Boolean> __h_onHighlightChanged = onHighlightChanged.get(); callbacks.put(__cb_onHighlightChanged, (java.util.function.Consumer<Object>)(v -> __h_onHighlightChanged.accept((Boolean) v))); }
    textTheme.ifPresent(v -> p.put("textTheme", v.ordinal()));
    textColor.ifPresent(v -> p.put("textColor", byId.get(v.getId())));
    disabledTextColor.ifPresent(v -> p.put("disabledTextColor", byId.get(v.getId())));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    colorBrightness.ifPresent(v -> p.put("colorBrightness", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    if (minWidth.isPresent()) { p.put("minWidth", minWidth.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "materialButtonMaterialButton", p);
    return id;
  }

  @Override
  public int rawMaterialButtonRawMaterialButton(Optional<Runnable> onPressed, Optional<Runnable> onLongPress, Optional<Consumer<Boolean>> onHighlightChanged, Optional<TextStyle> textStyle, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Color> hoverColor, Optional<Color> highlightColor, Optional<Color> splashColor, OptionalDouble elevation, OptionalDouble focusElevation, OptionalDouble hoverElevation, OptionalDouble highlightElevation, OptionalDouble disabledElevation, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<BoxConstraints> constraints, Optional<ShapeBorder> shape, Optional<Duration> animationDuration, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<MaterialTapTargetSize> materialTapTargetSize, Optional<Widget> child, Optional<Boolean> enableFeedback) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onHighlightChanged.isPresent()) { int __cb_onHighlightChanged = nextCallbackId++; p.put("onHighlightChanged", __cb_onHighlightChanged); java.util.function.Consumer<Boolean> __h_onHighlightChanged = onHighlightChanged.get(); callbacks.put(__cb_onHighlightChanged, (java.util.function.Consumer<Object>)(v -> __h_onHighlightChanged.accept((Boolean) v))); }
    textStyle.ifPresent(v -> p.put("textStyle", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    hoverColor.ifPresent(v -> p.put("hoverColor", byId.get(v.getId())));
    highlightColor.ifPresent(v -> p.put("highlightColor", byId.get(v.getId())));
    splashColor.ifPresent(v -> p.put("splashColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (focusElevation.isPresent()) { p.put("focusElevation", focusElevation.getAsDouble()); }
    if (hoverElevation.isPresent()) { p.put("hoverElevation", hoverElevation.getAsDouble()); }
    if (highlightElevation.isPresent()) { p.put("highlightElevation", highlightElevation.getAsDouble()); }
    if (disabledElevation.isPresent()) { p.put("disabledElevation", disabledElevation.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    constraints.ifPresent(v -> p.put("constraints", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    animationDuration.ifPresent(v -> p.put("animationDuration", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    enableFeedback.ifPresent(v -> p.put("enableFeedback", v));
    record(id, "rawMaterialButtonRawMaterialButton", p);
    return id;
  }

  @Override
  public int pageStoragePageStorage(PageStorageBucket bucket, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("bucket", byId.get(bucket.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "pageStoragePageStorage", p);
    return id;
  }
  @Override
  public int pageStorageMaybeOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "pageStorageMaybeOf", p);
    return id;
  }
  @Override
  public int pageStorageOf(BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    record(id, "pageStorageOf", p);
    return id;
  }

  @Override
  public int pageStorageBucketPageStorageBucket() {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    record(id, "pageStorageBucketPageStorageBucket", p);
    return id;
  }

  @Override
  public int positionedTransitionPositionedTransition(Animation rect, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("rect", byId.get(rect.getId()));
    p.put("child", byId.get(child.getId()));
    record(id, "positionedTransitionPositionedTransition", p);
    return id;
  }

  @Override
  public int decoratedBoxTransitionDecoratedBoxTransition(Animation decoration, Optional<DecorationPosition> position, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("decoration", byId.get(decoration.getId()));
    position.ifPresent(v -> p.put("position", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "decoratedBoxTransitionDecoratedBoxTransition", p);
    return id;
  }

  @Override
  public int decoratedSliverDecoratedSliver(Decoration decoration, Optional<DecorationPosition> position, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("decoration", byId.get(decoration.getId()));
    position.ifPresent(v -> p.put("position", v.ordinal()));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "decoratedSliverDecoratedSliver", p);
    return id;
  }

  @Override
  public int sliverListBuilder(BiFunction<BuildContext, Integer, Widget> itemBuilder, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalInt semanticIndexOffset) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("itemBuilder", nextCallbackId++);
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (semanticIndexOffset.isPresent()) { p.put("semanticIndexOffset", semanticIndexOffset.getAsInt()); }
    record(id, "sliverListBuilder", p);
    return id;
  }
  @Override
  public int sliverListSeparated(BiFunction<BuildContext, Integer, Widget> itemBuilder, BiFunction<BuildContext, Integer, Widget> separatorBuilder, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("itemBuilder", nextCallbackId++);
    p.put("separatorBuilder", nextCallbackId++);
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    record(id, "sliverListSeparated", p);
    return id;
  }
  @Override
  public int sliverListList(List<Widget> children, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    record(id, "sliverListList", p);
    return id;
  }

  @Override
  public int sliverGridCount(int crossAxisCount, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("crossAxisCount", crossAxisCount);
    if (mainAxisSpacing.isPresent()) { p.put("mainAxisSpacing", mainAxisSpacing.getAsDouble()); }
    if (crossAxisSpacing.isPresent()) { p.put("crossAxisSpacing", crossAxisSpacing.getAsDouble()); }
    if (childAspectRatio.isPresent()) { p.put("childAspectRatio", childAspectRatio.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "sliverGridCount", p);
    return id;
  }
  @Override
  public int sliverGridExtent(double maxCrossAxisExtent, OptionalDouble mainAxisSpacing, OptionalDouble crossAxisSpacing, OptionalDouble childAspectRatio, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("maxCrossAxisExtent", maxCrossAxisExtent);
    if (mainAxisSpacing.isPresent()) { p.put("mainAxisSpacing", mainAxisSpacing.getAsDouble()); }
    if (crossAxisSpacing.isPresent()) { p.put("crossAxisSpacing", crossAxisSpacing.getAsDouble()); }
    if (childAspectRatio.isPresent()) { p.put("childAspectRatio", childAspectRatio.getAsDouble()); }
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "sliverGridExtent", p);
    return id;
  }

  @Override
  public int sliverAnimatedOpacitySliverAnimatedOpacity(Optional<Widget> sliver, double opacity, Optional<Curve> curve, Duration duration, Optional<Runnable> onEnd, Optional<Boolean> alwaysIncludeSemantics) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    p.put("opacity", opacity);
    curve.ifPresent(v -> p.put("curve", byId.get(v.getId())));
    p.put("duration", byId.get(duration.getId()));
    if (onEnd.isPresent()) { int __cb_onEnd = nextCallbackId++; p.put("onEnd", __cb_onEnd); callbacks.put(__cb_onEnd, onEnd.get()); }
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    record(id, "sliverAnimatedOpacitySliverAnimatedOpacity", p);
    return id;
  }

  @Override
  public int pinnedHeaderSliverPinnedHeaderSliver(Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "pinnedHeaderSliverPinnedHeaderSliver", p);
    return id;
  }

  @Override
  public int focusTraversalGroupFocusTraversalGroup(Optional<Boolean> descendantsAreFocusable, Optional<Boolean> descendantsAreTraversable, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    descendantsAreFocusable.ifPresent(v -> p.put("descendantsAreFocusable", v));
    descendantsAreTraversable.ifPresent(v -> p.put("descendantsAreTraversable", v));
    p.put("child", byId.get(child.getId()));
    record(id, "focusTraversalGroupFocusTraversalGroup", p);
    return id;
  }

  @Override
  public int sliverFadeTransitionSliverFadeTransition(Animation opacity, Optional<Boolean> alwaysIncludeSemantics, Optional<Widget> sliver) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("opacity", byId.get(opacity.getId()));
    alwaysIncludeSemantics.ifPresent(v -> p.put("alwaysIncludeSemantics", v));
    sliver.ifPresent(v -> p.put("sliver", byId.get(v.getId())));
    record(id, "sliverFadeTransitionSliverFadeTransition", p);
    return id;
  }

  @Override
  public int sliverFixedExtentListBuilder(BiFunction<BuildContext, Integer, Widget> itemBuilder, double itemExtent, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes, OptionalInt semanticIndexOffset) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("itemBuilder", nextCallbackId++);
    p.put("itemExtent", itemExtent);
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    if (semanticIndexOffset.isPresent()) { p.put("semanticIndexOffset", semanticIndexOffset.getAsInt()); }
    record(id, "sliverFixedExtentListBuilder", p);
    return id;
  }
  @Override
  public int sliverFixedExtentListList(List<Widget> children, double itemExtent, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    p.put("itemExtent", itemExtent);
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    record(id, "sliverFixedExtentListList", p);
    return id;
  }

  @Override
  public int sliverPrototypeExtentListBuilder(BiFunction<BuildContext, Integer, Widget> itemBuilder, Widget prototypeItem, OptionalInt itemCount, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("itemBuilder", nextCallbackId++);
    p.put("prototypeItem", byId.get(prototypeItem.getId()));
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    record(id, "sliverPrototypeExtentListBuilder", p);
    return id;
  }
  @Override
  public int sliverPrototypeExtentListList(List<Widget> children, Widget prototypeItem, Optional<Boolean> addAutomaticKeepAlives, Optional<Boolean> addRepaintBoundaries, Optional<Boolean> addSemanticIndexes) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    p.put("prototypeItem", byId.get(prototypeItem.getId()));
    addAutomaticKeepAlives.ifPresent(v -> p.put("addAutomaticKeepAlives", v));
    addRepaintBoundaries.ifPresent(v -> p.put("addRepaintBoundaries", v));
    addSemanticIndexes.ifPresent(v -> p.put("addSemanticIndexes", v));
    record(id, "sliverPrototypeExtentListList", p);
    return id;
  }

  @Override
  public int sliverResizingHeaderSliverResizingHeader(Optional<Widget> minExtentPrototype, Optional<Widget> maxExtentPrototype, Optional<Widget> child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    minExtentPrototype.ifPresent(v -> p.put("minExtentPrototype", byId.get(v.getId())));
    maxExtentPrototype.ifPresent(v -> p.put("maxExtentPrototype", byId.get(v.getId())));
    child.ifPresent(v -> p.put("child", byId.get(v.getId())));
    record(id, "sliverResizingHeaderSliverResizingHeader", p);
    return id;
  }

  @Override
  public int sliverFloatingHeaderSliverFloatingHeader(Optional<FloatingHeaderSnapMode> snapMode, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    snapMode.ifPresent(v -> p.put("snapMode", v.ordinal()));
    p.put("child", byId.get(child.getId()));
    record(id, "sliverFloatingHeaderSliverFloatingHeader", p);
    return id;
  }

  @Override
  public int sliverSemanticsSliverSemantics(Widget sliver, Optional<Boolean> container, Optional<Boolean> explicitChildNodes, Optional<Boolean> excludeSemantics, Optional<Boolean> blockUserActions, Optional<Boolean> enabled, Optional<Boolean> checked, Optional<Boolean> mixed, Optional<Boolean> selected, Optional<Boolean> toggled, Optional<Boolean> button, Optional<Boolean> slider, Optional<Boolean> keyboardKey, Optional<Boolean> link, Optional<Boolean> header, OptionalInt headingLevel, Optional<Boolean> textField, Optional<Boolean> readOnly, Optional<Boolean> focusable, Optional<Boolean> focused, Optional<AccessibilityFocusBlockType> accessibilityFocusBlockType, Optional<Boolean> inMutuallyExclusiveGroup, Optional<Boolean> obscured, Optional<Boolean> multiline, Optional<Boolean> scopesRoute, Optional<Boolean> namesRoute, Optional<Boolean> hidden, Optional<Boolean> image, Optional<Boolean> liveRegion, Optional<Boolean> expanded, Optional<Boolean> isRequired, OptionalInt maxValueLength, OptionalInt currentValueLength, Optional<String> identifier, Optional<NativeObj> traversalParentIdentifier, Optional<NativeObj> traversalChildIdentifier, Optional<String> label, Optional<String> value, Optional<String> increasedValue, Optional<String> decreasedValue, Optional<String> hint, Optional<String> tooltip, Optional<String> onTapHint, Optional<String> onLongPressHint, Optional<TextDirection> textDirection, Optional<Runnable> onTap, Optional<Runnable> onLongPress, Optional<Runnable> onScrollLeft, Optional<Runnable> onScrollRight, Optional<Runnable> onScrollUp, Optional<Runnable> onScrollDown, Optional<Runnable> onIncrease, Optional<Runnable> onDecrease, Optional<Runnable> onCopy, Optional<Runnable> onCut, Optional<Runnable> onPaste, Optional<Runnable> onDismiss, Optional<Consumer<Boolean>> onMoveCursorForwardByCharacter, Optional<Consumer<Boolean>> onMoveCursorBackwardByCharacter, Optional<Consumer<String>> onSetText, Optional<Runnable> onDidGainAccessibilityFocus, Optional<Runnable> onDidLoseAccessibilityFocus, Optional<Runnable> onFocus, Optional<Runnable> onExpand, Optional<Runnable> onCollapse, Optional<SemanticsRole> role, Optional<SemanticsValidationResult> validationResult, Optional<SemanticsHitTestBehavior> hitTestBehavior, Optional<SemanticsInputType> inputType, Optional<String> minValue, Optional<String> maxValue) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("sliver", byId.get(sliver.getId()));
    container.ifPresent(v -> p.put("container", v));
    explicitChildNodes.ifPresent(v -> p.put("explicitChildNodes", v));
    excludeSemantics.ifPresent(v -> p.put("excludeSemantics", v));
    blockUserActions.ifPresent(v -> p.put("blockUserActions", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    checked.ifPresent(v -> p.put("checked", v));
    mixed.ifPresent(v -> p.put("mixed", v));
    selected.ifPresent(v -> p.put("selected", v));
    toggled.ifPresent(v -> p.put("toggled", v));
    button.ifPresent(v -> p.put("button", v));
    slider.ifPresent(v -> p.put("slider", v));
    keyboardKey.ifPresent(v -> p.put("keyboardKey", v));
    link.ifPresent(v -> p.put("link", v));
    header.ifPresent(v -> p.put("header", v));
    if (headingLevel.isPresent()) { p.put("headingLevel", headingLevel.getAsInt()); }
    textField.ifPresent(v -> p.put("textField", v));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    focusable.ifPresent(v -> p.put("focusable", v));
    focused.ifPresent(v -> p.put("focused", v));
    accessibilityFocusBlockType.ifPresent(v -> p.put("accessibilityFocusBlockType", v.ordinal()));
    inMutuallyExclusiveGroup.ifPresent(v -> p.put("inMutuallyExclusiveGroup", v));
    obscured.ifPresent(v -> p.put("obscured", v));
    multiline.ifPresent(v -> p.put("multiline", v));
    scopesRoute.ifPresent(v -> p.put("scopesRoute", v));
    namesRoute.ifPresent(v -> p.put("namesRoute", v));
    hidden.ifPresent(v -> p.put("hidden", v));
    image.ifPresent(v -> p.put("image", v));
    liveRegion.ifPresent(v -> p.put("liveRegion", v));
    expanded.ifPresent(v -> p.put("expanded", v));
    isRequired.ifPresent(v -> p.put("isRequired", v));
    if (maxValueLength.isPresent()) { p.put("maxValueLength", maxValueLength.getAsInt()); }
    if (currentValueLength.isPresent()) { p.put("currentValueLength", currentValueLength.getAsInt()); }
    identifier.ifPresent(v -> p.put("identifier", v));
    traversalParentIdentifier.ifPresent(v -> p.put("traversalParentIdentifier", byId.get(v.getId())));
    traversalChildIdentifier.ifPresent(v -> p.put("traversalChildIdentifier", byId.get(v.getId())));
    label.ifPresent(v -> p.put("label", v));
    value.ifPresent(v -> p.put("value", v));
    increasedValue.ifPresent(v -> p.put("increasedValue", v));
    decreasedValue.ifPresent(v -> p.put("decreasedValue", v));
    hint.ifPresent(v -> p.put("hint", v));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    onTapHint.ifPresent(v -> p.put("onTapHint", v));
    onLongPressHint.ifPresent(v -> p.put("onLongPressHint", v));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onLongPress.isPresent()) { int __cb_onLongPress = nextCallbackId++; p.put("onLongPress", __cb_onLongPress); callbacks.put(__cb_onLongPress, onLongPress.get()); }
    if (onScrollLeft.isPresent()) { int __cb_onScrollLeft = nextCallbackId++; p.put("onScrollLeft", __cb_onScrollLeft); callbacks.put(__cb_onScrollLeft, onScrollLeft.get()); }
    if (onScrollRight.isPresent()) { int __cb_onScrollRight = nextCallbackId++; p.put("onScrollRight", __cb_onScrollRight); callbacks.put(__cb_onScrollRight, onScrollRight.get()); }
    if (onScrollUp.isPresent()) { int __cb_onScrollUp = nextCallbackId++; p.put("onScrollUp", __cb_onScrollUp); callbacks.put(__cb_onScrollUp, onScrollUp.get()); }
    if (onScrollDown.isPresent()) { int __cb_onScrollDown = nextCallbackId++; p.put("onScrollDown", __cb_onScrollDown); callbacks.put(__cb_onScrollDown, onScrollDown.get()); }
    if (onIncrease.isPresent()) { int __cb_onIncrease = nextCallbackId++; p.put("onIncrease", __cb_onIncrease); callbacks.put(__cb_onIncrease, onIncrease.get()); }
    if (onDecrease.isPresent()) { int __cb_onDecrease = nextCallbackId++; p.put("onDecrease", __cb_onDecrease); callbacks.put(__cb_onDecrease, onDecrease.get()); }
    if (onCopy.isPresent()) { int __cb_onCopy = nextCallbackId++; p.put("onCopy", __cb_onCopy); callbacks.put(__cb_onCopy, onCopy.get()); }
    if (onCut.isPresent()) { int __cb_onCut = nextCallbackId++; p.put("onCut", __cb_onCut); callbacks.put(__cb_onCut, onCut.get()); }
    if (onPaste.isPresent()) { int __cb_onPaste = nextCallbackId++; p.put("onPaste", __cb_onPaste); callbacks.put(__cb_onPaste, onPaste.get()); }
    if (onDismiss.isPresent()) { int __cb_onDismiss = nextCallbackId++; p.put("onDismiss", __cb_onDismiss); callbacks.put(__cb_onDismiss, onDismiss.get()); }
    if (onMoveCursorForwardByCharacter.isPresent()) { int __cb_onMoveCursorForwardByCharacter = nextCallbackId++; p.put("onMoveCursorForwardByCharacter", __cb_onMoveCursorForwardByCharacter); java.util.function.Consumer<Boolean> __h_onMoveCursorForwardByCharacter = onMoveCursorForwardByCharacter.get(); callbacks.put(__cb_onMoveCursorForwardByCharacter, (java.util.function.Consumer<Object>)(v -> __h_onMoveCursorForwardByCharacter.accept((Boolean) v))); }
    if (onMoveCursorBackwardByCharacter.isPresent()) { int __cb_onMoveCursorBackwardByCharacter = nextCallbackId++; p.put("onMoveCursorBackwardByCharacter", __cb_onMoveCursorBackwardByCharacter); java.util.function.Consumer<Boolean> __h_onMoveCursorBackwardByCharacter = onMoveCursorBackwardByCharacter.get(); callbacks.put(__cb_onMoveCursorBackwardByCharacter, (java.util.function.Consumer<Object>)(v -> __h_onMoveCursorBackwardByCharacter.accept((Boolean) v))); }
    if (onSetText.isPresent()) { int __cb_onSetText = nextCallbackId++; p.put("onSetText", __cb_onSetText); java.util.function.Consumer<String> __h_onSetText = onSetText.get(); callbacks.put(__cb_onSetText, (java.util.function.Consumer<Object>)(v -> __h_onSetText.accept((String) v))); }
    if (onDidGainAccessibilityFocus.isPresent()) { int __cb_onDidGainAccessibilityFocus = nextCallbackId++; p.put("onDidGainAccessibilityFocus", __cb_onDidGainAccessibilityFocus); callbacks.put(__cb_onDidGainAccessibilityFocus, onDidGainAccessibilityFocus.get()); }
    if (onDidLoseAccessibilityFocus.isPresent()) { int __cb_onDidLoseAccessibilityFocus = nextCallbackId++; p.put("onDidLoseAccessibilityFocus", __cb_onDidLoseAccessibilityFocus); callbacks.put(__cb_onDidLoseAccessibilityFocus, onDidLoseAccessibilityFocus.get()); }
    if (onFocus.isPresent()) { int __cb_onFocus = nextCallbackId++; p.put("onFocus", __cb_onFocus); callbacks.put(__cb_onFocus, onFocus.get()); }
    if (onExpand.isPresent()) { int __cb_onExpand = nextCallbackId++; p.put("onExpand", __cb_onExpand); callbacks.put(__cb_onExpand, onExpand.get()); }
    if (onCollapse.isPresent()) { int __cb_onCollapse = nextCallbackId++; p.put("onCollapse", __cb_onCollapse); callbacks.put(__cb_onCollapse, onCollapse.get()); }
    role.ifPresent(v -> p.put("role", v.ordinal()));
    validationResult.ifPresent(v -> p.put("validationResult", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    inputType.ifPresent(v -> p.put("inputType", v.ordinal()));
    minValue.ifPresent(v -> p.put("minValue", v));
    maxValue.ifPresent(v -> p.put("maxValue", v));
    record(id, "sliverSemanticsSliverSemantics", p);
    return id;
  }

  @Override
  public int sliverAppBarSliverAppBar(Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Widget> title, Optional<List<Widget>> actions, Optional<Boolean> automaticallyImplyActions, Optional<Widget> flexibleSpace, Optional<PreferredSizeWidget> bottom, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Boolean> forceElevated, Optional<Color> backgroundColor, Optional<Color> foregroundColor, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> primary, Optional<Boolean> centerTitle, Optional<Boolean> excludeHeaderSemantics, OptionalDouble titleSpacing, OptionalDouble collapsedHeight, OptionalDouble expandedHeight, Optional<Boolean> floating, Optional<Boolean> pinned, Optional<Boolean> snap, Optional<Boolean> stretch, OptionalDouble stretchTriggerOffset, Optional<Supplier<Future<Void>>> onStretchTrigger, Optional<ShapeBorder> shape, OptionalDouble toolbarHeight, OptionalDouble leadingWidth, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<Boolean> forceMaterialTransparency, Optional<Boolean> useDefaultSemanticsOrder, Optional<Clip> clipBehavior, Optional<EdgeInsetsGeometry> actionsPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    automaticallyImplyActions.ifPresent(v -> p.put("automaticallyImplyActions", v));
    flexibleSpace.ifPresent(v -> p.put("flexibleSpace", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    forceElevated.ifPresent(v -> p.put("forceElevated", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    primary.ifPresent(v -> p.put("primary", v));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    excludeHeaderSemantics.ifPresent(v -> p.put("excludeHeaderSemantics", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (collapsedHeight.isPresent()) { p.put("collapsedHeight", collapsedHeight.getAsDouble()); }
    if (expandedHeight.isPresent()) { p.put("expandedHeight", expandedHeight.getAsDouble()); }
    floating.ifPresent(v -> p.put("floating", v));
    pinned.ifPresent(v -> p.put("pinned", v));
    snap.ifPresent(v -> p.put("snap", v));
    stretch.ifPresent(v -> p.put("stretch", v));
    if (stretchTriggerOffset.isPresent()) { p.put("stretchTriggerOffset", stretchTriggerOffset.getAsDouble()); }
    if (onStretchTrigger.isPresent()) { int __cb_onStretchTrigger = nextCallbackId++; p.put("onStretchTrigger", __cb_onStretchTrigger); callbacks.put(__cb_onStretchTrigger, onStretchTrigger.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    if (toolbarHeight.isPresent()) { p.put("toolbarHeight", toolbarHeight.getAsDouble()); }
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    forceMaterialTransparency.ifPresent(v -> p.put("forceMaterialTransparency", v));
    useDefaultSemanticsOrder.ifPresent(v -> p.put("useDefaultSemanticsOrder", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    record(id, "sliverAppBarSliverAppBar", p);
    return id;
  }
  @Override
  public int sliverAppBarMedium(Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Widget> title, Optional<List<Widget>> actions, Optional<Boolean> automaticallyImplyActions, Optional<Widget> flexibleSpace, Optional<PreferredSizeWidget> bottom, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Boolean> forceElevated, Optional<Color> backgroundColor, Optional<Color> foregroundColor, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> primary, Optional<Boolean> centerTitle, Optional<Boolean> excludeHeaderSemantics, OptionalDouble titleSpacing, OptionalDouble collapsedHeight, OptionalDouble expandedHeight, Optional<Boolean> floating, Optional<Boolean> pinned, Optional<Boolean> snap, Optional<Boolean> stretch, OptionalDouble stretchTriggerOffset, Optional<Supplier<Future<Void>>> onStretchTrigger, Optional<ShapeBorder> shape, OptionalDouble leadingWidth, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<Boolean> forceMaterialTransparency, Optional<Boolean> useDefaultSemanticsOrder, Optional<Clip> clipBehavior, Optional<EdgeInsetsGeometry> actionsPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    automaticallyImplyActions.ifPresent(v -> p.put("automaticallyImplyActions", v));
    flexibleSpace.ifPresent(v -> p.put("flexibleSpace", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    forceElevated.ifPresent(v -> p.put("forceElevated", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    primary.ifPresent(v -> p.put("primary", v));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    excludeHeaderSemantics.ifPresent(v -> p.put("excludeHeaderSemantics", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (collapsedHeight.isPresent()) { p.put("collapsedHeight", collapsedHeight.getAsDouble()); }
    if (expandedHeight.isPresent()) { p.put("expandedHeight", expandedHeight.getAsDouble()); }
    floating.ifPresent(v -> p.put("floating", v));
    pinned.ifPresent(v -> p.put("pinned", v));
    snap.ifPresent(v -> p.put("snap", v));
    stretch.ifPresent(v -> p.put("stretch", v));
    if (stretchTriggerOffset.isPresent()) { p.put("stretchTriggerOffset", stretchTriggerOffset.getAsDouble()); }
    if (onStretchTrigger.isPresent()) { int __cb_onStretchTrigger = nextCallbackId++; p.put("onStretchTrigger", __cb_onStretchTrigger); callbacks.put(__cb_onStretchTrigger, onStretchTrigger.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    forceMaterialTransparency.ifPresent(v -> p.put("forceMaterialTransparency", v));
    useDefaultSemanticsOrder.ifPresent(v -> p.put("useDefaultSemanticsOrder", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    record(id, "sliverAppBarMedium", p);
    return id;
  }
  @Override
  public int sliverAppBarLarge(Optional<Widget> leading, Optional<Boolean> automaticallyImplyLeading, Optional<Widget> title, Optional<List<Widget>> actions, Optional<Boolean> automaticallyImplyActions, Optional<Widget> flexibleSpace, Optional<PreferredSizeWidget> bottom, OptionalDouble elevation, OptionalDouble scrolledUnderElevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<Boolean> forceElevated, Optional<Color> backgroundColor, Optional<Color> foregroundColor, Optional<IconThemeData> iconTheme, Optional<IconThemeData> actionsIconTheme, Optional<Boolean> primary, Optional<Boolean> centerTitle, Optional<Boolean> excludeHeaderSemantics, OptionalDouble titleSpacing, OptionalDouble collapsedHeight, OptionalDouble expandedHeight, Optional<Boolean> floating, Optional<Boolean> pinned, Optional<Boolean> snap, Optional<Boolean> stretch, OptionalDouble stretchTriggerOffset, Optional<Supplier<Future<Void>>> onStretchTrigger, Optional<ShapeBorder> shape, OptionalDouble leadingWidth, Optional<TextStyle> toolbarTextStyle, Optional<TextStyle> titleTextStyle, Optional<Boolean> forceMaterialTransparency, Optional<Boolean> useDefaultSemanticsOrder, Optional<Clip> clipBehavior, Optional<EdgeInsetsGeometry> actionsPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    leading.ifPresent(v -> p.put("leading", byId.get(v.getId())));
    automaticallyImplyLeading.ifPresent(v -> p.put("automaticallyImplyLeading", v));
    title.ifPresent(v -> p.put("title", byId.get(v.getId())));
    actions.ifPresent(v -> p.put("actions", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    automaticallyImplyActions.ifPresent(v -> p.put("automaticallyImplyActions", v));
    flexibleSpace.ifPresent(v -> p.put("flexibleSpace", byId.get(v.getId())));
    bottom.ifPresent(v -> p.put("bottom", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    if (scrolledUnderElevation.isPresent()) { p.put("scrolledUnderElevation", scrolledUnderElevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    forceElevated.ifPresent(v -> p.put("forceElevated", v));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    foregroundColor.ifPresent(v -> p.put("foregroundColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    actionsIconTheme.ifPresent(v -> p.put("actionsIconTheme", byId.get(v.getId())));
    primary.ifPresent(v -> p.put("primary", v));
    centerTitle.ifPresent(v -> p.put("centerTitle", v));
    excludeHeaderSemantics.ifPresent(v -> p.put("excludeHeaderSemantics", v));
    if (titleSpacing.isPresent()) { p.put("titleSpacing", titleSpacing.getAsDouble()); }
    if (collapsedHeight.isPresent()) { p.put("collapsedHeight", collapsedHeight.getAsDouble()); }
    if (expandedHeight.isPresent()) { p.put("expandedHeight", expandedHeight.getAsDouble()); }
    floating.ifPresent(v -> p.put("floating", v));
    pinned.ifPresent(v -> p.put("pinned", v));
    snap.ifPresent(v -> p.put("snap", v));
    stretch.ifPresent(v -> p.put("stretch", v));
    if (stretchTriggerOffset.isPresent()) { p.put("stretchTriggerOffset", stretchTriggerOffset.getAsDouble()); }
    if (onStretchTrigger.isPresent()) { int __cb_onStretchTrigger = nextCallbackId++; p.put("onStretchTrigger", __cb_onStretchTrigger); callbacks.put(__cb_onStretchTrigger, onStretchTrigger.get()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    if (leadingWidth.isPresent()) { p.put("leadingWidth", leadingWidth.getAsDouble()); }
    toolbarTextStyle.ifPresent(v -> p.put("toolbarTextStyle", byId.get(v.getId())));
    titleTextStyle.ifPresent(v -> p.put("titleTextStyle", byId.get(v.getId())));
    forceMaterialTransparency.ifPresent(v -> p.put("forceMaterialTransparency", v));
    useDefaultSemanticsOrder.ifPresent(v -> p.put("useDefaultSemanticsOrder", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    actionsPadding.ifPresent(v -> p.put("actionsPadding", byId.get(v.getId())));
    record(id, "sliverAppBarLarge", p);
    return id;
  }

  @Override
  public int fadeInImageAssetNetwork(String placeholder, String image, OptionalDouble placeholderScale, OptionalDouble imageScale, Optional<Boolean> excludeFromSemantics, Optional<String> imageSemanticLabel, Optional<Duration> fadeOutDuration, Optional<Curve> fadeOutCurve, Optional<Duration> fadeInDuration, Optional<Curve> fadeInCurve, OptionalDouble width, OptionalDouble height, Optional<BoxFit> fit, Optional<Color> color, Optional<BlendMode> colorBlendMode, Optional<Color> placeholderColor, Optional<BlendMode> placeholderColorBlendMode, Optional<BoxFit> placeholderFit, Optional<FilterQuality> filterQuality, Optional<FilterQuality> placeholderFilterQuality, Optional<AlignmentGeometry> alignment, Optional<ImageRepeat> repeat, Optional<Boolean> matchTextDirection, Optional<FadeInImageTransition> transition, OptionalInt placeholderCacheWidth, OptionalInt placeholderCacheHeight, OptionalInt imageCacheWidth, OptionalInt imageCacheHeight, Optional<Boolean> useLogicalCacheSize) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("placeholder", placeholder);
    p.put("image", image);
    if (placeholderScale.isPresent()) { p.put("placeholderScale", placeholderScale.getAsDouble()); }
    if (imageScale.isPresent()) { p.put("imageScale", imageScale.getAsDouble()); }
    excludeFromSemantics.ifPresent(v -> p.put("excludeFromSemantics", v));
    imageSemanticLabel.ifPresent(v -> p.put("imageSemanticLabel", v));
    fadeOutDuration.ifPresent(v -> p.put("fadeOutDuration", byId.get(v.getId())));
    fadeOutCurve.ifPresent(v -> p.put("fadeOutCurve", byId.get(v.getId())));
    fadeInDuration.ifPresent(v -> p.put("fadeInDuration", byId.get(v.getId())));
    fadeInCurve.ifPresent(v -> p.put("fadeInCurve", byId.get(v.getId())));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    colorBlendMode.ifPresent(v -> p.put("colorBlendMode", v.ordinal()));
    placeholderColor.ifPresent(v -> p.put("placeholderColor", byId.get(v.getId())));
    placeholderColorBlendMode.ifPresent(v -> p.put("placeholderColorBlendMode", v.ordinal()));
    placeholderFit.ifPresent(v -> p.put("placeholderFit", v.ordinal()));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    placeholderFilterQuality.ifPresent(v -> p.put("placeholderFilterQuality", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    repeat.ifPresent(v -> p.put("repeat", v.ordinal()));
    matchTextDirection.ifPresent(v -> p.put("matchTextDirection", v));
    transition.ifPresent(v -> p.put("transition", v.ordinal()));
    if (placeholderCacheWidth.isPresent()) { p.put("placeholderCacheWidth", placeholderCacheWidth.getAsInt()); }
    if (placeholderCacheHeight.isPresent()) { p.put("placeholderCacheHeight", placeholderCacheHeight.getAsInt()); }
    if (imageCacheWidth.isPresent()) { p.put("imageCacheWidth", imageCacheWidth.getAsInt()); }
    if (imageCacheHeight.isPresent()) { p.put("imageCacheHeight", imageCacheHeight.getAsInt()); }
    useLogicalCacheSize.ifPresent(v -> p.put("useLogicalCacheSize", v));
    record(id, "fadeInImageAssetNetwork", p);
    return id;
  }

  @Override
  public <T> int navigatorPopHandlerNavigatorPopHandler(Optional<Runnable> onPop, Optional<Consumer<NativeObj>> onPopWithResult, Optional<Boolean> enabled, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPop.isPresent()) { int __cb_onPop = nextCallbackId++; p.put("onPop", __cb_onPop); callbacks.put(__cb_onPop, onPop.get()); }
    if (onPopWithResult != null) { p.put("onPopWithResult", nextCallbackId++); }
    enabled.ifPresent(v -> p.put("enabled", v));
    p.put("child", byId.get(child.getId()));
    record(id, "navigatorPopHandlerNavigatorPopHandler", p);
    return id;
  }

  @Override
  public int rawImageRawImage(Optional<String> debugImageLabel, OptionalDouble width, OptionalDouble height, OptionalDouble scale, Optional<Color> color, Optional<Animation> opacity, Optional<BlendMode> colorBlendMode, Optional<BoxFit> fit, Optional<AlignmentGeometry> alignment, Optional<ImageRepeat> repeat, Optional<Boolean> matchTextDirection, Optional<Boolean> invertColors, Optional<FilterQuality> filterQuality, Optional<Boolean> isAntiAlias, Optional<BlendMode> blendMode) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    debugImageLabel.ifPresent(v -> p.put("debugImageLabel", v));
    if (width.isPresent()) { p.put("width", width.getAsDouble()); }
    if (height.isPresent()) { p.put("height", height.getAsDouble()); }
    if (scale.isPresent()) { p.put("scale", scale.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    opacity.ifPresent(v -> p.put("opacity", byId.get(v.getId())));
    colorBlendMode.ifPresent(v -> p.put("colorBlendMode", v.ordinal()));
    fit.ifPresent(v -> p.put("fit", v.ordinal()));
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    repeat.ifPresent(v -> p.put("repeat", v.ordinal()));
    matchTextDirection.ifPresent(v -> p.put("matchTextDirection", v));
    invertColors.ifPresent(v -> p.put("invertColors", v));
    filterQuality.ifPresent(v -> p.put("filterQuality", v.ordinal()));
    isAntiAlias.ifPresent(v -> p.put("isAntiAlias", v));
    blendMode.ifPresent(v -> p.put("blendMode", v.ordinal()));
    record(id, "rawImageRawImage", p);
    return id;
  }

  @Override
  public int stepperStepper(List<Step> steps, Optional<StepperType> type, OptionalInt currentStep, Optional<Consumer<Integer>> onStepTapped, Optional<Runnable> onStepContinue, Optional<Runnable> onStepCancel, OptionalDouble elevation, Optional<EdgeInsetsGeometry> margin, Optional<Color> connectorColor, OptionalDouble connectorThickness, Optional<BiFunction<Integer, StepState, Widget>> stepIconBuilder, OptionalDouble stepIconHeight, OptionalDouble stepIconWidth, Optional<EdgeInsets> stepIconMargin, Optional<Clip> clipBehavior, Optional<EdgeInsetsGeometry> headerPadding, Optional<EdgeInsetsGeometry> contentPadding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("steps", steps.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    type.ifPresent(v -> p.put("type", v.ordinal()));
    if (currentStep.isPresent()) { p.put("currentStep", currentStep.getAsInt()); }
    if (onStepTapped.isPresent()) { int __cb_onStepTapped = nextCallbackId++; p.put("onStepTapped", __cb_onStepTapped); java.util.function.Consumer<Integer> __h_onStepTapped = onStepTapped.get(); callbacks.put(__cb_onStepTapped, (java.util.function.Consumer<Object>)(v -> __h_onStepTapped.accept(((Number) v).intValue()))); }
    if (onStepContinue.isPresent()) { int __cb_onStepContinue = nextCallbackId++; p.put("onStepContinue", __cb_onStepContinue); callbacks.put(__cb_onStepContinue, onStepContinue.get()); }
    if (onStepCancel.isPresent()) { int __cb_onStepCancel = nextCallbackId++; p.put("onStepCancel", __cb_onStepCancel); callbacks.put(__cb_onStepCancel, onStepCancel.get()); }
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    margin.ifPresent(v -> p.put("margin", byId.get(v.getId())));
    connectorColor.ifPresent(v -> p.put("connectorColor", byId.get(v.getId())));
    if (connectorThickness.isPresent()) { p.put("connectorThickness", connectorThickness.getAsDouble()); }
    if (stepIconBuilder != null) { p.put("stepIconBuilder", nextCallbackId++); }
    if (stepIconHeight.isPresent()) { p.put("stepIconHeight", stepIconHeight.getAsDouble()); }
    if (stepIconWidth.isPresent()) { p.put("stepIconWidth", stepIconWidth.getAsDouble()); }
    stepIconMargin.ifPresent(v -> p.put("stepIconMargin", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    headerPadding.ifPresent(v -> p.put("headerPadding", byId.get(v.getId())));
    contentPadding.ifPresent(v -> p.put("contentPadding", byId.get(v.getId())));
    record(id, "stepperStepper", p);
    return id;
  }

  @Override
  public int stepStep(Widget title, Optional<Widget> subtitle, Widget content, Optional<StepState> state, Optional<Boolean> isActive, Optional<Widget> label) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("title", byId.get(title.getId()));
    subtitle.ifPresent(v -> p.put("subtitle", byId.get(v.getId())));
    p.put("content", byId.get(content.getId()));
    state.ifPresent(v -> p.put("state", v.ordinal()));
    isActive.ifPresent(v -> p.put("isActive", v));
    label.ifPresent(v -> p.put("label", byId.get(v.getId())));
    record(id, "stepStep", p);
    return id;
  }

  @Override
  public int tabPageSelectorTabPageSelector(OptionalDouble indicatorSize, Optional<Color> color, Optional<Color> selectedColor, Optional<BorderStyle> borderStyle) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (indicatorSize.isPresent()) { p.put("indicatorSize", indicatorSize.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    borderStyle.ifPresent(v -> p.put("borderStyle", v.ordinal()));
    record(id, "tabPageSelectorTabPageSelector", p);
    return id;
  }

  @Override
  public int carouselViewCarouselView(Optional<EdgeInsets> padding, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Clip> itemClipBehavior, Optional<Color> overlayColor, Optional<Boolean> itemSnapping, OptionalDouble shrinkExtent, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Consumer<Integer>> onTap, Optional<Boolean> enableSplash, Optional<Boolean> infinite, double itemExtent, List<Widget> children, Optional<Consumer<Integer>> onIndexChanged) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    itemClipBehavior.ifPresent(v -> p.put("itemClipBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    itemSnapping.ifPresent(v -> p.put("itemSnapping", v));
    if (shrinkExtent.isPresent()) { p.put("shrinkExtent", shrinkExtent.getAsDouble()); }
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); java.util.function.Consumer<Integer> __h_onTap = onTap.get(); callbacks.put(__cb_onTap, (java.util.function.Consumer<Object>)(v -> __h_onTap.accept(((Number) v).intValue()))); }
    enableSplash.ifPresent(v -> p.put("enableSplash", v));
    infinite.ifPresent(v -> p.put("infinite", v));
    p.put("itemExtent", itemExtent);
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    if (onIndexChanged.isPresent()) { int __cb_onIndexChanged = nextCallbackId++; p.put("onIndexChanged", __cb_onIndexChanged); java.util.function.Consumer<Integer> __h_onIndexChanged = onIndexChanged.get(); callbacks.put(__cb_onIndexChanged, (java.util.function.Consumer<Object>)(v -> __h_onIndexChanged.accept(((Number) v).intValue()))); }
    record(id, "carouselViewCarouselView", p);
    return id;
  }
  @Override
  public int carouselViewBuilder(Optional<EdgeInsets> padding, Optional<Color> backgroundColor, OptionalDouble elevation, Optional<ShapeBorder> shape, Optional<Clip> itemClipBehavior, Optional<Color> overlayColor, Optional<Boolean> itemSnapping, OptionalDouble shrinkExtent, Optional<Axis> scrollDirection, Optional<Boolean> reverse, Optional<Consumer<Integer>> onTap, Optional<Boolean> enableSplash, double itemExtent, Optional<BiFunction<BuildContext, Integer, Widget>> itemBuilder, OptionalInt itemCount, Optional<Consumer<Integer>> onIndexChanged, Optional<Boolean> infinite) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    itemClipBehavior.ifPresent(v -> p.put("itemClipBehavior", v.ordinal()));
    overlayColor.ifPresent(v -> p.put("overlayColor", byId.get(v.getId())));
    itemSnapping.ifPresent(v -> p.put("itemSnapping", v));
    if (shrinkExtent.isPresent()) { p.put("shrinkExtent", shrinkExtent.getAsDouble()); }
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); java.util.function.Consumer<Integer> __h_onTap = onTap.get(); callbacks.put(__cb_onTap, (java.util.function.Consumer<Object>)(v -> __h_onTap.accept(((Number) v).intValue()))); }
    enableSplash.ifPresent(v -> p.put("enableSplash", v));
    p.put("itemExtent", itemExtent);
    if (itemBuilder != null) { p.put("itemBuilder", nextCallbackId++); }
    if (itemCount.isPresent()) { p.put("itemCount", itemCount.getAsInt()); }
    if (onIndexChanged.isPresent()) { int __cb_onIndexChanged = nextCallbackId++; p.put("onIndexChanged", __cb_onIndexChanged); java.util.function.Consumer<Integer> __h_onIndexChanged = onIndexChanged.get(); callbacks.put(__cb_onIndexChanged, (java.util.function.Consumer<Object>)(v -> __h_onIndexChanged.accept(((Number) v).intValue()))); }
    infinite.ifPresent(v -> p.put("infinite", v));
    record(id, "carouselViewBuilder", p);
    return id;
  }

  @Override
  public int mergeableMaterialMergeableMaterial(Optional<Axis> mainAxis, OptionalDouble elevation, Optional<Boolean> hasDividers, Optional<List<MergeableMaterialItem>> children, Optional<Color> dividerColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    mainAxis.ifPresent(v -> p.put("mainAxis", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    hasDividers.ifPresent(v -> p.put("hasDividers", v));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    dividerColor.ifPresent(v -> p.put("dividerColor", byId.get(v.getId())));
    record(id, "mergeableMaterialMergeableMaterial", p);
    return id;
  }

  @Override
  public int desktopTextSelectionToolbarDesktopTextSelectionToolbar(Offset anchor, List<Widget> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("anchor", byId.get(anchor.getId()));
    p.put("children", children.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList()));
    record(id, "desktopTextSelectionToolbarDesktopTextSelectionToolbar", p);
    return id;
  }

  @Override
  public int desktopTextSelectionToolbarButtonDesktopTextSelectionToolbarButton(Optional<Runnable> onPressed, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    p.put("child", byId.get(child.getId()));
    record(id, "desktopTextSelectionToolbarButtonDesktopTextSelectionToolbarButton", p);
    return id;
  }
  @Override
  public int desktopTextSelectionToolbarButtonText(BuildContext context, Optional<Runnable> onPressed, String text) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("context", byId.get(context.getId()));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    p.put("text", text);
    record(id, "desktopTextSelectionToolbarButtonText", p);
    return id;
  }

  @Override
  public int textSelectionToolbarTextButtonTextSelectionToolbarTextButton(Widget child, EdgeInsetsGeometry padding, Optional<Runnable> onPressed, Optional<AlignmentGeometry> alignment) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    p.put("padding", byId.get(padding.getId()));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    alignment.ifPresent(v -> p.put("alignment", byId.get(v.getId())));
    record(id, "textSelectionToolbarTextButtonTextSelectionToolbarTextButton", p);
    return id;
  }
  @Override
  public int textSelectionToolbarTextButtonGetPadding(int index, int total) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("index", index);
    p.put("total", total);
    record(id, "textSelectionToolbarTextButtonGetPadding", p);
    return id;
  }

  @Override
  public int refreshIndicatorRefreshIndicator(OptionalDouble displacement, OptionalDouble edgeOffset, Supplier<Future<Void>> onRefresh, Optional<Color> color, Optional<Color> backgroundColor, Optional<String> semanticsLabel, Optional<String> semanticsValue, OptionalDouble strokeWidth, Optional<RefreshIndicatorTriggerMode> triggerMode, OptionalDouble elevation, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (displacement.isPresent()) { p.put("displacement", displacement.getAsDouble()); }
    if (edgeOffset.isPresent()) { p.put("edgeOffset", edgeOffset.getAsDouble()); }
    int __cb_onRefresh = nextCallbackId++; p.put("onRefresh", __cb_onRefresh); callbacks.put(__cb_onRefresh, onRefresh);
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    triggerMode.ifPresent(v -> p.put("triggerMode", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "refreshIndicatorRefreshIndicator", p);
    return id;
  }
  @Override
  public int refreshIndicatorAdaptive(OptionalDouble displacement, OptionalDouble edgeOffset, Supplier<Future<Void>> onRefresh, Optional<Color> color, Optional<Color> backgroundColor, Optional<String> semanticsLabel, Optional<String> semanticsValue, OptionalDouble strokeWidth, Optional<RefreshIndicatorTriggerMode> triggerMode, OptionalDouble elevation, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (displacement.isPresent()) { p.put("displacement", displacement.getAsDouble()); }
    if (edgeOffset.isPresent()) { p.put("edgeOffset", edgeOffset.getAsDouble()); }
    int __cb_onRefresh = nextCallbackId++; p.put("onRefresh", __cb_onRefresh); callbacks.put(__cb_onRefresh, onRefresh);
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    if (strokeWidth.isPresent()) { p.put("strokeWidth", strokeWidth.getAsDouble()); }
    triggerMode.ifPresent(v -> p.put("triggerMode", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "refreshIndicatorAdaptive", p);
    return id;
  }
  @Override
  public int refreshIndicatorNoSpinner(Supplier<Future<Void>> onRefresh, Optional<Consumer<RefreshIndicatorStatus>> onStatusChange, Optional<String> semanticsLabel, Optional<String> semanticsValue, Optional<RefreshIndicatorTriggerMode> triggerMode, OptionalDouble elevation, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    int __cb_onRefresh = nextCallbackId++; p.put("onRefresh", __cb_onRefresh); callbacks.put(__cb_onRefresh, onRefresh);
    if (onStatusChange != null) { p.put("onStatusChange", nextCallbackId++); }
    semanticsLabel.ifPresent(v -> p.put("semanticsLabel", v));
    semanticsValue.ifPresent(v -> p.put("semanticsValue", v));
    triggerMode.ifPresent(v -> p.put("triggerMode", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    p.put("child", byId.get(child.getId()));
    record(id, "refreshIndicatorNoSpinner", p);
    return id;
  }

  @Override
  public int backButtonListenerBackButtonListener(Widget child, Supplier<Future<Boolean>> onBackButtonPressed) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    int __cb_onBackButtonPressed = nextCallbackId++; p.put("onBackButtonPressed", __cb_onBackButtonPressed); callbacks.put(__cb_onBackButtonPressed, onBackButtonPressed);
    record(id, "backButtonListenerBackButtonListener", p);
    return id;
  }

  @Override
  public int focusableActionDetectorFocusableActionDetector(Optional<Boolean> enabled, Optional<Boolean> autofocus, Optional<Boolean> descendantsAreFocusable, Optional<Boolean> descendantsAreTraversable, Optional<Boolean> skipTraversal, Optional<Consumer<Boolean>> onShowFocusHighlight, Optional<Consumer<Boolean>> onShowHoverHighlight, Optional<Consumer<Boolean>> onFocusChange, Optional<Boolean> includeFocusSemantics, Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    enabled.ifPresent(v -> p.put("enabled", v));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    descendantsAreFocusable.ifPresent(v -> p.put("descendantsAreFocusable", v));
    descendantsAreTraversable.ifPresent(v -> p.put("descendantsAreTraversable", v));
    skipTraversal.ifPresent(v -> p.put("skipTraversal", v));
    if (onShowFocusHighlight.isPresent()) { int __cb_onShowFocusHighlight = nextCallbackId++; p.put("onShowFocusHighlight", __cb_onShowFocusHighlight); java.util.function.Consumer<Boolean> __h_onShowFocusHighlight = onShowFocusHighlight.get(); callbacks.put(__cb_onShowFocusHighlight, (java.util.function.Consumer<Object>)(v -> __h_onShowFocusHighlight.accept((Boolean) v))); }
    if (onShowHoverHighlight.isPresent()) { int __cb_onShowHoverHighlight = nextCallbackId++; p.put("onShowHoverHighlight", __cb_onShowHoverHighlight); java.util.function.Consumer<Boolean> __h_onShowHoverHighlight = onShowHoverHighlight.get(); callbacks.put(__cb_onShowHoverHighlight, (java.util.function.Consumer<Object>)(v -> __h_onShowHoverHighlight.accept((Boolean) v))); }
    if (onFocusChange.isPresent()) { int __cb_onFocusChange = nextCallbackId++; p.put("onFocusChange", __cb_onFocusChange); java.util.function.Consumer<Boolean> __h_onFocusChange = onFocusChange.get(); callbacks.put(__cb_onFocusChange, (java.util.function.Consumer<Object>)(v -> __h_onFocusChange.accept((Boolean) v))); }
    includeFocusSemantics.ifPresent(v -> p.put("includeFocusSemantics", v));
    p.put("child", byId.get(child.getId()));
    record(id, "focusableActionDetectorFocusableActionDetector", p);
    return id;
  }

  @Override
  public int heroControllerScopeNone(Widget child) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    record(id, "heroControllerScopeNone", p);
    return id;
  }

  @Override
  public int rawScrollbarRawScrollbar(Widget child, Optional<Boolean> thumbVisibility, Optional<OutlinedBorder> shape, Optional<Radius> radius, OptionalDouble thickness, Optional<Color> thumbColor, OptionalDouble minThumbLength, OptionalDouble minOverscrollLength, Optional<Boolean> trackVisibility, Optional<Radius> trackRadius, Optional<Color> trackColor, Optional<Color> trackBorderColor, Optional<Duration> fadeDuration, Optional<Duration> timeToFade, Optional<Duration> pressDuration, Optional<Boolean> interactive, Optional<ScrollbarOrientation> scrollbarOrientation, OptionalDouble mainAxisMargin, OptionalDouble crossAxisMargin, Optional<EdgeInsetsGeometry> padding) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("child", byId.get(child.getId()));
    thumbVisibility.ifPresent(v -> p.put("thumbVisibility", v));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    radius.ifPresent(v -> p.put("radius", byId.get(v.getId())));
    if (thickness.isPresent()) { p.put("thickness", thickness.getAsDouble()); }
    thumbColor.ifPresent(v -> p.put("thumbColor", byId.get(v.getId())));
    if (minThumbLength.isPresent()) { p.put("minThumbLength", minThumbLength.getAsDouble()); }
    if (minOverscrollLength.isPresent()) { p.put("minOverscrollLength", minOverscrollLength.getAsDouble()); }
    trackVisibility.ifPresent(v -> p.put("trackVisibility", v));
    trackRadius.ifPresent(v -> p.put("trackRadius", byId.get(v.getId())));
    trackColor.ifPresent(v -> p.put("trackColor", byId.get(v.getId())));
    trackBorderColor.ifPresent(v -> p.put("trackBorderColor", byId.get(v.getId())));
    fadeDuration.ifPresent(v -> p.put("fadeDuration", byId.get(v.getId())));
    timeToFade.ifPresent(v -> p.put("timeToFade", byId.get(v.getId())));
    pressDuration.ifPresent(v -> p.put("pressDuration", byId.get(v.getId())));
    interactive.ifPresent(v -> p.put("interactive", v));
    scrollbarOrientation.ifPresent(v -> p.put("scrollbarOrientation", v.ordinal()));
    if (mainAxisMargin.isPresent()) { p.put("mainAxisMargin", mainAxisMargin.getAsDouble()); }
    if (crossAxisMargin.isPresent()) { p.put("crossAxisMargin", crossAxisMargin.getAsDouble()); }
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    record(id, "rawScrollbarRawScrollbar", p);
    return id;
  }

  @Override
  public int rawChipRawChip(Optional<ChipThemeData> defaultProperties, Optional<Widget> avatar, Widget label, Optional<TextStyle> labelStyle, Optional<EdgeInsetsGeometry> padding, Optional<VisualDensity> visualDensity, Optional<EdgeInsetsGeometry> labelPadding, Optional<Widget> deleteIcon, Optional<Runnable> onDeleted, Optional<Color> deleteIconColor, Optional<String> deleteButtonTooltipMessage, Optional<Runnable> onPressed, Optional<Consumer<Boolean>> onSelected, OptionalDouble pressElevation, Optional<Boolean> tapEnabled, Optional<Boolean> selected, Optional<Boolean> isEnabled, Optional<Color> disabledColor, Optional<Color> selectedColor, Optional<String> tooltip, Optional<BorderSide> side, Optional<OutlinedBorder> shape, Optional<Clip> clipBehavior, Optional<Boolean> autofocus, Optional<Color> color, Optional<Color> backgroundColor, Optional<MaterialTapTargetSize> materialTapTargetSize, OptionalDouble elevation, Optional<Color> shadowColor, Optional<Color> surfaceTintColor, Optional<IconThemeData> iconTheme, Optional<Color> selectedShadowColor, Optional<Boolean> showCheckmark, Optional<Color> checkmarkColor, Optional<ShapeBorder> avatarBorder, Optional<BoxConstraints> avatarBoxConstraints, Optional<BoxConstraints> deleteIconBoxConstraints) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    defaultProperties.ifPresent(v -> p.put("defaultProperties", byId.get(v.getId())));
    avatar.ifPresent(v -> p.put("avatar", byId.get(v.getId())));
    p.put("label", byId.get(label.getId()));
    labelStyle.ifPresent(v -> p.put("labelStyle", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    visualDensity.ifPresent(v -> p.put("visualDensity", byId.get(v.getId())));
    labelPadding.ifPresent(v -> p.put("labelPadding", byId.get(v.getId())));
    deleteIcon.ifPresent(v -> p.put("deleteIcon", byId.get(v.getId())));
    if (onDeleted.isPresent()) { int __cb_onDeleted = nextCallbackId++; p.put("onDeleted", __cb_onDeleted); callbacks.put(__cb_onDeleted, onDeleted.get()); }
    deleteIconColor.ifPresent(v -> p.put("deleteIconColor", byId.get(v.getId())));
    deleteButtonTooltipMessage.ifPresent(v -> p.put("deleteButtonTooltipMessage", v));
    if (onPressed.isPresent()) { int __cb_onPressed = nextCallbackId++; p.put("onPressed", __cb_onPressed); callbacks.put(__cb_onPressed, onPressed.get()); }
    if (onSelected.isPresent()) { int __cb_onSelected = nextCallbackId++; p.put("onSelected", __cb_onSelected); java.util.function.Consumer<Boolean> __h_onSelected = onSelected.get(); callbacks.put(__cb_onSelected, (java.util.function.Consumer<Object>)(v -> __h_onSelected.accept((Boolean) v))); }
    if (pressElevation.isPresent()) { p.put("pressElevation", pressElevation.getAsDouble()); }
    tapEnabled.ifPresent(v -> p.put("tapEnabled", v));
    selected.ifPresent(v -> p.put("selected", v));
    isEnabled.ifPresent(v -> p.put("isEnabled", v));
    disabledColor.ifPresent(v -> p.put("disabledColor", byId.get(v.getId())));
    selectedColor.ifPresent(v -> p.put("selectedColor", byId.get(v.getId())));
    tooltip.ifPresent(v -> p.put("tooltip", v));
    side.ifPresent(v -> p.put("side", byId.get(v.getId())));
    shape.ifPresent(v -> p.put("shape", byId.get(v.getId())));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    backgroundColor.ifPresent(v -> p.put("backgroundColor", byId.get(v.getId())));
    materialTapTargetSize.ifPresent(v -> p.put("materialTapTargetSize", v.ordinal()));
    if (elevation.isPresent()) { p.put("elevation", elevation.getAsDouble()); }
    shadowColor.ifPresent(v -> p.put("shadowColor", byId.get(v.getId())));
    surfaceTintColor.ifPresent(v -> p.put("surfaceTintColor", byId.get(v.getId())));
    iconTheme.ifPresent(v -> p.put("iconTheme", byId.get(v.getId())));
    selectedShadowColor.ifPresent(v -> p.put("selectedShadowColor", byId.get(v.getId())));
    showCheckmark.ifPresent(v -> p.put("showCheckmark", v));
    checkmarkColor.ifPresent(v -> p.put("checkmarkColor", byId.get(v.getId())));
    avatarBorder.ifPresent(v -> p.put("avatarBorder", byId.get(v.getId())));
    avatarBoxConstraints.ifPresent(v -> p.put("avatarBoxConstraints", byId.get(v.getId())));
    deleteIconBoxConstraints.ifPresent(v -> p.put("deleteIconBoxConstraints", byId.get(v.getId())));
    record(id, "rawChipRawChip", p);
    return id;
  }

  @Override
  public <T> int cupertinoRadioCupertinoRadio(NativeObj value, Optional<NativeObj> groupValue, Optional<Consumer<NativeObj>> onChanged, Optional<Boolean> toggleable, Optional<Color> activeColor, Optional<Color> inactiveColor, Optional<Color> fillColor, Optional<Color> focusColor, Optional<Boolean> autofocus, Optional<Boolean> useCheckmarkStyle, Optional<Boolean> enabled) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("value", value);
    p.put("groupValue", groupValue);
    if (onChanged != null) { p.put("onChanged", nextCallbackId++); }
    toggleable.ifPresent(v -> p.put("toggleable", v));
    activeColor.ifPresent(v -> p.put("activeColor", byId.get(v.getId())));
    inactiveColor.ifPresent(v -> p.put("inactiveColor", byId.get(v.getId())));
    fillColor.ifPresent(v -> p.put("fillColor", byId.get(v.getId())));
    focusColor.ifPresent(v -> p.put("focusColor", byId.get(v.getId())));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    useCheckmarkStyle.ifPresent(v -> p.put("useCheckmarkStyle", v));
    enabled.ifPresent(v -> p.put("enabled", v));
    record(id, "cupertinoRadioCupertinoRadio", p);
    return id;
  }

  @Override
  public int cupertinoTextFormFieldRowCupertinoTextFormFieldRow(Optional<Widget> prefix, Optional<EdgeInsetsGeometry> padding, Optional<String> initialValue, Optional<BoxDecoration> decoration, Optional<TextCapitalization> textCapitalization, Optional<TextInputAction> textInputAction, Optional<TextStyle> style, Optional<TextDirection> textDirection, Optional<TextAlign> textAlign, Optional<Boolean> autofocus, Optional<Boolean> readOnly, Optional<Boolean> showCursor, Optional<String> obscuringCharacter, Optional<Boolean> obscureText, Optional<Boolean> autocorrect, Optional<SmartDashesType> smartDashesType, Optional<SmartQuotesType> smartQuotesType, Optional<Boolean> enableSuggestions, OptionalInt maxLines, OptionalInt minLines, Optional<Boolean> expands, OptionalInt maxLength, Optional<Consumer<String>> onChanged, Optional<Runnable> onTap, Optional<Runnable> onEditingComplete, Optional<Consumer<String>> onFieldSubmitted, Optional<Consumer<String>> onSaved, Optional<Function<String, String>> validator, Optional<Boolean> enabled, OptionalDouble cursorWidth, OptionalDouble cursorHeight, Optional<Color> cursorColor, Optional<Brightness> keyboardAppearance, Optional<EdgeInsets> scrollPadding, Optional<Boolean> enableInteractiveSelection, Optional<List<String>> autofillHints, Optional<AutovalidateMode> autovalidateMode, Optional<String> placeholder, Optional<TextStyle> placeholderStyle, Optional<BoxHeightStyle> selectionHeightStyle, Optional<BoxWidthStyle> selectionWidthStyle, Optional<String> restorationId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    prefix.ifPresent(v -> p.put("prefix", byId.get(v.getId())));
    padding.ifPresent(v -> p.put("padding", byId.get(v.getId())));
    initialValue.ifPresent(v -> p.put("initialValue", v));
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    textCapitalization.ifPresent(v -> p.put("textCapitalization", v.ordinal()));
    textInputAction.ifPresent(v -> p.put("textInputAction", v.ordinal()));
    style.ifPresent(v -> p.put("style", byId.get(v.getId())));
    textDirection.ifPresent(v -> p.put("textDirection", v.ordinal()));
    textAlign.ifPresent(v -> p.put("textAlign", v.ordinal()));
    autofocus.ifPresent(v -> p.put("autofocus", v));
    readOnly.ifPresent(v -> p.put("readOnly", v));
    showCursor.ifPresent(v -> p.put("showCursor", v));
    obscuringCharacter.ifPresent(v -> p.put("obscuringCharacter", v));
    obscureText.ifPresent(v -> p.put("obscureText", v));
    autocorrect.ifPresent(v -> p.put("autocorrect", v));
    smartDashesType.ifPresent(v -> p.put("smartDashesType", v.ordinal()));
    smartQuotesType.ifPresent(v -> p.put("smartQuotesType", v.ordinal()));
    enableSuggestions.ifPresent(v -> p.put("enableSuggestions", v));
    if (maxLines.isPresent()) { p.put("maxLines", maxLines.getAsInt()); }
    if (minLines.isPresent()) { p.put("minLines", minLines.getAsInt()); }
    expands.ifPresent(v -> p.put("expands", v));
    if (maxLength.isPresent()) { p.put("maxLength", maxLength.getAsInt()); }
    if (onChanged.isPresent()) { int __cb_onChanged = nextCallbackId++; p.put("onChanged", __cb_onChanged); java.util.function.Consumer<String> __h_onChanged = onChanged.get(); callbacks.put(__cb_onChanged, (java.util.function.Consumer<Object>)(v -> __h_onChanged.accept((String) v))); }
    if (onTap.isPresent()) { int __cb_onTap = nextCallbackId++; p.put("onTap", __cb_onTap); callbacks.put(__cb_onTap, onTap.get()); }
    if (onEditingComplete.isPresent()) { int __cb_onEditingComplete = nextCallbackId++; p.put("onEditingComplete", __cb_onEditingComplete); callbacks.put(__cb_onEditingComplete, onEditingComplete.get()); }
    if (onFieldSubmitted.isPresent()) { int __cb_onFieldSubmitted = nextCallbackId++; p.put("onFieldSubmitted", __cb_onFieldSubmitted); java.util.function.Consumer<String> __h_onFieldSubmitted = onFieldSubmitted.get(); callbacks.put(__cb_onFieldSubmitted, (java.util.function.Consumer<Object>)(v -> __h_onFieldSubmitted.accept((String) v))); }
    if (onSaved.isPresent()) { int __cb_onSaved = nextCallbackId++; p.put("onSaved", __cb_onSaved); java.util.function.Consumer<String> __h_onSaved = onSaved.get(); callbacks.put(__cb_onSaved, (java.util.function.Consumer<Object>)(v -> __h_onSaved.accept((String) v))); }
    if (validator != null) { p.put("validator", nextCallbackId++); }
    enabled.ifPresent(v -> p.put("enabled", v));
    if (cursorWidth.isPresent()) { p.put("cursorWidth", cursorWidth.getAsDouble()); }
    if (cursorHeight.isPresent()) { p.put("cursorHeight", cursorHeight.getAsDouble()); }
    cursorColor.ifPresent(v -> p.put("cursorColor", byId.get(v.getId())));
    keyboardAppearance.ifPresent(v -> p.put("keyboardAppearance", v.ordinal()));
    scrollPadding.ifPresent(v -> p.put("scrollPadding", byId.get(v.getId())));
    enableInteractiveSelection.ifPresent(v -> p.put("enableInteractiveSelection", v));
    autofillHints.ifPresent(v -> p.put("autofillHints", v.stream().map(e -> e).collect(java.util.stream.Collectors.toList())));
    autovalidateMode.ifPresent(v -> p.put("autovalidateMode", v.ordinal()));
    placeholder.ifPresent(v -> p.put("placeholder", v));
    placeholderStyle.ifPresent(v -> p.put("placeholderStyle", byId.get(v.getId())));
    selectionHeightStyle.ifPresent(v -> p.put("selectionHeightStyle", v.ordinal()));
    selectionWidthStyle.ifPresent(v -> p.put("selectionWidthStyle", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    record(id, "cupertinoTextFormFieldRowCupertinoTextFormFieldRow", p);
    return id;
  }

  @Override
  public int cupertinoDynamicColorCupertinoDynamicColor(Optional<String> debugLabel, Color color, Color darkColor, Color highContrastColor, Color darkHighContrastColor, Color elevatedColor, Color darkElevatedColor, Color highContrastElevatedColor, Color darkHighContrastElevatedColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    p.put("color", byId.get(color.getId()));
    p.put("darkColor", byId.get(darkColor.getId()));
    p.put("highContrastColor", byId.get(highContrastColor.getId()));
    p.put("darkHighContrastColor", byId.get(darkHighContrastColor.getId()));
    p.put("elevatedColor", byId.get(elevatedColor.getId()));
    p.put("darkElevatedColor", byId.get(darkElevatedColor.getId()));
    p.put("highContrastElevatedColor", byId.get(highContrastElevatedColor.getId()));
    p.put("darkHighContrastElevatedColor", byId.get(darkHighContrastElevatedColor.getId()));
    record(id, "cupertinoDynamicColorCupertinoDynamicColor", p);
    return id;
  }
  @Override
  public int cupertinoDynamicColorWithBrightnessAndContrast(Optional<String> debugLabel, Color color, Color darkColor, Color highContrastColor, Color darkHighContrastColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    p.put("color", byId.get(color.getId()));
    p.put("darkColor", byId.get(darkColor.getId()));
    p.put("highContrastColor", byId.get(highContrastColor.getId()));
    p.put("darkHighContrastColor", byId.get(darkHighContrastColor.getId()));
    record(id, "cupertinoDynamicColorWithBrightnessAndContrast", p);
    return id;
  }
  @Override
  public int cupertinoDynamicColorWithBrightness(Optional<String> debugLabel, Color color, Color darkColor) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    debugLabel.ifPresent(v -> p.put("debugLabel", v));
    p.put("color", byId.get(color.getId()));
    p.put("darkColor", byId.get(darkColor.getId()));
    record(id, "cupertinoDynamicColorWithBrightness", p);
    return id;
  }
  @Override
  public int cupertinoDynamicColorResolve(Color resolvable, BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("resolvable", byId.get(resolvable.getId()));
    p.put("context", byId.get(context.getId()));
    record(id, "cupertinoDynamicColorResolve", p);
    return id;
  }
  @Override
  public int cupertinoDynamicColorMaybeResolve(Color resolvable, BuildContext context) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("resolvable", byId.get(resolvable.getId()));
    p.put("context", byId.get(context.getId()));
    record(id, "cupertinoDynamicColorMaybeResolve", p);
    return id;
  }

  @Override
  public int tableRowTableRow(Optional<Decoration> decoration, Optional<List<Widget>> children) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    decoration.ifPresent(v -> p.put("decoration", byId.get(v.getId())));
    children.ifPresent(v -> p.put("children", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    record(id, "tableRowTableRow", p);
    return id;
  }

  @Override
  public int cupertinoIconThemeDataCupertinoIconThemeData(OptionalDouble size, OptionalDouble fill, OptionalDouble weight, OptionalDouble grade, OptionalDouble opticalSize, Optional<Color> color, OptionalDouble opacity, Optional<List<Shadow>> shadows, Optional<Boolean> applyTextScaling) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    if (size.isPresent()) { p.put("size", size.getAsDouble()); }
    if (fill.isPresent()) { p.put("fill", fill.getAsDouble()); }
    if (weight.isPresent()) { p.put("weight", weight.getAsDouble()); }
    if (grade.isPresent()) { p.put("grade", grade.getAsDouble()); }
    if (opticalSize.isPresent()) { p.put("opticalSize", opticalSize.getAsDouble()); }
    color.ifPresent(v -> p.put("color", byId.get(v.getId())));
    if (opacity.isPresent()) { p.put("opacity", opacity.getAsDouble()); }
    shadows.ifPresent(v -> p.put("shadows", v.stream().map(e -> byId.get(e.getId())).collect(java.util.stream.Collectors.toList())));
    applyTextScaling.ifPresent(v -> p.put("applyTextScaling", v));
    record(id, "cupertinoIconThemeDataCupertinoIconThemeData", p);
    return id;
  }

  @Override
  public int nestedScrollViewNestedScrollView(Optional<Axis> scrollDirection, Optional<Boolean> reverse, BiFunction<BuildContext, Boolean, List<Widget>> headerSliverBuilder, Widget body, Optional<DragStartBehavior> dragStartBehavior, Optional<Boolean> floatHeaderSlivers, Optional<Clip> clipBehavior, Optional<HitTestBehavior> hitTestBehavior, Optional<String> restorationId) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    scrollDirection.ifPresent(v -> p.put("scrollDirection", v.ordinal()));
    reverse.ifPresent(v -> p.put("reverse", v));
    p.put("headerSliverBuilder", nextCallbackId++);
    p.put("body", byId.get(body.getId()));
    dragStartBehavior.ifPresent(v -> p.put("dragStartBehavior", v.ordinal()));
    floatHeaderSlivers.ifPresent(v -> p.put("floatHeaderSlivers", v));
    clipBehavior.ifPresent(v -> p.put("clipBehavior", v.ordinal()));
    hitTestBehavior.ifPresent(v -> p.put("hitTestBehavior", v.ordinal()));
    restorationId.ifPresent(v -> p.put("restorationId", v));
    record(id, "nestedScrollViewNestedScrollView", p);
    return id;
  }

  @Override
  public <T extends StatefulWidget> int subStateSubState(Runnable initStateFn, Consumer<NativeObj> didUpdateWidgetFn, Runnable reassembleFn, Runnable deactivateFn, Runnable activateFn, Runnable disposeFn, Function<BuildContext, Widget> buildFn, Runnable didChangeDependenciesFn) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    int __cb_initStateFn = nextCallbackId++; p.put("initStateFn", __cb_initStateFn); callbacks.put(__cb_initStateFn, initStateFn);
    p.put("didUpdateWidgetFn", nextCallbackId++);
    int __cb_reassembleFn = nextCallbackId++; p.put("reassembleFn", __cb_reassembleFn); callbacks.put(__cb_reassembleFn, reassembleFn);
    int __cb_deactivateFn = nextCallbackId++; p.put("deactivateFn", __cb_deactivateFn); callbacks.put(__cb_deactivateFn, deactivateFn);
    int __cb_activateFn = nextCallbackId++; p.put("activateFn", __cb_activateFn); callbacks.put(__cb_activateFn, activateFn);
    int __cb_disposeFn = nextCallbackId++; p.put("disposeFn", __cb_disposeFn); callbacks.put(__cb_disposeFn, disposeFn);
    p.put("buildFn", nextCallbackId++);
    int __cb_didChangeDependenciesFn = nextCallbackId++; p.put("didChangeDependenciesFn", __cb_didChangeDependenciesFn); callbacks.put(__cb_didChangeDependenciesFn, didChangeDependenciesFn);
    record(id, "subStateSubState", p);
    return id;
  }

  @Override
  public int subStatefulWidgetSubStatefulWidget(Supplier<State> createStateFn) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    int __cb_createStateFn = nextCallbackId++; p.put("createStateFn", __cb_createStateFn); callbacks.put(__cb_createStateFn, createStateFn);
    record(id, "subStatefulWidgetSubStatefulWidget", p);
    deferredStateful.put(id, createStateFn);
    return id;
  }

  @Override
  public int subStatelessWidgetSubStatelessWidget(Function<BuildContext, Widget> buildFn) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("buildFn", nextCallbackId++);
    record(id, "subStatelessWidgetSubStatelessWidget", p);
    deferredStateless.put(id, buildFn);
    return id;
  }

  @Override
  public <T extends StatefulWidget> int subAnimatedStateSubAnimatedState(Runnable initStateFn, Consumer<NativeObj> didUpdateWidgetFn, Runnable reassembleFn, Runnable deactivateFn, Runnable activateFn, Runnable disposeFn, Function<BuildContext, Widget> buildFn, Runnable didChangeDependenciesFn) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    int __cb_initStateFn = nextCallbackId++; p.put("initStateFn", __cb_initStateFn); callbacks.put(__cb_initStateFn, initStateFn);
    p.put("didUpdateWidgetFn", nextCallbackId++);
    int __cb_reassembleFn = nextCallbackId++; p.put("reassembleFn", __cb_reassembleFn); callbacks.put(__cb_reassembleFn, reassembleFn);
    int __cb_deactivateFn = nextCallbackId++; p.put("deactivateFn", __cb_deactivateFn); callbacks.put(__cb_deactivateFn, deactivateFn);
    int __cb_activateFn = nextCallbackId++; p.put("activateFn", __cb_activateFn); callbacks.put(__cb_activateFn, activateFn);
    int __cb_disposeFn = nextCallbackId++; p.put("disposeFn", __cb_disposeFn); callbacks.put(__cb_disposeFn, disposeFn);
    p.put("buildFn", nextCallbackId++);
    int __cb_didChangeDependenciesFn = nextCallbackId++; p.put("didChangeDependenciesFn", __cb_didChangeDependenciesFn); callbacks.put(__cb_didChangeDependenciesFn, didChangeDependenciesFn);
    record(id, "subAnimatedStateSubAnimatedState", p);
    return id;
  }


  /** Called by rebuildAnimated to claim an AnimationController id in this serializer so SubStateless
   *  placeholder ids cannot collide with it. The stub carries only ctrlId; the Dart side matches
   *  the existing controller by ctrlId and reuses it, so duration/self are not needed on rebuild. */
  void preregisterAnimationController(int ctrlId) {
    if (nextId <= ctrlId) nextId = ctrlId + 1;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("ctrlId", ctrlId);
    record(ctrlId, "subAnimatedStateAnimationController", p);
  }
  // Animation<T> params cannot be auto-generated (parameterised type); hand-maintained in gen.dart.
  @Override
  public int subAnimatedStateAnimationController(SubAnimatedState self, Duration duration) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("ctrlId", id);
    p.put("self", byId.get(self.getId()));
    p.put("duration", byId.get(duration.getId()));
    record(id, "subAnimatedStateAnimationController", p);
    return id;
  }
  @SuppressWarnings("unchecked")
  public void resolveDeferred(BuildContext ctx, java.util.List<Object> nestedStatesOut) {
    resolveDeferred(ctx, nestedStatesOut, null);
  }
  /** Web-mode overload: {@code animSink} is set on each nested SubAnimatedState BEFORE its
   *  initState runs, so controller commands issued there (e.g. forward()) route out the same
   *  way the root's do — buffered-then-replayed by the region. Without it a nested controller
   *  has no sink registered and every command is dropped. */
  @SuppressWarnings("unchecked")
  public void resolveDeferred(BuildContext ctx, java.util.List<Object> nestedStatesOut, java.util.function.Consumer<String> animSink) {
    while (!deferredStateless.isEmpty() || !deferredStateful.isEmpty()) {
      var ssSnap = new java.util.LinkedHashMap<>(deferredStateless);
      var sfSnap  = new java.util.LinkedHashMap<>(deferredStateful);
      deferredStateless.clear();
      deferredStateful.clear();
      for (var e : ssSnap.entrySet()) {
        int pid = e.getKey();
        Widget built = ((Function<BuildContext, Widget>) e.getValue()).apply(ctx);
        EwtNode resolved = byId.get(built.getId());
        byId.put(pid, resolved);
        replaceInAll(pid, resolved);
      }
      for (var e : sfSnap.entrySet()) {
        int pid = e.getKey();
        SubStatefulWidget ownerWidget = SubclassedInJava.getSubNatObj(pid);
        if (ownerWidget == null) continue;
        Object stateObj = ownerWidget.createStateFn();
        EwtNode resolved;
        if (stateObj instanceof SubState<?>) {
          SubState<?> ss = (SubState<?>) stateObj;
          ss.setWebWidget(ownerWidget);
          ss.initStateFn();
          Widget built = ss.buildFn(ctx);
          resolved = byId.get(built.getId());
          nestedStatesOut.add(ss);
        } else if (stateObj instanceof SubAnimatedState<?>) {
          SubAnimatedState<?> as = (SubAnimatedState<?>) stateObj;
          as.setWebWidget(ownerWidget);
          if (animSink != null) as.setWebAnimCommandSink(animSink);
          as.initStateFn();
          Widget built = as.buildFn(ctx);
          resolved = byId.get(built.getId());
          nestedStatesOut.add(as);
        } else { continue; }
        byId.put(pid, resolved);
        replaceInAll(pid, resolved);
      }
    }
  }
  private void replaceInAll(int oldId, EwtNode replacement) {
    for (EwtNode node : byId.values())
      replaceInParams(node.params(), oldId, replacement);
  }
  @SuppressWarnings("unchecked")
  private void replaceInParams(java.util.Map<String, Object> params, int oldId, EwtNode replacement) {
    for (var e : params.entrySet()) {
      Object v = e.getValue();
      if (v instanceof EwtNode && ((EwtNode) v).id() == oldId) e.setValue(replacement);
      else if (v instanceof java.util.List<?>) replaceInList((java.util.List<Object>) v, oldId, replacement);
    }
  }
  @SuppressWarnings("unchecked")
  private void replaceInList(java.util.List<Object> list, int oldId, EwtNode replacement) {
    for (int i = 0; i < list.size(); i++) {
      Object v = list.get(i);
      if (v instanceof EwtNode && ((EwtNode) v).id() == oldId) list.set(i, replacement);
      else if (v instanceof java.util.List<?>) replaceInList((java.util.List<Object>) v, oldId, replacement);
    }
  }
  // Animation<Offset> — serializes begin/end offsets + parent for Tween<Offset>.animate() on the Dart side.
  @Override
  public int offsetTween(Offset begin, Offset end, Animation parent) {
    int id = nextId++;
    java.util.Map<String,Object> p = new java.util.LinkedHashMap<>();
    p.put("begin", byId.get(begin.getId()));
    p.put("end", byId.get(end.getId()));
    p.put("parent", byId.get(parent.getId()));
    record(id, "offsetTween", p);
    return id;
  }
}
