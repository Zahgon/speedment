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
package com.speedment.tool.config;

import com.speedment.runtime.config.ForeignKey;
import com.speedment.runtime.config.ForeignKeyColumn;
import com.speedment.runtime.config.ForeignKeyColumnUtil;
import com.speedment.tool.config.component.DocumentPropertyComponentUtil;
import com.speedment.tool.config.mutator.DocumentPropertyMutator;
import com.speedment.tool.config.mutator.ForeignKeyColumnPropertyMutator;
import com.speedment.tool.config.trait.*;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.property.StringProperty;
import java.util.List;
import java.util.Optional;
import static com.speedment.tool.config.internal.util.ImmutableListUtil.concat;
import static javafx.beans.binding.Bindings.createObjectBinding;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class ForeignKeyColumnProperty extends AbstractChildDocumentProperty<ForeignKey, ForeignKeyColumnProperty> implements ForeignKeyColumn, HasExpandedProperty, HasIdProperty, HasNameProperty, HasOrdinalPositionProperty, HasColumnProperty, HasNameProtectedProperty {

    public final StringProperty foreignDatabaseNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getForeignDatabaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final StringProperty foreignSchemaNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getForeignSchemaName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ForeignKeyColumnProperty(ForeignKey parent) {
        super(parent);
    }

    public final StringProperty foreignTableNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getForeignTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final StringProperty foreignColumnNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getForeignColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ObjectBinding<TableProperty> foreignTableProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TableProperty> findForeignTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ObjectBinding<ColumnProperty> foreignColumnProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ColumnProperty> findForeignColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ForeignKeyColumnPropertyMutator mutator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> keyPathEndingWith(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
