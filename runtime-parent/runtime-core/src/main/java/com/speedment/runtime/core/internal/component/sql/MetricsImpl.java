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
package com.speedment.runtime.core.internal.component.sql;

import com.speedment.runtime.core.component.sql.Metrics;
import static com.speedment.common.invariant.IntRangeUtil.requireNonNegative;

/**
 * @author Per Minborg
 */
public final class MetricsImpl implements Metrics {

    public static final Metrics EMPTY_INSTANCE = new MetricsImpl(0, 0, 0, 0, 0);

    private final int pipelineReductions;

    private final int sqlWhileCount;

    private final int sqlOrderCount;

    private final int sqlSkipCount;

    private final int sqlLimitCount;

    public MetricsImpl(final int pipelineReductions, final int sqlWhileCount, final int sqlOrderCount, final int sqlSkipCount, final int sqlLimitCount) {
        this.pipelineReductions = requireNonNegative(pipelineReductions);
        this.sqlWhileCount = requireNonNegative(sqlWhileCount);
        this.sqlOrderCount = requireNonNegative(sqlOrderCount);
        this.sqlSkipCount = requireNonNegative(sqlSkipCount);
        this.sqlLimitCount = requireNonNegative(sqlLimitCount);
    }

    @Override
    public int getPipelineReductions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSqlWhileCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSqlOrderCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSqlSkipCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSqlLimitCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
