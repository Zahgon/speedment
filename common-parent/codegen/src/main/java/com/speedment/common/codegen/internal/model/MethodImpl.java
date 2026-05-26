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
import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.model.modifier.Modifier;
import com.speedment.common.codegen.model.trait.HasMethods;
import java.lang.reflect.Type;
import java.util.*;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link Method} interface. This
 * class should not be instantiated directly. Instead you should call the
 * {@link Method#of(String, Type)} method to get an instance. In that way, you
 * can later change the implementing class without modifying the using code.
 *
 * @author Emil Forslund
 * @see Method
 */
public final class MethodImpl implements Method {

    private HasMethods<?> parent;

    private String name;

    private Type type;

    private Javadoc javadoc;

    private final List<AnnotationUsage> annotations;

    private final List<Import> imports;

    private final List<Generic> generics;

    private final List<Field> params;

    private final List<String> code;

    private final Set<Modifier> modifiers;

    private final Set<Type> exceptions;

    /**
     * Initializes this method using a name and a type.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Method#of(String, Type)} method!
     *
     * @param name the name
     * @param type the type
     */
    public MethodImpl(String name, Type type) {
        this.name = requireNonNull(name);
        this.type = requireNonNull(type);
        this.javadoc = null;
        this.annotations = new ArrayList<>();
        this.imports = new ArrayList<>();
        this.generics = new ArrayList<>();
        this.params = new ArrayList<>();
        this.code = new ArrayList<>();
        this.modifiers = EnumSet.noneOf(Modifier.class);
        this.exceptions = new HashSet<>();
    }

    /**
     * Copy constructor.
     *
     * @param prototype the prototype
     */
    protected MethodImpl(final Method prototype) {
        parent = prototype.getParent().orElse(null);
        name = requireNonNull(prototype).getName();
        type = requireNonNull(prototype.getType());
        javadoc = prototype.getJavadoc().map(Copier::copy).orElse(null);
        annotations = Copier.copy(prototype.getAnnotations());
        imports = Copier.copy(prototype.getImports());
        generics = Copier.copy(prototype.getGenerics());
        params = Copier.copy(prototype.getFields());
        code = Copier.copy(prototype.getCode(), s -> s);
        modifiers = Copier.copy(prototype.getModifiers(), Modifier::copy, EnumSet.noneOf(Modifier.class));
        exceptions = new HashSet<>(prototype.getExceptions());
    }

    @Override
    public Method setParent(HasMethods<?> parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<HasMethods<?>> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Field> getFields() {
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
    public Method set(Javadoc doc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Javadoc> getJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AnnotationUsage> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Generic> getGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Type> getExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MethodImpl copy() {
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
