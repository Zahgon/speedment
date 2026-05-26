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
package com.speedment.runtime.join.internal.component.join;

import com.speedment.common.function.Function9;
import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.field.trait.HasComparableOperators;
import com.speedment.runtime.join.Join;
import com.speedment.runtime.join.builder.JoinBuilder10;
import com.speedment.runtime.join.builder.JoinBuilder9;
import com.speedment.runtime.join.stage.JoinType;
import com.speedment.runtime.join.stage.Stage;
import java.util.List;
import static java.util.Objects.requireNonNull;

/**
 * @author Per Minborg
 */
final class JoinBuilder9Impl<T0, T1, T2, T3, T4, T5, T6, T7, T8> extends AbstractJoinBuilder<T8, JoinBuilder9<T0, T1, T2, T3, T4, T5, T6, T7, T8>> implements JoinBuilder9<T0, T1, T2, T3, T4, T5, T6, T7, T8> {

    JoinBuilder9Impl(AbstractJoinBuilder<?, ?> previousStage, StageBean<T8> current) {
        super(previousStage, current);
    }

    @Override
    public <T9> AfterJoin<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9> innerJoinOn(HasComparableOperators<T9, ?> joinedField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T9> AfterJoin<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9> leftJoinOn(HasComparableOperators<T9, ?> joinedField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T9> AfterJoin<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9> rightJoinOn(HasComparableOperators<T9, ?> joinedField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T9> JoinBuilder10<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9> crossJoin(TableIdentifier<T9> joinedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final class AfterJoinImpl<T9> extends BaseAfterJoin<T9, JoinBuilder10<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9>> implements AfterJoin<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9> {

        private AfterJoinImpl(StageBean<T9> stageBean) {
            super(JoinBuilder9Impl.this, stageBean, JoinBuilder10Impl::new);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Join<T> build(Function9<T0, T1, T2, T3, T4, T5, T6, T7, T8, T> constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
