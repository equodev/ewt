package dev.equo.ewt;

import java.util.List;
import java.util.Map;

/**
 * Pointer events for web-mode callbacks, rebuilt from the fields the browser sends
 * ({@code ewtPointerEventFields} in widgets_web). There is no native struct on web, so each event
 * overrides the {@link PointerEvent} getters to return those fields.
 */
public final class EwtWebPointerEvents {
  private EwtWebPointerEvents() {}

  public static PointerEnterEvent pointerEnterEvent(Object payload) {
    Fields f = new Fields(payload);
    return new PointerEnterEvent() {
      @Override public Offset position() { return f.position; }
      @Override public Offset delta() { return f.delta; }
      @Override public int pointer() { return f.pointer; }
      @Override public int buttons() { return f.buttons; }
      @Override public boolean down() { return f.down; }
      @Override public double pressure() { return f.pressure; }
      @Override public double distance() { return f.distance; }
      @Override public double size() { return f.size; }
    };
  }

  public static PointerExitEvent pointerExitEvent(Object payload) {
    Fields f = new Fields(payload);
    return new PointerExitEvent() {
      @Override public Offset position() { return f.position; }
      @Override public Offset delta() { return f.delta; }
      @Override public int pointer() { return f.pointer; }
      @Override public int buttons() { return f.buttons; }
      @Override public boolean down() { return f.down; }
      @Override public double pressure() { return f.pressure; }
      @Override public double distance() { return f.distance; }
      @Override public double size() { return f.size; }
    };
  }

  public static PointerHoverEvent pointerHoverEvent(Object payload) {
    Fields f = new Fields(payload);
    return new PointerHoverEvent() {
      @Override public Offset position() { return f.position; }
      @Override public Offset delta() { return f.delta; }
      @Override public int pointer() { return f.pointer; }
      @Override public int buttons() { return f.buttons; }
      @Override public boolean down() { return f.down; }
      @Override public double pressure() { return f.pressure; }
      @Override public double distance() { return f.distance; }
      @Override public double size() { return f.size; }
    };
  }

  public static PointerDownEvent pointerDownEvent(Object payload) {
    Fields f = new Fields(payload);
    return new PointerDownEvent() {
      @Override public Offset position() { return f.position; }
      @Override public Offset delta() { return f.delta; }
      @Override public int pointer() { return f.pointer; }
      @Override public int buttons() { return f.buttons; }
      @Override public boolean down() { return f.down; }
      @Override public double pressure() { return f.pressure; }
      @Override public double distance() { return f.distance; }
      @Override public double size() { return f.size; }
    };
  }

  public static PointerUpEvent pointerUpEvent(Object payload) {
    Fields f = new Fields(payload);
    return new PointerUpEvent() {
      @Override public Offset position() { return f.position; }
      @Override public Offset delta() { return f.delta; }
      @Override public int pointer() { return f.pointer; }
      @Override public int buttons() { return f.buttons; }
      @Override public boolean down() { return f.down; }
      @Override public double pressure() { return f.pressure; }
      @Override public double distance() { return f.distance; }
      @Override public double size() { return f.size; }
    };
  }

  private static final class Fields {
    final Offset position;
    final Offset delta;
    final int pointer;
    final int buttons;
    final boolean down;
    final double pressure;
    final double distance;
    final double size;

    Fields(Object payload) {
      Map<?, ?> m = payload instanceof Map<?, ?> ? (Map<?, ?>) payload : Map.of();
      double[] pos = pair(m.get("position"));
      double[] dlt = pair(m.get("delta"));
      Offset[] offsets = valueOffsets(pos[0], pos[1], dlt[0], dlt[1]);
      position = offsets[0];
      delta = offsets[1];
      pointer = (int) number(m.get("pointer"), 0);
      buttons = (int) number(m.get("buttons"), 0);
      down = Boolean.TRUE.equals(m.get("down"));
      pressure = number(m.get("pressure"), 0);
      distance = number(m.get("distance"), 0);
      size = number(m.get("size"), 0);
    }

    private static double number(Object v, double fallback) {
      return v instanceof Number ? ((Number) v).doubleValue() : fallback;
    }

    private static double[] pair(Object v) {
      if (v instanceof List<?> && ((List<?>) v).size() == 2) {
        List<?> l = (List<?>) v;
        return new double[] {number(l.get(0), 0), number(l.get(1), 0)};
      }
      return new double[] {0, 0};
    }
  }

  /**
   * Offsets minted by their own serializer, so one kept and passed to a later build serializes as
   * {@code Offset(dx, dy)} (see {@link SerializingWidgetConstructors#node}). Thread-local: the
   * JVM-wide {@code NativeObj.Base.factories} that other sessions read is never written.
   */
  private static Offset[] valueOffsets(double... xy) {
    SerializingWidgetConstructors ser = new SerializingWidgetConstructors();
    WidgetConstructors prev = NativeObj.Base.mintingOverride.get();
    NativeObj.Base.mintingOverride.set(ser);
    try {
      Offset[] out = new Offset[xy.length / 2];
      for (int i = 0; i < out.length; i++) out[i] = new ValueOffset(ser, xy[2 * i], xy[2 * i + 1]);
      return out;
    } finally {
      if (prev == null) NativeObj.Base.mintingOverride.remove();
      else NativeObj.Base.mintingOverride.set(prev);
    }
  }

  private static final class ValueOffset extends Offset {
    private final double dx;
    private final double dy;

    ValueOffset(SerializingWidgetConstructors ser, double dx, double dy) {
      this.dx = dx;
      this.dy = dy;
      this.id = ser.offsetOffset(dx, dy);
    }

    @Override public double dx() { return dx; }
    @Override public double dy() { return dy; }
  }
}
