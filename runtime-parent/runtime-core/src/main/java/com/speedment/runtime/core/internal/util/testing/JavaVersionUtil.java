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
package com.speedment.runtime.core.internal.util.testing;

import static com.speedment.runtime.core.internal.util.testing.JavaVersionUtil.JavaVersion.*;

/**
 * @author Per Minborg
 */
public final class JavaVersionUtil {

    public enum JavaVersion {

        UNKNOWN,
        EIGHT,
        NINE,
        TEN,
        ELEVEN,
        TWELVE,
        THIRTEEN,
        FOURTEEN
    }

    public static boolean is8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is13() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean is14() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaVersion getJavaVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
