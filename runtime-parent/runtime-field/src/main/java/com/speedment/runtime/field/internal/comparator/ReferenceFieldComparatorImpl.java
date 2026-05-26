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
import com.speedment.runtime.field.comparator.FieldComparator;
import com.speedment.runtime.field.comparator.NullOrder;
import com.speedment.runtime.field.comparator.ReferenceFieldComparator;
import java.util.Objects;
import static java.util.Objects.requireNonNull;

/**
 * The default implementation of the {@link ReferenceFieldComparator} interface.
 *
 * @param <ENTITY>  the entity type
 * @param <D>       the database type
 * @param <V>       the value type
 *
 * @author  Per Minborg
 * @author  Emil Forslund
 * @since   2.2.0
 */
public final class ReferenceFieldComparatorImpl<ENTITY, D, V extends Comparable<? super V>> extends AbstractFieldComparator<ENTITY> implements ReferenceFieldComparator<ENTITY, D, V> {

    private final ComparableField<ENTITY, D, V> field;

    private final NullOrder nullOrder;

    private final boolean reversed;

    public ReferenceFieldComparatorImpl(final ComparableField<ENTITY, D, V> field, final NullOrder nullOrder) {
        this(field, nullOrder, false);
    }

    ReferenceFieldComparatorImpl(final ComparableField<ENTITY, D, V> field, final NullOrder nullOrder, final boolean reversed) {
        this.field = requireNonNull(field);
        this.nullOrder = requireNonNull(nullOrder);
        this.reversed = reversed;
    }

    @Override
    public ComparableField<ENTITY, D, V> getField() {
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
    public int compare(ENTITY o1, ENTITY o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int forNull(Parameter parameter) {
        final int firstOutcome = (Parameter.FIRST == parameter) ? -1 : 1;
        final int lastOutcome = -firstOutcome;
        switch(nullOrder) {
            case FIRST:
                return applyReversed(firstOutcome);
            case LAST:
                return applyReversed(lastOutcome);
            case NONE:
                throw new NullPointerException("A field was null and null fields not allowed");
            default:
                throw new IllegalStateException("Illegal NullOrder");
        }
    }

    private int applyReversed(int compare) {
        return reversed ? -compare : compare;
    }

    private enum Parameter {

        FIRST, SECOND
    }
}
