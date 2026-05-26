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
package com.speedment.generator.translator.util;

import static com.speedment.common.invariant.NullUtil.requireNonNullElements;
import com.speedment.generator.translator.namer.JavaLanguageNamer;
import java.util.*;
import static java.util.Objects.requireNonNull;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * @author  Per Minborg
 * @since   2.1.0
 */
public enum Pluralis {

    INSTANCE;

    private final List<Rule> rules;

    private final Set<String> uncountables;

    private final Map<String, String> irregulars;

    Pluralis() {
        rules = new ArrayList<>();
        uncountables = new HashSet<>();
        irregulars = new HashMap<>();
        init();
        // Search the general rules last
        Collections.reverse(rules);
    }

    public String pluralizeJavaIdentifier(String javaIdentifier, JavaLanguageNamer javaLanguageNamer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a plural version in normalized form of the given word.
     *
     * @param word the given singular word form
     * @return a plural version in normalized form of the given word
     */
    public String pluralize(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a textual representation of an ordinal. 1 = 1st, 2 = 2nd, 101
     * = 101st, 111 = 111th
     *
     * @param number the ordinal number
     * @return a textual representation of an ordinal
     */
    public String ordinalize(final int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns if the provided word is considered as an uncountable.
     *
     * @param word to check
     * @return if the provided word is considered as an uncountable
     */
    public boolean isUncountable(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIrregular(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addRule(String rule, String replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addIrregular(String singular, String plural) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUncountable(String... words) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String normalize(String input) {
        requireNonNull(input);
        return normalizeMapper().apply(input);
    }

    public Function<String, String> normalizeMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void init() {
        addRule("$", "s");
        addRule("(.+)s$", "$1ses");
        addRule("(ax|test)is$", "$1es");
        addRule("(octop)us$", "$1i");
        addRule("(octop|vir)i$", "$1i");
        addRule("(alias|status)$", "$1es");
        addRule("(bu)s$", "$1ses");
        addRule("(buffal|tomat)o$", "$1oes");
        addRule("([ti])um$", "$1a");
        addRule("([ti])a$", "$1a");
        addRule("sis$", "ses");
        addRule("(?:([^f])fe|([lr])f)$", "$1$2ves");
        addRule("(hive)$", "$1s");
        addRule("([^aeiouy]|qu)y$", "$1ies");
        addRule("(x|ch|ss|sh)$", "$1es");
        addRule("(matr|vert|ind)ix|ex$", "$1ices");
        addRule("([m|l])ouse$", "$1ice");
        addRule("([m|l])ice$", "$1ice");
        addRule("^(ox)$", "$1en");
        addRule("(quiz)$", "$1zes");
        addIrregular("woman", "women");
        addIrregular("man", "men");
        addIrregular("child", "children");
        addIrregular("sex", "sexes");
        addIrregular("person", "people");
        addUncountable("furniture", "equipment", "information", "rice", "money", "species", "series", "fish", "sheep", "data");
    }

    private static final class Rule implements Function<String, Optional<String>> {

        private final String expression;

        private final Pattern expressionPattern;

        private final String replacement;

        private Rule(final String expression, final String replacement) {
            this.expression = requireNonNull(expression);
            this.replacement = requireNonNull(replacement);
            this.expressionPattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        }

        /**
         * Apply the rule against the input string, returning the modified
         * string or null if the rule didn't apply (and no modifications were
         * made)
         *
         * @param input the input string
         * @return the modified string if this rule applied, or null if the
         * input was not modified by this rule
         */
        @Override
        public Optional<String> apply(String input) {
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

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
