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
package com.speedment.generator.core.translator;

import com.speedment.common.codegen.Meta;
import com.speedment.common.codegen.model.File;
import com.speedment.common.injector.annotation.Config;
import com.speedment.generator.core.component.EventComponent;
import com.speedment.generator.core.component.PathComponent;
import com.speedment.generator.core.internal.translator.TranslatorManagerImpl;
import com.speedment.generator.translator.TranslatorManager;
import com.speedment.generator.translator.component.CodeGenerationComponent;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import java.nio.file.Path;

/**
 * Abstract base implementation for different translator managers.
 *
 * @author Emil Forslund
 * @since  3.0.2
 */
public abstract class AbstractTranslatorManager implements TranslatorManager {

    private final TranslatorManagerImpl helper;

    public AbstractTranslatorManager(final InfoComponent info, final PathComponent paths, final EventComponent events, final ProjectComponent projects, final CodeGenerationComponent codeGenerationComponent, @Config(name = "skipClear", value = "false") final boolean skipClear) {
        helper = new TranslatorManagerImpl(info, paths, events, projects, codeGenerationComponent, skipClear);
    }

    @Override
    public void accept(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearExistingFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeToFile(Project project, Meta<File, String> meta, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeToFile(Project project, String filename, String content, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeToFile(Path location, String content, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFilesCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
