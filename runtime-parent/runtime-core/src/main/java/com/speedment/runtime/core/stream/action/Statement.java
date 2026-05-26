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
package com.speedment.runtime.core.stream.action;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import static java.util.Objects.requireNonNull;

/**
 * @author  Per Minborg
 * @since   2.1.0
 */
public final class Statement {

    private final Verb verb;

    private final Property property;

    private static final Map<Statement, Statement> SINGLETONS = new HashMap<>();

    private Statement(Verb verb, Property property) {
        this.verb = requireNonNull(verb);
        this.property = requireNonNull(property);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Verb getVerb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Property getProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Statement of(Verb verb, Property propery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
