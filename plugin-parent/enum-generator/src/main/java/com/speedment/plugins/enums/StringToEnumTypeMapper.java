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
package com.speedment.plugins.enums;

import com.speedment.common.injector.Injector;
import com.speedment.common.injector.annotation.Inject;
import com.speedment.plugins.enums.internal.EnumGeneratorUtil;
import com.speedment.plugins.enums.internal.GeneratedEnumType;
import com.speedment.runtime.config.Column;
import com.speedment.runtime.typemapper.TypeMapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import static com.speedment.plugins.enums.internal.GeneratedEntityDecorator.FROM_DATABASE_METHOD;
import static com.speedment.plugins.enums.internal.GeneratedEntityDecorator.TO_DATABASE_METHOD;
import static java.util.Objects.requireNonNull;

/**
 * @param <T>  the enum type
 *
 * @author  Emil Forslund
 * @author  Simon Jonasson
 * @since   3.0.0
 */
public final class StringToEnumTypeMapper<T extends Enum<T>> implements TypeMapper<String, T> {

    private final AtomicReference<Class<?>> cachedEnum;

    @Inject
    public Injector injector;

    public StringToEnumTypeMapper() {
        cachedEnum = new AtomicReference<>();
    }

    @Override
    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getJavaType(Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Category getJavaTypeCategory(Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T toJavaType(Column column, Class<?> entityType, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Class<?> enumClass(Column column, Class<?> entityType) {
        return EnumGeneratorUtil.classesIn(entityType).// Include only enum subclasses
        filter(Enum.class::isAssignableFrom).// Include only enums with the correct name
        filter(c -> c.getSimpleName().equalsIgnoreCase(column.getJavaName().replace("_", ""))).// Include only enums with a method called fromDatabase()
        // that takes the right parameters
        filter(c -> Stream.of(c.getMethods()).filter(m -> m.getName().equals(FROM_DATABASE_METHOD)).anyMatch(m -> {
            final Class<?>[] params = m.getParameterTypes();
            return params.length == 1 && params[0] == column.findDatabaseType();
        })).// Return it as the enumClass or throw an exception.
        findAny().orElseThrow(() -> new NoSuchElementException("No enum class with a '" + FROM_DATABASE_METHOD + "' method found for " + column.getId() + " entityType " + entityType));
    }

    @Override
    public String toDatabaseType(T constant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
