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

import static java.util.Objects.requireNonNull;
import com.speedment.runtime.compute.ToBigDecimal;
import com.speedment.runtime.compute.ToBoolean;
import com.speedment.runtime.compute.ToByte;
import com.speedment.runtime.compute.ToChar;
import com.speedment.runtime.compute.ToDouble;
import com.speedment.runtime.compute.ToFloat;
import com.speedment.runtime.compute.ToInt;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.UnaryExpression;
import java.util.Objects;

/**
 * Utility class for creating expression that casts the result of another
 * expression into some type, preserving as much metadata as possible.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class CastUtil {

    private CastUtil() {
    }

    ////////////////////////////////////////////////////////////////////////////
    //                               ToDouble                                 //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castByteToDouble(ToByte<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castShortToDouble(ToShort<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castIntToDouble(ToInt<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castLongToDouble(ToLong<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castFloatToDouble(ToFloat<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castBigDecimalToDouble(ToBigDecimal<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castBooleanToDouble(ToBoolean<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code double}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToDouble} expression
     */
    public static <T> ToDouble<T> castCharToDouble(ToChar<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                  ToInt                                 //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castByteToInt(ToByte<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castShortToInt(ToShort<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castLongToInt(ToLong<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castFloatToInt(ToFloat<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castDoubleToInt(ToDouble<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castBigDecimalToInt(ToBigDecimal<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castBooleanToInt(ToBoolean<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code int}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToInt<T> castCharToInt(ToChar<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToLong                                 //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castByteToLong(ToByte<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castShortToLong(ToShort<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castIntToLong(ToInt<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castFloatToLong(ToFloat<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castDoubleToLong(ToDouble<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToInt} expression
     */
    public static <T> ToLong<T> castBigDecimalToLong(ToBigDecimal<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castBooleanToLong(ToBoolean<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps the specified expression and casts the
     * result from it into a {@code long}.
     *
     * @param original  the original expression
     * @param <T>       the input type
     * @return          the new {@link ToLong} expression
     */
    public static <T> ToLong<T> castCharToLong(ToChar<T> original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                Internal                                //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Internal abstract implementation of the cast operation that casts to a
     * {@code double}.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    private abstract static class CastToDouble<T, INNER extends Expression<T>> extends AbstractCast<T, INNER> implements ToDouble<T> {

        CastToDouble(INNER inner) {
            super(inner);
        }
    }

    /**
     * Internal abstract implementation of the cast operation that casts to an
     * {@code int}.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    private abstract static class CastToInt<T, INNER extends Expression<T>> extends AbstractCast<T, INNER> implements ToInt<T> {

        CastToInt(INNER inner) {
            super(inner);
        }
    }

    /**
     * Internal abstract implementation of the cast operation that casts to a
     * {@code long}.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    private abstract static class CastToLong<T, INNER extends Expression<T>> extends AbstractCast<T, INNER> implements ToLong<T> {

        CastToLong(INNER inner) {
            super(inner);
        }
    }

    /**
     * Internal abstract implementation of the cast operation.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the inner expression type
     */
    abstract static class AbstractCast<T, INNER extends Expression<T>> implements UnaryExpression<T, INNER> {

        final INNER inner;

        AbstractCast(INNER inner) {
            this.inner = requireNonNull(inner);
        }

        @Override
        public final INNER inner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Operator operator() {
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
}
