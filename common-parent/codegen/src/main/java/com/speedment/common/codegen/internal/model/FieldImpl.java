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
import com.speedment.common.codegen.model.Field;
import com.speedment.common.codegen.model.Import;
import com.speedment.common.codegen.model.Javadoc;
import com.speedment.common.codegen.model.Value;
import com.speedment.common.codegen.model.modifier.Modifier;
import com.speedment.common.codegen.model.trait.HasFields;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link Field} interface.
 * This class should not be instantiated directly. Instead you should call the
 * {@link Field#of(String, Type)} method to get an instance. In that way, you
 * can later change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see    Field
 */
public final class FieldImpl implements Field {

    private HasFields<?> parent;

    private String name;

    private Type type;

    private Value<?> value;

    private Javadoc javadoc;

    private final List<Import> imports;

    private final List<AnnotationUsage> annotations;

    private final Set<Modifier> modifiers;

    /**
     * Initializes this field using a name and a type.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Field#of(String, Type)} method!
     *
     * @param name  the name
     * @param type  the type
     */
    public FieldImpl(String name, Type type) {
        this.name = requireNonNull(name);
        this.type = requireNonNull(type);
        this.value = null;
        this.javadoc = null;
        this.imports = new ArrayList<>();
        this.annotations = new ArrayList<>();
        this.modifiers = EnumSet.noneOf(Modifier.class);
    }

    /**
     * Copy constructor.
     *
     * @param prototype  the prototype
     */
    protected FieldImpl(Field prototype) {
        name = requireNonNull(prototype).getName();
        type = prototype.getType();
        imports = Copier.copy(prototype.getImports());
        value = prototype.getValue().map(Copier::copy).orElse(null);
        javadoc = prototype.getJavadoc().map(Copier::copy).orElse(null);
        annotations = Copier.copy(prototype.getAnnotations());
        modifiers = Copier.copy(prototype.getModifiers(), Modifier::copy, EnumSet.noneOf(Modifier.class));
    }

    @Override
    public Field setParent(HasFields<?> parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<HasFields<?>> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Field setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Field set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Modifier> getModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Field set(Javadoc doc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Javadoc> getJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Field set(Value<?> val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Value<?>> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AnnotationUsage> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldImpl copy() {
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
