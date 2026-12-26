/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RenderSnowball
extends Render {
    public final Item field_177084_a;
    private final RenderItem field_177083_e;

    @Override
    public ResourceLocation getEntityTexture(Entity a) {
        return TextureMap.locationBlocksTexture;
    }

    @Override
    public void doRender(Entity a, double a2, double a3, double a4, float a5, float a6) {
        RenderSnowball a7;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        GlStateManager.enableAlpha();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        RenderSnowball renderSnowball = a7;
        GlStateManager.clearColor(-renderSnowball.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(renderSnowball.renderManager.playerViewY, 1.0f, 0.0f, 0.0f);
        renderSnowball.bindTexture(TextureMap.locationBlocksTexture);
        renderSnowball.field_177083_e.renderItem(a7.func_177082_d(a), ItemCameraTransforms$TransformType.FIXED);
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    public ItemStack func_177082_d(Entity a) {
        RenderSnowball a2;
        return new ItemStack(a2.field_177084_a, 1, 0);
    }

    /*
     * WARNING - void declaration
     */
    public RenderSnowball(RenderManager renderManager, Item item, RenderItem renderItem) {
        void a;
        void a2;
        RenderSnowball a3;
        RenderSnowball renderSnowball = a3;
        super((RenderManager)a2);
        renderSnowball.field_177084_a = a;
        renderSnowball.field_177083_e = renderItem;
    }
}

