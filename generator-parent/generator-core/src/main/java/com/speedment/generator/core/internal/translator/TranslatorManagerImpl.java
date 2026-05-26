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
package com.speedment.generator.core.internal.translator;

import com.speedment.common.codegen.Generator;
import com.speedment.common.codegen.Meta;
import com.speedment.common.codegen.model.File;
import com.speedment.common.codegen.provider.StandardJavaGenerator;
import com.speedment.common.codegen.util.Formatting;
import com.speedment.common.injector.annotation.Config;
import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import com.speedment.generator.core.component.EventComponent;
import com.speedment.generator.core.component.PathComponent;
import com.speedment.generator.core.event.AfterGenerate;
import com.speedment.generator.core.event.BeforeGenerate;
import com.speedment.generator.core.event.FileGenerated;
import com.speedment.generator.core.util.HashUtil;
import com.speedment.generator.translator.Translator;
import com.speedment.generator.translator.TranslatorManager;
import com.speedment.generator.translator.component.CodeGenerationComponent;
import com.speedment.runtime.config.Project;
import com.speedment.runtime.config.Table;
import com.speedment.runtime.config.trait.HasEnabled;
import com.speedment.runtime.core.component.InfoComponent;
import com.speedment.runtime.core.component.ProjectComponent;
import com.speedment.runtime.core.exception.SpeedmentException;
import com.speedment.runtime.core.util.Statistics;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static com.speedment.runtime.config.util.DocumentDbUtil.traverseOver;
import static com.speedment.runtime.core.util.Statistics.Event.GENERATE;
import static java.util.Objects.requireNonNull;

/**
 * @author Emil Forslund
 * @since  3.0.2
 */
public final class TranslatorManagerImpl {

    private static final Logger LOGGER = LoggerManager.getLogger(TranslatorManagerImpl.class);

    private static final String HASH_PREFIX = ".";

    private static final String HASH_SUFFIX = ".md5";

    private final InfoComponent info;

    private final PathComponent paths;

    private final EventComponent events;

    private final ProjectComponent projects;

    private final CodeGenerationComponent codeGenerationComponent;

    private final boolean skipClear;

    private final AtomicInteger fileCounter = new AtomicInteger(0);

    public TranslatorManagerImpl(final InfoComponent info, final PathComponent paths, final EventComponent events, final ProjectComponent projects, final CodeGenerationComponent codeGenerationComponent, @Config(name = "skipClear", value = "false") final boolean skipClear) {
        this.info = requireNonNull(info);
        this.paths = requireNonNull(paths);
        this.events = requireNonNull(events);
        this.projects = requireNonNull(projects);
        this.codeGenerationComponent = requireNonNull(codeGenerationComponent);
        this.skipClear = skipClear;
    }

    public void accept(TranslatorManager delegator, Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void println() {
        System.out.println();
    }

    private void println(String s) {
        System.out.println(s);
    }

    private void printAndFlush(String s) {
        System.out.print(s);
        System.out.flush();
    }

    public void clearExistingFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clearExistingFilesIn(Path directory) throws IOException {
        if (directory.toFile().exists()) {
            try (final DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
                for (final Path entry : stream) {
                    clearExistingFilesInEntry(entry);
                }
            }
        }
    }

    private void clearExistingFilesInEntry(Path entry) throws IOException {
        requireNonNull(entry);
        if (entry.toFile().isDirectory()) {
            clearExistingFilesIn(entry);
            if (isDirectoryEmpty(entry)) {
                Files.delete(entry);
            }
        } else {
            final String filename = entry.toFile().getName();
            if (filename.startsWith(HASH_PREFIX) && filename.endsWith(HASH_SUFFIX)) {
                final Path original = entry.// The hidden folder
                getParent().// The parent folder
                getParent().resolve(// Lookup original .java file
                filename.// Lookup original .java file
                substring(HASH_PREFIX.length(), filename.length() - HASH_SUFFIX.length()));
                if (original.toFile().exists() && HashUtil.compare(original, entry)) {
                    delete(original);
                    delete(entry);
                }
            }
        }
    }

    private static void delete(Path path) throws IOException {
        LOGGER.debug("Deleting '" + path.toString() + "'.");
        Files.delete(path);
    }

    private static boolean isDirectoryEmpty(Path directory) throws IOException {
        try (final DirectoryStream<Path> dirStream = Files.newDirectoryStream(directory)) {
            return !dirStream.iterator().hasNext();
        }
    }

    public void writeToFile(TranslatorManager delegator, Project project, Meta<File, String> meta, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeToFile(TranslatorManager delegator, String filename, String content, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeToFile(Path codePath, String content, boolean overwriteExisting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFilesCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void write(Path path, String content, boolean hidden) throws IOException {
        LOGGER.debug("Creating '" + path.toString() + "'.");
        final Path parent = path.getParent();
        try {
            if (parent != null) {
                Files.createDirectories(parent);
                if (hidden) {
                    setAttributeHidden(parent);
                }
            }
        } catch (final SecurityException se) {
            throw new SpeedmentException("Unable to create directory " + parent.toString(), se);
        }
        Files.write(path, content.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        if (hidden) {
            setAttributeHidden(path);
        }
    }

    private static void setAttributeHidden(Path path) {
        try {
            Files.setAttribute(path, "dos:hidden", true);
        } catch (final IOException | UnsupportedOperationException e) {
            // Ignore. Maybe this is Linux or MacOS
        }
    }

    private String secretFolderName() {
        return "." + info.getTitle().replace(" ", "").replace(".", "").replace("/", "").toLowerCase();
    }
}
