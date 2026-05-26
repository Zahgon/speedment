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
package com.speedment.runtime.core.internal.stream.builder.streamterminator;

import com.speedment.runtime.core.component.sql.SqlStreamOptimizerInfo;
import com.speedment.runtime.core.db.AsynchronousQueryResult;
import com.speedment.runtime.core.db.DbmsType;
import com.speedment.runtime.core.db.FieldPredicateView;
import com.speedment.runtime.core.db.SqlPredicateFragment;
import com.speedment.runtime.core.internal.stream.builder.action.reference.FilterAction;
import com.speedment.runtime.core.internal.stream.builder.action.reference.SortedComparatorAction;
import com.speedment.runtime.core.internal.util.Cast;
import com.speedment.runtime.core.stream.Pipeline;
import com.speedment.runtime.core.stream.action.Action;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.comparator.CombinedComparator;
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.predicate.CombinedPredicate;
import com.speedment.runtime.field.predicate.FieldPredicate;
import com.speedment.runtime.field.predicate.PredicateType;
import com.speedment.runtime.typemapper.TypeMapper;
import com.speedment.runtime.typemapper.TypeMapper.Ordering;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

/**
 * @author pemi
 */
public final class StreamTerminatorUtil {

    private StreamTerminatorUtil() {
    }

    public static <T extends Pipeline, ENTITY> List<FieldPredicate<ENTITY>> topLevelAndPredicates(T initialPipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static <ENTITY> List<FieldPredicate<?>> andPredicates(FilterAction<ENTITY> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Set<PredicateType> NON_COMPARATIVE_PREDICATES = EnumSet.complementOf(EnumSet.of(PredicateType.BETWEEN, PredicateType.GREATER_OR_EQUAL, PredicateType.GREATER_THAN, PredicateType.LESS_OR_EQUAL, PredicateType.LESS_THAN, PredicateType.NOT_BETWEEN));

    public static <ENTITY> boolean isContainingOnlyFieldPredicate(Predicate<ENTITY> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSortedActionWithFieldPredicate(Action<?, ?> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <ENTITY> void modifySource(final List<FieldPredicate<ENTITY>> predicateBuilders, final SqlStreamOptimizerInfo<ENTITY> info, final AsynchronousQueryResult<ENTITY> query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <ENTITY> List<FieldPredicate<ENTITY>> optimize(List<FieldPredicate<ENTITY>> list) {
        return list.stream().filter(// Fix #495
        sp -> sp.getPredicateType() != PredicateType.ALWAYS_TRUE).collect(toList());
    }

    public interface RenderResult {

        String getSql();

        List<Object> getValues();
    }

    private static final class RenderResultImpl implements RenderResult {

        private final String sql;

        private final List<Object> values;

        RenderResultImpl(String sql, List<Object> values) /*, Pipeline pipeline*/
        {
            this.sql = sql;
            this.values = values;
        }

        @Override
        public String getSql() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<Object> getValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static <ENTITY> RenderResult renderSqlWhere(final DbmsType dbmsType, final Function<Field<ENTITY>, String> columnNamer, final Function<Field<ENTITY>, Class<?>> columnDbTypeFunction, final List<Predicate<ENTITY>> predicates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // See JoinSqlUtil::renderPredicateHelper for JOIN streams
    private static <ENTITY> void renderSqlWhereHelper(final FieldPredicateView spv, final Function<Field<ENTITY>, String> columnNamer, final Function<Field<ENTITY>, Class<?>> columnDbTypeFunction, final StringBuilder sql, final List<Object> values, final Predicate<ENTITY> predicate) {
        if (predicate instanceof FieldPredicate) {
            final FieldPredicate<ENTITY> fieldPredicate = (FieldPredicate<ENTITY>) predicate;
            final SqlPredicateFragment fragment = spv.transform(columnNamer, columnDbTypeFunction, fieldPredicate);
            final Field<ENTITY> referenceFieldTrait = fieldPredicate.getField();
            @SuppressWarnings("unchecked")
            final TypeMapper<Object, Object> tm = (TypeMapper<Object, Object>) referenceFieldTrait.typeMapper();
            sql.append(fragment.getSql());
            fragment.objects().map(tm::toDatabaseType).forEachOrdered(values::add);
        } else if (predicate instanceof CombinedPredicate) {
            final CombinedPredicate<ENTITY> combinedPredicate = (CombinedPredicate<ENTITY>) predicate;
            final StringBuilder internalSql = new StringBuilder();
            final List<Object> internalValues = new ArrayList<>();
            final AtomicInteger cnt = new AtomicInteger();
            combinedPredicate.stream().forEachOrdered(internalPredicate -> {
                if (cnt.getAndIncrement() != 0) {
                    internalSql.append(" ").append(combinedPredicate.getType().toString()).append(" ");
                }
                @SuppressWarnings("unchecked")
                final Predicate<ENTITY> castedInternalPredicate = (Predicate<ENTITY>) internalPredicate;
                renderSqlWhereHelper(spv, columnNamer, columnDbTypeFunction, internalSql, internalValues, castedInternalPredicate);
            });
            sql.append("(").append(internalSql).append(")");
            values.addAll(internalValues);
        } else {
            throw new IllegalArgumentException("A predicate that is nether an instanceof FieldPredicate nor CombinedPredicate was given:" + predicate.toString());
        }
    }
}
