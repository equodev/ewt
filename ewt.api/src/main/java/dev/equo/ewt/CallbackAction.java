package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CallbackAction<T extends Intent> extends Action<T> implements CallbackActionI {
  protected CallbackAction() {}
  CallbackAction(int id) {
    this.id = id;
  }
  public static CallbackAction byId(int id) { return new CallbackAction(id); }
  static { NativeObj.register("CallbackAction", CallbackAction::byId); }
  @Builder.Factory
  static <T extends Intent> CallbackAction<T> callbackActionCallbackAction(@Builder.Parameter Function<NativeObj, NativeObj> onInvoke) {
    var id = factories().callbackActionCallbackAction(onInvoke);
    if (id <= 0) throw new RuntimeException("Failed to created widget CallbackAction<T>");
    return new CallbackAction(id);
  }
  public static <T extends Intent> CallbackActionCallbackActionBuilder<T> callbackAction(Function<NativeObj, NativeObj> onInvoke) {
    return CallbackActionCallbackActionBuilder.callbackActionCallbackAction(onInvoke);
  }
  @Override
  public CallbackAction build() {
    return this;
  }
}
