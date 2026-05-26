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
package com.speedment.common.codegen.internal.model;

import com.speedment.common.codegen.constant.SimpleType;
import com.speedment.common.codegen.model.Generic;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import static com.speedment.common.codegen.internal.util.NullUtil.requireNonNullElements;
import static java.util.Arrays.asList;

/**
 * This is the default implementation of the {@link Generic} interface.
 * This class should not be instantiated directly. Instead you should call the
 * {@link Generic#of()} method to get an instance. In that way,
 * you can later change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see    Generic
 */
public final class GenericImpl implements Generic {

    private String lowerBound;

    private final List<Type> upperBounds;

    private BoundType type = BoundType.EXTENDS;

    /**
     * Initializes this generic.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Generic#of()} method!
     */
    public GenericImpl() {
        lowerBound = null;
        upperBounds = new ArrayList<>();
    }

    /**
     * Initializes this generic using a lower bound.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Generic#of()} method!
     *
     * @param lowerBound   the lower bound
     */
    public GenericImpl(String lowerBound) {
        this(lowerBound, new Type[0]);
    }

    /**
     * Initializes this generic using a number of upper bounds.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Generic#of()} method!
     *
     * @param upperBounds  the upper bounds
     */
    public GenericImpl(Type... upperBounds) {
        this(null, requireNonNullElements(upperBounds));
    }

    /**
     * Initializes this generic using a lower bound and a number of upper bounds.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Generic#of()} method!
     *
     * @param lowerBound   the lower bound
     * @param upperBounds  the upper bounds
     */
    public GenericImpl(String lowerBound, Type... upperBounds) {
        requireNonNullElements(upperBounds);
        // lowerBound nullable
        this.lowerBound = lowerBound;
        this.upperBounds = asList(upperBounds);
    }

    /**
     * Copy constructor.
     *
     * @param prototype  the prototype
     */
    protected GenericImpl(Generic prototype) {
        lowerBound = prototype.getLowerBound().orElse(null);
        upperBounds = new ArrayList<>(prototype.getUpperBounds());
    }

    @Override
    public Generic setLowerBound(String lowerBound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getLowerBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Generic setBoundType(BoundType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoundType getBoundType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Type> getUpperBounds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type asType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GenericImpl copy() {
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
}
