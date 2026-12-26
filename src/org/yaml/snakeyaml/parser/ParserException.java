/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ParserException
extends MarkedYAMLException {
    private static final long serialVersionUID = -2349253802798398038L;

    public ParserException(String a, Mark a2, String a3, Mark a4) {
        super(a, a2, a3, a4, null, null);
        ParserException a5;
    }
}

