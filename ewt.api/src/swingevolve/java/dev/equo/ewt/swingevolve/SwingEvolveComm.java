package dev.equo.ewt.swingevolve;

import dev.equo.swing.engine.Engine;

import java.util.function.Consumer;

/**
 * Bridge from EWT to Swing-Evolve's comm. Resolves the session's {@link
 * dev.equo.swing.bridge.comm.CommService} through {@link Engine#start()} (idempotent — every call
 * returns the running engine), so an EWT region's subtree frames ride the one WebSocket the JVM
 * already runs. Kept in the swingevolve source set because it references Swing-Evolve's Engine.
 *
 * <p>The mirror of the Evolve side's {@code EvolveComm}, but where Evolve exposes a per-Display comm
 * ({@code FlutterBridge.commFor}), Swing-Evolve is one connection per JVM (ADR-014 §2) reached via
 * {@code Engine.start().comm()}. Everything crosses as opaque bytes on a named channel — the same
 * primitive DrawOps use — so no protocol change is needed (swing-evolve ADR-040 §3).
 */
public final class SwingEvolveComm {

  private SwingEvolveComm() {}

  /** Publishes {@code payload} on {@code event} (Java → client). */
  public static void send(String event, byte[] payload) {
    Engine.start().comm().send(event, payload);
  }

  /** Registers a raw-bytes handler on {@code event} (client → Java). */
  public static void onBytes(String event, Consumer<byte[]> cb) {
    Engine.start().comm().on(event, byte[].class, cb);
  }

  /** Registers a no-payload handler on {@code event} (client → Java), e.g. a resend request. */
  public static void onEvent(String event, Runnable cb) {
    Engine.start().comm().on(event, byte[].class, p -> cb.run());
  }

  /**
   * Registers a payload-carrying handler on {@code event} (client → Java). The body is decoded with
   * the session codec to an {@link Object} — a {@code List} for the callback arrays {@code [id]} /
   * {@code [id, arg]}. Works under the MessagePack primary codec (its decode is type-agnostic); the
   * JSON fallback would need an Object reader, as Evolve's did.
   */
  public static void onPayload(String event, Consumer<Object> cb) {
    Engine.start().comm().on(event, Object.class, cb);
  }

  /** Drops the handler registered on {@code event}. */
  public static void remove(String event) {
    Engine.start().comm().remove(event);
  }
}
