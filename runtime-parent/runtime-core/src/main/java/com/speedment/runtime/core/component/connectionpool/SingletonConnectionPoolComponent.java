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
package com.speedment.runtime.core.component.connectionpool;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.PasswordComponent;
import com.speedment.runtime.core.db.DbmsType;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.util.DatabaseUtil;
import java.io.Closeable;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import static com.speedment.runtime.core.util.OptionalUtil.unwrap;
import static java.util.Objects.requireNonNull;

/**
 * Alternative implementation of {@link ConnectionPoolComponent} that uses a
 * semaphore to make sure that only one connection is able to communicate with
 * the database at a time. This is useful for file based databases where locking
 * is an issue.
 * <p>
 * To enable the {@code SingletonConnectionPoolComponent}, add the following to
 * the Speedment application builder:
 * <pre>{@code
 *     var app = new DemoApplicationBuilder()
 *         .withComponent(SingletonConnectionPoolComponent.class)
 *         .build();
 * }</pre>
 * It will automatically replace the default connection pool. There are two
 * modes in which the pool can work. It can either block until a connection
 * becomes available or throw an exception. To control this behaviour, use the
 * configuration flag {@code connectionpool.blocking=true}. The default value is
 * {@code false}, meaning that the pool will throw an exception instead of
 * blocking if multiple connections to the same {@link Dbms} are requested.
 *
 * @author Emil Forslund
 * @since  3.1.10
 */
public final class SingletonConnectionPoolComponent implements ConnectionPoolComponent {

    private static final Logger LOGGER_CONNECTION = LoggerManager.getLogger(ApplicationBuilder.LogType.CONNECTION.getLoggerName());

    private final Map<String, SerializedConnectionManager> connectionManagers;

    private final DbmsHandlerComponent dbmsHandlerComponent;

    private final PasswordComponent passwordComponent;

    /**
     * Configuration parameter that controls if a request for a new connection
     * should be queued until one becomes available or if it should cause an
     * exception to be thrown if no connection is available.
     */
    private final boolean blocking;

    public SingletonConnectionPoolComponent(final DbmsHandlerComponent dbmsHandlerComponent, final PasswordComponent passwordComponent, @Config(name = "connectionpool.blocking", value = "false") final boolean blocking) {
        this.dbmsHandlerComponent = requireNonNull(dbmsHandlerComponent);
        this.passwordComponent = requireNonNull(passwordComponent);
        this.blocking = blocking;
        connectionManagers = new ConcurrentHashMap<>();
    }

    @ExecuteBefore(State.STOPPED)
    public void closeOpenConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String makeKey(String uri, String user, char[] password) {
        requireNonNull(uri);
        // user nullable
        // password nullable
        return uri + user + ((password == null) ? "null" : new String(password));
    }

    @Override
    public PoolableConnection getConnection(Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PoolableConnection getConnection(String uri, String user, char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection newConnection(String uri, String user, char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection newConnection(Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnConnection(PoolableConnection poolableConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int poolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int leaseSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxRetainSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getMaxAge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class SerializedConnectionManager implements Closeable {

        private final Semaphore lock;

        private final Connection connection;

        private final String uri;

        private final String user;

        private final char[] password;

        private final AtomicInteger counter;

        private final boolean blocking;

        SerializedConnectionManager(Connection connection, String uri, String user, char[] password, boolean blocking) {
            this.lock = new Semaphore(1);
            this.connection = requireNonNull(connection);
            this.uri = requireNonNull(uri);
            // Nullable
            this.user = user;
            // Nullable
            this.password = password;
            this.counter = new AtomicInteger();
            this.blocking = blocking;
        }

        PoolableConnection newConnection() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class SerializedConnection implements PoolableConnection {

        private final long id;

        private final long created;

        private final Semaphore lock;

        private final Connection connection;

        private final AtomicInteger counter;

        private final String uri;

        private final String user;

        private final char[] password;

        private final boolean blocking;

        private boolean available;

        private boolean closed;

        private List<Runnable> onClose;

        SerializedConnection(Semaphore lock, Connection connection, AtomicInteger counter, String uri, String user, char[] password, boolean blocking) {
            this.id = ThreadLocalRandom.current().nextLong();
            this.created = System.currentTimeMillis();
            this.lock = requireNonNull(lock);
            this.connection = requireNonNull(connection);
            this.counter = requireNonNull(counter);
            this.uri = requireNonNull(uri);
            // Nullable
            this.user = user;
            // Nullable
            this.password = password;
            this.blocking = blocking;
            this.available = false;
            this.closed = false;
            this.onClose = new ArrayList<>();
        }

        @Override
        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void rawClose() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long getCreated() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long getExpires() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getUser() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public char[] getPassword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getUri() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onClose() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOnClose(Runnable runnable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Statement createStatement() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CallableStatement prepareCall(String sql) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String nativeSQL(String sql) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setAutoCommit(boolean autoCommit) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean getAutoCommit() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void commit() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void rollback() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isClosed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DatabaseMetaData getMetaData() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setReadOnly(boolean readOnly) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isReadOnly() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCatalog(String catalog) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getCatalog() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setTransactionIsolation(int level) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getTransactionIsolation() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public SQLWarning getWarnings() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clearWarnings() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Statement createStatement(int resultSetType, int resultSetConcurrency) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Map<String, Class<?>> getTypeMap() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setTypeMap(Map<String, Class<?>> map) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setHoldability(int holdability) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getHoldability() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Savepoint setSavepoint() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Savepoint setSavepoint(String name) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void rollback(Savepoint savepoint) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void releaseSavepoint(Savepoint savepoint) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Statement createStatement(int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql, int autoGeneratedKeys) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql, int[] columnIndexes) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PreparedStatement prepareStatement(String sql, String[] columnNames) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Clob createClob() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Blob createBlob() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NClob createNClob() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public SQLXML createSQLXML() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isValid(int timeout) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setClientInfo(String name, String value) throws SQLClientInfoException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setClientInfo(Properties properties) throws SQLClientInfoException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getClientInfo(String name) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Properties getClientInfo() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Array createArrayOf(String typeName, Object[] elements) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Struct createStruct(String typeName, Object[] attributes) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setSchema(String schema) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getSchema() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void abort(Executor executor) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setNetworkTimeout(Executor executor, int milliseconds) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getNetworkTimeout() throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T unwrap(Class<T> iface) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isWrapperFor(Class<?> iface) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void blockUntilAvailable() {
            if (closed) {
                throw new IllegalStateException("This connection has already been closed.");
            }
            if (!available) {
                LOGGER_CONNECTION.debug("Aquiring connection");
                try {
                    if (!lock.tryAcquire()) {
                        if (blocking) {
                            LOGGER_CONNECTION.warn("Waiting for connection to become available...");
                            lock.acquire();
                        } else {
                            throw new SpeedmentException("Error! No connection available. Try " + "wrapping the expression in a transaction or " + "enable the Speedment parameter " + "'connectionpool.blocking=true'.");
                        }
                    }
                } catch (final InterruptedException ex) {
                    try {
                        throw new SpeedmentException("Interrupted while waiting for available connection.", ex);
                    } finally {
                        Thread.currentThread().interrupt();
                    }
                }
                this.counter.incrementAndGet();
                available = true;
            }
        }
    }
}
