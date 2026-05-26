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
package com.speedment.runtime.join.internal.component.stream.sql;

import com.speedment.common.function.Function10;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.db.SqlFunction;
import com.speedment.runtime.join.Join;
import com.speedment.runtime.join.internal.component.stream.SqlAdapterMapper;
import com.speedment.runtime.join.stage.Stage;
import com.speedment.runtime.join.trait.HasCreateJoin10;
import java.sql.ResultSet;
import java.util.List;

/**
 * @author Per Minborg
 */
public final class SqlHasCreateJoin10 extends AbstractSqlHasCreateJoin implements HasCreateJoin10 {

    public SqlHasCreateJoin10(final DbmsHandlerComponent dbmsHandlerComponent, final Project project, final SqlAdapterMapper sqlAdapterMapper, final boolean allowStreamIteratorAndSpliterator) {
        super(dbmsHandlerComponent, project, sqlAdapterMapper, allowStreamIteratorAndSpliterator);
    }

    @Override
    public <T0, T1, T2, T3, T4, T5, T6, T7, T8, T9, T> Join<T> createJoin(final List<Stage<?>> stages, final Function10<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9, T> constructor, final TableIdentifier<T0> t0, final TableIdentifier<T1> t1, final TableIdentifier<T2> t2, final TableIdentifier<T3> t3, final TableIdentifier<T4> t4, final TableIdentifier<T5> t5, final TableIdentifier<T6> t6, final TableIdentifier<T7> t7, final TableIdentifier<T8> t8, final TableIdentifier<T9> t9) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
