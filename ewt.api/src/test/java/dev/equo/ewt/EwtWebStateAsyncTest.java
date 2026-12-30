package dev.equo.ewt;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class EwtWebStateAsyncTest {

    @Test
    void asyncAnimCommandCarriesCallbackIdAndArgs() {
        int cbId = EwtWebState.nextAsyncCallbackId();
        assertEquals("{\"ctrlId\":50,\"action\":\"animateTo\",\"callbackId\":" + cbId + ",\"args\":[0.5,300,\"linear\"]}",
            EwtWebState.asyncAnimCommand(50, "animateTo", cbId, java.util.List.of(0.5, 300, "linear")));
    }

    @Test
    void completeAsyncCallbackResolvesTheFuture() throws Exception {
        int cbId = EwtWebState.nextAsyncCallbackId();
        CompletableFuture<Object> future = EwtWebState.registerAsyncCallback(cbId, () -> this);
        EwtWebState.completeAsyncCallback(this, cbId, "done");
        assertEquals("done", future.get(1, TimeUnit.SECONDS));
    }

    @Test
    void asyncCallbackIdsAreUniqueAcrossCalls() {
        int a = EwtWebState.nextAsyncCallbackId();
        int b = EwtWebState.nextAsyncCallbackId();
        int c = EwtWebState.nextAsyncCallbackId();
        assertTrue(a < b && b < c, "ids strictly increasing (got " + a + "," + b + "," + c + ")");
    }
}
