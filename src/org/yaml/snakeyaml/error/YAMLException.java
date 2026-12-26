/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.error;

public class YAMLException
extends RuntimeException {
    private static final long serialVersionUID = -4738336175050337570L;

    public YAMLException(String a) {
        super(a);
        YAMLException a2;
    }

    public YAMLException(Throwable a) {
        super(a);
        YAMLException a2;
    }

    public static String method416(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 1;
        int cfr_ignored_0 = 4 << 3;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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

    public YAMLException(String a, Throwable a2) {
        super(a, a2);
        YAMLException a3;
    }
}

