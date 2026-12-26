/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class1528 {
    private long longValue;

    public Class1528(long a) {
        Class1528 a2;
        a2.longValue = System.currentTimeMillis() - a;
    }

    public void method1327(long a) {
        a.longValue = System.currentTimeMillis() - a;
    }

    public boolean method1328(double a) {
        Class1528 a2;
        if ((double)(System.currentTimeMillis() - a2.longValue) >= a) {
            return true;
        }
        return false;
    }

    public Class1528() {
        Class1528 a;
        Class1528 class1528 = a;
        class1528.method1330();
    }

    public long method1329() {
        Class1528 a;
        return System.currentTimeMillis() - a.longValue;
    }

    public void method1330() {
        a.longValue = System.currentTimeMillis();
    }

    public static String method1331(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4;
        int cfr_ignored_0 = 3 << 3 ^ 1;
        int n5 = 5 << 3 ^ 2;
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
}

