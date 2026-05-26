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

import com.speedment.common.codegen.constant.SimpleType;
import com.speedment.common.codegen.model.Class;
import com.speedment.common.codegen.model.File;
import com.speedment.common.injector.Injector;
import com.speedment.generator.translator.AbstractJavaClassTranslator;
import com.speedment.runtime.application.AbstractApplicationBuilder;
import com.speedment.runtime.application.AbstractSpeedment;
import com.speedment.runtime.config.Project;
import java.lang.reflect.Type;

/**
 * @author Emil Forslund
 * @since  3.0.0
 */
public final class GeneratedApplicationImplTranslator extends AbstractJavaClassTranslator<Project, Class> {

    public GeneratedApplicationImplTranslator(Injector injector, Project project) {
        super(injector, project, Class::of);
    }

    @Override
    protected String getClassOrInterfaceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInGeneratedPackage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Class makeCodeGenModel(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getJavadocRepresentText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Type generatedType() {
        return SimpleType.create(getSupport().basePackageName() + ".generated.Generated" + getSupport().typeName(getSupport().projectOrThrow()) + "Application");
    }
}
