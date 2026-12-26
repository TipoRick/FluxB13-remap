/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class Gui {
    public static final ResourceLocation optionsBackground;
    public static final ResourceLocation statIcons;
    public float zLevel;
    public static final ResourceLocation icons;

    /*
     * WARNING - void declaration
     */
    public static void drawGradientRect(int a, int a2, int a3, int a4, int a5, int a6) {
        void a7;
        float a8 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a9 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a10 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a11 = (float)(a5 & 0xFF) / 255.0f;
        float a12 = (float)(a6 >> 24 & 0xFF) / 255.0f;
        float a13 = (float)(a6 >> 16 & 0xFF) / 255.0f;
        float a14 = (float)(a6 >> 8 & 0xFF) / 255.0f;
        float a15 = (float)(a6 & 0xFF) / 255.0f;
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorLogicOp(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a7;
        int n = a;
        void v3 = a7;
        v3.begin(7, DefaultVertexFormats.BLOCK);
        v3.pos(a3, a2, 0.0).color(a9, a10, a11, a8).noColor();
        a7.pos(n, a2, 0.0).color(a9, a10, a11, a8).noColor();
        v1.pos(n, a4, 0.0).color(a13, a14, a15, a12).noColor();
        v1.pos(a3, a4, 0.0).color(a13, a14, a15, a12).noColor();
        tessellator.<clinit>();
        GlStateManager.colorLogicOp(7424);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.disableNormalize();
    }

    public Gui() {
        Gui a;
    }

    /*
     * WARNING - void declaration
     */
    public static void drawScaledCustomSizeModalRect(int a, int a2, float a3, float a4, int a5, int a6, int a7, int a8, float a9, float a10) {
        void a11;
        float a12 = 1.0f / a9;
        float a13 = 1.0f / a10;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a11;
        int n = a;
        void v3 = a11;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a, a2 + a8, 0.0).tex(a3 * a12, (a4 + (float)a6) * a13).noColor();
        a11.pos(n + a7, a2 + a8, 0.0).tex((a3 + (float)a5) * a12, (a4 + (float)a6) * a13).noColor();
        v1.pos(n + a7, a2, 0.0).tex((a3 + (float)a5) * a12, a4 * a13).noColor();
        v1.pos(a, a2, 0.0).tex(a3 * a12, a4 * a13).noColor();
        tessellator.<clinit>();
    }

    /*
     * WARNING - void declaration
     */
    public void drawTexturedModalRect(float a, float a2, int a3, int a4, int a5, int a6) {
        Gui a7;
        void a8;
        float a9 = 0.00390625f;
        float a10 = 0.00390625f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a8;
        float f = a;
        void v3 = a8;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a + 0.0f, a2 + (float)a6, a7.zLevel).tex((float)(a3 + 0) * a9, (float)(a4 + a6) * a10).noColor();
        a8.pos(f + (float)a5, a2 + (float)a6, a7.zLevel).tex((float)(a3 + a5) * a9, (float)(a4 + a6) * a10).noColor();
        v1.pos(f + (float)a5, a2 + 0.0f, a7.zLevel).tex((float)(a3 + a5) * a9, (float)(a4 + 0) * a10).noColor();
        v1.pos(a + 0.0f, a2 + 0.0f, a7.zLevel).tex((float)(a3 + 0) * a9, (float)(a4 + 0) * a10).noColor();
        tessellator.<clinit>();
    }

    public void drawHorizontalLine(int a, int a2, int a3, int a4) {
        if (a2 < a) {
            int n = a;
            a = a2;
            a2 = n;
        }
        int n = a3;
        Gui.drawRect(a, n, a2 + 1, n + 1, a4);
    }

    /*
     * WARNING - void declaration
     */
    public static void drawModalRectWithCustomSizedTexture(int a, int a2, float a3, float a4, int a5, int a6, float a7, float a8) {
        void a9;
        float a10 = 1.0f / a7;
        float a11 = 1.0f / a8;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a9;
        int n = a;
        void v3 = a9;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a, a2 + a6, 0.0).tex(a3 * a10, (a4 + (float)a6) * a11).noColor();
        a9.pos(n + a5, a2 + a6, 0.0).tex((a3 + (float)a5) * a10, (a4 + (float)a6) * a11).noColor();
        v1.pos(n + a5, a2, 0.0).tex((a3 + (float)a5) * a10, a4 * a11).noColor();
        v1.pos(a, a2, 0.0).tex(a3 * a10, a4 * a11).noColor();
        tessellator.<clinit>();
    }

    /*
     * WARNING - void declaration
     */
    public void drawTexturedModalRect(int a, int a2, int a3, int a4, int a5, int a6) {
        Gui a7;
        void a8;
        float a9 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a10 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a11 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a12 = (float)(a5 & 0xFF) / 255.0f;
        float a13 = (float)(a6 >> 24 & 0xFF) / 255.0f;
        float a14 = (float)(a6 >> 16 & 0xFF) / 255.0f;
        float a15 = (float)(a6 >> 8 & 0xFF) / 255.0f;
        float a16 = (float)(a6 & 0xFF) / 255.0f;
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorLogicOp(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a8;
        int n = a;
        void v3 = a8;
        v3.begin(7, DefaultVertexFormats.BLOCK);
        v3.pos(a3, a2, a7.zLevel).color(a10, a11, a12, a9).noColor();
        a8.pos(n, a2, a7.zLevel).color(a10, a11, a12, a9).noColor();
        v1.pos(n, a4, a7.zLevel).color(a14, a15, a16, a13).noColor();
        v1.pos(a3, a4, a7.zLevel).color(a14, a15, a16, a13).noColor();
        tessellator.<clinit>();
        GlStateManager.colorLogicOp(7424);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.disableNormalize();
    }

    /*
     * WARNING - void declaration
     */
    public void drawTexturedModalRect(int a, int a2, TextureAtlasSprite a3, int a4, int a5) {
        Gui a6;
        void a7;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a7;
        int n = a;
        void v3 = a7;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a + 0, a2 + a5, a6.zLevel).tex(a3.getMinU(), a3.getMaxU()).noColor();
        a7.pos(n + a4, a2 + a5, a6.zLevel).tex(a3.getMaxV(), a3.getMaxU()).noColor();
        v1.pos(n + a4, a2 + 0, a6.zLevel).tex(a3.getMaxV(), a3.getMinV()).noColor();
        v1.pos(a + 0, a2 + 0, a6.zLevel).tex(a3.getMinU(), a3.getMinV()).noColor();
        tessellator.<clinit>();
    }

    public void drawVerticalLine(int a, int a2, int a3, int a4) {
        if (a3 < a2) {
            int n = a2;
            a2 = a3;
            a3 = n;
        }
        Gui.drawRect(a, a2 + 1, a + 1, a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    public void drawCenteredString(FontRenderer fontRenderer, String string, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void v0 = a5;
        v0.drawStringWithShadow(string, (float)(a4 - v0.getStringWidth((String)a3) / 2), (float)a2, (int)a);
    }

    public static void drawRect(int a, int a2, int a3, int a4, int a5) {
        if (a < a3) {
            int n = a;
            a = a3;
            a3 = n;
        }
        if (a2 < a4) {
            int n = a2;
            a2 = a4;
            a4 = n;
        }
        float a6 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a7 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a8 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a9 = (float)(a5 & 0xFF) / 255.0f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a10 = tessellator.getWorldRenderer();
        GlStateManager.enableFog();
        GlStateManager.enableRescaleNormal();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(a7, a8, a9, a6);
        WorldRenderer worldRenderer = a10;
        int n = a3;
        WorldRenderer worldRenderer2 = a10;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer2.pos(a, a4, 0.0).noColor();
        a10.pos(n, a4, 0.0).noColor();
        worldRenderer.pos(n, a2, 0.0).noColor();
        worldRenderer.pos(a, a2, 0.0).noColor();
        tessellator.<clinit>();
        GlStateManager.disableNormalize();
        GlStateManager.<clinit>();
    }

    public void drawString(FontRenderer a, String a2, int a3, int a4, int a5) {
        a.drawStringWithShadow(a2, a3, a4, a5);
    }

    static {
        statIcons = new ResourceLocation("textures/gui/options_background.png");
        icons = new ResourceLocation("textures/gui/container/stats_icons.png");
        optionsBackground = new ResourceLocation("textures/gui/icons.png");
    }

    /*
     * WARNING - void declaration
     */
    public void method2949(int a, int a2, int a3, int a4, int a5, int a6) {
        Gui a7;
        void a8;
        float a9 = 0.00390625f;
        float a10 = 0.00390625f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a8;
        int n = a;
        void v3 = a8;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a + 0, a2 + a6, a7.zLevel).tex((float)(a3 + 0) * a9, (float)(a4 + a6) * a10).noColor();
        a8.pos(n + a5, a2 + a6, a7.zLevel).tex((float)(a3 + a5) * a9, (float)(a4 + a6) * a10).noColor();
        v1.pos(n + a5, a2 + 0, a7.zLevel).tex((float)(a3 + a5) * a9, (float)(a4 + 0) * a10).noColor();
        v1.pos(a + 0, a2 + 0, a7.zLevel).tex((float)(a3 + 0) * a9, (float)(a4 + 0) * a10).noColor();
        tessellator.<clinit>();
    }
}

