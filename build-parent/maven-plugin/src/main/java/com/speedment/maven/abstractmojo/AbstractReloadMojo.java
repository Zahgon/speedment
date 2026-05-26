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
package com.speedment.maven.abstractmojo;

import com.speedment.maven.parameter.ConfigParam;
import com.speedment.maven.typemapper.Mapping;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.Speedment;
import com.speedment.tool.core.ToolBundle;
import com.speedment.tool.core.internal.util.ConfigFileHelper;
import java.util.function.Consumer;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

/**
 * A maven goal that reloads the JSON configuration file
 * from the database, overwriting all manual changes.
 *
 * @author  Emil Forslund
 * @since   3.0.0
 */
public abstract class AbstractReloadMojo extends AbstractSpeedmentMojo {

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    private MavenProject mavenProject;

    @Parameter(defaultValue = "${debug}")
    private Boolean debug;

    @Parameter(defaultValue = "${dbms.host}")
    private String dbmsHost;

    @Parameter(defaultValue = "${dbms.port}")
    private int dbmsPort;

    @Parameter(defaultValue = "${dbms.username}")
    private String dbmsUsername;

    @Parameter(defaultValue = "${dbms.password}")
    private String dbmsPassword;

    @Parameter(defaultValue = "${components}")
    private String[] components;

    @Parameter(defaultValue = "${typeMappers}")
    private Mapping[] typeMappers;

    @Parameter
    private ConfigParam[] parameters;

    @Parameter(defaultValue = "${configFile}")
    private String configFile;

    protected AbstractReloadMojo() {
    }

    protected AbstractReloadMojo(Consumer<ApplicationBuilder<?, ?>> configurer) {
        super(configurer);
    }

    @Override
    protected void execute(Speedment speedment) throws MojoExecutionException, MojoFailureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void configureBuilder(ApplicationBuilder<?, ?> builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MavenProject project() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean debug() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConfigFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String[] components() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Mapping[] typeMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ConfigParam[] parameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String dbmsHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected int dbmsPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String dbmsUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String dbmsPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
