/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class1566;

public class Class734 {
    private int intValue;
    private final String text;
    private Class1566 class1566;
    private int intValue2;

    /*
     * WARNING - void declaration
     */
    public Class734(String string, int n) {
        void a;
        void a2;
        Class734 a3;
        Class734 class734 = a3;
        a3.class1566 = new Class1566(10);
        a3.intValue2 = n == 0 ? 40 : 80;
        Class734 class7342 = a3;
        class7342.text = a2;
        class7342.intValue = a;
    }

    public Class1566 getClass1566() {
        Class734 a;
        return a.class1566;
    }

    public int getIntValue() {
        Class734 a;
        return a.intValue;
    }

    public String getText() {
        Class734 a;
        return a.text;
    }

    public void method317() {
        Class734 a;
        --a.intValue2;
    }

    public static String method318(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 3 ^ (3 ^ 5);
        int n5 = 5 << 4 ^ 3 << 1;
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

    public int getIntValue2() {
        Class734 a;
        return a.intValue2;
    }
}

