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
package com.speedment.common.codegen.internal;

import com.speedment.common.codegen.*;
import static java.util.Objects.requireNonNull;

/**
 * Meta implementation.
 *
 * @param <A> the model type
 * @param <B> the result type
 */
public final class MetaImpl<A, B> implements Meta<A, B> {

    private final A model;

    private final B result;

    private final Transform<A, B> transform;

    private final TransformFactory factory;

    private final RenderStack stack;

    private final RenderTree tree;

    private MetaImpl(A model, B result, Transform<A, B> transform, TransformFactory factory, RenderStack stack, RenderTree tree) {
        this.model = requireNonNull(model);
        this.result = requireNonNull(result);
        this.transform = requireNonNull(transform);
        this.factory = requireNonNull(factory);
        this.stack = requireNonNull(stack);
        this.tree = requireNonNull(tree);
    }

    @Override
    public B getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Transform<A, B> getTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransformFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public A getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RenderStack getRenderStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RenderTree getRenderTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class MetaBuilder<A, B> implements Meta.Builder<A, B> {

        private A model;

        private B result;

        private Transform<A, B> transform;

        private TransformFactory factory;

        private RenderStack stack;

        private RenderTree tree;

        public MetaBuilder(A model, B result) {
            this.model = requireNonNull(model);
            this.result = requireNonNull(result);
        }

        @Override
        public Meta.Builder<A, B> withResult(B result) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta.Builder<A, B> withTransform(Transform<A, B> transform) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta.Builder<A, B> withFactory(TransformFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta.Builder<A, B> withModel(A model) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta.Builder<A, B> withRenderStack(RenderStack stack) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta.Builder<A, B> withRenderTree(RenderTree tree) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Meta<A, B> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
