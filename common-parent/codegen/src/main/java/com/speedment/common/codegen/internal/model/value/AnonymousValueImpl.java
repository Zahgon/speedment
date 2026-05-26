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
package com.speedment.common.codegen.internal.model.value;

import com.speedment.common.codegen.internal.util.Copier;
import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.model.trait.HasCopy;
import com.speedment.common.codegen.model.value.AnonymousValue;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Default implementation of the {@link AnonymousValue} interface.
 *
 * @author Emil Forslund
 * @since  2.4.6
 */
public final class AnonymousValueImpl implements AnonymousValue {

    private final List<Value<?>> args;

    private final List<Import> imports;

    private final List<Type> typeParams;

    private final List<Field> fields;

    private final List<Method> methods;

    private final List<Initializer> initializers;

    private final List<ClassOrInterface<?>> innerClasses;

    private Type value;

    public AnonymousValueImpl() {
        this.args = new ArrayList<>();
        this.imports = new ArrayList<>();
        this.typeParams = new ArrayList<>();
        this.fields = new ArrayList<>();
        this.methods = new ArrayList<>();
        this.initializers = new ArrayList<>();
        this.innerClasses = new ArrayList<>();
    }

    private AnonymousValueImpl(AnonymousValue prototype) {
        this.args = Copier.copy(prototype.getValues(), HasCopy::copy);
        this.imports = Copier.copy(prototype.getImports());
        this.typeParams = new ArrayList<>(prototype.getTypeParameters());
        this.fields = Copier.copy(prototype.getFields());
        this.methods = Copier.copy(prototype.getMethods());
        this.initializers = Copier.copy(prototype.getInitializers());
        this.innerClasses = Copier.copy(prototype.getClasses(), ClassOrInterface::copy);
        this.value = prototype.getValue();
    }

    @Override
    public Type getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Value<?>> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Type> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Field> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Method> getMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Initializer> getInitializers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClassOrInterface<?>> getClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnonymousValue setValue(Type value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AnonymousValue copy() {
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
}
