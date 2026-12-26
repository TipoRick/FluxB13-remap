/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderMooshroom;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.init.Blocks;

public class LayerMooshroomMushroom
implements LayerRenderer {
    private final RenderMooshroom mooshroomRenderer;

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityMooshroom a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (!a.isChild() && !a.isInvisible()) {
            void a9;
            LayerMooshroomMushroom a10;
            BlockRendererDispatcher blockRendererDispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
            LayerMooshroomMushroom layerMooshroomMushroom = a10;
            layerMooshroomMushroom.mooshroomRenderer.bindTexture(TextureMap.locationBlocksTexture);
            GlStateManager.disableFog();
            GlStateManager.callList(1028);
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(1.0f, -1.0f, 1.0f);
            GlStateManager.translate(0.2f, 0.35f, 0.5f);
            GlStateManager.clearColor(42.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(-0.5f, -0.5f, 0.5f);
            a9.renderBlockBrightness(Blocks.brown_mushroom.getDefaultState(), 1.0f);
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.1f, 0.0f, -0.6f);
            GlStateManager.clearColor(42.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(-0.5f, -0.5f, 0.5f);
            blockRendererDispatcher.renderBlockBrightness(Blocks.brown_mushroom.getDefaultState(), 1.0f);
            GlStateManager.pushMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            ((ModelQuadruped)layerMooshroomMushroom.mooshroomRenderer.getMainModel()).leg3.compileDisplayList(0.0625f);
            GlStateManager.scale(1.0f, -1.0f, 1.0f);
            GlStateManager.translate(0.0f, 0.7f, -0.2f);
            GlStateManager.clearColor(12.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(-0.5f, -0.5f, 0.5f);
            a9.renderBlockBrightness(Blocks.brown_mushroom.getDefaultState(), 1.0f);
            GlStateManager.pushMatrix();
            GlStateManager.callList(1029);
            GlStateManager.enableDepth();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }

    public LayerMooshroomMushroom(RenderMooshroom renderMooshroom) {
        LayerMooshroomMushroom a;
        a.mooshroomRenderer = renderMooshroom;
    }
}

