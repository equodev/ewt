package dev.equo.ewt;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * A {@code Size} can be read from Java, whether Java built it or Flutter handed it back
 * ({@code BoxConstraints.biggest()}): without {@code width()} and {@code height()} it could
 * only be passed on.
 */
class SizeNativeTest extends FlutterRenderTestBase {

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

    @Test
    void sizeBuiltInJavaReadsBack() throws Exception {
        assertEquals("3.0x4.0", readInBuild(() -> {
            Size size = Size(3, 4).build();
            return size.width() + "x" + size.height();
        }));
    }

    @Test
    void zeroSizeReadsAsZero() throws Exception {
        assertEquals("0.0x0.0", readInBuild(() -> Size.zero().width() + "x" + Size.zero().height()));
    }

    @Test
    void sizeHandedBackByFlutterReadsBack() throws Exception {
        assertEquals("5.0x6.0", readInBuild(() -> {
            Size biggest = BoxConstraints.tight(Size(5, 6).build()).build().biggest();
            return biggest.width() + "x" + biggest.height();
        }));
    }
}
