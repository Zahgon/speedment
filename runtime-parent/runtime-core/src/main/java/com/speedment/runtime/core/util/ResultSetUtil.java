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
package com.speedment.runtime.core.util;

import com.speedment.runtime.core.db.SqlFunction;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.sql.*;
import java.util.UUID;

/**
 * Utility methods for retrieving nullable and special values from
 * {@code ResultSet}.
 *
 * @author Emil Forslund
 */
public final class ResultSetUtil {

    private ResultSetUtil() {
    }

    // Null safe RS getters, must have the same name as ResultSet getters
    public static Object getObject(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getBoolean(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Byte getByte(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short getShort(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer getInt(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getLong(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float getFloat(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double getDouble(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getString(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date getDate(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Time getTime(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp getTimestamp(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal getBigDecimal(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Blob getBlob(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Clob getClob(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Array getArray(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Ref getRef(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static URL getURL(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RowId getRowId(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NClob getNClob(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLXML getSQLXML(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UUID getUUID(final ResultSet resultSet, final String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Null safe RS getters (int), must have the same name as ResultSet getters
    public static Object getObject(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getBoolean(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Byte getByte(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short getShort(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer getInt(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getLong(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float getFloat(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double getDouble(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getString(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date getDate(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Time getTime(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp getTimestamp(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal getBigDecimal(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger getBigInteger(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Blob getBlob(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Clob getClob(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Array getArray(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Ref getRef(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static URL getURL(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RowId getRowId(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NClob getNClob(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLXML getSQLXML(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UUID getUUID(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] getBytes(final ResultSet resultSet, final int ordinalPosition) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> T getNullableFrom(ResultSet rs, SqlFunction<ResultSet, T> mapper) throws SQLException {
        final T result = mapper.apply(rs);
        return rs.wasNull() ? null : result;
    }
}
