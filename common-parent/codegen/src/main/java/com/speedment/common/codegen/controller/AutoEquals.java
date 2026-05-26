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
package com.speedment.common.codegen.controller;

import com.speedment.common.codegen.model.*;
import com.speedment.common.codegen.model.trait.*;
import com.speedment.common.codegen.util.Formatting;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import static com.speedment.common.codegen.constant.DefaultAnnotationUsage.OVERRIDE;
import static com.speedment.common.codegen.constant.DefaultJavadocTag.PARAM;
import static com.speedment.common.codegen.constant.DefaultJavadocTag.RETURN;
import static java.util.Objects.requireNonNull;

/**
 * This control can be applied on a class, enum or similar to auto generate
 * an <code>equals</code> and a <code>hashCode</code> method. The control uses
 * all the fields to determine the salt.
 * <p>
 * The control must be instantiated with the {@link File} as a parameter.
 * The reason for this is that the generated methods might require new
 * dependencies to be imported.
 * <p>
 * To use <code>AutoEquals</code>, follow this example:
 * <pre>
 *     file.add(
 *         Class.of("Vector2f")
 *             .add(Field.of("x", FLOAT_PRIMITIVE)
 *                 .public_()
 *                 .set(new NumberValue(0)))
 *
 *             .add(Field.of("y", FLOAT_PRIMITIVE)
 *                 .public_()
 *                 .set(new NumberValue(0)))
 *
 *             .call(new AutoEquals&lt;&gt;(file))
 *     );
 * </pre>
 * <p>
 * If one of the methods already exists, it will not be overwritten.
 *
 * @author Emil Forslund
 * @param <T> The extending type
 */
public final class AutoEquals<T extends HasFields<T> & HasMethods<T> & HasName<T>> implements Consumer<T> {

    protected final HasImports<?> importer;

    protected static final String EQUALS = "equals";

    protected static final String HASHCODE = "hashCode";

    /**
     * Instantiates the <code>AutoEquals</code> using something that imports
     * can be added to. This can for an example be a {@link File}.
     *
     * @param importer  the importer
     */
    public AutoEquals(HasImports<?> importer) {
        this.importer = requireNonNull(importer);
    }

    /**
     * Adds an <code>equals()</code> and a <code>hashCode()</code> method to
     * the specified model.
     * <p>
     * If one of the methods already exists, it will not be overwritten.
     *
     * @param model  the model
     */
    @Override
    public void accept(T model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The <code>equals()</code>-part of the <code>accept</code> method.
     *
     * @param model  the model
     */
    protected void acceptEquals(T model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The <code>hashCode()</code>-part of the <code>accept</code> method.
     *
     * @param model  the model
     */
    protected void acceptHashcode(T model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates code for comparing the specified field in this and another
     * object.
     *
     * @param f  the field
     * @return   the comparing code
     */
    protected String compare(Field f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates code for hashing the specified field.
     *
     * @param f  the field
     * @return   the hashing code
     */
    protected String hash(Field f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns <code>true</code> if the specified type is a primitive type.
     *
     * @param type  the type
     * @return      <code>true</code> if primitive, else <code>false</code>
     */
    protected boolean isPrimitive(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns if a method with the specified signature exists.
     *
     * @param model   the model
     * @param method  the method name to look for
     * @param params  the number of parameters in the signature
     * @return        <code>true</code> if found, else <code>false</code>
     */
    protected boolean hasMethod(T model, String method, int params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
