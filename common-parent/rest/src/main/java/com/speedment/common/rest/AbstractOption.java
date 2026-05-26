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
package com.speedment.common.rest;

import java.util.Objects;
import static java.util.Objects.requireNonNull;

/**
 * Abstract base class for different types of {@link Option} implementations.
 *
 * @author  Emil Forslund
 * @since   1.0.0
 */
abstract class AbstractOption implements Option {

    private final String key;

    private final String value;

    AbstractOption(String key, String value) {
        this.key = requireNonNull(key);
        this.value = requireNonNull(value);
    }

    @Override
    public final String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
