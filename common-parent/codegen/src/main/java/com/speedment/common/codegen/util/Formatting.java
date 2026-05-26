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
package com.speedment.common.codegen.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static com.speedment.common.codegen.internal.util.NullUtil.requireNonNullElements;
import static java.util.Collections.unmodifiableSet;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toSet;

/**
 * Common formatting methods used when generating code.
 *
 * @author Emil Forslund
 */
public final class Formatting {

    private Formatting() {
    }

    /**
     * Returns a string consisting of the specified blocks concatenated
     * and separated by the specified separator.
     *
     * @param separator The separator.
     * @param blocks All the blocks.
     * @return The concatenated string.
     */
    public static String separate(String separator, String... blocks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the specified text but with the first character lowercase.
     *
     * @param input The text.
     * @return The resulting text.
     */
    public static String lcfirst(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the specified text but with the first character uppercase.
     *
     * @param input The text.
     * @return The resulting text.
     */
    public static String ucfirst(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Does something with the first character in the specified String.
     *
     * @param input The String.
     * @param callback The something.
     * @return The new String.
     */
    public static String withFirst(String input, Function<Character, String> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Repeats the specified substring count times.
     * @param str The string to repeat.
     * @param count The number of times to repeat it.
     * @return The new String.
     */
    public static String repeat(String str, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents the specified text, surrounds it with brackets and put the
     * content on a separate line.
     *
     * @param text The text to surround.
     * @return The text with a '{\n' before and a '\n}' afterwards.
     */
    public static String block(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents the specified text, surrounds it with brackets and put the
     * content on a separate line.
     *
     * @param row   the first row of the text.
     * @param rows  the rest of the rows.
     * @return      the text with a '{\n' before and a '\n}' afterwards.
     */
    public static String block(String row, String... rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents the specified text, surrounds it with brackets and put the
     * content on a separate line.
     *
     * @param rows  the rest of the rows.
     * @return      the text with a '{\n' before and a '\n}' afterwards.
     */
    public static String block(Stream<String> rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents one level after each new-line-character as defined by
     * <code>nl()</code>.
     *
     * @param text  the text to indent.
     * @return      the indented text.
     */
    public static String indent(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents one level after each new-line-character as defined by
     * <code>nl()</code>. If multiple strings are specified, new-line characters
     * will be added between them.
     *
     * @param text  the text to indent.
     * @return      the indented text.
     */
    public static String indent(String... text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents one level after each new-line-character as defined by
     * <code>nl()</code>. f multiple strings are specified, new-line characters
     * will be added between them.
     *
     * @param text  the text to indent.
     * @return      the indented text.
     */
    public static String indent(Stream<String> text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indents a variable number of levels level after each new-line-character
     * as defined by <code>nl()</code>.
     *
     * @param text   the text to indent
     * @param steps  the number of steps to indent
     * @return       the indented text
     */
    public static String indent(String text, int steps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the condition is present, the true-function will be called
     * with its value and the result will be returned. Else the
     * false-value will be returned.
     * @param <E> The inner type of the condition.
     * @param <R> The result type.
     * @param condition The condition to be evaluated for presence.
     * @param trueMap The function that will be called if present.
     * @param falseValue The value returned if the condition is not present.
     * @return The value.
     */
    public static <E, R> R ifelse(Optional<E> condition, Function<E, R> trueMap, R falseValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the new-line-character as defined in <code>nl(String)</code>.
     *
     * @return The new-line character.
     */
    public static String nl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets which new-line-character to use. Should be set before any code
     * generation happens for indentation to work as expected.
     *
     * @param nl The new character to use.
     */
    public static void nl(String nl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns two new-line-characters as defined in <code>nl(String)</code>.
     *
     * @return The new-line character.
     */
    public static String dnl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current tab character. This can be defined by using
     * <code>tab(String)</code>.
     *
     * @return The current tab character.
     */
    public static String tab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the tab character to use when generating code. This should only be
     * called before any indentation occurs to prevent errors.
     *
     * @param tab The new tab character.
     */
    public static void tab(String tab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the 'name' part of a long name. This is everything after the last
     * dot for non-parameterized types. For parameterized types the rule applies to
     * the part proceeding the bracket enclosed parameters e.g.
     * {@code long name java.util.Map<String, java.util.Date>}
     * returns {@code Map<String, java.util.Date>}.
     *
     * @param longName The long name.
     * @return The name part.
     */
    public static String shortName(String longName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the 'package' part of a long name. This is everything before the
     * last dot.
     *
     * @param longName The long name.
     * @return The package part.
     */
    public static Optional<String> packageName(String longName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<String> fileToClassName(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String classToJavaFileName(String longName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes the generics and array parts of a class name.
     *
     * @param className  the full class name
     * @return           class name with decorations stripped
     */
    public static String stripGenerics(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Replaces every tab character ({@code \t}) in the specified rows with a
     * number spaces so that the character indexes align. This is called
     * recursively until all tab characters have been replaced. If there are no
     * tabs in the text, the method has no effect.
     * <p>
     * This implementation will begin by splitting the specified string into
     * rows, then apply the alignment. Otherwise it is the same as
     * {@link #alignTabs(List)}.
     *
     * @param rows  a single string with all the rows to align
     * @return      the same string but with tabs replaced with aligning spaces
     */
    public static String alignTabs(String rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Replaces every tab character ({@code \t}) in the specified rows with a
     * number spaces so that the character indexes align. This is called
     * recursively until all tab characters have been replaced. If there are no
     * tabs in the text, the method has no effect.
     * <p>
     * <em>Example:</em>
     * If you call the method on the following code:
     * {@code
     *     this.firstname\t = firstname;\t // Nullable
     *     this.lastname\t = lastname;\t // Nullable
     *     this.email\t = email;\t // Nullable
     *     this.age\t = age;
     * }
     *
     * You will get the following result:
     * {@code
     *     this.firstname = firstname; // Nullable
     *     this.lastname  = lastname;  // Nullable
     *     this.email     = email;     // Nullable
     *     this.age       = age;
     * }
     *
     * @param rows list of rows to operate on
     */
    public static void alignTabs(List<String> rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void replaceTabsWithSpace(List<String> rows, int maxIndex, int i) {
        final String row = rows.get(i);
        final int index = row.indexOf('\t');
        if (index > -1) {
            rows.set(i, row.replaceFirst("\t", Formatting.repeat(" ", maxIndex - index)));
        }
    }

    /**
     * Returns the string but with any leading and trailing quotation marks
     * trimmed.
     *
     * @param s  the string to unquote
     * @return   the string without surrounding quotation marks
     */
    public static String unQuote(final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a static field name representation of the specified camel-cased
     * string.
     *
     * @param externalName  the string
     * @return              the static field name representation
     */
    public static String staticField(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Turns the specified string into an underscore-separated string.
     *
     * @param javaName  the string to parse
     * @return          as underscore separated
     */
    public static String toUnderscoreSeparated(final String javaName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String javaNameFromExternal(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nameFromExternal(final String externalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String replaceIfJavaUsedWord(final String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String replaceIfIllegalJavaIdentifierCharacter(final String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String nl = "\n";

    private static String dnl = "\n\n";

    private static String indent = "    ";

    private static final Character REPLACEMENT_CHARACTER = '_';

    /*
       From http://download.oracle.com/javase/tutorial/java/nutsandbolts/_keywords.html

       Literals
    */
    static final Set<String> JAVA_LITERAL_WORDS = unmodifiableSet(Stream.of("true", "false", "null").collect(toSet()));

    // Java reserved keywords
    static final Set<String> JAVA_RESERVED_WORDS = unmodifiableSet(Stream.of(// Unused
    "const", "goto", // The real ones...
    "abstract", "continue", "for", "new", "switch", "assert", "default", "goto", "package", "synchronized", "boolean", "do", "if", "private", "this", "break", "double", "implements", "protected", "throw", "byte", "else", "import", "public", "throws", "case", "enum", "instanceof", "return", "transient", "catch", "extends", "int", "short", "try", "char", "final", "interface", "static", "void", "class", "finally", "long", "strictfp", "volatile", "const", "float", "native", "super", "while").collect(toSet()));

    static final Set<Class<?>> JAVA_BUILT_IN_CLASSES = unmodifiableSet(Stream.of(Boolean.class, Byte.class, Character.class, Double.class, Float.class, Integer.class, Long.class, Object.class, Short.class, String.class, BigDecimal.class, BigInteger.class, boolean.class, byte.class, char.class, double.class, float.class, int.class, long.class, short.class).collect(toSet()));

    private static final Set<String> JAVA_BUILT_IN_CLASS_WORDS = unmodifiableSet(JAVA_BUILT_IN_CLASSES.stream().map(Class::getSimpleName).collect(toSet()));

    private static final Set<String> JAVA_USED_WORDS = unmodifiableSet(Stream.of(JAVA_LITERAL_WORDS, JAVA_RESERVED_WORDS, JAVA_BUILT_IN_CLASS_WORDS).flatMap(Collection::stream).collect(toSet()));

    private static final Set<String> JAVA_USED_WORDS_LOWER_CASE = unmodifiableSet(JAVA_USED_WORDS.stream().map(String::toLowerCase).collect(toSet()));
}
