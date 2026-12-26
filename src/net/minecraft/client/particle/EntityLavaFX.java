/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityLavaFX
extends EntityFX {
    private float lavaParticleScale;

    public EntityLavaFX(World a, double a2, double a3, double a4) {
        EntityLavaFX a5;
        EntityLavaFX entityLavaFX = a5;
        EntityLavaFX entityLavaFX2 = a5;
        EntityLavaFX entityLavaFX3 = a5;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        entityLavaFX3.posY *= (double)0.8f;
        entityLavaFX3.motionZ *= (double)0.8f;
        entityLavaFX3.prevPosX *= (double)0.8f;
        entityLavaFX2.motionZ = entityLavaFX3.particleGravity.nextFloat() * 0.4f + 0.05f;
        entityLavaFX.particleRed = 1.0f;
        entityLavaFX2.particleGreen = 1.0f;
        entityLavaFX.particleScale = 1.0f;
        EntityLavaFX entityLavaFX4 = a5;
        EntityLavaFX entityLavaFX5 = a5;
        a5.particleAlpha *= entityLavaFX5.particleGravity.nextFloat() * 2.0f + 0.2f;
        entityLavaFX4.lavaParticleScale = entityLavaFX5.particleAlpha;
        entityLavaFX4.particleTextureIndexX = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        a5.particleGreen = false;
        a5.setParticleTextureIndex(49);
    }

    @Override
    public float getBrightness(float a) {
        return 1.0f;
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
        float a8;
        EntityLavaFX a9;
        EntityLavaFX entityLavaFX = a9;
        float f7 = a8 = ((float)a9.lavaParticleScale + a7) / (float)a9.particleTextureIndexX;
        entityLavaFX.particleAlpha = entityLavaFX.lavaParticleScale * (1.0f - f7 * f7);
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    @Override
    public void onUpdate() {
        EntityLavaFX a;
        EntityLavaFX entityLavaFX = a;
        entityLavaFX.posX = entityLavaFX.particleTextureJitterX;
        entityLavaFX.entityRiderPitchDelta = entityLavaFX.motionY;
        entityLavaFX.entityRiderYawDelta = entityLavaFX.posZ;
        float f = entityLavaFX.lavaParticleScale;
        entityLavaFX.lavaParticleScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityLavaFX entityLavaFX2 = a;
        float a2 = (float)entityLavaFX2.lavaParticleScale / (float)a.particleTextureIndexX;
        if (entityLavaFX2.particleGravity.nextFloat() > a2) {
            a.worldObj.spawnParticle(EnumParticleTypes.SLIME, a.particleTextureJitterX, a.motionY, a.posZ, a.posY, a.motionZ, a.prevPosX, new int[0]);
        }
        EntityLavaFX entityLavaFX3 = a;
        entityLavaFX3.motionZ -= 0.03;
        EntityLavaFX entityLavaFX4 = a;
        entityLavaFX4.setPositionAndUpdate(entityLavaFX3.posY, entityLavaFX4.motionZ, a.prevPosX);
        entityLavaFX3.posY *= (double)0.999f;
        entityLavaFX3.motionZ *= (double)0.999f;
        entityLavaFX3.prevPosX *= (double)0.999f;
        if (entityLavaFX3.isCollidedHorizontally) {
            EntityLavaFX entityLavaFX5 = a;
            entityLavaFX5.posY *= (double)0.7f;
            entityLavaFX5.prevPosX *= (double)0.7f;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public int getBrightnessForRender(float f) {
        void a;
        EntityLavaFX a2;
        EntityLavaFX entityLavaFX = a2;
        float a3 = ((float)this.lavaParticleScale + a) / (float)entityLavaFX.particleTextureIndexX;
        a3 = MathHelper.clamp_float(a3, 0.0f, 1.0f);
        int a4 = super.getBrightnessForRender((float)a);
        int a5 = 240;
        int a6 = a4 >> 16 & 0xFF;
        return a5 | a6 << 16;
    }
}

