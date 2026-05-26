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
package com.speedment.tool.core.internal.menubar;

import com.speedment.common.injector.Injector;
import com.speedment.tool.core.menubar.MenuBarTabHandler;
import com.speedment.tool.core.menubar.MenuItemFactory;
import javafx.collections.ObservableList;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static java.util.Objects.requireNonNull;

/**
 * Default implementation of {@link MenuBarTabHandler}.
 *
 * @author Emil Forslund
 * @since  3.1.5
 */
public class MenuBarTabHandlerImpl implements MenuBarTabHandler {

    private final Map<String, MenuItemFactory> byKey;

    private final List<MenuItemFactory> factories;

    private final Injector injector;

    MenuBarTabHandlerImpl(Injector injector) {
        this.injector = requireNonNull(injector);
        this.byKey = new HashMap<>();
        this.factories = new ArrayList<>();
    }

    @Override
    public MenuBarTabHandler add(MenuItemFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MenuBarTabHandler set(String key, MenuItemFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MenuBarTabHandler insert(int index, MenuItemFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void populate(Menu menu) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
