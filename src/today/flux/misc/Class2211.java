/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class2211 {
    private int intValue;
    private byte[][][] array;
    private int intValue2;
    private int intValue3;
    private int intValue4;
    private byte[] array2;
    private int intValue5;
    private int intValue6;
    private int intValue7;

    public void method2736() {
        Class2211 a;
        int a2;
        int n = a2 = 0;
        while (n < a.intValue2) {
            int a3;
            byte[][] a4 = a.array[a2];
            int n2 = a3 = 0;
            while (n2 < a.intValue6) {
                int a5;
                byte[] a6 = a4[a3];
                int n3 = a5 = 0;
                while (n3 < a.intValue7) {
                    a6[a5++] = -1;
                    n3 = a5;
                }
                n2 = ++a3;
            }
            n = ++a2;
        }
    }

    public static String method2737(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n5 = 4 << 3 ^ 5;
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
    public void method2738(int n, int n2, int n3) {
        Class2211 a;
        void a2;
        void a3;
        a.intValue = a3;
        a.intValue5 = a2;
        a.intValue3 = n3;
        a.method2736();
    }

    /*
     * WARNING - void declaration
     */
    public Class2211(int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        Class2211 a4;
        Class2211 class2211 = a4;
        Class2211 class22112 = a4;
        Class2211 class22113 = a4;
        a4.intValue2 = 18;
        class22113.intValue6 = 128;
        class22113.intValue7 = 18;
        class22112.intValue = 0;
        class22112.intValue5 = 0;
        class2211.intValue3 = 0;
        class2211.array = null;
        Class2211 class22114 = a4;
        Class2211 class22115 = a4;
        Class2211 class22116 = a4;
        class22116.array2 = null;
        class22116.intValue4 = 0;
        class22115.intValue2 = a3;
        class22115.intValue6 = a2;
        class22114.intValue7 = a;
        class22114.array = new byte[a3][a2][a];
        a4.method2736();
    }

    /*
     * WARNING - void declaration
     */
    public byte method2739(int a, int a2, int a3) {
        try {
            Class2211 a4;
            a4.array2 = a4.array[a - a4.intValue][a2 - a4.intValue5];
            a4.intValue4 = a3 - a4.intValue3;
            return a4.array2[a4.intValue4];
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            void a5;
            a5.printStackTrace();
            return -1;
        }
    }

    public void method2740(byte a) {
        try {
            Class2211 a2;
            Class2211 class2211 = a2;
            class2211.array2[class2211.intValue4] = a;
            return;
        }
        catch (Exception a3) {
            a3.printStackTrace();
            return;
        }
    }
}

