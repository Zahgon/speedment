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
package com.speedment.runtime.connector.mariadb.internal;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.runtime.config.Column;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.connector.mysql.internal.MySqlDbmsMetadataHandler;
import com.speedment.runtime.connector.mysql.internal.MySqlDbmsOperationHandler;
import com.speedment.runtime.connector.mysql.internal.MySqlSpeedmentPredicateView;
import com.speedment.runtime.core.abstracts.AbstractDatabaseNamingConvention;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.component.transaction.TransactionComponent;
import com.speedment.runtime.core.db.*;
import com.speedment.runtime.core.db.metadata.TypeInfoMetaData;
import java.sql.Driver;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import static com.speedment.runtime.core.db.SqlPredicateFragment.of;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toSet;

/**
 * @author Per Minborg
 * @author Emil Forslund
 */
public final class MariaDbDbmsTypeImpl implements DbmsType {

    private final DbmsTypeDefault support;

    private final DriverComponent driverComponent;

    private final MySqlDbmsMetadataHandler metadataHandler;

    private final MySqlDbmsOperationHandler operationHandler;

    private final MySqlSpeedmentPredicateView fieldPredicateView;

    private final String binaryCollationName;

    private final MariaDbNamingConvention namingConvention;

    private final MariaDbConnectionUrlGenerator connectionUrlGenerator;

    public MariaDbDbmsTypeImpl(final DriverComponent driverComponent, @Config(name = "db.mysql.binaryCollationName", value = "utf8_bin") final String binaryCollationName, @Config(name = "db.mysql.collationName", value = "utf8_general_ci") final String collationName, final ConnectionPoolComponent connectionPoolComponent, final DbmsHandlerComponent dbmsHandlerComponent, final ProjectComponent projectComponent, final TransactionComponent transactionComponent) {
        this.driverComponent = requireNonNull(driverComponent);
        this.metadataHandler = new MySqlDbmsMetadataHandler(connectionPoolComponent, dbmsHandlerComponent, projectComponent);
        this.operationHandler = new MySqlDbmsOperationHandler(connectionPoolComponent, transactionComponent);
        this.fieldPredicateView = new MySqlSpeedmentPredicateView(binaryCollationName, collationName);
        this.binaryCollationName = requireNonNull(binaryCollationName);
        this.namingConvention = new MariaDbNamingConvention();
        this.connectionUrlGenerator = new MariaDbConnectionUrlGenerator(collationName);
        this.support = DbmsTypeDefault.create();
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
    public boolean hasSchemaNames() {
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
    public ConnectionUrlGenerator getConnectionUrlGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldPredicateView getFieldPredicateView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getInitialQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlPredicateFragment getCollateFragment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsColumnHandler getColumnHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSupported() {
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
    public String getSchemaTableDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getDefaultSchemaName() {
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
    public String getResultSetTableSchema() {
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

    private static final class MariaDbNamingConvention extends AbstractDatabaseNamingConvention {

        private static final String ENCLOSER = "`";

        private static final String QUOTE = "'";

        private static final Set<String> EXCLUDE_SET = Stream.of("information_schema").collect(collectingAndThen(toSet(), Collections::unmodifiableSet));

        @Override
        public Set<String> getSchemaExcludeSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getFieldQuoteStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getFieldQuoteEnd() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getFieldEncloserStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getFieldEncloserEnd() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class MariaDbConnectionUrlGenerator implements ConnectionUrlGenerator {

        private final String collationName;

        private MariaDbConnectionUrlGenerator(String collationName) {
            this.collationName = collationName;
        }

        @Override
        public String from(Dbms dbms) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private boolean isSupported(String driverName) {
        return driver(driverName).isPresent();
    }

    private Optional<Driver> driver(String driverName) {
        return driverComponent.driver(driverName);
    }
}
