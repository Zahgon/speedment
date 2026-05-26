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
package com.speedment.runtime.core.internal.manager;

import static java.util.Objects.requireNonNull;
import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.core.component.StreamSupplierComponent;
import com.speedment.runtime.core.manager.HasLabelSet;
import com.speedment.runtime.core.manager.Manager;
import com.speedment.runtime.core.manager.Persister;
import com.speedment.runtime.core.manager.Remover;
import com.speedment.runtime.core.manager.Updater;
import com.speedment.runtime.core.stream.parallel.ParallelStrategy;
import com.speedment.runtime.field.Field;
import java.util.stream.Stream;

/**
 * {@link Manager} delegator that overwrites the {@link ParallelStrategy} used
 * when {@link #stream()} is called.
 *
 * @param <ENTITY> entity type
 *
 * @author Per Minborg
 * @since  3.0.1
 */
public final class ConfiguredManager<ENTITY> implements Manager<ENTITY> {

    private final StreamSupplierComponent streamSupplierComponent;

    private final Manager<ENTITY> manager;

    private final ParallelStrategy parallelStrategy;

    ConfiguredManager(StreamSupplierComponent streamSupplierComponent, Manager<ENTITY> manager, ParallelStrategy parallelStrategy) {
        this.streamSupplierComponent = requireNonNull(streamSupplierComponent);
        this.manager = requireNonNull(manager);
        this.parallelStrategy = requireNonNull(parallelStrategy);
    }

    @Override
    public TableIdentifier<ENTITY> getTableIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<ENTITY> getEntityClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Field<ENTITY>> fields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Field<ENTITY>> primaryKeyFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<ENTITY> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ENTITY create() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
