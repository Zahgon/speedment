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
import com.speedment.runtime.compute.ToByte;
import com.speedment.runtime.compute.ToDouble;
import com.speedment.runtime.compute.ToFloat;
import com.speedment.runtime.compute.ToInt;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.expression.BinaryExpression;
import com.speedment.runtime.compute.expression.BinaryObjExpression;
import com.speedment.runtime.compute.expression.Expression;
import java.util.Objects;

/**
 * Utility class used to construct expression that gives the sum of two
 * expressions.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class PlusUtil {

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToShort<T> bytePlusByte(ToByte<T> first, byte second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> bytePlusInt(ToByte<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> bytePlusLong(ToByte<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToShort<T> bytePlusByte(ToByte<T> first, ToByte<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> shortPlusByte(ToShort<T> first, byte second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> shortPlusInt(ToShort<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> shortPlusLong(ToShort<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToShort<T> shortPlusShort(ToShort<T> first, ToShort<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> intPlusByte(ToInt<T> first, byte second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> intPlusInt(ToInt<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> intPlusLong(ToInt<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> intPlusByte(ToInt<T> first, ToByte<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToInt<T> intPlusInt(ToInt<T> first, ToInt<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> longPlusByte(ToLong<T> first, byte second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> longPlusInt(ToLong<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> longPlusLong(ToLong<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> longPlusInt(ToLong<T> first, ToInt<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToLong<T> longPlusLong(ToLong<T> first, ToLong<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToFloat<T> floatPlusInt(ToFloat<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> floatPlusLong(ToFloat<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToFloat<T> floatPlusFloat(ToFloat<T> first, float second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToFloat<T> floatPlusInt(ToFloat<T> first, ToInt<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> floatPlusLong(ToFloat<T> first, ToLong<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToFloat<T> floatPlusFloat(ToFloat<T> first, ToFloat<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusInt(ToDouble<T> first, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusLong(ToDouble<T> first, long second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the expression
     * and adds a constant to it.
     *
     * @param first   the first input expression
     * @param second  the second input constant
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusDouble(ToDouble<T> first, double second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusInt(ToDouble<T> first, ToInt<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusLong(ToDouble<T> first, ToLong<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an expression that takes the result of the two
     * expressions and add them together.
     *
     * @param first   the first input expression
     * @param second  the second input expression
     * @param <T>     the input type
     * @return        the new expression
     */
    public static <T> ToDouble<T> doublePlusDouble(ToDouble<T> first, ToDouble<T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Abstract base for a plus operation.
     *
     * @param <T>       the input entity type
     * @param <FIRST>   the first operand expression type
     * @param <SECOND>  the second operand expression type
     */
    abstract static class AbstractPlus<T, FIRST extends Expression<T>, SECOND extends Expression<T>> implements BinaryExpression<T, FIRST, SECOND> {

        final FIRST firstInner;

        final SECOND secondInner;

        AbstractPlus(FIRST first, SECOND second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = requireNonNull(second);
        }

        @Override
        public final FIRST first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final SECOND second() {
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

    /**
     * Abstract base for a plus operation that takes a {@code byte} as the
     * second operand.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the first operand expression type
     */
    abstract static class AbstractPlusByte<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Byte> {

        final INNER firstInner;

        final byte secondInner;

        AbstractPlusByte(INNER first, byte second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = second;
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Byte second() {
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

    /**
     * Abstract base for a plus operation that takes an {@code int} as the
     * second operand.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the first operand expression type
     */
    abstract static class AbstractPlusInt<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Integer> {

        final INNER firstInner;

        final int secondInner;

        AbstractPlusInt(INNER first, int second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = second;
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Integer second() {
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

    /**
     * Abstract base for a plus operation that takes a {@code long} as the
     * second operand.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the first operand expression type
     */
    abstract static class AbstractPlusLong<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Long> {

        final INNER firstInner;

        final long secondInner;

        AbstractPlusLong(INNER first, long second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = second;
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Long second() {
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

    /**
     * Abstract base for a plus operation that takes a {@code float} as the
     * second operand.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the first operand expression type
     */
    abstract static class AbstractPlusFloat<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Float> {

        final INNER firstInner;

        final float secondInner;

        AbstractPlusFloat(INNER first, float second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = second;
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Float second() {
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

    /**
     * Abstract base for a plus operation that takes a {@code double} as the
     * second operand.
     *
     * @param <T>      the input type
     * @param <INNER>  the first operand expression type
     */
    abstract static class AbstractPlusDouble<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Double> {

        final INNER firstInner;

        final double secondInner;

        AbstractPlusDouble(INNER first, double second) {
            this.firstInner = requireNonNull(first);
            this.secondInner = second;
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Double second() {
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

    /**
     * Utility classes should not be instantiated.
     */
    private PlusUtil() {
    }
}
