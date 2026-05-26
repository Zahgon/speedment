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

import com.speedment.runtime.core.stream.java9.Java9DoubleStreamAdditions;
import com.speedment.runtime.core.stream.java9.Java9StreamUtil;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * @author pemi
 */
final class AutoClosingDoubleStream extends AbstractAutoClosingStream<Double, DoubleStream> implements DoubleStream, Java9DoubleStreamAdditions {

    AutoClosingDoubleStream(final DoubleStream stream, final boolean allowStreamIteratorAndSpliterator) {
        super(stream, allowStreamIteratorAndSpliterator);
    }

    @Override
    public DoubleStream filter(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream map(DoubleUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Stream<U> mapToObj(DoubleFunction<? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream mapToInt(DoubleToIntFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongStream mapToLong(DoubleToLongFunction mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream flatMap(DoubleFunction<? extends DoubleStream> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream peek(DoubleConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream limit(long maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream takeWhile​(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream dropWhile(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEach(DoubleConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachOrdered(DoubleConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double reduce(double identity, DoubleBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble reduce(DoubleBinaryOperator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R collect(Supplier<R> supplier, ObjDoubleConsumer<R> accumulator, BiConsumer<R, R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble max() {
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
    public DoubleSummaryStatistics summaryStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean anyMatch(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean allMatch(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean noneMatch(DoublePredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble findFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalDouble findAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Double> boxed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream sequential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream parallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveIterator.OfDouble iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator.OfDouble spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream unordered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleStream onClose(Runnable closeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
