/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class2670 {
    public Class2670() {
        Class2670 a;
    }

    public static void method3026(String[] a) {
    }

    private static String method3027() {
        String a = System.getProperty("os.name").toLowerCase();
        if (a.contains("win")) {
            return "WIN";
        }
        if (a.contains("mac")) {
            return "MAC";
        }
        if (a.contains("solaris")) {
            return "SOLARIS";
        }
        if (a.contains("sunos")) {
            return "SOLARIS";
        }
        if (a.contains("linux")) {
            return "LINUX";
        }
        if (a.contains("unix")) {
            return "LINUX";
        }
        return "UNK";
    }

    public static String method3028(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 3 << 3;
        int n4 = n2;
        int n5 = 4 << 4 ^ (2 << 2 ^ 1);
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
}

