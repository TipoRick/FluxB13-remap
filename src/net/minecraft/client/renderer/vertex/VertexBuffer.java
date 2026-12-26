/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.vertex;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.lwjgl.opengl.GL11;

public class VertexBuffer {
    private int glBufferId;
    private int count;
    private final VertexFormat vertexFormat;

    public VertexBuffer(VertexFormat vertexFormat) {
        VertexBuffer a;
        a.vertexFormat = vertexFormat;
        a.count = OpenGlHelper.glGenRenderbuffers();
    }

    public void bindBuffer() {
        VertexBuffer a;
        if (a.count >= 0) {
            OpenGlHelper.glDeleteRenderbuffers(a.count);
            a.count = -1;
        }
    }

    public void unbindBuffer() {
        VertexBuffer a;
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_LINK_STATUS, a.count);
    }

    public static String method1955(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (3 ^ 5) << 1;
        int cfr_ignored_0 = 2 << 3 ^ 2;
        int n5 = (2 ^ 5) << 3 ^ (2 ^ 5);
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

    public void deleteGlBuffers() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_LINK_STATUS, 0);
    }

    public void drawArrays(int a) {
        VertexBuffer a2;
        GL11.glDrawArrays((int)a, (int)0, (int)a2.glBufferId);
    }

    /*
     * WARNING - void declaration
     */
    public void bufferData(ByteBuffer byteBuffer) {
        void a;
        VertexBuffer a2;
        VertexBuffer vertexBuffer = a2;
        vertexBuffer.unbindBuffer();
        OpenGlHelper.glBufferData(OpenGlHelper.GL_LINK_STATUS, (ByteBuffer)a, 35044);
        vertexBuffer.deleteGlBuffers();
        vertexBuffer.glBufferId = byteBuffer.limit() / a2.vertexFormat.getNextOffset();
    }
}

