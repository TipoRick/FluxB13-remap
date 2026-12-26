/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelWither;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderWither;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class LayerWitherAura
implements LayerRenderer {
    private static final ResourceLocation WITHER_ARMOR = new ResourceLocation("textures/entity/wither/wither_armor.png");
    private final RenderWither witherRenderer;
    private final ModelWither witherModel;

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public void doRenderLayer(EntityWither a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.isArmored()) {
            LayerWitherAura a9;
            GlStateManager.depthMask(!a.isInvisible());
            LayerWitherAura layerWitherAura = a9;
            layerWitherAura.witherRenderer.bindTexture(WITHER_ARMOR);
            GlStateManager.matrixMode(5890);
            GlStateManager.enablePolygonOffset();
            float a10 = (float)a.chunkCoordY + a4;
            float a11 = MathHelper.sqrt_float(a10 * 0.02f) * 3.0f;
            float a12 = a10 * 0.01f;
            GlStateManager.translate(a11, a12, 0.0f);
            GlStateManager.matrixMode(5888);
            GlStateManager.enableFog();
            GlStateManager.color(0.5f, 0.5f, 0.5f, 1.0f);
            GlStateManager.disableAlpha();
            GlStateManager.blendFunc(1, 1);
            layerWitherAura.witherModel.setLivingAnimations(a, a2, a3, a4);
            LayerWitherAura layerWitherAura2 = a9;
            layerWitherAura.witherModel.setModelAttributes(layerWitherAura2.witherRenderer.getMainModel());
            layerWitherAura2.witherModel.render(a, a2, a3, a5, a6, a7, a8);
            GlStateManager.matrixMode(5890);
            GlStateManager.enablePolygonOffset();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableColorLogic();
            GlStateManager.<clinit>();
        }
    }

    public LayerWitherAura(RenderWither renderWither) {
        LayerWitherAura a;
        LayerWitherAura layerWitherAura = a;
        a.witherModel = new ModelWither(0.5f);
        a.witherRenderer = renderWither;
    }
}

