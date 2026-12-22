package dev.equo.ewt;
import java.util.*;
public interface SliverGridDelegate extends NativeObj, SliverGridDelegateI {
  @Override
  default SliverGridDelegate build() {
    return this;
  }
}
