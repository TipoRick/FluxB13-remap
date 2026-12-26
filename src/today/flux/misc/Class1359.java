/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Map;
import today.flux.misc.Class1166;
import today.flux.misc.Class1601;

public class Class1359
extends Thread {
    private Map map;
    private byte[] array;
    private String text;
    private Class1166 class1166;

    public byte[] getArray() {
        Class1359 a;
        return a.array;
    }

    public static String method2382(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 1;
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 3);
        int n5 = 2 << 3 ^ 4;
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

    public String getText() {
        Class1359 a;
        return a.text;
    }

    public void method2384() {
        Class1359 a;
        try {
            Class1359 class1359 = a;
            Class1601.method1514(class1359.text, class1359.map, a.array);
            Class1359 class13592 = a;
            class1359.class1166.method451(class13592.text, class13592.array, null);
            return;
        }
        catch (Exception a2) {
            Class1359 class1359 = a;
            class1359.class1166.method451(class1359.text, a.array, a2);
            return;
        }
    }

    public Class1166 getClass1166() {
        Class1359 a;
        return a.class1166;
    }

    /*
     * WARNING - void declaration
     */
    public Class1359(String string, Map map, byte[] byArray, Class1166 class1166) {
        void a;
        void a2;
        void a3;
        Class1359 a4;
        Class1359 class1359 = a4;
        Class1359 class13592 = a4;
        class13592.text = a3;
        class13592.map = a2;
        class1359.array = a;
        class1359.class1166 = class1166;
    }
}

