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
import com.speedment.runtime.compute.internal.expression.ComposedUtil;
import com.speedment.runtime.compute.internal.expression.OrElseGetUtil;
import com.speedment.runtime.compute.internal.expression.OrElseThrowUtil;
import com.speedment.runtime.compute.internal.expression.OrElseUtil;
import com.speedment.runtime.compute.trait.*;
import java.util.function.Function;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ToLongFunction;
import static java.util.Objects.requireNonNull;

/**
 * Expression that given an entity returns a {@code long} value, or
 * {@code null}. This expression can be implemented using a lamda, or it can be
 * a result of another operation. It has additional methods for operating on it.
 *
 * @param <T> type to extract from
 *
 * @see Function
 *
 * @author Emil Forslund
 * @since 3.1.0
 */
@FunctionalInterface
public interface ToLongNullable<T> extends Expression<T>, ToNullable<T, Long, ToLong<T>>, ToLongFunction<T>, HasAbs<ToLongNullable<T>>, HasSign<ToByteNullable<T>>, HasSqrt<ToDoubleNullable<T>>, HasNegate<ToLongNullable<T>>, HasMapToDoubleIfPresent<T, LongToDoubleFunction>, HasMapIfPresent<T, LongUnaryOperator, ToLongNullable<T>>, HasHash<T>, HasCompare<T>, HasCompose<T> {

    /**
     * Returns a typed {@code ToLongNullable<T>} using the provided
     * {@code lambda}.
     *
     * @param <T> type to extract from
     * @param lambda to convert
     * @return a typed {@code ToLongNullable<T>} using the provided
     * {@code lambda}
     *
     * @throws NullPointerException if the provided {@code lambda} is
     * {@code null}
     */
    // Note that Function<T, Long> is not the same as ToLongFunction<T>
    // since the former returns Long and the later long
    static <T> ToLongNullable<T> of(Function<T, Long> lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ExpressionType expressionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default long applyAsLong(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> orThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> orElseGet(ToLong<T> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLong<T> orElse(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLongNullable<T> abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLongNullable<T> negate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByteNullable<T> sign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDoubleNullable<T> sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToDoubleNullable<T> mapToDoubleIfPresent(LongToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToLongNullable<T> mapIfPresent(LongUnaryOperator mapper) {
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
