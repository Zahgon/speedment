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
import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.StringField;
import com.speedment.runtime.field.StringForeignKeyField;
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.comparator.NullOrder;
import com.speedment.runtime.field.internal.comparator.ReferenceFieldComparatorImpl;
import com.speedment.runtime.field.internal.method.BackwardFinderImpl;
import com.speedment.runtime.field.internal.method.FindFromNullableReference;
import com.speedment.runtime.field.internal.method.FindFromReference;
import com.speedment.runtime.field.internal.predicate.reference.*;
import com.speedment.runtime.field.internal.predicate.string.*;
import com.speedment.runtime.field.method.BackwardFinder;
import com.speedment.runtime.field.method.FindFrom;
import com.speedment.runtime.field.method.FindFromNullable;
import com.speedment.runtime.field.method.ReferenceGetter;
import com.speedment.runtime.field.method.ReferenceSetter;
import com.speedment.runtime.field.predicate.FieldIsNotNullPredicate;
import com.speedment.runtime.field.predicate.FieldIsNullPredicate;
import com.speedment.runtime.field.predicate.FieldPredicate;
import com.speedment.runtime.field.predicate.Inclusion;
import com.speedment.runtime.field.predicate.SpeedmentPredicate;
import com.speedment.runtime.typemapper.TypeMapper;
import java.util.Collection;
import java.util.function.Supplier;
import java.util.stream.Stream;
import static com.speedment.runtime.field.internal.util.CollectionUtil.collectionToSet;
import static java.util.Objects.requireNonNull;

/**
 * @param <ENTITY>     the entity type
 * @param <D>          the database type
 * @param <FK_ENTITY>  the foreign entity type
 *
 * @author  Per Minborg
 * @author  Emil Forslund
 * @since   2.2.0
 */
public final class StringForeignKeyFieldImpl<ENTITY, D, FK_ENTITY> implements StringForeignKeyField<ENTITY, D, FK_ENTITY>, FieldComparator<ENTITY> {

    private final ColumnIdentifier<ENTITY> identifier;

    private final ReferenceGetter<ENTITY, String> getter;

    private final ReferenceSetter<ENTITY, String> setter;

    private final StringField<FK_ENTITY, D> referenced;

    private final TypeMapper<D, String> typeMapper;

    private final boolean unique;

    private final String tableAlias;

    public StringForeignKeyFieldImpl(final ColumnIdentifier<ENTITY> identifier, final ReferenceGetter<ENTITY, String> getter, final ReferenceSetter<ENTITY, String> setter, final StringField<FK_ENTITY, D> referenced, final TypeMapper<D, String> typeMapper, final boolean unique) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.referenced = requireNonNull(referenced);
        this.typeMapper = requireNonNull(typeMapper);
        this.unique = unique;
        this.tableAlias = identifier.getTableId();
    }

    private StringForeignKeyFieldImpl(final ColumnIdentifier<ENTITY> identifier, final ReferenceGetter<ENTITY, String> getter, final ReferenceSetter<ENTITY, String> setter, final StringField<FK_ENTITY, D> referenced, final TypeMapper<D, String> typeMapper, final boolean unique, final String tableAlias) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.referenced = requireNonNull(referenced);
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
    public ReferenceSetter<ENTITY, String> setter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceGetter<ENTITY, String> getter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringField<FK_ENTITY, D> getReferencedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BackwardFinder<FK_ENTITY, ENTITY> backwardFinder(TableIdentifier<ENTITY> identifier, Supplier<Stream<ENTITY>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FindFrom<ENTITY, FK_ENTITY> finder(TableIdentifier<FK_ENTITY> identifier, Supplier<Stream<FK_ENTITY>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FindFromNullable<ENTITY, FK_ENTITY> nullableFinder(TableIdentifier<FK_ENTITY> identifier, Supplier<Stream<FK_ENTITY>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeMapper<D, String> typeMapper() {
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
    public StringForeignKeyField<ENTITY, D, FK_ENTITY> tableAlias(String tableAlias) {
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
    public FieldIsNullPredicate<ENTITY, String> isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldIsNotNullPredicate<ENTITY, String> isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldPredicate<ENTITY> equal(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterThan(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterOrEqual(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> between(String start, String end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> in(Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEqual(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessThan(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessOrEqual(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notBetween(String start, String end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notIn(Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> equalIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> startsWith(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> endsWith(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> contains(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> startsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> endsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> containsIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
