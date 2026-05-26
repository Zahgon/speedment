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
package com.speedment.runtime.connector.sqlite.internal;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.Inject;
import com.speedment.common.injector.annotation.OnlyIfMissing;
import com.speedment.runtime.connector.sqlite.SqliteMetadataHandler;
import com.speedment.runtime.connector.sqlite.SqliteOperationHandler;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.component.transaction.TransactionComponent;
import com.speedment.runtime.core.db.*;
import com.speedment.runtime.core.db.metadata.TypeInfoMetaData;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;

/**
 * Implementation of {@link DbmsType} for the SQLite database type.
 *
 * @author Emil Forslund
 * @since  3.1.10
 */
public final class SqliteDbmsTypeImpl implements DbmsType {

    static final String SQLITE = "SQLite";

    // Nullable
    private final DriverComponent drivers;

    private final SqliteMetadataHandler metadataHandler;

    private final SqliteOperationHandler operationHandler;

    @Inject
    @OnlyIfMissing(DriverComponent.class)
    public SqliteDbmsTypeImpl(final SqliteMetadataHandler metadataHandler, final ConnectionPoolComponent connectionPoolComponent, final TransactionComponent transactionComponent) {
        // Nullable
        this.drivers = null;
        this.metadataHandler = requireNonNull(metadataHandler);
        this.operationHandler = new SqliteOperationHandlerImpl(connectionPoolComponent, transactionComponent);
    }

    @Inject
    public SqliteDbmsTypeImpl(final DriverComponent drivers, final SqliteMetadataHandler metadataHandler, final ConnectionPoolComponent connectionPoolComponent, final TransactionComponent transactionComponent) {
        this.drivers = requireNonNull(drivers);
        this.metadataHandler = requireNonNull(metadataHandler);
        this.operationHandler = new SqliteOperationHandlerImpl(connectionPoolComponent, transactionComponent);
    }

    @ExecuteBefore(State.STOPPED)
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasSchemaNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDatabaseNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDatabaseUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriverManagerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConnectionType getConnectionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDefaultPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaTableDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDbmsNameMeaning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getDefaultDbmsName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriverName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DatabaseNamingConvention getDatabaseNamingConvention() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsMetadataHandler getMetadataHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsOperationHandler getOperationHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsColumnHandler getColumnHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getResultSetTableSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConnectionUrlGenerator getConnectionUrlGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldPredicateView getFieldPredicateView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TypeInfoMetaData> getDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getInitialQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SkipLimitSupport getSkipLimitSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String applySkipLimit(String originalSql, List<Object> params, long skip, long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SubSelectAlias getSubSelectAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SortByNullOrderInsertion getSortByNullOrderInsertion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
