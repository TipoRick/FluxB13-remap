/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.shader;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class Framebuffer {
    public boolean useDepth;
    public float[] framebufferColor;
    public int framebufferTextureWidth;
    public int framebufferTextureHeight;
    public int framebufferWidth;
    public int framebufferHeight;
    public int framebufferObject;
    public int framebufferTexture;
    public int depthBuffer;
    public int framebufferFilter;

    /*
     * WARNING - void declaration
     */
    public Framebuffer(int n, int n2, boolean bl) {
        void a;
        void a2;
        Framebuffer a3;
        Framebuffer framebuffer = a3;
        Framebuffer framebuffer2 = a3;
        a3.useDepth = a2;
        framebuffer2.framebufferTexture = -1;
        framebuffer2.framebufferFilter = -1;
        a3.framebufferWidth = -1;
        a3.framebufferColor = new float[4];
        a3.framebufferColor[0] = 1.0f;
        a3.framebufferColor[1] = 1.0f;
        framebuffer.framebufferColor[2] = 1.0f;
        framebuffer.framebufferColor[3] = 0.0f;
        framebuffer.createFramebuffer(n, (int)a);
    }

    public void deleteFramebuffer() {
        Framebuffer a;
        Framebuffer framebuffer = a;
        framebuffer.bindFramebuffer(true);
        GlStateManager.rotate(framebuffer.framebufferColor[0], a.framebufferColor[1], a.framebufferColor[2], a.framebufferColor[3]);
        int a2 = 16384;
        if (framebuffer.useDepth) {
            GlStateManager.clearDepth(1.0);
            a2 |= 0x100;
        }
        GlStateManager.deleteTexture(a2);
        a.checkFramebufferComplete();
    }

    public void checkFramebufferComplete() {
        if (OpenGlHelper.isFramebufferEnabled()) {
            OpenGlHelper.glUniform1i(OpenGlHelper.GL_PREVIOUS, 0);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void createBindFramebuffer(int n, int n2) {
        void a;
        void a2;
        Framebuffer a3;
        Framebuffer framebuffer = a3;
        Framebuffer framebuffer2 = a3;
        framebuffer2.depthBuffer = a2;
        framebuffer2.framebufferTextureWidth = a;
        framebuffer.framebufferHeight = a2;
        framebuffer.framebufferObject = n2;
        if (!OpenGlHelper.isFramebufferEnabled()) {
            a3.deleteFramebuffer();
            return;
        }
        a3.framebufferTexture = OpenGlHelper.glGenFramebuffers();
        a3.framebufferFilter = TextureUtil.glGenTextures();
        if (a3.useDepth) {
            a3.framebufferWidth = OpenGlHelper.glCreateProgram();
        }
        Framebuffer framebuffer3 = a3;
        framebuffer3.setFramebufferFilter(9728);
        GlStateManager.disableLight(framebuffer3.framebufferFilter);
        Framebuffer framebuffer4 = a3;
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)framebuffer4.framebufferHeight, (int)framebuffer4.framebufferObject, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
        OpenGlHelper.glUniform1i(OpenGlHelper.GL_PREVIOUS, a3.framebufferTexture);
        OpenGlHelper.glFramebufferTexture2D(OpenGlHelper.GL_PREVIOUS, OpenGlHelper.GL_SOURCE0_ALPHA, 3553, a3.framebufferFilter, 0);
        if (a3.useDepth) {
            OpenGlHelper.glBindRenderbuffer(OpenGlHelper.GL_FRAMEBUFFER, a3.framebufferWidth);
            Framebuffer framebuffer5 = a3;
            OpenGlHelper.glRenderbufferStorage(OpenGlHelper.GL_FRAMEBUFFER, 33190, framebuffer5.framebufferHeight, framebuffer5.framebufferObject);
            OpenGlHelper.glFramebufferRenderbuffer(OpenGlHelper.GL_PREVIOUS, OpenGlHelper.GL_DEPTH_ATTACHMENT, OpenGlHelper.GL_FRAMEBUFFER, a3.framebufferWidth);
        }
        Framebuffer framebuffer6 = a3;
        framebuffer6.deleteFramebuffer();
        framebuffer6.unbindFramebuffer();
    }

    public void bindFramebufferTexture() {
        if (OpenGlHelper.isFramebufferEnabled()) {
            Framebuffer a;
            GlStateManager.disableLight(a.framebufferFilter);
        }
    }

    public void unbindFramebufferTexture() {
        if (OpenGlHelper.isFramebufferEnabled()) {
            Framebuffer a;
            Framebuffer framebuffer = a;
            framebuffer.unbindFramebuffer();
            framebuffer.checkFramebufferComplete();
            if (framebuffer.framebufferWidth > -1) {
                OpenGlHelper.glDeleteProgram(a.framebufferWidth);
                a.framebufferWidth = -1;
            }
            if (a.framebufferFilter > -1) {
                TextureUtil.deleteTexture(a.framebufferFilter);
                a.framebufferFilter = -1;
            }
            if (a.framebufferTexture > -1) {
                OpenGlHelper.glUniform1i(OpenGlHelper.GL_PREVIOUS, 0);
                OpenGlHelper.setClientActiveTexture(a.framebufferTexture);
                a.framebufferTexture = -1;
            }
        }
    }

    public void setFramebufferFilter(int a) {
        if (OpenGlHelper.isFramebufferEnabled()) {
            Framebuffer a2;
            a2.framebufferTextureHeight = a;
            GlStateManager.disableLight(a2.framebufferFilter);
            GL11.glTexParameterf((int)3553, (int)10241, (float)a);
            GL11.glTexParameterf((int)3553, (int)10240, (float)a);
            GL11.glTexParameterf((int)3553, (int)10242, (float)10496.0f);
            GL11.glTexParameterf((int)3553, (int)10243, (float)10496.0f);
            GlStateManager.disableLight(0);
        }
    }

    public void setFramebufferColor(float a, float a2, float a3, float a4) {
        Framebuffer a5;
        Framebuffer framebuffer = a5;
        framebuffer.framebufferColor[0] = a;
        framebuffer.framebufferColor[1] = a2;
        framebuffer.framebufferColor[2] = a3;
        framebuffer.framebufferColor[3] = a4;
    }

    /*
     * WARNING - void declaration
     */
    public void framebufferRenderExt(int a, int a2, boolean a3) {
        if (OpenGlHelper.isFramebufferEnabled()) {
            void a4;
            Framebuffer a5;
            GlStateManager.colorMask(true, true, true, false);
            GlStateManager.enableColorMaterial();
            GlStateManager.depthMask(false);
            GlStateManager.matrixMode(5889);
            GlStateManager.enablePolygonOffset();
            GlStateManager.ortho(0.0, a, a2, 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(5888);
            GlStateManager.enablePolygonOffset();
            GlStateManager.translate(0.0f, 0.0f, -2000.0f);
            GlStateManager.viewport(0, 0, a, a2);
            GlStateManager.disableNormalize();
            GlStateManager.disableAlpha();
            GlStateManager.enableTexture2D();
            if (a3) {
                GlStateManager.<clinit>();
                GlStateManager.disableColorLogic();
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            Framebuffer framebuffer = a5;
            framebuffer.bindFramebufferTexture();
            float a6 = a;
            float a7 = a2;
            Framebuffer framebuffer2 = a5;
            float a8 = (float)framebuffer.depthBuffer / (float)framebuffer2.framebufferHeight;
            float a9 = (float)framebuffer.framebufferTextureWidth / (float)a5.framebufferObject;
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            void v3 = a4;
            float f = a6;
            void v5 = a4;
            v5.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            v5.pos(0.0, a7, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
            a4.pos(f, a7, 0.0).tex(a8, 0.0).color(255, 255, 255, 255).noColor();
            v3.pos(f, 0.0, 0.0).tex(a8, a9).color(255, 255, 255, 255).noColor();
            v3.pos(0.0, 0.0, 0.0).tex(0.0, a9).color(255, 255, 255, 255).noColor();
            tessellator.<clinit>();
            framebuffer2.unbindFramebuffer();
            GlStateManager.depthMask(true);
            GlStateManager.colorMask(true, true, true, true);
        }
    }

    public void createFramebuffer(int a, int a2) {
        Framebuffer a3;
        if (!OpenGlHelper.isFramebufferEnabled()) {
            Framebuffer framebuffer = a3;
            framebuffer.depthBuffer = a;
            framebuffer.framebufferTextureWidth = a2;
            return;
        }
        GlStateManager.disableLighting();
        if (a3.framebufferTexture >= 0) {
            a3.unbindFramebufferTexture();
        }
        Framebuffer framebuffer = a3;
        framebuffer.createBindFramebuffer(a, a2);
        framebuffer.framebufferClear();
        OpenGlHelper.glUniform1i(OpenGlHelper.GL_PREVIOUS, 0);
    }

    public void framebufferRender(int a, int a2) {
        Framebuffer a3;
        a3.framebufferRenderExt(a, a2, true);
    }

    public void unbindFramebuffer() {
        if (OpenGlHelper.isFramebufferEnabled()) {
            GlStateManager.disableLight(0);
        }
    }

    public static String method2639(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ 4;
        int cfr_ignored_0 = 5 << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5;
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

    public void bindFramebuffer(boolean a) {
        if (OpenGlHelper.isFramebufferEnabled()) {
            Framebuffer a2;
            OpenGlHelper.glUniform1i(OpenGlHelper.GL_PREVIOUS, a2.framebufferTexture);
            if (a) {
                Framebuffer framebuffer = a2;
                GlStateManager.viewport(0, 0, framebuffer.depthBuffer, framebuffer.framebufferTextureWidth);
            }
        }
    }

    public void framebufferClear() {
        int a = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.GL_PREVIOUS);
        if (a != OpenGlHelper.GL_INTERPOLATE) {
            if (a == OpenGlHelper.GL_COMBINE_RGB) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
            }
            if (a == OpenGlHelper.GL_COMBINE_ALPHA) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
            }
            if (a == OpenGlHelper.GL_ARRAY_BUFFER) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
            }
            if (a == OpenGlHelper.GL_SOURCE1_ALPHA) {
                throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
            }
            throw new RuntimeException(new StringBuilder().insert(0, "glCheckFramebufferStatus returned unknown status:").append(a).toString());
        }
    }
}

