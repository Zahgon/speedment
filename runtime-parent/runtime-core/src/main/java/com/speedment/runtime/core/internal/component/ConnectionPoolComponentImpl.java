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
package com.speedment.runtime.core.internal.component;

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.Inject;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.PasswordComponent;
import com.speedment.runtime.core.component.connectionpool.ConnectionDecorator;
import com.speedment.runtime.core.component.connectionpool.ConnectionPoolComponent;
import com.speedment.runtime.core.component.connectionpool.PoolableConnection;
import com.speedment.runtime.core.db.DbmsType;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.internal.pool.PoolableConnectionImpl;
import com.speedment.runtime.core.util.DatabaseUtil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import static com.speedment.runtime.core.util.OptionalUtil.unwrap;
import static java.util.Objects.requireNonNull;

/**
 * A fully concurrent implementation of a connection pool.
 *
 * @author Per Minborg
 */
public class ConnectionPoolComponentImpl implements ConnectionPoolComponent {

    private static final Logger LOGGER_CONNECTION = LoggerManager.getLogger(ApplicationBuilder.LogType.CONNECTION.getLoggerName());

    private final Map<Long, PoolableConnection> leasedConnections;

    private final Map<String, Deque<PoolableConnection>> pools;

    private final ConnectionDecorator connectionDecorator;

    private final DbmsHandlerComponent dbmsHandlerComponent;

    private final PasswordComponent passwordComponent;

    private final long maxAge;

    private final int maxRetainSize;

    @Inject
    public ConnectionPoolComponentImpl(final ConnectionDecorator connectionDecorator, final DbmsHandlerComponent dbmsHandlerComponent, final PasswordComponent passwordComponent, @Config(name = "connectionpool.maxAge", value = "30000") long maxAge, @Config(name = "connectionpool.maxRetainSize", value = "32") int maxRetainSize) {
        this.pools = new ConcurrentHashMap<>();
        this.leasedConnections = new ConcurrentHashMap<>();
        this.connectionDecorator = requireNonNull(connectionDecorator);
        this.dbmsHandlerComponent = requireNonNull(dbmsHandlerComponent);
        this.passwordComponent = requireNonNull(passwordComponent);
        this.maxAge = maxAge;
        this.maxRetainSize = maxRetainSize;
    }

    @ExecuteBefore(State.STOPPED)
    public void closeOpenConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PoolableConnection getConnection(Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PoolableConnection getConnection(final String uri, final String user, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection newConnection(final Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection newConnection(final String uri, final String username, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnConnection(PoolableConnection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String charsToString(char[] chars) {
        return chars == null ? null : new String(chars);
    }

    private void discard(PoolableConnection connection) {
        requireNonNull(connection);
        LOGGER_CONNECTION.debug("Discard: %s", connection);
        try {
            connectionDecorator.cleanup(connection);
            connection.rawClose();
        } catch (SQLException sqle) {
            LOGGER_CONNECTION.error(sqle, "Error closing a connection.");
        }
    }

    private PoolableConnection lease(PoolableConnection poolableConnection) {
        leasedConnections.put(poolableConnection.getId(), poolableConnection);
        return poolableConnection;
    }

    private PoolableConnection leaseReturn(PoolableConnection poolableConnection) {
        leasedConnections.remove(poolableConnection.getId());
        return poolableConnection;
    }

    private boolean isValidOrNull(PoolableConnection connection) {
        // connection nullable
        try {
            return connection == null || (connection.getExpires() > System.currentTimeMillis() && !connection.isClosed());
        } catch (SQLException sqle) {
            LOGGER_CONNECTION.error(sqle, "Error while checking if a connection is closed.");
            return false;
        }
    }

    private PoolableConnection pollValidOrNull(Deque<PoolableConnection> q) {
        requireNonNull(q);
        PoolableConnection pc = q.pollLast();
        while (!isValidOrNull(pc)) {
            // If we discover an old connection, we discard it from the queue. Otherwise it will not be closed
            discard(pc);
            pc = q.pollLast();
        }
        return pc;
    }

    private String makeKey(PoolableConnection connection) {
        requireNonNull(connection);
        return makeKey(connection.getUri(), connection.getUser(), connection.getPassword());
    }

    private String makeKey(String uri, String user, char[] password) {
        requireNonNull(uri);
        // user nullable
        // password nullable
        return uri + user + ((password == null) ? "null" : new String(password));
    }

    private Deque<PoolableConnection> acquireDeque(String key) {
        requireNonNull(key);
        return pools.computeIfAbsent(key, unused -> new ConcurrentLinkedDeque<>());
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
    public long getMaxAge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxRetainSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
