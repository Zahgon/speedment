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
package com.speedment.runtime.core.internal.stream.builder.pipeline;

import com.speedment.runtime.core.stream.Pipeline;
import com.speedment.runtime.core.stream.action.Action;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import static java.util.Objects.requireNonNull;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.*;

/**
 * @author pemi
 * @param <E> The type element that the last PipelineImpl holds
 */
public final class PipelineImpl<E> implements Pipeline, ReferencePipeline<E>, IntPipeline, LongPipeline, DoublePipeline {

    private final LinkedList<Action<?, ?>> list;

    private Supplier<BaseStream<?, ?>> initialSupplier;

    private boolean parallel;

    private boolean ordered;

    public PipelineImpl(Supplier<BaseStream<?, ?>> initialSupplier) {
        this.initialSupplier = Objects.requireNonNull(initialSupplier);
        this.list = new LinkedList<>();
        this.parallel = false;
        this.ordered = true;
    }

    @SuppressWarnings("rawtypes")
    public Class<? extends BaseStream> getLastStreamClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <S extends BaseStream<E, S>> BaseStream<E, S> getAsBaseStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Stream<E> getAsReferenceStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public IntStream getAsIntStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public LongStream getAsLongStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public DoubleStream getAsDoubleStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BaseStream<E, ?> getStream() {
        BaseStream<?, ?> result = getInitialSupplier().get();
        for (Action<?, ?> action : this) {
            result = cast(result, action);
        }
        // Convey pipeline parallelism and ordering
        // setting to the destination stream.
        if (parallel) {
            result.parallel();
        } else {
            result.sequential();
        }
        if (!ordered) {
            result.unordered();
        }
        @SuppressWarnings("unchecked")
        final BaseStream<E, ?> castedResult = (BaseStream<E, ?>) result;
        return castedResult;
    }

    private <In extends BaseStream<?, ?>, Out extends BaseStream<?, Out>> Out cast(In in, Action<?, ?> action) {
        requireNonNull(in);
        requireNonNull(action);
        @SuppressWarnings("unchecked")
        final Function<In, Out> mapper = (Function<In, Out>) action.get();
        return mapper.apply(in);
    }

    // Delegators
    @Override
    public Action<?, ?> getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Action<?, ?> getLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Action<?, ?> removeFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Action<?, ?> removeLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeIf(Predicate<? super Action<?, ?>> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFirst(Action<?, ?> e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addLast(Action<?, ?> e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(Action<?, ?> e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Action<?, ?> get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int index, Action<?, ?> element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Action<?, ?> remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Action<?, ?>> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Action<?, ?>> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Supplier<BaseStream<?, ?>> getInitialSupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInitialSupplier(Supplier<BaseStream<?, ?>> initialSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setParallel(boolean parallel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOrdered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOrdered(boolean ordered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
