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
import com.speedment.common.codegen.Transform;
import com.speedment.common.codegen.internal.java.view.trait.*;
import com.speedment.common.codegen.model.InterfaceMethod;
import com.speedment.common.codegen.util.Formatting;
import java.util.Optional;
import static com.speedment.common.codegen.model.modifier.Modifier.DEFAULT;
import static com.speedment.common.codegen.model.modifier.Modifier.STATIC;
import static java.util.Objects.requireNonNull;

/**
 * Transforms from an {@link InterfaceMethod} to java code.
 *
 * @author Emil Forslund
 */
public final class InterfaceMethodView implements Transform<InterfaceMethod, String>, HasModifiersView<InterfaceMethod>, HasNameView<InterfaceMethod>, HasTypeView<InterfaceMethod>, HasThrowsView<InterfaceMethod>, HasGenericsView<InterfaceMethod>, HasFieldsView<InterfaceMethod>, HasJavadocView<InterfaceMethod>, HasAnnotationUsageView<InterfaceMethod>, HasCodeView<InterfaceMethod> {

    @Override
    public Optional<String> transform(Generator gen, InterfaceMethod model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String fieldSeparator(InterfaceMethod model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String throwsSuffix(InterfaceMethod model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean useTripleDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
