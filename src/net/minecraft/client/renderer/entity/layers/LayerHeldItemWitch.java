/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class LayerHeldItemWitch
implements LayerRenderer {
    private final RenderWitch witchRenderer;

    public LayerHeldItemWitch(RenderWitch renderWitch) {
        LayerHeldItemWitch a;
        a.witchRenderer = renderWitch;
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityWitch a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        ItemStack a9 = a.getHeldItem();
        if (a9 != null) {
            LayerHeldItemWitch a10;
            GlStateManager.color(1.0f, 1.0f, 1.0f);
            GlStateManager.disableRescaleNormal();
            if (a10.witchRenderer.getMainModel().isRiding) {
                GlStateManager.translate(0.0f, 0.625f, 0.0f);
                GlStateManager.clearColor(-20.0f, -1.0f, 0.0f, 0.0f);
                float a11 = 0.5f;
                GlStateManager.scale(0.5f, 0.5f, 0.5f);
            }
            ((ModelWitch)a10.witchRenderer.getMainModel()).leftVillagerLeg.compileDisplayList(0.0625f);
            GlStateManager.translate(-0.0625f, 0.53125f, 0.21875f);
            Item a12 = a9.getItem();
            Minecraft a13 = Minecraft.getMinecraft();
            if (a12 instanceof ItemBlock && a13.getBlockRendererDispatcher().isRenderTypeChest(Block.getBlockFromItem(a12), a9.getMetadata())) {
                void a14;
                GlStateManager.translate(0.0f, 0.0625f, -0.25f);
                GlStateManager.clearColor(30.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(-5.0f, 0.0f, 1.0f, 0.0f);
                float f = 0.375f;
                void v0 = a14;
                GlStateManager.scale((float)v0, -0.375f, (float)v0);
            } else if (a12 == Items.bow) {
                float a14;
                GlStateManager.translate(0.0f, 0.125f, -0.125f);
                GlStateManager.clearColor(-45.0f, 0.0f, 1.0f, 0.0f);
                float f = a14 = 0.625f;
                GlStateManager.scale(f, -0.625f, f);
                GlStateManager.clearColor(-100.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(-20.0f, 0.0f, 1.0f, 0.0f);
            } else if (a12.hasContainerItem()) {
                float a15;
                if (a12.canItemEditBlocks()) {
                    GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
                    GlStateManager.translate(0.0f, -0.0625f, 0.0f);
                }
                a10.witchRenderer.transformHeldFull3DItemLayer();
                GlStateManager.translate(0.0625f, -0.125f, 0.0f);
                float f = a15 = 0.625f;
                GlStateManager.scale(f, -0.625f, f);
                GlStateManager.clearColor(0.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(0.0f, 0.0f, 1.0f, 0.0f);
            } else {
                GlStateManager.translate(0.1875f, 0.1875f, 0.0f);
                float a16 = 0.875f;
                GlStateManager.scale(0.875f, 0.875f, 0.875f);
                GlStateManager.clearColor(-20.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.clearColor(-60.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(-30.0f, 0.0f, 0.0f, 1.0f);
            }
            GlStateManager.clearColor(-15.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(40.0f, 0.0f, 0.0f, 1.0f);
            a13.getItemRenderer().renderItem(a, a9, ItemCameraTransforms$TransformType.NONE);
            GlStateManager.pushMatrix();
        }
    }
}

