package dev.equo.ewt;
import java.util.*;
public abstract class Intent extends NativeObj.Base implements IntentI {
  protected Intent() {}
  Intent(int id) {
    this.id = id;
  }
  @Override
  public Intent build() {
    return this;
  }
}
