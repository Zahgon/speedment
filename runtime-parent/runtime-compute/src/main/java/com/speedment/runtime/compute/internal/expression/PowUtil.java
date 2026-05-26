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
 * Utility class for creating expressions that takes the value of another
 * expression and raises it to a particular power.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class PowUtil {

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToByte                                 //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> bytePowInt(ToByte<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> bytePowDouble(ToByte<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> bytePowInt(ToByte<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> bytePowDouble(ToByte<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToShort                                //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> shortPowInt(ToShort<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> shortPowDouble(ToShort<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> shortPowInt(ToShort<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> shortPowDouble(ToShort<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToInt                                  //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> intPowInt(ToInt<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> intPowDouble(ToInt<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> intPowInt(ToInt<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> intPowDouble(ToInt<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToLong                                 //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> longPowInt(ToLong<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> longPowDouble(ToLong<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> longPowInt(ToLong<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> longPowDouble(ToLong<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToFloat                                //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> floatPowInt(ToFloat<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> floatPowDouble(ToFloat<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> floatPowInt(ToFloat<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> floatPowDouble(ToFloat<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                 ToDouble                                //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> doublePowInt(ToDouble<T> expression, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> doublePowDouble(ToDouble<T> expression, double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> doublePowInt(ToDouble<T> expression, ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that gives the value of the specified expression,
     * raised to the specified power.
     *
     * @param expression  the expression to raise
     * @param power       the power to raise it to
     * @param <T>         the type of the input
     * @return            the new expression
     */
    public static <T> ToDouble<T> doublePowDouble(ToDouble<T> expression, ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                          Internal Base Classes                         //
    ////////////////////////////////////////////////////////////////////////////
    /**
     * Abstract base implementation of a power expression.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    abstract static class IntPower<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Integer>, ToDouble<T> {

        final INNER inner;

        final int power;

        IntPower(INNER inner, int power) {
            this.inner = requireNonNull(inner);
            this.power = power;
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
     * Abstract base implementation of a power expression.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    abstract static class DoublePower<T, INNER extends Expression<T>> implements BinaryObjExpression<T, INNER, Double>, ToDouble<T> {

        final INNER inner;

        final double power;

        DoublePower(INNER inner, double power) {
            this.inner = requireNonNull(inner);
            this.power = power;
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
     * Abstract base implementation of a power expression.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    abstract static class ToIntPower<T, INNER extends Expression<T>> implements BinaryExpression<T, INNER, ToInt<T>>, ToDouble<T> {

        final INNER inner;

        final ToInt<T> power;

        ToIntPower(INNER inner, ToInt<T> power) {
            this.inner = requireNonNull(inner);
            this.power = requireNonNull(power);
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final ToInt<T> second() {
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
     * Abstract base implementation of a power expression.
     *
     * @param <T>      the input type
     * @param <INNER>  the inner expression type
     */
    abstract static class ToDoublePower<T, INNER extends Expression<T>> implements BinaryExpression<T, INNER, ToDouble<T>>, ToDouble<T> {

        final INNER inner;

        final ToDouble<T> power;

        ToDoublePower(INNER inner, ToDouble<T> power) {
            this.inner = requireNonNull(inner);
            this.power = requireNonNull(power);
        }

        @Override
        public final INNER first() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final ToDouble<T> second() {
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
    private PowUtil() {
    }
}
