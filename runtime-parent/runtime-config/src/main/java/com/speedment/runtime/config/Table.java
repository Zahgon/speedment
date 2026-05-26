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
package com.speedment.runtime.config;

import com.speedment.runtime.config.internal.TableImpl;
import com.speedment.runtime.config.mutator.DocumentMutator;
import com.speedment.runtime.config.mutator.TableMutator;
import com.speedment.runtime.config.trait.*;
import com.speedment.runtime.config.util.DocumentUtil;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * A typed {@link Document} that represents a table instance in the database. A
 * {@code Table} is located inside a {@link Schema} and can have multiple
 * {@link Column Columns} as children.
 *
 * @author  Emil Forslund
 * @since   2.0.0
 */
public interface Table extends Document, HasParent<Schema>, HasDeepCopy, HasEnabled, HasId, HasName, HasChildren, HasAlias, HasPackageName, HasMainInterface, HasMutator<TableMutator<? extends Table>> {

    /**
     * Returns {@code true} if this {@code Table} represents a VIEW in the
     * database. VIEW Tables are not necessarily writable and might not have
     * all the functionality a regular Table has.
     * <p>
     * The default value for this property is {@code false}.
     *
     * @return  {@code true} if this is just a SQL VIEW, else {@code false}
     * @since   3.0.11
     */
    default boolean isView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a stream of columns located in this document.
     *
     * @return  columns
     */
    Stream<Column> columns();

    /**
     * Creates a stream of indexes located in this document.
     *
     * @return  indexes
     */
    Stream<Index> indexes();

    /**
     * Creates a stream of foreign keys located in this document.
     *
     * @return  foreign keys
     */
    Stream<ForeignKey> foreignKeys();

    /**
     * Creates a stream of primary key columns located in this document.
     *
     * @return  primary key columns
     */
    Stream<PrimaryKeyColumn> primaryKeyColumns();

    /**
     * Locate the {@link Column} child with the specified id if it exists, else
     * return an empty {@code Optional}.
     *
     * @param id  the {@link HasId#getId()} of the column
     * @return    the child found or an empty {@code Optional}
     */
    default Optional<? extends Column> findColumn(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Locate the {@link Index} child with the specified id if it exists, else
     * return an empty {@code Optional}.
     *
     * @param id  the {@link HasId#getId()} of the index
     * @return    the child found or an empty {@code Optional}
     */
    default Optional<? extends Index> findIndex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Locate the {@link ForeignKey} child with the specified id if it exists,
     * else return an empty {@code Optional}.
     *
     * @param id  the {@link HasId#getId()} of the foreign key
     * @return    the child found or an empty {@code Optional}
     */
    default Optional<? extends ForeignKey> findForeignKey(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Locate the {@link PrimaryKeyColumn} child with the specified id if it
     * exists, else return an empty {@code Optional}.
     *
     * @param id  the {@link HasId#getId()} of the primary key column
     * @return    the child found or an empty {@code Optional}
     */
    default Optional<? extends PrimaryKeyColumn> findPrimaryKeyColumn(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Class<Table> mainInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default TableMutator<? extends Table> mutator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Table deepCopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns a new standard implementation of a {@link Table}
     * with the given {@code parent} and {@code data}
     *
     * @param parent of the config document (nullable)
     * @param data of the config document
     * @return new {@link Table} with the given parameters
     *
     * @throws NullPointerException if the provided {@code data} is {@code null}
     */
    static Table create(Schema parent, Map<String, Object> data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
