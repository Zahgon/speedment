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
import com.speedment.runtime.config.DbmsUtil;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.ProjectUtil;
import com.speedment.runtime.config.trait.HasEnableUtil;
import com.speedment.runtime.config.trait.HasIdUtil;
import com.speedment.runtime.config.trait.HasNameUtil;
import com.speedment.runtime.config.trait.HasPackageNameUtil;
import com.speedment.runtime.core.ApplicationBuilder;
import com.speedment.runtime.core.Speedment;
import com.speedment.tool.config.ProjectProperty;
import com.speedment.tool.config.internal.component.DocumentPropertyComponentImpl;
import com.speedment.tool.core.ToolBundle;
import com.speedment.tool.core.internal.util.ConfigFileHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import java.util.*;
import java.util.function.Consumer;

/**
 * A maven goal (re)creates the configuration file with just the provided initialisation parameters.
 *
 * @author Mark Schrijver
 * @since 3.0.17
 */
public abstract class AbstractInitMojo extends AbstractSpeedmentMojo {

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    private MavenProject mavenProject;

    @Parameter(defaultValue = "${debug}")
    private Boolean debug;

    @Parameter(defaultValue = "${companyName}")
    private String companyName;

    @Parameter(defaultValue = "${appName}")
    private String appName;

    @Parameter(defaultValue = "${package.location}")
    private String packageLocation;

    @Parameter(defaultValue = "${package.name}")
    private String packageName;

    @Parameter(defaultValue = "${dbms.type}")
    private String dbmsType;

    @Parameter(defaultValue = "${dbms.host}")
    private String dbmsHost;

    @Parameter(defaultValue = "${dbms.port}")
    private Integer dbmsPort;

    @Parameter(defaultValue = "${dbms.schemas}")
    private String dbmsSchemas;

    @Parameter(defaultValue = "${dbms.username}")
    private String dbmsUsername;

    @Parameter(defaultValue = "${dbms.password}")
    private String dbmsPassword;

    @Parameter(defaultValue = "${parameters}")
    private ConfigParam[] parameters;

    @Parameter(defaultValue = "${components}")
    private String[] components;

    @Parameter(defaultValue = "${typeMappers}")
    private Mapping[] typeMappers;

    @Parameter(defaultValue = "${configFile}")
    private String configFile;

    protected AbstractInitMojo() {
    }

    protected AbstractInitMojo(Consumer<ApplicationBuilder<?, ?>> configurer) {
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

    private ProjectProperty createProject() {
        ProjectProperty projectProperty = new ProjectProperty();
        Map<String, Object> projectData = new HashMap<>();
        addStringToMap(ProjectUtil.COMPANY_NAME, companyName, getCompanyNameFromMavenProject(), projectData);
        addStringToMap(HasNameUtil.NAME, appName, mavenProject.getArtifactId(), projectData);
        addStringToMap(ProjectUtil.APP_ID, UUID.randomUUID().toString(), null, projectData);
        addStringToMap(HasPackageNameUtil.PACKAGE_NAME, packageName, (mavenProject.getGroupId() + "." + mavenProject.getArtifactId() + ".db").toLowerCase(), projectData);
        addStringToMap(ProjectUtil.PACKAGE_LOCATION, packageLocation, null, projectData);
        addStringToMap(HasIdUtil.ID, appName, mavenProject.getArtifactId(), projectData);
        addBooleanToMap(HasEnableUtil.ENABLED, Boolean.TRUE, projectData);
        addListToMap(ProjectUtil.DBMSES, createDbmses(), projectData);
        projectProperty.merge(new DocumentPropertyComponentImpl(), Project.create(projectData));
        return projectProperty;
    }

    private String getCompanyNameFromMavenProject() {
        if (mavenProject.getOrganization() != null) {
            return mavenProject.getOrganization().getName();
        } else {
            return null;
        }
    }

    private List<Map<String, Object>> createDbmses() {
        List<Map<String, Object>> dbmses = new ArrayList<>(1);
        dbmses.add(createDbms());
        return dbmses;
    }

    private Map<String, Object> createDbms() {
        Map<String, Object> dbmsData = new HashMap<>();
        addStringToMap(HasNameUtil.NAME, appName, mavenProject.getArtifactId(), dbmsData);
        addStringToMap(DbmsUtil.TYPE_NAME, dbmsType, "MySQL", dbmsData);
        addStringToMap(HasIdUtil.ID, appName, mavenProject.getArtifactId(), dbmsData);
        addIntegerToMap(DbmsUtil.PORT, dbmsPort, null, dbmsData);
        addStringToMap(DbmsUtil.IP_ADDRESS, dbmsHost, null, dbmsData);
        addStringToMap(DbmsUtil.CONNECTION_URL, dbmsConnectionUrl(), null, dbmsData);
        addStringToMap(DbmsUtil.USERNAME, dbmsUsername, null, dbmsData);
        addBooleanToMap(HasEnableUtil.ENABLED, Boolean.TRUE, dbmsData);
        addListToMap(DbmsUtil.SCHEMAS, createSchemas(), dbmsData);
        return dbmsData;
    }

    private List<Map<String, Object>> createSchemas() {
        List<Map<String, Object>> schemas = new ArrayList<>();
        if (StringUtils.isNotBlank(dbmsSchemas)) {
            Arrays.stream(dbmsSchemas.split(",")).forEach(schema -> schemas.add(createSchema(schema)));
        } else {
            if (StringUtils.isNotBlank(appName)) {
                schemas.add(createSchema(appName));
            } else {
                schemas.add(createSchema(mavenProject.getArtifactId()));
            }
        }
        return schemas;
    }

    private Map<String, Object> createSchema(String schema) {
        String schemaName = schema.trim();
        Map<String, Object> schemaData = new HashMap<>();
        if (StringUtils.isNotBlank(schemaName)) {
            addStringToMap(HasNameUtil.NAME, schemaName, null, schemaData);
            addStringToMap(HasIdUtil.ID, schemaName, null, schemaData);
            addBooleanToMap(HasEnableUtil.ENABLED, Boolean.TRUE, schemaData);
        }
        return schemaData;
    }

    private void addStringToMap(String key, String value, String defaultValue, Map<String, Object> map) {
        if (StringUtils.isNotBlank(value)) {
            map.put(key, value);
        } else if (StringUtils.isNotBlank(defaultValue)) {
            map.put(key, defaultValue);
        }
    }

    private void addIntegerToMap(String key, Integer value, Integer defaultValue, Map<String, Object> map) {
        if (value != null) {
            map.put(key, value);
        } else if (defaultValue != null) {
            map.put(key, defaultValue);
        }
    }

    private void addBooleanToMap(String key, Boolean value, Map<String, Object> map) {
        if (value != null) {
            map.put(key, value);
        }
    }

    private void addListToMap(String key, List<Map<String, Object>> value, Map<String, Object> map) {
        if (value != null) {
            map.put(key, value);
        }
    }
}
