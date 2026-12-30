package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class ActionListener extends StatefulWidget implements ActionListenerI {
  protected ActionListener() {}
  ActionListener(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget ActionListener");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static ActionListener actionListenerActionListener(@Builder.Parameter Consumer<Action> listener, @Builder.Parameter ActionI action, @Builder.Parameter WidgetI child) {
    int id = factories().actionListenerActionListener(listener,
      action.build(),
      child.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget ActionListener");
    return new ActionListener(id);
  }
  public static ActionListenerActionListenerBuilder actionListener(Consumer<Action> listener, ActionI action, WidgetI child) {
    return ActionListenerActionListenerBuilder.actionListenerActionListener(listener, action, child);
  }
  public Action action() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("actionListenerAction not supported on web");
    return factories().ActionListener_readBack_action(nativeStruct);
  }
  public Widget child() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("actionListenerChild not supported on web");
    return factories().ActionListener_readBack_child(nativeStruct);
  }
  @Override
  public ActionListener build() {
    return this;
  }
}
