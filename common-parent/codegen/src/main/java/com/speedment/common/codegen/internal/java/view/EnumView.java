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
package com.speedment.common.codegen.internal.java.view;

import com.speedment.common.codegen.Generator;
import com.speedment.common.codegen.model.Enum;
import com.speedment.common.codegen.util.Formatting;
import java.util.List;
import static com.speedment.common.codegen.util.CollectorUtil.joinIfNotEmpty;
import static com.speedment.common.codegen.internal.util.NullUtil.requireNonNulls;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

/**
 * Transforms from an {@link Enum} to java code.
 *
 * @author Emil Forslund
 */
public final class EnumView extends ClassOrInterfaceView<Enum> {

    @Override
    protected String renderDeclarationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String extendsOrImplementsInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String renderSupertype(Generator gen, Enum model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String onBeforeFields(Generator gen, Enum model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String renderConstructors(Generator gen, Enum model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
