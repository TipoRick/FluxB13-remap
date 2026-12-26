/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class LayerHeldItem
implements LayerRenderer {
    private final RendererLivingEntity livingEntityRenderer;

    public LayerHeldItem(RendererLivingEntity rendererLivingEntity) {
        LayerHeldItem a;
        a.livingEntityRenderer = rendererLivingEntity;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doRenderLayer(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        ItemStack a9 = a.getHeldItem();
        if (a9 != null) {
            LayerHeldItem a10;
            GlStateManager.disableRescaleNormal();
            if (a10.livingEntityRenderer.getMainModel().isRiding) {
                void a11;
                float f = 0.5f;
                GlStateManager.translate(0.0f, 0.625f, 0.0f);
                GlStateManager.clearColor(-20.0f, -1.0f, 0.0f, 0.0f);
                void v0 = a11;
                GlStateManager.scale((float)v0, (float)v0, (float)v0);
            }
            ((ModelBiped)a10.livingEntityRenderer.getMainModel())(0.0625f);
            GlStateManager.translate(-0.0625f, 0.4375f, 0.0625f);
            if (a instanceof EntityPlayer && ((EntityPlayer)a).fishEntity != null) {
                a9 = new ItemStack(Items.fishing_rod, 0);
            }
            Item a12 = a9.getItem();
            Minecraft a13 = Minecraft.getMinecraft();
            if (a12 instanceof ItemBlock) {
                if (Block.getBlockFromItem(a12).getLightValue() == 2) {
                    GlStateManager.translate(0.0f, 0.1875f, -0.3125f);
                    GlStateManager.clearColor(20.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
                    float a14 = 0.375f;
                    GlStateManager.scale(-0.375f, -a14, a14);
                }
            }
            if (a.isSilent()) {
                GlStateManager.translate(0.0f, 0.203125f, 0.0f);
            }
            a13.getItemRenderer().renderItem(a, a9, ItemCameraTransforms$TransformType.NONE);
            GlStateManager.pushMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

