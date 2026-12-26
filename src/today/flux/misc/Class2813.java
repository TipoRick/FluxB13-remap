/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class1601;
import today.flux.misc.Class545;

public class Class2813
extends Thread {
    private String text;
    private Class545 class545;

    public static String method1984(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ 1;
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

    public String getText() {
        Class2813 a;
        return a.text;
    }

    public Class545 getClass545() {
        Class2813 a;
        return a.class545;
    }

    /*
     * WARNING - void declaration
     */
    public Class2813(String string, Class545 class545) {
        void a;
        Class2813 a2;
        Class2813 class2813 = a2;
        Class2813 class28132 = a2;
        class28132.text = null;
        class28132.class545 = null;
        class2813.text = a;
        class2813.class545 = class545;
    }

    public void method1987() {
        Class2813 a;
        try {
            Class2813 class2813 = a;
            byte[] a2 = Class1601.method1513(class2813.text);
            class2813.class545.method2180(a.text, a2, null);
            return;
        }
        catch (Exception a3) {
            Class2813 class2813 = a;
            class2813.class545.method2180(class2813.text, null, a3);
            return;
        }
    }
}

