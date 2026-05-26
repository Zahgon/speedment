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
import com.speedment.runtime.compute.ToByte;
import com.speedment.runtime.compute.ToDouble;
import com.speedment.runtime.compute.ToFloat;
import com.speedment.runtime.compute.ToInt;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.UnaryExpression;
import java.util.Objects;

/**
 * Utility class for creating expressions that gives the sign ({@code 1},
 * {@code -1} or {@code 0}) depending on if the result of another expression is
 * positive, negative or {@code 0}.
 *
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class SignUtil {

    private static final byte NEGATIVE = -1;

    private static final byte POSITIVE = 1;

    private static final byte ZERO = 0;

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signBigDecimal(ToBigDecimal<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signDouble(ToDouble<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signFloat(ToFloat<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signLong(ToLong<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signInt(ToInt<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signShort(ToShort<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression that wraps another expression and returns
     * {@code -1} if its result is negative, {@code 1} if its result is positive
     * and {@code 0} if its result is equal to {@code 0}.
     *
     * @param expression  the expression to wrap
     * @param <T>  the input entity type
     * @return  sign of the result of the wrapped expression
     */
    public static <T> ToByte<T> signByte(ToByte<T> expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal base implementation for a sign-operation.
     *
     * @param <T>      the input entity type
     * @param <INNER>  the inner expression type
     */
    abstract static class AbstractSign<T, INNER extends Expression<T>> implements UnaryExpression<T, INNER>, ToByte<T> {

        final INNER inner;

        AbstractSign(INNER inner) {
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

    /**
     * Utility classes should not be instantiated.
     */
    private SignUtil() {
    }
}
