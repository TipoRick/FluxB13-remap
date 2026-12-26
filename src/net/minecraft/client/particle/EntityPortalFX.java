/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityPortalFX
extends EntityFX {
    private double portalPosX;
    private float portalParticleScale;
    private double portalPosY;
    private double portalPosZ;

    @Override
    public int getBrightnessForRender(float a) {
        EntityPortalFX a2;
        EntityPortalFX entityPortalFX = a2;
        int a3 = super.getBrightnessForRender(a);
        float a4 = (float)entityPortalFX.portalPosZ / (float)a2.particleTextureIndexX;
        a4 *= a4;
        a4 *= a4;
        int a5 = a3 & 0xFF;
        int a6 = a3 >> 16 & 0xFF;
        if ((a6 += (int)(a4 * 15.0f * 16.0f)) > 240) {
            a6 = 240;
        }
        return a5 | a6 << 16;
    }

    @Override
    public float getBrightness(float a) {
        EntityPortalFX a2;
        EntityPortalFX entityPortalFX = a2;
        float a3 = super.getBrightness(a);
        float a4 = (float)entityPortalFX.portalPosZ / (float)a2.particleTextureIndexX;
        a4 = a4 * a4 * a4 * a4;
        return a3 * (1.0f - a4) + a4;
    }

    @Override
    public void onUpdate() {
        float a;
        EntityPortalFX a2;
        EntityPortalFX entityPortalFX = a2;
        entityPortalFX.posX = entityPortalFX.particleTextureJitterX;
        entityPortalFX.portalParticleScale = (float)entityPortalFX.motionY;
        entityPortalFX.entityRiderYawDelta = entityPortalFX.posZ;
        float f = a = (float)entityPortalFX.portalPosZ / (float)a2.particleTextureIndexX;
        a = -a + f * f * 2.0f;
        a = 1.0f - a;
        entityPortalFX.particleTextureJitterX = entityPortalFX.portalPosZ + a2.posY * (double)a;
        entityPortalFX.motionY = entityPortalFX.portalPosX + a2.motionZ * (double)a + (double)(1.0f - a);
        entityPortalFX.posZ = entityPortalFX.portalPosY + a2.prevPosX * (double)a;
        double d = entityPortalFX.portalPosZ;
        entityPortalFX.portalPosZ = d + true;
        if (d >= a2.particleTextureIndexX) {
            a2.preparePlayerToSpawn();
        }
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
        EntityPortalFX a8;
        EntityPortalFX entityPortalFX = a8;
        float a9 = ((float)a8.portalPosZ + a7) / (float)a8.particleTextureIndexX;
        a9 = 1.0f - a9;
        a9 *= a9;
        a9 = 1.0f - a9;
        entityPortalFX.portalPosY = entityPortalFX.portalParticleScale * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityPortalFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntityPortalFX a8;
        EntityPortalFX entityPortalFX = a8;
        EntityPortalFX entityPortalFX2 = a8;
        super((World)a7, (double)a6, (double)a5, (double)a4, (double)a3, (double)a2, (double)a);
        entityPortalFX2.posY = a3;
        entityPortalFX2.motionZ = a2;
        entityPortalFX.prevPosX = a;
        entityPortalFX.portalPosZ = entityPortalFX.particleTextureJitterX = d;
        EntityPortalFX entityPortalFX3 = a8;
        entityPortalFX3.portalPosX = entityPortalFX3.motionY = a5;
        EntityPortalFX entityPortalFX4 = a8;
        entityPortalFX4.portalPosY = entityPortalFX4.posZ = a4;
        EntityPortalFX entityPortalFX5 = a8;
        float a9 = entityPortalFX5.particleGravity.nextFloat() * 0.6f + 0.4f;
        float f = entityPortalFX5.particleGravity.nextFloat() * 0.2f + 0.5f;
        entityPortalFX5.portalPosY = f;
        entityPortalFX5.portalParticleScale = f;
        a8.particleGreen = a8.particleRed = 1.0f * a9;
        a8.particleScale = a8.particleRed;
        EntityPortalFX entityPortalFX6 = a8;
        entityPortalFX6.particleGreen *= 0.3f;
        entityPortalFX6.particleScale *= 0.9f;
        a8.particleTextureIndexX = (int)(Math.random() * 10.0) + 40;
        a8.particleGreen = true;
        a8.setParticleTextureIndex((int)(Math.random() * 8.0));
    }
}

