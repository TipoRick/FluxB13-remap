/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class1466 {
    public int intValue;
    public int intValue2;
    public int intValue3;

    public static String method1126(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 4;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 4 << 4 ^ (3 << 2 ^ 1);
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

    /*
     * WARNING - void declaration
     */
    public Class1466(int n, int n2) {
        void a;
        Class1466 a2;
        Class1466 class1466 = a2;
        Class1466 class14662 = a2;
        a2.intValue3 = 0;
        class14662.intValue = 0;
        class14662.intValue2 = 0;
        class1466.intValue3 = a;
        class1466.intValue = n2;
    }
}

