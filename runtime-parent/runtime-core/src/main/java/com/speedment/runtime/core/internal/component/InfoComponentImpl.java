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
package com.speedment.runtime.core.internal.component;

import com.speedment.runtime.core.component.InfoComponent;

/**
 * Default implementation of the {@link InfoComponent}-interface.
 *
 * @author  Emil Forslund
 * @since   3.0.0
 */
public final class InfoComponentImpl implements InfoComponent {

    @Override
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSubtitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRepository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public // to work with the version update script
    String getImplementationVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getVendor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSpecificationVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSpecificationNickname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
