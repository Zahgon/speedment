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
package com.speedment.common.invariant;

import java.util.function.Function;
import static com.speedment.common.invariant.ConstantUtil.*;

/**
 * Utility class for checking invariants on {@code long}-values.
 *
 * @author Emil Forslund
 */
public final class LongRangeUtil {

    private LongRangeUtil() {
    }

    /**
     * Returns the given value if it is positive.
     *
     * @param val to check
     * @return the given value
     * @throws IllegalArgumentException if the given value is not positive
     */
    public static long requirePositive(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireNegative(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireZero(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireNonPositive(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireNonNegative(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireNonZero(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireEquals(long val, long otherVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireNotEquals(long val, long otherVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireInRange(long val, long first, long lastExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long requireInRangeClosed(long val, long first, long lastInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the given value if it is positive.
     *
     * @param <E> RuntimeException type
     * @param val to check
     * @param exceptionConstructor to use when throwing exception
     * @return the given value
     * @throws RuntimeException if the given value is not positive
     */
    public static <E extends RuntimeException> long requirePositive(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireNegative(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireZero(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireNonPositive(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireNonNegative(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireNonZero(long val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireEquals(long val, long otherVal, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireNotEquals(long val, long otherVal, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireInRange(long val, long first, long lastExclusive, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> long requireInRangeClosed(long val, long first, long lastInclusive, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
