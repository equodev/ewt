package dev.equo.gallery;

import java.util.List;

import dev.equo.ewt.*;

import static dev.equo.ewt.EWT.*;
import static dev.equo.gallery.GalleryKit.*;

/**
 * The widgets that batch 05 of the coverage campaign added, a card each, and
 * the ones it made work: a value typed by a type parameter is now the object
 * Java made (#115), so the radios select and DropdownButton keeps its choice.
 *
 *   ./gradlew :examples:run -PuseLocal=true -PmainClass=dev.equo.gallery.WidgetBatch05Gallery
 *
 * Not here: FocusTraversalOrder, whose order only OrderedTraversalPolicy reads,
 * and FocusTraversalGroup does not take a policy from Java yet; ActionListener,
 * whose listener runs when an action calls notifyActionListeners, which
 * CallbackAction never does.
 *
 * What the cards cannot show yet: TextSelectionGestureDetector's long press,
 * which answers touch only, and its double tap, which the recording cannot
 * click fast enough; AnimatedGrid and SliverAnimatedGrid
 * keep their initial items, because inserting goes through their State, which
 * Java cannot reach.
 */
public class WidgetBatch05Gallery {

  public static void main(String[] args) {
    App.runApp(MyApp::new);
  }

  static class MyApp extends SubStatelessWidget {
    @Override
    protected Widget build(BuildContext context) {
      return MaterialApp()
          .title("EWT — widget batch 05")
          .theme(ThemeData().colorScheme(ColorScheme_fromSeed(Colors.teal())).useMaterial3(true))
          .home(Scaffold()
              .backgroundColor(Color(0xfff3f4f8))
              .appBar(AppBar().title(Text("Batch 05")))
              .body(new Batch05()));
    }
  }

  static Widget column(WidgetI... children) {
    return Column().mainAxisSize(MainAxisSize.min).children(List.of(children));
  }

  static Widget row(WidgetI... children) {
    return Row().mainAxisSize(MainAxisSize.min).children(List.of(children));
  }

  static Widget box(double w, double h, ColorI color, String label) {
    return Container().width(w).height(h)
        .decoration(BoxDecoration().color(color).borderRadius(BorderRadius_circular(8.0)))
        .child(Center().child(Text(label).style(TextStyle().color(Colors.white()))));
  }

  // A method, not a static field: a colour is a Flutter object, so it can only be made once the app runs.
  static ColorI tileColor(int i) {
    return switch (i % 5) {
      case 0 -> Colors.teal();
      case 1 -> Colors.indigo();
      case 2 -> Colors.orange();
      case 3 -> Colors.pink();
      default -> Colors.blueGrey();
    };
  }

  static final List<String> ALIGN_NAMES = List.of("start", "center", "end");
  static final List<MainAxisAlignment> ALIGNS =
      List.of(MainAxisAlignment.start, MainAxisAlignment.center, MainAxisAlignment.end);

  static final double[][] ANCHORS = {{0.0, 0.0}, {150.0, 30.0}, {60.0, 90.0}, {260.0, 140.0}};

  static class Batch05 extends SubStatefulWidget {
    @Override
    protected State<Batch05> createState() {
      return new Batch05State();
    }
  }

  static class Batch05State extends SubState<Batch05> {
    String _size = "Medium";
    String _contact = "Email";
    String _cupertino = "Tea";
    String _drop = "Small";
    String _dropStatus = "Open it and pick a size";
    String _form = "Type a name";
    String _taps = "Click it, then drag across it";
    int _tapCount = 0;
    int _dragUpdates = 0;
    String _cupToolbar = "Click a button";
    String _spell = "Click a suggestion";
    int _anchor = 0;
    String _grid = "Click a tile, scroll it";
    String _sliverGrid = "Click a tile, scroll it";
    int _shade = 0;
    int _align = 2;
    String _bar = "alignment: end";

    @Override
    public Widget build(BuildContext context) {
      return cards(List.of(
          card("RadioGroup · Radio", "groupValue: " + _size,
              EWT.<EwtValue>RadioGroup()
                  .groupValue(EwtValue(_size).build())
                  .onChanged(v -> setState(() -> _size = ((EwtValue) v).text()))
                  .child(column(radio("Small"), radio("Medium"), radio("Large"))).build()),

          card("RadioListTile", "groupValue: " + _contact,
              SizedBox().width(250.0).child(EWT.<EwtValue>RadioGroup()
                  .groupValue(EwtValue(_contact).build())
                  .onChanged(v -> setState(() -> _contact = ((EwtValue) v).text()))
                  .child(column(radioTile("Email", "We write to you"), radioTile("Phone", "We call you"),
                      radioTile("Post", "We send a letter"))).build())),

          card("CupertinoRadio", "groupValue: " + _cupertino,
              EWT.<EwtValue>RadioGroup()
                  .groupValue(EwtValue(_cupertino).build())
                  .onChanged(v -> setState(() -> _cupertino = ((EwtValue) v).text()))
                  .child(column(cupertinoRadio("Tea"), cupertinoRadio("Coffee"), cupertinoRadio("Water"))).build()),

          card("DropdownButton", _dropStatus,
              EWT.<EwtValue>DropdownButton()
                  .value(EwtValue(_drop).build())
                  .onTap(() -> setState(() -> _dropStatus = "onTap: the menu opens"))
                  .onChanged(v -> setState(() -> {
                    _drop = ((EwtValue) v).text();
                    _dropStatus = "value: " + _drop;
                  }))
                  .items(List.of(sizeItem("Small"), sizeItem("Medium"), sizeItem("Large"))).build()),

          card("TextFormField", _form,
              SizedBox().width(250.0).child(TextFormField()
                  .decoration(InputDecoration().labelText("Name").border(OutlineInputBorder()))
                  .autovalidateMode(AutovalidateMode.onUserInteraction)
                  .validator(v -> v == null || v.length() < 3 ? "At least 3 letters" : null)
                  .onChanged(v -> setState(() -> _form = "onChanged: '" + v + "'")))),

          card("TextSelectionGestureDetector", _taps,
              TextSelectionGestureDetector()
                  .onTapDown(d -> setState(() -> _taps = "onTapDown"))
                  .onSingleTapUp(d -> setState(() -> _taps = "onSingleTapUp #" + (++_tapCount)))
                  .onDragSelectionStart(d -> setState(() -> {
                    _dragUpdates = 0;
                    _taps = "onDragSelectionStart";
                  }))
                  .onDragSelectionUpdate(d -> setState(() -> _taps = "onDragSelectionUpdate #" + (++_dragUpdates)))
                  .onDragSelectionEnd(d -> setState(() -> _taps = "onDragSelectionEnd after " + _dragUpdates))
                  .child(box(180.0, 90.0, Colors.teal(), "click or drag"))),

          card("CupertinoAdaptiveTextSelectionToolbar", _cupToolbar,
              SizedBox().width(260.0).height(150.0).child(
                  CupertinoAdaptiveTextSelectionToolbar_buttonItems()
                      .anchors(TextSelectionToolbarAnchors(Offset(10.0, 10.0)).build())
                      .buttonItems(List.of(
                          buttonItem("Copy", s -> _cupToolbar = s),
                          buttonItem("Paste", s -> _cupToolbar = s),
                          buttonItem("Select all", s -> _cupToolbar = s))))),

          card("SpellCheckSuggestionsToolbar", _spell,
              SizedBox().width(260.0).height(200.0).child(
                  SpellCheckSuggestionsToolbar(Offset(20.0, 20.0), List.of(
                      buttonItem("their", s -> _spell = s),
                      buttonItem("there", s -> _spell = s),
                      buttonItem("they're", s -> _spell = s))))),

          card("CustomSingleChildLayout",
              "anchor (" + (int) ANCHORS[_anchor][0] + ", " + (int) ANCHORS[_anchor][1] + ")",
              column(
                  Container().width(260.0).height(150.0)
                      .decoration(BoxDecoration().border(Border_all().color(Colors.teal()).width(2.0)))
                      .child(CustomSingleChildLayout(DesktopTextSelectionToolbarLayoutDelegate(
                              Offset(ANCHORS[_anchor][0], ANCHORS[_anchor][1])))
                          .child(box(90.0, 40.0, Colors.indigo(), "child"))),
                  SizedBox().height(10.0),
                  ElevatedButton().child(Text("Move the anchor"))
                      .onPressed(() -> setState(() -> _anchor = (_anchor + 1) % ANCHORS.length)))),

          card("AnimatedGrid", _grid,
              column(
                  SizedBox().width(260.0).height(150.0).child(
                      AnimatedGrid((ctx, i, animation) -> tile(i, "grid", s -> _grid = s),
                              SliverGridDelegateWithFixedCrossAxisCount(3)
                                  .mainAxisSpacing(6.0).crossAxisSpacing(6.0))
                          .initialItemCount(15)),
                  SizedBox().height(10.0),
                  ElevatedButton().child(Text("Recolor"))
                      .onPressed(() -> setState(() -> _shade = (_shade + 1) % 5)))),

          card("SliverAnimatedGrid", _sliverGrid,
              SizedBox().width(260.0).height(190.0).child(
                  CustomScrollView().slivers(List.of(
                      SliverAnimatedGrid((ctx, i, animation) -> tile(i, "sliver", s -> _sliverGrid = s),
                              SliverGridDelegateWithFixedCrossAxisCount(4)
                                  .mainAxisSpacing(6.0).crossAxisSpacing(6.0))
                          .initialItemCount(24))))),

          card("ButtonBarTheme", _bar,
              column(
                  Container().width(260.0)
                      .decoration(BoxDecoration().border(Border_all().color(Colors.black12()).width(1.0)))
                      .child(ButtonBarTheme(ButtonBarThemeData().alignment(ALIGNS.get(_align)),
                          ButtonBar().children(List.of(
                              TextButton().child(Text("No"))
                                  .onPressed(() -> setState(() -> _bar = "onPressed: No")),
                              FilledButton().child(Text("Yes"))
                                  .onPressed(() -> setState(() -> _bar = "onPressed: Yes")))))),
                  SizedBox().height(16.0),
                  ElevatedButton().child(Text("Change alignment"))
                      .onPressed(() -> setState(() -> {
                        _align = (_align + 1) % ALIGNS.size();
                        _bar = "alignment: " + ALIGN_NAMES.get(_align);
                      }))))
      ));
    }

    Widget radio(String label) {
      return row(Radio(EwtValue(label).build()).build(), SizedBox().width(4.0), Text(label));
    }

    Widget radioTile(String label, String subtitle) {
      return RadioListTile(EwtValue(label).build()).dense(true)
          .title(Text(label)).subtitle(Text(subtitle)).build();
    }

    Widget cupertinoRadio(String label) {
      return Padding(EdgeInsets_symmetric().vertical(4.0)).child(
          row(CupertinoRadio(EwtValue(label).build()).build(), SizedBox().width(10.0), Text(label)));
    }

    DropdownMenuItem<EwtValue> sizeItem(String label) {
      return EWT.<EwtValue>DropdownMenuItem().value(EwtValue(label).build()).child(Text(label)).build();
    }

    ContextMenuButtonItem buttonItem(String label, java.util.function.Consumer<String> status) {
      return ContextMenuButtonItem().label(label)
          .onPressed(() -> setState(() -> status.accept("onPressed: " + label))).build();
    }

    Widget tile(int i, String grid, java.util.function.Consumer<String> status) {
      ColorI color = tileColor(i + _shade);
      return GestureDetector()
          .onTap(() -> setState(() -> status.accept("onTap: " + grid + " tile " + (i + 1))))
          .child(box(60.0, 40.0, color, String.valueOf(i + 1)));
    }
  }
}
