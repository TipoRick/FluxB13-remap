/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Matrix4f
 */
package net.minecraft.util;

public class Matrix4f
extends org.lwjgl.util.vector.Matrix4f {
    /*
     * WARNING - void declaration
     */
    public Matrix4f(float[] fArray) {
        void a;
        Matrix4f a2;
        Matrix4f matrix4f = a2;
        void v1 = a;
        Matrix4f matrix4f2 = a2;
        void v3 = a;
        Matrix4f matrix4f3 = a2;
        void v5 = a;
        Matrix4f matrix4f4 = a2;
        void v7 = a;
        Matrix4f matrix4f5 = a2;
        void v9 = a;
        a2.m00 = a[0];
        a2.m01 = v9[1];
        matrix4f5.m02 = v9[2];
        matrix4f5.m03 = a[3];
        a2.m10 = v7[4];
        matrix4f4.m11 = v7[5];
        matrix4f4.m12 = a[6];
        a2.m13 = v5[7];
        matrix4f3.m20 = v5[8];
        matrix4f3.m21 = a[9];
        a2.m22 = v3[10];
        matrix4f2.m23 = v3[11];
        matrix4f2.m30 = a[12];
        a2.m31 = v1[13];
        matrix4f.m32 = v1[14];
        matrix4f.m33 = fArray[15];
    }

    public Matrix4f() {
        Matrix4f a;
        Matrix4f matrix4f = a;
        matrix4f.m33 = 0.0f;
        a.m32 = 0.0f;
        matrix4f.m31 = 0.0f;
        matrix4f.m30 = 0.0f;
        matrix4f.m23 = 0.0f;
        matrix4f.m22 = 0.0f;
        matrix4f.m21 = 0.0f;
        matrix4f.m20 = 0.0f;
        matrix4f.m13 = 0.0f;
        matrix4f.m12 = 0.0f;
        matrix4f.m11 = 0.0f;
        matrix4f.m10 = 0.0f;
        matrix4f.m03 = 0.0f;
        matrix4f.m02 = 0.0f;
        matrix4f.m01 = 0.0f;
        matrix4f.m00 = 0.0f;
    }
}

