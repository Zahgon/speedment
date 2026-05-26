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
package com.speedment.plugins.enums.internal.ui;

import com.speedment.common.logger.Logger;
import com.speedment.common.logger.LoggerManager;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.util.StringConverter;
import java.util.concurrent.atomic.AtomicBoolean;
import static java.util.Objects.requireNonNull;

final class EnumCell extends TextFieldListCell<String> {

    private static final Logger LOGGER = LoggerManager.getLogger(EnumCell.class);

    private final ObservableList<String> strings;

    private String labelString;

    EnumCell(ObservableList<String> strings) {
        super();
        this.strings = requireNonNull(strings);
        setConverter(myConverter());
    }

    @Override
    public void startEdit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StringConverter<String> myConverter() {
        return new MyStringConverter();
    }

    protected final class MyStringConverter extends StringConverter<String> {

        @Override
        public String toString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String fromString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
