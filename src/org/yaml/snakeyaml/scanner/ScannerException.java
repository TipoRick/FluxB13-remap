/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ScannerException
extends MarkedYAMLException {
    private static final long serialVersionUID = -8816339931365239910L;

    public ScannerException(String a, Mark a2, String a3, Mark a4) {
        a5(a, a2, a3, a4, (Throwable)null);
        ScannerException a5;
    }

    public ScannerException(String a, Mark a2, String a3, Mark a4, Throwable a5) {
        super(a, a2, a3, a4, a5);
        ScannerException a6;
    }
}

