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

import com.speedment.common.codegen.internal.util.Copier;
import com.speedment.common.codegen.model.AnnotationUsage;
import com.speedment.common.codegen.model.Value;
import java.lang.reflect.Type;
import java.util.*;
import java.util.Map.Entry;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link AnnotationUsage} interface.
 * This class should not be instantiated directly. Instead you should call the
 * {@link AnnotationUsage#of(Type) } method to get an instance. In that way, you
 * can later change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see AnnotationUsage
 */
public final class AnnotationUsageImpl extends AnnotationUsageBase {

    /**
     * Initializes this annotation usage using a type.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link AnnotationUsage#of(Type)} method!
     *
     * @param type the type
     */
    public AnnotationUsageImpl(Type type) {
        super(requireNonNull(type));
    }

    /**
     * Copy constructor.
     *
     * @param prototype the prototype
     */
    protected AnnotationUsageImpl(AnnotationUsage prototype) {
        super(requireNonNull(prototype));
    }
}

abstract class AnnotationUsageBase implements AnnotationUsage {

    private Type type;

    private Value<?> value;

    private final List<Entry<String, Value<?>>> values;

    AnnotationUsageBase(Type type) {
        this.type = type;
        this.value = null;
        this.values = new ArrayList<>();
    }

    AnnotationUsageBase(AnnotationUsage prototype) {
        type = prototype.getType();
        value = prototype.getValue().map(Copier::copy).orElse(null);
        values = Copier.copy(prototype.getValues(), e -> new AbstractMap.SimpleEntry<>(e.getKey(), e.getValue().copy()));
    }

    @Override
    public AnnotationUsage set(Value<?> val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnnotationUsage put(String key, Value<?> val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Value<?>> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Entry<String, Value<?>>> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnnotationUsage set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnnotationUsageImpl copy() {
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
