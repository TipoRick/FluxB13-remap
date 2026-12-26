/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ConstructorException
extends MarkedYAMLException {
    private static final long serialVersionUID = 4782293188600445954L;

    public ConstructorException(String a, Mark a2, String a3, Mark a4, String a5) {
        super(a, a2, a3, a4, a5);
        ConstructorException a6;
    }

    public ConstructorException(String a, Mark a2, String a3, Mark a4) {
        a5(a, a2, a3, a4, (String)null);
        ConstructorException a5;
    }
}

