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
package com.speedment.runtime.core.internal.stream.builder;

import com.speedment.runtime.core.internal.stream.builder.action.ints.*;
import com.speedment.runtime.core.internal.stream.builder.pipeline.IntPipeline;
import com.speedment.runtime.core.internal.stream.builder.pipeline.PipelineImpl;
import com.speedment.runtime.core.internal.stream.builder.streamterminator.StreamTerminator;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import static java.util.Objects.requireNonNull;
import com.speedment.runtime.core.stream.java9.Java9IntStreamAdditions;

/**
 * @author pemi
 */
public final class IntStreamBuilder extends AbstractStreamBuilder<IntStreamBuilder, IntPipeline> implements IntStream, Java9IntStreamAdditions {

    IntStreamBuilder(final PipelineImpl<?> pipeline, final StreamTerminator streamTerminator, Set<BaseStream<?, ?>> streamSet) {
        super(pipeline, streamTerminator, streamSet);
        // Add this new stream to the streamSet so it may be closed later
        streamSet.add(this);
    }

    public IntStreamBuilder(final PipelineImpl<?> pipeline, final StreamTerminator streamTerminator) {
        this(pipeline, streamTerminator, newStreamSet());
    }

    @Override
    public IntStream filter(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream map(IntUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Stream<U> mapToObj(IntFunction<? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream mapToLong(IntToLongFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream mapToDouble(IntToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream flatMap(IntFunction<? extends IntStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream peek(IntConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream limit(long maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream asLongStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream asDoubleStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Integer> boxed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream takeWhile(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream dropWhile(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public void forEach(IntConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public void forEachOrdered(IntConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public int[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public int reduce(int identity, IntBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalInt reduce(IntBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public <R> R collect(Supplier<R> supplier, ObjIntConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public int sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalInt min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalInt max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalDouble average() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public IntSummaryStatistics summaryStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public boolean anyMatch(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public boolean allMatch(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public boolean noneMatch(IntPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalInt findFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline and
     * closes the stream automatically when a terminal operation is performed.
     */
    @Override
    public OptionalInt findAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline.
     * <p>
     * If you call this method, you <em>must</em> ensure to call the stream's
     * {@link #close() } method or else resources may not be released properly.
     *
     * @return iterator
     */
    @Override
    public PrimitiveIterator.OfInt iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>
     * N.B. This method may short-circuit operations in the Stream pipeline.
     * <p>
     * If you call this method, you <em>must</em> ensure to call the stream's
     * {@link #close() } method or else resources may not be released properly.
     */
    @Override
    public Spliterator.OfInt spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
