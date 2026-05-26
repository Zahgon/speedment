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
package com.speedment.runtime.core.internal.stream.autoclose;

import com.speedment.runtime.core.stream.java9.Java9LongStreamAdditions;
import com.speedment.runtime.core.stream.java9.Java9StreamUtil;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * @author pemi
 */
final class AutoClosingLongStream extends AbstractAutoClosingStream<Long, LongStream> implements LongStream, Java9LongStreamAdditions {

    AutoClosingLongStream(final LongStream stream, final boolean allowStreamIteratorAndSpliterator) {
        super(stream, allowStreamIteratorAndSpliterator);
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
    public LongStream takeWhile​(LongPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream dropWhile​(LongPredicate predicate) {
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
}
