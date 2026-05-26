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
package com.speedment.common.logger.internal;

import com.speedment.common.logger.*;
import com.speedment.common.logger.internal.formatter.StandardFormatters;
import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.stream.Stream;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public abstract class AbstractLoggerFactory implements LoggerFactory {

    private final Map<String, Logger> loggers;

    private final Set<LoggerEventListener> listeners;

    private LoggerFormatter formatter;

    AbstractLoggerFactory() {
        loggers = new ConcurrentHashMap<>();
        formatter = StandardFormatters.PLAIN_FORMATTER;
        listeners = Collections.newSetFromMap(new ConcurrentHashMap<>());
    }

    @Override
    public Logger create(Class<?> binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String makeNameFrom(Class<?> binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Logger create(String binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void setFormatter(LoggerFormatter formatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized LoggerFormatter getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Logger acquireLogger(String binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Logger make(String binding, LoggerFormatter formatter);

    @Override
    public void addListener(LoggerEventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(LoggerEventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void forEachLogger(Consumer<Logger> consumer) {
        requireNonNull(consumer);
        loggers().map(Entry::getValue).forEach(consumer);
    }

    @Override
    public Stream<LoggerEventListener> listeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Entry<String, Logger>> loggers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLevel(String path, Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLevel(Class<?> binding, Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
