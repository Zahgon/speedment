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
package com.speedment.common.codegen.constant;

import com.speedment.common.codegen.model.ClassOrInterface;
import com.speedment.common.codegen.model.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;
import static java.util.Objects.requireNonNull;

/**
 * A very simple implementation of the java {@link ParameterizedType} interface.
 *
 * @author  Emil Forslund
 * @since   2.4.1
 */
public final class SimpleParameterizedType implements ParameterizedType {

    /**
     * Creates a new {@code SimpleParameterizedType} based on the class name of
     * the specified class and the specified parameters.
     *
     * @param mainType    the class to get the name from
     * @param parameters  list of generic parameters to this type
     * @return            the created type
     */
    public static SimpleParameterizedType create(Type mainType, Type... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new {@code SimpleParameterizedType} with the specified absolute
     * class name.
     *
     * @param fullName    the absolute type name
     * @param parameters  list of generic parameters to this type
     * @return            the created simple type
     */
    public static SimpleParameterizedType create(String fullName, Type... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new {@code SimpleParameterizedType} referencing the specified
     * class in the specified file. These do not have to exist yet.
     *
     * @param file        the file to reference
     * @param clazz       the class to reference
     * @param parameters  list of generic parameters to this type
     * @return            the new simple type
     */
    public static SimpleParameterizedType create(File file, ClassOrInterface<?> clazz, Type... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type[] getActualTypeArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getRawType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getOwnerType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTypeName() {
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

    private SimpleParameterizedType(String fullName, Type[] parameters) {
        this.fullName = requireNonNull(fullName);
        this.parameters = requireNonNull(parameters);
    }

    private final String fullName;

    private final Type[] parameters;
}
