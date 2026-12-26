/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.ResourceLocation;

public class LayerEnderDragonEyes
implements LayerRenderer {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png");
    private final RenderDragon dragonRenderer;

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityDragon entityDragon, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        LayerEnderDragonEyes a9;
        LayerEnderDragonEyes layerEnderDragonEyes = a9;
        layerEnderDragonEyes.dragonRenderer.bindTexture(TEXTURE);
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.blendFunc(1, 1);
        GlStateManager.disableAlpha();
        GlStateManager.bindTexture(514);
        int a10 = 61680;
        int a11 = 61680 % 65536;
        int a12 = a10 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a11 / 1.0f, (float)a12 / 1.0f);
        GlStateManager.enableColorLogic();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        layerEnderDragonEyes.dragonRenderer.getMainModel().render((Entity)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2);
        layerEnderDragonEyes.dragonRenderer.func_177105_a((EntityLiving)a8, (float)a);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.bindTexture(515);
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public LayerEnderDragonEyes(RenderDragon renderDragon) {
        LayerEnderDragonEyes a;
        a.dragonRenderer = renderDragon;
    }
}

