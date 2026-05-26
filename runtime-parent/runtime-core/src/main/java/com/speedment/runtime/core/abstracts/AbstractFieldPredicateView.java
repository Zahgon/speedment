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
package com.speedment.runtime.core.abstracts;

import static com.speedment.runtime.field.util.PredicateOperandUtil.getFirstOperandAsRaw;
import static com.speedment.runtime.field.util.PredicateOperandUtil.getFirstOperandAsRawSet;
import static com.speedment.runtime.field.util.PredicateOperandUtil.getInclusionOperand;
import static com.speedment.runtime.field.util.PredicateOperandUtil.getSecondOperand;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import com.speedment.runtime.core.db.FieldPredicateView;
import com.speedment.runtime.core.db.SqlPredicateFragment;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.predicate.FieldPredicate;
import com.speedment.runtime.field.predicate.Inclusion;
import com.speedment.runtime.field.predicate.PredicateType;
import java.util.Collection;
import java.util.Set;
import java.util.function.Function;

/**
 * @author Per Minborg
 * @author Emil Forslund
 */
public abstract class AbstractFieldPredicateView implements FieldPredicateView {

    private static final String LESS_THAN_WILDCARD = " < ?";

    private static final String LESS_OR_EQUAL_WILDCARD = " <= ?";

    private static final String GREATER_THAN_WILDCARD = " > ?";

    private static final String GREATER_OR_EQUAL_WILDCARD = " >= ?";

    private static final String NOT = "NOT";

    protected abstract SqlPredicateFragment equalIgnoreCaseHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment startsWithHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment startsWithIgnoreCaseHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment endsWithHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment endsWithIgnoreCaseHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment containsHelper(String cn, FieldPredicate<?> model, boolean negated);

    protected abstract SqlPredicateFragment containsIgnoreCaseHelper(String cn, FieldPredicate<?> model, boolean negated);

    @Override
    public <ENTITY> SqlPredicateFragment transform(final Function<Field<ENTITY>, String> columnNamer, final Function<Field<ENTITY>, Class<?>> columnDbTypeFunction, final FieldPredicate<ENTITY> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <ENTITY> SqlPredicateFragment render(final Function<Field<ENTITY>, String> columnNamer, final Function<Field<ENTITY>, Class<?>> columnDbTypeFunction, final FieldPredicate<ENTITY> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment alwaysTrue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment alwaysFalse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment isNull(String cn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment isNotNull(String cn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment equal(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notEqual(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment greaterThan(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment greaterOrEqual(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment lessThan(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment lessOrEqual(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment between(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notBetween(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment in(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notIn(String cn, Class<?> dbClass, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                             String Operations                          //
    ////////////////////////////////////////////////////////////////////////////
    protected SqlPredicateFragment equalIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notEqualIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment startsWith(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notStartsWith(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment startsWithIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notStartsWithIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment endsWith(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notEndsWith(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment endsWithIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notEndsWithIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment contains(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notContains(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment containsIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notContainsIgnoreCase(String cn, FieldPredicate<?> model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment isEmpty(String cn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment isNotEmpty(String cn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                          Static Constructors                           //
    ////////////////////////////////////////////////////////////////////////////
    protected static SqlPredicateFragment of(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SqlPredicateFragment of(String sql, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SqlPredicateFragment of(String sql, Collection<Object> objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SqlPredicateFragment of(String sql, boolean negated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SqlPredicateFragment of(String sql, Object object, boolean negated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SqlPredicateFragment of(String sql, Collection<Object> objects, boolean negated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                             Helper Methods                             //
    ////////////////////////////////////////////////////////////////////////////
    protected SqlPredicateFragment equalHelper(String cn, Object argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment notEqualHelper(String cn, Object argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SqlPredicateFragment betweenHelper(String cn, FieldPredicate<?> model, boolean negated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SqlPredicateFragment predicate(String cn, FieldPredicate<?> model, boolean negated, String greaterThanWildcard, String lessThanWildcard) {
        return of("((" + cn + greaterThanWildcard + ") AND (" + cn + lessThanWildcard + "))", negated).add(getFirstOperandAsRaw(model)).add(getSecondOperand(model));
    }

    protected SqlPredicateFragment inHelper(String cn, FieldPredicate<?> model, boolean negated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
