package dev.equo.ewt;
import java.util.*;
public abstract class SingleChildLayoutDelegate extends NativeObj.Base implements SingleChildLayoutDelegateI {
  protected SingleChildLayoutDelegate() {}
  SingleChildLayoutDelegate(int id) {
    this.id = id;
  }
  @Override
  public SingleChildLayoutDelegate build() {
    return this;
  }
}
