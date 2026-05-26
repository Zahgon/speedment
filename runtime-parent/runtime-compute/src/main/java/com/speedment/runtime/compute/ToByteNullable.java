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

import com.speedment.common.function.ByteToDoubleFunction;
import com.speedment.common.function.ByteUnaryOperator;
import com.speedment.common.function.ToByteFunction;
import com.speedment.runtime.compute.expression.Expression;
import com.speedment.runtime.compute.expression.ExpressionType;
import com.speedment.runtime.compute.expression.Expressions;
import com.speedment.runtime.compute.internal.expression.ComposedUtil;
import com.speedment.runtime.compute.internal.expression.OrElseGetUtil;
import com.speedment.runtime.compute.internal.expression.OrElseThrowUtil;
import com.speedment.runtime.compute.internal.expression.OrElseUtil;
import com.speedment.runtime.compute.trait.*;
import java.util.function.Function;

/**
 * Expression that given an entity returns a {@code byte} value, or
 * {@code null}. This expression can be implemented using a lambda, or it can be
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
public interface ToByteNullable<T> extends Expression<T>, ToByteFunction<T>, ToNullable<T, Byte, ToByte<T>>, HasAbs<ToByteNullable<T>>, HasSign<ToByteNullable<T>>, HasSqrt<ToDoubleNullable<T>>, HasNegate<ToByteNullable<T>>, HasMapToDoubleIfPresent<T, ByteToDoubleFunction>, HasMapIfPresent<T, ByteUnaryOperator, ToByteNullable<T>>, HasHash<T>, HasCompare<T>, HasCompose<T> {

    /**
     * Returns a typed {@code ToByteNullable<T>} using the provided
     * {@code lambda}.
     *
     * @param <T> type to extract from
     * @param lambda to convert
     * @return a typed {@code ToByteNullable<T>} using the provided
     * {@code lambda}
     *
     * @throws NullPointerException if the provided {@code lambda} is
     * {@code null}
     */
    static <T> ToByteNullable<T> of(Function<T, Byte> lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ExpressionType expressionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default byte applyAsByte(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByte<T> orThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByte<T> orElseGet(ToByte<T> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByte<T> orElse(Byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByteNullable<T> abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByteNullable<T> negate() {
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
    default ToDoubleNullable<T> mapToDoubleIfPresent(ByteToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ToByteNullable<T> mapIfPresent(ByteUnaryOperator mapper) {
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
    default <V> ToByteNullable<V> compose(Function<? super V, ? extends T> before) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
