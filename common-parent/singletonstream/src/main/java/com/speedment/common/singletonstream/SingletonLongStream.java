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
package com.speedment.common.singletonstream;

import static com.speedment.common.singletonstream.internal.SingletonUtil.MESSAGE_STREAM_CONSUMED;
import static com.speedment.common.singletonstream.internal.SingletonUtil.STRICT;
import static java.util.Objects.requireNonNull;
import com.speedment.common.singletonstream.internal.SingletonPrimitiveIteratorOfLong;
import com.speedment.common.singletonstream.internal.SingletonPrimitiveSpliteratorOfLong;
import java.util.ArrayList;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * An implementation of a LongStream that takes exactly one element as its
 * source.
 *
 * This implementation supports optimized implementations of most terminal
 * operations and a some number of intermediate operations. Un-optimized
 * operations just returns a wrapped standard LongStream implementation.
 *
 * For performance reasons, the LongStream does not throw an
 * IllegalStateOperation if methods are called after a terminal operation has
 * been called on the Stream. This could be implemented using a boolean value
 * set by each terminating op. All other ops could then assert this flag.
 *
 * @author Per Minborg
 * @since  1.0.0
 */
public class SingletonLongStream implements LongStream {

    private final long element;

    private boolean parallel;

    private boolean consumed;

    private List<Runnable> closeHandlers;

    private SingletonLongStream(long element) {
        this.element = element;
    }

    public static LongStream of(long element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream filter(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream map(LongUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Stream<U> mapToObj(LongFunction<? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream mapToInt(LongToIntFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream mapToDouble(LongToDoubleFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream flatMap(LongFunction<? extends LongStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream peek(LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream limit(long maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEach(LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachOrdered(LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long reduce(long identity, LongBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalLong reduce(LongBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R collect(Supplier<R> supplier, ObjLongConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalLong min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalLong max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble average() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongSummaryStatistics summaryStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean anyMatch(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean allMatch(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean noneMatch(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalLong findFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalLong findAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream asDoubleStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Long> boxed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream sequential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream parallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveIterator.OfLong iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator.OfLong spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream unordered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream onClose(Runnable closeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LongStream toStream() {
        final LongStream stream = LongStream.of(this.element);
        return parallel ? stream.parallel() : stream;
    }

    private OptionalLong toOptional() {
        // if element is null, Optional will throw an NPE
        // just as the standard Stream implementation does.
        return OptionalLong.of(element);
    }

    private static LongStream empty() {
        return LongStream.empty();
    }

    private void checkConsumed() {
        checkConsumed(true);
    }

    private void checkConsumed(boolean setConsumed) {
        if (consumed) {
            throw new IllegalStateException(MESSAGE_STREAM_CONSUMED);
        }
        if (setConsumed) {
            consumed = true;
        }
    }

    // Java 9 Stream features
    /**
     * Returns, if this stream is ordered, a stream consisting of the longest
     * prefix of elements taken from this stream that match the given predicate.
     *
     * @param predicate - a non-interfering, stateless predicate to apply to
     * elements to determine the longest prefix of elements.
     * @return the new stream
     */
    public LongStream takeWhile(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns, if this stream is ordered, a stream consisting of the remaining
     * elements of this stream after dropping the longest prefix of elements
     * that match the given predicate. Otherwise returns, if this stream is
     * unordered, a stream consisting of the remaining elements of this stream
     * after dropping a subset of elements that match the given predicate.
     *
     * @param predicate - a non-interfering, stateless predicate to apply to
     * elements to determine the longest prefix of elements.
     *
     * @return new new stream
     */
    public LongStream dropWhile(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
