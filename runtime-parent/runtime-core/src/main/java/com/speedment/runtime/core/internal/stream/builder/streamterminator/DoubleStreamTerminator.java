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

import com.speedment.runtime.core.internal.stream.builder.pipeline.DoublePipeline;
import java.util.DoubleSummaryStatistics;
import java.util.OptionalDouble;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.*;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public interface DoubleStreamTerminator extends BaseStreamTerminator {

    default void forEach(DoublePipeline pipeline, DoubleConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void forEachOrdered(DoublePipeline pipeline, DoubleConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default double[] toArray(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default double reduce(DoublePipeline pipeline, double identity, DoubleBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble reduce(DoublePipeline pipeline, DoubleBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <R> R collect(DoublePipeline pipeline, Supplier<R> supplier, ObjDoubleConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default double sum(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble min(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble max(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long count(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble average(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default DoubleSummaryStatistics summaryStatistics(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean anyMatch(DoublePipeline pipeline, DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean allMatch(DoublePipeline pipeline, DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean noneMatch(DoublePipeline pipeline, DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble findFirst(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OptionalDouble findAny(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default PrimitiveIterator.OfDouble iterator(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Spliterator.OfDouble spliterator(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
