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
package com.speedment.runtime.core.internal.db;

import com.speedment.runtime.config.Column;
import com.speedment.runtime.core.db.DbmsColumnHandler;
import com.speedment.runtime.core.db.DbmsTypeDefault;
import com.speedment.runtime.core.db.metadata.TypeInfoMetaData;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import static com.speedment.common.invariant.LongRangeUtil.requireNonNegative;

public final class DbmsTypeDefaultImpl implements DbmsTypeDefault {

    private static final DbmsColumnHandler DEFAULT_COLUMN_HANDLER = new DbmsColumnHandler() {

        @Override
        public Predicate<Column> excludedInInsertStatement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Predicate<Column> excludedInUpdateStatement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    @Override
    public String getResultSetTableSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaTableDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getInitialQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TypeInfoMetaData> getDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getDefaultDbmsName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsColumnHandler getColumnHandler() {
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
