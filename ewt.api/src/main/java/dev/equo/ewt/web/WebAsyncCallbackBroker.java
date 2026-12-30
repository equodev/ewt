package dev.equo.ewt.web;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/**
 * Correlates Java-side {@link CompletableFuture} instances with async web commands issued
 * to the Dart side of the transport. The caller allocates an id via {@link #nextCallbackId()},
 * encodes it in the outbound command, then {@link #register(int, Supplier)}s the future. When the
 * Dart side reports completion for that id via {@link #complete(Object, int, Object)}, the future
 * resolves.
 *
 * <p>The region kept alongside each pending future is the only one that completes it, since the
 * regions of several users share this table, and lets {@link #cancelAll(Object)} fail every
 * in-flight future of a region that is going away.
 *
 * <p>Thread-safe: uses a {@link ConcurrentHashMap} for the pending table and
 * {@link AtomicInteger} for the id counter, so multiple threads may issue commands
 * concurrently without external locking.
 */
public final class WebAsyncCallbackBroker {
    /**
     * Base offset for async callback ids so they never collide with the UI-callback
     * ids that {@code SerializingWidgetConstructors} allocates from 1 upward per
     * region. A region emitting a million user-facing callbacks (button taps, text
     * changes) would take decades of continuous interaction, so this gives us a
     * clean disjoint space without threading a shared counter across two very
     * different lifecycles.
     */
    public static final int ASYNC_CALLBACK_ID_BASE = 1_000_000;

    private final Map<Integer, PendingCallback> pending = new ConcurrentHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(ASYNC_CALLBACK_ID_BASE);

    /** Returns the next unique async callback id (always {@code >= ASYNC_CALLBACK_ID_BASE}). */
    public int nextCallbackId() {
        return nextId.getAndIncrement();
    }

    /**
     * Registers a callback id previously obtained via {@link #nextCallbackId()} against
     * a region and returns the future that will resolve when
     * {@link #complete(Object, int, Object)} is invoked by it for that id.
     *
     * @param region gives the region, or null while there is none: a state's initState issues
     *     commands before a region shows it
     */
    public CompletableFuture<Object> register(int callbackId, Supplier<?> region) {
        CompletableFuture<Object> future = new CompletableFuture<>();
        pending.put(callbackId, new PendingCallback(region, future));
        return future;
    }

    /** Resolves the future registered under {@code callbackId}. No-op if unknown or another region's. */
    public void complete(Object region, int callbackId, Object value) {
        PendingCallback pc = pending.get(callbackId);
        if (pc != null && pc.region.get() == region && pending.remove(callbackId, pc)) pc.future.complete(value);
    }

    /** Fails the future registered under {@code callbackId}. No-op if unknown. */
    public void completeExceptionally(int callbackId, Throwable cause) {
        PendingCallback pc = pending.remove(callbackId);
        if (pc != null) pc.future.completeExceptionally(cause);
    }

    /** Fails every in-flight future of {@code region}, so downstream Java callers never wait forever. */
    public void cancelAll(Object region) {
        pending.forEach((id, pc) -> {
            if (pc.region.get() == region)
                completeExceptionally(id, new IllegalStateException("Region closed before web callback resolved"));
        });
    }

    // Plain class (not a record) to keep bytecode --release 11-compatible per the
    // java-11 split (MR !98 / ewt#58) — this file does not touch java.lang.foreign.
    private static final class PendingCallback {
        final Supplier<?> region;
        final CompletableFuture<Object> future;

        PendingCallback(Supplier<?> region, CompletableFuture<Object> future) {
            this.region = region;
            this.future = future;
        }
    }
}
