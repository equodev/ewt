package dev.equo.ewt.processor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The text rewrites of a builder, on the shapes Immutables writes. */
class BuilderModifierProcessorTest {

  private static final String BUILDER = String.join("\n",
      "public final class FooFooBuilder {",
      "  private Optional<BarI> bar = Optional.empty();",
      "  private OptionalInt maxLines = OptionalInt.empty();",
      "  private Optional<Boolean> enabled = Optional.empty();",
      "  public final FooFooBuilder bar(BarI bar) {",
      "    this.bar = Optional.of(bar);",
      "    return this;",
      "  }",
      "  @SuppressWarnings(\"unchecked\") // safe covariant cast",
      "  public final FooFooBuilder bar(Optional<? extends BarI> bar) {",
      "    this.bar = (Optional<BarI>) Objects.requireNonNull(bar, \"bar\");",
      "    return this;",
      "  }",
      "  public final FooFooBuilder maxLines(int maxLines) {",
      "    this.maxLines = OptionalInt.of(maxLines);",
      "    return this;",
      "  }",
      "  public final FooFooBuilder maxLines(OptionalInt maxLines) {",
      "    this.maxLines = (OptionalInt) Objects.requireNonNull(maxLines, \"maxLines\");",
      "    return this;",
      "  }",
      "  public final FooFooBuilder<T> enabled(boolean enabled) {",
      "    this.enabled = Optional.of(enabled);",
      "    return this;",
      "  }",
      "  public final FooFooBuilder<T> enabled(Optional<Boolean> enabled) {",
      "    return this;",
      "  }",
      "}");

  @Test
  void theOptionalSettersAreNoLongerPublic() {
    String out = BuilderModifierProcessor.hideOptionalSetters(BUILDER);
    assertTrue(out.contains("  private final FooFooBuilder bar(Optional<? extends BarI> bar) {"));
    assertTrue(out.contains("  private final FooFooBuilder maxLines(OptionalInt maxLines) {"));
    assertTrue(out.contains("  private final FooFooBuilder<T> enabled(Optional<Boolean> enabled) {"));
    // The setters a caller uses stay public.
    assertTrue(out.contains("  public final FooFooBuilder bar(BarI bar) {"));
    assertTrue(out.contains("  public final FooFooBuilder maxLines(int maxLines) {"));
  }

  @Test
  void aValueSetterTakesNull() {
    String out = BuilderModifierProcessor.valueSettersTakeNull(BUILDER);
    assertTrue(out.contains("this.bar = Optional.ofNullable(bar);"));
    assertFalse(out.contains("Optional.of(bar)"));
  }

  @Test
  void anOptionalNumberOrBooleanGetsABoxedSetterNextToItsPrimitiveOne() {
    String out = BuilderModifierProcessor.addBoxedSetters(BUILDER);
    // The primitive setter stays: `.width(100)` relies on it.
    assertTrue(out.contains("public final FooFooBuilder maxLines(int maxLines) {"));
    assertTrue(out.contains("public final FooFooBuilder maxLines(Integer maxLines) {"));
    assertTrue(out.contains("return maxLines(maxLines == null ? OptionalInt.empty() : OptionalInt.of(maxLines));"));
    assertTrue(out.contains("public final FooFooBuilder<T> enabled(Boolean enabled) {"));
    assertTrue(out.contains("return enabled(enabled == null ? Optional.empty() : Optional.of(enabled));"));
    // An object setter needs none: it takes null itself.
    assertFalse(out.contains("bar(BarI bar) {\n    return"));
  }

  @Test
  void aMandatoryPrimitiveSetterGetsNoBoxedOne() {
    String mandatory = String.join("\n",
        "  public final FooFooBuilder size(double size) {",
        "    this.size = size;",
        "    initBits &= ~INIT_BIT_SIZE;",
        "    return this;",
        "  }",
        "");
    assertEquals(mandatory, BuilderModifierProcessor.addBoxedSetters(mandatory));
  }

  @Test
  void aMarkedFieldStartsAtNullAndOnlyThatOne() {
    String out = BuilderModifierProcessor.startUnsetAsNull(BUILDER, "bar");
    assertTrue(out.contains("private Optional<BarI> bar = null;"));
    assertTrue(out.contains("private OptionalInt maxLines = OptionalInt.empty();"));
    assertEquals(BUILDER, BuilderModifierProcessor.startUnsetAsNull(BUILDER, "missing"));
  }
}
