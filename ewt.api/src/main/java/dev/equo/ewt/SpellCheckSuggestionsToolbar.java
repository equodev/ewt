package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SpellCheckSuggestionsToolbar extends StatelessWidget implements SpellCheckSuggestionsToolbarI {
  protected SpellCheckSuggestionsToolbar() {}
  SpellCheckSuggestionsToolbar(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SpellCheckSuggestionsToolbar");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SpellCheckSuggestionsToolbar spellCheckSuggestionsToolbarSpellCheckSuggestionsToolbar(@Builder.Parameter OffsetI anchor, @Builder.Parameter List<ContextMenuButtonItemI> buttonItems) {
    int id = factories().spellCheckSuggestionsToolbarSpellCheckSuggestionsToolbar(anchor.build(),
      buttonItems.stream().map(ContextMenuButtonItemI::build).collect(java.util.stream.Collectors.toList()));
    if (id <= 0) throw new RuntimeException("Failed to created widget SpellCheckSuggestionsToolbar");
    return new SpellCheckSuggestionsToolbar(id);
  }
  public static SpellCheckSuggestionsToolbarSpellCheckSuggestionsToolbarBuilder spellCheckSuggestionsToolbar(OffsetI anchor, List<ContextMenuButtonItemI> buttonItems) {
    return SpellCheckSuggestionsToolbarSpellCheckSuggestionsToolbarBuilder.spellCheckSuggestionsToolbarSpellCheckSuggestionsToolbar(anchor, buttonItems);
  }
  public static Offset getToolbarAnchor(TextSelectionToolbarAnchorsI anchors) {
    var id = factories().spellCheckSuggestionsToolbarGetToolbarAnchor(anchors.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget Offset");
    return new Offset(id);
  }
  public Offset anchor() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("spellCheckSuggestionsToolbarAnchor", this);
      return new Offset(__nid);
    }
    return factories().SpellCheckSuggestionsToolbar_readBack_anchor(nativeStruct);
  }
  @Override
  public SpellCheckSuggestionsToolbar build() {
    return this;
  }
}
