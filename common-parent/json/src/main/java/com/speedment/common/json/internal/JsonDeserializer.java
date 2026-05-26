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
package com.speedment.common.json.internal;

import com.speedment.common.json.JsonSyntaxException;
import com.speedment.common.json.exception.JsonException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/**
 * Internal class that parses a stream of JSON characters into an object
 * representation.
 * <p>
 * This implementation includes a line and column counter that makes it easier
 * to debug an erroneous JSON string. These might add additional overhead to the
 * parsing time and should therefore only be used if the input is expected to
 * have errors.
 *
 * @author Emil Forslund
 * @since  1.0.0
 */
public final class JsonDeserializer implements AutoCloseable {

    private static final String UNKNOWN_ENUM_CONSTANT = "Unknown enum constant '";

    private static final Charset ENCODING = StandardCharsets.UTF_8;

    private static final int TAB_SIZE = 4;

    private final InputStreamReader reader;

    private final AtomicLong row;

    private final AtomicLong col;

    private int character;

    public JsonDeserializer(InputStream in) {
        reader = new InputStreamReader(in, ENCODING);
        row = new AtomicLong(0);
        col = new AtomicLong(0);
    }

    private enum CloseMethod {

        EXIT_FROM_PARENT, CONTINUE_IN_PARENT, NOT_DECIDED
    }

    public Object get() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Object> parseObject() throws IOException {
        final Map<String, Object> object = new LinkedHashMap<>();
        firstChar: switch(nextNonBlankspace()) {
            // If the map should be closed with no entries:
            case // } (close the map)
            0x7D:
                return object;
            // If this character begins a new entry
            case // " (begin key)
            0x22:
                final CloseMethod close = parseEntryInto(object);
                switch(close) {
                    case EXIT_FROM_PARENT:
                        if (character == 0x7D) {
                            // }
                            return object;
                        } else {
                            throw unexpectedCharacterException();
                        }
                    case CONTINUE_IN_PARENT:
                        break firstChar;
                    case NOT_DECIDED:
                        switch(nextNonBlankspace()) {
                            case // , (continue with next entry)
                            0x2C:
                                break firstChar;
                            case // } (close the map)
                            0x7D:
                                return object;
                            default:
                                throw unexpectedCharacterException();
                        }
                    default:
                        throw new IllegalStateException(UNKNOWN_ENUM_CONSTANT + close + "'.");
                }
            // If the first non-whitespace character was not neither
            // a '}' nor a '"':
            default:
                throw unexpectedCharacterException();
        }
        // Parse each remaining entry
        while ((nextNonBlankspace()) == 0x22) {
            // "
            final CloseMethod close = parseEntryInto(object);
            switch(close) {
                case EXIT_FROM_PARENT:
                    if (character == 0x7D) {
                        // }
                        return object;
                    } else {
                        throw unexpectedCharacterException();
                    }
                case CONTINUE_IN_PARENT:
                    continue;
                case NOT_DECIDED:
                    switch(nextNonBlankspace()) {
                        case // , (continue with next entry)
                        0x2C:
                            continue;
                        case // } (close the map)
                        0x7D:
                            return object;
                        default:
                            throw unexpectedCharacterException();
                    }
                default:
                    throw new IllegalStateException(UNKNOWN_ENUM_CONSTANT + close + "'.");
            }
        }
        throw unexpectedCharacterException();
    }

    private CloseMethod parseEntryInto(Map<String, Object> object) throws IOException {
        final StringBuilder keyBuilder = new StringBuilder();
        parseKey: while (true) {
            switch(next()) {
                // If this is an escape character, add the following character
                // without parsing it.
                case // backslash
                0x5C:
                    keyBuilder.append(Character.toChars(next()));
                    continue;
                // If this terminates the key, break the loop.
                case // " (end key)
                0x22:
                    break parseKey;
                // Every other character should be added to the key.
                default:
                    keyBuilder.append(Character.toChars(character));
            }
        }
        final String key = keyBuilder.toString();
        // Read the assignment operator
        if (nextNonBlankspace() != 0x3A) {
            // :
            throw unexpectedCharacterException();
        }
        // Read the value
        switch(nextNonBlankspace()) {
            case // { (begin parsing object)
            0x7B:
                putIfUniqueOrThrow(object, key, parseObject());
                return CloseMethod.NOT_DECIDED;
            case // [ (begin parsing array)
            0x5B:
                putIfUniqueOrThrow(object, key, parseArray());
                return CloseMethod.NOT_DECIDED;
            case // " (begin parsing string)
            0x22:
                putIfUniqueOrThrow(object, key, parseString());
                return CloseMethod.NOT_DECIDED;
            case // f (begin parsing false)
            0x66:
                putIfUniqueOrThrow(object, key, parseFalse());
                return CloseMethod.NOT_DECIDED;
            case // t (begin parsing true)
            0x74:
                putIfUniqueOrThrow(object, key, parseTrue());
                return CloseMethod.NOT_DECIDED;
            case // n (begin parsing null)
            0x6E:
                putIfUniqueOrThrow(object, key, parseNull());
                return CloseMethod.NOT_DECIDED;
            // Digit '0 - 9'
            case 0x30:
            case 0x31:
            case 0x32:
            case 0x33:
            case 0x34:
            case 0x35:
            case 0x36:
            case 0x37:
            case 0x38:
            case 0x39:
            // . (decimal sign)
            case 0x2E:
            case // - (minus sign)
            0x2D:
                return parseNumber(num -> putIfUniqueOrThrow(object, key, num));
            default:
                throw unexpectedCharacterException();
        }
    }

    private List<Object> parseArray() throws IOException {
        final List<Object> list = new LinkedList<>();
        firstChar: switch(nextNonBlankspace()) {
            // If the list should be closed with no entries:
            case // ] (close the list)
            0x5D:
                return list;
            case // { (begin parsing object)
            0x7B:
                list.add(parseObject());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            case // [ (begin parsing array)
            0x5B:
                list.add(parseArray());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            case // " (begin parsing string)
            0x22:
                list.add(parseString());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            case // f (begin parsing false)
            0x66:
                list.add(parseFalse());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            case // t (begin parsing true)
            0x74:
                list.add(parseTrue());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            case // n (begin parsing null)
            0x6E:
                list.add(parseNull());
                switch(nextNonBlankspace()) {
                    case // , (continue with next element)
                    0x2C:
                        // nextEntry
                        break firstChar;
                    case // ] (close the list)
                    0x5D:
                        return list;
                    default:
                        throw unexpectedCharacterException();
                }
            // Digit '0 - 9'
            case 0x30:
            case 0x31:
            case 0x32:
            case 0x33:
            case 0x34:
            case 0x35:
            case 0x36:
            case 0x37:
            case 0x38:
            case 0x39:
            // . (decimal sign)
            case 0x2E:
            case // - (minus sign)
            0x2D:
                final CloseMethod method = parseNumber(list::add);
                switch(method) {
                    case CONTINUE_IN_PARENT:
                        break firstChar;
                    case EXIT_FROM_PARENT:
                        if (character == 0x5D) {
                            // ]
                            return list;
                        } else {
                            throw unexpectedCharacterException();
                        }
                    case NOT_DECIDED:
                        switch(nextNonBlankspace()) {
                            case // , (continue with next element)
                            0x2C:
                                break firstChar;
                            case // ] (close the list)
                            0x5D:
                                return list;
                            default:
                                throw unexpectedCharacterException();
                        }
                    default:
                        throw new IllegalStateException(UNKNOWN_ENUM_CONSTANT + method + "'.");
                }
            default:
                throw unexpectedCharacterException();
        }
        // Parse each remaining entry
        return parseEachRemainingEntry(list);
    }

    private List<Object> parseEachRemainingEntry(List<Object> list) throws IOException {
        while (true) {
            switch(nextNonBlankspace()) {
                case // { (begin parsing object)
                0x7B:
                    list.add(parseObject());
                    break;
                case // [ (begin parsing array)
                0x5B:
                    list.add(parseArray());
                    break;
                case // " (begin parsing string)
                0x22:
                    list.add(parseString());
                    break;
                case // f (begin parsing false)
                0x66:
                    list.add(parseFalse());
                    break;
                case // t (begin parsing true)
                0x74:
                    list.add(parseTrue());
                    break;
                case // n (begin parsing null)
                0x6E:
                    list.add(parseNull());
                    break;
                // Digit '0 - 9'
                case 0x30:
                case 0x31:
                case 0x32:
                case 0x33:
                case 0x34:
                case 0x35:
                case 0x36:
                case 0x37:
                case 0x38:
                case 0x39:
                // . (decimal sign)
                case 0x2E:
                case // - (minus sign)
                0x2D:
                    final CloseMethod method = parseNumber(list::add);
                    switch(method) {
                        case CONTINUE_IN_PARENT:
                            // nextEntry
                            continue;
                        case EXIT_FROM_PARENT:
                            if (character == 0x5D) {
                                // ]
                                return list;
                            } else {
                                throw unexpectedCharacterException();
                            }
                        case NOT_DECIDED:
                            switch(nextNonBlankspace()) {
                                case // , (continue with next element)
                                0x2C:
                                    // nextEntry
                                    continue;
                                case // ] (close the list)
                                0x5D:
                                    return list;
                                default:
                                    throw unexpectedCharacterException();
                            }
                        default:
                            throw new IllegalStateException(UNKNOWN_ENUM_CONSTANT + method + "'.");
                    }
                default:
                    throw unexpectedCharacterException();
            }
            switch(nextNonBlankspace()) {
                case // , (continue with next element)
                0x2C:
                    // nextEntry
                    continue;
                case // ] (close the list)
                0x5D:
                    return list;
                default:
                    throw unexpectedCharacterException();
            }
        }
    }

    private String parseString() throws IOException {
        final StringBuilder builder = new StringBuilder();
        while (true) {
            switch(next()) {
                // If this is an escape character, add the following character
                // without parsing it.
                case // backslash
                0x5C:
                    final int n = next();
                    switch(n) {
                        // \"
                        case 0x22:
                            builder.append('"');
                            break;
                        // \b
                        case 0x62:
                            builder.append('\b');
                            break;
                        // \f
                        case 0x66:
                            builder.append('\f');
                            break;
                        // \n
                        case 0x6E:
                            builder.append('\n');
                            break;
                        // \r
                        case 0x72:
                            builder.append('\r');
                            break;
                        // \t
                        case 0x74:
                            builder.append('\t');
                            break;
                        // \\
                        case 0x5C:
                            builder.append('\\');
                            break;
                        default:
                            builder.append('\\').appendCodePoint(n);
                    }
                    continue;
                // If this terminates the string, break the loop.
                case // " (end key)
                0x22:
                    return builder.toString();
                // Every other character should be added to the key.
                default:
                    builder.append(Character.toChars(character));
            }
        }
    }

    private Boolean parseFalse() throws IOException {
        if (// a
        next() == 0x61 && // l
        next() == 0x6C && // s
        next() == 0x73 && next() == 0x65) {
            // e
            return Boolean.FALSE;
        } else {
            throw unexpectedCharacterException();
        }
    }

    private Boolean parseTrue() throws IOException {
        if (// r
        next() == 0x72 && // u
        next() == 0x75 && next() == 0x65) {
            // e
            return Boolean.TRUE;
        } else {
            throw unexpectedCharacterException();
        }
    }

    private Object parseNull() throws IOException {
        // SonarQube detects bug if next() is called with 0x6C two times
        if (next() == 0x75) {
            // u
            if (next() == 0x6C) {
                // l
                if (next() == 0x6C) {
                    // l
                    return null;
                }
            }
        }
        throw unexpectedCharacterException();
    }

    private CloseMethod parseNumber(Consumer<Number> consumer) throws IOException {
        final StringBuilder builder = new StringBuilder();
        final CloseMethod method;
        parser: while (true) {
            switch(character) {
                // . (decimal sign)
                case 0x2E:
                    builder.append('.');
                    return parseNumberDecimal(consumer, builder);
                // - (minus sign)
                case 0x2D:
                    builder.append('-');
                    next();
                    continue;
                // Digit '0 - 9'
                case 0x30:
                case 0x31:
                case 0x32:
                case 0x33:
                case 0x34:
                case 0x35:
                case 0x36:
                case 0x37:
                case 0x38:
                case 0x39:
                    builder.append(Character.toChars(character));
                    next();
                    continue;
                // }
                case 0x7D:
                case // ]
                0x5D:
                    method = CloseMethod.EXIT_FROM_PARENT;
                    break parser;
                case // ,
                0x2C:
                    method = CloseMethod.CONTINUE_IN_PARENT;
                    break parser;
                case // new line
                0x0A:
                    row.incrementAndGet();
                    col.set(-1);
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                case // tab
                0x09:
                    col.addAndGet(TAB_SIZE - 1L);
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                // space
                case 0x20:
                case // return (ignore)
                0x0D:
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                default:
                    throw unexpectedCharacterException();
            }
        }
        consumer.accept(Long.parseLong(builder.toString()));
        return method;
    }

    private CloseMethod parseNumberDecimal(Consumer<Number> consumer, StringBuilder builder) throws IOException {
        final CloseMethod method;
        parser: while (true) {
            switch(next()) {
                // Digit '0 - 9'
                case 0x30:
                case 0x31:
                case 0x32:
                case 0x33:
                case 0x34:
                case 0x35:
                case 0x36:
                case 0x37:
                case 0x38:
                case 0x39:
                    builder.append(Character.toChars(character));
                    continue;
                // }
                case 0x7D:
                case // ]
                0x5D:
                    method = CloseMethod.EXIT_FROM_PARENT;
                    break parser;
                case // ,
                0x2C:
                    method = CloseMethod.CONTINUE_IN_PARENT;
                    break parser;
                case // new line
                0x0A:
                    row.incrementAndGet();
                    col.set(-1);
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                case // tab
                0x09:
                    col.addAndGet(TAB_SIZE - 1L);
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                // space
                case 0x20:
                case // return (ignore)
                0x0D:
                    method = CloseMethod.NOT_DECIDED;
                    break parser;
                default:
                    throw unexpectedCharacterException();
            }
        }
        final String result = builder.toString();
        if (result.equals(".")) {
            throw new JsonSyntaxException(row, col, "Unexpected character '.'");
        }
        consumer.accept(Double.parseDouble(builder.toString()));
        return method;
    }

    private int nextNonBlankspace() throws IOException {
        while ((character = reader.read()) != -1) {
            col.incrementAndGet();
            switch(character) {
                case // new line
                0x0A:
                    row.incrementAndGet();
                    col.set(-1);
                    continue;
                case // tab
                0x09:
                    col.addAndGet(TAB_SIZE - 1L);
                    continue;
                // space
                case 0x20:
                case // return (ignore)
                0x0D:
                    continue;
                default:
                    return character;
            }
        }
        throw unexpectedEndOfStreamException();
    }

    private int next() throws IOException {
        if ((character = reader.read()) != -1) {
            col.incrementAndGet();
            if (character == 0x0A) {
                // new line
                row.incrementAndGet();
                col.set(-1);
            } else if (character == 0x09) {
                // new tab
                col.addAndGet(TAB_SIZE - 1L);
            }
            return character;
        }
        throw unexpectedEndOfStreamException();
    }

    private JsonSyntaxException unexpectedCharacterException() {
        final String c = new String(Character.toChars(character));
        throw new JsonSyntaxException(row, col, "Unexpected character '" + c + "' (Unicode: " + codePoints(c) + ")");
    }

    private JsonSyntaxException duplicateKeyException(String key) {
        throw new JsonSyntaxException(row, col, "Duplicate key '" + key + "'");
    }

    private JsonSyntaxException unexpectedEndOfStreamException() {
        throw new JsonSyntaxException(row, col, "Unexpected end of stream");
    }

    private void putIfUniqueOrThrow(Map<String, Object> object, String key, Object value) {
        if (object.put(key, value) != null) {
            throw duplicateKeyException(key);
        }
    }

    private String codePoints(String c) {
        final StringJoiner str = new StringJoiner(" ");
        for (int i = 0; i < c.length(); i++) {
            str.add(String.valueOf(Character.codePointAt(c, i)));
        }
        return str.toString();
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
