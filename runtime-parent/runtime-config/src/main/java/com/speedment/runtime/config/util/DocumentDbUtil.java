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
package com.speedment.runtime.config.util;

import com.speedment.runtime.config.*;
import com.speedment.runtime.config.exception.SpeedmentConfigException;
import com.speedment.runtime.config.identifier.ColumnIdentifier;
import com.speedment.runtime.config.identifier.trait.HasColumnId;
import com.speedment.runtime.config.identifier.trait.HasDbmsId;
import com.speedment.runtime.config.identifier.trait.HasSchemaId;
import com.speedment.runtime.config.identifier.trait.HasTableId;
import com.speedment.runtime.config.trait.HasEnabled;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Common utility methods specific to the database document model.
 *
 * @author  Per Minborg
 * @author  Emil Forslund
 * @since   2.3.0
 */
public final class DocumentDbUtil {

    private static final String COULD_NOT_FIND_REFERENCED = "Could not find referenced ";

    private static final String WITH_NAME = " with name '";

    public static Stream<? extends Document> traverseOver(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(Dbms dbms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(PrimaryKeyColumn primaryKeyColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(Index index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(IndexColumn indexColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(ForeignKey foreignKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> traverseOver(ForeignKeyColumn foreignKeyColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Project project, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Dbms dbms, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Schema schema, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Table table, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Column column, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(PrimaryKeyColumn pkColumn, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(Index index, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(IndexColumn indexColumn, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(ForeignKey fk, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> traverseOver(ForeignKeyColumn foreignKeyColumn, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<? extends Document> typedChildrenOf(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the specified {@link Column} represents a column
     * that can only hold unique values in the database.
     *
     * @param column               the column
     * @return                     {@code true} if unique, else {@code false}
     * @throws SpeedmentConfigException  if an index or PK could not be traversed
     */
    public static boolean isUnique(Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the specified document and all its ancestors are
     * enabled. If at least one ancestor is not enabled, {@code false} is
     * returned.
     *
     * @param document  the document to test
     * @return          {@code true} if enabled, else {@code false}
     */
    public static boolean isAllAncestorsEnabled(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Column> referencedColumnIfPresent(Project project, ColumnIdentifier<?> identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Table> referencedTableIfPresent(Project project, ColumnIdentifier<?> identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Schema> referencedSchemaIfPresent(Project project, ColumnIdentifier<?> identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Dbms> referencedDbmsIfPresent(Project project, ColumnIdentifier<?> identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Column> referencedColumnIfPresent(Project project, String dbmsId, String schemaId, String tableId, String columnId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Table> referencedTableIfPresent(Project project, String dbmsId, String schemaId, String tableId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Schema> referencedSchemaIfPresent(Project project, String dbmsId, String schemaId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<? extends Dbms> referencedDbmsIfPresent(Project project, String dbmsId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends HasDbmsId & HasSchemaId & HasTableId & HasColumnId> Column referencedColumn(Project project, T identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends HasDbmsId & HasSchemaId & HasTableId> Table referencedTable(Project project, T identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends HasDbmsId & HasSchemaId> Schema referencedSchema(Project project, T identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Dbms referencedDbms(Project project, HasDbmsId identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Column referencedColumn(Project project, String dbmsName, String schemaName, String tableName, String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Table referencedTable(Project project, String dbmsId, String schemaId, String tableId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Schema referencedSchema(Project project, String dbmsId, String schemaId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Dbms referencedDbms(Project project, String dbmsId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Column first, Column second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(IndexColumn first, IndexColumn second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Index first, Index second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(PrimaryKeyColumn first, PrimaryKeyColumn second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(ForeignKeyColumn first, ForeignKeyColumn second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(ForeignKey first, ForeignKey second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Table first, Table second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Schema first, Schema second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Dbms first, Dbms second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the two specified documents represents the same
     * element in the database. Two documents are considered same if they have
     * the same name and type and their parents are considered same.
     *
     * @param first   the first document
     * @param second  the second document
     * @return        {@code true} if same, else {@code false}
     */
    public static boolean isSame(Project first, Project second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Utility classes should not be instantiated.
     */
    private DocumentDbUtil() {
        throw new UnsupportedOperationException();
    }
}
