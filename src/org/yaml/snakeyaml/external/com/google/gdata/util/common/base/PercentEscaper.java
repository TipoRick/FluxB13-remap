/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper;

public class PercentEscaper
extends UnicodeEscaper {
    public static final String text = "-_.*";
    private static final char[] array;
    private static final char[] array2;
    public static final String text2;
    public static final String text3;
    private final boolean[] array3;
    private final boolean flag;

    private static boolean[] method409(String a) {
        int a2;
        int a3;
        char[] a4;
        int a5 = 122;
        Object[] a6 = a4 = a.toCharArray();
        int a7 = a6.length;
        int n = a3 = 0;
        while (n < a7) {
            a2 = a6[a3];
            a5 = Math.max(a2, a5);
            n = ++a3;
        }
        a6 = new boolean[a5 + 1];
        int n2 = a7 = 48;
        while (true) {
            if (n2 > 57) break;
            a6[a7++] = '\u0001';
            n2 = a7;
        }
        int n3 = a7 = 65;
        while (true) {
            if (n3 > 90) break;
            a6[a7++] = '\u0001';
            n3 = a7;
        }
        int n4 = a7 = 97;
        while (true) {
            if (n4 > 122) break;
            a6[a7++] = '\u0001';
            n4 = a7;
        }
        char[] a22 = a4;
        a3 = a4.length;
        int n5 = a2 = 0;
        while (n5 < a3) {
            char c = a22[a2];
            a6[c] = '\u0001';
            n5 = ++a2;
        }
        return a6;
    }

    static {
        text3 = "-_.!~*'()@:$&,;=";
        text2 = "-_.!~*'()@:$,;/?:";
        char[] cArray = new char[1];
        cArray[0] = 43;
        array2 = cArray;
        array = "0123456789ABCDEF".toCharArray();
    }

    /*
     * WARNING - void declaration
     */
    public PercentEscaper(String string, boolean bl) {
        void a;
        void a2;
        PercentEscaper a3;
        if (string.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        if (a2 != false && a.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        if (a.contains("%")) {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
        a3.flag = a2;
        a3.array3 = PercentEscaper.method409((String)a);
    }

    public String method410(String a) {
        int a2;
        int a3 = a.length();
        int n = a2 = 0;
        while (n < a3) {
            PercentEscaper a4;
            char a5 = a.charAt(a2);
            if (a5 >= a4.array3.length || !a4.array3[a5]) {
                return a4.escapeSlow(a, a2);
            }
            n = ++a2;
        }
        return a;
    }

    public char[] method411(int a) {
        PercentEscaper a2;
        if (a < a2.array3.length && a2.array3[a]) {
            return null;
        }
        if (a == 32 && a2.flag) {
            return array2;
        }
        if (a <= 127) {
            char[] a3;
            char[] cArray = a3 = new char[3];
            a3[0] = 37;
            cArray[2] = array[a & 0xF];
            a3[1] = array[a >>> 4];
            return cArray;
        }
        if (a <= 2047) {
            char[] cArray = new char[6];
            char[] a4 = cArray;
            a4[0] = 37;
            a4[3] = 37;
            a4[5] = array[a & 0xF];
            a >>>= 4;
            cArray[4] = array[8 | a & 3];
            a4[2] = array[(a >>>= 2) & 0xF];
            cArray[1] = array[0xC | (a >>>= 4)];
            return cArray;
        }
        if (a <= 65535) {
            char[] cArray = new char[9];
            char[] a5 = cArray;
            a5[0] = 37;
            a5[1] = 69;
            a5[3] = 37;
            a5[6] = 37;
            a5[8] = array[a & 0xF];
            a >>>= 4;
            cArray[7] = array[8 | a & 3];
            a5[5] = array[(a >>>= 2) & 0xF];
            a >>>= 4;
            cArray[4] = array[8 | a & 3];
            cArray[2] = array[a >>>= 2];
            return cArray;
        }
        if (a <= 0x10FFFF) {
            char[] cArray = new char[12];
            char[] a6 = cArray;
            a6[0] = 37;
            a6[1] = 70;
            a6[3] = 37;
            a6[6] = 37;
            a6[9] = 37;
            a6[11] = array[a & 0xF];
            a >>>= 4;
            cArray[10] = array[8 | a & 3];
            a6[8] = array[(a >>>= 2) & 0xF];
            a >>>= 4;
            cArray[7] = array[8 | a & 3];
            cArray[5] = array[(a >>>= 2) & 0xF];
            a >>>= 4;
            cArray[4] = array[8 | a & 3];
            cArray[2] = array[(a >>>= 2) & 7];
            return cArray;
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, "Invalid unicode character value ").append(a).toString());
    }

    public int method412(CharSequence a, int a2, int a3) {
        PercentEscaper a4;
        char a5;
        int n = a2;
        while (n < a3 && (a5 = a.charAt(a2)) < a4.array3.length) {
            if (!a4.array3[a5]) {
                return a2;
            }
            n = ++a2;
        }
        return a2;
    }
}

