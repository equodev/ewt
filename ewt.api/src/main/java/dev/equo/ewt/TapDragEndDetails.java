package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TapDragEndDetails extends NativeObj.Base implements TapDragEndDetailsI {
  protected TapDragEndDetails() {}
  TapDragEndDetails(int id) {
    this.id = id;
  }
  public static TapDragEndDetails byId(int id) { return new TapDragEndDetails(id); }
  static { NativeObj.register("TapDragEndDetails", TapDragEndDetails::byId); }
  @Builder.Factory
  static TapDragEndDetails tapDragEndDetailsTapDragEndDetails(Optional<OffsetI> globalPosition, Optional<OffsetI> localPosition, Optional<VelocityI> velocity, OptionalDouble primaryVelocity, int consecutiveTapCount) {
    var id = factories().tapDragEndDetailsTapDragEndDetails(globalPosition.map(OffsetI::build),
      localPosition.map(OffsetI::build),
      velocity.map(VelocityI::build),
      primaryVelocity,
      consecutiveTapCount);
    if (id <= 0) throw new RuntimeException("Failed to created widget TapDragEndDetails");
    return new TapDragEndDetails(id);
  }
  public static TapDragEndDetailsTapDragEndDetailsBuilder tapDragEndDetails() {
    return TapDragEndDetailsTapDragEndDetailsBuilder.tapDragEndDetailsTapDragEndDetails();
  }
  @Override
  public TapDragEndDetails build() {
    return this;
  }
}
