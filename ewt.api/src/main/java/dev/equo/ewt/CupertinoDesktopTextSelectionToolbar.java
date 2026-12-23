package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoDesktopTextSelectionToolbar extends StatelessWidget implements CupertinoDesktopTextSelectionToolbarI {
  protected CupertinoDesktopTextSelectionToolbar() {}
  CupertinoDesktopTextSelectionToolbar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoDesktopTextSelectionToolbar cupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbar(@Builder.Parameter OffsetI anchor, @Builder.Parameter List<WidgetI> children) {
    int id = factories().cupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbar(anchor.build(),
      children.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()));
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoDesktopTextSelectionToolbar");
    return new CupertinoDesktopTextSelectionToolbar(id);
  }
  public static CupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbarBuilder cupertinoDesktopTextSelectionToolbar(OffsetI anchor, List<WidgetI> children) {
    return CupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbarBuilder.cupertinoDesktopTextSelectionToolbarCupertinoDesktopTextSelectionToolbar(anchor, children);
  }
  public Offset anchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoDesktopTextSelectionToolbarAnchor", this);
      return new Offset(__nid);
    }
    return factories().CupertinoDesktopTextSelectionToolbar_readBack_anchor(nativeStruct);
  }
  @Override
  public CupertinoDesktopTextSelectionToolbar build() {
    return this;
  }
}
