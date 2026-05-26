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
import com.speedment.common.injector.MissingArgumentStrategy;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.mapstream.MapStream;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.tool.core.brand.Brand;
import com.speedment.tool.core.component.UserInterfaceComponent;
import com.speedment.tool.core.exception.SpeedmentToolException;
import com.speedment.tool.core.internal.controller.*;
import com.speedment.tool.core.util.BrandUtil;
import com.speedment.tool.core.util.InjectionLoader;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import static com.speedment.common.injector.State.INITIALIZED;
import static java.util.Objects.requireNonNull;
import static javafx.stage.Modality.APPLICATION_MODAL;

/**
 * @author  Emil Forslund
 * @since   1.0.0
 */
public final class InjectionLoaderImpl implements InjectionLoader {

    private static final String FXML_PREFIX = "/fxml/";

    private static final String FXML_SUFFIX = ".fxml";

    private final Map<Class<?>, Supplier<? extends Initializable>> constructors;

    private final InfoComponent infoComponent;

    private final Brand brand;

    private UserInterfaceComponent userInterfaceComponent;

    private Injector injector;

    public InjectionLoaderImpl(final InfoComponent infoComponent, final Brand brand) {
        this.infoComponent = requireNonNull(infoComponent);
        this.brand = requireNonNull(brand);
        constructors = new ConcurrentHashMap<>();
    }

    @ExecuteBefore(value = INITIALIZED, missingArgument = MissingArgumentStrategy.SKIP_INVOCATION)
    public void setUserInterfaceComponent(UserInterfaceComponent userInterfaceComponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExecuteBefore(INITIALIZED)
    public void setInjector(Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExecuteBefore(INITIALIZED)
    public void installConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FXMLLoader fxmlLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Initializable> void install(Class<T> controllerClass, Supplier<T> newController) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node load(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Parent loadAndShow(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Parent loadAsModal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
