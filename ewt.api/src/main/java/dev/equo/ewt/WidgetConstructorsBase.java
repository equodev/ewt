package dev.equo.ewt;
import dev.equo.ewt.ffm.*;

import java.util.*;
import java.util.function.Consumer;
import java.lang.foreign.*;

class WidgetConstructorsBase implements AutoCloseable {
  static FfmWidgetConstructors instance = new FfmWidgetConstructors();
  MemorySegment factories;
  Arena arena = Arena.ofShared();

  public void set(MemorySegment factories) {
    this.factories = factories;
  }

  // java-11 split: FFM read-back support. A freshly built widget's native struct is stashed here by
  // retain(...) at construction and pulled by the widget ctor via takeLastStruct(), so the widget owns
  // its own struct (as an Object) and is GC'd with it — no central id->struct map that would leak.
  private final ThreadLocal<MemorySegment> lastStruct = new ThreadLocal<>();

  /** Stash the just-built struct for the constructing widget to adopt, and return its foreign-free int id. */
  int retain(MemorySegment st, java.util.function.ToIntFunction<MemorySegment> idOf) {
    lastStruct.set(st);
    return idOf.applyAsInt(st);
  }

  /** Hand the last-built struct to the constructing widget, clearing it so nothing else adopts it. */
  public Object takeLastStruct() {
    MemorySegment s = lastStruct.get();
    lastStruct.remove();
    return s;
  }

  /// Reads an `int*` carrying a nullable bool, as the Dart `boolOrNul()` does.
  static Boolean memToBool(MemorySegment ptr) {
    if (ptr == null || MemorySegment.NULL.equals(ptr)) {
      return null;
    }
    // intToBool lives on NativeObj.Base (foreign-free) so bool-returning builders can call it
    // without importing this FFM class; reuse it here.
    return NativeObj.Base.intToBool(ptr.reinterpret(StarterBridge.C_INT.byteSize()).get(StarterBridge.C_INT, 0));
  }

  /// Reads an `int*` carrying a nullable enum ordinal. Null pointer -> null enum.
  /// Used on the callback upcall path for `EnumType?` arguments (e.g.
  /// `RefreshIndicator.onStatusChange: (RefreshIndicatorStatus?) -> void`).
  static <E extends Enum<E>> E memToEnum(MemorySegment ptr, E[] values) {
    if (ptr == null || MemorySegment.NULL.equals(ptr)) {
      return null;
    }
    int i = ptr.reinterpret(StarterBridge.C_INT.byteSize()).get(StarterBridge.C_INT, 0);
    return values[i];
  }

  /// Wraps a native `void ()` function pointer as a Runnable. Used on the
  /// callback upcall path when a callback arg is itself a callback — e.g.
  /// `StateSetter = void Function(VoidCallback)` in `StatefulBuilder.builder`,
  /// where Dart hands us a pointer to a Dart `void ()` closure and Java code
  /// wants to invoke it as a `Runnable`.
  static Runnable memToVoidCallback(MemorySegment fn) {
    if (fn == null || MemorySegment.NULL.equals(fn)) return () -> {};
    return () -> {
      try {
        java.lang.foreign.Linker.nativeLinker()
            .downcallHandle(fn, java.lang.foreign.FunctionDescriptor.ofVoid())
            .invoke();
      } catch (Throwable t) {
        throw new RuntimeException(t);
      }
    };
  }

  /// Wraps a native `void (VoidCallback)` function pointer (StateSetter shape)
  /// as `Consumer<Runnable>`. Each invocation upcall-allocates the caller's
  /// Runnable and hands the pointer to the C function. Used in
  /// `StatefulBuilder.builder`.
  Consumer<Runnable> memToStateSetter(MemorySegment ptr) {
    if (ptr == null || MemorySegment.NULL.equals(ptr)) return r -> {};
    return r -> {
      MemorySegment stub = VoidCallbackFFI.allocate(r::run, arena);
      try {
        java.lang.foreign.Linker.nativeLinker()
            .downcallHandle(ptr, java.lang.foreign.FunctionDescriptor.ofVoid(
                java.lang.foreign.ValueLayout.ADDRESS))
            .invoke(stub);
      } catch (Throwable t) {
        throw new RuntimeException(t);
      }
    };
  }

  /// Reads an {@link ArrayC} struct (size + int* of widget ids) back into a
  /// {@code List<Widget>}. Used on the callback upcall path when Flutter hands us
  /// a list of widgets (e.g. {@code AnimatedSwitcher.layoutBuilder}).
  static List<Widget> memToWidgetList(MemorySegment ptr) {
    if (ptr == null || MemorySegment.NULL.equals(ptr)) return List.of();
    MemorySegment struct = ptr.byteSize() == 0
        ? ptr.reinterpret(ArrayC.layout().byteSize())
        : ptr;
    int size = ArrayC.size(struct);
    MemorySegment list = ArrayC.list(struct);
    if (size == 0 || MemorySegment.NULL.equals(list)) return List.of();
    MemorySegment ids = list.reinterpret((long) size * StarterBridge.C_INT.byteSize());
    List<Widget> out = new ArrayList<>(size);
    for (int i = 0; i < size; i++) {
      int id = ids.getAtIndex(StarterBridge.C_INT, i);
      out.add(new Widget(id) {});
    }
    return out;
  }

  /// Reads a `char*` as a Java String; a NULL pointer (a null Dart `String?`) reads as null.
  static String memToStr(MemorySegment ptr) {
    if (ptr == null || MemorySegment.NULL.equals(ptr)) {
      return null;
    }
    return ptr.getString(0);
  }

  static List<String> memToStrList(MemorySegment ptr) {
    List<String> list = new ArrayList<>();
    for (int i = 0; ; i++) {
      MemorySegment atIndex = ptr.getAtIndex(StarterBridge.C_POINTER, i);
      if (atIndex == MemorySegment.NULL)
        break;
      String stri = atIndex.getString(0);
      list.add(stri);
    }
    return list;
  }

  /**
   * The pointer Dart reads as "explicitly null": address 1, never dereferenced. Address 0 is
   * "unset". Only params marked {@code @DefaultWhenUnset} use the distinction.
   */
  static final MemorySegment EXPLICIT_NULL = MemorySegment.ofAddress(1);

  /**
   * The three states of a {@code @DefaultWhenUnset} param: {@code null} is unset (Dart applies
   * Flutter's default), an empty Optional is an explicit null, a present one is marshaled by
   * {@code ptr}.
   */
  MemorySegment orUnset(Object opt, java.util.function.Supplier<MemorySegment> ptr) {
    if (opt == null) return MemorySegment.NULL;
    boolean empty;
    if (opt instanceof Optional<?> o) empty = o.isEmpty();
    else if (opt instanceof OptionalInt i) empty = i.isEmpty();
    else if (opt instanceof OptionalDouble d) empty = d.isEmpty();
    else if (opt instanceof OptionalLong l) empty = l.isEmpty();
    else throw new IllegalArgumentException("Not an Optional: " + opt.getClass());
    return empty ? EXPLICIT_NULL : ptr.get();
  }

  MemorySegment ptr(OptionalInt opt) {
    return opt.isPresent() ? arena.allocateFrom(StarterBridge.C_INT, opt.getAsInt()) : MemorySegment.NULL;
  }
  MemorySegment ptr(OptionalDouble opt) {
    return opt.isPresent() ? arena.allocateFrom(StarterBridge.C_DOUBLE, opt.getAsDouble()) : MemorySegment.NULL;
  }
  MemorySegment ptrBool(Optional<Boolean> opt) {
    return opt.isPresent() ? arena.allocateFrom(StarterBridge.C_INT, opt.get() ? 1 : 0) : MemorySegment.NULL;
  }
  MemorySegment ptrStr(Optional<String> opt) {
    return opt.isPresent() ? arena.allocateFrom(opt.get()) : MemorySegment.NULL;
  }
  <T extends Enum<?>> MemorySegment ptrEnum(Optional<T> opt) {
    return opt.isPresent() ? arena.allocateFrom(StarterBridge.C_INT, opt.get().ordinal()) : MemorySegment.NULL;
  }
  <T extends NativeObj> MemorySegment ptrObj(Optional<T> opt) {
    return opt.isPresent() ? arena.allocateFrom(StarterBridge.C_INT, opt.get().getId()) : MemorySegment.NULL;
  }
  MemorySegment ptrObj(Widget opt) {
    return arena.allocateFrom(StarterBridge.C_INT, opt.getId());
  }
  // Optional callback params are emitted as ffi.Pointer<FFI> (Type*) in C, so they
  // expect an 8-byte holder that contains the stub's address, not the stub address
  // itself. Passing the stub directly makes Dart dereference its code bytes -> SIGSEGV.
  // Use JAVA_LONG (raw address); C_POINTER's target layout misbehaves with upcall
  // stubs on JDK 23.
  MemorySegment ptrHolder(MemorySegment stub) {
    MemorySegment h = arena.allocate(8, 8);
    h.set(ValueLayout.JAVA_LONG, 0, stub.address());
    return h;
  }
  <T extends NativeObj> MemorySegment ptrList(Optional<List<T>> opt) {
    if (opt.isPresent()) {
      List<T> list = opt.get();
      return ptrList(list);
    }
    return MemorySegment.NULL;
  }
  <T extends NativeObj> MemorySegment ptrList(List<T> list) {
    MemorySegment struct = ArrayC.allocate(arena);
    ArrayC.size(struct, list.size());
    MemorySegment array = arena.allocateFrom(StarterBridge.C_INT, list.stream().mapToInt(NativeObj::getId).toArray());
    ArrayC.list(struct, array);
    return struct;
  }
  MemorySegment ptrStrList(Optional<List<String>> opt) {
    if (opt.isPresent()) {
      MemorySegment array = arena.allocate(StarterBridge.C_POINTER, opt.get().size());
      for (int i = 0; i < opt.get().size(); i++) {
        var cStr = arena.allocateFrom(opt.get().get(i));
        array.setAtIndex(StarterBridge.C_POINTER, i,  cStr);
      }
      return array;
    }
    return MemorySegment.NULL;
  }
  <T extends NativeObj> MemorySegment ptrMap(Map<Integer, T> map) {
    MemorySegment struct = MapC.allocate(arena);
    MapC.size(struct, map.size());

    MemorySegment entriesC = EntryC.allocateArray(map.size(), arena);
    Set<Map.Entry<Integer, T>> entries = map.entrySet();
    int i = 0;
    for (Map.Entry<Integer, T> entry: entries) {
      MemorySegment slice = EntryC.asSlice(entriesC, i++);
      EntryC.key(slice, entry.getKey());
      EntryC.value(slice, entry.getValue().getId());
    }
    MapC.entries(struct, entriesC);
    return struct;
  }
//  MemorySegment ptrFn(Runnable runnable) {
//    return VoidCallbackFFI.allocate(runnable::run, arena);
//  }
//  <T extends NativeObj> MemorySegment ptrFn(Supplier<T> runnable) {
//    return DartObjCallback.allocate(() -> runnable.get().getId(), arena);
//  }
//  <T extends NativeObj, R extends NativeObj> MemorySegment ptrFn(Function<T, R> f) {
//    return DartObjCallbackDartObj.allocate((ctx) -> {
//      System.out.println("java buil ctx: "+ctx);
//      return f.apply((T) new BuildContext(ctx){}).getId() ;
//    }, arena);
//  }
//  MemorySegment ptrFn(Optional<Consumer<Boolean>> opt) {
//    if (opt.isPresent()) {
//      return DrawerCallbackFFI.allocate((i) -> opt.get().accept(i == 1), arena);
//    }
//    return MemorySegment.NULL;
//  }

  /** Releases the off-heap arena used for optional-param pointer allocations. */
  @Override
  public void close() {
    arena.close();
  }
}
