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
package com.speedment.tool.core.provider;

import com.speedment.common.injector.InjectBundle;
import com.speedment.common.injector.Injector;
import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.component.PasswordComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.util.ProgressMeasure;
import com.speedment.tool.config.DbmsProperty;
import com.speedment.tool.config.DocumentProperty;
import com.speedment.tool.config.ProjectProperty;
import com.speedment.tool.config.component.DocumentPropertyComponent;
import com.speedment.tool.core.brand.Palette;
import com.speedment.tool.core.component.RuleComponent;
import com.speedment.tool.core.component.UserInterfaceComponent;
import com.speedment.tool.core.internal.component.UserInterfaceComponentImpl;
import com.speedment.tool.core.internal.util.ConfigFileHelper;
import com.speedment.tool.core.notification.Notification;
import com.speedment.tool.core.resource.Icon;
import com.speedment.tool.core.util.InjectionLoader;
import com.speedment.tool.propertyeditor.PropertyEditor;
import javafx.application.Application;
import javafx.beans.property.BooleanProperty;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TreeItem;
import javafx.stage.Stage;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public final class DelegateUserInterfaceComponent implements UserInterfaceComponent {

    private final UserInterfaceComponentImpl inner;

    public DelegateUserInterfaceComponent(final DocumentPropertyComponent documentPropertyComponent, final PasswordComponent passwordComponent, final ProjectComponent projectComponent, final ConfigFileHelper configFileHelper, final InjectionLoader loader, final RuleComponent rules, final InfoComponent info) {
        this.inner = new UserInterfaceComponentImpl(documentPropertyComponent, passwordComponent, projectComponent, configFileHelper, loader, rules, info);
    }

    @ExecuteBefore(State.INITIALIZED)
    public void setInjector(Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InjectBundle include() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start(Application application, Stage stage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
