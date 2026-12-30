package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class TextSelectionToolbarAnchors extends NativeObj.Base implements TextSelectionToolbarAnchorsI {
  protected TextSelectionToolbarAnchors() {}
  TextSelectionToolbarAnchors(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionToolbarAnchors");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static TextSelectionToolbarAnchors textSelectionToolbarAnchorsTextSelectionToolbarAnchors(@Builder.Parameter OffsetI primaryAnchor, Optional<OffsetI> secondaryAnchor) {
    int id = factories().textSelectionToolbarAnchorsTextSelectionToolbarAnchors(primaryAnchor.build(),
      secondaryAnchor.map(OffsetI::build));
    if (id <= 0) throw new RuntimeException("Failed to created widget TextSelectionToolbarAnchors");
    return new TextSelectionToolbarAnchors(id);
  }
  public static TextSelectionToolbarAnchorsTextSelectionToolbarAnchorsBuilder textSelectionToolbarAnchors(OffsetI primaryAnchor) {
    return TextSelectionToolbarAnchorsTextSelectionToolbarAnchorsBuilder.textSelectionToolbarAnchorsTextSelectionToolbarAnchors(primaryAnchor);
  }
  public Offset primaryAnchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("textSelectionToolbarAnchorsPrimaryAnchor", this);
      return new Offset(__nid);
    }
    return factories().TextSelectionToolbarAnchors_readBack_primaryAnchor(nativeStruct);
  }
  public Offset secondaryAnchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("textSelectionToolbarAnchorsSecondaryAnchor", this);
      return new Offset(__nid);
    }
    return factories().TextSelectionToolbarAnchors_readBack_secondaryAnchor(nativeStruct);
  }
  @Override
  public TextSelectionToolbarAnchors build() {
    return this;
  }
}
