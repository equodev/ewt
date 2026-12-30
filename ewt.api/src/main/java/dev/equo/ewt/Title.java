package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class Title extends StatefulWidget implements TitleI {
  protected Title() {}
  Title(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget Title");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static Title titleTitle(Optional<String> title, ColorI color, WidgetI child) {
    int id = factories().titleTitle(title,
      color.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget Title");
    return new Title(id);
  }
  public static TitleTitleBuilder createTitle() {
    return TitleTitleBuilder.titleTitle();
  }
  public String title() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("titleTitle not supported on web");
    return factories().Title_readBack_title(nativeStruct);
  }
  public Color color() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) {
      SerializingWidgetConstructors __s = (SerializingWidgetConstructors) factories();
      int __nid = __s.recordAccessor("titleColor", this);
      return new Color(__nid);
    }
    return factories().Title_readBack_color(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("titleChild not supported on web");
    return factories().Title_readBack_child(nativeStruct);
  }
  @Override
  public Title build() {
    return this;
  }
}
