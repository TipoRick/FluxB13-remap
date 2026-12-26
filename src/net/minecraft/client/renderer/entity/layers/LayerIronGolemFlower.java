/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.init.Blocks;

public class LayerIronGolemFlower
implements LayerRenderer {
    private final RenderIronGolem ironGolemRenderer;

    public LayerIronGolemFlower(RenderIronGolem renderIronGolem) {
        LayerIronGolemFlower a;
        a.ironGolemRenderer = renderIronGolem;
    }

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityIronGolem a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.getHoldRoseTick() != 0) {
            void a9;
            LayerIronGolemFlower a10;
            BlockRendererDispatcher a11 = Minecraft.getMinecraft().getBlockRendererDispatcher();
            GlStateManager.enableAlpha();
            GlStateManager.disableRescaleNormal();
            GlStateManager.clearColor(5.0f + 180.0f * ((ModelIronGolem)a10.ironGolemRenderer.getMainModel()).ironGolemBody.offsetY / (float)Math.PI, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.translate(-0.9375f, -0.625f, -0.9375f);
            float f = 0.5f;
            void v0 = a9;
            GlStateManager.scale((float)v0, -0.5f, (float)v0);
            int a12 = a.getBrightnessForRender(a4);
            int a13 = a12 % 65536;
            int a14 = a12 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a13 / 1.0f, (float)a14 / 1.0f);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            a10.ironGolemRenderer.bindTexture(TextureMap.locationBlocksTexture);
            a11.renderBlockBrightness(Blocks.red_flower.getDefaultState(), 1.0f);
            GlStateManager.pushMatrix();
            GlStateManager.enableCull();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

