/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

public class ScannerImpl$Chomping {
    private final Boolean value;
    private final int increment;

    /*
     * WARNING - void declaration
     */
    public ScannerImpl$Chomping(Boolean bl, int n) {
        void a;
        ScannerImpl$Chomping a2;
        ScannerImpl$Chomping scannerImpl$Chomping = a2;
        scannerImpl$Chomping.value = a;
        scannerImpl$Chomping.increment = n;
    }

    public boolean chompTailIsNotFalse() {
        ScannerImpl$Chomping a;
        if (a.value != null && a.value.booleanValue()) {
            return true;
        }
        return false;
    }

    public int getIncrement() {
        ScannerImpl$Chomping a;
        return a.increment;
    }

    public boolean chompTailIsTrue() {
        ScannerImpl$Chomping a;
        if (a.value == null || a.value.booleanValue()) {
            return true;
        }
        return false;
    }
}

