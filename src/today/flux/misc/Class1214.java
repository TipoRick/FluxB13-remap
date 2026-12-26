/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.utility.Wrapper;

public class Class1214 {
    public static boolean method516() {
        return Wrapper.mc.isCallingFromMinecraftThread();
    }

    public Class1214() {
        Class1214 a;
    }

    public static String method517(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 4 << 1;
        int n5 = 3 << 3 ^ 1;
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

    public static String method518() {
        if (Wrapper.mc.getCurrentServerData() == null) {
            return null;
        }
        return Wrapper.mc.getCurrentServerData().gameVersion.toLowerCase();
    }
}

