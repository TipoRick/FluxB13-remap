/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.monster.EntitySlime;

public class LayerSlimeGel
implements LayerRenderer {
    private final RenderSlime slimeRenderer;
    private final ModelBase slimeModel;

    public LayerSlimeGel(RenderSlime renderSlime) {
        LayerSlimeGel a;
        LayerSlimeGel layerSlimeGel = a;
        a.slimeModel = new ModelSlime(0);
        a.slimeRenderer = renderSlime;
    }

    public void doRenderLayer(EntitySlime a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (!a.isInvisible()) {
            LayerSlimeGel a9;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.popAttrib();
            GlStateManager.enableFog();
            GlStateManager.blendFunc(770, 771);
            LayerSlimeGel layerSlimeGel = a9;
            a9.slimeModel.setModelAttributes(layerSlimeGel.slimeRenderer.getMainModel());
            layerSlimeGel.slimeModel.render(a, a2, a3, a5, a6, a7, a8);
            GlStateManager.<clinit>();
            GlStateManager.popMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}

