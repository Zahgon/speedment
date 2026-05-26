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
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.speedment.common.logger.internal;

import com.speedment.common.logger.*;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import static java.util.Objects.requireNonNull;

/**
 * @author  Per Minborg
 */
abstract class AbstractLogger implements Logger {

    private static final String NO_EXCEPTION_TEXT = "";

    private final String name;

    private Level level;

    private LoggerFormatter formatter;

    private final Set<LoggerEventListener> listeners;

    AbstractLogger(final String name, final LoggerFormatter formatter) {
        this.name = requireNonNull(name);
        this.level = Level.defaultLevel();
        this.formatter = requireNonNull(formatter);
        listeners = Collections.newSetFromMap(new ConcurrentHashMap<>());
    }

    protected abstract void output(String message);

    @Override
    public Level getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLevel(Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFormatter(LoggerFormatter formatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LoggerFormatter getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(LoggerEventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(LoggerEventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable, String format, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable, String format, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable, String format, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fatal(Throwable throwable, String format, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level level, Throwable throwable, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level level, Throwable throwable, String message, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level level, Throwable throwable, String message, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level level, Throwable throwable, String message, Object arg1, Object arg2, Object arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level level, Throwable throwable, String message, Object arg1, Object arg2, Object arg3, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void log(Level msgLevel, Throwable throwable, Supplier<String> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String fixMessage(Level level, String msg, Throwable throwable) {
        final StringBuilder sb = new StringBuilder(formatter.apply(level, name, msg));
        if (NO_THROWABLE != throwable) {
            final StringWriter writer = new StringWriter();
            final PrintWriter pipe = new PrintWriter(writer);
            throwable.printStackTrace(pipe);
            sb.append("\n").append(writer.toString());
        }
        return sb.toString();
    }

    private static final Throwable NO_THROWABLE = null;
}
