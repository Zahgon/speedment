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
import com.speedment.common.codegen.model.Initializer;
import com.speedment.common.codegen.model.modifier.Modifier;
import com.speedment.common.codegen.model.trait.HasInitializers;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link Initializer} interface.
 * This class should not be instantiated directly. Instead you should call the
 * {@link Initializer#of()} method to get an instance. In that way,
 * you can later change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see    Initializer
 */
public final class InitializerImpl implements Initializer {

    private HasInitializers<?> parent;

    private final List<Import> imports;

    private final List<String> code;

    private final Set<Modifier> modifiers;

    /**
     * Initializes this initializer.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Initializer#of()} method!
     */
    public InitializerImpl() {
        code = new ArrayList<>();
        imports = new ArrayList<>();
        modifiers = EnumSet.noneOf(Modifier.class);
    }

    /**
     * Copy constructor.
     *
     * @param prototype  the prototype
     */
    protected InitializerImpl(Initializer prototype) {
        requireNonNull(prototype);
        code = Copier.copy(prototype.getCode(), c -> c);
        imports = Copier.copy(prototype.getImports());
        modifiers = Copier.copy(prototype.getModifiers(), c -> c);
    }

    @Override
    public Initializer setParent(HasInitializers<?> parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<HasInitializers<?>> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Modifier> getModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InitializerImpl copy() {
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
