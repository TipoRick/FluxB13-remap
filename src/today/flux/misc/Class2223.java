/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Comparator;

public class Class2223
implements Comparator {
    public static String method2744(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 3 << 3 ^ 3;
        int n5 = 5 << 4 ^ (2 ^ 5) << 1;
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

    public Class2223() {
        Class2223 a;
    }

    public int method2745(Object a, Object a2) {
        return 0;
    }
}

