/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class1528;

public class Class1566 {
    private int intValue;
    private boolean flag;
    private int intValue2;
    private Class1528 class1528;
    private int intValue3;
    private final int intValue4;

    public void method1398(boolean a) {
        Class1566 a2;
        if (a2.class1528.method1328(10.0)) {
            Class1566 class1566;
            if (a) {
                Class1566 class15662 = a2;
                if (class15662.intValue2 < class15662.intValue4) {
                    if (!a2.flag) {
                        a2.intValue = a2.intValue2;
                    }
                    ++a2.intValue2;
                }
                class1566 = a2;
                a2.flag = true;
            } else {
                if (a2.intValue2 > 0) {
                    if (a2.flag) {
                        a2.intValue3 = a2.intValue2;
                    }
                    --a2.intValue2;
                }
                class1566 = a2;
                a2.flag = false;
            }
            class1566.class1528.method1330();
        }
    }

    public void method1399() {
        Class1566 a;
        a.intValue2 = 0;
        a.flag = false;
        a.class1528.method1330();
        a.intValue3 = a.intValue4;
        a.intValue = 0;
    }

    public static String method1400(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 2 ^ 5;
        int n5 = 2 << 3;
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

    public double method1401() {
        Class1566 a;
        if (a.flag) {
            Class1566 class1566 = a;
            Class1566 class15662 = a;
            return Math.sin((double)(class1566.intValue2 - class1566.intValue) / (double)(class15662.intValue4 - class15662.intValue) * Math.PI / 2.0);
        }
        return 1.0 - Math.cos((double)a.intValue2 / (double)a.intValue3 * Math.PI / 2.0);
    }

    /*
     * WARNING - void declaration
     */
    public Class1566(int n) {
        void a;
        Class1566 a2;
        Class1566 class1566 = a2;
        Class1566 class15662 = a2;
        class15662.class1528 = new Class1528();
        class1566.intValue3 = a2.intValue4 = a;
        class1566.intValue = 0;
    }
}

