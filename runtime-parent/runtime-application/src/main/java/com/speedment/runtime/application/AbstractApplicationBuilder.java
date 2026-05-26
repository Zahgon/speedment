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
package com.speedment.runtime.application;

import com.speedment.common.injector.InjectBundle;
import com.speedment.common.injector.Injector;
import com.speedment.common.injector.InjectorBuilder;
import com.speedment.common.injector.InjectorProxy;
import com.speedment.common.injector.exception.CyclicReferenceException;
import com.speedment.common.jvm_version.JvmVersion;
import com.speedment.common.logger.Level;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.runtime.application.internal.util.JpmsUtil;
import com.speedment.runtime.config.Dbms;
import com.speedment.runtime.config.Document;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Schema;
import com.speedment.runtime.config.trait.HasEnabled;
import com.speedment.runtime.config.trait.HasName;
import com.speedment.runtime.config.util.DocumentDbUtil;
import com.speedment.runtime.config.util.DocumentUtil;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.ApplicationMetadata;
import com.speedment.runtime.core.Speedment;
import com.speedment.runtime.core.component.*;
import com.speedment.runtime.core.db.DbmsMetadataHandler;
import com.speedment.runtime.core.db.DbmsType;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.manager.Manager;
import com.speedment.runtime.core.util.DatabaseUtil;
import com.speedment.runtime.welcome.HasOnWelcome;
import java.sql.SQLException;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import static com.speedment.common.injector.execution.ExecutionBuilder.resolved;
import static com.speedment.common.injector.execution.ExecutionBuilder.started;
import static com.speedment.runtime.config.util.DocumentUtil.Name.DATABASE_NAME;
import static java.lang.Boolean.TRUE;
import static java.util.Objects.requireNonNull;

/**
 * This abstract class is implemented by classes that can build a
 * {@link Speedment} application.
 *
 * @param <APP> the type that is being built
 * @param <BUILDER> the (self) type of the AbstractApplicationBuilder
 *
 * @author Per Minborg
 * @author Emil Forslund
 * @since 2.0.0
 */
public abstract class AbstractApplicationBuilder<APP extends Speedment, BUILDER extends AbstractApplicationBuilder<APP, BUILDER>> implements ApplicationBuilder<APP, BUILDER> {

    private static final Logger LOGGER = LoggerManager.getLogger(LogType.APPLICATION_BUILDER.getLoggerName());

    private final InjectorBuilder injectorBuilder;

    private boolean skipCheckDatabaseConnectivity;

    private boolean skipValidateRuntimeConfig;

    private boolean skipLogoPrintout;

    protected AbstractApplicationBuilder(final Class<? extends APP> applicationImplClass, final Class<? extends ApplicationMetadata> metadataClass) {
        this(Injector.builder().withBundle(RuntimeBundle.class).withComponent(applicationImplClass).withComponent(metadataClass));
    }

    protected AbstractApplicationBuilder(final ClassLoader classLoader, final Class<? extends APP> applicationImplClass, final Class<? extends ApplicationMetadata> metadataClass) {
        this(Injector.builder(classLoader).withBundle(RuntimeBundle.class).withComponent(applicationImplClass).withComponent(metadataClass));
    }

    protected AbstractApplicationBuilder(final InjectorBuilder injectorBuilder) {
        this.injectorBuilder = requireNonNull(injectorBuilder);
        this.skipCheckDatabaseConnectivity = false;
        this.skipValidateRuntimeConfig = false;
    }

    @Override
    public <C extends Document & HasEnabled> BUILDER with(final Class<C> type, final String name, final BiConsumer<Injector, C> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C extends Document & HasEnabled> BUILDER with(final Class<C> type, final BiConsumer<Injector, C> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C extends Document & HasEnabled> BUILDER with(final Class<C> type, final Consumer<C> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withParam(final String key, final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPassword(final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPassword(final String dbmsName, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPassword(final String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPassword(final String dbmsName, final String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withUsername(final String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withUsername(final String dbmsName, final String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withIpAddress(final String ipAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withIpAddress(final String dbmsName, final String ipAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPort(final int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withPort(final String dbmsName, final int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withSchema(final String schemaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withSchema(final String oldSchemaName, final String schemaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withConnectionUrl(final String connectionUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withConnectionUrl(final String dbmsName, final String connectionUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <M extends Manager<?>> BUILDER withManager(final Class<M> managerImplType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withSkipCheckDatabaseConnectivity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withSkipValidateRuntimeConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withSkipLogoPrintout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withBundle(final Class<? extends InjectBundle> bundleClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withComponent(final Class<?> injectableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> BUILDER withComponent(final Class<T> injectableClass, final Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withInjectorProxy(final InjectorProxy injectorProxy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withLogging(final HasLoggerName namer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BUILDER withAllowStreamIteratorAndSpliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final APP build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds the application using the specified injector.
     *
     * @param injector the injector to use
     * @return the built instance.
     */
    protected abstract APP build(Injector injector);

    protected void validateRuntimeConfig(final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkDatabaseConnectivity(final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prints a welcome message to the output channel.
     *
     * @param injector the injector to use
     */
    protected void printWelcomeMessage(final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BUILDER self() {
        @SuppressWarnings("unchecked")
        final BUILDER builder = (BUILDER) this;
        return builder;
    }

    Optional<Boolean> isVersionOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> void withInjectable(final InjectorBuilder injector, final Class<T> injectableImplType) {
        requireNonNull(injectableImplType);
        injector.withComponent(injectableImplType);
    }

    private void printStreamSupplierOrder(final Injector injector) {
        injector.get(StreamSupplierComponent.class).ifPresent(root -> {
            if (root.sourceStreamSupplierComponents().findAny().isPresent()) {
                LOGGER.info("Current " + StreamSupplierComponent.class.getSimpleName() + " hierarchy:");
                printStreamSupplierOrder(root, 0);
            }
        });
    }

    private void printStreamSupplierOrder(final StreamSupplierComponent ssc, final int level) {
        LOGGER.info("%s%s (0x%08x) %s", indent(level), ssc.getClass().getSimpleName(), ssc.hashCode(), ssc.isImmutable() ? "mutable" : "immutable");
        ssc.sourceStreamSupplierComponents().forEachOrdered(child -> printStreamSupplierOrder(child, level + 1));
    }

    private String indent(final int level) {
        return IntStream.range(0, level).collect(StringBuilder::new, (sb, i) -> sb.append("    "), StringBuilder::append).toString();
    }
}
