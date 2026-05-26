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
package com.speedment.tool.config;

import com.speedment.common.function.FloatSupplier;
import com.speedment.common.function.OptionalBoolean;
import com.speedment.common.mapstream.MapStream;
import com.speedment.runtime.config.Document;
import static com.speedment.runtime.config.util.DocumentUtil.toStringHelper;
import com.speedment.runtime.core.util.OptionalUtil;
import com.speedment.tool.config.component.DocumentPropertyComponent;
import com.speedment.tool.config.util.NumericProperty;
import com.speedment.tool.config.util.SimpleNumericProperty;
import static java.util.Collections.newSetFromMap;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.*;
import java.util.stream.Stream;
import javafx.beans.InvalidationListener;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.FloatProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.Property;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import static javafx.collections.FXCollections.observableList;
import static javafx.collections.FXCollections.observableMap;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;

/**
 * @param <THIS>  the type of the implementing class
 *
 * @author  Emil Forslund
 * @since   2.3.0
 */
public abstract class AbstractDocumentProperty<THIS extends AbstractDocumentProperty<? super THIS>> implements DocumentProperty {

    private final Map<String, Object> config;

    private final ObservableMap<String, Property<?>> properties;

    private final ObservableMap<String, ObservableList<AbstractDocumentProperty<?>>> children;

    /**
     * Invalidation listeners required by the {@code Observable} interface.
     */
    private final Set<InvalidationListener> listeners;

    protected AbstractDocumentProperty() {
        this.config = new ConcurrentHashMap<>();
        this.properties = observableMap(new ConcurrentHashMap<>());
        this.children = observableMap(new ConcurrentHashMap<>());
        this.listeners = newSetFromMap(new ConcurrentHashMap<>());
    }

    @Override
    public final Map<String, Object> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     * @deprecated Not supported for observables
     */
    @Override
    // Deprecated to use but will not be removed from the API
    @Deprecated
    public final void put(String key, Object val) {
        throw new UnsupportedOperationException("Observable config documents does not support the put()-operation " + "directly. Instead you should request the appropriate property or " + "observable list for the specific key and modify it.");
    }

    @Override
    public final Optional<Object> get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OptionalBoolean getAsBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OptionalLong getAsLong(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OptionalDouble getAsDouble(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OptionalInt getAsInt(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Optional<String> getAsString(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final StringProperty stringPropertyOf(String key, Supplier<String> ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final BooleanProperty booleanPropertyOf(String key, BooleanSupplier ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final IntegerProperty integerPropertyOf(String key, IntSupplier ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final LongProperty longPropertyOf(String key, LongSupplier ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final DoubleProperty doublePropertyOf(String key, DoubleSupplier ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final FloatProperty floatPropertyOf(String key, FloatSupplier ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Property<? extends Number>> T numericPropertyOf(String key, Supplier<? extends Number> ifEmpty, Function<NumericProperty, T> wrapper) {
        final NumericProperty property = (NumericProperty) properties.computeIfAbsent(key, k -> prepare(k, new SimpleNumericProperty(), ifEmpty.get()));
        return wrapper.apply(property);
    }

    @Override
    public final <T extends DocumentProperty> ObservableList<T> observableListOf(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public final ObservableMap<String, ObservableList<DocumentProperty>> childrenProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Stream<? extends DocumentProperty> children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     * @deprecated Not supported for observables
     */
    @Override
    // Deprecated to use but will be retained in the API
    @Deprecated
    public final <P extends Document, T extends Document> Stream<T> children(String key, BiFunction<P, Map<String, Object>, T> constructor) {
        throw new UnsupportedOperationException("children() shall not be called from a Property");
    }

    @Override
    public final void invalidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void addListener(InvalidationListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void removeListener(InvalidationListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An overridable method used to get the full key path with the specified
     * trail. This is used to locate the appropriate constructor.
     *
     * @param key  the key to end with (can be null)
     * @return     the constructor
     */
    protected abstract List<String> keyPathEndingWith(String key);

    /**
     * Creates a new child on the specified key with the specified data and
     * returns it. This method can be overriden by subclasses to create better
     * implementations.
     * <p>
     * <b>Warning!</b> This method is only intended to be called internally and does
     * not properly configure created children in the responsive model.
     *
     * @param documentPropertyComponent  the documentPropertyComponent instance
     * @param key                        the key to create the child on
     * @return                           the created child
     */
    protected final DocumentProperty createChild(DocumentPropertyComponent documentPropertyComponent, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a listener to the specified property so that changes to it are
     * reflected down to the source map.
     *
     * @param <T>           the type of the property
     * @param key           the key of the property
     * @param property      the property to listen to
     * @param initialValue  the initial value of this property
     * @return              the same property but with listener attached
     */
    private <T> Property<T> prepare(String key, Property<T> property, T initialValue) {
        final ChangeListener<T> change = (ob, oldValue, newValue) -> {
            if (newValue != null) {
                config.put(key, newValue);
            } else {
                config.remove(key);
            }
            invalidate();
        };
        property.setValue(initialValue);
        property.addListener(change);
        change.changed(property, null, initialValue);
        return property;
    }

    /**
     * Adds a listener to the specified list so that changes to it are reflected
     * down to the source map.
     *
     * @param key   the key where the list is located
     * @param list  the list to add listeners to
     * @return      the same list but with listener attached
     */
    private ObservableList<AbstractDocumentProperty<?>> addListeners(String key, ObservableList<AbstractDocumentProperty<?>> list) {
        // When an observable children list under a specific key is
        // modified, the new children must be inserted into the source
        // equivalent as well.
        list.addListener((ListChangeListener.Change<? extends DocumentProperty> listChange) -> {
            while (listChange.next()) {
                if (listChange.wasAdded()) {
                    // Find or create a children list in the source map
                    // for the specified key
                    @SuppressWarnings("unchecked")
                    final List<Map<String, Object>> source = (List<Map<String, Object>>) config.computeIfAbsent(key, k -> new CopyOnWriteArrayList<>());
                    // Add a reference to the map for every child
                    listChange.getAddedSubList().stream().map(// Exactly the same map as is used in the property
                    DocumentProperty::getData).forEachOrdered(source::add);
                }
                if (listChange.wasRemoved()) {
                    @SuppressWarnings("unchecked")
                    final List<Map<String, Object>> source = (List<Map<String, Object>>) config.computeIfAbsent(key, k -> new CopyOnWriteArrayList<>());
                    listChange.getRemoved().stream().map(DocumentProperty::getData).forEach(removed -> source.removeIf(e -> e == removed));
                }
            }
            invalidate();
        });
        return list;
    }
}
