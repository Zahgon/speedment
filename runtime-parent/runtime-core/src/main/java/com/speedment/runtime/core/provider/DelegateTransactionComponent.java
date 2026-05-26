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
package com.speedment.runtime.core.provider;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.WithState;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.component.transaction.DataSourceHandler;
import com.speedment.runtime.core.component.transaction.TransactionComponent;
import com.speedment.runtime.core.component.transaction.TransactionHandler;
import com.speedment.runtime.core.internal.component.transaction.TransactionComponentImpl;
import java.util.Optional;
import java.util.stream.Stream;
import static com.speedment.common.injector.State.STARTED;

/**
 * @author Per Minborg
 * @since 3.2.0
 */
public final class DelegateTransactionComponent implements TransactionComponent {

    private TransactionComponentImpl inner;

    public DelegateTransactionComponent() {
        this.inner = new TransactionComponentImpl();
    }

    @ExecuteBefore(STARTED)
    public void setupSingleDbms(@WithState(State.RESOLVED) ProjectComponent projectComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExecuteBefore(State.STARTED)
    public void addDbmsDataSourceHandler(ConnectionPoolComponent connectionPoolComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransactionHandler createTransactionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> TransactionHandler createTransactionHandler(T dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D, T> void putDataSourceHandler(Class<D> dataSourceClass, DataSourceHandler<D, T> dataSourceHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(Thread thread, Object txObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Object> get(Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Thread> threads(Object txObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
