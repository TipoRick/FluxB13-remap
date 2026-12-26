/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityPainting$EnumArt;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderPainting
extends Render {
    private static final ResourceLocation KRISTOFFER_PAINTING_TEXTURE = new ResourceLocation("textures/painting/paintings_kristoffer_zetterstrand.png");

    public ResourceLocation getEntityTexture(EntityPainting a) {
        return KRISTOFFER_PAINTING_TEXTURE;
    }

    public RenderPainting(RenderManager a) {
        super(a);
        RenderPainting a2;
    }

    /*
     * WARNING - void declaration
     */
    private void renderPainting(EntityPainting a, int a2, int a3, int a4, int a5) {
        int a6;
        float a7 = (float)(-a2) / 2.0f;
        float a8 = (float)(-a3) / 2.0f;
        float a9 = 0.5f;
        float a10 = 0.75f;
        float a11 = 0.8125f;
        float a12 = 0.0f;
        float a13 = 0.0625f;
        float a14 = 0.75f;
        float a15 = 0.8125f;
        float a16 = 0.001953125f;
        float a17 = 0.001953125f;
        float a18 = 0.7519531f;
        float a19 = 0.7519531f;
        float a20 = 0.0f;
        float a21 = 0.0625f;
        int n = a6 = 0;
        while (true) {
            int a22;
            if (n >= a2 / 16) break;
            int n2 = a22 = 0;
            while (true) {
                void a23;
                void a24;
                RenderPainting a25;
                if (n2 >= a3 / 16) break;
                float a26 = a7 + (float)((a6 + 1) * 16);
                float a27 = a7 + (float)(a6 * 16);
                float a28 = a8 + (float)((a22 + 1) * 16);
                float f = a8 + (float)(a22 * 16);
                a25.setLightmap(a, (a26 + a27) / 2.0f, (a28 + a24) / 2.0f);
                float a29 = (float)(a4 + a2 - a6 * 16) / 256.0f;
                float a30 = (float)(a4 + a2 - (a6 + 1) * 16) / 256.0f;
                float a31 = (float)(a5 + a3 - a22 * 16) / 256.0f;
                float a32 = (float)(a5 + a3 - (a22 + 1) * 16) / 256.0f;
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                void v3 = a23;
                float f2 = a27;
                void v5 = a23;
                float f3 = a26;
                void v7 = a23;
                float f4 = a26;
                void v9 = a23;
                void v10 = a23;
                void v11 = a23;
                void v12 = a23;
                void v13 = a23;
                void v14 = a23;
                void v15 = a23;
                void v16 = a23;
                v16.begin(7, DefaultVertexFormats.ITEM);
                v16.pos(a26, (double)a24, -a9).tex(a30, a31).normal(0.0f, 0.0f, -1.0f).noColor();
                v15.pos(a27, (double)a24, -a9).tex(a29, a31).normal(0.0f, 0.0f, -1.0f).noColor();
                v15.pos(a27, a28, -a9).tex(a29, a32).normal(0.0f, 0.0f, -1.0f).noColor();
                v14.pos(a26, a28, -a9).tex(a30, a32).normal(0.0f, 0.0f, -1.0f).noColor();
                v14.pos(a26, a28, a9).tex(a10, a12).normal(0.0f, 0.0f, 1.0f).noColor();
                v13.pos(a27, a28, a9).tex(a11, a12).normal(0.0f, 0.0f, 1.0f).noColor();
                v13.pos(a27, (double)a24, a9).tex(a11, a13).normal(0.0f, 0.0f, 1.0f).noColor();
                v12.pos(a26, (double)a24, a9).tex(a10, a13).normal(0.0f, 0.0f, 1.0f).noColor();
                v12.pos(a26, a28, -a9).tex(a14, a16).normal(0.0f, 1.0f, 0.0f).noColor();
                v11.pos(a27, a28, -a9).tex(a15, a16).normal(0.0f, 1.0f, 0.0f).noColor();
                v11.pos(a27, a28, a9).tex(a15, a17).normal(0.0f, 1.0f, 0.0f).noColor();
                v10.pos(a26, a28, a9).tex(a14, a17).normal(0.0f, 1.0f, 0.0f).noColor();
                v10.pos(a26, (double)a24, a9).tex(a14, a16).normal(0.0f, -1.0f, 0.0f).noColor();
                v9.pos(a27, (double)a24, a9).tex(a15, a16).normal(0.0f, -1.0f, 0.0f).noColor();
                v9.pos(a27, (double)a24, -a9).tex(a15, a17).normal(0.0f, -1.0f, 0.0f).noColor();
                a23.pos(f4, (double)a24, -a9).tex(a14, a17).normal(0.0f, -1.0f, 0.0f).noColor();
                v7.pos(f4, a28, a9).tex(a19, a20).normal(-1.0f, 0.0f, 0.0f).noColor();
                v7.pos(a26, (double)a24, a9).tex(a19, a21).normal(-1.0f, 0.0f, 0.0f).noColor();
                a23.pos(f3, (double)a24, -a9).tex(a18, a21).normal(-1.0f, 0.0f, 0.0f).noColor();
                v5.pos(f3, a28, -a9).tex(a18, a20).normal(-1.0f, 0.0f, 0.0f).noColor();
                v5.pos(a27, a28, -a9).tex(a19, a20).normal(1.0f, 0.0f, 0.0f).noColor();
                a23.pos(f2, (double)a24, -a9).tex(a19, a21).normal(1.0f, 0.0f, 0.0f).noColor();
                v3.pos(f2, (double)a24, a9).tex(a18, a21).normal(1.0f, 0.0f, 0.0f).noColor();
                v3.pos(a27, a28, a9).tex(a18, a20).normal(1.0f, 0.0f, 0.0f).noColor();
                tessellator.<clinit>();
                n2 = ++a22;
            }
            n = ++a6;
        }
    }

    public void doRender(EntityPainting a, double a2, double a3, double a4, float a5, float a6) {
        RenderPainting a7;
        GlStateManager.disableRescaleNormal();
        GlStateManager.scale(a2, a3, a4);
        GlStateManager.clearColor(180.0f - a5, 0.0f, 1.0f, 0.0f);
        GlStateManager.enableAlpha();
        a7.canRenderName(a);
        EntityPainting$EnumArt a8 = a.art;
        GlStateManager.scale(0.0625f, 0.0625f, 0.0625f);
        EntityPainting$EnumArt entityPainting$EnumArt = a8;
        EntityPainting$EnumArt entityPainting$EnumArt2 = a8;
        a7.renderPainting(a, entityPainting$EnumArt.sizeY, entityPainting$EnumArt.offsetX, entityPainting$EnumArt2.sizeX, entityPainting$EnumArt2.offsetY);
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }

    private void setLightmap(EntityPainting a, float a2, float a3) {
        RenderPainting a4;
        EntityPainting entityPainting = a;
        int a5 = MathHelper.floor_double(entityPainting.lastTickPosX);
        int a6 = MathHelper.floor_double(entityPainting.motionY + (double)(a3 / 16.0f));
        int a7 = MathHelper.floor_double(entityPainting.posZ);
        EnumFacing a8 = entityPainting.facingDirection;
        if (a8 == EnumFacing.WEST) {
            a5 = MathHelper.floor_double(a.lastTickPosX + (double)(a2 / 16.0f));
        }
        if (a8 == EnumFacing.UP) {
            a7 = MathHelper.floor_double(a.posZ - (double)(a2 / 16.0f));
        }
        if (a8 == EnumFacing.NORTH) {
            a5 = MathHelper.floor_double(a.lastTickPosX - (double)(a2 / 16.0f));
        }
        if (a8 == EnumFacing.EAST) {
            a7 = MathHelper.floor_double(a.posZ + (double)(a2 / 16.0f));
        }
        int a9 = a4.renderManager.worldObj.getCombinedLight(new BlockPos(a5, a6, a7), 0);
        int a10 = a9 % 65536;
        int a11 = a9 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, a10, a11);
        GlStateManager.color(1.0f, 1.0f, 1.0f);
    }
}

