/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

import java.io.IOException;
import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper;

public class UnicodeEscaper$1
implements Appendable {
    public final Appendable val$out;
    public char[] decodedChars;
    public int pendingHighSurrogate;
    public final UnicodeEscaper this$0;

    /*
     * WARNING - void declaration
     */
    public Appendable append(CharSequence a, int a2, int a3) throws IOException {
        UnicodeEscaper$1 a4;
        int a5 = a2;
        if (a5 < a3) {
            char[] a6;
            int a7;
            int a8 = a5;
            if (a4.pendingHighSurrogate != -1) {
                UnicodeEscaper$1 unicodeEscaper$1;
                a7 = a.charAt(a5);
                ++a5;
                if (!Character.isLowSurrogate((char)a7)) {
                    throw new IllegalArgumentException(new StringBuilder().insert(0, "Expected low surrogate character but got ").append((char)a7).toString());
                }
                UnicodeEscaper$1 unicodeEscaper$12 = a4;
                a6 = unicodeEscaper$12.this$0.escape(Character.toCodePoint((char)unicodeEscaper$12.pendingHighSurrogate, (char)a7));
                if (a6 != null) {
                    ++a8;
                    a4.outputChars(a6, a6.length);
                    unicodeEscaper$1 = a4;
                } else {
                    UnicodeEscaper$1 unicodeEscaper$13 = a4;
                    unicodeEscaper$1 = unicodeEscaper$13;
                    unicodeEscaper$13.val$out.append((char)unicodeEscaper$13.pendingHighSurrogate);
                }
                unicodeEscaper$1.pendingHighSurrogate = -1;
            }
            UnicodeEscaper$1 unicodeEscaper$1 = a4;
            while (true) {
                int n;
                if ((a5 = unicodeEscaper$1.this$0.nextEscapeIndex(a, a5, a3)) > a8) {
                    a4.val$out.append(a, a8, a5);
                }
                if (a5 == a3) {
                    return a4;
                }
                a7 = UnicodeEscaper.codePointAt(a, a5, a3);
                if (a7 < 0) {
                    a4.pendingHighSurrogate = -a7;
                    return a4;
                }
                a6 = a4.this$0.escape(a7);
                if (a6 != null) {
                    a4.outputChars(a6, a6.length);
                    n = a5;
                } else {
                    void a9;
                    int n2 = Character.toChars(a7, a4.decodedChars, 0);
                    n = a5;
                    UnicodeEscaper$1 unicodeEscaper$14 = a4;
                    unicodeEscaper$14.outputChars(unicodeEscaper$14.decodedChars, (int)a9);
                }
                a8 = a5 = n + (Character.isSupplementaryCodePoint(a7) ? 2 : 1);
                unicodeEscaper$1 = a4;
            }
        }
        return a4;
    }

    public Appendable append(CharSequence a) throws IOException {
        UnicodeEscaper$1 a2;
        CharSequence charSequence = a;
        return a2.append(charSequence, 0, charSequence.length());
    }

    private void outputChars(char[] a, int a2) throws IOException {
        int a3;
        int n = a3 = 0;
        while (n < a2) {
            UnicodeEscaper$1 a4;
            a4.val$out.append(a[a3++]);
            n = a3;
        }
    }

    public Appendable append(char a) throws IOException {
        UnicodeEscaper$1 a2;
        if (a2.pendingHighSurrogate != -1) {
            UnicodeEscaper$1 unicodeEscaper$1;
            if (!Character.isLowSurrogate(a)) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Expected low surrogate character but got '").append(a).append("' with value ").append((int)a).toString());
            }
            UnicodeEscaper$1 unicodeEscaper$12 = a2;
            char[] a3 = unicodeEscaper$12.this$0.escape(Character.toCodePoint((char)unicodeEscaper$12.pendingHighSurrogate, a));
            if (a3 != null) {
                a2.outputChars(a3, a3.length);
                unicodeEscaper$1 = a2;
            } else {
                UnicodeEscaper$1 unicodeEscaper$13 = a2;
                unicodeEscaper$1 = unicodeEscaper$13;
                unicodeEscaper$13.val$out.append((char)unicodeEscaper$13.pendingHighSurrogate);
                a2.val$out.append(a);
            }
            unicodeEscaper$1.pendingHighSurrogate = -1;
            return a2;
        }
        if (Character.isHighSurrogate(a)) {
            a2.pendingHighSurrogate = a;
            return a2;
        }
        if (Character.isLowSurrogate(a)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Unexpected low surrogate character '").append(a).append("' with value ").append((int)a).toString());
        }
        char[] a4 = a2.this$0.escape(a);
        UnicodeEscaper$1 unicodeEscaper$1 = a2;
        if (a4 != null) {
            unicodeEscaper$1.outputChars(a4, a4.length);
            return a2;
        }
        unicodeEscaper$1.val$out.append(a);
        return a2;
    }

    public UnicodeEscaper$1(UnicodeEscaper unicodeEscaper, Appendable appendable) {
        UnicodeEscaper$1 a;
        UnicodeEscaper$1 unicodeEscaper$1 = a;
        a.this$0 = unicodeEscaper;
        a.val$out = appendable;
        unicodeEscaper$1.pendingHighSurrogate = -1;
        unicodeEscaper$1.decodedChars = new char[2];
    }
}

