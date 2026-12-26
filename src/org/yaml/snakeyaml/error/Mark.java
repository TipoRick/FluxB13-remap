/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.error;

import org.yaml.snakeyaml.scanner.Constant;

public final class Mark {
    private String name;
    private int index;
    private int line;
    private int column;
    private int pointer;
    private String buffer;

    public String get_snippet() {
        Mark a;
        return a.name;
    }

    private boolean isLineBreak(char a) {
        return Constant.constant6.method913(a);
    }

    public String toString() {
        Mark a;
        String a2 = a.getName();
        StringBuilder a3 = new StringBuilder(" in ");
        a3.append(a.name);
        a3.append(", line ");
        a3.append(a.pointer + 1);
        a3.append(", column ");
        a3.append(a.index + 1);
        if (a2 != null) {
            a3.append(":\n");
            a3.append(a2);
        }
        return a3.toString();
    }

    public int getLine() {
        Mark a;
        return a.column;
    }

    public String getName() {
        Mark a;
        return a.get_snippet(4, 75);
    }

    public static String method474(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 5 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public int getColumn() {
        Mark a;
        return a.index;
    }

    /*
     * WARNING - void declaration
     */
    public Mark(String string, int n, int n2, int n3, String string2, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Mark a6;
        Mark mark = a6;
        Mark mark2 = a6;
        Mark mark3 = a6;
        mark3.name = a5;
        mark3.column = a4;
        mark2.pointer = a3;
        mark2.index = a2;
        mark.buffer = a;
        mark.line = n4;
    }

    public int getIndex() {
        Mark a;
        return a.pointer;
    }

    public String get_snippet(int a, int a2) {
        int a3;
        Mark mark;
        int a4;
        String a5;
        String a6;
        int a7;
        Mark a8;
        block5: {
            if (a8.buffer == null) {
                return null;
            }
            float a9 = a2 / 2 - 1;
            a7 = a8.line;
            a6 = "";
            while (a7 > 0) {
                Mark mark2 = a8;
                if (mark2.isLineBreak(mark2.buffer.charAt(a7 - 1))) break;
                if (!((float)(a8.line - --a7) > a9)) continue;
                a7 += 5;
                a6 = " ... ";
                break;
            }
            a5 = "";
            a4 = a8.line;
            while (a4 < a8.buffer.length()) {
                Mark mark3 = a8;
                if (mark3.isLineBreak(mark3.buffer.charAt(a4))) break;
                if (!((float)(++a4 - a8.line) > a9)) continue;
                a4 -= 5;
                a5 = " ... ";
                mark = a8;
                break block5;
            }
            mark = a8;
        }
        String a10 = mark.buffer.substring(a7, a4);
        StringBuilder a11 = new StringBuilder();
        int n = a3 = 0;
        while (n < a) {
            a11.append(" ");
            n = ++a3;
        }
        a11.append(a6);
        a11.append(a10);
        a11.append(a5);
        a11.append("\n");
        a3 = 0;
        int n2 = a3;
        while (n2 < a + a8.line - a7 + a6.length()) {
            a11.append(" ");
            n2 = ++a3;
        }
        StringBuilder stringBuilder = a11;
        stringBuilder.append("^");
        return stringBuilder.toString();
    }
}

