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
package com.speedment.runtime.config.mutator;

import com.speedment.runtime.config.Column;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.Document;
import com.speedment.runtime.config.ForeignKey;
import com.speedment.runtime.config.ForeignKeyColumn;
import com.speedment.runtime.config.Index;
import com.speedment.runtime.config.IndexColumn;
import com.speedment.runtime.config.PrimaryKeyColumn;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Schema;
import com.speedment.runtime.config.Table;

/**
 * @author       Per Minborg
 * @param <DOC>  document type
 */
public interface DocumentMutator<DOC extends Document> {

    DOC document();

    void put(String key, Object value);

    static ColumnMutator<Column> of(Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static DbmsMutator<Dbms> of(Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ForeignKeyColumnMutator<ForeignKeyColumn> of(ForeignKeyColumn fkcolumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ForeignKeyMutator<ForeignKey> of(ForeignKey fk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IndexColumnMutator<IndexColumn> of(IndexColumn indexColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IndexMutator<Index> of(Index index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static PrimaryKeyColumnMutator<PrimaryKeyColumn> of(PrimaryKeyColumn pkColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ProjectMutator<Project> of(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static SchemaMutator<Schema> of(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TableMutator<Table> of(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
