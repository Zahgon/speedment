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
package com.speedment.plugins.enums.internal.ui;

import com.speedment.runtime.config.identifier.ColumnIdentifier;
import static java.util.Objects.requireNonNull;

final class TempColumnIdentifier implements ColumnIdentifier<String> {

    private final String dbms;

    private final String schema;

    private final String table;

    private final String column;

    TempColumnIdentifier(final String dbms, final String schema, final String table, final String column) {
        this.dbms = requireNonNull(dbms);
        this.schema = requireNonNull(schema);
        this.table = requireNonNull(table);
        this.column = requireNonNull(column);
    }

    @Override
    public String getDbmsId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTableId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
