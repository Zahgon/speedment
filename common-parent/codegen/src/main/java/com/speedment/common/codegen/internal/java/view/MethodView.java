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
import com.speedment.common.codegen.model.Method;
import com.speedment.common.codegen.util.Formatting;
import java.util.Optional;
import static com.speedment.common.codegen.internal.util.NullUtil.requireNonNulls;
import static com.speedment.common.codegen.model.modifier.Modifier.ABSTRACT;

/**
 * Transforms from a {@link Method} to java code.
 *
 * @author Emil Forslund
 */
public final class MethodView implements Transform<Method, String>, HasNameView<Method>, HasTypeView<Method>, HasThrowsView<Method>, HasGenericsView<Method>, HasFieldsView<Method>, HasJavadocView<Method>, HasAnnotationUsageView<Method>, HasCodeView<Method>, HasModifiersView<Method> {

    @Override
    public Optional<String> transform(Generator gen, Method model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String fieldSeparator(Method model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String throwsSuffix(Method model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean useTripleDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean splitFields(Method model) {
        return model.getFields().size() >= 3 || model.getFields().stream().anyMatch(f -> !f.getAnnotations().isEmpty());
    }
}
