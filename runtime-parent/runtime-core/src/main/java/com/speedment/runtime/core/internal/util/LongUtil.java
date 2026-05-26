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
package com.speedment.runtime.core.internal.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import static java.util.Objects.requireNonNull;

/**
 * @author pemi
 */
public final class LongUtil {

    private LongUtil() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends Number> T cast(Long l, Class<T> targetClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void checkRange(Long value, long min, long max) {
        // value is nullable
        if (value == null) {
            // No check
            return;
        }
        if (value > max || value < min) {
            throw new IllegalArgumentException("The value " + value + " is out of the specified range [" + min + ", " + max + "]");
        }
    }
}
