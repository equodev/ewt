package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TextSelectionToolbar extends StatelessWidget implements TextSelectionToolbarI {
  protected TextSelectionToolbar() {}
  TextSelectionToolbar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionToolbar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static TextSelectionToolbar textSelectionToolbarTextSelectionToolbar(@Builder.Parameter OffsetI anchorAbove, @Builder.Parameter OffsetI anchorBelow, Optional<BiFunction<BuildContext, Widget, Widget>> toolbarBuilder, List<WidgetI> children) {
    int id = factories().textSelectionToolbarTextSelectionToolbar(anchorAbove.build(),
      anchorBelow.build(),
      toolbarBuilder,
      children.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList()));
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionToolbar");
    return new TextSelectionToolbar(id);
  }
  public static TextSelectionToolbarTextSelectionToolbarBuilder textSelectionToolbar(OffsetI anchorAbove, OffsetI anchorBelow) {
    return TextSelectionToolbarTextSelectionToolbarBuilder.textSelectionToolbarTextSelectionToolbar(anchorAbove, anchorBelow);
  }
  public Offset anchorAbove() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("textSelectionToolbarAnchorAbove", this);
      return new Offset(__nid);
    }
    return factories().TextSelectionToolbar_readBack_anchorAbove(nativeStruct);
  }
  public Offset anchorBelow() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("textSelectionToolbarAnchorBelow", this);
      return new Offset(__nid);
    }
    return factories().TextSelectionToolbar_readBack_anchorBelow(nativeStruct);
  }
  public static double kHandleSize() {
    return 22.0;
  }
  public static double kToolbarContentDistanceBelow() {
    return kHandleSize() - 2.0;
  }
  @Override
  public TextSelectionToolbar build() {
    return this;
  }
}
