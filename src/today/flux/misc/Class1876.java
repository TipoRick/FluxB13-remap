/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.gui.Class1235;
import today.flux.misc.Class2456;
import today.flux.misc.Class840;
import today.flux.misc.Class929;
import today.flux.utility.HttpUtil;

public class Class1876 {
    public Class1876() {
        Class1876 a;
    }

    public static String method2435(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 3 << 3 ^ 5;
        int n4 = n2;
        int n5 = 2;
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

    public static boolean method2436() {
        if (Class1235.map.get((Object)Class1235.class840) != null) {
            return true;
        }
        return false;
    }

    public static String[] method2437() {
        String[] a = (String[])Class1235.map.get((Object)Class1235.class840);
        if (Class1235.class840 == Class840.class8402) {
            return Class2456.method1953(a);
        }
        if (Class1235.class840 == Class840.class840) {
            return HttpUtil.method3241(a);
        }
        if (Class1235.class840 == Class840.class8403) {
            return Class929.method2286(a);
        }
        return null;
    }
}

