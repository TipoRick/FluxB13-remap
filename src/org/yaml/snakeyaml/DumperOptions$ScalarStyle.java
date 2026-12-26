/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import org.yaml.snakeyaml.error.YAMLException;

public final class DumperOptions$ScalarStyle
extends Enum {
    private Character styleChar;
    public static final /* enum */ DumperOptions$ScalarStyle DOUBLE_QUOTED = new DumperOptions$ScalarStyle("DOUBLE_QUOTED", 0, Character.valueOf('\"'));
    public static final /* enum */ DumperOptions$ScalarStyle SINGLE_QUOTED;
    public static final /* enum */ DumperOptions$ScalarStyle LITERAL;
    public static final /* enum */ DumperOptions$ScalarStyle FOLDED;
    public static final /* enum */ DumperOptions$ScalarStyle PLAIN;
    private static final DumperOptions$ScalarStyle[] $VALUES;

    public static DumperOptions$ScalarStyle[] values() {
        return (DumperOptions$ScalarStyle[])$VALUES.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static DumperOptions$ScalarStyle createStyle(Character a) {
        if (a == null) {
            return FOLDED;
        }
        switch (a.charValue()) {
            case '\"': {
                return DOUBLE_QUOTED;
            }
            case '\'': {
                return PLAIN;
            }
            case '|': {
                return LITERAL;
            }
            case '>': {
                return SINGLE_QUOTED;
            }
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unknown scalar style character: ").append(a).toString());
    }

    public String toString() {
        DumperOptions$ScalarStyle a;
        return new StringBuilder().insert(0, "Scalar style: '").append(a.styleChar).append("'").toString();
    }

    public Character getChar() {
        DumperOptions$ScalarStyle a;
        return a.styleChar;
    }

    public static DumperOptions$ScalarStyle valueOf(String a) {
        return Enum.valueOf(DumperOptions$ScalarStyle.class, a);
    }

    static {
        PLAIN = new DumperOptions$ScalarStyle("SINGLE_QUOTED", 1, Character.valueOf('\''));
        LITERAL = new DumperOptions$ScalarStyle("LITERAL", 2, Character.valueOf('|'));
        SINGLE_QUOTED = new DumperOptions$ScalarStyle("FOLDED", 3, Character.valueOf('>'));
        FOLDED = new DumperOptions$ScalarStyle("PLAIN", 4, null);
        DumperOptions$ScalarStyle[] dumperOptions$ScalarStyleArray = new DumperOptions$ScalarStyle[5];
        dumperOptions$ScalarStyleArray[0] = DOUBLE_QUOTED;
        dumperOptions$ScalarStyleArray[1] = PLAIN;
        dumperOptions$ScalarStyleArray[2] = LITERAL;
        dumperOptions$ScalarStyleArray[3] = SINGLE_QUOTED;
        dumperOptions$ScalarStyleArray[4] = FOLDED;
        $VALUES = dumperOptions$ScalarStyleArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DumperOptions$ScalarStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        DumperOptions$ScalarStyle a;
        a.styleChar = var3_2;
    }
}

