package dev.equo.ewt;

/**
 * The {@link WidgetConstructors} each thread builds with. A capture installs a serializer of its own
 * for the thread that runs it ({@link #use}), so regions on different threads, such as the sessions of
 * several users in one JVM, build at the same time without reaching into each other's tree.
 *
 * <p>Outside a capture a thread builds with the native factory, or without one with a serializer of its
 * own, since a serializer numbers what it builds and takes one thread at a time.
 */
final class Factories {

  private static final WidgetConstructors RESOLVED = Bootstrap.resolve();

  private static final ThreadLocal<WidgetConstructors> CURRENT = ThreadLocal.withInitial(
      () -> RESOLVED instanceof SerializingWidgetConstructors ? new SerializingWidgetConstructors() : RESOLVED);

  private Factories() {}

  static WidgetConstructors current() {
    return CURRENT.get();
  }

  /** Makes {@code factories} the calling thread's until the scope closes, on that same thread. */
  static Scope use(WidgetConstructors factories) {
    Scope scope = new Scope(CURRENT.get());
    CURRENT.set(factories);
    return scope;
  }

  static final class Scope implements AutoCloseable {
    private final WidgetConstructors previous;

    private Scope(WidgetConstructors previous) {
      this.previous = previous;
    }

    @Override
    public void close() {
      CURRENT.set(previous);
    }
  }
}
