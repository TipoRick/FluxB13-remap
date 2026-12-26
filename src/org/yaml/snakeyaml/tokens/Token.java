/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.tokens.Token$ID;

public abstract class Token {
    private final Mark startMark;
    private final Mark endMark;

    public String toString() {
        return "";
    }

    public abstract Token$ID getTokenId();

    public String getArguments() {
        Token a;
        return new StringBuilder().insert(0, "<").append(a.getClass().getName()).append("(").append(a.toString()).append(")>").toString();
    }

    public Mark getStartMark() {
        Token a;
        return a.endMark;
    }

    public int hashCode() {
        Token a;
        return a.getArguments().hashCode();
    }

    public static String method577(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 3 << 1;
        int cfr_ignored_0 = 4 << 3 ^ 4;
        int n4 = n2;
        int n5 = 1 << 3 ^ 4;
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

    public boolean equals(Object a) {
        if (a instanceof Token) {
            Token a2;
            return a2.getArguments().equals(a.toString());
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Token(Mark mark, Mark mark2) {
        void a;
        void a2;
        Token a3;
        if (mark == null || a2 == null) {
            throw new YAMLException("Token requires marks.");
        }
        a3.endMark = a;
        a3.startMark = a2;
    }

    public Mark getEndMark() {
        Token a;
        return a.startMark;
    }
}

