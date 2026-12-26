/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class MouseFilter {
    private float field_76336_a;
    private float field_76334_b;
    private float field_76335_c;

    /*
     * WARNING - void declaration
     */
    public float smooth(float f, float f2) {
        void a;
        MouseFilter a2;
        MouseFilter mouseFilter = this;
        mouseFilter.field_76335_c += f;
        MouseFilter mouseFilter2 = a2;
        float a3 = (mouseFilter.field_76335_c - mouseFilter2.field_76336_a) * a;
        mouseFilter2.field_76334_b += (a3 - a2.field_76334_b) * 0.5f;
        if (a3 > 0.0f && a3 > a2.field_76334_b || a3 < 0.0f && a3 < a2.field_76334_b) {
            a3 = a2.field_76334_b;
        }
        a2.field_76336_a += a3;
        return a3;
    }

    public MouseFilter() {
        MouseFilter a;
    }

    public static String method105(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 4;
        int cfr_ignored_0 = 4 << 4 ^ 5;
        int n5 = 4 << 4 ^ (2 << 2 ^ 3);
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

    public void reset() {
        MouseFilter a;
        MouseFilter mouseFilter = a;
        a.field_76335_c = 0.0f;
        mouseFilter.field_76336_a = 0.0f;
        mouseFilter.field_76334_b = 0.0f;
    }
}

