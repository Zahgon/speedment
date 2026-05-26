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

import static com.speedment.tool.config.internal.util.ImmutableListUtil.concat;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.DbmsUtil;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Schema;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.util.DatabaseUtil;
import com.speedment.runtime.core.util.OptionalUtil;
import com.speedment.tool.config.component.DocumentPropertyComponentUtil;
import com.speedment.tool.config.mutator.DbmsPropertyMutator;
import com.speedment.tool.config.mutator.DocumentPropertyMutator;
import com.speedment.tool.config.trait.HasAliasProperty;
import com.speedment.tool.config.trait.HasEnabledProperty;
import com.speedment.tool.config.trait.HasExpandedProperty;
import com.speedment.tool.config.trait.HasIdProperty;
import com.speedment.tool.config.trait.HasNameProperty;
import com.speedment.tool.config.trait.HasNameProtectedProperty;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Stream;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class DbmsProperty extends AbstractChildDocumentProperty<Project, DbmsProperty> implements Dbms, HasEnabledProperty, HasExpandedProperty, HasIdProperty, HasNameProperty, HasAliasProperty, HasNameProtectedProperty {

    public DbmsProperty(Project parent) {
        super(parent);
    }

    public StringProperty typeNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty ipAddressProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getIpAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntegerProperty portProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IntegerBinding defaultPortProperty(DbmsHandlerComponent dbmsHandlerComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OptionalInt getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty localPathProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getLocalPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty connectionUrlProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getConnectionUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected StringBinding defaultConnectionUrlProperty(DbmsHandlerComponent dbmsHandlerComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty usernameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty serverNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getServerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableList<SchemaProperty> schemasProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Schema> schemas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DbmsPropertyMutator mutator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> keyPathEndingWith(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringProperty nameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
