package dev.equo.ewt;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * A builder is written the way the Flutter constructor is called: leave a param out for Flutter's
 * default, pass a value, or pass {@code null}. Where Flutter lets the param be null that is a
 * null ({@code TextField(maxLines: null)}); where it does not, {@code null} means "not set".
 * Each case builds the widget on the engine and reads the param back from it.
 */
class DefaultWhenUnsetNativeTest extends FlutterRenderTestBase {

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

    /** {@code TextField({this.maxLines = 1})} on an {@code int?}: unset is one line. */
    @Test
    void unsetIsFluttersDefault() throws Exception {
        assertEquals(1, readInBuild(() -> TextField().build().maxLines()));
    }

    /**
     * {@code null} asks for null, which for {@code maxLines} means "no line limit". The getter
     * reads a null int back as 0 (#111), so 0 here is the null, and not the default 1.
     */
    @Test
    void nullIsNullWhereFlutterAllowsIt() throws Exception {
        assertEquals(0, readInBuild(() -> TextField().maxLines(null).build().maxLines()));
    }

    /** A variable that happens to hold null behaves as the literal does, as in Dart. */
    @Test
    void aNullVariableIsNullToo() throws Exception {
        Integer noLimit = null;
        assertEquals(0, readInBuild(() -> TextField().maxLines(noLimit).build().maxLines()));
    }

    /**
     * {@code Container({this.clipBehavior = Clip.none})} is not nullable in Flutter: a null from
     * Java is "not set", and the default applies.
     */
    @Test
    void nullIsTheDefaultWhereFlutterHasNoNull() throws Exception {
        assertEquals(Clip.none, readInBuild(() -> Container().clipBehavior(null).build().clipBehavior()));
    }

    /** The same for a boolean: {@code transformHitTests = true} is not nullable. */
    @Test
    void nullOnANonNullableBooleanIsTheDefault() throws Exception {
        assertEquals(true,
            readInBuild(() -> Transform_rotate(0.5).transformHitTests(null).build().transformHitTests()));
    }

    /** An int literal still reaches a double setter: the primitive setter is kept. */
    @Test
    void anIntLiteralStillFitsADoubleParam() throws Exception {
        assertEquals(3.0, readInBuild(() -> SizedBox().width(3).build().width()));
    }

    @Test
    void aValueIsThatValue() throws Exception {
        assertEquals(3, readInBuild(() -> TextField().maxLines(3).build().maxLines()));
    }

    /**
     * {@code CupertinoNavigationBar({this.border = _kDefaultNavBarBorder})}: the default is private
     * to Flutter, so the factory leaves the argument out and Flutter supplies it.
     */
    @Test
    void unsetWithAPrivateDefaultIsLeftToFlutter() throws Exception {
        assertNotEquals(0, readInBuild(() -> CupertinoNavigationBar().build().border().getId()));
    }

    /**
     * A null over that private default is null: Flutter's border is not there. Reading
     * a null object back throws today instead of returning null (#111), which is the same answer.
     */
    @Test
    void nullOverAPrivateDefaultIsNull() throws Exception {
        assertFalse(readInBuild(() -> {
            try {
                Border border = CupertinoNavigationBar().border(null).build().border();
                return border != null && border.getId() != 0;
            } catch (RuntimeException nullReadBack) {
                // Only the null read-back counts: anything else is a real failure.
                if (!String.valueOf(nullReadBack.getMessage()).contains("Border")) throw nullReadBack;
                return false;
            }
        }));
    }
}
