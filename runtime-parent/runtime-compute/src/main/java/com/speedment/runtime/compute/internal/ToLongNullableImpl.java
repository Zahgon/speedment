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

import com.speedment.runtime.compute.ToDoubleNullable;
import com.speedment.runtime.compute.ToLong;
import com.speedment.runtime.compute.ToLongNullable;
import com.speedment.runtime.compute.expression.NullableExpression;
import java.util.Objects;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.Predicate;
import static java.util.Objects.requireNonNull;

/**
 * @author Emil Forslund
 * @since  3.1.0
 */
public final class ToLongNullableImpl<T> implements NullableExpression<T, ToLong<T>>, ToLongNullable<T> {

    private final ToLong<T> original;

    private final Predicate<T> isNull;

    public ToLongNullableImpl(ToLong<T> original, Predicate<T> isNull) {
        this.original = requireNonNull(original);
        this.isNull = requireNonNull(isNull);
    }

    @Override
    public ToLong<T> inner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate<T> isNullPredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long apply(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long applyAsLong(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToLong<T> orThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToLong<T> orElseGet(ToLong<T> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToLong<T> orElse(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToDoubleNullable<T> mapToDoubleIfPresent(LongToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ToLongNullable<T> mapIfPresent(LongUnaryOperator mapper) {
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
