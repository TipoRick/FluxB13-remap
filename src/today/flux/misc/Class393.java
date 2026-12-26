/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class393 {
    private int intValue;
    private int intValue2;

    public String method213() {
        Class393 a;
        return new StringBuilder().insert(0, "min: ").append(a.intValue).append(", max: ").append(a.intValue2).toString();
    }

    public static String method214(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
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

    public boolean method215(int a) {
        Class393 a2;
        if (a < a2.intValue) {
            return false;
        }
        if (a <= a2.intValue2) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Class393(int n, int n2) {
        void a;
        void a2;
        Class393 a3;
        Class393 class393 = a3;
        class393.intValue = Math.min((int)a2, (int)a);
        class393.intValue2 = Math.max(n, (int)a);
    }
}

