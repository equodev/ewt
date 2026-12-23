package dev.equo.ewt.web;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static org.junit.jupiter.api.Assertions.*;

class WebAsyncCallbackBrokerTest {

    private static final Object REGION = new Object();

    @Test
    void nextCallbackIdReturnsUniqueIncrementingIds() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int a = broker.nextCallbackId();
        int b = broker.nextCallbackId();
        int c = broker.nextCallbackId();
        assertTrue(b > a && c > b, "ids must be strictly increasing (got " + a + ", " + b + ", " + c + ")");
    }

    @Test
    void registerReturnsUncompletedFuture() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int cbId = broker.nextCallbackId();
        CompletableFuture<Object> f = broker.register(cbId, () -> REGION);
        assertFalse(f.isDone(), "future must not resolve until complete() is called");
    }

    @Test
    void completeResolvesTheMatchingFuture() throws Exception {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int cbId = broker.nextCallbackId();
        CompletableFuture<Object> f = broker.register(cbId, () -> REGION);
        broker.complete(REGION, cbId, "ok");
        assertEquals("ok", f.get(1, TimeUnit.SECONDS));
    }

    @Test
    void completeWithUnknownIdIsANoOp() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        // No register — this must not throw.
        assertDoesNotThrow(() -> broker.complete(REGION, 9999, "irrelevant"));
    }

    @Test
    void completeExceptionallyPropagatesTheThrowable() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int cbId = broker.nextCallbackId();
        CompletableFuture<Object> f = broker.register(cbId, () -> REGION);
        RuntimeException boom = new RuntimeException("boom");
        broker.completeExceptionally(cbId, boom);
        ExecutionException thrown = assertThrows(ExecutionException.class, () -> f.get(1, TimeUnit.SECONDS));
        assertSame(boom, thrown.getCause());
    }

    @Test
    void anotherRegionDoesNotCompleteTheFuture() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int cbId = broker.nextCallbackId();
        CompletableFuture<Object> f = broker.register(cbId, () -> REGION);
        broker.complete(new Object(), cbId, "someone else's");
        assertFalse(f.isDone());
        broker.complete(REGION, cbId, "ok");
        assertEquals("ok", f.join());
    }

    @Test
    void cancelAllFailsPendingFuturesOfThatRegion() {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int id = broker.nextCallbackId();
        CompletableFuture<Object> mine = broker.register(id, () -> REGION);
        CompletableFuture<Object> another = broker.register(broker.nextCallbackId(), Object::new);
        CompletableFuture<Object> notShownYet = broker.register(broker.nextCallbackId(), () -> null);

        broker.cancelAll(REGION);

        assertTrue(mine.isCompletedExceptionally());
        assertFalse(another.isDone());
        assertFalse(notShownYet.isDone());
        assertDoesNotThrow(() -> broker.complete(REGION, id, "late"));
    }

    @Test
    void concurrentRegisterFromMultipleThreadsProducesUniqueIds() throws Exception {
        WebAsyncCallbackBroker broker = new WebAsyncCallbackBroker();
        int threads = 16;
        int perThread = 100;
        int[][] ids = new int[threads][perThread];
        Thread[] ts = new Thread[threads];
        for (int t = 0; t < threads; t++) {
            final int tid = t;
            ts[t] = new Thread(() -> {
                for (int i = 0; i < perThread; i++) ids[tid][i] = broker.nextCallbackId();
            });
        }
        for (Thread t : ts) t.start();
        for (Thread t : ts) t.join(5000);
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (int[] row : ids) for (int id : row) {
            assertTrue(seen.add(id), "duplicate id " + id);
        }
        assertEquals(threads * perThread, seen.size());
    }
}
