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

import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.trait.HasNameUtil;
import com.speedment.tool.config.component.DocumentPropertyComponent;
import com.speedment.tool.config.mutator.DocumentPropertyMutator;
import com.speedment.tool.config.mutator.ProjectPropertyMutator;
import com.speedment.tool.config.trait.*;
import com.speedment.tool.config.util.DocumentMerger;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.util.StringConverter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import static java.util.Collections.singletonList;
import static com.speedment.runtime.config.ProjectUtil.*;

/**
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class ProjectProperty extends AbstractRootDocumentProperty<ProjectProperty> implements Project, HasEnabledProperty, HasExpandedProperty, HasIdProperty, HasNameProperty, HasPackageNameProperty, HasNameProtectedProperty {

    public void merge(DocumentPropertyComponent documentPropertyComponent, Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNameProtectedByDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty companyNameProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCompanyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringProperty packageLocationProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPackageLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectProperty<Path> configPathProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Path> getConfigPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableList<DbmsProperty> dbmsesProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Dbms> dbmses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProjectPropertyMutator mutator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> keyPathEndingWith(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final StringConverter<Path> PATH_CONVERTER = new StringConverter<Path>() {

        @Override
        public String toString(Path p) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Path fromString(String string) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };
}
