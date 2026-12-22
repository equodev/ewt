package dev.equo.ewt;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * One case per generator fix whose effect a render variant does not show: each calls, on the
 * native engine, the emitted code the fix changed. The issue number is in the test's comment.
 */
class GeneratorFixesNativeTest extends FlutterRenderTestBase {

    /** Runs {@code read} while the engine builds a widget, where native objects can be created. */
    private static <R> R readInBuild(Supplier<R> read) throws Exception {
        AtomicReference<R> answer = new AtomicReference<>();
        AtomicReference<Throwable> failure = new AtomicReference<>();
        mountAndCapture(() -> new SubStatelessWidget() {
            @Override
            protected Widget build(BuildContext ctx) {
                try {
                    answer.set(read.get());
                } catch (Throwable t) {
                    failure.set(t);
                }
                return SizedBox().width(1.0).height(1.0).build();
            }
        });
        if (failure.get() != null) throw new AssertionError("read threw", failure.get());
        return answer.get();
    }

    /**
     * #102: a constant whose Dart initializer passes required params by name, after an optional
     * one ({@code CupertinoDynamicColor.withBrightness(color: ..., darkColor: ...)}), is inlined
     * as builder setters. It used to be inlined as positional arguments, which did not compile.
     */
    @Test
    void constantBuiltFromNamedRequiredArguments() throws Exception {
        assertNotNull(readInBuild(CupertinoMenuDivider::kDefaultColor));
    }
}
