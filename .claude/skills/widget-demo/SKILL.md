---
name: widget-demo
description: Use when widgets have just been added to EWT and passed their local checks, when an MR or batch that adds widgets needs visual proof, or when asked for a demo, gallery, recording or video of EWT widgets.
---

# Widget Demo

People trust a widget they can see running. The output is one gallery per batch,
which stays in the repo, and one short video of it, which goes to the MR's
Discord channel.

It runs before the push: the gallery ships in the MR that adds the widgets.

## 1. Decide what can be seen

List every widget the batch added and give each one a line: what the viewer
will see, or why there is nothing to see.

| The widget | In the demo |
|---|---|
| Paints, lays out, animates or answers the pointer | Yes |
| Only changes another widget EWT has (`TooltipVisibility`) | Yes, on top of that widget, with and without it side by side |
| Answers only a finger or a touchpad (`GlowingOverscrollIndicator`) | Yes: the recorder has `pan` |
| Hands down a value (`CupertinoUserInterfaceLevel`) | Yes when Java can read it: a child that prints or paints what `of(context)` returns |
| Only affects a widget EWT does not have yet, another platform, or debug builds | No |
| Has no effect of its own (`KeyedSubtree`) | No |

No widget left: there is no demo. Write the reasons in the MR's Evidence section
and stop here.

## 2. Write the gallery

`examples/src/main/java/dev/equo/gallery/WidgetBatch<NN>Gallery.java`, or
`<Widget>Gallery.java` outside a campaign. Take the layout from
`WidgetBatches01To03Gallery`; some of its cards only render, which is older than
the rule below.

- One `GalleryKit.card(name, status, demo)` per widget, in `GalleryKit.cards(...)`.
  A theme and its data class share one. Eight cards fit in the recorded window;
  the next ones go on a third row that the recording scrolls to.
- Any widget EWT already has may be used to make the new one show: a parent it
  needs, a button that triggers it, a field that takes the focus.
- Every card does something in the video, because a widget that only renders
  proves its first frame, not that it follows Java.
  - It has events: use them, all the ones a pointer or a key can trigger.
  - It has none: give the card a control that changes what the widget receives (a
    button for another colour, level or flag), or content that does something in
    it (buttons in a toolbar, a list that scrolls under an overlay).
  - Java can change nothing in it (`PerformanceOverlay`): it only renders.
- Every callback the card uses writes to its status line. That text changing is
  the proof that the event reached Java and came back. Keep a line that changes
  under 40 characters: when it wraps, the card moves under the pointer.
- The class comment gives the run command and the widgets left out, with the reason.

Add its row to the gallery table in `CLAUDE.md`.

## 3. Record it

```bash
JAVA_HOME=~/bin/jdk-22 ./gradlew :examples:classes -PuseLocal=true
JAVA_HOME=~/bin/jdk-22 python3 .claude/skills/widget-demo/scripts/record_demo.py \
    --main dev.equo.gallery.WidgetBatch<NN>Gallery --steps <scratchpad>/steps.txt --out <scratchpad>/demo.mp4
```

It records off screen, so it can run while people use the machine. The top of
the script documents the steps (`click X Y`, `drag X Y X2 Y2`, `wait S`...).

First record only what brings each group of cards into view (`wait 1`, then a
click on each tab, a scroll to each lower row) and read the coordinates off the
images in `demo-steps/`, whose pixels are the window's. Then write the real
steps: use every card, in reading order, and hold about a second
on what has just changed. Up to a minute in all.

It needs Linux with GNOME's `mutter`, and names whatever is missing. Where it
cannot run, commit the gallery and write "no video" and why under the MR's
**Not verified**.

## 4. Look at it

Read every image in `demo-steps/`. The demo is done when, for each card, one
image shows the widget and a later one shows it changed: in its status line, or
in the widget itself when it has no callback (a clip, a glow). Only the cards
where Java can change nothing are done with the first.

- A plain grey block where a widget should be is Flutter's release-mode error box.
- Nothing happened after a click: check in Flutter's source whether that widget
  takes the hit (an empty child does not) before blaming EWT.
- `FAILED` lists the exceptions of the app's log (`demo.log`).

A widget that does not work goes back to `add-widget` or `modify-generator`, and
the batch is not pushed with it. If it is already on main, open an issue
(`needs-generator-work`), take its card out and name it in the post.

## 5. Send it

The gallery is committed with the batch, before its review. Once the MR has its
Discord channel:

```bash
python3 .claude/skills/widget-campaign/scripts/discord.py post --mr <iid> --file <scratchpad>/demo.mp4 \
    --text "Demo of batch <NN>: <widgets shown>. Not in it: <widget (reason), ...>. Run it: <gradle command>"
```

`--mention ewt` pings the whole team: only when the user asks for it.

An MR without a channel gets none for this: give the user the video's path.
