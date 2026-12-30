package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TapDragDownDetails extends NativeObj.Base implements TapDragDownDetailsI {
  protected TapDragDownDetails() {}
  TapDragDownDetails(int id) {
    this.id = id;
  }
  public static TapDragDownDetails byId(int id) { return new TapDragDownDetails(id); }
  static { NativeObj.register("TapDragDownDetails", TapDragDownDetails::byId); }
  @Builder.Factory
  static TapDragDownDetails tapDragDownDetailsTapDragDownDetails(@Builder.Parameter OffsetI globalPosition, @Builder.Parameter OffsetI localPosition, Optional<PointerDeviceKind> kind, int consecutiveTapCount) {
    var id = factories().tapDragDownDetailsTapDragDownDetails(globalPosition.build(),
      localPosition.build(),
      kind,
      consecutiveTapCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget TapDragDownDetails");
    return new TapDragDownDetails(id);
  }
  public static TapDragDownDetailsTapDragDownDetailsBuilder tapDragDownDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragDownDetailsTapDragDownDetailsBuilder.tapDragDownDetailsTapDragDownDetails(globalPosition, localPosition);
  }
  @Override
  public TapDragDownDetails build() {
    return this;
  }
}
