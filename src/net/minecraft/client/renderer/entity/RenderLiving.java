/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;

public abstract class RenderLiving
extends RendererLivingEntity {
    /*
     * WARNING - void declaration
     */
    public void doRender(EntityLiving a, double a2, double a3, double a4, float a5, float a6) {
        Entity a7 = a.getLeashedToEntity();
        if (a7 != null) {
            float a8;
            float a9;
            float a10;
            float a11;
            int a12;
            void a13;
            RenderLiving a14;
            a3 -= (1.6 - (double)a.width) * 0.5;
            Tessellator a15 = Tessellator.getInstance();
            WorldRenderer a16 = a15.getWorldRenderer();
            Entity entity = a7;
            double a17 = a14.interpolateValue(a7.prevRotationYaw, a7.prevDistanceWalkedModified, a6 * 0.5f) * 0.01745329238474369;
            double a18 = a14.interpolateValue(entity.entityCollisionReduction, a7.stepHeight, a6 * 0.5f) * 0.01745329238474369;
            double a19 = Math.cos(a17);
            double a20 = Math.sin(a17);
            double a21 = Math.sin(a18);
            if (entity instanceof EntityHanging) {
                a19 = 0.0;
                a20 = 0.0;
                a21 = -1.0;
            }
            double d = Math.cos(a18);
            RenderLiving renderLiving = a14;
            EntityLiving entityLiving = a;
            RenderLiving renderLiving2 = a14;
            Entity entity2 = a7;
            double a22 = a14.interpolateValue(a7.posX, a7.lastTickPosX, a6) - a19 * 0.7 - a20 * 0.5 * a13;
            double a23 = a14.interpolateValue(entity2.entityRiderPitchDelta + (double)a7.getEyeHeight() * 0.7, a7.motionY + (double)a7.getEyeHeight() * 0.7, a6) - a21 * 0.5 - 0.25;
            double a24 = renderLiving2.interpolateValue(entity2.entityRiderYawDelta, a7.posZ, a6) - a20 * 0.7 + a19 * 0.5 * a13;
            double a25 = renderLiving2.interpolateValue((double)a.tasks, a.cameraPitch, a6) * 0.01745329238474369 + 1.5707963267948966;
            a19 = Math.cos(a25) * (double)a.senses * 0.4;
            a20 = Math.sin(a25) * (double)a.senses * 0.4;
            double a26 = a14.interpolateValue(entityLiving.posX, (double)a.bodyHelper, a6) + a19;
            double a27 = renderLiving.interpolateValue((double)entityLiving.moveHelper, a.entityLivingToAttack, a6);
            double a28 = renderLiving.interpolateValue((double)a.equipmentDropChances, a.limbSwingAmount, a6) + a20;
            a2 += a19;
            a4 += a20;
            double a29 = (float)(a22 - a26);
            double a30 = (float)(a23 - a27);
            double a31 = (float)(a24 - a28);
            GlStateManager.enableRescaleNormal();
            GlStateManager.disableAlpha();
            GlStateManager.enableDepth();
            int a32 = 24;
            double a33 = 0.025;
            a16.begin(5, DefaultVertexFormats.BLOCK);
            int n = a12 = 0;
            while (true) {
                if (n > 24) break;
                a11 = 0.5f;
                a10 = 0.4f;
                a9 = 0.3f;
                if (a12 % 2 == 0) {
                    a11 *= 0.7f;
                    a10 *= 0.7f;
                    a9 *= 0.7f;
                }
                float f = (float)a12 / 24.0f;
                WorldRenderer worldRenderer = a16;
                void v7 = a8;
                worldRenderer.pos(a2 + a29 * (double)a8 + 0.0, a3 + a30 * (double)(v7 * v7 + a8) * 0.5 + (double)((24.0f - (float)a12) / 18.0f + 0.125f), a4 + a31 * (double)a8).color(a11, a10, a9, 1.0f).noColor();
                float f2 = a8;
                WorldRenderer worldRenderer2 = worldRenderer.pos(a2 + a29 * (double)a8 + 0.025, a3 + a30 * (double)(f2 * f2 + a8) * 0.5 + (double)((24.0f - (float)a12) / 18.0f + 0.125f) + 0.025, a4 + a31 * (double)a8);
                worldRenderer2.color(a11, a10, a9, 1.0f).noColor();
                n = ++a12;
            }
            a15.<clinit>();
            a16.begin(5, DefaultVertexFormats.BLOCK);
            int n2 = a12 = 0;
            while (true) {
                if (n2 > 24) break;
                a11 = 0.5f;
                a10 = 0.4f;
                a9 = 0.3f;
                if (a12 % 2 == 0) {
                    a11 *= 0.7f;
                    a10 *= 0.7f;
                    a9 *= 0.7f;
                }
                a8 = (float)a12 / 24.0f;
                WorldRenderer worldRenderer = a16;
                float f = a8;
                worldRenderer.pos(a2 + a29 * (double)a8 + 0.0, a3 + a30 * (double)(f * f + a8) * 0.5 + (double)((24.0f - (float)a12) / 18.0f + 0.125f) + 0.025, a4 + a31 * (double)a8).color(a11, a10, a9, 1.0f).noColor();
                float f3 = a8;
                WorldRenderer worldRenderer3 = worldRenderer.pos(a2 + a29 * (double)a8 + 0.025, a3 + a30 * (double)(f3 * f3 + a8) * 0.5 + (double)((24.0f - (float)a12) / 18.0f + 0.125f), a4 + a31 * (double)a8 + 0.025);
                worldRenderer3.color(a11, a10, a9, 1.0f).noColor();
                n2 = ++a12;
            }
            a15.<clinit>();
            GlStateManager.enableColorLogic();
            GlStateManager.disableNormalize();
            GlStateManager.disableFog();
        }
    }

    public RenderLiving(RenderManager a, ModelBase a2, float a3) {
        super(a, a2, a3);
        RenderLiving a4;
    }

    public boolean shouldRender(EntityLiving a, ICamera a2, double a3, double a4, double a5) {
        RenderLiving a6;
        if (super.shouldRender(a, a2, a3, a4, a5)) {
            return true;
        }
        if (a.allowLeashing() && a.getLeashedToEntity() != null) {
            Entity a7 = a.getLeashedToEntity();
            return a2.isBoundingBoxInFrustum(a7.getEntityBoundingBox());
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private double interpolateValue(double d, double d2, double d3) {
        void a;
        void a2;
        void v0 = a2;
        return (double)(v0 + (d2 - v0) * a);
    }

    public void func_177105_a(EntityLiving a, float a2) {
        int a3 = a.getBrightnessForRender(a2);
        int a4 = a3 % 65536;
        int a5 = a3 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a4 / 1.0f, (float)a5 / 1.0f);
    }

    /*
     * WARNING - void declaration
     */
    public void renderLeash(EntityLiving entityLiving, double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        RenderLiving a7;
        RenderLiving renderLiving = a7;
        void v1 = a6;
        super.doRender((EntityLivingBase)a5, (double)v1, (double)a4, (double)a3, (float)a2, (float)a);
        renderLiving.doRender(entityLiving, (double)v1, (double)a4, (double)a3, (float)a2, (float)a);
    }

    public boolean canRenderName(EntityLiving a) {
        RenderLiving a2;
        if (super.canRenderName(a) && (a.canBreatheUnderwater() || a.shouldSetPosAfterLoading() && a == a2.logger.livingPlayer)) {
            return true;
        }
        return false;
    }
}

