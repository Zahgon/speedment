/*
 *
 * Copyright (c) 2006-2020, Speedment, Inc. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); You may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at:
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */
package com.speedment.runtime.compute.internal.expression;

import com.speedment.runtime.compute.*;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.NonNullableExpression;
import com.speedment.runtime.compute.expression.orelse.*;
import java.math.BigDecimal;
import java.util.Objects;
import static java.util.Objects.requireNonNull;

/**
 * Utility class used to create expressions that wrap a nullable expression and
 * handles any {@code null}-values by applying a different expression to the
 * input.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class OrElseGetUtil {

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToDoubleOrElseGet<T> doubleOrElseGet(ToDoubleNullable<T> expression, ToDouble<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToDoubleNullable.doubleOrElse(double)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToDoubleOrElseGetImpl<T> extends AbstractNonNullable<T, ToDoubleNullable<T>, ToDouble<T>> implements ToDoubleOrElseGet<T> {

        private ToDoubleOrElseGetImpl(ToDoubleNullable<T> inner, ToDouble<T> getter) {
            super(inner, getter);
        }

        @Override
        public double applyAsDouble(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToFloatOrElseGet<T> floatOrElseGet(ToFloatNullable<T> expression, ToFloat<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToFloatNullable.doubleOrElse(float)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToFloatOrElseGetImpl<T> extends AbstractNonNullable<T, ToFloatNullable<T>, ToFloat<T>> implements ToFloatOrElseGet<T> {

        private ToFloatOrElseGetImpl(ToFloatNullable<T> inner, ToFloat<T> getter) {
            super(inner, getter);
        }

        @Override
        public float applyAsFloat(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToLongOrElseGet<T> longOrElseGet(ToLongNullable<T> expression, ToLong<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToLongNullable.doubleOrElse(long)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToLongOrElseGetImpl<T> extends AbstractNonNullable<T, ToLongNullable<T>, ToLong<T>> implements ToLongOrElseGet<T> {

        private ToLongOrElseGetImpl(ToLongNullable<T> inner, ToLong<T> getter) {
            super(inner, getter);
        }

        @Override
        public long applyAsLong(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToIntOrElseGet<T> intOrElseGet(ToIntNullable<T> expression, ToInt<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToIntNullable.doubleOrElse(int)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToIntOrElseGetImpl<T> extends AbstractNonNullable<T, ToIntNullable<T>, ToInt<T>> implements ToIntOrElseGet<T> {

        private ToIntOrElseGetImpl(ToIntNullable<T> inner, ToInt<T> getter) {
            super(inner, getter);
        }

        @Override
        public int applyAsInt(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToShortOrElseGet<T> shortOrElseGet(ToShortNullable<T> expression, ToShort<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToShortNullable.doubleOrElse(short)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToShortOrElseGetImpl<T> extends AbstractNonNullable<T, ToShortNullable<T>, ToShort<T>> implements ToShortOrElseGet<T> {

        private ToShortOrElseGetImpl(ToShortNullable<T> inner, ToShort<T> getter) {
            super(inner, getter);
        }

        @Override
        public short applyAsShort(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToByteOrElseGet<T> byteOrElseGet(ToByteNullable<T> expression, ToByte<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToByteNullable.doubleOrElse(byte)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToByteOrElseGetImpl<T> extends AbstractNonNullable<T, ToByteNullable<T>, ToByte<T>> implements ToByteOrElseGet<T> {

        private ToByteOrElseGetImpl(ToByteNullable<T> inner, ToByte<T> getter) {
            super(inner, getter);
        }

        @Override
        public byte applyAsByte(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToCharOrElseGet<T> charOrElseGet(ToCharNullable<T> expression, ToChar<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToCharNullable.doubleOrElse(char)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToCharOrElseGetImpl<T> extends AbstractNonNullable<T, ToCharNullable<T>, ToChar<T>> implements ToCharOrElseGet<T> {

        private ToCharOrElseGetImpl(ToCharNullable<T> inner, ToChar<T> getter) {
            super(inner, getter);
        }

        @Override
        public char applyAsChar(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToBooleanOrElseGet<T> booleanOrElseGet(ToBooleanNullable<T> expression, ToBoolean<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToBooleanNullable.doubleOrElse(boolean)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToBooleanOrElseGetImpl<T> extends AbstractNonNullable<T, ToBooleanNullable<T>, ToBoolean<T>> implements ToBooleanOrElseGet<T> {

        private ToBooleanOrElseGetImpl(ToBooleanNullable<T> inner, ToBoolean<T> getter) {
            super(inner, getter);
        }

        @Override
        public boolean applyAsBoolean(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToStringOrElseGet<T> stringOrElseGet(ToStringNullable<T> expression, ToString<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToStringNullable.doubleOrElse(string)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToStringOrElseGetImpl<T> extends AbstractNonNullable<T, ToStringNullable<T>, ToString<T>> implements ToStringOrElseGet<T> {

        private ToStringOrElseGetImpl(ToStringNullable<T> inner, ToString<T> getter) {
            super(inner, getter);
        }

        @Override
        public String apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @return               the non-nullable expression
     */
    public static <T> ToBigDecimalOrElseGet<T> bigDecimalOrElseGet(ToBigDecimalNullable<T> expression, ToBigDecimal<T> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling
     * {@code ToBigDecimalNullable.doubleOrElse(bigDecimal)}.
     *
     * @param <T>  the input entity type
     */
    private static final class ToBigDecimalOrElseGetImpl<T> extends AbstractNonNullable<T, ToBigDecimalNullable<T>, ToBigDecimal<T>> implements ToBigDecimalOrElseGet<T> {

        private ToBigDecimalOrElseGetImpl(ToBigDecimalNullable<T> inner, ToBigDecimal<T> getter) {
            super(inner, getter);
        }

        @Override
        public BigDecimal apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns an expression that returns the same value as the specified
     * expression if it is not {@code null}, and if the wrapped expression
     * returns {@code null}, applies a different expression to the input.
     *
     * @param expression     the nullable expression to wrap
     * @param defaultGetter  getter for the default value from the input
     * @param <T>            the input entity type
     * @param <E>            the enum type
     * @return               the non-nullable expression
     */
    public static <T, E extends Enum<E>> ToEnumOrElseGet<T, E> enumOrElseGet(ToEnumNullable<T, E> expression, ToEnum<T, E> defaultGetter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class used when calling {@code ToEnumNullable.doubleOrElse(enum)}.
     *
     * @param <T>  the input entity type
     * @param <E>  the enum type
     */
    private static final class ToEnumOrElseGetImpl<T, E extends Enum<E>> extends AbstractNonNullable<T, ToEnumNullable<T, E>, ToEnum<T, E>> implements ToEnumOrElseGet<T, E> {

        private ToEnumOrElseGetImpl(ToEnumNullable<T, E> inner, ToEnum<T, E> getter) {
            super(inner, getter);
        }

        @Override
        public Class<E> enumClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public E apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Abstract base for a {@link NonNullableExpression}.
     *
     * @param <T>        the input type
     * @param <INNER>    the wrapped nullable expression type
     * @param <DEFAULT>  the default value expression type
     */
    private abstract static class AbstractNonNullable<T, INNER extends Expression<T>, DEFAULT extends Expression<T>> implements OrElseGetExpression<T, INNER, DEFAULT> {

        final INNER inner;

        final DEFAULT getter;

        AbstractNonNullable(INNER inner, DEFAULT getter) {
            this.inner = requireNonNull(inner);
            this.getter = requireNonNull(getter);
        }

        @Override
        public final INNER innerNullable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final DEFAULT defaultValueGetter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Utility classes should not be instantiated.
     */
    private OrElseGetUtil() {
    }
}
