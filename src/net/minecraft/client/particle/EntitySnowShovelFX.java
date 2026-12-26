/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySnowShovelFX
extends EntityFX {
    public float snowDigParticleScale;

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
        EntitySnowShovelFX a8;
        EntitySnowShovelFX entitySnowShovelFX = a8;
        float a9 = ((float)a8.snowDigParticleScale + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entitySnowShovelFX.particleAlpha = entitySnowShovelFX.snowDigParticleScale * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    @Override
    public void onUpdate() {
        EntitySnowShovelFX a;
        EntitySnowShovelFX entitySnowShovelFX = a;
        entitySnowShovelFX.posX = entitySnowShovelFX.particleTextureJitterX;
        entitySnowShovelFX.entityRiderPitchDelta = entitySnowShovelFX.motionY;
        entitySnowShovelFX.entityRiderYawDelta = entitySnowShovelFX.posZ;
        float f = entitySnowShovelFX.snowDigParticleScale;
        entitySnowShovelFX.snowDigParticleScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntitySnowShovelFX entitySnowShovelFX2 = a;
        EntitySnowShovelFX entitySnowShovelFX3 = a;
        entitySnowShovelFX2.setParticleTextureIndex(7 - entitySnowShovelFX3.snowDigParticleScale * 8 / a.particleTextureIndexX);
        entitySnowShovelFX3.motionZ -= 0.03;
        entitySnowShovelFX2.setPositionAndUpdate(entitySnowShovelFX2.posY, a.motionZ, a.prevPosX);
        entitySnowShovelFX2.posY *= (double)0.99f;
        entitySnowShovelFX2.motionZ *= (double)0.99f;
        entitySnowShovelFX2.prevPosX *= (double)0.99f;
        if (entitySnowShovelFX2.isCollidedHorizontally) {
            EntitySnowShovelFX entitySnowShovelFX4 = a;
            entitySnowShovelFX4.posY *= (double)0.7f;
            entitySnowShovelFX4.prevPosX *= (double)0.7f;
        }
    }

    public EntitySnowShovelFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        a8(a, a2, a3, a4, a5, a6, a7, 1.0f);
        EntitySnowShovelFX a8;
    }

    public EntitySnowShovelFX(World a, double a2, double a3, double a4, double a5, double a6, double a7, float a8) {
        EntitySnowShovelFX a9;
        EntitySnowShovelFX entitySnowShovelFX = a9;
        super(a, a2, a3, a4, a5, a6, a7);
        entitySnowShovelFX.posY *= (double)0.1f;
        entitySnowShovelFX.motionZ *= (double)0.1f;
        entitySnowShovelFX.prevPosX *= (double)0.1f;
        entitySnowShovelFX.posY += a5;
        entitySnowShovelFX.motionZ += a6;
        a9.prevPosX += a7;
        a9.particleGreen = a9.particleRed = 1.0f - (float)(Math.random() * (double)0.3f);
        a9.particleScale = a9.particleRed;
        EntitySnowShovelFX entitySnowShovelFX2 = a9;
        EntitySnowShovelFX entitySnowShovelFX3 = a9;
        entitySnowShovelFX3.particleAlpha *= 0.75f;
        entitySnowShovelFX3.particleAlpha *= a8;
        entitySnowShovelFX2.snowDigParticleScale = entitySnowShovelFX3.particleAlpha;
        entitySnowShovelFX2.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        a9.particleTextureIndexX = (int)((float)a9.particleTextureIndexX * a8);
        a9.particleGreen = false;
    }
}

