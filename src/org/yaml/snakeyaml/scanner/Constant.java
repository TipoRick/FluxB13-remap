/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

import java.util.Arrays;

public final class Constant {
    public static final Constant constant;
    public static final Constant constant2;
    public static final Constant constant3;
    public static final Constant constant4;
    public static final Constant constant5;
    private static final String text;
    public static final Constant constant6;
    private static final String text2;
    private String text3;
    private static final String text4;
    private static final String text5;
    public static final Constant constant7;
    private static final String text6;
    public boolean[] array = new boolean[128];
    private static final String text7;
    public static final Constant constant8;
    public boolean flag = false;
    private static final String text8;
    private static final String text9;

    public boolean method912(char a) {
        Constant a2;
        if (!a2.method913(a)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private Constant(String string) {
        void a;
        int a2;
        Constant a3;
        Arrays.fill(a3.array, false);
        StringBuilder a4 = new StringBuilder();
        int n = a2 = 0;
        while (n < a.length()) {
            char a5 = a.charAt(a2);
            if (a5 < '\u0080') {
                a3.array[a5] = true;
            } else {
                a4.append(a5);
            }
            n = ++a2;
        }
        if (a4.length() > 0) {
            Constant constant = a3;
            constant.flag = true;
            constant.text3 = a4.toString();
        }
    }

    public boolean method913(char a) {
        Constant a2;
        if (a < '\u0080') {
            return a2.array[a];
        }
        if (a2.flag) {
            if (a2.text3.indexOf(a, 0) != -1) {
                return true;
            }
        }
        return false;
    }

    public boolean method914(char a, String a2) {
        Constant a3;
        if (!a3.method915(a, a2)) {
            return true;
        }
        return false;
    }

    static {
        text9 = "abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_";
        text7 = "\n\u0085\u2028\u2029";
        text = "\r\n\u0085\u2028\u2029";
        text2 = "\u0000\r\n\u0085\u2028\u2029";
        text6 = " \u0000\r\n\u0085\u2028\u2029";
        text8 = "\t \u0000\r\n\u0085\u2028\u2029";
        text4 = "\u0000 \t";
        text5 = "abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%";
        constant3 = new Constant("\n\u0085\u2028\u2029");
        constant = new Constant("\r\n\u0085\u2028\u2029");
        constant6 = new Constant("\u0000\r\n\u0085\u2028\u2029");
        constant4 = new Constant(" \u0000\r\n\u0085\u2028\u2029");
        constant7 = new Constant("\t \u0000\r\n\u0085\u2028\u2029");
        constant5 = new Constant("\u0000 \t");
        constant2 = new Constant("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%");
        constant8 = new Constant("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_");
    }

    public boolean method915(char a, String a2) {
        block3: {
            block2: {
                Constant a3;
                if (a3.method913(a)) break block2;
                if (a2.indexOf(a, 0) == -1) break block3;
            }
            return true;
        }
        return false;
    }
}

