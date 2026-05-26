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
package com.speedment.runtime.core.internal.component.transaction;

import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.component.transaction.*;
import com.speedment.runtime.core.exception.TransactionException;
import java.util.function.Function;
import static java.util.Objects.requireNonNull;

/**
 * @author Per Minborg
 */
public final class TransactionHandlerImpl implements TransactionHandler {

    private static final Logger TRANSACTION_LOGGER = LoggerManager.getLogger(ApplicationBuilder.LogType.TRANSACTION.getLoggerName());

    private final TransactionComponent txComponent;

    private final Object dataSource;

    private final DataSourceHandler<Object, Object> dataSourceHandler;

    private Isolation isolation;

    TransactionHandlerImpl(final TransactionComponent txComponent, final Object dataSource, final DataSourceHandler<Object, Object> dataSourceHandler) {
        this.txComponent = requireNonNull(txComponent);
        this.dataSource = requireNonNull(dataSource);
        this.dataSourceHandler = requireNonNull(dataSourceHandler);
        this.isolation = Isolation.DEFAULT;
    }

    @Override
    public void setIsolation(Isolation level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Isolation getIsolation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <R> R createAndApply(Function<? super Transaction, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Isolation setAndGetIsolation(Object txObject, Isolation isolation) {
        if (Isolation.DEFAULT != isolation) {
            return dataSourceHandler.isolationConfigurator().apply(txObject, isolation);
        } else {
            return Isolation.DEFAULT;
        }
    }
}
