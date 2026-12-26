/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class1406 {
    public static final char[] array;

    public Class1406() {
        Class1406 a;
    }

    static {
        char[] cArray = new char[15];
        cArray[0] = 47;
        cArray[1] = 10;
        cArray[2] = 13;
        cArray[3] = 9;
        cArray[4] = '\u0000';
        cArray[5] = 12;
        cArray[6] = 96;
        cArray[7] = 63;
        cArray[8] = 42;
        cArray[9] = 92;
        cArray[10] = 60;
        cArray[11] = 62;
        cArray[12] = 124;
        cArray[13] = 34;
        cArray[14] = 58;
        array = cArray;
    }

    public static boolean method910(char a) {
        if (a != '\u00a7') {
            if (a >= ' ') {
                if (a != '\u007f') {
                    return true;
                }
            }
        }
        return false;
    }

    public static String method911(String a) {
        int n;
        StringBuilder a2 = new StringBuilder();
        char[] cArray = a.toCharArray();
        int n2 = cArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            char a3 = cArray[n];
            if (Class1406.method910(a3)) {
                a2.append(a3);
            }
            n3 = ++n;
        }
        return a2.toString();
    }
}

