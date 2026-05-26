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
package com.speedment.tool.config.internal.util;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Stream;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toList;

/**
 * @author Per Minborg
 * @since  3.0.0
 */
public final class ImmutableListUtil {

    private ImmutableListUtil() {
    }

    public static <E> List<E> of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> List<E> of(E element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Creating a Stream of an array is safe.
    @SafeVarargs
    @SuppressWarnings({ "unchecked", "varargs" })
    public static <E> List<E> of(E... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> List<E> of(Collection<E> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> List<E> concat(Collection<E> elements, E additionalElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> List<E> concat(Collection<E> left, Collection<E> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> Collector<T, ?, List<T>> toImmutableList() {
        return collectingAndThen(toList(), Collections::unmodifiableList);
    }
}
