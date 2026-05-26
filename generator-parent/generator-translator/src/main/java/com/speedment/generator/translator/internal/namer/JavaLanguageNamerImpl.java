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
package com.speedment.generator.translator.internal.namer;

import static java.util.Objects.requireNonNull;
import com.speedment.common.codegen.util.Formatting;
import com.speedment.common.function.CharUnaryOperator;
import com.speedment.generator.translator.namer.JavaLanguageNamer;

/**
 * @author Per Minborg
 */
public final class JavaLanguageNamerImpl implements JavaLanguageNamer {

    @Override
    public String javaTypeName(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaVariableName(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaStaticFieldName(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaPackageName(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaName(final String externalName, CharUnaryOperator mutator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String nameFromExternal(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaNameFromExternal(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String replaceIfJavaUsedWord(final String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String replaceIfIllegalJavaIdentifierCharacter(final String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaObjectName(final String javaTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toUnderscoreSeparated(final String javaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
