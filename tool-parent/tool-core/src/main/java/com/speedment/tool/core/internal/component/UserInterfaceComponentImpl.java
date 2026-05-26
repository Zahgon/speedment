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
package com.speedment.tool.core.internal.component;

import static com.speedment.runtime.core.util.Statistics.Event.GUI_PROJECT_LOADED;
import static com.speedment.runtime.core.util.Statistics.Event.GUI_STARTED;
import static java.util.Objects.requireNonNull;
import static javafx.application.Platform.runLater;
import com.speedment.common.injector.InjectBundle;
import com.speedment.common.injector.Injector;
import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerEvent;
import com.speedment.common.logger.LoggerManager;
import com.speedment.generator.translator.TranslatorSupport;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Schema;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.component.PasswordComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.util.ProgressMeasure;
import com.speedment.runtime.core.util.ProgressMeasureUtil;
import com.speedment.runtime.core.util.Statistics;
import com.speedment.tool.config.DbmsProperty;
import com.speedment.tool.config.DocumentProperty;
import com.speedment.tool.config.ProjectProperty;
import com.speedment.tool.config.component.DocumentPropertyComponent;
import com.speedment.tool.config.provider.DelegateDocumentPropertyComponent;
import com.speedment.tool.core.MainApp;
import com.speedment.tool.core.brand.Palette;
import com.speedment.tool.core.component.RuleComponent;
import com.speedment.tool.core.component.UserInterfaceComponent;
import com.speedment.tool.core.internal.notification.NotificationImpl;
import com.speedment.tool.core.internal.util.ConfigFileHelper;
import com.speedment.tool.core.internal.util.InjectionLoaderImpl;
import com.speedment.tool.core.internal.util.Throttler;
import com.speedment.tool.core.notification.Notification;
import com.speedment.tool.core.provider.DelegateSpeedmentBrand;
import com.speedment.tool.core.resource.FontAwesome;
import com.speedment.tool.core.resource.Icon;
import com.speedment.tool.core.util.BrandUtil;
import com.speedment.tool.core.util.InjectionLoader;
import com.speedment.tool.core.util.OutputUtil;
import com.speedment.tool.propertyeditor.PropertyEditor;
import com.speedment.tool.propertyeditor.provider.DelegatePropertyEditorComponent;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Pair;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;

/**
 * @author Emil Forslund
 */
public final class UserInterfaceComponentImpl implements UserInterfaceComponent {

    private static final Logger LOGGER = LoggerManager.getLogger(UserInterfaceComponentImpl.class);

    private static final String MANUAL_URI = "https://speedment.github.io/speedment-doc/index.html";

    private static final String GITTER_URI = "https://gitter.im/speedment/speedment/";

    private static final String ISSUE_URI = "https://github.com/speedment/speedment/issues/new";

    private static final String GITHUB_URI = "https://github.com/speedment/speedment/";

    private static final Predicate<Optional<char[]>> NO_PASSWORD_SPECIFIED = pass -> !pass.isPresent() || pass.get().length == 0;

    private final BooleanProperty projectTreeVisible = new SimpleBooleanProperty(true);

    private final BooleanProperty workspaceVisible = new SimpleBooleanProperty(true);

    private final BooleanProperty outputVisible = new SimpleBooleanProperty(false);

    private final ObservableList<Notification> notifications;

    private final ObservableList<Node> outputMessages;

    private final ObservableList<TreeItem<DocumentProperty>> selectedTreeItems;

    private final ObservableList<PropertyEditor.Item> properties;

    private final AtomicBoolean canGenerate;

    private final DocumentPropertyComponent documentPropertyComponent;

    private final PasswordComponent passwordComponent;

    private final ProjectComponent projectComponent;

    private final ConfigFileHelper configFileHelper;

    private final InjectionLoader loader;

    private final RuleComponent rules;

    private final InfoComponent info;

    private Injector injector;

    private Stage stage;

    private Application application;

    private ProjectProperty project;

    public UserInterfaceComponentImpl(final DocumentPropertyComponent documentPropertyComponent, final PasswordComponent passwordComponent, final ProjectComponent projectComponent, final ConfigFileHelper configFileHelper, final InjectionLoader loader, final RuleComponent rules, final InfoComponent info) {
        this.documentPropertyComponent = requireNonNull(documentPropertyComponent);
        this.passwordComponent = requireNonNull(passwordComponent);
        this.projectComponent = requireNonNull(projectComponent);
        this.configFileHelper = requireNonNull(configFileHelper);
        this.loader = requireNonNull(loader);
        this.rules = requireNonNull(rules);
        this.info = requireNonNull(info);
        notifications = FXCollections.observableArrayList();
        outputMessages = FXCollections.observableArrayList();
        selectedTreeItems = FXCollections.observableArrayList();
        properties = FXCollections.observableArrayList();
        canGenerate = new AtomicBoolean(true);
    }

    @ExecuteBefore(State.INITIALIZED)
    public void setInjector(Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InjectBundle include() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start(Application application, Stage stage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void outputWarningAndShowNotification(Throttler throttler, LoggerEvent ev) {
        addToOutputMessages(OutputUtil.warning(ev.getMessage()));
        final String title = "There are warnings. See output.";
        throttler.call(title, () -> showNotification(title, FontAwesome.EXCLAMATION_CIRCLE, Palette.WARNING, () -> outputVisible.set(true)));
    }

    private void addToOutputMessages(Node node) {
        runLater(() -> outputMessages.add(node));
    }

    ////////////////////////////////////////////////////////////////////////////
    //                            Global Properties                           //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public ProjectProperty projectProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Application getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage getStage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObservableList<Notification> notifications() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObservableList<Node> outputMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObservableList<TreeItem<DocumentProperty>> getSelectedTreeItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObservableList<PropertyEditor.Item> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                            Menubar actions                             //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public void newProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void openProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void openProject(ReuseStage reuse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveProjectAs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void quit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showManual() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showGitter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reportIssue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showGithub() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BooleanProperty projectTreeVisibleProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BooleanProperty workspaceVisibleProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BooleanProperty outputVisibleProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepareProjectTree(SplitPane parent, Node projectTree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepareWorkspace(SplitPane parent, Node workspace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepareOutput(SplitPane parent, Node output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                             Dialog Messages                            //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public void showError(String title, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showError(String title, String message, Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ButtonType> showWarning(String title, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showPasswordDialog(DbmsProperty dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showProgressDialog(String title, ProgressMeasure progress, CompletableFuture<Boolean> task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showIssues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message, Icon icon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message, Palette palette) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message, Icon icon, Palette palette) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showNotification(String message, Icon icon, Palette palette, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    //                                  Other                                 //
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public void clearLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(Label line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void browse(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
