package dev.equo.ewt;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * An object the application subclasses, found again by its id. Ids are only meaningful to the factory
 * that minted them: a serializer keeps its own objects, since every serializer numbers from 1, and
 * {@link #ids} holds those of the native factory, whose ids are the process's.
 */
interface SubclassedInJava extends NativeObj {
  Map<Integer, SubclassedInJava> ids = new ConcurrentHashMap<>();

  @SuppressWarnings("unchecked")
  static <T extends NativeObj> T getSubNatObj(int widget) {
    return (T) idsOf(NativeObj.Base.factories()).get(widget);
  }

  static void addSubNatObj(SubclassedInJava w) {
    idsOf(((NativeObj.Base) w).mintedBy).put(w.getId(), w);
  }

  private static Map<Integer, SubclassedInJava> idsOf(WidgetConstructors factories) {
    return factories instanceof SerializingWidgetConstructors
        ? ((SerializingWidgetConstructors) factories).subclassed : ids;
  }
}
