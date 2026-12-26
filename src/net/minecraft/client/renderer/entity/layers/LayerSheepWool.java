/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelSheep1;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.ResourceLocation;

public class LayerSheepWool
implements LayerRenderer {
    private final ModelSheep1 sheepModel;
    private final RenderSheep sheepRenderer;
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/sheep/sheep_fur.png");

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntitySheep a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (!a.getSheared() && !a.isInvisible()) {
            LayerSheepWool layerSheepWool;
            LayerSheepWool a9;
            a9.sheepRenderer.bindTexture(TEXTURE);
            if (a.shouldSetPosAfterLoading() && "jeb_".equals(a.getEntityString())) {
                void a10;
                int a11 = 25;
                int a12 = a.chunkCoordY / 25 + a.getPortalCooldown();
                int a13 = EnumDyeColor.values().length;
                int a14 = a12 % a13;
                int a15 = (a12 + 1) % a13;
                float a16 = ((float)(a.chunkCoordY % 25) + a4) / 25.0f;
                float[] a17 = EntitySheep.func_175513_a(EnumDyeColor.byMetadata(a14));
                float[] fArray = EntitySheep.func_175513_a(EnumDyeColor.byMetadata(a15));
                layerSheepWool = a9;
                GlStateManager.color(a17[0] * (1.0f - a16) + a10[0] * a16, a17[1] * (1.0f - a16) + a10[1] * a16, a17[2] * (1.0f - a16) + a10[2] * a16);
            } else {
                float[] a11 = EntitySheep.func_175513_a(a.getFleeceColor());
                layerSheepWool = a9;
                GlStateManager.color(a11[0], a11[1], a11[2]);
            }
            layerSheepWool.sheepModel.setModelAttributes(a9.sheepRenderer.getMainModel());
            LayerSheepWool layerSheepWool2 = a9;
            layerSheepWool2.sheepModel.setLivingAnimations(a, a2, a3, a4);
            layerSheepWool2.sheepModel.render(a, a2, a3, a5, a6, a7, a8);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }

    public LayerSheepWool(RenderSheep renderSheep) {
        LayerSheepWool a;
        LayerSheepWool layerSheepWool = a;
        a.sheepModel = new ModelSheep1();
        a.sheepRenderer = renderSheep;
    }
}

