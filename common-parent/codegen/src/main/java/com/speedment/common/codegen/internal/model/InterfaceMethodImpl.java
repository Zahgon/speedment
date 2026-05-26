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

import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.model.modifier.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import static java.util.Objects.requireNonNull;

/**
 * @author Emil Forslund
 */
public final class InterfaceMethodImpl implements InterfaceMethod {

    private final Method m;

    /**
     * Wraps the specified method.
     *
     * @param wrapped  the inner method
     */
    public InterfaceMethodImpl(Method wrapped) {
        this.m = requireNonNull(wrapped);
    }

    @Override
    public InterfaceMethod setParent(Interface parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Interface> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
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
    public Optional<Javadoc> getJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AnnotationUsage> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterfaceMethod setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterfaceMethod set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Generic> getGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterfaceMethod set(Javadoc doc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Type> getExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterfaceMethodImpl copy() {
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
