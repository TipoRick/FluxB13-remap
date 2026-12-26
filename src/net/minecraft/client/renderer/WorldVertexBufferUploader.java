/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class679;
import today.flux.utility.ReflectionUtil;

public class WorldVertexBufferUploader {
    public WorldVertexBufferUploader() {
        WorldVertexBufferUploader a;
    }

    public static String method2751(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 1 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 3;
        int n4 = n2;
        int n5 = 5 << 3 ^ 5;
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

    /*
     * Enabled aggressive block sorting
     */
    public void draw(WorldRenderer a) {
        if (a.getDrawMode() > 0) {
            int a2;
            Object a3;
            int a4;
            WorldRenderer worldRenderer = a;
            VertexFormat a5 = worldRenderer.getVertexFormat();
            int a6 = a5.getNextOffset();
            ByteBuffer a7 = worldRenderer.getByteBuffer();
            List a8 = a5.getElements();
            boolean a9 = ReflectionUtil.class70855.method311();
            boolean a10 = ReflectionUtil.class7083.method311();
            int n = a4 = 0;
            while (n < a8.size()) {
                VertexFormatElement a11 = (VertexFormatElement)a8.get(a4);
                a3 = a11.getUsage();
                if (a9) {
                    Object[] objectArray = new Object[3];
                    objectArray[0] = a11;
                    objectArray[1] = a6;
                    objectArray[2] = a7;
                    ReflectionUtil.method2665(a3, ReflectionUtil.class70855, objectArray);
                } else {
                    VertexFormatElement vertexFormatElement = a11;
                    int a12 = vertexFormatElement.getType().getGlConstant();
                    a2 = vertexFormatElement.getElementCount();
                    a7.position(a5.func_181720_d(a4));
                    switch (Class679.array[((Enum)a3).ordinal()]) {
                        case 1: {
                            GL11.glVertexPointer((int)a11.hashCode(), (int)a12, (int)a6, (ByteBuffer)a7);
                            GL11.glEnableClientState((int)32884);
                            break;
                        }
                        case 2: {
                            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB + a2);
                            GL11.glTexCoordPointer((int)a11.hashCode(), (int)a12, (int)a6, (ByteBuffer)a7);
                            GL11.glEnableClientState((int)32888);
                            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB);
                            break;
                        }
                        case 3: {
                            GL11.glColorPointer((int)a11.hashCode(), (int)a12, (int)a6, (ByteBuffer)a7);
                            GL11.glEnableClientState((int)32886);
                            break;
                        }
                        case 4: {
                            GL11.glNormalPointer((int)a12, (int)a6, (ByteBuffer)a7);
                            GL11.glEnableClientState((int)32885);
                            break;
                        }
                    }
                }
                n = ++a4;
            }
            WorldRenderer worldRenderer2 = a;
            if (a.method155()) {
                worldRenderer2.reset();
            } else {
                GL11.glDrawArrays((int)worldRenderer2.getVertexFormatIndex(), (int)0, (int)a.getDrawMode());
            }
            a4 = 0;
            int a13 = a8.size();
            int n2 = a4;
            while (n2 < a13) {
                a3 = (VertexFormatElement)a8.get(a4);
                VertexFormatElement$EnumUsage a14 = ((VertexFormatElement)a3).getUsage();
                if (a10) {
                    Object[] objectArray = new Object[3];
                    objectArray[0] = a3;
                    objectArray[1] = a6;
                    objectArray[2] = a7;
                    ReflectionUtil.method2665((Object)a14, ReflectionUtil.class7083, objectArray);
                } else {
                    a2 = ((VertexFormatElement)a3).getElementCount();
                    switch (Class679.array[a14.ordinal()]) {
                        case 1: {
                            GL11.glDisableClientState((int)32884);
                            break;
                        }
                        case 2: {
                            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB + a2);
                            GL11.glDisableClientState((int)32888);
                            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB);
                            break;
                        }
                        case 3: {
                            GL11.glDisableClientState((int)32886);
                            GlStateManager.disableBlend();
                            break;
                        }
                        case 4: {
                            GL11.glDisableClientState((int)32885);
                            break;
                        }
                    }
                }
                n2 = ++a4;
            }
        }
        a.method161();
    }
}

