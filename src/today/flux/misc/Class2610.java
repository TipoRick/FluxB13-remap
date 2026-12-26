/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class2610 {
    public static final byte byteValue = 4;
    public static final byte byteValue2 = 1;
    public static final byte byteValue3 = 0;
    public static final byte byteValue4 = 3;
    public static final byte byteValue5 = 2;

    public Class2610() {
        Class2610 a;
    }

    public static String method2992(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 4;
        int n4 = n2;
        int n5 = 4 << 3 ^ (2 ^ 5);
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

