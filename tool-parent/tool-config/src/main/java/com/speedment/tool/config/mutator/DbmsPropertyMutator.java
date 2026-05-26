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

import com.speedment.runtime.config.mutator.DbmsMutator;
import com.speedment.tool.config.DbmsProperty;
import com.speedment.tool.config.SchemaProperty;
import com.speedment.tool.config.mutator.trait.HasEnabledPropertyMutator;
import com.speedment.tool.config.mutator.trait.HasNamePropertyMutator;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class DbmsPropertyMutator extends DbmsMutator<DbmsProperty> implements HasEnabledPropertyMutator<DbmsProperty>, HasNamePropertyMutator<DbmsProperty> {

    DbmsPropertyMutator(DbmsProperty dbms) {
        super(dbms);
    }

    @Override
    public void setTypeName(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setIpAddress(String ipAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPort(Integer port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SchemaProperty addNewSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
