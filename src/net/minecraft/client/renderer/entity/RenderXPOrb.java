/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderXPOrb
extends Render {
    private static final ResourceLocation experienceOrbTextures = new ResourceLocation("textures/entity/experience_orb.png");

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityXPOrb a, double a2, double a3, double a4, float a5, float a6) {
        void a7;
        RenderXPOrb a8;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        a8.canRenderName(a);
        EntityXPOrb entityXPOrb = a;
        int a9 = entityXPOrb.getXpValue();
        float a10 = (float)(a9 % 4 * 16 + 0) / 64.0f;
        float a11 = (float)(a9 % 4 * 16 + 16) / 64.0f;
        float a12 = (float)(a9 / 4 * 16 + 0) / 64.0f;
        float a13 = (float)(a9 / 4 * 16 + 16) / 64.0f;
        float a14 = 1.0f;
        float a15 = 0.5f;
        float a16 = 0.25f;
        int a17 = entityXPOrb.getBrightnessForRender(a6);
        int a18 = a17 % 65536;
        int a19 = a17 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a18 / 1.0f, (float)a19 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float a20 = 255.0f;
        float a21 = ((float)entityXPOrb.xpOrbAge + a6) / 2.0f;
        a19 = (int)((MathHelper.cos(a21 + 0.0f) + 1.0f) * 0.5f * 255.0f);
        int a22 = 255;
        int a23 = (int)((MathHelper.cos(a21 + 4.1887903f) + 1.0f) * 0.1f * 255.0f);
        GlStateManager.clearColor(180.0f - a8.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
        RenderXPOrb renderXPOrb = a8;
        GlStateManager.clearColor(-renderXPOrb.renderManager.playerViewY, 1.0f, 0.0f, 0.0f);
        float a24 = 0.3f;
        GlStateManager.scale(0.3f, 0.3f, 0.3f);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v3 = a7;
        float f = a14;
        void v5 = a7;
        v5.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        v5.pos(0.0f - a15, 0.0f - a16, 0.0).tex(a10, a13).color(a19, 255, a23, 128).normal(0.0f, 1.0f, 0.0f).noColor();
        a7.pos(f - a15, 0.0f - a16, 0.0).tex(a11, a13).color(a19, 255, a23, 128).normal(0.0f, 1.0f, 0.0f).noColor();
        v3.pos(f - a15, 1.0f - a16, 0.0).tex(a11, a12).color(a19, 255, a23, 128).normal(0.0f, 1.0f, 0.0f).noColor();
        v3.pos(0.0f - a15, 1.0f - a16, 0.0).tex(a10, a12).color(a19, 255, a23, 128).normal(0.0f, 1.0f, 0.0f).noColor();
        tessellator.<clinit>();
        GlStateManager.<clinit>();
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    /*
     * WARNING - void declaration
     */
    public RenderXPOrb(RenderManager renderManager) {
        void a;
        RenderXPOrb a2;
        RenderXPOrb renderXPOrb = a2;
        super((RenderManager)a);
        renderXPOrb.experienceOrbTextures = (ResourceLocation)0.15f;
        renderXPOrb.shadowSize = 0.75f;
    }

    public ResourceLocation getEntityTexture(EntityXPOrb a) {
        return experienceOrbTextures;
    }
}

