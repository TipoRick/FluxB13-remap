/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class GuiStreamIndicator {
    private float field_152443_c;
    private final Minecraft mc;
    private static final ResourceLocation locationStreamIndicator = new ResourceLocation("textures/gui/stream_indicator.png");
    private int field_152444_d;

    public GuiStreamIndicator(Minecraft minecraft) {
        GuiStreamIndicator a;
        GuiStreamIndicator guiStreamIndicator = a;
        a.field_152443_c = 1.0f;
        guiStreamIndicator.field_152444_d = 1;
        guiStreamIndicator.mc = minecraft;
    }

    private int func_152440_b() {
        GuiStreamIndicator a;
        if (a.mc.getTwitchStream().isPaused()) {
            return 16;
        }
        return 0;
    }

    private int func_152438_c() {
        GuiStreamIndicator a;
        if (a.mc.getTwitchStream().func_152936_l()) {
            return 48;
        }
        return 32;
    }

    /*
     * WARNING - void declaration
     */
    public void render(int a, int a2) {
        GuiStreamIndicator a3;
        if (a3.mc.getTwitchStream().isBroadcasting()) {
            GlStateManager.enableFog();
            int a4 = a3.mc.getTwitchStream().func_152920_A();
            if (a4 > 0) {
                void a5;
                String string = new StringBuilder().insert(0, "").append(a4).toString();
                int a6 = a3.mc.standardGalacticFontRenderer.getStringWidth(string);
                int a7 = 20;
                int a8 = a - a6 - 1;
                int a9 = a2 + 20 - 1;
                GuiStreamIndicator guiStreamIndicator = a3;
                int a10 = a2 + 20 + guiStreamIndicator.mc.standardGalacticFontRenderer.FONT_HEIGHT - 1;
                GlStateManager.enableRescaleNormal();
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer a11 = tessellator.getWorldRenderer();
                GlStateManager.color(0.0f, 0.0f, 0.0f, (0.65f + 0.35000002f * a3.field_152443_c) / 2.0f);
                WorldRenderer worldRenderer = a11;
                int n = a;
                WorldRenderer worldRenderer2 = a11;
                worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
                worldRenderer2.pos(a8, a10, 0.0).noColor();
                a11.pos(n, a10, 0.0).noColor();
                worldRenderer.pos(n, a9, 0.0).noColor();
                worldRenderer.pos(a8, a9, 0.0).noColor();
                tessellator.<clinit>();
                GlStateManager.disableNormalize();
                guiStreamIndicator.mc.standardGalacticFontRenderer.drawString((String)a5, a - a6, a2 + 20, 0xFFFFFF);
            }
            GuiStreamIndicator guiStreamIndicator = a3;
            int n = a;
            guiStreamIndicator.render(n, a2, a3.func_152440_b(), 0);
            guiStreamIndicator.render(n, a2, a3.func_152438_c(), 17);
        }
    }

    public void func_152439_a() {
        GuiStreamIndicator a;
        if (a.mc.getTwitchStream().isBroadcasting()) {
            GuiStreamIndicator guiStreamIndicator = a;
            guiStreamIndicator.field_152443_c += 0.025f * (float)a.field_152444_d;
            if (guiStreamIndicator.field_152443_c < 0.0f) {
                a.field_152444_d *= -1;
                a.field_152443_c = 0.0f;
                return;
            }
            if (a.field_152443_c > 1.0f) {
                a.field_152444_d *= -1;
                a.field_152443_c = 1.0f;
                return;
            }
        } else {
            a.field_152443_c = 1.0f;
            a.field_152444_d = 1;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void render(int a, int a2, int a3, int a4) {
        void a5;
        GuiStreamIndicator a6;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 0.65f + 0.35000002f * a6.field_152443_c);
        a6.mc.getTextureManager().deleteTexture(locationStreamIndicator);
        float a7 = 150.0f;
        float a8 = 0.0f;
        float a9 = (float)a3 * 0.015625f;
        float a10 = 1.0f;
        float a11 = (float)(a3 + 16) * 0.015625f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a5;
        int n = a;
        void v3 = a5;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a - 16 - a4, a2 + 16, a7).tex(a8, a11).noColor();
        a5.pos(n - a4, a2 + 16, a7).tex(a10, a11).noColor();
        v1.pos(n - a4, a2 + 0, a7).tex(a10, a9).noColor();
        v1.pos(a - 16 - a4, a2 + 0, a7).tex(a8, a9).noColor();
        tessellator.<clinit>();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }
}

