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
package com.speedment.tool.core.internal.util;

import com.speedment.common.injector.Injector;
import com.speedment.common.injector.InjectorBuilder;
import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.InjectKey;
import com.speedment.common.json.Json;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.generator.translator.TranslatorManager;
import com.speedment.runtime.application.provider.DefaultApplicationBuilder;
import com.speedment.runtime.config.*;
import com.speedment.runtime.config.mutator.ProjectMutator;
import com.speedment.runtime.config.util.DocumentTranscoder;
import com.speedment.runtime.core.Speedment;
import com.speedment.runtime.core.component.DbmsHandlerComponent;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.component.PasswordComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.db.DbmsMetadataHandler;
import com.speedment.runtime.core.db.DbmsType;
import com.speedment.runtime.core.util.ProgressMeasure;
import com.speedment.runtime.core.util.ProgressMeasureUtil;
import com.speedment.runtime.typemapper.TypeMapper;
import com.speedment.tool.config.DbmsProperty;
import com.speedment.tool.config.ProjectProperty;
import com.speedment.tool.config.component.DocumentPropertyComponent;
import com.speedment.tool.core.MainApp;
import com.speedment.tool.core.brand.Palette;
import com.speedment.tool.core.component.UserInterfaceComponent;
import com.speedment.tool.core.component.UserInterfaceComponent.ReuseStage;
import com.speedment.tool.core.exception.SpeedmentToolException;
import com.speedment.tool.core.resource.FontAwesome;
import com.speedment.tool.core.util.OutputUtil;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.Predicate;
import static com.speedment.runtime.application.provider.DefaultApplicationMetadata.METADATA_LOCATION;
import static com.speedment.tool.core.util.OutputUtil.error;
import static com.speedment.tool.core.util.OutputUtil.success;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toSet;
import static javafx.application.Platform.runLater;

/**
 * @author Emil Forslund
 * @since 3.0.0
 */
@InjectKey(ConfigFileHelper.class)
public final class ConfigFileHelper {

    private static final Logger LOGGER = LoggerManager.getLogger(ConfigFileHelper.class);

    private static final String DOT_JSON = ".json";

    public static final String DEFAULT_CONFIG_LOCATION = "src/main/json/speedment" + DOT_JSON;

    private static final Predicate<File> OPEN_FILE_CONDITIONS = file -> file != null && file.exists() && file.isFile() && file.canRead() && file.getName().toLowerCase().endsWith(DOT_JSON);

    private final DocumentPropertyComponent documentPropertyComponent;

    private final DbmsHandlerComponent dbmsHandlerComponent;

    private final PasswordComponent passwordComponent;

    private final TranslatorManager translatorManager;

    private final ProjectComponent projectComponent;

    private final InfoComponent infoComponent;

    private UserInterfaceComponent userInterfaceComponent;

    private Injector injector;

    private File currentlyOpenFile;

    public ConfigFileHelper(final DocumentPropertyComponent documentPropertyComponent, final DbmsHandlerComponent dbmsHandlerComponent, final PasswordComponent passwordComponent, final TranslatorManager translatorManager, final ProjectComponent projectComponent, final InfoComponent infoComponent, @Config(name = METADATA_LOCATION, value = DEFAULT_CONFIG_LOCATION) final File currentlyOpenFile) {
        this.documentPropertyComponent = requireNonNull(documentPropertyComponent);
        this.dbmsHandlerComponent = requireNonNull(dbmsHandlerComponent);
        this.passwordComponent = requireNonNull(passwordComponent);
        this.translatorManager = requireNonNull(translatorManager);
        this.projectComponent = requireNonNull(projectComponent);
        this.infoComponent = requireNonNull(infoComponent);
        this.currentlyOpenFile = requireNonNull(currentlyOpenFile);
    }

    @ExecuteBefore(State.INITIALIZED)
    public void setInjector(Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExecuteBefore(State.INITIALIZED)
    public void setUserInterfaceComponent(UserInterfaceComponent userInterfaceComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFileOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public File getCurrentlyOpenFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentlyOpenFile(File currentlyOpenFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadFromDatabaseAndSaveToFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean loadFromDatabase(DbmsProperty dbms, String schemaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Set any compatible type mappers in Project <code>{@code to}</code> found in Project <code>{@code from}</code>.
     * *
     *  @param to the project to mutate
     *  @param from the project defining the type mappers
     */
    private void setTypeMappersFrom(Project to, Project from) {
        from.dbmses().forEach(dbms -> dbms.schemas().forEach(schema -> schema.tables().forEach(table -> table.columns().filter(c -> c.getTypeMapper().isPresent()).forEach(column -> {
            String mapperName = column.getTypeMapper().get();
            try {
                //noinspection unchecked
                @SuppressWarnings("unchecked")
                Class<? extends TypeMapper<?, ?>> mapperClass = (Class<? extends TypeMapper<?, ?>>) Class.forName(mapperName);
                setTypeMapper(to, dbms, schema, table, column, mapperClass);
            } catch (ClassNotFoundException | ClassCastException e) {
                throw new IllegalStateException("Unable to find mapper class " + mapperName);
            }
        }))));
    }

    /**
     * Set all typemappers in the given project that match dbms, schema, table, column and column database type.
     *
     * The idea is to use this method to reset TypeMappers from an old project when new metadata has been loaded.
     * We make sure to match column database type to avoid setting an incompatible mapper if the new project has
     * changed database type for the referenced column.
     *
     * @param to the project to mutate
     * @param dbms the dbms holding the typemapper
     * @param schema the schema of the typemapper
     * @param table the table of the typemapper
     * @param column the column of the typemapper
     * @param typeMapperClass the new type mapper class to set
     */
    private void setTypeMapper(Project to, Dbms dbms, Schema schema, Table table, Column column, Class<? extends TypeMapper<?, ?>> typeMapperClass) {
        to.dbmses().filter(d -> d.getId().equals(dbms.getId())).flatMap(Dbms::schemas).filter(s -> s.getId().equals(schema.getId())).flatMap(Schema::tables).filter(t -> t.getId().equals(table.getId())).flatMap(Table::columns).filter(c -> c.getId().equals(column.getId())).// If the data type has changed, we do not want to keep the old mapper
        filter(c -> c.getDatabaseType().equals(column.getDatabaseType())).// Perhaps one would expect this to match a single column, so findFirst would do,
        // but fetching metadata from the database seems to create multiple instances of
        // similar dbmses in the same Project, so we make sure to do this forEach copy.
        forEach(c -> c.mutator().setTypeMapper(typeMapperClass));
    }

    public void loadConfigFile(File file, ReuseStage reuse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Object> fromJson(String json) {
        @SuppressWarnings("unchecked")
        final Map<String, Object> parsed = (Map<String, Object>) Json.fromJson(json);
        return parsed;
    }

    public void saveConfigFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveCurrentlyOpenConfigFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void saveConfigFile(File file) {
        saveConfigFile(file, userInterfaceComponent.projectProperty(), true);
    }

    private void saveConfigFile(File file, ProjectProperty project, boolean isGraphical) {
        final Path path = file.toPath();
        final Path parent = path.getParent();
        if (parent == null) {
            throw new SpeedmentToolException("Unable to save " + file.toString() + " (no parent).");
        }
        try {
            if (!parent.toFile().exists()) {
                Files.createDirectories(parent);
            }
            // Set the Speedment version used to generate the code
            project.stringPropertyOf(ProjectUtil.SPEEDMENT_VERSION, () -> null).setValue(infoComponent.getEditionAndVersionString());
            DocumentTranscoder.save(project, path, Json::toJson);
            if (isGraphical) {
                final String absolute = file.getAbsolutePath();
                userInterfaceComponent.log(success("Saved project file to '" + absolute + "'."));
                userInterfaceComponent.showNotification("Configuration saved.", FontAwesome.DOWNLOAD, Palette.INFO);
            }
            currentlyOpenFile = file;
        } catch (final IOException ex) {
            if (isGraphical) {
                userInterfaceComponent.showError("Could not save file", ex.getMessage(), ex);
            } else {
                throw new SpeedmentToolException(ex);
            }
        }
    }

    public void generateSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String alignRight(String substring, int totalWidth) {
        final String formatString = "%" + totalWidth + "s";
        return String.format(formatString, substring);
    }

    public void clearTablesAndSaveToFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveProjectToCurrentlyOpenFile(ProjectProperty project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
