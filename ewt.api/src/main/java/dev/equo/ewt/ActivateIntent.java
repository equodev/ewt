package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ActivateIntent extends Intent implements ActivateIntentI {
  protected ActivateIntent() {}
  ActivateIntent(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ActivateIntent");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ActivateIntent activateIntentActivateIntent() {
    int id = factories().activateIntentActivateIntent();
    if (id <= 0) throw new RuntimeException("Failed to created widget ActivateIntent");
    return new ActivateIntent(id);
  }
  public static ActivateIntentActivateIntentBuilder activateIntent() {
    return ActivateIntentActivateIntentBuilder.activateIntentActivateIntent();
  }
  @Override
  public ActivateIntent build() {
    return this;
  }
}
