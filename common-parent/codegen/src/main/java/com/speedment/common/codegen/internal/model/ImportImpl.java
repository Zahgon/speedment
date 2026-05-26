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
import com.speedment.common.codegen.model.Import;
import com.speedment.common.codegen.model.modifier.Modifier;
import com.speedment.common.codegen.model.trait.HasImports;
import java.lang.reflect.Type;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link Import} interface. This
 * class should not be instantiated directly. Instead you should call the
 * {@link Import#of(Type)} method to get an instance. In that way, you can later
 * change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see    Import
 */
public final class ImportImpl implements Import {

    private HasImports<?> parent;

    private Type type;

    private String staticMember;

    private final Set<Modifier> modifiers;

    /**
     * Initializes this import using a type.
     * <p>
     * <em>Warning!</em> This class should not be instantiated directly but
     * using the {@link Import#of(Type)} method!
     *
     * @param type the type
     */
    public ImportImpl(Type type) {
        this.type = requireNonNull(type);
        this.staticMember = null;
        this.modifiers = EnumSet.noneOf(Modifier.class);
    }

    /**
     * Copy constructor.
     *
     * @param prototype the prototype
     */
    protected ImportImpl(Import prototype) {
        type = prototype.getType();
        modifiers = Copier.copy(prototype.getModifiers(), Modifier::copy, EnumSet.noneOf(Modifier.class));
    }

    @Override
    public Import setParent(HasImports<?> parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<HasImports<?>> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Import set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Modifier> getModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getStaticMember() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Import setStaticMember(String member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ImportImpl copy() {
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
