/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class889 {
    private static final Integer[] array = Class889.method2273(4096);
    private static final int intValue = 4096;

    public static Integer method2272(int a) {
        if (a >= 0) {
            if (a < 4096) {
                return array[a];
            }
        }
        return new Integer(a);
    }

    private static Integer[] method2273(int a) {
        int a2;
        Integer[] a3 = new Integer[a];
        int n = a2 = 0;
        while (n < a) {
            int n2 = a2;
            int n3 = a2++;
            a3[n3] = new Integer(n3);
            n = a2;
        }
        return a3;
    }

    public Class889() {
        Class889 a;
    }
}

