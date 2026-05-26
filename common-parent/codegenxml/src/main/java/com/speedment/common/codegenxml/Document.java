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
package com.speedment.common.codegenxml;

import com.speedment.common.codegenxml.internal.DocumentImpl;
import com.speedment.common.codegenxml.trait.HasElements;
import java.util.List;
import java.util.Optional;

/**
 * @author Per Minborg
 */
public interface Document extends HasElements<Document> {

    default Document preambleAdd(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Element> preamble();

    Document setXmlDeclaration(XmlDeclaration declaration);

    Optional<XmlDeclaration> getXmlDeclaration();

    Document setDocType(DocType docType);

    Optional<DocType> getDocType();

    Document setRoot(TagElement root);

    TagElement getRoot();

    static Document of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Document html(TagElement root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Document xmlWithDocType(TagElement root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Document xml(TagElement root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
