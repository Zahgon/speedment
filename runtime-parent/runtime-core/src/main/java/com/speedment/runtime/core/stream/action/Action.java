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
package com.speedment.runtime.core.stream.action;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.BaseStream;
import java.util.stream.Stream;
import static com.speedment.common.invariant.NullUtil.requireNonNullElements;
import static java.util.Objects.requireNonNull;

/**
 * @param <T>  input {@code BaseStream} type
 * @param <R>  output (return) {@code BaseStream} type
 *
 * @author  Per Minborg
 * @since   2.1.0
 */
public abstract class Action<T extends BaseStream<?, T>, R extends BaseStream<?, R>> implements Supplier<Function<T, R>> {

    private final Function<T, R> mapper;

    @SuppressWarnings("rawtypes")
    private final Class<? extends BaseStream> resultStreamClass;

    private final Map<Verb, Set<Property>> streamImpacts;

    protected Action(Function<T, R> mapper, @SuppressWarnings("rawtypes") Class<? extends BaseStream> resultStreamClass, BasicAction basicAction) {
        this.mapper = requireNonNull(mapper);
        this.resultStreamClass = requireNonNull(resultStreamClass);
        this.streamImpacts = new EnumMap<>(Verb.class);
        set(basicAction);
    }

    @Override
    public Function<T, R> get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public Class<? extends BaseStream> resultStreamClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void set(BasicAction basicAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void set(Verb verb, Property property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void set(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void set(Statement firstStatement, Statement... otherStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean is(Verb verb, Property property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean is(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean is(Statement firstStatement, Statement... otherStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Set<Property> aquireSet(Verb verb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
