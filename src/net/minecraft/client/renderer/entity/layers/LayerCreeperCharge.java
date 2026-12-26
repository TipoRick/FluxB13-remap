/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.ResourceLocation;

public class LayerCreeperCharge
implements LayerRenderer {
    private final RenderCreeper creeperRenderer;
    private final ModelCreeper creeperModel;
    private static final ResourceLocation LIGHTNING_TEXTURE = new ResourceLocation("textures/entity/creeper/creeper_armor.png");

    public LayerCreeperCharge(RenderCreeper renderCreeper) {
        LayerCreeperCharge a;
        LayerCreeperCharge layerCreeperCharge = a;
        a.creeperModel = new ModelCreeper(2.0f);
        a.creeperRenderer = renderCreeper;
    }

    public void doRenderLayer(EntityCreeper a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.hasIgnited()) {
            LayerCreeperCharge a9;
            boolean a10 = a.isInvisible();
            GlStateManager.depthMask(!a10);
            LayerCreeperCharge layerCreeperCharge = a9;
            layerCreeperCharge.creeperRenderer.bindTexture(LIGHTNING_TEXTURE);
            GlStateManager.matrixMode(5890);
            GlStateManager.enablePolygonOffset();
            float a11 = (float)a.chunkCoordY + a4;
            GlStateManager.translate(a11 * 0.01f, a11 * 0.01f, 0.0f);
            GlStateManager.matrixMode(5888);
            GlStateManager.enableFog();
            GlStateManager.color(0.5f, 0.5f, 0.5f, 1.0f);
            GlStateManager.disableAlpha();
            GlStateManager.blendFunc(1, 1);
            LayerCreeperCharge layerCreeperCharge2 = a9;
            layerCreeperCharge.creeperModel.setModelAttributes(layerCreeperCharge2.creeperRenderer.getMainModel());
            layerCreeperCharge2.creeperModel.render(a, a2, a3, a5, a6, a7, a8);
            GlStateManager.matrixMode(5890);
            GlStateManager.enablePolygonOffset();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableColorLogic();
            GlStateManager.<clinit>();
            GlStateManager.depthMask(a10);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

