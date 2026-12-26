/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.monster.EntityEnderman;

public class LayerHeldBlock
implements LayerRenderer {
    private final RenderEnderman endermanRenderer;

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public void doRenderLayer(EntityEnderman a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        IBlockState a9 = a.getHeldBlockState();
        if (a9.getBlock().getMaterial() != Material.clay) {
            LayerHeldBlock a10;
            BlockRendererDispatcher a11 = Minecraft.getMinecraft().getBlockRendererDispatcher();
            GlStateManager.enableAlpha();
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, 0.6875f, -0.75f);
            GlStateManager.clearColor(20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.25f, 0.1875f, 0.25f);
            float a12 = 0.5f;
            GlStateManager.scale(-0.5f, -a12, a12);
            int a13 = a.getBrightnessForRender(a4);
            int a14 = a13 % 65536;
            int a15 = a13 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a14 / 1.0f, (float)a15 / 1.0f);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            a10.endermanRenderer.bindTexture(TextureMap.locationBlocksTexture);
            a11.renderBlockBrightness(a9, 1.0f);
            GlStateManager.pushMatrix();
            GlStateManager.enableCull();
        }
    }

    public LayerHeldBlock(RenderEnderman renderEnderman) {
        LayerHeldBlock a;
        a.endermanRenderer = renderEnderman;
    }
}

