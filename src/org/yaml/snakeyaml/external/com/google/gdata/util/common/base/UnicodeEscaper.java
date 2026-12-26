/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper;
import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1;
import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$2;

public abstract class UnicodeEscaper
implements Escaper {
    private static final ThreadLocal DEST_TL;
    private static final int DEST_PAD = 32;
    public static final boolean $assertionsDisabled;

    public int nextEscapeIndex(CharSequence a, int a2, int a3) {
        int a4;
        int a5;
        int n = a5 = a2;
        while (n < a3 && (a4 = UnicodeEscaper.codePointAt(a, a5, a3)) >= 0) {
            UnicodeEscaper a6;
            if (a6.escape(a4) != null) {
                return a5;
            }
            n = a5 + (Character.isSupplementaryCodePoint(a4) ? 2 : 1);
        }
        return a5;
    }

    public final String escapeSlow(String a, int a2) {
        int a3;
        int a4 = a.length();
        char[] a5 = (char[])DEST_TL.get();
        int a6 = 0;
        int a7 = 0;
        int n = a2;
        while (n < a4) {
            UnicodeEscaper a8;
            a3 = UnicodeEscaper.codePointAt(a, a2, a4);
            if (a3 < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] a9 = a8.escape(a3);
            if (a9 != null) {
                int a10 = a2 - a7;
                int a11 = a6 + a10 + a9.length;
                if (a5.length < a11) {
                    int a12 = a11 + (a4 - a2) + 32;
                    a5 = UnicodeEscaper.growBuffer(a5, a6, a12);
                }
                if (a10 > 0) {
                    a.getChars(a7, a2, a5, a6);
                    a6 += a10;
                }
                if (a9.length > 0) {
                    System.arraycopy(a9, 0, a5, a6, a9.length);
                    a6 += a9.length;
                }
            }
            a7 = a2 + (Character.isSupplementaryCodePoint(a3) ? 2 : 1);
            n = a8.nextEscapeIndex(a, a7, a4);
        }
        a3 = a4 - a7;
        if (a3 > 0) {
            int a13 = a6 + a3;
            if (a5.length < a13) {
                a5 = UnicodeEscaper.growBuffer(a5, a6, a13);
            }
            a.getChars(a7, a4, a5, a6);
            a6 = a13;
        }
        return new String(a5, 0, a6);
    }

    /*
     * WARNING - void declaration
     */
    public String escape(String string) {
        UnicodeEscaper a;
        void a2;
        int a3 = a2.length();
        int a4 = this.nextEscapeIndex((CharSequence)a2, 0, a3);
        if (a4 == a3) {
            return a2;
        }
        return a.escapeSlow((String)a2, a4);
    }

    public UnicodeEscaper() {
        UnicodeEscaper a;
    }

    static {
        $assertionsDisabled = !UnicodeEscaper.class.desiredAssertionStatus();
        DEST_TL = new UnicodeEscaper$2();
    }

    public static final int codePointAt(CharSequence a, int a2, int a3) {
        if (a2 < a3) {
            char a4 = a.charAt(a2);
            ++a2;
            if (a4 < '\ud800' || a4 > '\udfff') {
                return a4;
            }
            if (a4 <= '\udbff') {
                if (a2 == a3) {
                    return -a4;
                }
                char a5 = a.charAt(a2);
                if (Character.isLowSurrogate(a5)) {
                    return Character.toCodePoint(a4, a5);
                }
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Expected low surrogate but got char '").append(a5).append("' with value ").append((int)a5).append(" at index ").append(a2).toString());
            }
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Unexpected low surrogate character '").append(a4).append("' with value ").append((int)a4).append(" at index ").append(a2 - 1).toString());
        }
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    public abstract char[] escape(int var1);

    public Appendable escape(Appendable a) {
        UnicodeEscaper a2;
        if (!$assertionsDisabled && a == null) {
            throw new AssertionError();
        }
        return new UnicodeEscaper$1(a2, a);
    }

    private static final char[] growBuffer(char[] a, int a2, int a3) {
        char[] a4 = new char[a3];
        if (a2 > 0) {
            System.arraycopy(a, 0, a4, 0, a2);
        }
        return a4;
    }
}

