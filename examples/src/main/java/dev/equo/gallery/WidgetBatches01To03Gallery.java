package dev.equo.gallery;

import java.util.List;
import java.util.function.Consumer;

import dev.equo.ewt.*;

import static dev.equo.ewt.EWT.*;
import static dev.equo.gallery.GalleryKit.*;

/**
 * The widgets that batches 01 to 03 of the coverage campaign added: a tab per
 * batch, a card per widget.
 *
 *   ./gradlew :examples:run -PuseLocal=true -PmainClass=dev.equo.gallery.WidgetBatches01To03Gallery
 *
 * Not here, because nothing of theirs can be seen in a desktop window:
 * Disable/EnableWidgetInspectorScope (the inspector is debug only), DragBoundary,
 * FlexibleSpaceBarSettings and MenuAcceleratorCallbackBinding (read by widgets
 * EWT does not have yet), KeyedSubtree and ShortcutRegistrar (no visual of their
 * own), SensitiveContent (Android), UnmanagedRestorationScope (state restoration,
 * which phones have).
 */
public class WidgetBatches01To03Gallery {

  public static void main(String[] args) {
    App.runApp(MyApp::new);
  }

  static class MyApp extends SubStatelessWidget {
    @Override
    protected Widget build(BuildContext context) {
      return MaterialApp()
          .title("EWT — widget batches 01 to 03")
          .theme(ThemeData().colorScheme(ColorScheme_fromSeed(Colors.indigo())).useMaterial3(true))
          .home(DefaultTabController(3)
              .child(Scaffold()
                  .backgroundColor(Color(0xfff3f4f8))
                  .appBar(AppBar()
                      .title(Text("New widgets"))
                      .bottom(TabBar(List.of(Tab().text("Batch 01"), Tab().text("Batch 02"), Tab().text("Batch 03")))))
                  .body(TabBarView(List.of(new Batch01(), new Batch02(), new Batch03())))));
    }
  }

  static Widget box(double w, double h, ColorI color, String label) {
    return Container().width(w).height(h)
        .decoration(BoxDecoration().color(color).borderRadius(BorderRadius_circular(8.0)))
        .child(Center().child(Text(label).style(TextStyle().color(Colors.white()))));
  }

  static Widget column(WidgetI... children) {
    return Column().mainAxisSize(MainAxisSize.min).children(List.of(children));
  }

  static class Batch01 extends SubStatefulWidget {
    @Override
    protected State<Batch01> createState() {
      return new Batch01State();
    }
  }

  static class Batch01State extends SubState<Batch01> {
    boolean _raised = false;
    double _progress = 0.25;

    @Override
    public Widget build(BuildContext context) {
      return cards(List.of(
          card("AnimatedPhysicalModel", _raised ? "elevation 16" : "elevation 0: click it",
              GestureDetector().behavior(HitTestBehavior.opaque)  // its child is empty, so nothing else takes the hit
                  .onTap(() -> setState(() -> _raised = !_raised))
                  .child(AnimatedPhysicalModel(SizedBox().width(150.0).height(100.0))
                      .duration(Duration().milliseconds(500))
                      .elevation(_raised ? 16.0 : 0.0)
                      .color(_raised ? Colors.amber() : Colors.indigo())
                      .shadowColor(Colors.black())
                      .borderRadius(BorderRadius_circular(16.0)))),

          card("CupertinoLinearActivityIndicator", "progress " + Math.round(_progress * 100) + " %",
              column(
                  SizedBox().width(220.0).child(CupertinoLinearActivityIndicator(_progress).height(8.0)),
                  SizedBox().height(20.0),
                  ElevatedButton().child(Text("+25 %"))
                      .onPressed(() -> setState(() -> _progress = _progress >= 1 ? 0 : _progress + 0.25)))),

          card("CupertinoFocusHalo", "Click the field: the halo follows the focus",
              SizedBox().width(220.0).child(
                  CupertinoFocusHalo_withRRect(CupertinoTextField().placeholder("focus me"),
                      BorderRadius_circular(8.0)))),

          card("DropdownButtonHideUnderline", "Without it, and with it",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  dropdown(), DropdownButtonHideUnderline(dropdown())))),

          card("CupertinoDesktopTextSelectionToolbar", "Anchored at (20, 20) of the box",
              stage(240.0, 150.0, CupertinoDesktopTextSelectionToolbar(Offset(20.0, 20.0), List.of(
                  Padding(EdgeInsets_all(6.0)).child(Text("Cut")),
                  Padding(EdgeInsets_all(6.0)).child(Text("Copy")),
                  Padding(EdgeInsets_all(6.0)).child(Text("Paste")))))),

          card("CupertinoPickerDefaultSelectionOverlay", "The grey band over the middle row",
              SizedBox().width(200.0).height(120.0).child(Stack().children(List.of(
                  Column().children(List.of(row("Monday"), row("Tuesday"), row("Wednesday"))),
                  Positioned().top(40.0).left(0.0).right(0.0).height(40.0)
                      .child(CupertinoPickerDefaultSelectionOverlay()))))),

          card("CupertinoPageScaffoldBackgroundColor", "The box paints the colour maybeOf(context) returns",
              CupertinoPageScaffoldBackgroundColor(new InheritedColorBox(), Colors.teal())),

          card("CupertinoUserInterfaceLevel", "Each box prints what of(context) returns",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  CupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData.base, new LevelBox()),
                  CupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData.elevated, new LevelBox()))))));
    }

    Widget dropdown() {
      return DropdownButton().hint(Text("Pick")).onChanged(v -> {})
          .items(List.of(DropdownMenuItem().child(Text("One")).build())).build();
    }

    Widget row(String day) {
      return SizedBox().height(40.0).child(Center().child(Text(day)));
    }
  }

  static class InheritedColorBox extends SubStatelessWidget {
    @Override
    protected Widget build(BuildContext context) {
      return rect(140.0, 90.0, CupertinoPageScaffoldBackgroundColor.maybeOf(context));
    }
  }

  static class LevelBox extends SubStatelessWidget {
    @Override
    protected Widget build(BuildContext context) {
      return box(110.0, 80.0, Colors.blueGrey(), CupertinoUserInterfaceLevel.of(context).name());
    }
  }

  static class Batch02 extends SubStatefulWidget {
    @Override
    protected State<Batch02> createState() {
      return new Batch02State();
    }
  }

  static class Batch02State extends SubState<Batch02> {
    String _drag = "Press and hold, then drag";
    String _pop = "canPop is false: press the button";
    int _blocked = 0;
    double _stretch = 0.0;

    @Override
    public Widget build(BuildContext context) {
      return cards(List.of(
          card("DeviceOrientationBuilder", "The builder gets the orientation",
              DeviceOrientationBuilder((ctx, orientation) ->
                  box(150.0, 90.0, Colors.indigo(), orientation.name()))),

          card("LongPressDraggable", _drag,
              LongPressDraggable(box(120.0, 60.0, Colors.deepPurple(), "hold me"),
                  Material().color(Colors.transparent()).child(box(120.0, 60.0, Colors.orange(), "dragging")))
                  .childWhenDragging(box(120.0, 60.0, Colors.grey(), "was here"))
                  .onDragStarted(() -> setState(() -> _drag = "onDragStarted"))
                  .onDragEnd(d -> setState(() -> _drag = "onDragEnd at "
                      + Math.round(d.offset().dx()) + ", " + Math.round(d.offset().dy()))).build()),

          card("PopScope", _pop,
              PopScope(ElevatedButton().child(Text("Go back")).onPressed(() -> Navigator.maybePop(context)))
                  .canPop(false)
                  .onPopInvokedWithResult((didPop, result) -> setState(() ->
                      _pop = "Pop blocked " + ++_blocked + " time(s)")).build()),

          card("StretchEffect", "stretchStrength " + Math.round(_stretch * 100) / 100.0,
              column(
                  stage(200.0, 110.0, StretchEffect().axis(Axis.vertical).stretchStrength(_stretch)
                      .child(Column().children(List.of(
                          rect(198.0, 27.0, Colors.red()), rect(198.0, 27.0, Colors.amber()),
                          rect(198.0, 27.0, Colors.green()), rect(198.0, 27.0, Colors.blue()))))),
                  Slider(_stretch).onChanged(v -> setState(() -> _stretch = v)))),

          card("TooltipVisibility", "Hover both: only the first one answers",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  TooltipVisibility(true, Tooltip().message("I am the tooltip")
                      .child(box(100.0, 60.0, Colors.teal(), "visible"))),
                  TooltipVisibility(false, Tooltip().message("Never shown")
                      .child(box(100.0, 60.0, Colors.grey(), "hidden")))))),

          card("SelectionContainer.disabled", "Drag over the three lines: the middle one stays out",
              SelectionArea(column(
                  Text("This line can be selected"),
                  SelectionContainer_disabled(Text("This one cannot")),
                  Text("And this one can again")))),

          card("LicensePage", "The whole page, inside the card",
              SizedBox().width(270.0).height(210.0).child(
                  LicensePage().applicationName("EWT gallery").applicationVersion("batch 02"))),

          card("PerformanceOverlay", "Frame times, drawn by the engine",
              SizedBox().width(260.0).height(160.0).child(ClipRect().child(PerformanceOverlay_allEnabled())))));
    }
  }

  static class Batch03 extends SubStatefulWidget {
    @Override
    protected State<Batch03> createState() {
      return new Batch03State();
    }
  }

  static class Batch03State extends SubState<Batch03> {
    static final List<String> BANNER_COLORS = List.of("amber", "lime", "cyan");

    double _t = 0.0;
    int _navIndex = 0;
    String _nav = "Click an item";
    boolean _clip = true;
    double _lensX = 120.0, _lensY = 105.0;
    String _lens = "Drag over the text: the lens follows";
    double _cupertinoX = 120.0, _cupertinoY = 105.0;
    String _cupertino = "Drag over the text: magnificationScale 1.5";
    int _banner = 0;
    String _overlay = "Drag both out of their box";
    String _row = "Click a name: the ink covers its row";

    @Override
    public Widget build(BuildContext context) {
      Size size = Size.lerp(Size(60.0, 40.0), Size(220.0, 130.0), _t);
      return cards(List.of(
          card("Size", "Size.lerp gives " + Math.round(size.width()) + " x " + Math.round(size.height()),
              column(
                  SizedBox().height(140.0).child(Center().child(
                      SizedBox_fromSize().size(size).child(ColoredBox(Colors.indigo())))),
                  Slider(_t).onChanged(v -> setState(() -> _t = v)))),

          card("BottomNavigationBar", _nav,
              BottomNavigationBar(List.of(
                      BottomNavigationBarItem(Icon(Icons.home())).label("Home"),
                      BottomNavigationBarItem(Icon(Icons.search())).label("Search"),
                      BottomNavigationBarItem(Icon(Icons.star())).label("Starred")))
                  .currentIndex(_navIndex)
                  .onTap(i -> setState(() -> {
                    _navIndex = i;
                    _nav = "onTap(" + i + ")";
                  }))),

          card("ClipPath", "clipBehavior: " + (_clip ? "antiAlias, cut to its box" : "none, the corners stick out"),
              column(
                  ClipPath().clipBehavior(_clip ? Clip.antiAlias : Clip.none)
                      .child(Transform_rotate(0.35).alignment(Alignment.center()).child(rect(140.0, 90.0, Colors.teal()))),
                  SizedBox().height(40.0),
                  ElevatedButton().child(Text("Toggle the clip")).onPressed(() -> setState(() -> _clip = !_clip)))),

          card("Magnifier", _lens,
              lens(_lensX, _lensY, 120.0, 50.0, 40.95,
                  Magnifier().size(Size(120.0, 50.0)).filmColor(Color(0x33ff9800)),
                  p -> setState(() -> {
                    _lensX = p.dx();
                    _lensY = p.dy();
                    _lens = "Enlarging " + Math.round(_lensX) + ", " + Math.round(_lensY);
                  }))),

          card("CupertinoMagnifier", _cupertino,
              lens(_cupertinoX, _cupertinoY, 120.0, 60.0, 49.75,
                  CupertinoMagnifier().size(Size(120.0, 60.0)).magnificationScale(1.5),
                  p -> setState(() -> {
                    _cupertinoX = p.dx();
                    _cupertinoY = p.dy();
                    _cupertino = "Enlarging " + Math.round(_cupertinoX) + ", " + Math.round(_cupertinoY);
                  }))),

          card("MaterialBannerTheme, MaterialBannerThemeData", "Themed: " + BANNER_COLORS.get(_banner),
              column(
                  banner("No theme"),
                  SizedBox().height(12.0),
                  MaterialBannerTheme()
                      .data(MaterialBannerThemeData().backgroundColor(bannerColor())
                          .contentTextStyle(TextStyle().fontSize(18.0).color(Colors.black())))
                      .child(banner("Themed")))),

          card("Overlay", _overlay,
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  stage(120.0, 120.0, Overlay.wrap(Center().child(dragMe("Overlay", Colors.indigo())))),
                  stage(120.0, 120.0, Center().child(dragMe("without", Colors.grey())))))),

          card("BackdropGroup", "Pane B blurs pane A too, unless they are grouped (left)",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  frosted(true), frosted(false)))),

          card("SliverClipRRect", "Scroll: followEdge, and clipOverlap none",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  underHeader(SliverClipRRect(rows()).borderRadius(BorderRadius_circular(20.0))
                      .clipOverlap(ClipOverlapBehavior.followEdge)),
                  underHeader(SliverClipRRect(rows()).borderRadius(BorderRadius_circular(20.0))
                      .clipOverlap(ClipOverlapBehavior.none))))),

          card("SliverClipRect", "Scroll: with it, and without it",
              Row().mainAxisAlignment(MainAxisAlignment.spaceEvenly).children(List.of(
                  underHeader(SliverClipRect(rows())), underHeader(rows())))),

          card("TableRowInkWell", _row,
              DataTable(List.of(DataColumn(Text("Name")), DataColumn(Text("Role"))))
                  .horizontalMargin(12.0).columnSpacing(40.0)
                  .addRows(tableRow("Ada", "Engineer"), tableRow("Grace", "Admiral"), tableRow("Linus", "Student"))),

          card("GlowingOverscrollIndicator", "Pull past an end with a touchpad",
              stage(240.0, 150.0, GlowingOverscrollIndicator()
                  .axisDirection(AxisDirection.down).color(Colors.pink())
                  .child(ListView().children(List.of(
                      row("One"), row("Two"), row("Three"), row("Four"), row("Five"), row("Six"))))))));
    }

    /** Text under a lens that follows the drag: the lens shows the point {@code focal} pixels below its own centre. */
    Widget lens(double x, double y, double w, double h, double focal, WidgetI magnifier, Consumer<Offset> moved) {
      return GestureDetector().behavior(HitTestBehavior.opaque)
          .onPanUpdate(d -> moved.accept(d.localPosition()))
          .child(SizedBox().width(250.0).height(180.0).child(Stack().clipBehavior(Clip.none).children(List.of(
              Positioned().left(0.0).top(50.0).child(SizedBox().width(250.0).child(
                  Text("The quick brown fox jumps over the lazy dog. Pack my box with five dozen liquor jugs."
                      + " How vexingly quick daft zebras jump. Sphinx of black quartz, judge my vow."))),
              Positioned().left(x - w / 2).top(y - focal - h / 2).child(magnifier)))));
    }

    Widget banner(String text) {
      return MaterialBanner(Text(text)).addActions(
          TextButton().child(Text("Next colour"))
              .onPressed(() -> setState(() -> _banner = (_banner + 1) % BANNER_COLORS.size())));
    }

    ColorI bannerColor() {
      return List.<ColorI>of(Colors.amber(), Colors.lime(), Colors.cyan()).get(_banner);
    }

    Widget dragMe(String label, ColorI color) {
      return Draggable(box(80.0, 50.0, color, label),
          Material().color(Colors.transparent()).child(box(80.0, 50.0, color, label)))
          .childWhenDragging(box(80.0, 50.0, Colors.black12(), ""))
          .onDragStarted(() -> setState(() -> _overlay = label + ": onDragStarted"))
          .onDragEnd(d -> setState(() -> _overlay = label + ": onDragEnd")).build();
    }

    Widget frosted(boolean grouped) {
      Widget panes = Stack().children(List.of(
          Positioned_fill().child(Column().children(List.of(
              rect(118.0, 30.0, Colors.red()), rect(118.0, 30.0, Colors.white()),
              rect(118.0, 30.0, Colors.blue()), rect(118.0, 30.0, Colors.white()),
              rect(118.0, 30.0, Colors.green())))),
          Positioned().left(10.0).top(10.0).child(pane("A")),
          Positioned().left(40.0).top(60.0).child(pane("B")))).build();
      return stage(120.0, 152.0, grouped ? BackdropGroup(panes).build() : panes);
    }

    Widget pane(String label) {
      return ClipRect().child(BackdropFilter_grouped().filter(ImageFilter_blur().sigmaX(4.0).sigmaY(4.0))
          .child(Container().width(70.0).height(80.0)
              .decoration(BoxDecoration().color(Color(0x66000000))
                  .border(Border_all().color(Colors.black()).width(2.0)))
              .child(Center().child(Text(label).style(TextStyle().fontSize(28.0).color(Colors.white()))))));
    }

    /** A see-through header pinned over {@code sliver}, so what goes on under it shows. */
    Widget underHeader(WidgetI sliver) {
      return stage(125.0, 190.0, CustomScrollView().slivers(List.of(
          PinnedHeaderSliver().child(Container().height(50.0).color(Color(0x443f51b5))
              .child(Center().child(Text("header")))),
          sliver,
          SliverToBoxAdapter().child(SizedBox().height(120.0)))));
    }

    Widget rows() {
      return SliverList_list(List.of(
          rect(125.0, 40.0, Colors.red()), rect(125.0, 40.0, Colors.amber()), rect(125.0, 40.0, Colors.green()),
          rect(125.0, 40.0, Colors.blue()), rect(125.0, 40.0, Colors.purple()))).build();
    }

    Widget row(String text) {
      return SizedBox().height(40.0).child(Center().child(Text(text)));
    }

    DataRowI tableRow(String name, String role) {
      return DataRow().addCells(
          DataCell(TableRowInkWell().onTap(() -> setState(() -> _row = "onTap: " + name))
              .child(SizedBox().width(70.0).height(40.0).child(Align().alignment(Alignment.centerLeft()).child(Text(name))))),
          DataCell(Text(role)));
    }
  }
}
