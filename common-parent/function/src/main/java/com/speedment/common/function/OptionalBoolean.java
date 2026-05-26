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
package com.speedment.common.function;

import java.util.NoSuchElementException;
import java.util.function.Supplier;
import static java.util.Objects.requireNonNull;

/**
 * An {@code Optional} specialized for primitive boolean values.
 *
 * @author  Emil Forslund
 * @since   1.0.0
 */
public enum OptionalBoolean {

    FALSE {

        @Override
        public <T extends Throwable> boolean orElseThrow(Supplier<T> thrower) throws T {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void ifPresent(BooleanConsumer consumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    , TRUE {

        @Override
        public <T extends Throwable> boolean orElseThrow(Supplier<T> thrower) throws T {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void ifPresent(BooleanConsumer consumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    , EMPTY {

        @Override
        public <T extends Throwable> boolean orElseThrow(Supplier<T> thrower) throws T {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void ifPresent(BooleanConsumer consumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    public static OptionalBoolean empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OptionalBoolean of(boolean bool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OptionalBoolean ofNullable(Boolean bool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, and the value matches the given predicate,
     * return a {@code BooleanOptional} describing the value, otherwise return an
     * empty {@code BooleanOptional}.
     *
     * @param predicate a predicate to apply to the value, if present
     * @return a {@code BooleanOptional} describing the value of this {@code BooleanOptional}
     * if a value is present and the value matches the given predicate,
     * otherwise an empty {@code BooleanOptional}
     * @throws NullPointerException if the predicate is null
     */
    public OptionalBoolean filter(BooleanPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getAsBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean orElse(boolean ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract <T extends Throwable> boolean orElseThrow(Supplier<T> thrower) throws T;

    public abstract boolean isPresent();

    public abstract void ifPresent(BooleanConsumer consumer);
}
