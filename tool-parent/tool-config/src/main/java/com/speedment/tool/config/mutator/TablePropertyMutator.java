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
package com.speedment.tool.config.mutator;

import com.speedment.runtime.config.mutator.TableMutator;
import com.speedment.tool.config.*;
import com.speedment.tool.config.mutator.trait.HasAliasPropertyMutator;
import com.speedment.tool.config.mutator.trait.HasEnabledPropertyMutator;
import com.speedment.tool.config.mutator.trait.HasNamePropertyMutator;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class TablePropertyMutator extends TableMutator<TableProperty> implements HasEnabledPropertyMutator<TableProperty>, HasNamePropertyMutator<TableProperty>, HasAliasPropertyMutator<TableProperty> {

    TablePropertyMutator(TableProperty table) {
        super(table);
    }

    @Override
    public ColumnProperty addNewColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexProperty addNewIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ForeignKeyProperty addNewForeignKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimaryKeyColumnProperty addNewPrimaryKeyColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
