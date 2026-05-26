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
package com.speedment.runtime.core.internal.stream.builder.streamterminator;

import com.speedment.runtime.core.internal.stream.builder.pipeline.ReferencePipeline;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.*;
import java.util.stream.Collector;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public interface ReferenceStreamTerminator extends BaseStreamTerminator {

    default <T> void forEach(ReferencePipeline<T> pipeline, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> void forEachOrdered(ReferencePipeline<T> pipeline, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Object[] toArray(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T, A> A[] toArray(ReferencePipeline<T> pipeline, IntFunction<A[]> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> T reduce(ReferencePipeline<T> pipeline, T identity, BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Optional<T> reduce(ReferencePipeline<T> pipeline, BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T, U> U reduce(ReferencePipeline<T> pipeline, U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T, R> R collect(ReferencePipeline<T> pipeline, Supplier<R> supplier, BiConsumer<R, ? super T> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T, R, A> R collect(ReferencePipeline<T> pipeline, Collector<? super T, A, R> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Optional<T> min(ReferencePipeline<T> pipeline, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Optional<T> max(ReferencePipeline<T> pipeline, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> long count(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> boolean anyMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> boolean allMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> boolean noneMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Optional<T> findFirst(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Optional<T> findAny(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Iterator<T> iterator(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Spliterator<T> spliterator(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
