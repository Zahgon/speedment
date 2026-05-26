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
package com.speedment.common.codegenxml;

import com.speedment.common.codegen.*;
import com.speedment.common.codegen.provider.StandardTransformFactory;
import com.speedment.common.codegenxml.internal.view.*;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * @author Per Minborg
 */
public final class XmlGenerator implements Generator {

    private final Generator inner;

    public XmlGenerator() {
        inner = Generator.create(DependencyManager.create(), new XmlTransformFactory());
    }

    public static Generator forJava() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DependencyManager getDependencyMgr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RenderStack getRenderStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A, B> Stream<Meta<A, B>> metaOn(A from, Class<B> to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A, B> Stream<Meta<A, B>> metaOn(A from, Class<B> to, Class<? extends Transform<A, B>> transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <M> Stream<Meta<M, String>> metaOn(M model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A> Stream<Meta<A, String>> metaOn(Collection<A> models) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A, B> Stream<Meta<A, B>> metaOn(Collection<A> models, Class<B> to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A, B> Stream<Meta<A, B>> metaOn(Collection<A> models, Class<B> to, Class<? extends Transform<A, B>> transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> on(Object model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <M> Stream<String> onEach(Collection<M> models) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A, B> Optional<Meta<A, B>> transform(Transform<A, B> transform, A model, TransformFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class XmlTransformFactory implements TransformFactory {

        private final TransformFactory inner;

        private XmlTransformFactory() {
            inner = new StandardTransformFactory(XmlTransformFactory.class.getSimpleName());
            install(Document.class, DocumentView::new);
            install(XmlDeclaration.class, XmlDeclarationView::new);
            install(DocType.class, DocTypeView::new);
            install(Attribute.class, AttributeView::new);
            install(ContentElement.class, ContentElementView::new);
            install(TagElement.class, TagElementView::new);
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <A, T extends Transform<A, String>> TransformFactory install(Class<A> from, Supplier<T> transformer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <A, B, T extends Transform<A, B>> TransformFactory install(Class<A> from, Class<B> to, Supplier<T> transformer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <A, T extends Transform<A, ?>> Set<Map.Entry<Class<?>, T>> allFrom(Class<A> from) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
