/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.ResourceLocation;

public class LayerWolfCollar
implements LayerRenderer {
    private static final ResourceLocation WOLF_COLLAR = new ResourceLocation("textures/entity/wolf/wolf_collar.png");
    private final RenderWolf wolfRenderer;

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }

    public LayerWolfCollar(RenderWolf renderWolf) {
        LayerWolfCollar a;
        a.wolfRenderer = renderWolf;
    }

    public void doRenderLayer(EntityWolf a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.isTamed() && !a.isInvisible()) {
            LayerWolfCollar a9;
            LayerWolfCollar layerWolfCollar = a9;
            layerWolfCollar.wolfRenderer.bindTexture(WOLF_COLLAR);
            float[] a10 = EntitySheep.func_175513_a(EnumDyeColor.byMetadata(a.getCollarColor().getMetadata()));
            GlStateManager.color(a10[0], a10[1], a10[2]);
            layerWolfCollar.wolfRenderer.getMainModel().render(a, a2, a3, a5, a6, a7, a8);
        }
    }
}

