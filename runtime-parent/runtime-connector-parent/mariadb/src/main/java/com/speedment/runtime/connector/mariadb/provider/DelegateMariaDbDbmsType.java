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
package com.speedment.runtime.connector.mariadb.provider;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.runtime.connector.mariadb.MariaDbDbmsType;
import com.speedment.runtime.connector.mariadb.internal.MariaDbDbmsTypeImpl;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.component.transaction.TransactionComponent;
import com.speedment.runtime.core.db.*;
import com.speedment.runtime.core.db.metadata.TypeInfoMetaData;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class DelegateMariaDbDbmsType implements MariaDbDbmsType {

    private final MariaDbDbmsTypeImpl inner;

    public DelegateMariaDbDbmsType(final DriverComponent driverComponent, @Config(name = "db.mysql.binaryCollationName", value = "utf8_bin") final String binaryCollationName, @Config(name = "db.mysql.collationName", value = "utf8_general_ci") final String collationName, final ConnectionPoolComponent connectionPoolComponent, final DbmsHandlerComponent dbmsHandlerComponent, final ProjectComponent projectComponent, final TransactionComponent transactionComponent) {
        inner = new MariaDbDbmsTypeImpl(driverComponent, binaryCollationName, collationName, connectionPoolComponent, dbmsHandlerComponent, projectComponent, transactionComponent);
    }

    @ExecuteBefore(State.STOPPED)
    public void close() {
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
    public int getDefaultPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDbmsNameMeaning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriverName() {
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
    public ConnectionUrlGenerator getConnectionUrlGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DatabaseNamingConvention getDatabaseNamingConvention() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldPredicateView getFieldPredicateView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaTableDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getDefaultSchemaName() {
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
    public ConnectionType getConnectionType() {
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
    public String getInitialQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getDefaultDbmsName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TypeInfoMetaData> getDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlPredicateFragment getCollateFragment() {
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
