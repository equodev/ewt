package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TapDragStartDetails extends NativeObj.Base implements TapDragStartDetailsI {
  protected TapDragStartDetails() {}
  TapDragStartDetails(int id) {
    this.id = id;
  }
  public static TapDragStartDetails byId(int id) { return new TapDragStartDetails(id); }
  static { NativeObj.register("TapDragStartDetails", TapDragStartDetails::byId); }
  @Builder.Factory
  static TapDragStartDetails tapDragStartDetailsTapDragStartDetails(@Builder.Parameter OffsetI globalPosition, @Builder.Parameter OffsetI localPosition, Optional<DurationI> sourceTimeStamp, Optional<PointerDeviceKind> kind, int consecutiveTapCount) {
    var id = factories().tapDragStartDetailsTapDragStartDetails(globalPosition.build(),
      localPosition.build(),
      sourceTimeStamp.map(DurationI::build),
      kind,
      consecutiveTapCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget TapDragStartDetails");
    return new TapDragStartDetails(id);
  }
  public static TapDragStartDetailsTapDragStartDetailsBuilder tapDragStartDetails(OffsetI globalPosition, OffsetI localPosition) {
    return TapDragStartDetailsTapDragStartDetailsBuilder.tapDragStartDetailsTapDragStartDetails(globalPosition, localPosition);
  }
  @Override
  public TapDragStartDetails build() {
    return this;
  }
}
