package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class CupertinoTextSelectionToolbar extends StatelessWidget implements CupertinoTextSelectionToolbarI {
  protected CupertinoTextSelectionToolbar() {}
  CupertinoTextSelectionToolbar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoTextSelectionToolbar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static CupertinoTextSelectionToolbar cupertinoTextSelectionToolbarCupertinoTextSelectionToolbar(@Builder.Parameter OffsetI anchorAbove, @Builder.Parameter OffsetI anchorBelow, @Builder.Parameter List<WidgetI> children, Optional<QuadFunction<BuildContext, Offset, Offset, Widget, Widget>> toolbarBuilder) {
    int id = factories().cupertinoTextSelectionToolbarCupertinoTextSelectionToolbar(anchorAbove.build(),
      anchorBelow.build(),
      children.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()),
      toolbarBuilder);
    if (id <= 0) throw new RuntimeException("Failed to created widget CupertinoTextSelectionToolbar");
    return new CupertinoTextSelectionToolbar(id);
  }
  public static CupertinoTextSelectionToolbarCupertinoTextSelectionToolbarBuilder cupertinoTextSelectionToolbar(OffsetI anchorAbove, OffsetI anchorBelow, List<WidgetI> children) {
    return CupertinoTextSelectionToolbarCupertinoTextSelectionToolbarBuilder.cupertinoTextSelectionToolbarCupertinoTextSelectionToolbar(anchorAbove, anchorBelow, children);
  }
  public Offset anchorAbove() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoTextSelectionToolbarAnchorAbove", this);
      return new Offset(__nid);
    }
    return factories().CupertinoTextSelectionToolbar_readBack_anchorAbove(nativeStruct);
  }
  public Offset anchorBelow() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("cupertinoTextSelectionToolbarAnchorBelow", this);
      return new Offset(__nid);
    }
    return factories().CupertinoTextSelectionToolbar_readBack_anchorBelow(nativeStruct);
  }
  public static double kToolbarScreenPadding() {
    return 8.0;
  }
  @Override
  public CupertinoTextSelectionToolbar build() {
    return this;
  }
}
