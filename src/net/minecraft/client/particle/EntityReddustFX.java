/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityReddustFX
extends EntityFX {
    public float reddustParticleScale;

    public EntityReddustFX(World a, double a2, double a3, double a4, float a5, float a6, float a7) {
        a8(a, a2, a3, a4, 1.0f, a5, a6, a7);
        EntityReddustFX a8;
    }

    @Override
    public void onUpdate() {
        EntityReddustFX a;
        EntityReddustFX entityReddustFX = a;
        entityReddustFX.posX = entityReddustFX.particleTextureJitterX;
        entityReddustFX.entityRiderPitchDelta = entityReddustFX.motionY;
        entityReddustFX.entityRiderYawDelta = entityReddustFX.posZ;
        float f = entityReddustFX.reddustParticleScale;
        entityReddustFX.reddustParticleScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityReddustFX entityReddustFX2 = a;
        EntityReddustFX entityReddustFX3 = a;
        entityReddustFX3.setParticleTextureIndex(7 - a.reddustParticleScale * 8 / entityReddustFX3.particleTextureIndexX);
        EntityReddustFX entityReddustFX4 = a;
        entityReddustFX4.setPositionAndUpdate(entityReddustFX2.posY, entityReddustFX4.motionZ, a.prevPosX);
        if (entityReddustFX2.motionY == a.entityRiderPitchDelta) {
            EntityReddustFX entityReddustFX5 = a;
            entityReddustFX5.posY *= 1.1;
            entityReddustFX5.prevPosX *= 1.1;
        }
        EntityReddustFX entityReddustFX6 = a;
        entityReddustFX6.posY *= (double)0.96f;
        entityReddustFX6.motionZ *= (double)0.96f;
        entityReddustFX6.prevPosX *= (double)0.96f;
        if (entityReddustFX6.isCollidedHorizontally) {
            EntityReddustFX entityReddustFX7 = a;
            entityReddustFX7.posY *= (double)0.7f;
            entityReddustFX7.prevPosX *= (double)0.7f;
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
        EntityReddustFX a8;
        EntityReddustFX entityReddustFX = a8;
        float a9 = ((float)a8.reddustParticleScale + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entityReddustFX.particleAlpha = entityReddustFX.reddustParticleScale * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityReddustFX(World world, double d, double d2, double d3, float f, float f2, float f3, float f4) {
        void a;
        void a2;
        void a3;
        void a4;
        float a5;
        void a6;
        void a7;
        void a8;
        void a9;
        EntityReddustFX a10;
        EntityReddustFX entityReddustFX = a10;
        super((World)a9, (double)a8, (double)a7, (double)a6, 0.0, 0.0, 0.0);
        entityReddustFX.posY *= (double)0.1f;
        entityReddustFX.motionZ *= (double)0.1f;
        entityReddustFX.prevPosX *= (double)0.1f;
        if (f2 == 0.0f) {
            a5 = 1.0f;
        }
        float f5 = (float)Math.random() * 0.4f + 0.6f;
        EntityReddustFX entityReddustFX2 = a10;
        EntityReddustFX entityReddustFX3 = a10;
        entityReddustFX3.particleScale = ((float)(Math.random() * (double)0.2f) + 0.8f) * a5 * a4;
        entityReddustFX3.particleGreen = ((float)(Math.random() * (double)0.2f) + 0.8f) * a3 * a4;
        entityReddustFX3.particleRed = ((float)(Math.random() * (double)0.2f) + 0.8f) * a2 * a4;
        entityReddustFX3.particleAlpha *= 0.75f;
        entityReddustFX3.particleAlpha *= a;
        entityReddustFX2.reddustParticleScale = entityReddustFX3.particleAlpha;
        entityReddustFX2.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        a10.particleTextureIndexX = (int)((float)a10.particleTextureIndexX * a);
        a10.particleGreen = false;
    }
}

