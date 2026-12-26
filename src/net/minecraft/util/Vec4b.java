/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class Vec4b {
    private byte field_176117_a;
    private byte field_176115_b;
    private byte field_176116_c;
    private byte field_176114_d;

    public static String method366(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 3 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5 << 4 ^ 4 << 1;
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

    public byte func_176110_a() {
        Vec4b a;
        return a.field_176116_c;
    }

    /*
     * WARNING - void declaration
     */
    public Vec4b(byte by, byte by2, byte by3, byte by4) {
        void a;
        void a2;
        void a3;
        Vec4b a4;
        Vec4b vec4b = a4;
        Vec4b vec4b2 = a4;
        vec4b2.field_176114_d = a3;
        vec4b2.field_176115_b = a2;
        vec4b.field_176116_c = a;
        vec4b.field_176117_a = by4;
    }

    public byte func_176112_b() {
        Vec4b a;
        return a.field_176115_b;
    }

    public int hashCode() {
        Vec4b a;
        int a2 = a.field_176114_d;
        a2 = 31 * a2 + a.field_176115_b;
        a2 = 31 * a2 + a.field_176116_c;
        a2 = 31 * a2 + a.field_176117_a;
        return a2;
    }

    public byte func_176113_c() {
        Vec4b a;
        return a.field_176114_d;
    }

    public byte func_176111_d() {
        Vec4b a;
        return a.field_176117_a;
    }

    /*
     * WARNING - void declaration
     */
    public Vec4b(Vec4b vec4b) {
        void a;
        Vec4b a2;
        Vec4b vec4b2 = a2;
        void v1 = a;
        a2.field_176114_d = a.field_176114_d;
        a2.field_176115_b = v1.field_176115_b;
        vec4b2.field_176116_c = v1.field_176116_c;
        vec4b2.field_176117_a = vec4b.field_176117_a;
    }

    public boolean equals(Object a) {
        Vec4b a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof Vec4b)) {
            return false;
        }
        Vec4b a3 = (Vec4b)a;
        if (a2.field_176114_d != a3.field_176114_d) {
            return false;
        }
        if (a2.field_176117_a != a3.field_176117_a) {
            return false;
        }
        if (a2.field_176115_b != a3.field_176115_b) {
            return false;
        }
        if (a2.field_176116_c == a3.field_176116_c) {
            return true;
        }
        return false;
    }
}

