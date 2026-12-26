/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class393;
import today.flux.utility.SystemInfo;

public class Class1496 {
    private Class393[] array = new Class393[0];

    public boolean method1283(int a) {
        Class1496 a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.array.length) {
            if (a2.array[a3].method215(a)) {
                return true;
            }
            n = ++a3;
        }
        return false;
    }

    public void method1284(Class393 a) {
        Class1496 a2;
        a2.array = (Class393[])SystemInfo.method2592(a2.array, a);
    }

    public static String method1285(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 2;
        int cfr_ignored_0 = 4 << 4;
        int n4 = n2;
        int n5 = 5 << 4 ^ 3;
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

    public Class1496() {
        Class1496 a;
    }

    public String method1286() {
        Class1496 a;
        StringBuffer a2 = new StringBuffer();
        a2.append("[");
        int a3 = 0;
        int n = a3;
        while (n < a.array.length) {
            Class393 a4 = a.array[a3];
            if (a3 > 0) {
                a2.append(", ");
            }
            a2.append(a4.method213());
            n = ++a3;
        }
        StringBuffer stringBuffer = a2;
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

