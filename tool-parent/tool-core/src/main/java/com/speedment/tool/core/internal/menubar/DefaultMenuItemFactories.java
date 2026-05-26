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

import com.speedment.common.injector.State;
import com.speedment.common.injector.annotation.ExecuteBefore;
import com.speedment.common.injector.annotation.InjectKey;
import com.speedment.common.injector.annotation.WithState;
import com.speedment.tool.core.component.UserInterfaceComponent;
import com.speedment.tool.core.menubar.MenuBarComponent;
import com.speedment.tool.core.menubar.MenuBarTab;
import com.speedment.tool.core.resource.SpeedmentIcon;
import com.speedment.tool.core.util.InjectionLoader;
import javafx.scene.control.CheckMenuItem;

/**
 * Installs the default menu item factories used by the Speedment Tool.
 *
 * @author Emil Forslund
 * @since  3.1.5
 */
@InjectKey(DefaultMenuItemFactories.class)
public final class DefaultMenuItemFactories {

    @ExecuteBefore(State.INITIALIZED)
    public void install(@WithState(State.INITIALIZED) MenuBarComponent menuBar, @WithState(State.INITIALIZED) UserInterfaceComponent ui, @WithState(State.INITIALIZED) InjectionLoader loader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
