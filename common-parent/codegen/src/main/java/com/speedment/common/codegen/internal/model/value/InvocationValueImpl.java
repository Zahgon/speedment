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
import com.speedment.common.codegen.model.Value;
import com.speedment.common.codegen.model.trait.HasCopy;
import com.speedment.common.codegen.model.value.InvocationValue;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * The default implementation of the {@link InvocationValue} interface.
 *
 * @author Emil Forslund
 * @since  2.4.6
 */
public final class InvocationValueImpl implements InvocationValue {

    private final List<Value<?>> args;

    private Type type;

    private String value;

    public InvocationValueImpl() {
        args = new ArrayList<>();
    }

    private InvocationValueImpl(InvocationValue prototype) {
        args = Copier.copy(prototype.getValues(), HasCopy::copy);
        type = prototype.getType();
        value = prototype.getValue();
    }

    @Override
    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InvocationValue setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InvocationValue set(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Value<?>> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Value<String> copy() {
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
