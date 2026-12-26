/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.reader;

import org.yaml.snakeyaml.error.YAMLException;

public class ReaderException
extends YAMLException {
    private final String name;
    private final char character;
    private static final long serialVersionUID = 8710781187529689083L;
    private final int position;

    public String getName() {
        ReaderException a;
        return new StringBuilder().insert(0, "unacceptable character '").append(a.character).append("' (0x").append(Integer.toHexString(a.character).toUpperCase()).append(") ").append(a.getMessage()).append("\nin \"").append(a.name).append("\", position ").append(a.position).toString();
    }

    /*
     * WARNING - void declaration
     */
    public ReaderException(String string, int n, char c, String string2) {
        void a;
        void a2;
        void a3;
        ReaderException a4;
        ReaderException readerException = a4;
        super((String)a3);
        a4.name = a2;
        readerException.character = a;
        readerException.position = n;
    }

    public String toString() {
        ReaderException a;
        return a.name;
    }

    public char getCharacter() {
        ReaderException a;
        return a.character;
    }

    public int getPosition() {
        ReaderException a;
        return a.position;
    }
}

