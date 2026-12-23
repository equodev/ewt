package dev.equo.ewt;

/** Pointer events for web-mode callbacks, built from the fields the browser sends. */
public final class EwtWebPointerEvents {
  private EwtWebPointerEvents() {}

  public static PointerDownEvent pointerDownEvent(Object payload) {
    EwtWebPointerFields f = new EwtWebPointerFields(payload);
    return new PointerDownEvent() {
      @Override public Offset position() { return f.offset("position"); }
      @Override public Offset delta() { return f.offset("delta"); }
      @Override public int pointer() { return f.integer("pointer"); }
      @Override public int buttons() { return f.integer("buttons"); }
      @Override public boolean down() { return f.bool("down"); }
      @Override public double pressure() { return f.number("pressure"); }
      @Override public double distance() { return f.number("distance"); }
      @Override public double size() { return f.number("size"); }
    };
  }

  public static PointerEnterEvent pointerEnterEvent(Object payload) {
    EwtWebPointerFields f = new EwtWebPointerFields(payload);
    return new PointerEnterEvent() {
      @Override public Offset position() { return f.offset("position"); }
      @Override public Offset delta() { return f.offset("delta"); }
      @Override public int pointer() { return f.integer("pointer"); }
      @Override public int buttons() { return f.integer("buttons"); }
      @Override public boolean down() { return f.bool("down"); }
      @Override public double pressure() { return f.number("pressure"); }
      @Override public double distance() { return f.number("distance"); }
      @Override public double size() { return f.number("size"); }
    };
  }

  public static PointerExitEvent pointerExitEvent(Object payload) {
    EwtWebPointerFields f = new EwtWebPointerFields(payload);
    return new PointerExitEvent() {
      @Override public Offset position() { return f.offset("position"); }
      @Override public Offset delta() { return f.offset("delta"); }
      @Override public int pointer() { return f.integer("pointer"); }
      @Override public int buttons() { return f.integer("buttons"); }
      @Override public boolean down() { return f.bool("down"); }
      @Override public double pressure() { return f.number("pressure"); }
      @Override public double distance() { return f.number("distance"); }
      @Override public double size() { return f.number("size"); }
    };
  }

  public static PointerHoverEvent pointerHoverEvent(Object payload) {
    EwtWebPointerFields f = new EwtWebPointerFields(payload);
    return new PointerHoverEvent() {
      @Override public Offset position() { return f.offset("position"); }
      @Override public Offset delta() { return f.offset("delta"); }
      @Override public int pointer() { return f.integer("pointer"); }
      @Override public int buttons() { return f.integer("buttons"); }
      @Override public boolean down() { return f.bool("down"); }
      @Override public double pressure() { return f.number("pressure"); }
      @Override public double distance() { return f.number("distance"); }
      @Override public double size() { return f.number("size"); }
    };
  }

  public static PointerUpEvent pointerUpEvent(Object payload) {
    EwtWebPointerFields f = new EwtWebPointerFields(payload);
    return new PointerUpEvent() {
      @Override public Offset position() { return f.offset("position"); }
      @Override public Offset delta() { return f.offset("delta"); }
      @Override public int pointer() { return f.integer("pointer"); }
      @Override public int buttons() { return f.integer("buttons"); }
      @Override public boolean down() { return f.bool("down"); }
      @Override public double pressure() { return f.number("pressure"); }
      @Override public double distance() { return f.number("distance"); }
      @Override public double size() { return f.number("size"); }
    };
  }
}
