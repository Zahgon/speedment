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
package com.speedment.runtime.core.manager;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.WithState;
import com.speedment.runtime.core.component.ManagerComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.component.StreamSupplierComponent;
import com.speedment.runtime.core.stream.parallel.ParallelStrategy;
import java.util.stream.Stream;
import static com.speedment.common.injector.State.INITIALIZED;
import static java.lang.String.format;
import static java.util.Objects.requireNonNull;

/**
 * Abstract base class for VIEW Tables.
 *
 * @param <ENTITY>  the entity type
 *
 * @author Emil Forslund
 * @since  3.0.10
 *
 * @see AbstractManager
 */
public abstract class AbstractViewManager<ENTITY> implements Manager<ENTITY> {

    private StreamSupplierComponent streamSupplierComponent;

    protected AbstractViewManager() {
    }

    @ExecuteBefore(State.INITIALIZED)
    public final void setStreamSupplierComponent(StreamSupplierComponent streamSupplierComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * In the {@link State#INITIALIZED}-phase, install this {@link Manager} in
     * the {@link ManagerComponent} so that it can be found by other parts of
     * the system.
     * <p>
     * THIS METHOD IS INTENDED TO BE INVOKED AUTOMATICALLY BY THE DEPENDENCY
     * INJECTOR. IT SHOULD THEREFORE NEVER BE CALLED DIRECTLY!
     *
     * @param managerComponent  auto-injected managerComponent
     * @param projectComponent  auto-injected projectComponent
     */
    @ExecuteBefore(INITIALIZED)
    public final void install(@WithState(INITIALIZED) ManagerComponent managerComponent, @WithState(INITIALIZED) ProjectComponent projectComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<ENTITY> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Persister<ENTITY> persister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Persister<ENTITY> persister(HasLabelSet<ENTITY> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Updater<ENTITY> updater() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Updater<ENTITY> updater(HasLabelSet<ENTITY> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Remover<ENTITY> remover() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RuntimeException readonlyException() {
        return new UnsupportedOperationException(format("Manager %s is based on a VIEW Table and is therefore read-only.", getClass().getSimpleName()));
    }
}
