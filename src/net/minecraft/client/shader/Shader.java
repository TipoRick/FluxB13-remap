/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.util.vector.Matrix4f
 */
package net.minecraft.client.shader;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderManager;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.client.util.JsonException;
import org.lwjgl.util.vector.Matrix4f;

public class Shader {
    public final Framebuffer framebufferIn;
    private final List listAuxFramebuffers;
    public final Framebuffer framebufferOut;
    private final List listAuxNames;
    private Matrix4f projectionMatrix;
    private final ShaderManager manager;
    private final List listAuxWidths;
    private final List listAuxHeights;

    public void deleteShader() {
        Shader a;
        a.manager.setupUniforms();
    }

    /*
     * WARNING - void declaration
     */
    public Shader(IResourceManager iResourceManager, String string, Framebuffer framebuffer, Framebuffer framebuffer2) throws JsonException, IOException {
        void a;
        void a2;
        void a3;
        Shader a4;
        Shader shader = a4;
        a4.listAuxHeights = Lists.newArrayList();
        a4.listAuxWidths = Lists.newArrayList();
        a4.listAuxFramebuffers = Lists.newArrayList();
        a4.listAuxNames = Lists.newArrayList();
        Shader shader2 = a4;
        a4.manager = new ShaderManager((IResourceManager)a3, (String)a2);
        shader.framebufferOut = a;
        shader.framebufferIn = framebuffer2;
    }

    /*
     * WARNING - void declaration
     */
    public void loadShader(float a) {
        void a2;
        int a3;
        Shader a4;
        Shader shader = a4;
        shader.preLoadShader();
        shader.framebufferOut.checkFramebufferComplete();
        float a5 = shader.framebufferIn.framebufferHeight;
        float a6 = shader.framebufferIn.framebufferObject;
        GlStateManager.viewport(0, 0, (int)a5, (int)a6);
        shader.manager.addSamplerTexture("DiffuseSampler", a4.framebufferOut);
        int n = a3 = 0;
        while (n < a4.listAuxHeights.size()) {
            Shader shader2 = a4;
            shader2.manager.addSamplerTexture((String)shader2.listAuxWidths.get(a3), a4.listAuxHeights.get(a3));
            ShaderUniform shaderUniform = a4.manager.getShaderUniformOrDefault(new StringBuilder().insert(0, "AuxSize").append(a3).toString());
            float f = ((Integer)a4.listAuxFramebuffers.get(a3)).intValue();
            Integer n2 = (Integer)a4.listAuxNames.get(a3);
            shaderUniform.set(f, n2.intValue());
            n = ++a3;
        }
        Shader shader3 = a4;
        Shader shader4 = a4;
        shader3.manager.getShaderUniformOrDefault("ProjMat").set(shader4.projectionMatrix);
        shader3.manager.getShaderUniformOrDefault("InSize").set(a4.framebufferOut.framebufferHeight, a4.framebufferOut.framebufferObject);
        shader4.manager.getShaderUniformOrDefault("OutSize").set(a5, a6);
        shader3.manager.getShaderUniformOrDefault("Time").set(a);
        Minecraft a22 = Minecraft.getMinecraft();
        shader3.manager.getShaderUniformOrDefault("ScreenSize").set(a22.leftClickCounter, a22.tempDisplayHeight);
        shader3.manager.markDirty();
        shader3.framebufferIn.deleteFramebuffer();
        shader3.framebufferIn.bindFramebuffer(false);
        GlStateManager.depthMask(false);
        GlStateManager.colorMask(true, true, true, true);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v9 = a2;
        float f = a5;
        void v11 = a2;
        v11.begin(7, DefaultVertexFormats.BLOCK);
        v11.pos(0.0, a6, 500.0).color(255, 255, 255, 255).noColor();
        a2.pos(f, a6, 500.0).color(255, 255, 255, 255).noColor();
        v9.pos(f, 0.0, 500.0).color(255, 255, 255, 255).noColor();
        v9.pos(0.0, 0.0, 500.0).color(255, 255, 255, 255).noColor();
        tessellator.<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.colorMask(true, true, true, true);
        shader3.manager.deleteShader();
        shader3.framebufferIn.checkFramebufferComplete();
        shader3.framebufferOut.unbindFramebuffer();
        for (Object a7 : shader3.listAuxHeights) {
            if (!(a7 instanceof Framebuffer)) continue;
            ((Framebuffer)a7).unbindFramebuffer();
        }
    }

    public void setProjectionMatrix(Matrix4f a) {
        a.projectionMatrix = a;
    }

    private void preLoadShader() {
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.<clinit>();
        GlStateManager.enableColorMaterial();
        GlStateManager.enableTexture2D();
        GlStateManager.disableCull();
        GlStateManager.disableAlpha();
        GlStateManager.method3219();
        GlStateManager.disableNormalize();
        GlStateManager.disableLight(0);
    }

    public void addAuxFramebuffer(String a, Object a2, int a3, int a4) {
        Shader a5;
        Shader shader = a5;
        Shader shader2 = a5;
        shader.listAuxWidths.add(shader2.listAuxWidths.size(), a);
        shader.listAuxHeights.add(a5.listAuxHeights.size(), a2);
        shader2.listAuxFramebuffers.add(a5.listAuxFramebuffers.size(), a3);
        shader.listAuxNames.add(a5.listAuxNames.size(), a4);
    }

    public static String method2897(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 4 << 1;
        int cfr_ignored_0 = 2 << 3 ^ 1;
        int n5 = 4 << 4 ^ (3 << 2 ^ 3);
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

    public ShaderManager getShaderManager() {
        Shader a;
        return a.manager;
    }
}

