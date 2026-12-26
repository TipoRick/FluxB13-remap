/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.error.Mark;

public final class SimpleKey {
    private int tokenNumber;
    private boolean required;
    private int index;
    private int line;
    private Mark mark;
    private int column;

    public int getTokenNumber() {
        SimpleKey a;
        return a.index;
    }

    public int getColumn() {
        SimpleKey a;
        return a.tokenNumber;
    }

    public Mark getMark() {
        SimpleKey a;
        return a.mark;
    }

    public boolean isRequired() {
        SimpleKey a;
        return a.required;
    }

    public int getIndex() {
        SimpleKey a;
        return a.column;
    }

    /*
     * WARNING - void declaration
     */
    public SimpleKey(int n, boolean bl, int n2, int n3, int n4, Mark mark) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        SimpleKey a6;
        SimpleKey simpleKey = a6;
        SimpleKey simpleKey2 = a6;
        SimpleKey simpleKey3 = a6;
        simpleKey3.line = a5;
        simpleKey3.required = a4;
        simpleKey2.tokenNumber = a3;
        simpleKey2.index = a2;
        simpleKey.column = a;
        simpleKey.mark = mark;
    }

    public int getLine() {
        SimpleKey a;
        return a.line;
    }

    public String toString() {
        SimpleKey a;
        return new StringBuilder().insert(0, "SimpleKey - tokenNumber=").append(a.line).append(" required=").append(a.required).append(" index=").append(a.tokenNumber).append(" line=").append(a.index).append(" column=").append(a.column).toString();
    }
}

