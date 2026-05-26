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
package com.speedment.runtime.core.internal.util.testing;

import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.core.manager.*;
import com.speedment.runtime.field.Field;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * @author pemi
 * @param <ENTITY> type
 */
public class MockManagerImpl<ENTITY> implements MockManager<ENTITY> {

    private final Manager<ENTITY> inner;

    private Supplier<Stream<ENTITY>> streamer;

    private Persister<ENTITY> persister;

    private Updater<ENTITY> updater;

    private Remover<ENTITY> remover;

    public MockManagerImpl(Manager<ENTITY> inner) {
        this.inner = inner;
        this.streamer = inner::stream;
        this.persister = inner.persister();
        this.updater = inner.updater();
        this.remover = inner.remover();
    }

    @Override
    public MockManager<ENTITY> setStreamer(Supplier<Stream<ENTITY>> streamer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MockManager<ENTITY> setPersister(Persister<ENTITY> persister) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MockManager<ENTITY> setUpdater(Updater<ENTITY> updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MockManager<ENTITY> setRemover(Remover<ENTITY> remover) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<ENTITY> getEntityClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ENTITY persist(ENTITY entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ENTITY update(ENTITY entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Persister<ENTITY> persister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Persister<ENTITY> persister(HasLabelSet<ENTITY> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ENTITY remove(ENTITY entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Remover<ENTITY> remover() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TableIdentifier<ENTITY> getTableIdentifier() {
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
    public Updater<ENTITY> updater() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Updater<ENTITY> updater(HasLabelSet<ENTITY> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
