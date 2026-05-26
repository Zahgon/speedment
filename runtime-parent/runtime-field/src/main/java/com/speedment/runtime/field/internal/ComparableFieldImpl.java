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
package com.speedment.runtime.field.internal;

import com.speedment.runtime.config.identifier.ColumnIdentifier;
import com.speedment.runtime.field.ComparableField;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.comparator.NullOrder;
import com.speedment.runtime.field.internal.comparator.ReferenceFieldComparatorImpl;
import com.speedment.runtime.field.internal.predicate.reference.*;
import com.speedment.runtime.field.method.ReferenceGetter;
import com.speedment.runtime.field.method.ReferenceSetter;
import com.speedment.runtime.field.predicate.FieldPredicate;
import com.speedment.runtime.field.predicate.Inclusion;
import com.speedment.runtime.field.predicate.SpeedmentPredicate;
import com.speedment.runtime.typemapper.TypeMapper;
import java.util.Collection;
import static com.speedment.runtime.field.internal.util.CollectionUtil.collectionToSet;
import static java.util.Objects.requireNonNull;

/**
 * @param <ENTITY> the entity type
 * @param <D>      the database type
 * @param <V>      the field value type
 *
 * @author  Per Minborg
 * @author  Emil Forslund
 *
 * @since   2.2.0
 */
public final class ComparableFieldImpl<ENTITY, D, V extends Comparable<? super V>> implements ComparableField<ENTITY, D, V>, FieldComparator<ENTITY> {

    private final ColumnIdentifier<ENTITY> identifier;

    private final ReferenceGetter<ENTITY, V> getter;

    private final ReferenceSetter<ENTITY, V> setter;

    private final TypeMapper<D, V> typeMapper;

    private final boolean unique;

    private final String tableAlias;

    public ComparableFieldImpl(ColumnIdentifier<ENTITY> identifier, ReferenceGetter<ENTITY, V> getter, ReferenceSetter<ENTITY, V> setter, TypeMapper<D, V> typeMapper, boolean unique) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.typeMapper = requireNonNull(typeMapper);
        this.unique = unique;
        this.tableAlias = identifier.getTableId();
    }

    private ComparableFieldImpl(final ColumnIdentifier<ENTITY> identifier, final ReferenceGetter<ENTITY, V> getter, final ReferenceSetter<ENTITY, V> setter, final TypeMapper<D, V> typeMapper, final boolean unique, final String tableAlias) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.typeMapper = requireNonNull(typeMapper);
        this.unique = unique;
        this.tableAlias = requireNonNull(tableAlias);
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                Getters                                 //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public ColumnIdentifier<ENTITY> identifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceSetter<ENTITY, V> setter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceGetter<ENTITY, V> getter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeMapper<D, V> typeMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUnique() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String tableAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ComparableField<ENTITY, D, V> tableAlias(String tableAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                              Comparators                               //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public FieldComparator<ENTITY> comparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldComparator<ENTITY> comparatorNullFieldsFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Field<ENTITY> getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NullOrder getNullOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReversed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldComparator<ENTITY> reversed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ENTITY first, ENTITY second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                               Operators                                //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public FieldPredicate<ENTITY> isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldPredicate<ENTITY> equal(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEqual(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterThan(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterOrEqual(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessThan(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessOrEqual(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> between(V start, V end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notBetween(V start, V end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> in(Collection<V> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notIn(Collection<V> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
