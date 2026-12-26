/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class RenderFallingBlock
extends Render {
    /*
     * WARNING - void declaration
     */
    public RenderFallingBlock(RenderManager renderManager) {
        super((RenderManager)a);
        void a;
        RenderFallingBlock a2;
        a2.shadowOpaque = 0.5f;
    }

    public ResourceLocation getEntityTexture(EntityFallingBlock a) {
        return TextureMap.locationBlocksTexture;
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityFallingBlock a, double a2, double a3, double a4, float a5, float a6) {
        if (a.getBlock() != null) {
            RenderFallingBlock a7;
            a7.bindTexture(TextureMap.locationBlocksTexture);
            IBlockState a8 = a.getBlock();
            Block a9 = a8.getBlock();
            EntityFallingBlock entityFallingBlock = a;
            BlockPos a10 = new BlockPos(entityFallingBlock);
            World a11 = entityFallingBlock.getWorldObj();
            if (a8 != a11.getBlockState(a10)) {
                if (a9.getLightValue() != -1) {
                    if (a9.getLightValue() == 3) {
                        void a12;
                        GlStateManager.disableRescaleNormal();
                        GlStateManager.translate((float)a2, (float)a3, (float)a4);
                        GlStateManager.disableAlpha();
                        Tessellator a13 = Tessellator.getInstance();
                        WorldRenderer worldRenderer = a13.getWorldRenderer();
                        BlockPos blockPos = a10;
                        void v2 = a12;
                        v2.begin(7, DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
                        int a14 = a10.getY();
                        int a15 = blockPos.getX();
                        int a16 = blockPos.getZ();
                        v2.putPosition((float)(-a14) - 0.5f, -a15, (float)(-a16) - 0.5f);
                        BlockRendererDispatcher a17 = Minecraft.getMinecraft().getBlockRendererDispatcher();
                        IBakedModel a18 = a17.getModelFromBlockState(a8, a11, null);
                        a17.getBlockModelRenderer().renderModel(a11, a18, a8, a10, (WorldRenderer)a12, false);
                        a12.putPosition(0.0, 0.0, 0.0);
                        a13.<clinit>();
                        GlStateManager.enableColorLogic();
                        GlStateManager.pushMatrix();
                        super.doRender(a, a2, a3, a4, a5, a6);
                    }
                }
            }
        }
    }
}

