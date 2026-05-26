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
package com.speedment.generator.translator.provider;

import com.speedment.common.function.CharUnaryOperator;
import com.speedment.generator.translator.internal.namer.JavaLanguageNamerImpl;
import com.speedment.generator.translator.namer.JavaLanguageNamer;

public final class StandardJavaLanguageNamer implements JavaLanguageNamer {

    private final JavaLanguageNamer inner;

    public StandardJavaLanguageNamer() {
        this.inner = new JavaLanguageNamerImpl();
    }

    @Override
    public String javaTypeName(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaVariableName(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaStaticFieldName(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaPackageName(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaName(String externalName, CharUnaryOperator mutator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaNameFromExternal(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String nameFromExternal(String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String replaceIfJavaUsedWord(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String replaceIfIllegalJavaIdentifierCharacter(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String javaObjectName(String javaTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toUnderscoreSeparated(String javaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toHumanReadable(String javaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaLanguageNamer create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
