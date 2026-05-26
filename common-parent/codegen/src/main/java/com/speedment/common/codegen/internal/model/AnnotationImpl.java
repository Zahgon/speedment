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
import java.util.*;
import static java.util.Objects.requireNonNull;

/**
 * This is the default implementation of the {@link Annotation} interface.
 * This class should not be instantiated directly. Instead you should call the
 * {@link Annotation#of(java.lang.String)} method to get an instance. In that
 * way, you can later change the implementing class without modifying the using
 * code.
 *
 * @author Emil Forslund
 * @see    Annotation
 */
public final class AnnotationImpl implements Annotation {

    private String name;

    private Javadoc javadoc;

    private final List<AnnotationUsage> annotations;

    private final List<Field> fields;

    private final List<Import> imports;

    private final Set<Modifier> modifiers;

    /**
     * Initializes this annotation using a name.
     * <p>
     * <b>Warning!</b> This class should not be instantiated directly but using
     * the {@link Annotation#of(java.lang.String)} method!
     *
     * @param name  the name
     */
    public AnnotationImpl(String name) {
        this.name = requireNonNull(name);
        this.javadoc = null;
        this.annotations = new ArrayList<>();
        this.fields = new ArrayList<>();
        this.imports = new ArrayList<>();
        this.modifiers = EnumSet.noneOf(Modifier.class);
    }

    /**
     * Copy constructor.
     *
     * @param prototype  the prototype
     */
    protected AnnotationImpl(Annotation prototype) {
        requireNonNull(prototype);
        name = prototype.getName();
        javadoc = prototype.getJavadoc().map(Copier::copy).orElse(null);
        annotations = Copier.copy(prototype.getAnnotations());
        fields = Copier.copy(prototype.getFields());
        imports = Copier.copy(prototype.getImports());
        modifiers = Copier.copy(prototype.getModifiers(), Modifier::copy, EnumSet.noneOf(Modifier.class));
    }

    @Override
    public Annotation setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Field> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Annotation set(Javadoc doc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Javadoc> getJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Modifier> getModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AnnotationUsage> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnnotationImpl copy() {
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
