package dev.equo.ewt;
import java.util.*;
public abstract class Action<T extends Intent> extends NativeObj.Base implements ActionI {
  protected Action() {}
  Action(int id) {
    this.id = id;
  }
  @Override
  public Action build() {
    return this;
  }
}
