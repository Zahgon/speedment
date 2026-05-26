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
import com.speedment.runtime.field.EnumForeignKeyField;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.comparator.NullOrder;
import com.speedment.runtime.field.internal.comparator.ReferenceFieldComparatorImpl;
import com.speedment.runtime.field.internal.method.BackwardFinderImpl;
import com.speedment.runtime.field.internal.method.FindFromNullableReference;
import com.speedment.runtime.field.internal.method.FindFromReference;
import com.speedment.runtime.field.internal.predicate.AlwaysFalsePredicate;
import com.speedment.runtime.field.internal.predicate.enums.EnumIsNotNullPredicate;
import com.speedment.runtime.field.internal.predicate.enums.EnumIsNullPredicate;
import com.speedment.runtime.field.internal.predicate.reference.ReferenceEqualPredicate;
import com.speedment.runtime.field.internal.predicate.reference.ReferenceInPredicate;
import com.speedment.runtime.field.method.BackwardFinder;
import com.speedment.runtime.field.method.FindFrom;
import com.speedment.runtime.field.method.FindFromNullable;
import com.speedment.runtime.field.method.ReferenceGetter;
import com.speedment.runtime.field.method.ReferenceSetter;
import com.speedment.runtime.field.predicate.Inclusion;
import com.speedment.runtime.field.predicate.SpeedmentPredicate;
import com.speedment.runtime.field.trait.HasComparableOperators;
import com.speedment.runtime.typemapper.TypeMapper;
import java.util.Collection;
import java.util.EnumSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import static java.util.Objects.requireNonNull;

/**
 * Default implementation of the {@link EnumForeignKeyField}-interface.
 *
 * @author Emil Forslund
 * @since  3.0.10
 */
public final class EnumForeignKeyFieldImpl<ENTITY, D, E extends Enum<E>, FK> implements EnumForeignKeyField<ENTITY, D, E, FK>, FieldComparator<ENTITY> {

    public static final String UNKNOWN_INCLUSION = "Unknown inclusion";

    private final ColumnIdentifier<ENTITY> identifier;

    private final ReferenceGetter<ENTITY, E> getter;

    private final ReferenceSetter<ENTITY, E> setter;

    private final TypeMapper<D, E> typeMapper;

    private final HasComparableOperators<FK, E> referenced;

    private final Function<E, String> enumToString;

    private final Function<String, E> stringToEnum;

    private final Class<E> enumClass;

    private final EnumSet<E> constants;

    private final String tableAlias;

    public EnumForeignKeyFieldImpl(final ColumnIdentifier<ENTITY> identifier, final ReferenceGetter<ENTITY, E> getter, final ReferenceSetter<ENTITY, E> setter, final TypeMapper<D, E> typeMapper, final HasComparableOperators<FK, E> referenced, final Function<E, String> enumToString, final Function<String, E> stringToEnum, final Class<E> enumClass) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.typeMapper = requireNonNull(typeMapper);
        this.referenced = requireNonNull(referenced);
        this.enumToString = requireNonNull(enumToString);
        this.stringToEnum = requireNonNull(stringToEnum);
        this.enumClass = requireNonNull(enumClass);
        this.constants = EnumSet.allOf(enumClass);
        this.tableAlias = identifier.getTableId();
    }

    private EnumForeignKeyFieldImpl(final ColumnIdentifier<ENTITY> identifier, final ReferenceGetter<ENTITY, E> getter, final ReferenceSetter<ENTITY, E> setter, final TypeMapper<D, E> typeMapper, final HasComparableOperators<FK, E> referenced, final Function<E, String> enumToString, final Function<String, E> stringToEnum, final Class<E> enumClass, final String tableAlias) {
        this.identifier = requireNonNull(identifier);
        this.getter = requireNonNull(getter);
        this.setter = requireNonNull(setter);
        this.typeMapper = requireNonNull(typeMapper);
        this.referenced = requireNonNull(referenced);
        this.enumToString = requireNonNull(enumToString);
        this.stringToEnum = requireNonNull(stringToEnum);
        this.enumClass = requireNonNull(enumClass);
        this.constants = EnumSet.allOf(enumClass);
        this.tableAlias = requireNonNull(tableAlias);
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                Getters                                 //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public Class<E> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EnumSet<E> constants() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ColumnIdentifier<ENTITY> identifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceSetter<ENTITY, E> setter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReferenceGetter<ENTITY, E> getter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeMapper<D, E> typeMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function<String, E> stringToEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function<E, String> enumToString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUnique() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HasComparableOperators<FK, E> getReferencedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BackwardFinder<FK, ENTITY> backwardFinder(TableIdentifier<ENTITY> identifier, Supplier<Stream<ENTITY>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FindFrom<ENTITY, FK> finder(TableIdentifier<FK> identifier, Supplier<Stream<FK>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FindFromNullable<ENTITY, FK> nullableFinder(TableIdentifier<FK> identifier, Supplier<Stream<FK>> streamSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String tableAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EnumForeignKeyField<ENTITY, D, E, FK> tableAlias(String tableAlias) {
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
    //                              Predicates                                //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public EnumIsNullPredicate<ENTITY, D, E> isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EnumIsNotNullPredicate<ENTITY, D, E> isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> equal(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEqual(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessThan(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> lessOrEqual(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterThan(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> greaterOrEqual(E value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> between(E start, E end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notBetween(E start, E end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> in(Collection<E> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notIn(Collection<E> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                           String Predicates                            //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public SpeedmentPredicate<ENTITY> equal(String value) {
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
    public SpeedmentPredicate<ENTITY> notBetween(String start, String end, Inclusion inclusion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> isEmpty() {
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
    public SpeedmentPredicate<ENTITY> startsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> endsWith(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> endsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> contains(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> containsIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> isNotEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEqualIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notStartsWith(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEndsWith(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notContains(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notStartsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notEndsWithIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedmentPredicate<ENTITY> notContainsIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                            Internal Methods                            //
    ////////////////////////////////////////////////////////////////////////////
    private SpeedmentPredicate<ENTITY> toEntityPredicate(Predicate<E> predicate) {
        final EnumSet<E> valid = evaluate(predicate);
        switch(valid.size()) {
            case 0:
                return new AlwaysFalsePredicate<>(this);
            case 1:
                return new ReferenceEqualPredicate<>(this, valid.iterator().next());
            default:
                return new ReferenceInPredicate<>(this, valid);
        }
    }

    private EnumSet<E> evaluate(Predicate<E> predicate) {
        final EnumSet<E> result = EnumSet.noneOf(enumClass);
        constants.stream().filter(predicate).forEach(result::add);
        return result;
    }
}
