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

import com.speedment.runtime.core.internal.stream.builder.pipeline.LongPipeline;
import java.util.*;
import java.util.function.*;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public interface LongStreamTerminator extends BaseStreamTerminator {

    default void forEach(LongPipeline pipeline, LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void forEachOrdered(LongPipeline pipeline, LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long[] toArray(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long reduce(LongPipeline pipeline, long identity, LongBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalLong reduce(LongPipeline pipeline, LongBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <R> R collect(LongPipeline pipeline, Supplier<R> supplier, ObjLongConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long sum(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalLong min(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalLong max(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long count(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble average(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default LongSummaryStatistics summaryStatistics(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean anyMatch(LongPipeline pipeline, LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean allMatch(LongPipeline pipeline, LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean noneMatch(LongPipeline pipeline, LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalLong findFirst(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalLong findAny(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default PrimitiveIterator.OfLong iterator(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Spliterator.OfLong spliterator(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
