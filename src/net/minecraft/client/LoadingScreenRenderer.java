/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MinecraftError;
import today.flux.utility.Resources;

public class LoadingScreenRenderer
implements IProgressUpdate {
    private String message;
    private long systemTime;
    private String currentlyDisplayedText;
    private boolean field_73724_e;
    private Framebuffer framebuffer;
    private ScaledResolution scaledResolution;
    private Minecraft mc;

    @Override
    public void resetProgressAndMessage(String string) {
        LoadingScreenRenderer a;
        a.field_73724_e = true;
        a.displayString(string);
    }

    @Override
    public void setDoneWorking() {
    }

    @Override
    public void displaySavingString(String string) {
        LoadingScreenRenderer a;
        a.field_73724_e = false;
        a.displayString(string);
    }

    private void displayString(String a) {
        LoadingScreenRenderer a2;
        a2.currentlyDisplayedText = a;
        if (!a2.mc.enableGLErrorChecking) {
            if (!a2.field_73724_e) {
                throw new MinecraftError();
            }
        } else {
            GlStateManager.deleteTexture(256);
            GlStateManager.matrixMode(5889);
            GlStateManager.enablePolygonOffset();
            if (OpenGlHelper.isFramebufferEnabled()) {
                int a3 = a2.scaledResolution.getScaledHeight();
                GlStateManager.ortho(0.0, a2.scaledResolution.getScaledWidth() * a3, a2.scaledResolution.getScaleFactor() * a3, 0.0, 100.0, 300.0);
            } else {
                ScaledResolution a4 = new ScaledResolution(a2.mc);
                GlStateManager.ortho(0.0, a4.getScaledWidth_double(), a4.getScaledHeight_double(), 0.0, 100.0, 300.0);
            }
            GlStateManager.matrixMode(5888);
            GlStateManager.enablePolygonOffset();
            GlStateManager.translate(0.0f, 0.0f, -200.0f);
        }
    }

    @Override
    public void displayLoadingString(String a) {
        LoadingScreenRenderer a2;
        if (!a2.mc.enableGLErrorChecking) {
            if (!a2.field_73724_e) {
                throw new MinecraftError();
            }
        } else {
            a2.systemTime = 0L;
            a2.message = a;
            a2.setLoadingProgress(-1);
            a2.systemTime = 0L;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setLoadingProgress(int a) {
        LoadingScreenRenderer a2;
        if (!a2.mc.enableGLErrorChecking) {
            if (!a2.field_73724_e) {
                throw new MinecraftError();
            }
        } else {
            long a3 = Minecraft.getSystemTime();
            if (a3 - a2.systemTime >= 100L) {
                int a4;
                int a5;
                void a6;
                void a7;
                LoadingScreenRenderer loadingScreenRenderer;
                a2.systemTime = a3;
                ScaledResolution a8 = new ScaledResolution(a2.mc);
                int a9 = a8.getScaledHeight();
                int a10 = a8.getScaledWidth();
                int a11 = a8.getScaleFactor();
                if (OpenGlHelper.isFramebufferEnabled()) {
                    LoadingScreenRenderer loadingScreenRenderer2 = a2;
                    loadingScreenRenderer = loadingScreenRenderer2;
                    loadingScreenRenderer2.framebuffer.deleteFramebuffer();
                } else {
                    GlStateManager.deleteTexture(256);
                    loadingScreenRenderer = a2;
                }
                loadingScreenRenderer.framebuffer.bindFramebuffer(false);
                GlStateManager.matrixMode(5889);
                GlStateManager.enablePolygonOffset();
                GlStateManager.ortho(0.0, a8.getScaledWidth_double(), a8.getScaledHeight_double(), 0.0, 100.0, 300.0);
                GlStateManager.matrixMode(5888);
                GlStateManager.enablePolygonOffset();
                GlStateManager.translate(0.0f, 0.0f, -200.0f);
                if (!OpenGlHelper.isFramebufferEnabled()) {
                    GlStateManager.deleteTexture(16640);
                }
                Tessellator a12 = Tessellator.getInstance();
                WorldRenderer worldRenderer = a12.getWorldRenderer();
                a2.mc.getTextureManager().deleteTexture(Gui.statIcons);
                float f = 32.0f;
                void v2 = a7;
                void v3 = a7;
                v3.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                v3.pos(0.0, a11, 0.0).tex(0.0, (float)a11 / a6).color(64, 64, 64, 255).noColor();
                int n = a10;
                a7.pos(a10, a11, 0.0).tex((float)n / a6, (float)a11 / a6).color(64, 64, 64, 255).noColor();
                v2.pos(n, 0.0, 0.0).tex((float)a10 / a6, 0.0).color(64, 64, 64, 255).noColor();
                v2.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).color(64, 64, 64, 255).noColor();
                a12.<clinit>();
                if (a >= 0) {
                    a5 = 100;
                    a4 = 2;
                    int a13 = a10 / 2 - a5 / 2;
                    int a14 = a11 / 2 + 16;
                    GlStateManager.enableRescaleNormal();
                    void v5 = a7;
                    int n2 = a13;
                    void v7 = a7;
                    int n3 = a13;
                    void v9 = a7;
                    a7.begin(7, DefaultVertexFormats.BLOCK);
                    v9.pos(a13, a14, 0.0).color(128, 128, 128, 255).noColor();
                    v9.pos(a13, a14 + a4, 0.0).color(128, 128, 128, 255).noColor();
                    a7.pos(n3 + a5, a14 + a4, 0.0).color(128, 128, 128, 255).noColor();
                    v7.pos(n3 + a5, a14, 0.0).color(128, 128, 128, 255).noColor();
                    v7.pos(a13, a14, 0.0).color(128, 255, 128, 255).noColor();
                    a7.pos(n2, a14 + a4, 0.0).color(128, 255, 128, 255).noColor();
                    v5.pos(n2 + a, a14 + a4, 0.0).color(128, 255, 128, 255).noColor();
                    v5.pos(a13 + a, a14, 0.0).color(128, 255, 128, 255).noColor();
                    a12.<clinit>();
                    GlStateManager.disableNormalize();
                }
                ScaledResolution scaledResolution = a8;
                a5 = scaledResolution.getScaledWidth();
                a4 = scaledResolution.getScaleFactor();
                LoadingScreenRenderer loadingScreenRenderer3 = a2;
                loadingScreenRenderer3.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
                int n4 = a5;
                int n5 = a4;
                Gui.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, n4, a4, n4, n5, a5, n5);
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                loadingScreenRenderer3.mc.standardGalacticFontRenderer.drawStringWithShadow(a2.currentlyDisplayedText, (a10 - a2.mc.standardGalacticFontRenderer.getStringWidth(a2.currentlyDisplayedText)) / 2, a11 / 2 - 4 - 16, 0xFFFFFF);
                a2.mc.standardGalacticFontRenderer.drawStringWithShadow(a2.message, (a10 - a2.mc.standardGalacticFontRenderer.getStringWidth(a2.message)) / 2, a11 / 2 - 4 + 8, 0xFFFFFF);
                a2.framebuffer.checkFramebufferComplete();
                if (OpenGlHelper.isFramebufferEnabled()) {
                    a2.framebuffer.framebufferRender(a10 * a9, a11 * a9);
                }
                a2.mc.startGame();
                try {
                    Thread.yield();
                    return;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    public LoadingScreenRenderer(Minecraft a) {
        LoadingScreenRenderer a2;
        LoadingScreenRenderer loadingScreenRenderer = a2;
        a2.message = "";
        loadingScreenRenderer.currentlyDisplayedText = "";
        loadingScreenRenderer.systemTime = Minecraft.getSystemTime();
        loadingScreenRenderer.mc = a;
        LoadingScreenRenderer loadingScreenRenderer2 = a2;
        a2.scaledResolution = new ScaledResolution(a);
        LoadingScreenRenderer loadingScreenRenderer3 = a2;
        Minecraft minecraft = a;
        loadingScreenRenderer2.framebuffer = new Framebuffer(minecraft.leftClickCounter, minecraft.tempDisplayHeight, false);
        a2.framebuffer.setFramebufferFilter(9728);
    }
}

