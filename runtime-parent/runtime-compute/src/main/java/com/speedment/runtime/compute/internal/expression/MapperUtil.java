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
import com.speedment.common.function.BooleanToDoubleFunction;
import com.speedment.common.function.BooleanUnaryOperator;
import com.speedment.common.function.ByteToDoubleFunction;
import com.speedment.common.function.ByteUnaryOperator;
import com.speedment.common.function.CharUnaryOperator;
import com.speedment.common.function.FloatToDoubleFunction;
import com.speedment.common.function.FloatUnaryOperator;
import com.speedment.common.function.ShortToDoubleFunction;
import com.speedment.common.function.ShortUnaryOperator;
import com.speedment.runtime.compute.ToBigDecimal;
import com.speedment.runtime.compute.ToBoolean;
import com.speedment.runtime.compute.ToByte;
import com.speedment.runtime.compute.ToChar;
import com.speedment.runtime.compute.ToDouble;
import com.speedment.runtime.compute.ToEnum;
import com.speedment.runtime.compute.ToFloat;
import com.speedment.runtime.compute.ToInt;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.ToString;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.MapperExpression;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.function.DoubleUnaryOperator;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ToDoubleFunction;
import java.util.function.UnaryOperator;

/**
 * Utility class used to create expressions that map from one value to another.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class MapperUtil {

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToBoolean<T> mapBoolean(ToBoolean<T> expression, BooleanUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapBooleanToDouble(ToBoolean<T> expression, BooleanToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToChar<T> mapChar(ToChar<T> expression, CharUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToByte<T> mapByte(ToByte<T> expression, ByteUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapByteToDouble(ToByte<T> expression, ByteToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToShort<T> mapShort(ToShort<T> expression, ShortUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapShortToDouble(ToShort<T> expression, ShortToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToInt<T> mapInt(ToInt<T> expression, IntUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapIntToDouble(ToInt<T> expression, IntToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToLong<T> mapLong(ToLong<T> expression, LongUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapLongToDouble(ToLong<T> expression, LongToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToFloat<T> mapFloat(ToFloat<T> expression, FloatUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapFloatToDouble(ToFloat<T> expression, FloatToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapDouble(ToDouble<T> expression, DoubleUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToString<T> mapString(ToString<T> expression, UnaryOperator<String> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T, E extends Enum<E>> ToEnum<T, E> mapEnum(ToEnum<T, E> expression, UnaryOperator<E> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToBigDecimal<T> mapBigDecimal(ToBigDecimal<T> expression, UnaryOperator<BigDecimal> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that first applies the specified expression to get
     * a value, then applies the specified mapping operation to that value to
     * get the final result.
     *
     * @param expression  the expression to apply to the input
     * @param mapper      the mapper to apply to the result
     * @param <T>         the input type
     * @return            the new expression
     */
    public static <T> ToDouble<T> mapBigDecimalToDouble(ToBigDecimal<T> expression, ToDoubleFunction<BigDecimal> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Abstract base for a mapping operation that results in a {@code byte}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToByteMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToByte<T> {

        ToByteMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code short}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToShortMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToShort<T> {

        ToShortMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code int}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToIntMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToInt<T> {

        ToIntMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code long}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToLongMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToLong<T> {

        ToLongMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code float}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToFloatMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToFloat<T> {

        ToFloatMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code double}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToDoubleMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToDouble<T> {

        ToDoubleMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code char}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToCharMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToChar<T> {

        ToCharMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code boolean}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToBooleanMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToBoolean<T> {

        ToBooleanMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code enum}.
     *
     * @param <T>       the input type
     * @param <E>       the enum type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToEnumMapper<T, E extends Enum<E>, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToEnum<T, E> {

        ToEnumMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code string}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToStringMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToString<T> {

        ToStringMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation that results in a {@code bigDecimal}.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class ToBigDecimalMapper<T, INNER extends Expression<T>, MAPPER> extends AbstractMapper<T, INNER, MAPPER> implements ToBigDecimal<T> {

        ToBigDecimalMapper(INNER inner, MAPPER mapper) {
            super(inner, mapper);
        }
    }

    /**
     * Abstract base for a mapping operation.
     *
     * @param <T>       the input type
     * @param <INNER>   the inner expression type
     * @param <MAPPER>  the mapping functional interface
     */
    abstract static class AbstractMapper<T, INNER extends Expression<T>, MAPPER> implements MapperExpression<T, INNER, MAPPER> {

        final INNER inner;

        final MAPPER mapper;

        AbstractMapper(INNER inner, MAPPER mapper) {
            this.inner = requireNonNull(inner);
            this.mapper = requireNonNull(mapper);
        }

        @Override
        public final INNER inner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final MAPPER mapper() {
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
    private MapperUtil() {
    }
}
