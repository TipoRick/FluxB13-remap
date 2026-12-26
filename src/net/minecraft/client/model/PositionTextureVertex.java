/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.util.Vec3;

public class PositionTextureVertex {
    public Vec3 vector3D;
    public float texturePositionX;
    public float texturePositionY;

    /*
     * WARNING - void declaration
     */
    public PositionTextureVertex(float f, float f2, float f3, float f4, float f5) {
        a6(new Vec3((double)a5, (double)a4, (double)a3), (float)a2, (float)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        PositionTextureVertex a6;
    }

    /*
     * WARNING - void declaration
     */
    public PositionTextureVertex(Vec3 vec3, float f, float f2) {
        void a;
        void a2;
        PositionTextureVertex a3;
        PositionTextureVertex positionTextureVertex = a3;
        a3.vector3D = a2;
        positionTextureVertex.texturePositionX = a;
        positionTextureVertex.texturePositionY = f2;
    }

    /*
     * WARNING - void declaration
     */
    public PositionTextureVertex(PositionTextureVertex positionTextureVertex, float f, float f2) {
        void a;
        void a2;
        PositionTextureVertex a3;
        PositionTextureVertex positionTextureVertex2 = a3;
        a3.vector3D = a2.vector3D;
        positionTextureVertex2.texturePositionX = a;
        positionTextureVertex2.texturePositionY = f2;
    }

    public static String method2303(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 3 ^ 3;
        int cfr_ignored_0 = 4 << 4 ^ 1;
        int n5 = (3 ^ 5) << 3 ^ 5;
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

    public PositionTextureVertex setTexturePosition(float a, float a2) {
        PositionTextureVertex a3;
        return new PositionTextureVertex(a3, a, a2);
    }
}

