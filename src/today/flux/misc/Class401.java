/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class401 {
    private int[] array;
    private int intValue;
    private int[][][] array2;
    private int intValue2;
    private int intValue3;
    private int intValue4;
    private int intValue5;
    private int intValue6;
    private int intValue7;

    public void method217() {
        Class401 a;
        int a2;
        int n = a2 = 0;
        while (n < a.intValue4) {
            int a3;
            int[][] a4 = a.array2[a2];
            int n2 = a3 = 0;
            while (n2 < a.intValue) {
                int a5;
                int[] a6 = a4[a3];
                int n3 = a5 = 0;
                while (n3 < a.intValue6) {
                    a6[a5++] = -1;
                    n3 = a5;
                }
                n2 = ++a3;
            }
            n = ++a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class401(int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        Class401 a4;
        Class401 class401 = a4;
        Class401 class4012 = a4;
        Class401 class4013 = a4;
        a4.intValue4 = 18;
        class4013.intValue = 128;
        class4013.intValue6 = 18;
        class4012.intValue5 = 0;
        class4012.intValue3 = 0;
        class401.intValue7 = 0;
        class401.array2 = null;
        Class401 class4014 = a4;
        Class401 class4015 = a4;
        Class401 class4016 = a4;
        class4016.array = null;
        class4016.intValue2 = 0;
        class4015.intValue4 = a3;
        class4015.intValue = a2;
        class4014.intValue6 = a;
        class4014.array2 = new int[a3][a2][a];
        a4.method217();
    }

    /*
     * WARNING - void declaration
     */
    public int method218(int a, int a2, int a3) {
        try {
            Class401 a4;
            a4.array = a4.array2[a - a4.intValue5][a2 - a4.intValue3];
            a4.intValue2 = a3 - a4.intValue7;
            return a4.array[a4.intValue2];
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            void a5;
            a5.printStackTrace();
            return -1;
        }
    }

    public void method219(int a) {
        try {
            Class401 a2;
            Class401 class401 = a2;
            class401.array[class401.intValue2] = a;
            return;
        }
        catch (Exception a3) {
            a3.printStackTrace();
            return;
        }
    }

    public static String method220(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 5 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 1;
        int n5 = 5 << 3 ^ (3 ^ 5);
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
    public void method221(int n, int n2, int n3) {
        Class401 a;
        void a2;
        void a3;
        a.intValue5 = a3;
        a.intValue3 = a2;
        a.intValue7 = n3;
        a.method217();
    }
}

