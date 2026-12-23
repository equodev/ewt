package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
import static dev.equo.ewt.NativeObj.Base.intToBool;
public class EwtValue extends NativeObj.Base implements EwtValueI {
  protected EwtValue() {}
  EwtValue(int id) {
    this.id = id;
  }
  public static EwtValue byId(int id) { return new EwtValue(id); }
  static { NativeObj.register("EwtValue", EwtValue::byId); }
  @Builder.Factory
  static EwtValue ewtValueEwtValue(@Builder.Parameter String text) {
    var id = factories().ewtValueEwtValue(text);
    if (id <= 0) throw new RuntimeException("Failed to created widget EwtValue");
    return new EwtValue(id);
  }
  public static EwtValueEwtValueBuilder ewtValue(String text) {
    return EwtValueEwtValueBuilder.ewtValueEwtValue(text);
  }
  public String text() {
    var id = factories().ewtValueText(this);
    return id;
  }
  @Override
  public EwtValue build() {
    return this;
  }
}
