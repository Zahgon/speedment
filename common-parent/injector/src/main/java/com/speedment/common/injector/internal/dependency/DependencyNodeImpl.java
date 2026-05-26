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
package com.speedment.common.injector.internal.dependency;

import com.speedment.common.injector.State;
import com.speedment.common.injector.dependency.Dependency;
import com.speedment.common.injector.dependency.DependencyNode;
import com.speedment.common.injector.execution.Execution;
import static java.util.Collections.newSetFromMap;
import java.util.List;
import static java.util.Objects.requireNonNull;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author  Emil Forslund
 * @since   1.0.0
 */
public final class DependencyNodeImpl implements DependencyNode {

    private final Class<?> representedType;

    private final Set<Dependency> dependencies;

    private final List<Execution<?>> executions;

    private State currentState;

    public DependencyNodeImpl(Class<?> representedType) {
        this.representedType = requireNonNull(representedType);
        this.dependencies = newSetFromMap(new ConcurrentHashMap<>());
        this.executions = new CopyOnWriteArrayList<>();
        this.currentState = State.CREATED;
    }

    @Override
    public Class<?> getRepresentedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Dependency> getDependencies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Execution<?>> getExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public State getCurrentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setState(State newState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canBe(State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean is(State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
