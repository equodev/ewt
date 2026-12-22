package dev.equo.ewt;

import dev.equo.ewt.support.TreeSnapshot;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    /**
     * #115: a value typed by a type parameter ({@code DropdownMenuItem.value},
     * {@code DropdownButtonFormField.initialValue}) reaches Flutter as the object Java passed, and
     * two {@code EwtValue}s with the same text are equal, so the field selects the item whose
     * value equals its own. It used to get a pointer allocated for that one call, equal to
     * nothing, and every rebuild reset the field to its initial value.
     *
     * <p>The decorator builds its hint only while the field's value matches no item, so the
     * hint, a {@code Placeholder}, is in the tree exactly when the selection failed.
     */
    @Test
    void valueTypedByTypeParameterSelectsTheEqualItem() throws Exception {
        AtomicReference<String> validated = new AtomicReference<>();
        TreeSnapshot selected = mountAndCapture(() -> sizeField("large", validated));
        assertEquals("large", validated.get(), "the validator gets the value Java passed");
        assertTrue(selected.findFirst("Placeholder").isEmpty(),
            "EwtValue(\"large\") selects the Large item: " + selected.summary());
        assertEquals("DropdownButtonFormField<Object>",
            selected.findFirst("DropdownButtonFormField").orElseThrow().type());

        TreeSnapshot unmatched = mountAndCapture(() -> sizeField("medium", validated));
        assertTrue(unmatched.findFirst("Placeholder").isPresent(),
            "a value no item has shows the hint: " + unmatched.summary());
    }

    /**
     * A builder that returns {@code null} ends a {@code SliverList.builder}. Java's null crosses as
     * id 0, which Dart reads as null; it used to be unboxed into the upcall's {@code int}, which
     * threw inside the upcall and ended the JVM.
     */
    @Test
    void builderReturningNullEndsTheList() throws Exception {
        TreeSnapshot tree = mountAndCapture(() -> CustomScrollView().slivers(List.of(
            SliverList_builder((ctx, i) -> i < 3 ? Placeholder().fallbackHeight(10.0).build() : null).build()))
            .build());
        assertEquals(3, tree.nodes().stream().filter(n -> n.type().equals("Placeholder")).count(),
            "three items, then the null that ends the list: " + tree.summary());
    }

    private static Widget sizeField(String initial, AtomicReference<String> validated) {
        return EWT.<EwtValue>DropdownButtonFormField()
            .items(List.of(sizeItem("small"), sizeItem("large")))
            .initialValue(EwtValue(initial).build())
            .onChanged(v -> {})
            .decoration(InputDecoration().hint(Placeholder().build()).maintainHintSize(false).build())
            .autovalidateMode(AutovalidateMode.always)
            .validator(v -> {
                // An exception thrown here would end the JVM (it runs inside the upcall).
                validated.set(v instanceof EwtValue value ? value.text() : String.valueOf(v));
                return null;
            })
            .build();
    }

    private static DropdownMenuItem<EwtValue> sizeItem(String size) {
        return EWT.<EwtValue>DropdownMenuItem().value(EwtValue(size).build()).child(Text(size)).build();
    }
}
