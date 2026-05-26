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
package com.speedment.runtime.core.internal.stream.builder;

import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.internal.stream.builder.pipeline.PipelineImpl;
import com.speedment.runtime.core.internal.stream.builder.streamterminator.StreamTerminator;
import com.speedment.runtime.core.stream.ComposeRunnableUtil;
import com.speedment.runtime.core.stream.action.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import static java.util.Objects.requireNonNull;
import java.util.Set;
import java.util.function.*;
import java.util.stream.BaseStream;

/**
 * @author pemi
 * @param <T> The type of the super class
 * @param <P> Pipeline type
 */
public abstract class AbstractStreamBuilder<T extends AbstractStreamBuilder<T, P>, P> {

    private static final Logger LOGGER = LoggerManager.getLogger(AbstractStreamBuilder.class);

    protected final PipelineImpl<?> pipeline;

    protected final StreamTerminator streamTerminator;

    // Keeps track of the chain of streams so that we can auto-close them all
    protected final Set<BaseStream<?, ?>> streamSet;

    // The close handlers for this particular stream
    private final List<Runnable> closeHandlers;

    private boolean closed;

    private boolean linkedOrConsumed;

    AbstractStreamBuilder(PipelineImpl<?> pipeline, StreamTerminator streamTerminator, Set<BaseStream<?, ?>> streamSet) {
        this.pipeline = requireNonNull(pipeline);
        this.streamTerminator = requireNonNull(streamTerminator);
        this.closeHandlers = new ArrayList<>();
        this.streamSet = streamSet;
        this.linkedOrConsumed = false;
    }

    protected T append(Action<?, ?> newAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T sequential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T parallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T unordered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T onClose(Runnable closeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void assertNotLinkedOrConsumedAndSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected P pipeline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private T self() {
        @SuppressWarnings("unchecked")
        final T thizz = (T) this;
        return thizz;
    }

    protected boolean finallyCloseBoolean(BooleanSupplier bs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long finallyCloseLong(LongSupplier lp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int finallyCloseInt(IntSupplier is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double finallyCloseDouble(DoubleSupplier ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void finallyClose(Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> T finallyCloseReference(Supplier<T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Set<BaseStream<?, ?>> newStreamSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
