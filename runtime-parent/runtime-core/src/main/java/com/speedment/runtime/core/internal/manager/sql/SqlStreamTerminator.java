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
package com.speedment.runtime.core.internal.manager.sql;

import static java.util.Objects.requireNonNull;
import com.speedment.runtime.core.component.sql.SqlStreamOptimizer;
import com.speedment.runtime.core.component.sql.SqlStreamOptimizerComponent;
import com.speedment.runtime.core.component.sql.SqlStreamOptimizerInfo;
import com.speedment.runtime.core.internal.component.sql.SqlTracer;
import com.speedment.runtime.core.component.sql.override.SqlStreamTerminatorComponent;
import com.speedment.runtime.core.db.AsynchronousQueryResult;
import com.speedment.runtime.core.internal.stream.builder.pipeline.DoublePipeline;
import com.speedment.runtime.core.internal.stream.builder.pipeline.IntPipeline;
import com.speedment.runtime.core.internal.stream.builder.pipeline.LongPipeline;
import com.speedment.runtime.core.internal.stream.builder.pipeline.ReferencePipeline;
import com.speedment.runtime.core.internal.stream.builder.streamterminator.StreamTerminator;
import com.speedment.runtime.core.stream.Pipeline;
import com.speedment.runtime.core.util.StreamComposition;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Optional;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collector;

/**
 * A class that will terminate ENTITY streams. ENTITY is the original type.
 *
 * Type T is the final type after stream mappings.
 *
 * @author pemi
 * @param <ENTITY> the entity type of the original stream, e.g. hares.stream()
 * is of type Hare
 */
public final class SqlStreamTerminator<ENTITY> implements StreamTerminator {

    private static final String UNSUPPORTED_DUE_TO_CLOSE = "This method has been disabled for this Stream type " + "because improper use will lead to resources not being freed up. " + "We regret any inconvenience caused by this. " + "If you want to concatenate two or more stream, please use the " + StreamComposition.class.getName() + "#concatAndAutoClose() method instead." + "Note: If you want to enable this functionality, please use the .withAllowStreamIteratorAndSpliterator() application builder " + "method. Be aware though, you are then responsible for closing the stream implicitly after use, ALWAYS";

    private final SqlStreamTerminatorComponent sqlStreamTerminatorComponent;

    private final SqlStreamOptimizerComponent sqlStreamOptimizerComponent;

    private final SqlTracer sqlTracer;

    private final SqlStreamOptimizerInfo<ENTITY> info;

    private final AsynchronousQueryResult<ENTITY> asynchronousQueryResult;

    private final boolean allowIteratorAndSpliterator;

    public SqlStreamTerminator(final SqlStreamOptimizerInfo<ENTITY> info, final AsynchronousQueryResult<ENTITY> asynchronousQueryResult, final SqlStreamOptimizerComponent sqlStreamOptimizerComponent, final SqlStreamTerminatorComponent sqlStreamTerminatorComponent, final SqlTracer sqlTracer, final boolean allowIteratorAndSpliterator) {
        this.info = requireNonNull(info);
        this.asynchronousQueryResult = requireNonNull(asynchronousQueryResult);
        this.sqlStreamOptimizerComponent = requireNonNull(sqlStreamOptimizerComponent);
        this.sqlStreamTerminatorComponent = requireNonNull(sqlStreamTerminatorComponent);
        this.sqlTracer = sqlTracer;
        this.allowIteratorAndSpliterator = allowIteratorAndSpliterator;
    }

    //Todo: Remove this and split up responsibility
    public AsynchronousQueryResult<ENTITY> getAsynchronousQueryResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <P extends Pipeline> P optimize(final P initialPipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <P extends Pipeline> P attachTraceData(final P initialPipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String attachTraceData(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void forEach(ReferencePipeline<T> pipeline, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void forEachOrdered(ReferencePipeline<T> pipeline, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Object[] toArray(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, A> A[] toArray(ReferencePipeline<T> pipeline, IntFunction<A[]> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T reduce(ReferencePipeline<T> pipeline, T identity, BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, U> U reduce(ReferencePipeline<T> pipeline, U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> reduce(ReferencePipeline<T> pipeline, BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, R> R collect(ReferencePipeline<T> pipeline, Supplier<R> supplier, BiConsumer<R, ? super T> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, R, A> R collect(ReferencePipeline<T> pipeline, Collector<? super T, A, R> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> min(ReferencePipeline<T> pipeline, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> max(ReferencePipeline<T> pipeline, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> long count(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> boolean anyMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> boolean allMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> boolean noneMatch(ReferencePipeline<T> pipeline, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> findAny(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> findFirst(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Iterator<T> iterator(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Spliterator<T> spliterator(ReferencePipeline<T> pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////// double
    @Override
    public long count(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveIterator.OfDouble iterator(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator.OfDouble spliterator(DoublePipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////// int
    @Override
    public long count(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveIterator.OfInt iterator(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator.OfInt spliterator(IntPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////// long
    @Override
    public long count(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveIterator.OfLong iterator(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator.OfLong spliterator(LongPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
