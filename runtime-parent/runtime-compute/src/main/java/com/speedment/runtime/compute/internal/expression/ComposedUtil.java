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
import com.speedment.common.function.ToBooleanFunction;
import com.speedment.common.function.ToByteFunction;
import com.speedment.common.function.ToCharFunction;
import com.speedment.common.function.ToFloatFunction;
import com.speedment.common.function.ToShortFunction;
import com.speedment.runtime.compute.ToBigDecimal;
import com.speedment.runtime.compute.ToBigDecimalNullable;
import com.speedment.runtime.compute.ToBoolean;
import com.speedment.runtime.compute.ToBooleanNullable;
import com.speedment.runtime.compute.ToByte;
import com.speedment.runtime.compute.ToByteNullable;
import com.speedment.runtime.compute.ToChar;
import com.speedment.runtime.compute.ToCharNullable;
import com.speedment.runtime.compute.ToDouble;
import com.speedment.runtime.compute.ToDoubleNullable;
import com.speedment.runtime.compute.ToEnum;
import com.speedment.runtime.compute.ToEnumNullable;
import com.speedment.runtime.compute.ToFloat;
import com.speedment.runtime.compute.ToFloatNullable;
import com.speedment.runtime.compute.ToInt;
import com.speedment.runtime.compute.ToIntNullable;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToLongNullable;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.ToShortNullable;
import com.speedment.runtime.compute.ToString;
import com.speedment.runtime.compute.ToStringNullable;
import com.speedment.runtime.compute.expression.ComposedExpression;
import com.speedment.runtime.compute.expression.Expression;
import java.math.BigDecimal;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/**
 * Utility class used to produce types instances of {@link ComposedExpression}.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class ComposedUtil {

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToByteNullable<T> composeToByte(Function<T, A> before, ToByte<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToByteNullable<T> composeToByteNullable(Function<T, A> before, ToByteNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToByte<T, A, AFTER extends ToByteFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToByteNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToByte(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte applyAsByte(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Byte apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToShortNullable<T> composeToShort(Function<T, A> before, ToShort<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToShortNullable<T> composeToShortNullable(Function<T, A> before, ToShortNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToShort<T, A, AFTER extends ToShortFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToShortNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToShort(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public short applyAsShort(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Short apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToIntNullable<T> composeToInt(Function<T, A> before, ToInt<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToIntNullable<T> composeToIntNullable(Function<T, A> before, ToIntNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToInt<T, A, AFTER extends ToIntFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToIntNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToInt(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int applyAsInt(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Integer apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToLongNullable<T> composeToLong(Function<T, A> before, ToLong<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToLongNullable<T> composeToLongNullable(Function<T, A> before, ToLongNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToLong<T, A, AFTER extends ToLongFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToLongNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToLong(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long applyAsLong(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Long apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToFloatNullable<T> composeToFloat(Function<T, A> before, ToFloat<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToFloatNullable<T> composeToFloatNullable(Function<T, A> before, ToFloatNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToFloat<T, A, AFTER extends ToFloatFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToFloatNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToFloat(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public float applyAsFloat(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Float apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToDoubleNullable<T> composeToDouble(Function<T, A> before, ToDouble<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToDoubleNullable<T> composeToDoubleNullable(Function<T, A> before, ToDoubleNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToDouble<T, A, AFTER extends ToDoubleFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToDoubleNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToDouble(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public double applyAsDouble(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Double apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToBoolean<T> composeToBoolean(Function<T, A> before, ToBoolean<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToBooleanNullable<T> composeToBooleanAsNullable(Function<T, A> before, ToBoolean<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToBooleanNullable<T> composeToBooleanNullable(Function<T, A> before, ToBooleanNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}. Booleans are
     * handled a bit differently when it comes to {@code null}-values. If the
     * {@code before}-function returns {@code null}, then the expression will
     * always evaluate to {@code false}. This is to stay compatible with how
     * Speedment handles predicates in streams.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToBoolean<T, A, AFTER extends ToBooleanFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToBoolean<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToBoolean(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean applyAsBoolean(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToBooleanNullable<T, A, AFTER extends ToBooleanFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToBooleanNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToBooleanNullable(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean applyAsBoolean(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Boolean apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToCharNullable<T> composeToChar(Function<T, A> before, ToChar<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToCharNullable<T> composeToCharNullable(Function<T, A> before, ToCharNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToChar<T, A, AFTER extends ToCharFunction<A> & Expression<A>> implements ComposedExpression<T, A>, ToCharNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToChar(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public char applyAsChar(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Character apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToStringNullable<T> composeToString(Function<T, A> before, ToString<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToStringNullable<T> composeToStringNullable(Function<T, A> before, ToStringNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToString<T, A, AFTER extends Function<A, String> & Expression<A>> implements ComposedExpression<T, A>, ToStringNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToString(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToBigDecimalNullable<T> composeToBigDecimal(Function<T, A> before, ToBigDecimal<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A> ToBigDecimalNullable<T> composeToBigDecimalNullable(Function<T, A> before, ToBigDecimalNullable<A> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToBigDecimal<T, A, AFTER extends Function<A, BigDecimal> & Expression<A>> implements ComposedExpression<T, A>, ToBigDecimalNullable<T> {

        private final Function<T, A> before;

        private final AFTER after;

        ComposeToBigDecimal(Function<T, A> before, AFTER after) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BigDecimal apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A, E extends Enum<E>> ToEnumNullable<T, E> composeToEnum(Function<T, A> before, ToEnum<A, E> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new expression that first applies the {@code first} function
     * and then passes the result to the {@code second} expression.
     *
     * @param before the first function to apply
     * @param after  the expression to apply to the result
     * @param <T>  the type of the initial input
     * @param <A>  the type returned by {@code first}
     * @return  the composed expression
     */
    public static <T, A, E extends Enum<E>> ToEnumNullable<T, E> composeToEnumNullable(Function<T, A> before, ToEnumNullable<A, E> after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation of the {@link ComposedExpression}.
     *
     * @param <T>      the outer input type
     * @param <A>      the inner input type
     * @param <AFTER>  the expression type of the {@code after} operation
     */
    static final class ComposeToEnum<T, A, E extends Enum<E>, AFTER extends Function<A, E> & Expression<A>> implements ComposedExpression<T, A>, ToEnumNullable<T, E> {

        private final Function<T, A> before;

        private final AFTER after;

        private final Class<E> enumClass;

        ComposeToEnum(Function<T, A> before, AFTER after, Class<E> enumClass) {
            this.before = requireNonNull(before);
            this.after = requireNonNull(after);
            this.enumClass = requireNonNull(enumClass);
        }

        @Override
        public Class<E> enumClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Function<T, A> firstStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AFTER secondStep() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public E apply(T object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Utility classes should not be instantiated.
     */
    private ComposedUtil() {
    }
}
