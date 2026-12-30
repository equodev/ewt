package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TapDragUpdateDetails extends NativeObj.Base implements TapDragUpdateDetailsI {
  protected TapDragUpdateDetails() {}
  TapDragUpdateDetails(int id) {
    this.id = id;
  }
  public static TapDragUpdateDetails byId(int id) { return new TapDragUpdateDetails(id); }
  static { NativeObj.register("TapDragUpdateDetails", TapDragUpdateDetails::byId); }
  @Builder.Factory
  static TapDragUpdateDetails tapDragUpdateDetailsTapDragUpdateDetails(@Builder.Parameter OffsetI globalPosition, @Builder.Parameter OffsetI localPosition, Optional<DurationI> sourceTimeStamp, Optional<OffsetI> delta, OptionalDouble primaryDelta, Optional<PointerDeviceKind> kind, OffsetI offsetFromOrigin, OffsetI localOffsetFromOrigin, int consecutiveTapCount) {
    var id = factories().tapDragUpdateDetailsTapDragUpdateDetails(globalPosition.build(),
      localPosition.build(),
      sourceTimeStamp.map(DurationI::build),
      delta.map(OffsetI::build),
      primaryDelta,
      kind,
      offsetFromOrigin.build(),
      localOffsetFromOrigin.build(),
      consecutiveTapCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget TapDragUpdateDetails");
    return new TapDragUpdateDetails(id);
  }
  public static TapDragUpdateDetailsTapDragUpdateDetailsBuilder tapDragUpdateDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragUpdateDetailsTapDragUpdateDetailsBuilder.tapDragUpdateDetailsTapDragUpdateDetails(globalPosition, localPosition);
  }
  @Override
  public TapDragUpdateDetails build() {
    return this;
  }
}
