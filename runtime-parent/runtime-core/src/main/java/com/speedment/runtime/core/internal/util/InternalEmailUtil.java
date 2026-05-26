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

import java.util.Optional;
import java.util.UUID;
import java.util.prefs.Preferences;
import static java.util.Objects.requireNonNull;

/**
 * @author Emil Forslund
 * @since  3.0.2
 */
public final class InternalEmailUtil {

    private InternalEmailUtil() {
    }

    private static final String ID_FIELD_NAME = "user_id";

    private static final String EMAIL_FIELD_NAME = "user_mail";

    private static final String DEFAULT_EMAIL = "no-mail-specified";

    private static final Preferences PREFERENCES = Preferences.userNodeForPackage(InternalEmailUtil.class);

    public static boolean hasEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setEmail(String email) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UUID getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
