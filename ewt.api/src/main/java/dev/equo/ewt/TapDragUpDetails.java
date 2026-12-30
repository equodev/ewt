package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TapDragUpDetails extends NativeObj.Base implements TapDragUpDetailsI {
  protected TapDragUpDetails() {}
  TapDragUpDetails(int id) {
    this.id = id;
  }
  public static TapDragUpDetails byId(int id) { return new TapDragUpDetails(id); }
  static { NativeObj.register("TapDragUpDetails", TapDragUpDetails::byId); }
  @Builder.Factory
  static TapDragUpDetails tapDragUpDetailsTapDragUpDetails(@Builder.Parameter OffsetI globalPosition, @Builder.Parameter OffsetI localPosition, @Builder.Parameter PointerDeviceKind kind, @Builder.Parameter int consecutiveTapCount) {
    var id = factories().tapDragUpDetailsTapDragUpDetails(globalPosition.build(),
      localPosition.build(),
      kind,
      consecutiveTapCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget TapDragUpDetails");
    return new TapDragUpDetails(id);
  }
  public static TapDragUpDetailsTapDragUpDetailsBuilder tapDragUpDetails(OffsetI globalPosition, OffsetI localPosition, PointerDeviceKind kind, int consecutiveTapCount) {
    return TapDragUpDetailsTapDragUpDetailsBuilder.tapDragUpDetailsTapDragUpDetails(globalPosition, localPosition, kind, consecutiveTapCount);
  }
  @Override
  public TapDragUpDetails build() {
    return this;
  }
}
