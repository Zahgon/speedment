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
 * Utility class for checking invariants on {@code int}-values.
 *
 * @author Emil Forslund
 */
public final class IntRangeUtil {

    private IntRangeUtil() {
    }

    /**
     * Returns the given value if it is positive.
     *
     * @param val to check
     * @return the given value
     * @throws IllegalArgumentException if the given value is not positive
     */
    public static int requirePositive(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireNegative(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireZero(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireNonPositive(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireNonNegative(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireNonZero(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireEquals(int val, int otherVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireNotEquals(int val, int otherVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireInRange(int val, int first, int lastExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int requireInRangeClosed(int val, int first, int lastInclusive) {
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
    public static <E extends RuntimeException> int requirePositive(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireNegative(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireZero(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireNonPositive(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireNonNegative(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireNonZero(int val, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireEquals(int val, int otherVal, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireNotEquals(int val, int otherVal, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireInRange(int val, int first, int lastExclusive, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends RuntimeException> int requireInRangeClosed(int val, int first, int lastInclusive, Function<String, E> exceptionConstructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
