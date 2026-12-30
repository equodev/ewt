package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class SensitiveContent extends StatefulWidget implements SensitiveContentI {
  protected SensitiveContent() {}
  SensitiveContent(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget SensitiveContent");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static SensitiveContent sensitiveContentSensitiveContent(@Builder.Parameter ContentSensitivity sensitivity, @Builder.Parameter WidgetI child) {
    int id = factories().sensitiveContentSensitiveContent(sensitivity,
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget SensitiveContent");
    return new SensitiveContent(id);
  }
  public static SensitiveContentSensitiveContentBuilder sensitiveContent(ContentSensitivity sensitivity, WidgetI child) {
    return SensitiveContentSensitiveContentBuilder.sensitiveContentSensitiveContent(sensitivity, child);
  }
  public ContentSensitivity sensitivity() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sensitiveContentSensitivity not supported on web");
    return factories().SensitiveContent_readBack_sensitivity(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("sensitiveContentChild not supported on web");
    return factories().SensitiveContent_readBack_child(nativeStruct);
  }
  @Override
  public SensitiveContent build() {
    return this;
  }
}
