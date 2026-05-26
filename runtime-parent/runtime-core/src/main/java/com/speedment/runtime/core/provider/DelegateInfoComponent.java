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
package com.speedment.runtime.core.provider;

import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.internal.component.InfoComponentImpl;

/**
 * @author Per Minborg
 * @since 3.2.0
 */
public final class DelegateInfoComponent implements InfoComponent {

    private final InfoComponent inner;

    public DelegateInfoComponent() {
        inner = new InfoComponentImpl();
    }

    @Override
    public String getVendor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    public String getImplementationVersion() {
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

    @Override
    public boolean isProductionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLicenseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getEditionAndVersionString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBanner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
