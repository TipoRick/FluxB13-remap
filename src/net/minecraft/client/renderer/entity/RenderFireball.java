/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;

public class RenderFireball
extends Render {
    private float scale;

    public void doRender(EntityFireball a, double a2, double a3, double a4, float a5, float a6) {
        RenderFireball a7;
        GlStateManager.disableRescaleNormal();
        a7.canRenderName(a);
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        GlStateManager.enableAlpha();
        RenderFireball renderFireball = a7;
        RenderFireball renderFireball2 = a7;
        GlStateManager.scale(renderFireball.scale, renderFireball2.scale, a7.scale);
        TextureAtlasSprite a8 = Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(Items.iron_door);
        Tessellator a9 = Tessellator.getInstance();
        WorldRenderer a10 = a9.getWorldRenderer();
        TextureAtlasSprite textureAtlasSprite = a8;
        float a11 = textureAtlasSprite.getMinU();
        float a12 = textureAtlasSprite.getMaxV();
        float a13 = textureAtlasSprite.getMinV();
        float a14 = textureAtlasSprite.getMaxU();
        float a15 = 1.0f;
        float a16 = 0.5f;
        float a17 = 0.25f;
        GlStateManager.clearColor(180.0f - a7.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-renderFireball.renderManager.playerViewY, 1.0f, 0.0f, 0.0f);
        WorldRenderer worldRenderer = a10;
        WorldRenderer worldRenderer2 = a10;
        a10.begin(7, DefaultVertexFormats.ITEM);
        worldRenderer2.pos(-0.5, -0.25, 0.0).tex(a11, a14).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer2.pos(0.5, -0.25, 0.0).tex(a12, a14).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer.pos(0.5, 0.75, 0.0).tex(a12, a13).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer.pos(-0.5, 0.75, 0.0).tex(a11, a13).normal(0.0f, 1.0f, 0.0f).noColor();
        a9.<clinit>();
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    /*
     * WARNING - void declaration
     */
    public RenderFireball(RenderManager renderManager, float f) {
        super((RenderManager)a);
        void a;
        RenderFireball a2;
        a2.scale = f;
    }

    public ResourceLocation getEntityTexture(EntityFireball a) {
        return TextureMap.locationBlocksTexture;
    }
}

