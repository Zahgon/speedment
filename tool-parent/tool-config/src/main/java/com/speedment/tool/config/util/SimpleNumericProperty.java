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
package com.speedment.tool.config.util;

import javafx.beans.InvalidationListener;
import javafx.beans.property.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

/**
 * @author Emil Forslund
 */
public final class SimpleNumericProperty implements NumericProperty {

    private final Property<Number> wrapped;

    public SimpleNumericProperty() {
        this.wrapped = new SimpleObjectProperty<>();
    }

    public SimpleNumericProperty(Number initialValue) {
        this.wrapped = new SimpleObjectProperty<>(initialValue);
    }

    @Override
    public IntegerProperty asIntegerProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleProperty asDoubleProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongProperty asLongProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FloatProperty asFloatProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bind(ObservableValue<? extends Number> observable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unbind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindBidirectional(Property<Number> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unbindBidirectional(Property<Number> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getBean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(ChangeListener<? super Number> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(ChangeListener<? super Number> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Number getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(InvalidationListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(InvalidationListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
