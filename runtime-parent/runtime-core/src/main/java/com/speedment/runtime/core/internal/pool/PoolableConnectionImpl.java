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
package com.speedment.runtime.core.internal.pool;

import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.component.connectionpool.PoolableConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicLong;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public final class PoolableConnectionImpl extends PoolableConnectionDelegator implements PoolableConnection {

    protected static final Logger LOGGER_CONNECTION = LoggerManager.getLogger(ApplicationBuilder.LogType.CONNECTION.getLoggerName());

    private static final AtomicLong ID_GENERATOR = new AtomicLong();

    private final long id;

    private final String username;

    private final char[] password;

    private final String uri;

    private final long created;

    private final long expires;

    private Runnable onClose;

    public PoolableConnectionImpl(String uri, String username, char[] password, Connection connection, long expires) {
        super(connection);
        this.id = ID_GENERATOR.getAndIncrement();
        this.uri = requireNonNull(uri);
        // Nullable
        this.username = username;
        //nullable
        this.password = password;
        this.created = System.currentTimeMillis();
        this.expires = expires;
    }

    @Override
    public long getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rawClose() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOnClose(Runnable onClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCreated() {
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
    public long getExpires() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
