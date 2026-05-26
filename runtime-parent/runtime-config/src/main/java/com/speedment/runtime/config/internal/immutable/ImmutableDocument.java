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
package com.speedment.runtime.config.internal.immutable;

import com.speedment.runtime.config.Document;
import com.speedment.runtime.config.provider.BaseDocument;
import com.speedment.runtime.config.util.DocumentUtil;
import static com.speedment.runtime.config.util.DocumentUtil.toStringHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import static java.util.stream.Collectors.toList;
import java.util.stream.Stream;

/**
 * @author Emil Forslund
 */
public class ImmutableDocument extends BaseDocument {

    private final Map<String, List<Document>> children;

    protected ImmutableDocument(Map<String, Object> data) {
        super(null, Collections.unmodifiableMap(data));
        children = new ConcurrentSkipListMap<>();
    }

    protected ImmutableDocument(Document parent, Map<String, Object> data) {
        super(parent, Collections.unmodifiableMap(data));
        children = new ConcurrentSkipListMap<>();
    }

    @Override
    public final Map<String, Object> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void put(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <P extends Document, T extends Document> Stream<T> children(String key, BiFunction<P, Map<String, Object>, T> constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ImmutableDocument wrap(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
