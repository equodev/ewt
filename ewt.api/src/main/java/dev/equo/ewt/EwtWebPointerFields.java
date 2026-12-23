package dev.equo.ewt;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The fields of one browser pointer event ({@code ewtPointerEventFields} in widgets_web), read by
 * the events {@link EwtWebPointerEvents} builds. A missing or mistyped field reads as zero.
 */
final class EwtWebPointerFields {
  private final Map<?, ?> fields;
  private final Map<String, Offset> offsets = new HashMap<>();

  EwtWebPointerFields(Object payload) {
    fields = payload instanceof Map<?, ?> ? (Map<?, ?>) payload : Map.of();
  }

  synchronized Offset offset(String name) {
    return offsets.computeIfAbsent(name, n -> {
      Object v = fields.get(n);
      List<?> xy = v instanceof List<?> && ((List<?>) v).size() == 2 ? (List<?>) v : List.of(0, 0);
      return valueOffset(number(xy.get(0)), number(xy.get(1)));
    });
  }

  int integer(String name) {
    return (int) number(fields.get(name));
  }

  double number(String name) {
    return number(fields.get(name));
  }

  boolean bool(String name) {
    return Boolean.TRUE.equals(fields.get(name));
  }

  private static double number(Object v) {
    return v instanceof Number ? ((Number) v).doubleValue() : 0;
  }

  /**
   * An Offset minted by its own serializer, so one kept and passed to a later build serializes as
   * {@code Offset(dx, dy)} (see {@link SerializingWidgetConstructors#node}). Thread-local: the
   * JVM-wide {@code NativeObj.Base.factories} that other sessions read is never written.
   */
  private static Offset valueOffset(double dx, double dy) {
    SerializingWidgetConstructors ser = new SerializingWidgetConstructors();
    WidgetConstructors prev = NativeObj.Base.mintingOverride.get();
    NativeObj.Base.mintingOverride.set(ser);
    try {
      return new ValueOffset(ser, dx, dy);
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
