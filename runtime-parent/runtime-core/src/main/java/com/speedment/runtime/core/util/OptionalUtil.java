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
package com.speedment.runtime.core.util;

import com.speedment.common.function.OptionalBoolean;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/**
 * A utility class for converting optional types to their boxed equivalents.
 *
 * @author  Emil Forslund
 * @author  Simon Jonasson
 */
public final class OptionalUtil {

    private OptionalUtil() {
    }

    /**
     * If the specified object is an {@code Optional}, the inner value will be
     * returned. Otherwise, the object is returned directly.
     *
     * @param potentiallyOptional  the object that might be an {@code Optional}
     * @return                     the object or its inner value
     */
    public static Object unwrap(Object potentiallyOptional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the inner value of the {@code Optional} unless the optional
     * is {@code null}, in which case {@code null} is returned.
     *
     * @param <T>       the inner type
     * @param optional  the optional
     * @return          the inner value or {@code null}
     */
    public static <T> T unwrap(@SuppressWarnings("OptionalUsedAsFieldOrParameterType") Optional<T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert an optional value to a boxed one. If the inner value is
     * empty, {@code null} will be returned.
     *
     * @param optional  the optional value (or null)
     * @return          the inner value or {@code null}
     */
    public static Integer unwrap(@SuppressWarnings("OptionalUsedAsFieldOrParameterType") OptionalInt optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert an optional value to a boxed one. If the inner value is
     * empty, {@code null} will be returned.
     *
     * @param optional  the optional value (or null)
     * @return          the inner value or {@code null}
     */
    public static Boolean unwrap(OptionalBoolean optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert an optional value to a boxed one. If the inner value is
     * empty, {@code null} will be returned.
     *
     * @param optional  the optional value (or null)
     * @return          the inner value or {@code null}
     */
    public static Long unwrap(@SuppressWarnings("OptionalUsedAsFieldOrParameterType") OptionalLong optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert an optional value to a boxed one. If the inner value is
     * empty, {@code null} will be returned.
     *
     * @param optional  the optional value (or null)
     * @return          the inner value or {@code null}
     */
    public static Double unwrap(@SuppressWarnings("OptionalUsedAsFieldOrParameterType") OptionalDouble optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the specified nullable value in an {@code OptionalLong}.
     *
     * @param l  the value
     * @return   the wrapped optional
     */
    public static OptionalLong ofNullable(Long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the specified nullable value in an {@code OptionalInteger}.
     *
     * @param i  the value
     * @return   the wrapped optional
     */
    public static OptionalInt ofNullable(Integer i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the specified nullable value in an {@code OptionalDouble}.
     *
     * @param d  the value
     * @return   the wrapped optional
     */
    public static OptionalDouble ofNullable(Double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the specified nullable value in an {@code OptionalBoolean}.
     *
     * @param b  the value
     * @return   the wrapped optional
     */
    public static OptionalBoolean ofNullable(Boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the specified value into an optional unless it is {@code null},
     * in which case an empty optional is returned.
     *
     * @param value  the value (or null)
     * @return       the wrapped optional
     */
    public static OptionalLong parseLong(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the specified value into an optional unless it is {@code null},
     * in which case an empty optional is returned.
     *
     * @param value  the value (or null)
     * @return       the wrapped optional
     */
    public static OptionalInt parseInt(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the specified value into an optional unless it is {@code null},
     * in which case an empty optional is returned.
     *
     * @param value  the value (or null)
     * @return       the wrapped optional
     */
    public static OptionalDouble parseDouble(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the specified value into an optional unless it is {@code null},
     * in which case an empty optional is returned.
     *
     * @param value  the value (or null)
     * @return       the wrapped optional
     */
    public static OptionalBoolean parseBoolean(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
