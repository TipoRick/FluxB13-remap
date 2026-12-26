/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.util.ResourceLocation;

public class LayerSpiderEyes
implements LayerRenderer {
    private final RenderSpider spiderRenderer;
    private static final ResourceLocation SPIDER_EYES = new ResourceLocation("textures/entity/spider_eyes.png");

    public LayerSpiderEyes(RenderSpider renderSpider) {
        LayerSpiderEyes a;
        a.spiderRenderer = renderSpider;
    }

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntitySpider entitySpider, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        LayerSpiderEyes a9;
        a9.spiderRenderer.bindTexture(SPIDER_EYES);
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.blendFunc(1, 1);
        if (entitySpider.isInvisible()) {
            GlStateManager.depthMask(false);
        } else {
            GlStateManager.depthMask(true);
        }
        int a10 = 61680;
        int a11 = 61680 % 65536;
        int a12 = a10 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a11 / 1.0f, (float)a12 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        LayerSpiderEyes layerSpiderEyes = a9;
        layerSpiderEyes.spiderRenderer.getMainModel().render((Entity)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2);
        a10 = a8.getBrightnessForRender((float)a);
        a11 = a10 % 65536;
        a12 = a10 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a11 / 1.0f, (float)a12 / 1.0f);
        layerSpiderEyes.spiderRenderer.func_177105_a((EntityLiving)a8, (float)a);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

