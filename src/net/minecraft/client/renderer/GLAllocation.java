/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.GLU
 */
package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class GLAllocation {
    public static String method364(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 2 << 3 ^ 2;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 3;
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

    public static synchronized void deleteDisplayLists(int a) {
        GL11.glDeleteLists((int)a, (int)1);
    }

    public static FloatBuffer createDirectFloatBuffer(int a) {
        return GLAllocation.createDirectByteBuffer(a << 2).asFloatBuffer();
    }

    public static synchronized void deleteDisplayLists(int a, int a2) {
        GL11.glDeleteLists((int)a, (int)a2);
    }

    public GLAllocation() {
        GLAllocation a;
    }

    public static synchronized int generateDisplayLists(int a) {
        int a2 = GL11.glGenLists((int)a);
        if (a2 == 0) {
            int a3 = GL11.glGetError();
            String a4 = "No error code reported";
            if (a3 != 0) {
                a4 = GLU.gluErrorString((int)a3);
            }
            throw new IllegalStateException(new StringBuilder().insert(0, "glGenLists returned an ID of 0 for a count of ").append(a).append(", GL error (").append(a3).append("): ").append(a4).toString());
        }
        return a2;
    }

    public static synchronized ByteBuffer createDirectByteBuffer(int a) {
        return ByteBuffer.allocateDirect(a).order(ByteOrder.nativeOrder());
    }

    public static IntBuffer createDirectIntBuffer(int a) {
        return GLAllocation.createDirectByteBuffer(a << 2).asIntBuffer();
    }
}

