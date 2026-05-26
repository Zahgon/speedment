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

import com.speedment.common.function.FloatToDoubleFunction;
import com.speedment.common.function.FloatUnaryOperator;
import com.speedment.common.function.ToFloatFunction;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.ExpressionType;
import com.speedment.runtime.compute.expression.Expressions;
import com.speedment.runtime.compute.internal.expression.CastUtil;
import com.speedment.runtime.compute.internal.expression.ComposedUtil;
import com.speedment.runtime.compute.internal.expression.MapperUtil;
import com.speedment.runtime.compute.trait.*;
import java.util.function.Function;

/**
 * Expression that given an entity returns a {@code float} value. This
 * expression can be implemented using a lambda, or it can be a result of
 * another operation. It has additional methods for operating on it.
 *
 * @param <T> type to extract from
 *
 * @see ToFloatFunction
 *
 * @author Emil Forslund
 * @since 3.1.0
 */
@FunctionalInterface
public interface ToFloat<T> extends Expression<T>, ToFloatFunction<T>, HasAsDouble<T>, HasAsInt<T>, HasAsLong<T>, HasAbs<ToFloat<T>>, HasSign<ToByte<T>>, HasSqrt<ToDouble<T>>, HasNegate<ToFloat<T>>, HasPow<T>, HasPlus<T>, HasMinus<T>, HasMultiply<T>, HasDivide<T>, HasMap<T, FloatUnaryOperator, ToFloat<T>>, HasMapToDouble<T, FloatToDoubleFunction>, HasHash<T>, HasCompare<T>, HasCompose<T> {

    /**
     * Returns a typed {@code ToFloat<T>} using the provided {@code lambda}.
     *
     * @param <T> type to extract from
     * @param lambda to convert
     * @return a typed {@code ToFloat<T>} using the provided {@code lambda}
     *
     * @throws NullPointerException if the provided {@code lambda} is
     * {@code null}
     */
    static <T> ToFloat<T> of(ToFloatFunction<T> lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    float applyAsFloat(T object);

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
    default ToDouble<T> mapToDouble(FloatToDoubleFunction operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> map(FloatUnaryOperator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> abs() {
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
    default ToFloat<T> negate() {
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
    default ToFloat<T> plus(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> plus(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> plus(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> plus(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> plus(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> plus(ToLong<T> other) {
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
    default ToFloat<T> minus(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> minus(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> minus(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> minus(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> minus(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> minus(ToLong<T> other) {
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
    default ToFloat<T> multiply(byte other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> multiply(ToByte<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> multiply(int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToFloat<T> multiply(ToInt<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> multiply(long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDouble<T> multiply(ToLong<T> other) {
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
    default long hash(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int compare(T first, T second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <V> ToFloatNullable<V> compose(Function<? super V, ? extends T> before) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
