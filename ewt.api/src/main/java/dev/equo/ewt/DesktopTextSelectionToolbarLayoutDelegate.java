package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class DesktopTextSelectionToolbarLayoutDelegate extends SingleChildLayoutDelegate implements DesktopTextSelectionToolbarLayoutDelegateI {
  protected DesktopTextSelectionToolbarLayoutDelegate() {}
  DesktopTextSelectionToolbarLayoutDelegate(int id) {
    this.id = id;
  }
  public static DesktopTextSelectionToolbarLayoutDelegate byId(int id) { return new DesktopTextSelectionToolbarLayoutDelegate(id); }
  static { NativeObj.register("DesktopTextSelectionToolbarLayoutDelegate", DesktopTextSelectionToolbarLayoutDelegate::byId); }
  @Builder.Factory
  static DesktopTextSelectionToolbarLayoutDelegate desktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegate(@Builder.Parameter OffsetI anchor) {
    var id = factories().desktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegate(anchor.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget DesktopTextSelectionToolbarLayoutDelegate");
    return new DesktopTextSelectionToolbarLayoutDelegate(id);
  }
  public static DesktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegateBuilder desktopTextSelectionToolbarLayoutDelegate(OffsetI anchor) {
    return DesktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegateBuilder.desktopTextSelectionToolbarLayoutDelegateDesktopTextSelectionToolbarLayoutDelegate(anchor);
  }
  @Override
  public DesktopTextSelectionToolbarLayoutDelegate build() {
    return this;
  }
}
