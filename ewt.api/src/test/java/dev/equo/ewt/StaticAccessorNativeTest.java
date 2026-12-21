package dev.equo.ewt;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Static accessors that read the live tree ({@code of}, {@code maybeOf}, {@code at}) return
 * their ordinary answers: {@code false}, the first enum constant and {@code null} all cross
 * the FFI as values, not as a failed call.
 */
class StaticAccessorNativeTest extends FlutterRenderTestBase {

    /** Calls {@code read} with the context of a widget built under {@code wrap}. */
    private static <R> R readUnder(Function<Widget, Widget> wrap, Function<BuildContext, R> read)
            throws Exception {
        AtomicReference<R> answer = new AtomicReference<>();
        AtomicReference<Throwable> failure = new AtomicReference<>();
        mountAndCapture(() -> wrap.apply(new SubStatelessWidget() {
            @Override
            protected Widget build(BuildContext ctx) {
                try {
                    answer.set(read.apply(ctx));
                } catch (Throwable t) {
                    failure.set(t);
                }
                return SizedBox().width(1.0).height(1.0).build();
            }
        }));
        if (failure.get() != null) throw new AssertionError("accessor threw", failure.get());
        return answer.get();
    }

    @Test
    void boolAccessorReturnsFalse() throws Exception {
        assertEquals(false, readUnder(w -> w, DropdownButtonHideUnderline::at));
    }

    @Test
    void boolAccessorReturnsTrue() throws Exception {
        assertEquals(true,
            readUnder(w -> DropdownButtonHideUnderline(w).build(), DropdownButtonHideUnderline::at));
    }

    @Test
    void enumAccessorReturnsFirstConstant() throws Exception {
        assertEquals(CupertinoUserInterfaceLevelData.base,
            readUnder(w -> CupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData.base, w).build(),
                CupertinoUserInterfaceLevel::of));
    }

    @Test
    void enumAccessorReturnsLaterConstant() throws Exception {
        assertEquals(CupertinoUserInterfaceLevelData.elevated,
            readUnder(w -> CupertinoUserInterfaceLevel(CupertinoUserInterfaceLevelData.elevated, w).build(),
                CupertinoUserInterfaceLevel::maybeOf));
    }

    @Test
    void nullableEnumAccessorReturnsNull() throws Exception {
        assertNull(readUnder(w -> w, CupertinoUserInterfaceLevel::maybeOf));
    }

    @Test
    void nullableObjectAccessorReturnsNull() throws Exception {
        assertNull(readUnder(w -> w, CupertinoPageScaffoldBackgroundColor::maybeOf));
    }

    @Test
    void nullableValueClassAccessorReturnsNull() throws Exception {
        assertNull(readUnder(w -> w, DatePickerTheme::maybeOf));
    }
}
