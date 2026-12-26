/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class Vector3d {
    public double x;
    public double y;
    public double z;

    /*
     * WARNING - void declaration
     */
    public Vector3d(double d, double d2, double d3) {
        void a;
        void a2;
        Vector3d a3;
        Vector3d vector3d = a3;
        a3.z = a2;
        vector3d.y = a;
        vector3d.x = d3;
    }

    public static String method3263(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 3;
        int n5 = (3 ^ 5) << 4 ^ 5;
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

    public Vector3d() {
        Vector3d a;
        Vector3d vector3d = a;
        a.x = 0.0;
        vector3d.y = 0.0;
        vector3d.z = 0.0;
    }
}

