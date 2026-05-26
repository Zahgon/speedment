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

import com.speedment.common.codegen.constant.SimpleParameterizedType;
import com.speedment.common.codegen.constant.SimpleType;
import com.speedment.common.codegen.model.Class;
import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.util.Formatting;
import com.speedment.common.injector.InjectBundle;
import com.speedment.common.injector.Injector;
import com.speedment.common.mapstream.MapStream;
import com.speedment.generator.translator.AbstractJavaClassTranslator;
import com.speedment.generator.translator.TranslatorSupport;
import com.speedment.runtime.application.AbstractApplicationBuilder;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Table;
import com.speedment.runtime.config.trait.HasEnabled;
import com.speedment.runtime.connector.mariadb.MariaDbBundle;
import com.speedment.runtime.connector.mysql.MySqlBundle;
import com.speedment.runtime.connector.postgres.PostgresBundle;
import com.speedment.runtime.connector.sqlite.SqliteBundle;
import com.speedment.runtime.core.exception.SpeedmentException;
import java.lang.reflect.Type;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static com.speedment.common.codegen.constant.DefaultAnnotationUsage.OVERRIDE;
import static com.speedment.common.codegen.constant.DefaultJavadocTag.AUTHOR;
import static com.speedment.common.codegen.util.Formatting.shortName;
import static com.speedment.generator.standard.lifecycle.GeneratedMetadataTranslator.METADATA;
import static com.speedment.runtime.config.util.DocumentDbUtil.traverseOver;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.*;

/**
 * @author Per Minborg
 * @since 2.4.0
 */
public final class GeneratedApplicationBuilderTranslator extends AbstractJavaClassTranslator<Project, Class> {

    private static final String CLASS = "class";

    public GeneratedApplicationBuilderTranslator(Injector injector, Project doc) {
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

    private Type builderType() {
        return SimpleType.create(getSupport().basePackageName() + "." + getSupport().typeName(getSupport().projectOrThrow()) + "ApplicationBuilder");
    }

    private Type applicationType() {
        return SimpleType.create(getSupport().basePackageName() + "." + getSupport().typeName(getSupport().projectOrThrow()) + "Application");
    }

    private Type applicationImplType() {
        return SimpleType.create(getSupport().basePackageName() + "." + getSupport().typeName(getSupport().projectOrThrow()) + "ApplicationImpl");
    }

    private Type injectorProxyType() {
        return SimpleType.create(getSupport().basePackageName() + "." + getSupport().typeName(getSupport().projectOrThrow()) + "InjectorProxy");
    }

    private Stream<String> databaseBundleClassNames(Project project) {
        return traverseOver(project, Dbms.class).filter(HasEnabled::test).map(Dbms::getTypeName).map(this::toBundleClassName).filter(Optional::isPresent).map(Optional::get);
    }

    private Optional<String> toBundleClassName(String typeName) {
        final Map<String, java.lang.Class<? extends InjectBundle>> bundles = Stream.of(MySqlBundle.class, MariaDbBundle.class, PostgresBundle.class, SqliteBundle.class).collect(toMap(this::stripBundle, Function.identity()));
        return bundles.entrySet().stream().filter(// Name magic...  :-(
        e -> typeName.toLowerCase().contains(e.getKey().toLowerCase())).map(Map.Entry::getValue).map(java.lang.Class::getName).findAny();
    }

    private String stripBundle(java.lang.Class<? extends InjectBundle> clazz) {
        final String simpleName = clazz.getSimpleName();
        final int lastIndex = simpleName.lastIndexOf("Bundle");
        if (lastIndex == -1) {
            throw new SpeedmentException("The class " + clazz + " does not contain a substring 'Bundle'");
        }
        return simpleName.substring(0, lastIndex);
    }
}
