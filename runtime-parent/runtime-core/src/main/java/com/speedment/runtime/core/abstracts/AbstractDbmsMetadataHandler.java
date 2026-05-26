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
package com.speedment.runtime.core.abstracts;

import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.config.*;
import com.speedment.runtime.config.mutator.ForeignKeyColumnMutator;
import com.speedment.runtime.config.parameter.OrderType;
import com.speedment.runtime.config.trait.HasId;
import com.speedment.runtime.config.trait.HasMainInterface;
import com.speedment.runtime.config.trait.HasName;
import com.speedment.runtime.config.trait.HasParent;
import com.speedment.runtime.config.util.DocumentUtil;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.db.*;
import com.speedment.runtime.core.db.metadata.ColumnMetaData;
import com.speedment.runtime.core.db.metadata.TypeInfoMetaData;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.util.ProgressMeasure;
import com.speedment.runtime.core.util.ProgressMeasureUtil;
import com.speedment.runtime.typemapper.TypeMapper;
import java.sql.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import static com.speedment.common.invariant.NullUtil.requireNonNulls;
import static com.speedment.runtime.core.util.CaseInsensitiveMaps.newCaseInsensitiveMap;
import static com.speedment.runtime.core.util.DatabaseUtil.dbmsTypeOf;
import static java.sql.DatabaseMetaData.*;
import static java.util.Objects.nonNull;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

/**
 * @author  Emil Forslund
 * @author  Per Minborg
 * @since   3.0.0
 */
public abstract class AbstractDbmsMetadataHandler implements DbmsMetadataHandler {

    private static final Logger LOGGER = LoggerManager.getLogger(AbstractDbmsMetadataHandler.class);

    private static final Class<?> DEFAULT_MAPPING = Object.class;

    // Warning: Enabling SHOW_METADATA will make some dbmses fail on metadata (notably Oracle) because all the columns must be read in order...
    public static final boolean SHOW_METADATA = Boolean.getBoolean("speedment.metadata.show");

    public static final boolean EXTRA_INFO = Boolean.getBoolean("speedment.metadata.info");

    private final ConnectionPoolComponent connectionPoolComponent;

    private final DbmsHandlerComponent dbmsHandlerComponent;

    private final ProjectComponent projectComponent;

    private final Map<Class<? extends Document>, AtomicLong> timers;

    private final JavaTypeMap javaTypeMap;

    protected AbstractDbmsMetadataHandler(final ConnectionPoolComponent connectionPoolComponent, final DbmsHandlerComponent dbmsHandlerComponent, final ProjectComponent projectComponent) {
        this.connectionPoolComponent = requireNonNull(connectionPoolComponent);
        this.dbmsHandlerComponent = requireNonNull(dbmsHandlerComponent);
        this.projectComponent = requireNonNull(projectComponent);
        this.timers = new ConcurrentHashMap<>();
        this.javaTypeMap = newJavaTypeMap();
    }

    protected JavaTypeMap newJavaTypeMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Project> readSchemaMetadata(final Dbms dbms, final ProgressMeasure progress, final Predicate<String> filterCriteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDbmsInfoString(Dbms dbms) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DbmsHandlerComponent dbmsHandlerComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<Project> readSchemaMetadata(final Project project, final Dbms dbms, final Predicate<String> filterCriteria, final ProgressMeasure progress) {
        requireNonNulls(project, dbms, filterCriteria, progress);
        extraInfo("readSchemaMetadata(%s, %s, ...)", project, dbms);
        final DbmsType dbmsType = dbmsTypeOf(dbmsHandlerComponent, dbms);
        final String action = actionName(dbms);
        LOGGER.info(action);
        progress.setCurrentAction(action);
        final Set<String> discardedSchemas = new HashSet<>();
        final DatabaseNamingConvention naming = dbmsType.getDatabaseNamingConvention();
        final Set<TypeInfoMetaData> preSet = dbmsType.getDataTypes();
        // Task that downloads the SQL Type Mappings from the database
        final CompletableFuture<Map<String, Class<?>>> sqlTypeMappingTask = CompletableFuture.supplyAsync(() -> loadSqlTypeMappings(dbms, preSet));
        // Task that downloads the schemas from the database
        final CompletableFuture<Void> schemasTask = CompletableFuture.runAsync(() -> loadSchemas(dbms, filterCriteria, dbmsType, discardedSchemas, naming));
        // Task that downloads the catalogs from the database
        final CompletableFuture<Void> catalogsTask = CompletableFuture.runAsync(() -> loadCatalogs(dbms, filterCriteria, discardedSchemas, naming));
        // Create a new task that will execute once the schemas and the catalogs
        // have been loaded independently of each other.
        return CompletableFuture.allOf(schemasTask, catalogsTask).thenComposeAsync(v -> {
            @SuppressWarnings({ "unchecked", "rawtypes" })
            final CompletableFuture<Schema>[] tablesTask = dbms.schemas().map(schema -> tables(sqlTypeMappingTask, dbms, schema, progress)).toArray(s -> (CompletableFuture<Schema>[]) new CompletableFuture[s]);
            return CompletableFuture.allOf(tablesTask).handleAsync((v2, ex) -> {
                if (ex == null) {
                    if (tablesTask.length == 0) {
                        throw new SpeedmentException("Could not find any matching schema. The following schemas was considered: " + discardedSchemas + ".");
                    } else {
                        return project;
                    }
                } else {
                    throw new SpeedmentException("An exception occurred while the tables were loading.", ex);
                }
            });
        });
    }

    private void loadCatalogs(Dbms dbms, Predicate<String> filterCriteria, Set<String> discardedSchemas, DatabaseNamingConvention naming) {
        try (final Connection connection = getConnection(dbms)) {
            try (final ResultSet catalogResultSet = connection.getMetaData().getCatalogs()) {
                while (catalogResultSet.next()) {
                    final String schemaName = catalogResultSet.getString(1);
                    boolean schemaWasUsed = false;
                    if (filterCriteria.test(schemaName) && !naming.getSchemaExcludeSet().contains(schemaName)) {
                        extraInfo("loadCatalogs used %s", schemaName);
                        final Schema schema = dbms.mutator().addNewSchema();
                        schema.mutator().setId(schemaName);
                        schema.mutator().setName(schemaName);
                        schemaWasUsed = true;
                    } else {
                        extraInfo("loadCatalogs discarded %s", schemaName);
                    }
                    if (!schemaWasUsed) {
                        discardedSchemas.add(schemaName);
                    }
                }
            }
        } catch (final SQLException sqle) {
            throw new SpeedmentException("Error reading metadata from result set.", sqle);
        }
    }

    private void loadSchemas(Dbms dbms, Predicate<String> filterCriteria, DbmsType dbmsType, Set<String> discardedSchemas, DatabaseNamingConvention naming) {
        try (final Connection connection = getConnection(dbms)) {
            try (final ResultSet rs = connection.getMetaData().getSchemas(null, null)) {
                while (rs.next()) {
                    final String name = readSchemaName(rs, dbmsType);
                    boolean schemaWasUsed = false;
                    if (!naming.getSchemaExcludeSet().contains(name) && filterCriteria.test(name)) {
                        extraInfo("loadSchemas used %s", name);
                        final Schema schema = dbms.mutator().addNewSchema();
                        schema.mutator().setId(name);
                        schema.mutator().setName(name);
                        schemaWasUsed = true;
                    } else {
                        extraInfo("loadCatalogs discarded %s", name);
                    }
                    if (!schemaWasUsed) {
                        discardedSchemas.add(name);
                    }
                }
            }
        } catch (final SQLException sqle) {
            throw new SpeedmentException("Error reading metadata from result set.", sqle);
        }
    }

    private Map<String, Class<?>> loadSqlTypeMappings(Dbms dbms, Set<TypeInfoMetaData> preSet) {
        final Map<String, Class<?>> sqlTypeMapping;
        try {
            sqlTypeMapping = !preSet.isEmpty() ? readTypeMapFromSet(preSet) : readTypeMapFromDB(dbms);
        } catch (final SQLException ex) {
            throw new SpeedmentException("Error loading type map from database.", ex);
        }
        return sqlTypeMapping;
    }

    private String readSchemaName(ResultSet rs, DbmsType dbmsType) throws SQLException {
        final String schemaName = rs.getString(dbmsType.getResultSetTableSchema());
        String catalogName = "";
        try {
            // This column is not there for Oracle so handle it
            // gracefully....
            catalogName = rs.getString("TABLE_CATALOG");
        } catch (final SQLException ex) {
            LOGGER.info("TABLE_CATALOG not in result set.");
        }
        return Optional.ofNullable(schemaName).orElse(catalogName);
    }

    protected CompletableFuture<Schema> tables(CompletableFuture<Map<String, Class<?>>> sqlTypeMapping, Dbms dbms, Schema schema, ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void readTables(Schema schema, ResultSet rsTable) throws SQLException {
        if (SHOW_METADATA) {
            final ResultSetMetaData rsmd = rsTable.getMetaData();
            int numberOfColumns = rsmd.getColumnCount();
            for (int x = 1; x <= numberOfColumns; x++) {
                LOGGER.debug(rsmd.getColumnName(x) + ", " + rsmd.getColumnClassName(x) + ", " + rsmd.getColumnType(x));
            }
        }
        while (rsTable.next()) {
            if (SHOW_METADATA) {
                final ResultSetMetaData rsmd = rsTable.getMetaData();
                int numberOfColumns = rsmd.getColumnCount();
                for (int x = 1; x <= numberOfColumns; x++) {
                    LOGGER.debug(rsmd.getColumnName(x) + ":'" + rsTable.getObject(x) + "'");
                }
            }
            final Table table = schema.mutator().addNewTable();
            final String tableName = rsTable.getString("TABLE_NAME");
            final String tableType = rsTable.getString("TABLE_TYPE");
            table.mutator().setId(tableName);
            table.mutator().setName(tableName);
            table.mutator().setView("VIEW".equals(tableType));
            extraInfo("readTables(%s, ...) read %s", schema.getId(), table);
        }
    }

    protected void columns(final Connection connection, final Map<String, Class<?>> sqlTypeMapping, final Table table, final ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasPrimitiveClass(Class<?> clazz) {
        return clazz == Byte.class || clazz == Short.class || clazz == Integer.class || clazz == Long.class || clazz == Float.class || clazz == Double.class || clazz == Character.class || clazz == Boolean.class;
    }

    protected void primaryKeyColumns(Connection connection, Table table, ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void indexes(Connection connection, Table table, ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void foreignKeys(Connection connection, Table table, ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends Document> void tableChilds(final Class<T> type, final Supplier<T> childSupplier, final SqlSupplier<ResultSet> resultSetSupplier, final TableChildMutator<T, ResultSet> resultSetMutator, final ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends Document> void tableChilds(final Class<T> type, final Supplier<T> childSupplier, final SqlSupplier<ResultSet> resultSetSupplier, final TableChildMutator<T, ResultSet> resultSetMutator, final SqlPredicate<ResultSet> filter, final ProgressMeasure progressListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Document> void readChild(Supplier<T> childSupplier, TableChildMutator<T, ResultSet> resultSetMutator, SqlPredicate<ResultSet> filter, ResultSet rsChild) throws SQLException {
        if (SHOW_METADATA) {
            final ResultSetMetaData rsmd = rsChild.getMetaData();
            final int numberOfColumns = rsmd.getColumnCount();
            for (int x = 1; x <= numberOfColumns; x++) {
                final int columnType = rsmd.getColumnType(x);
                LOGGER.info(x + ":" + rsmd.getColumnName(x) + ", " + rsmd.getColumnClassName(x) + ", " + columnType);
            }
        }
        while (rsChild.next()) {
            if (SHOW_METADATA) {
                final ResultSetMetaData rsmd = rsChild.getMetaData();
                final int numberOfColumns = rsmd.getColumnCount();
                for (int x = 1; x <= numberOfColumns; x++) {
                    final Object val = rsChild.getObject(x);
                    LOGGER.info(x + ":" + rsmd.getColumnName(x) + ":'" + val + "'");
                }
            }
            if (filter.test(rsChild)) {
                resultSetMutator.mutate(childSupplier.get(), rsChild);
            } else {
                LOGGER.info("Skipped due to RS filtering. This is normal for some DBMS types.");
            }
        }
    }

    /**
     * Sets the autoIncrement property of a Column.
     *
     * @param column to use
     * @param md that contains column metadata (per connection.getMetaData().getColumns(...))
     * @throws SQLException  if something goes wrong in JDBC
     */
    protected void setAutoIncrement(Column column, ColumnMetaData md) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the schema lookup name used when calling
     * connection.getMetaData().getXxxx(y, schemaLookupName, ...) methods.
     *
     * @param schema to use
     * @return the schema lookup name used when calling
     * connection.getMetaData().getXxxx(y, schemaLookupName, ...) methods
     */
    protected String jdbcSchemaLookupName(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the catalog lookup name used when calling
     * connection.getMetaData().getXxxx(catalogLookupName, ...) methods.
     *
     * @param schema to use
     * @return the catalog lookup name used when calling
     * connection.getMetaData().getXxxx(catalogLookupName, ...) methods
     */
    protected String jdbcCatalogLookupName(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the table name used when calling the
     * connection.getMetaData().getColumns() method.
     *
     * @param table to use
     * @return the table name used when calling
     * connection.getMetaData().getColumns() method
     */
    protected String metaDataTableNameForColumns(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the table name used when calling the
     * connection.getMetaData().getIndexes() method.
     *
     * @param table to use
     * @return the table name used when calling
     * connection.getMetaData().getIndexes() method
     */
    protected String metaDataTableNameForIndexes(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the table name used when calling the
     * connection.getMetaData().getPrimaryKeys() method.
     *
     * @param table to use
     * @return the table name used when calling the
     * connection.getMetaData().getPrimaryKeys() method
     */
    protected String metaDataTableNameForPrimaryKeys(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the table name used when calling the
     * connection.getMetaData().getImportedKeys() method.
     *
     * @param table to use
     * @return the table name used when calling the
     * connection.getMetaData().getImportedKeys() method
     */
    protected String metaDataTableNameForForeignKeys(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the table name used when calling the
     * {@code SHOW COLUMNS FROM} statement.
     *
     * @param table  to use
     * @return       the table name to use
     */
    protected String metaDataTableNameForShowColumns(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Class<?>> readTypeMapFromDB(Dbms dbms) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Class<?>> readTypeMapFromSet(Set<TypeInfoMetaData> typeInfos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Class<?>> typeMapFromTypeInfo(List<TypeInfoMetaData> typeInfoMetaDataList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <P extends HasId & HasName, D extends Document & HasId & HasName & HasMainInterface & HasParent<P>> String actionName(D doc) {
        return doc.mainInterface().getSimpleName() + " " + doc.getId() + " in " + doc.getParentOrThrow().getId();
    }

    /**
     * Queries the database for a list of ENUM constants belonging to the specified table and
     * column.
     *
     * @param dbms           the dbms
     * @param table          the table
     * @param columnName     the column name
     * @return               list of enum constants.
     * @throws SQLException  if an error occured
     */
    protected List<String> enumConstantsOf(Dbms dbms, Table table, String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Connection getConnection(Dbms dbms) {
        return connectionPoolComponent.getConnection(dbms);
    }

    @FunctionalInterface
    protected interface TableChildMutator<T, U> {

        void mutate(T t, U u) throws SQLException;
    }

    private void extraInfo(final String formatter, final Object... args) {
        if (EXTRA_INFO) {
            System.out.println(String.format(formatter, args));
        }
    }
}
