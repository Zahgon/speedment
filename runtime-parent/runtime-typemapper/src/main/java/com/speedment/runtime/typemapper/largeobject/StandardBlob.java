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
package com.speedment.runtime.typemapper.largeobject;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.Arrays;

/**
 * A standard implementation of the Blob interface.
 * <p>
 * By having an implementation, we do not have to
 * require usage of the java.sql.rowset module.
 *
 * @author Per Minborg
 * @since 3.2.0
 */
public final class StandardBlob implements Blob {

    private final long origLen;

    private byte[] buf;

    private long len;

    public StandardBlob(byte[] buf) {
        this.origLen = buf.length;
        this.buf = Arrays.copyOf(buf, buf.length);
        this.len = buf.length;
    }

    @Override
    public long length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBytes(final long posOrdinal, final int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getBinaryStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long position(byte[] pattern, long startOrdinal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long position(Blob pattern, long start) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int setBytes(long pos, byte[] bytes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int setBytes(long posOrdinal, byte[] bytes, int offset, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputStream setBinaryStream(long pos) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void truncate(long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void free() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getBinaryStream(long pos, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertNotFreed() {
        if (buf == null) {
            throw new IllegalStateException("Cannot call a method after free() has been called.");
        }
    }

    private IllegalArgumentException newIllegalArgumentExceptionRange(String name, long startInclusive, long endInclusive, long actual) {
        return new IllegalArgumentException("The " + name + " must be in the range [" + startInclusive + ", " + endInclusive + "] but was " + actual + ".");
    }
}
