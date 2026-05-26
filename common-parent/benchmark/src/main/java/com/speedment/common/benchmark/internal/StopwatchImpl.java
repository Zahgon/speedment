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
package com.speedment.common.benchmark.internal;

import com.speedment.common.benchmark.Stopwatch;
import java.util.concurrent.TimeUnit;
import static java.util.concurrent.TimeUnit.*;

/**
 * @author pemi
 */
public final class StopwatchImpl implements Stopwatch {

    private long start;

    private long stop;

    public StopwatchImpl() {
        reset();
    }

    @Override
    public long elapsed(TimeUnit timeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long elapsedMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long elapsedNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStopped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stopwatch start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stopwatch stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stopwatch reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static TimeUnit timeUnitFor(long nanos) {
        if (SECONDS.convert(nanos, NANOSECONDS) > 1) {
            return SECONDS;
        }
        if (MILLISECONDS.convert(nanos, NANOSECONDS) > 1) {
            return MILLISECONDS;
        }
        if (MICROSECONDS.convert(nanos, NANOSECONDS) > 1) {
            return MICROSECONDS;
        }
        return NANOSECONDS;
    }

    private static String unitShortText(TimeUnit unit) {
        switch(unit) {
            case SECONDS:
                return "s";
            case MILLISECONDS:
                return "ms";
            case MICROSECONDS:
                return "us";
            case NANOSECONDS:
                return "ns";
            default:
                throw new AssertionError();
        }
    }
}
