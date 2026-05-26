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
package com.speedment.generator.standard.lifecycle;

import com.speedment.common.codegen.constant.DefaultType;
import com.speedment.common.codegen.model.Class;
import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.util.Formatting;
import com.speedment.common.injector.Injector;
import com.speedment.common.json.Json;
import com.speedment.generator.translator.AbstractJavaClassTranslator;
import com.speedment.runtime.application.AbstractApplicationMetadata;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.mutator.ProjectMutator;
import com.speedment.runtime.config.util.DocumentTranscoder;
import com.speedment.runtime.core.ApplicationMetadata;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import static com.speedment.common.codegen.constant.DefaultAnnotationUsage.OVERRIDE;
import static com.speedment.common.codegen.constant.DefaultJavadocTag.AUTHOR;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toList;

/**
 * @author Per Minborg
 */
public final class GeneratedMetadataTranslator extends AbstractJavaClassTranslator<Project, Class> {

    private static final int LINES_PER_METHOD = 100;

    private static final String INIT_PART_METHOD_NAME = "initPart";

    private static final String STRING_BUILDER_NAME = "sb";

    static final String METADATA = "Metadata";

    public GeneratedMetadataTranslator(Injector injector, Project doc) {
        super(injector, doc, Class::of);
    }

    @Override
    public boolean isInGeneratedPackage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Class makeCodeGenModel(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Method addNewSubMethod(List<Method> methods) {
        final Method m = Method.of(INIT_PART_METHOD_NAME + methods.size(), void.class).private_().static_().add(Field.of(STRING_BUILDER_NAME, StringBuilder.class));
        methods.add(m);
        m.add("Stream.of(");
        return m;
    }

    @Override
    protected Javadoc getJavaDoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getJavadocRepresentText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getClassOrInterfaceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
