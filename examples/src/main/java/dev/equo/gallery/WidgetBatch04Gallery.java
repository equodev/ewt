package dev.equo.gallery;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import dev.equo.ewt.*;

import static dev.equo.ewt.EWT.*;
import static dev.equo.gallery.GalleryKit.*;

/**
 * The widgets that batch 04 of the coverage campaign added, a card each.
 *
 *   ./gradlew :examples:run -PuseLocal=true -PmainClass=dev.equo.gallery.WidgetBatch04Gallery
 *
 * Not here: RawGestureDetector, whose {@code gestures} map Java cannot build
 * yet, so it recognizes nothing.
 *
 * What the cards cannot show yet: RawTooltip's onTriggered, which answers
 * touch and stylus only, so its card changes the tooltip from Java instead;
 * CustomPaint paints nothing, because its painter is a CustomPainter subclass,
 * which Java cannot write yet; AnimatedList and SliverAnimatedList keep their
 * initial items, because inserting goes through their State, which Java cannot
 * reach.
 */
public class WidgetBatch04Gallery {

  public static void main(String[] args) {
    App.runApp(MyApp::new);
  }

  static class MyApp extends SubStatelessWidget {
    @Override
    protected Widget build(BuildContext context) {
      return MaterialApp()
          .title("EWT — widget batch 04")
          .theme(ThemeData().colorScheme(ColorScheme_fromSeed(Colors.indigo())).useMaterial3(true))
          .home(Scaffold()
              .backgroundColor(Color(0xfff3f4f8))
              .appBar(AppBar().title(Text("Batch 04")))
              .body(new Batch04()));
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

  /** One row of the reorderable and animated lists. */
  static Widget row(String label, ColorI color) {
    return Container().height(40.0)
        .margin(EdgeInsets_symmetric().vertical(2.0))
        .padding(EdgeInsets_symmetric().horizontal(12.0))
        .decoration(BoxDecoration().color(color).borderRadius(BorderRadius_circular(6.0)))
        .child(Align().alignment(Alignment.centerLeft())
            .child(Text(label).style(TextStyle().color(Colors.white()))));
  }

  /** Moves an item the way onReorderItem reports it: `to` already counts the removal. */
  static String move(List<String> items, int from, int to) {
    String item = items.remove(from);
    items.add(to, item);
    return item;
  }

  static class Batch04 extends SubStatefulWidget {
    @Override
    protected State<Batch04> createState() {
      return new Batch04State();
    }
  }

  static class Batch04State extends SubState<Batch04> {
    static final List<String> NAMES = List.of("Apples", "Bread", "Cheese", "Dates");

    final List<String> _view = new ArrayList<>(NAMES);
    final List<String> _list = new ArrayList<>(NAMES);
    final List<String> _sliver = new ArrayList<>(NAMES);

    String _anchor = "Hold the button: the menu opens";
    String _picked = "nothing";
    String _item = "Hover or click an item";
    double _paint = 60.0;
    boolean _filled = false;
    int _tile = -1;
    String _drop = "Open it and pick a size";
    String _ink = "Hover, click or hold it";
    String _viewStatus = "Drag a handle on the right";
    String _listStatus = "Drag a row";
    String _sliverStatus = "Drag a row";
    int _tip = 1;

    @Override
    public Widget build(BuildContext context) {
      return cards(List.of(
          card("CupertinoMenuAnchor", _anchor,
              CupertinoMenuAnchor()
                  .enableLongPressToOpen(true)
                  .onOpen(() -> setState(() -> _anchor = "onOpen"))
                  .onClose(() -> setState(() -> _anchor = "onClose, picked " + _picked))
                  .addAllMenuChildren(List.of(
                      menuItem("Copy"), menuItem("Share"),
                      CupertinoMenuItem(Text("Delete")).isDestructiveAction(true)
                          .onPressed(() -> setState(() -> _picked = "Delete"))))
                  .child(box(150.0, 56.0, Colors.indigo(), "hold me"))),

          card("CupertinoMenuItem", _item,
              SizedBox().width(260.0).child(column(
                  CupertinoMenuItem(Text("Rename"))
                      .subtitle(Text("Give it a new name"))
                      .leading(Icon(Icons.edit()))
                      .onHover(in -> { if (in) setState(() -> _item = "onHover: Rename"); })
                      .onPressed(() -> setState(() -> _item = "onPressed: Rename")),
                  CupertinoMenuItem(Text("Delete")).isDestructiveAction(true)
                      .onHover(in -> { if (in) setState(() -> _item = "onHover: Delete"); })
                      .onPressed(() -> setState(() -> _item = "onPressed: Delete"))))),

          card("CustomPaint", "size " + Math.round(_paint) + " px, no painter yet",
              column(
                  Container()
                      .decoration(BoxDecoration().border(Border_all().color(Colors.indigo()).width(2.0)))
                      .child(CustomPaint().size(Size(_paint, _paint))),
                  SizedBox().height(16.0),
                  ElevatedButton().child(Text("Grow"))
                      .onPressed(() -> setState(() -> _paint = _paint >= 140.0 ? 40.0 : _paint + 50.0)))),

          card("InputDecorationTheme", _filled ? "filled: true, amber" : "filled: false",
              SizedBox().width(250.0).child(column(
                  InputDecorationTheme()
                      .filled(_filled)
                      .fillColor(Color(0xffffe082))
                      .border(OutlineInputBorder())
                      .child(TextField().decoration(InputDecoration().labelText("Under the theme"))),
                  SizedBox().height(10.0),
                  TextField().decoration(InputDecoration().labelText("Outside it")),
                  SizedBox().height(10.0),
                  ElevatedButton().child(Text("Toggle fill"))
                      .onPressed(() -> setState(() -> _filled = !_filled))))),

          card("ListTileTheme", _tile < 0 ? "Click a tile" : "selected: tile " + (_tile + 1),
              SizedBox().width(250.0).child(Material().color(Colors.transparent()).child(
                  ListTileTheme()
                      .dense(true)
                      .tileColor(Color(0xffe8eaf6))
                      .selectedColor(Colors.white())
                      .selectedTileColor(Colors.indigo())
                      .shape(RoundedRectangleBorder().borderRadius(BorderRadius_circular(8.0)))
                      .child(column(tile(0), SizedBox().height(6.0), tile(1), SizedBox().height(6.0), tile(2)))))),

          card("DropdownButtonFormField", _drop,
              SizedBox().width(220.0).child(EWT.<EwtValue>DropdownButtonFormField()
                  .decoration(InputDecoration().labelText("Size"))
                  .initialValue(EwtValue("Small").build())
                  .onTap(() -> setState(() -> _drop = "onTap: the menu opens"))
                  .onChanged(v -> setState(() -> _drop = "onChanged: " + ((EwtValue) v).text()))
                  .items(List.of(sizeItem("Small"), sizeItem("Medium"), sizeItem("Large"))).build())),

          card("InkResponse", _ink,
              Material().color(Colors.transparent()).child(
                  InkResponse()
                      .radius(70.0)
                      .splashColor(Color(0x553f51b5))
                      .onTap(() -> setState(() -> _ink = "onTap"))
                      .onLongPress(() -> setState(() -> _ink = "onLongPress"))
                      .onHover(in -> setState(() -> _ink = in ? "onHover: in" : "onHover: out"))
                      .child(SizedBox().width(140.0).height(100.0)
                          .child(Center().child(Text("ink here")))))),

          card("RawTooltip", "Hover it: the tooltip says #" + _tip,
              column(
                  RawTooltip()
                      .semanticsTooltip("Built by Java")
                      .tooltipBuilder((ctx, animation) -> FadeTransition(animation).child(Container()
                          .padding(EdgeInsets_all(8.0))
                          .decoration(BoxDecoration().color(Colors.black87()).borderRadius(BorderRadius_circular(6.0)))
                          .child(Text("Built by Java, #" + _tip).style(TextStyle().color(Colors.white())))))
                      .child(box(150.0, 56.0, Colors.teal(), "hover me")),
                  SizedBox().height(16.0),
                  ElevatedButton().child(Text("Next text")).onPressed(() -> setState(() -> _tip++)))),

          card("ReorderableListView", _viewStatus,
              SizedBox().width(260.0).height(190.0).child(
                  ReorderableListView(keyed(_view, Colors.indigo()))
                      .onReorderItem((from, to) -> setState(() -> _viewStatus =
                          "onReorderItem " + move(_view, from, to) + ": " + from + " to " + to)))),

          card("ReorderableList", _listStatus,
              SizedBox().width(260.0).height(190.0).child(
                  ReorderableList((ctx, i) -> draggable(_list, i, Colors.teal()), _list.size())
                      .proxyDecorator((child, i, animation) -> Material().elevation(6.0).child(child))
                      .onReorderItem(reordered(_list, s -> _listStatus = s)))),

          card("SliverReorderableList", _sliverStatus,
              SizedBox().width(260.0).height(190.0).child(CustomScrollView().slivers(List.of(
                  SliverReorderableList((ctx, i) -> draggable(_sliver, i, Colors.deepOrange()), _sliver.size())
                      .proxyDecorator((child, i, animation) -> Material().elevation(6.0).child(child))
                      .onReorderItem(reordered(_sliver, s -> _sliverStatus = s)))))),

          card("AnimatedList", "Scroll it: Java builds each row",
              SizedBox().width(260.0).height(190.0).child(
                  AnimatedList((ctx, i, animation) ->
                      FadeTransition(animation).child(row("Row " + (i + 1), Colors.blueGrey())))
                      .initialItemCount(20))),

          card("SliverAnimatedList", "Scroll it: Java builds each row",
              SizedBox().width(260.0).height(190.0).child(CustomScrollView().slivers(List.of(
                  SliverAnimatedList((ctx, i, animation) ->
                      FadeTransition(animation).child(row("Sliver row " + (i + 1), Colors.purple())))
                      .initialItemCount(20)))))));
    }

    WidgetI menuItem(String label) {
      return CupertinoMenuItem(Text(label)).onPressed(() -> setState(() -> _picked = label));
    }

    Widget tile(int i) {
      return ListTile().title(Text("Tile " + (i + 1))).selected(_tile == i)
          .onTap(() -> setState(() -> _tile = i));
    }

    DropdownMenuItem<EwtValue> sizeItem(String label) {
      return EWT.<EwtValue>DropdownMenuItem().value(EwtValue(label).build()).child(Text(label)).build();
    }

    /** ReorderableListView reads a key on every child; KeyedSubtree.wrap gives one that follows the item. */
    List<WidgetI> keyed(List<String> items, ColorI color) {
      List<WidgetI> rows = new ArrayList<>();
      for (String item : items) {
        rows.add(KeyedSubtree_wrap(row(item, color), NAMES.indexOf(item)));
      }
      return rows;
    }

    /** A ReorderableList row starts a drag only through a listener; this one covers the whole row. */
    Widget draggable(List<String> items, int i, ColorI color) {
      String item = items.get(i);
      return KeyedSubtree_wrap(ReorderableDragStartListener(row(item, color), i), NAMES.indexOf(item)).build();
    }

    BiConsumer<Integer, Integer> reordered(List<String> items, java.util.function.Consumer<String> status) {
      return (from, to) -> setState(() -> status.accept(
          "onReorderItem " + move(items, from, to) + ": " + from + " to " + to));
    }
  }
}
