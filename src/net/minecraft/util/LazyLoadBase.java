/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public abstract class LazyLoadBase {
    private boolean isLoaded = false;
    private Object value;

    public abstract Object getValue();

    public LazyLoadBase() {
        LazyLoadBase a;
    }

    public Object load() {
        LazyLoadBase a;
        if (!a.isLoaded) {
            a.isLoaded = true;
            a.value = a.getValue();
        }
        return a.value;
    }

    public static String method1927(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = 5 << 4 ^ 5 << 1;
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
}

