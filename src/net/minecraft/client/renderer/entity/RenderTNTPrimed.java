/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderTNTPrimed
extends Render {
    public void doRender(EntityTNTPrimed a, double a2, double a3, double a4, float a5, float a6) {
        RenderTNTPrimed a7;
        float a8;
        BlockRendererDispatcher a9 = Minecraft.getMinecraft().getBlockRendererDispatcher();
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3 + 0.5f, (float)a4);
        if ((float)a.fuse - a6 + 1.0f < 10.0f) {
            a8 = 1.0f - ((float)a.fuse - a6 + 1.0f) / 10.0f;
            a8 = MathHelper.clamp_float(a8, 0.0f, 1.0f);
            a8 *= a8;
            a8 *= a8;
            float f = 1.0f + a8 * 0.3f;
            GlStateManager.scale(f, f, f);
        }
        a8 = (1.0f - ((float)a.fuse - a6 + 1.0f) / 100.0f) * 0.8f;
        EntityTNTPrimed entityTNTPrimed = a;
        a7.canRenderName(entityTNTPrimed);
        GlStateManager.translate(-0.5f, -0.5f, 0.5f);
        a9.renderBlockBrightness(Blocks.air.getDefaultState(), a.getBrightness(a6));
        GlStateManager.translate(0.0f, 0.0f, 1.0f);
        if (entityTNTPrimed.fuse / 5 % 2 == 0) {
            GlStateManager.enableRescaleNormal();
            GlStateManager.disableAlpha();
            GlStateManager.enableFog();
            GlStateManager.blendFunc(770, 772);
            GlStateManager.color(1.0f, 1.0f, 1.0f, a8);
            GlStateManager.doPolygonOffset(-3.0f, -3.0f);
            GlStateManager.pushAttrib();
            a9.renderBlockBrightness(Blocks.air.getDefaultState(), 1.0f);
            GlStateManager.doPolygonOffset(0.0f, 0.0f);
            GlStateManager.loadIdentity();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.<clinit>();
            GlStateManager.enableColorLogic();
            GlStateManager.disableNormalize();
        }
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    public ResourceLocation getEntityTexture(EntityTNTPrimed a) {
        return TextureMap.locationBlocksTexture;
    }

    /*
     * WARNING - void declaration
     */
    public RenderTNTPrimed(RenderManager renderManager) {
        super((RenderManager)a);
        void a;
        RenderTNTPrimed a2;
        a2.shadowOpaque = 0.5f;
    }
}

