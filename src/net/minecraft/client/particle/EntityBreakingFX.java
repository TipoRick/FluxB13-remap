/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityBreakingFX
extends EntityFX {
    public EntityBreakingFX(World a, double a2, double a3, double a4, double a5, double a6, double a7, Item a8, int a9) {
        EntityBreakingFX a10;
        EntityBreakingFX entityBreakingFX = a10;
        entityBreakingFX(a, a2, a3, a4, a8, a9);
        entityBreakingFX.posY *= (double)0.1f;
        entityBreakingFX.motionZ *= (double)0.1f;
        entityBreakingFX.prevPosX *= (double)0.1f;
        entityBreakingFX.posY += a5;
        entityBreakingFX.motionZ += a6;
        entityBreakingFX.prevPosX += a7;
    }

    public EntityBreakingFX(World a, double a2, double a3, double a4, Item a5) {
        a6(a, a2, a3, a4, a5, 0);
        EntityBreakingFX a6;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        EntityBreakingFX a10;
        EntityBreakingFX entityBreakingFX = this;
        EntityBreakingFX entityBreakingFX2 = a10;
        float a11 = ((float)entityBreakingFX.particleAge + entityBreakingFX2.particleBlue / 4.0f) / 16.0f;
        float a12 = a11 + 0.015609375f;
        float a13 = ((float)entityBreakingFX.particleTextureIndexY + a10.particleTextureJitterX / 4.0f) / 16.0f;
        float a14 = a13 + 0.015609375f;
        float a15 = 0.1f * a10.particleAlpha;
        if (entityBreakingFX2.particleIcon != null) {
            EntityBreakingFX entityBreakingFX3 = a10;
            EntityBreakingFX entityBreakingFX4 = a10;
            a11 = entityBreakingFX3.particleIcon.getInterpolatedU(entityBreakingFX4.particleBlue / 4.0f * 16.0f);
            a12 = entityBreakingFX3.particleIcon.getInterpolatedU((a10.particleBlue + 1.0f) / 4.0f * 16.0f);
            a13 = entityBreakingFX4.particleIcon.getInterpolatedV(a10.particleTextureJitterX / 4.0f * 16.0f);
            a14 = entityBreakingFX3.particleIcon.getInterpolatedV((a10.particleTextureJitterX + 1.0f) / 4.0f * 16.0f);
        }
        EntityBreakingFX entityBreakingFX5 = a10;
        float f7 = (float)(entityBreakingFX5.posX + (a10.particleTextureJitterX - a10.posX) * (double)a9 - interpPosZ);
        EntityBreakingFX entityBreakingFX6 = a10;
        float a16 = (float)(entityBreakingFX5.entityRiderPitchDelta + (entityBreakingFX6.motionY - a10.entityRiderPitchDelta) * (double)a9 - interpPosY);
        float a17 = (float)(entityBreakingFX6.entityRiderYawDelta + (a10.posZ - a10.entityRiderYawDelta) * (double)a9 - interpPosX);
        int a18 = entityBreakingFX5.getBrightnessForRender((float)a9);
        int a19 = a18 >> 16 & 0xFFFF;
        int n = a18 & 0xFFFF;
        void v6 = a8;
        void v7 = a7;
        EntityBreakingFX entityBreakingFX7 = a10;
        a8.pos((double)(a7 - a6 * a15 - a5 * a15), a16 - a4 * a15, a17 - a3 * a15 - a2 * a15).tex(a11, a14).color(entityBreakingFX7.particleScale, entityBreakingFX7.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityBreakingFX entityBreakingFX8 = a10;
        a8.pos((double)(v7 - a6 * a15 + a5 * a15), a16 + a4 * a15, a17 - a3 * a15 + a2 * a15).tex(a11, a13).color(entityBreakingFX8.particleScale, entityBreakingFX8.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityBreakingFX entityBreakingFX9 = a10;
        v6.pos((double)(v7 + a6 * a15 + a5 * a15), a16 + a4 * a15, a17 + a3 * a15 + a2 * a15).tex(a12, a13).color(entityBreakingFX9.particleScale, entityBreakingFX9.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityBreakingFX entityBreakingFX10 = a10;
        v6.pos((double)(a7 + a6 * a15 - a5 * a15), a16 - a4 * a15, a17 + a3 * a15 - a2 * a15).tex(a12, a14).color(entityBreakingFX10.particleScale, entityBreakingFX10.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
    }

    public EntityBreakingFX(World a, double a2, double a3, double a4, Item a5, int a6) {
        EntityBreakingFX a7;
        EntityBreakingFX entityBreakingFX = a7;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        a7.setParticleIcon(Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(a5, a6));
        entityBreakingFX.particleRed = 1.0f;
        a7.particleGreen = 1.0f;
        entityBreakingFX.particleScale = 1.0f;
        a7.particleGravity = Blocks.wool.blockHardness;
        a7.particleAlpha /= 2.0f;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }
}

