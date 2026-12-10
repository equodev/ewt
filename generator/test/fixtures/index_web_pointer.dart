// Generation-index fixture for the web wiring of pointer-event callbacks
// (generation_test.dart). The pointer events make PointerEnterEventListener and
// its siblings supported callback types; InkWell carries a wired
// ValueChanged<bool> for contrast.
//
// The first entry is treated as `widgetElement` by Types(); the rest are the
// widgets to be generated.
import 'package:flutter/gestures.dart' as g;
import 'package:flutter/widgets.dart' as w;
import 'package:flutter/material.dart' as m;
import 'package:generator/pointer_event_methods.dart' as pem;

w.Widget? widget;
w.MouseRegion? mouseRegion;
m.InkWell? inkWell;
g.PointerEnterEvent? pointerEnterEvent;
g.PointerExitEvent? pointerExitEvent;
g.PointerHoverEvent? pointerHoverEvent;
pem.PointerEventMethods? pointerEventMethods;
