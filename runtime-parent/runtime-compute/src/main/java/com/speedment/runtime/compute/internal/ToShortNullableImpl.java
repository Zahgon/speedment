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
package com.speedment.runtime.compute.internal;

import com.speedment.common.function.ShortToDoubleFunction;
import com.speedment.common.function.ShortUnaryOperator;
import com.speedment.runtime.compute.ToDoubleNullable;
import com.speedment.runtime.compute.ToShort;
import com.speedment.runtime.compute.ToShortNullable;
import com.speedment.runtime.compute.expression.NullableExpression;
import java.util.Objects;
import java.util.function.Predicate;
import static java.util.Objects.requireNonNull;

/**
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class ToShortNullableImpl<T> implements NullableExpression<T, ToShort<T>>, ToShortNullable<T> {

    private final ToShort<T> original;

    private final Predicate<T> isNull;

    public ToShortNullableImpl(ToShort<T> original, Predicate<T> isNull) {
        this.original = requireNonNull(original);
        this.isNull = requireNonNull(isNull);
    }

    @Override
    public ToShort<T> inner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate<T> isNullPredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Short apply(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short applyAsShort(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToShort<T> orThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToShort<T> orElseGet(ToShort<T> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToShort<T> orElse(Short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToDoubleNullable<T> mapToDoubleIfPresent(ShortToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToShortNullable<T> mapIfPresent(ShortUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long hash(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(T first, T second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNotNull(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
