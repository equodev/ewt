package dev.equo.ewt.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * On an optional parameter of a generated factory: Flutter declares a default for it, and
 * leaving it unset has to mean that default, not {@code null}.
 *
 * <p>The builder then hands the factory three states instead of two: {@code null} when the
 * setter was never called (Flutter's default applies), an empty {@code Optional} when it was
 * called with one (an explicit {@code null}, as in {@code TextField(maxLines: null)}), and a
 * present value. Without this mark the first two are the same empty {@code Optional}.
 *
 * <p>Written by the generator; {@code BuilderModifierProcessor} reads it to give the builder's
 * field its {@code null} start.
 */
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.PARAMETER)
public @interface DefaultWhenUnset {
}
