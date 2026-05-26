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

import com.speedment.runtime.config.*;
import com.speedment.tool.config.component.DocumentPropertyComponentUtil;
import com.speedment.tool.config.mutator.DocumentPropertyMutator;
import com.speedment.tool.config.mutator.TablePropertyMutator;
import com.speedment.tool.config.trait.*;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import java.util.List;
import java.util.stream.Stream;
import static com.speedment.tool.config.internal.util.ImmutableListUtil.concat;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class TableProperty extends AbstractChildDocumentProperty<Schema, TableProperty> implements Table, HasEnabledProperty, HasExpandedProperty, HasIdProperty, HasNameProperty, HasAliasProperty, HasPackageNameProperty, HasNameProtectedProperty {

    public TableProperty(Schema parent) {
        super(parent);
    }

    public ObservableList<ColumnProperty> columnsProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableList<IndexProperty> indexesProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableList<ForeignKeyProperty> foreignKeysProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableList<PrimaryKeyColumnProperty> primaryKeyColumnsProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringProperty nameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Column> columns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Index> indexes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<ForeignKey> foreignKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<PrimaryKeyColumn> primaryKeyColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TablePropertyMutator mutator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> keyPathEndingWith(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
