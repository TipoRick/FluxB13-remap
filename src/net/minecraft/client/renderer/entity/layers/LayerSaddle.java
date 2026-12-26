/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelPig;
import net.minecraft.client.renderer.entity.RenderPig;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.util.ResourceLocation;

public class LayerSaddle
implements LayerRenderer {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/pig/pig_saddle.png");
    private final ModelPig pigModel;
    private final RenderPig pigRenderer;

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public LayerSaddle(RenderPig renderPig) {
        LayerSaddle a;
        LayerSaddle layerSaddle = a;
        a.pigModel = new ModelPig(0.5f);
        a.pigRenderer = renderPig;
    }

    public void doRenderLayer(EntityPig a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.canBeSteered()) {
            LayerSaddle a9;
            LayerSaddle layerSaddle = a9;
            layerSaddle.pigRenderer.bindTexture(TEXTURE);
            LayerSaddle layerSaddle2 = a9;
            layerSaddle.pigModel.setModelAttributes(layerSaddle2.pigRenderer.getMainModel());
            layerSaddle2.pigModel.render(a, a2, a3, a5, a6, a7, a8);
        }
    }
}

