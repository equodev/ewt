package dev.equo.ewt;
import java.util.*;
public interface FocusOrder extends NativeObj, FocusOrderI {
  @Override
  default FocusOrder build() {
    return this;
  }
}
