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
package com.speedment.generator.standard.util;

import com.speedment.common.codegen.model.Interface;
import com.speedment.common.injector.Injector;
import com.speedment.generator.standard.StandardTranslatorKey;
import com.speedment.generator.translator.JavaClassTranslator;
import com.speedment.generator.translator.component.CodeGenerationComponent;
import com.speedment.runtime.config.Column;
import com.speedment.runtime.config.ForeignKey;
import com.speedment.runtime.config.ForeignKeyColumn;
import com.speedment.runtime.config.Table;
import com.speedment.runtime.core.exception.SpeedmentException;
import java.util.NoSuchElementException;
import static com.speedment.runtime.config.util.DocumentUtil.ancestor;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public final class FkHolder {

    private final CodeGenerationComponent codeGenerationComponent;

    private final ForeignKey fk;

    private final ForeignKeyColumn fkc;

    private final Column column;

    private final Table table;

    private final Column foreignColumn;

    private final Table foreignTable;

    public FkHolder(Injector injector, ForeignKey fk) {
        requireNonNull(injector);
        requireNonNull(fk);
        this.codeGenerationComponent = injector.getOrThrow(CodeGenerationComponent.class);
        this.fk = fk;
        this.fkc = fk.foreignKeyColumns().findFirst().orElseThrow(this::noEnabledForeignKeyException);
        this.column = fkc.findColumnOrThrow();
        this.table = ancestor(column, Table.class).orElseThrow(NoSuchElementException::new);
        this.foreignColumn = fkc.findForeignColumn().orElseThrow(this::foreignKeyWasNullException);
        this.foreignTable = fkc.findForeignTable().orElseThrow(this::foreignKeyWasNullException);
    }

    public Column getColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Table getTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Column getForeignColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Table getForeignTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaClassTranslator<Table, Interface> getEmt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaClassTranslator<Table, Interface> getForeignEmt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IllegalStateException noEnabledForeignKeyException() {
        return new IllegalStateException("FK " + fk.getId() + " does not have an enabled ForeignKeyColumn");
    }

    private SpeedmentException foreignKeyWasNullException() {
        return new SpeedmentException("Could not find referenced foreign column '" + fkc.getForeignColumnName() + "' in table '" + fkc.getForeignTableName() + "'.");
    }
}
