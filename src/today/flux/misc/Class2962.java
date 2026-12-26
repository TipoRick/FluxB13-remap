/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class2962 {
    private int intValue;
    private int[] array;
    private int intValue2;

    public void method2035() {
        Class2962 a;
        Class2962 class2962 = a;
        class2962.intValue2 = 0;
        class2962.intValue = 0;
    }

    public int getIntValue() {
        Class2962 a;
        return a.intValue;
    }

    public int method2037(int a) {
        Class2962 a2;
        return a2.array[a];
    }

    public void method2038(int[] a) {
        Class2962 a2;
        int a3;
        int a4 = a.length;
        int n = a3 = 0;
        while (n < a4) {
            Class2962 class2962 = a2;
            a2.array[class2962.intValue2] = a[a3];
            ++class2962.intValue2;
            n = ++a3;
        }
        Class2962 class2962 = a2;
        if (class2962.intValue < class2962.intValue2) {
            a2.intValue = a2.intValue2;
        }
    }

    public void method2039(int a, int a2) {
        Class2962 a3;
        Class2962 class2962 = a3;
        class2962.array[a] = a2;
        if (class2962.intValue < a) {
            a3.intValue = a;
        }
    }

    public int[] getArray() {
        Class2962 a;
        return a.array;
    }

    public static String method2041(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 1 << 1;
        int n4 = n2;
        int n5 = 4 << 4 ^ (3 ^ 5) << 1;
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

    public Class2962(int n) {
        Class2962 a;
        Class2962 class2962 = a;
        Class2962 class29622 = a;
        class29622.array = null;
        class29622.intValue2 = 0;
        class2962.intValue = 0;
        class2962.array = new int[n];
    }

    public void setIntValue2(int a) {
        a.intValue2 = a;
    }

    public int getIntValue2() {
        Class2962 a;
        return a.intValue2;
    }

    /*
     * WARNING - void declaration
     */
    public void method2044(int n) {
        void a;
        Class2962 a2;
        Class2962 class2962 = this;
        Class2962 class29622 = a2;
        class2962.array[class29622.intValue2] = a;
        ++class2962.intValue2;
        if (class29622.intValue < a2.intValue2) {
            a2.intValue = a2.intValue2;
        }
    }
}

