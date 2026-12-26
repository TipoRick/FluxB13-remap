/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

public final class TagTuple {
    private final String handle;
    private final String suffix;

    public String getHandle() {
        TagTuple a;
        return a.handle;
    }

    public String getSuffix() {
        TagTuple a;
        return a.suffix;
    }

    public static String method1674(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = 3 << 3 ^ 2;
        int n5 = 5 << 4 ^ (2 ^ 5);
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

    /*
     * WARNING - void declaration
     */
    public TagTuple(String string, String string2) {
        void a;
        void a2;
        TagTuple a3;
        if (string2 == null) {
            throw new NullPointerException("Suffix must be provided.");
        }
        a3.handle = a2;
        a3.suffix = a;
    }
}

