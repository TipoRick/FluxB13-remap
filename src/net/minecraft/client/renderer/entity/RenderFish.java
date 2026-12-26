/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;

public class RenderFish
extends Render {
    private static final ResourceLocation FISH_PARTICLES = new ResourceLocation("textures/particle/particles.png");

    public ResourceLocation getEntityTexture(EntityFishHook a) {
        return FISH_PARTICLES;
    }

    public void doRender(EntityFishHook a, double a2, double a3, double a4, float a5, float a6) {
        RenderFish a7;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        GlStateManager.enableAlpha();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        a7.canRenderName(a);
        Tessellator a8 = Tessellator.getInstance();
        WorldRenderer a9 = a8.getWorldRenderer();
        boolean a10 = true;
        int a11 = 2;
        float a12 = 0.0625f;
        float a13 = 0.125f;
        float a14 = 0.125f;
        float a15 = 0.1875f;
        float a16 = 1.0f;
        float a17 = 0.5f;
        float a18 = 0.5f;
        GlStateManager.clearColor(180.0f - a7.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-a7.renderManager.playerViewY, 1.0f, 0.0f, 0.0f);
        WorldRenderer worldRenderer = a9;
        WorldRenderer worldRenderer2 = a9;
        worldRenderer2.begin(7, DefaultVertexFormats.ITEM);
        worldRenderer2.pos(-0.5, -0.5, 0.0).tex(0.0625, 0.1875).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer.pos(0.5, -0.5, 0.0).tex(0.125, 0.1875).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer.pos(0.5, 0.5, 0.0).tex(0.125, 0.125).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer.pos(-0.5, 0.5, 0.0).tex(0.0625, 0.125).normal(0.0f, 1.0f, 0.0f).noColor();
        a8.<clinit>();
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        if (a.angler != null) {
            int a19;
            EntityFishHook entityFishHook = a;
            float a20 = MathHelper.cos(MathHelper.abs(entityFishHook.angler.getSwingProgress(a6)) * (float)Math.PI);
            Vec3 a21 = new Vec3(-0.36, 0.03, 0.35);
            EntityFishHook entityFishHook2 = a;
            a21 = a21.rotateYaw(-(entityFishHook2.angler.newRotationPitch + (a.angler.isJumping - a.angler.newRotationPitch) * a6) * (float)Math.PI / 180.0f);
            a21 = a21.rotatePitch(-(a.angler.newPosY + (a.angler.experienceTotal - a.angler.newPosY) * a6) * (float)Math.PI / 180.0f);
            a21 = a21.rotatePitch(a20 * 0.5f);
            a21 = a21.rotateYaw(-a20 * 0.7f);
            reference var24_20 = entityFishHook.angler.inventoryContainer + (a.angler.movedDistance - a.angler.inventoryContainer) * (double)a6 + a21.zCoord;
            double a23 = entityFishHook2.angler.moveForward + (a.angler.renderOffsetY - a.angler.moveForward) * (double)a6 + a21.yCoord;
            double a24 = entityFishHook.angler.landMovementFactor + (a.angler.limbSwingAmount - a.angler.landMovementFactor) * (double)a6 + a21.xCoord;
            double a25 = entityFishHook.angler.getAbsorptionAmount();
            if (a7.renderManager.options != null && a7.renderManager.options.intValue23 > 0 || a.angler != Minecraft.getMinecraft().thePlayer) {
                EntityFishHook entityFishHook3 = a;
                EntityFishHook entityFishHook4 = a;
                double a26 = (entityFishHook3.angler.chasingPosY + (entityFishHook4.angler.prevChasingPosZ - a.angler.chasingPosY) * a6) * (float)Math.PI / 180.0f;
                double a27 = MathHelper.cos((float)a26);
                double a28 = MathHelper.sqrt_float((float)a26);
                double a29 = 0.35;
                double a30 = 0.8;
                var24_20 = entityFishHook3.angler.inventoryContainer + (a.angler.movedDistance - a.angler.inventoryContainer) * (double)a6 - a28 * 0.35 - a27 * 0.8;
                a23 = entityFishHook4.angler.moveForward + a25 + (a.angler.renderOffsetY - a.angler.moveForward) * (double)a6 - 0.45;
                a24 = entityFishHook3.angler.landMovementFactor + (a.angler.limbSwingAmount - a.angler.landMovementFactor) * (double)a6 - a27 * 0.35 + a28 * 0.8;
                a25 = entityFishHook3.angler.isSilent() ? -0.1875 : 0.0;
            }
            EntityFishHook entityFishHook5 = a;
            EntityFishHook entityFishHook6 = a;
            double a31 = entityFishHook5.posX + (entityFishHook6.shake - a.posX) * (double)a6;
            float a32 = entityFishHook6.fishApproachAngle + (a.motionY - a.fishApproachAngle) * (double)a6 + 0.25;
            int a33 = entityFishHook5.fishPosRotationIncrements + (a.posZ - a.fishPosRotationIncrements) * (double)a6;
            double a34 = (float)(var24_20 - a31);
            double a35 = (double)((float)(a23 - a32)) + a25;
            double a36 = (float)(a24 - a33);
            GlStateManager.enableRescaleNormal();
            GlStateManager.disableAlpha();
            a9.begin(3, DefaultVertexFormats.BLOCK);
            int a37 = 16;
            int n = a19 = 0;
            while (true) {
                float a38;
                if (n > 16) break;
                float f = a38 = (float)a19 / 16.0f;
                a9.pos(a2 + a34 * (double)a38, a3 + a35 * (double)(f * f + a38) * 0.5 + 0.25, a4 + a36 * (double)a38).color(0, 0, 0, 255).noColor();
                n = ++a19;
            }
            a8.<clinit>();
            GlStateManager.enableColorLogic();
            GlStateManager.disableNormalize();
            super.doRender(a, a2, a3, a4, a5, a6);
        }
    }

    public RenderFish(RenderManager a) {
        super(a);
        RenderFish a2;
    }
}

