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

import com.speedment.runtime.core.internal.stream.builder.pipeline.IntPipeline;
import java.util.*;
import java.util.function.*;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public interface IntStreamTerminator extends BaseStreamTerminator {

    default void forEach(IntPipeline pipeline, IntConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void forEachOrdered(IntPipeline pipeline, IntConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int[] toArray(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int reduce(IntPipeline pipeline, int identity, IntBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalInt reduce(IntPipeline pipeline, IntBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <R> R collect(IntPipeline pipeline, Supplier<R> supplier, ObjIntConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int sum(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalInt min(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalInt max(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long count(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble average(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntSummaryStatistics summaryStatistics(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean anyMatch(IntPipeline pipeline, IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean allMatch(IntPipeline pipeline, IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean noneMatch(IntPipeline pipeline, IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalInt findFirst(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalInt findAny(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default PrimitiveIterator.OfInt iterator(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Spliterator.OfInt spliterator(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
