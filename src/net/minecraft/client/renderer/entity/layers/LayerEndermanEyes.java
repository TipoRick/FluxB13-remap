/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.ResourceLocation;

public class LayerEndermanEyes
implements LayerRenderer {
    private static final ResourceLocation field_177203_a = new ResourceLocation("textures/entity/enderman/enderman_eyes.png");
    private final RenderEnderman endermanRenderer;

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityEnderman entityEnderman, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        LayerEndermanEyes a9;
        a9.endermanRenderer.bindTexture(field_177203_a);
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.blendFunc(1, 1);
        GlStateManager.disableAlpha();
        GlStateManager.depthMask(!entityEnderman.isInvisible());
        int a10 = 61680;
        int a11 = 61680 % 65536;
        int a12 = a10 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a11 / 1.0f, (float)a12 / 1.0f);
        GlStateManager.enableColorLogic();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        LayerEndermanEyes layerEndermanEyes = a9;
        layerEndermanEyes.endermanRenderer.getMainModel().render((Entity)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2);
        layerEndermanEyes.endermanRenderer.func_177105_a((EntityLiving)a8, (float)a);
        GlStateManager.depthMask(true);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
    }

    public LayerEndermanEyes(RenderEnderman renderEnderman) {
        LayerEndermanEyes a;
        a.endermanRenderer = renderEnderman;
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

