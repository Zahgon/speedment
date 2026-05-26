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
package com.speedment.runtime.field.internal.comparator;

import com.speedment.runtime.field.ComparableField;
import com.speedment.runtime.field.Field;
import com.speedment.runtime.field.comparator.CombinedComparator;
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.comparator.NullOrder;
import com.speedment.runtime.field.method.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static java.util.Objects.requireNonNull;

/**
 * Default implementation of the {@link CombinedComparator}-interface.
 *
 * @author Emil Forslund
 * @since  3.0.11
 */
public final class CombinedComparatorImpl<ENTITY> implements CombinedComparator<ENTITY> {

    private final List<FieldComparator<? super ENTITY>> comparators;

    public CombinedComparatorImpl(final List<FieldComparator<? super ENTITY>> comparators) {
        this.comparators = requireNonNull(comparators);
    }

    @Override
    public Stream<FieldComparator<? super ENTITY>> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ENTITY o1, ENTITY o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CombinedComparator<ENTITY> reversed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comparator<ENTITY> thenComparing(Comparator<? super ENTITY> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Comparator<ENTITY> thenComparing(final Function<? super ENTITY, ? extends U> keyExtractor, final Comparator<? super U> keyComparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U extends Comparable<? super U>> Comparator<ENTITY> thenComparing(Function<? super ENTITY, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comparator<ENTITY> thenComparingInt(ToIntFunction<? super ENTITY> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comparator<ENTITY> thenComparingLong(ToLongFunction<? super ENTITY> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comparator<ENTITY> thenComparingDouble(ToDoubleFunction<? super ENTITY> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Comparator<ENTITY> then(Comparator<? super ENTITY> other) {
        if (other instanceof FieldComparator) {
            @SuppressWarnings("unchecked")
            final FieldComparator<? super ENTITY> fc = (FieldComparator<? super ENTITY>) other;
            final List<FieldComparator<? super ENTITY>> copy = new ArrayList<>(comparators);
            copy.add(fc);
            return new CombinedComparatorImpl<>(copy);
        } else if (other instanceof CombinedComparator) {
            @SuppressWarnings("unchecked")
            final CombinedComparator<? super ENTITY> cc = (CombinedComparator<? super ENTITY>) other;
            final List<FieldComparator<? super ENTITY>> copy = new ArrayList<>(comparators);
            cc.stream().forEachOrdered(copy::add);
            return new CombinedComparatorImpl<>(copy);
        } else {
            return (a, b) -> {
                final int c = compare(a, b);
                return c == 0 ? other.compare(a, b) : c;
            };
        }
    }

    private <D, V extends Comparable<? super V>> Optional<Comparator<ENTITY>> then(Getter<? super ENTITY> getter) {
        if (getter instanceof GetByte) {
            @SuppressWarnings("unchecked")
            final GetByte<ENTITY, D> casted = (GetByte<ENTITY, D>) getter;
            return Optional.of(then(new ByteFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetShort) {
            @SuppressWarnings("unchecked")
            final GetShort<ENTITY, D> casted = (GetShort<ENTITY, D>) getter;
            return Optional.of(then(new ShortFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetInt) {
            @SuppressWarnings("unchecked")
            final GetInt<ENTITY, D> casted = (GetInt<ENTITY, D>) getter;
            return Optional.of(then(new IntFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetLong) {
            @SuppressWarnings("unchecked")
            final GetLong<ENTITY, D> casted = (GetLong<ENTITY, D>) getter;
            return Optional.of(then(new LongFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetFloat) {
            @SuppressWarnings("unchecked")
            final GetFloat<ENTITY, D> casted = (GetFloat<ENTITY, D>) getter;
            return Optional.of(then(new FloatFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetDouble) {
            @SuppressWarnings("unchecked")
            final GetDouble<ENTITY, D> casted = (GetDouble<ENTITY, D>) getter;
            return Optional.of(then(new DoubleFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetChar) {
            @SuppressWarnings("unchecked")
            final GetChar<ENTITY, D> casted = (GetChar<ENTITY, D>) getter;
            return Optional.of(then(new CharFieldComparatorImpl<>(casted.getField())));
        } else if (getter instanceof GetReference) {
            @SuppressWarnings("unchecked")
            final GetReference<ENTITY, D, V> casted = (GetReference<ENTITY, D, V>) getter;
            final Field<ENTITY> field = casted.getField();
            if (field instanceof ComparableField) {
                return Optional.of(then(new ReferenceFieldComparatorImpl<>((ComparableField<ENTITY, D, V>) casted.getField(), NullOrder.LAST)));
            }
        }
        return Optional.empty();
    }
}
