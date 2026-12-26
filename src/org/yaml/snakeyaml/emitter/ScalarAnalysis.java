/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

public final class ScalarAnalysis {
    public boolean empty;
    public boolean multiline;
    public boolean allowFlowPlain;
    public String scalar;
    public boolean allowBlockPlain;
    public boolean allowSingleQuoted;
    public boolean allowBlock;

    /*
     * WARNING - void declaration
     */
    public ScalarAnalysis(String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        ScalarAnalysis a7;
        ScalarAnalysis scalarAnalysis = a7;
        ScalarAnalysis scalarAnalysis2 = a7;
        ScalarAnalysis scalarAnalysis3 = a7;
        a7.scalar = a6;
        scalarAnalysis3.allowFlowPlain = a5;
        scalarAnalysis3.allowSingleQuoted = a4;
        scalarAnalysis2.allowBlock = a3;
        scalarAnalysis2.empty = a2;
        scalarAnalysis.multiline = a;
        scalarAnalysis.allowBlockPlain = bl6;
    }

    public static String method1671(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 4;
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 3);
        int n5 = (2 ^ 5) << 4 ^ 5 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

