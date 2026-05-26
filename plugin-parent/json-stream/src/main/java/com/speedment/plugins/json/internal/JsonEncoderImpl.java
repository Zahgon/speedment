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
package com.speedment.plugins.json.internal;

import com.speedment.plugins.json.JsonCollector;
import com.speedment.plugins.json.JsonEncoder;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.identifier.TableIdentifier;
import com.speedment.runtime.core.manager.Manager;
import com.speedment.runtime.field.*;
import com.speedment.runtime.field.method.*;
import com.speedment.runtime.field.trait.HasFinder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;
import static com.speedment.common.invariant.NullUtil.requireNonNulls;
import static com.speedment.plugins.json.internal.JsonUtil.jsonField;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toSet;

/**
 * The default implementation of the {@link JsonEncoder} interface.
 *
 * @param <ENTITY>  the entity type
 *
 * @author  Emil Forslund
 * @since   1.0.0
 */
final class JsonEncoderImpl<ENTITY> implements JsonEncoder<ENTITY> {

    private static final Set<Class<?>> NON_STRING_CLASSES = Stream.of(Byte.class, Short.class, Integer.class, Long.class, Boolean.class, Float.class, Double.class).collect(toSet());

    private final Map<String, Function<ENTITY, String>> getters;

    private final Project project;

    private final Manager<ENTITY> manager;

    /**
     * Constructs an empty JsonEncoder with no fields added to the output
     * renderer.
     */
    JsonEncoderImpl(Project project, Manager<ENTITY> manager) {
        this.getters = new LinkedHashMap<>();
        this.project = requireNonNull(project);
        this.manager = requireNonNull(manager);
    }

    /**
     * **********************************************************************
     */
    /*                             Getters                                    */
    /**
     * **********************************************************************
     */
    @Override
    public Manager<ENTITY> getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                          Field Putters                                 */
    /**
     * **********************************************************************
     */
    @Override
    public <D, V> JsonEncoder<ENTITY> put(ReferenceField<ENTITY, D, V> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putByte(ByteField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putShort(ShortField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putInt(IntField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putLong(LongField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putFloat(FloatField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putDouble(DoubleField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putChar(CharField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <D> JsonEncoder<ENTITY> putBoolean(BooleanField<ENTITY, D> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <F extends Field<ENTITY>, G extends Getter<ENTITY>> JsonEncoder<ENTITY> putHelper(F field, Function<F, G> getter, BiFunction<String, G, JsonEncoder<ENTITY>> putter) {
        requireNonNulls(field, getter, putter);
        final String columnName = jsonField(project, field.identifier());
        return putter.apply(columnName, getter.apply(field));
    }

    /**
     * **********************************************************************
     */
    /*                        Put Labels with Getters                         */
    /**
     * **********************************************************************
     */
    @Override
    public <T> JsonEncoder<ENTITY> put(String label, ReferenceGetter<ENTITY, T> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putByte(String label, ByteGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putShort(String label, ShortGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putInt(String label, IntGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putLong(String label, LongGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putFloat(String label, FloatGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putDouble(String label, DoubleGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putChar(String label, CharGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> putBoolean(String label, BooleanGetter<ENTITY> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JsonEncoder<ENTITY> putHelper(String label, Function<ENTITY, String> jsonValue) {
        requireNonNull(label);
        getters.put(label, e -> "\"" + label + "\":" + jsonValue.apply(e));
        return this;
    }

    /**
     * **********************************************************************
     */
    /*                        Put Fields with Finders                         */
    /**
     * **********************************************************************
     */
    @Override
    public <FK_ENTITY, FIELD extends Field<ENTITY> & HasFinder<ENTITY, FK_ENTITY>> JsonEncoder<ENTITY> put(FIELD field, JsonEncoder<FK_ENTITY> encoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                        Put Labels with Finders                         */
    /**
     * **********************************************************************
     */
    @Override
    public <FK_ENTITY> JsonEncoder<ENTITY> put(String label, FindFrom<ENTITY, FK_ENTITY> finder, JsonEncoder<FK_ENTITY> fkEncoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                        Put Labels with Find Many                       */
    /**
     * **********************************************************************
     */
    @Override
    public <FK_ENTITY> JsonEncoder<ENTITY> putStreamer(String label, Function<ENTITY, Stream<FK_ENTITY>> streamer, JsonEncoder<FK_ENTITY> fkEncoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <FK_ENTITY> JsonEncoder<ENTITY> putStreamer(String label, Function<ENTITY, Stream<FK_ENTITY>> streamer, Function<FK_ENTITY, String> fkEncoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                             Remove by Label                            */
    /**
     * **********************************************************************
     */
    @Override
    public JsonEncoder<ENTITY> remove(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonEncoder<ENTITY> remove(Field<ENTITY> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                                  Encode                                */
    /**
     * **********************************************************************
     */
    @Override
    public String apply(ENTITY entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonCollector<ENTITY> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************************************
     */
    /*                  Protected and Private Helper Methods                  */
    /**
     * **********************************************************************
     */
    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(byte value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(short value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(int value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(long value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(float value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(double value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(char value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param value  the value
     * @return       the JSON encoded value
     */
    private static String jsonValue(boolean value) {
        return String.valueOf(value);
    }

    /**
     * Parse the specified value into JSON.
     *
     * @param in  the value
     * @return    the JSON encoded value
     */
    private static String jsonValue(Object in) {
        // in is nullable, a field can certainly be null
        final String value;
        if (in == null) {
            value = "null";
        } else if (in instanceof Optional<?>) {
            final Optional<?> o = (Optional<?>) in;
            return o.map(JsonEncoderImpl::jsonValue).orElse("null");
        } else if (NON_STRING_CLASSES.contains(in.getClass())) {
            value = String.valueOf(in);
        } else {
            value = "\"" + String.valueOf(in).replace("\"", "\\\"") + "\"";
        }
        return value;
    }
}
