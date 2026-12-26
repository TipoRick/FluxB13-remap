/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityNoteFX
extends EntityFX {
    public float noteParticleScale;

    @Override
    public void onUpdate() {
        EntityNoteFX a;
        EntityNoteFX entityNoteFX = a;
        entityNoteFX.posX = entityNoteFX.particleTextureJitterX;
        entityNoteFX.entityRiderPitchDelta = entityNoteFX.motionY;
        entityNoteFX.entityRiderYawDelta = entityNoteFX.posZ;
        float f = entityNoteFX.noteParticleScale;
        entityNoteFX.noteParticleScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityNoteFX entityNoteFX2 = a;
        EntityNoteFX entityNoteFX3 = a;
        entityNoteFX3.setPositionAndUpdate(entityNoteFX2.posY, entityNoteFX3.motionZ, a.prevPosX);
        if (entityNoteFX2.motionY == a.entityRiderPitchDelta) {
            EntityNoteFX entityNoteFX4 = a;
            entityNoteFX4.posY *= 1.1;
            entityNoteFX4.prevPosX *= 1.1;
        }
        EntityNoteFX entityNoteFX5 = a;
        entityNoteFX5.posY *= (double)0.66f;
        entityNoteFX5.motionZ *= (double)0.66f;
        entityNoteFX5.prevPosX *= (double)0.66f;
        if (entityNoteFX5.isCollidedHorizontally) {
            EntityNoteFX entityNoteFX6 = a;
            entityNoteFX6.posY *= (double)0.7f;
            entityNoteFX6.prevPosX *= (double)0.7f;
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityNoteFX(World world, double d, double d2, double d3, double d4, double d5, double d6, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        EntityNoteFX a7;
        EntityNoteFX entityNoteFX = a7;
        EntityNoteFX entityNoteFX2 = a7;
        void v2 = a6;
        EntityNoteFX entityNoteFX3 = a7;
        super((World)a5, (double)a4, (double)a3, (double)a2, 0.0, 0.0, 0.0);
        entityNoteFX3.posY *= (double)0.01f;
        entityNoteFX3.motionZ *= (double)0.01f;
        entityNoteFX3.prevPosX *= (double)0.01f;
        entityNoteFX3.motionZ += 0.2;
        a7.particleScale = MathHelper.cos(((float)v2 + 0.0f) * (float)Math.PI * 2.0f) * 0.65f + 0.35f;
        entityNoteFX2.particleGreen = MathHelper.cos(((float)v2 + 0.33333334f) * (float)Math.PI * 2.0f) * 0.65f + 0.35f;
        entityNoteFX2.particleRed = MathHelper.cos(((float)a6 + 0.6666667f) * (float)Math.PI * 2.0f) * 0.65f + 0.35f;
        entityNoteFX.particleAlpha *= 0.75f;
        entityNoteFX.particleAlpha *= a;
        a7.noteParticleScale = a7.particleAlpha;
        a7.particleTextureIndexX = 6;
        a7.particleGreen = false;
        a7.setParticleTextureIndex(64);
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
        EntityNoteFX a8;
        EntityNoteFX entityNoteFX = a8;
        float a9 = ((float)a8.noteParticleScale + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entityNoteFX.particleAlpha = entityNoteFX.noteParticleScale * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public EntityNoteFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        a8(a, a2, a3, a4, a5, a6, a7, 2.0f);
        EntityNoteFX a8;
    }
}

