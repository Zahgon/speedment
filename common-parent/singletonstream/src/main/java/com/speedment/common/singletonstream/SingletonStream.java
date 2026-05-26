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
import com.speedment.common.singletonstream.internal.SingletonIterator;
import com.speedment.common.singletonstream.internal.SingletonSpliterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * An implementation of a Stream that takes exactly one element as its source.
 *
 * This implementation supports optimized implementations of most terminal
 * operations and a some number of intermediate operations.
 * <p>
 * With STRICT mode <code>true</code>, un-optimized intermediate operations just
 * returns a wrapped standard Stream implementation. With STRICT mode
 * <code>false</code>, most intermediate operation will be executed eagerly and
 * will return another optimized SingletonStream.
 *
 * For performance reasons, the Stream does not throw an IllegalStateOperation
 * if methods are called after a terminal operation has been called on the
 * Stream. This could be implemented using a boolean value set by each
 * terminating op. All other ops could then assert this flag.
 *
 * @author Per Minborg
 * @param <T> the type of the stream elements
 */
public final class SingletonStream<T> implements Stream<T> {

    private final T element;

    private boolean parallel;

    private boolean consumed;

    private List<Runnable> closeHandlers;

    private SingletonStream(T element) {
        this.element = element;
    }

    /**
     * Creates and returns an optimized sequential {@link Stream} implementation
     * with only a single element.
     *
     * @param element the single element
     * @param <T> the type of the stream elements
     * @return a singleton sequential stream
     */
    public static <T> SingletonStream<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns an optimized sequential {@link Stream} implementation
     * with only a single element if the element is non-null. if the element is
     * null, an empty Stream is returned.
     *
     * @param element the single element or null
     * @param <T> the type of the stream elements
     * @return a singleton sequential stream
     */
    public static <T> Stream<T> ofNullable(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> Stream<R> map(Function<? super T, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream mapToInt(ToIntFunction<? super T> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream mapToLong(ToLongFunction<? super T> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream mapToDouble(ToDoubleFunction<? super T> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> Stream<R> flatMap(Function<? super T, ? extends Stream<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream flatMapToInt(Function<? super T, ? extends IntStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream flatMapToLong(Function<? super T, ? extends LongStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream flatMapToDouble(Function<? super T, ? extends DoubleStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SingletonStream<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SingletonStream<T> sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SingletonStream<T> sorted(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> limit(long maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachOrdered(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <A> A[] toArray(IntFunction<A[]> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T reduce(T identity, BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> reduce(BinaryOperator<T> accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> U reduce(U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R collect(Supplier<R> supplier, BiConsumer<R, ? super T> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, A> R collect(Collector<? super T, A, R> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> min(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> max(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean anyMatch(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean allMatch(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean noneMatch(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> findFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> findAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<T> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SingletonStream<T> sequential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> parallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> unordered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> onClose(Runnable closeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Make the problem someone else's...
     *
     * @return A "real" Stream with the single element
     */
    private Stream<T> toStream() {
        final Stream<T> stream = Stream.of(element);
        return parallel ? stream.parallel() : stream;
    }

    private Optional<T> toOptional() {
        // if element is null, Optional will throw an NPE
        // just as the standard Stream implementation does.
        return Optional.of(element);
    }

    private static <T> Stream<T> empty() {
        return Stream.empty();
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
    public Stream<T> takeWhile(Predicate<? super T> predicate) {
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
    public Stream<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
