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
package com.speedment.runtime.compute;

import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.ExpressionType;
import com.speedment.runtime.compute.expression.Expressions;
import com.speedment.runtime.compute.internal.expression.CastUtil;
import com.speedment.runtime.compute.internal.expression.ComposedUtil;
import com.speedment.runtime.compute.internal.expression.MapperUtil;
import com.speedment.runtime.compute.trait.*;
import java.util.function.Function;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ToLongFunction;

/**
 * Expression that given an entity returns a {@code long} value. This expression
 * can be implemented using a lambda, or it can be a result of another
 * operation. It has additional methods for operating on it.
 *
 * @param <T> type to extract from
 *
 * @see ToLongFunction
 *
 * @author Emil Forslund
 * @since 3.1.0
 */
@FunctionalInterface
public interface ToLong<T> extends Expression<T>, ToLongFunction<T>, HasAsDouble<T>, HasAsInt<T>, HasAsLong<T>, HasAbs<ToLong<T>>, HasSign<ToByte<T>>, HasSqrt<ToDouble<T>>, HasNegate<ToLong<T>>, HasPow<T>, HasPlus<T>, HasMinus<T>, HasMultiply<T>, HasDivide<T>, HasMap<T, LongUnaryOperator, ToLong<T>>, HasMapToDouble<T, LongToDoubleFunction>, HasHash<T>, HasCompare<T>, HasCompose<T> {

    /**
     * Returns a typed {@code ToLong<T>} using the provided {@code lambda}.
     *
     * @param <T> type to extract from
     * @param lambda to convert
     * @return a typed {@code ToLong<T>} using the provided {@code lambda}
     *
     * @throws NullPointerException if the provided {@code lambda} is
     * {@code null}
     */
    static <T> ToLong<T> of(ToLongFunction<T> lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    long applyAsLong(T object);

    @Override
    default ExpressionType expressionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> asDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToInt<T> asInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> asLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> mapToDouble(LongToDoubleFunction operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> map(LongUnaryOperator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByte<T> sign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> pow(int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> pow(double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> pow(ToInt<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> pow(ToDouble<T> power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> plus(ToLong<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> plus(double other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> plus(ToDouble<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> minus(ToLong<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> minus(double other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> minus(ToDouble<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> multiply(ToLong<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> multiply(double other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> multiply(ToDouble<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(int divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(ToInt<T> divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(long divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(ToLong<T> divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(double divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> divide(ToDouble<T> divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> negate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default long hash(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int compare(T first, T second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <V> ToLongNullable<V> compose(Function<? super V, ? extends T> before) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
