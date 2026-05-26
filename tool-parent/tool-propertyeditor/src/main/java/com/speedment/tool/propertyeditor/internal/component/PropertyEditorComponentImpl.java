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
package com.speedment.tool.propertyeditor.internal.component;

import static com.speedment.common.injector.State.INITIALIZED;
import static java.util.Objects.requireNonNull;
import com.speedment.common.injector.Injector;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.mapstream.MapStream;
import com.speedment.runtime.config.ColumnUtil;
import com.speedment.runtime.config.DbmsUtil;
import com.speedment.runtime.config.ForeignKeyColumnUtil;
import com.speedment.runtime.config.IndexUtil;
import com.speedment.runtime.config.ProjectUtil;
import com.speedment.runtime.config.TableUtil;
import com.speedment.runtime.config.trait.HasAliasUtil;
import com.speedment.runtime.config.trait.HasEnableUtil;
import com.speedment.runtime.config.trait.HasNameUtil;
import com.speedment.runtime.config.trait.HasNullableUtil;
import com.speedment.runtime.config.trait.HasOrderTypeUtil;
import com.speedment.runtime.config.trait.HasPackageNameUtil;
import com.speedment.runtime.config.trait.HasTypeMapperUtil;
import com.speedment.tool.config.ColumnProperty;
import com.speedment.tool.config.DbmsProperty;
import com.speedment.tool.config.DocumentProperty;
import com.speedment.tool.config.ForeignKeyColumnProperty;
import com.speedment.tool.config.IndexProperty;
import com.speedment.tool.config.ProjectProperty;
import com.speedment.tool.config.TableProperty;
import com.speedment.tool.config.trait.HasAliasProperty;
import com.speedment.tool.config.trait.HasEnabledProperty;
import com.speedment.tool.config.trait.HasNameProperty;
import com.speedment.tool.config.trait.HasNullableProperty;
import com.speedment.tool.config.trait.HasOrderTypeProperty;
import com.speedment.tool.config.trait.HasPackageNameProperty;
import com.speedment.tool.config.trait.HasTypeMapperProperty;
import com.speedment.tool.propertyeditor.PropertyEditor;
import com.speedment.tool.propertyeditor.component.PropertyEditorComponent;
import com.speedment.tool.propertyeditor.editor.AliasPropertyEditor;
import com.speedment.tool.propertyeditor.editor.AutoIncrementPropertyEditor;
import com.speedment.tool.propertyeditor.editor.CompanyNamePropertyEditor;
import com.speedment.tool.propertyeditor.editor.ConnectionUrlPropertyEditor;
import com.speedment.tool.propertyeditor.editor.DbmsTypePropertyEditor;
import com.speedment.tool.propertyeditor.editor.EnabledPropertyEditor;
import com.speedment.tool.propertyeditor.editor.ForeignKeyColumnEditor;
import com.speedment.tool.propertyeditor.editor.ImplementsEditor;
import com.speedment.tool.propertyeditor.editor.IpAdressPropertyEditor;
import com.speedment.tool.propertyeditor.editor.NamePropertyEditor;
import com.speedment.tool.propertyeditor.editor.NullablePropertyEditor;
import com.speedment.tool.propertyeditor.editor.OrderTypePropertyEditor;
import com.speedment.tool.propertyeditor.editor.PackageLocationPropertyEditor;
import com.speedment.tool.propertyeditor.editor.PackageNameEditor;
import com.speedment.tool.propertyeditor.editor.PortNumberEditor;
import com.speedment.tool.propertyeditor.editor.TypeMapperPropertyEditor;
import com.speedment.tool.propertyeditor.editor.UniquePropertyEditor;
import com.speedment.tool.propertyeditor.editor.UsernamePropertyEditor;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * @author Simon Jonasson
 * @since  3.0.0
 */
public final class PropertyEditorComponentImpl implements PropertyEditorComponent {

    // Ordered based on insert
    private final Map<Class<?>, Map<String, Supplier<PropertyEditor<?>>>> factoryMap;

    private Injector injector;

    public PropertyEditorComponentImpl() {
        this.factoryMap = Collections.synchronizedMap(new LinkedHashMap<>());
    }

    @ExecuteBefore(INITIALIZED)
    public void setInjector(Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExecuteBefore(INITIALIZED)
    public void installEditors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <DOC extends DocumentProperty> Stream<PropertyEditor.Item> getUiVisibleProperties(DOC document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <DOC extends DocumentProperty> void install(Class<DOC> documentType, String propertyKey, Supplier<PropertyEditor<DOC>> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <DOC extends DocumentProperty> Map<String, Supplier<PropertyEditor<DOC>>> acquire(Class<DOC> documentType) {
        @SuppressWarnings("unchecked")
        final Map<String, Supplier<PropertyEditor<DOC>>> result = (Map<String, Supplier<PropertyEditor<DOC>>>) (Object) factoryMap.computeIfAbsent(documentType, d -> Collections.synchronizedMap(new LinkedHashMap<>()));
        return result;
    }
}
