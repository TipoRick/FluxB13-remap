/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityHeartFX
extends EntityFX {
    public float particleScaleOverTime;

    public EntityHeartFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        a8(a, a2, a3, a4, a5, a6, a7, 2.0f);
        EntityHeartFX a8;
    }

    /*
     * WARNING - void declaration
     */
    public EntityHeartFX(World world, double d, double d2, double d3, double d4, double d5, double d6, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityHeartFX a6;
        EntityHeartFX entityHeartFX = a6;
        super((World)a5, (double)a4, (double)a3, (double)a2, 0.0, 0.0, 0.0);
        entityHeartFX.posY *= (double)0.01f;
        entityHeartFX.motionZ *= (double)0.01f;
        entityHeartFX.prevPosX *= (double)0.01f;
        entityHeartFX.motionZ += 0.1;
        entityHeartFX.particleAlpha *= 0.75f;
        entityHeartFX.particleAlpha *= a;
        a6.particleScaleOverTime = a6.particleAlpha;
        a6.particleTextureIndexX = 16;
        a6.particleGreen = false;
        a6.setParticleTextureIndex(80);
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
        EntityHeartFX a8;
        EntityHeartFX entityHeartFX = a8;
        float a9 = ((float)a8.particleScaleOverTime + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entityHeartFX.particleAlpha = entityHeartFX.particleScaleOverTime * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    @Override
    public void onUpdate() {
        EntityHeartFX a;
        EntityHeartFX entityHeartFX = a;
        entityHeartFX.posX = entityHeartFX.particleTextureJitterX;
        entityHeartFX.entityRiderPitchDelta = entityHeartFX.motionY;
        entityHeartFX.entityRiderYawDelta = entityHeartFX.posZ;
        float f = entityHeartFX.particleScaleOverTime;
        entityHeartFX.particleScaleOverTime = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityHeartFX entityHeartFX2 = a;
        EntityHeartFX entityHeartFX3 = a;
        entityHeartFX3.setPositionAndUpdate(entityHeartFX2.posY, entityHeartFX3.motionZ, a.prevPosX);
        if (entityHeartFX2.motionY == a.entityRiderPitchDelta) {
            EntityHeartFX entityHeartFX4 = a;
            entityHeartFX4.posY *= 1.1;
            entityHeartFX4.prevPosX *= 1.1;
        }
        EntityHeartFX entityHeartFX5 = a;
        entityHeartFX5.posY *= (double)0.86f;
        entityHeartFX5.motionZ *= (double)0.86f;
        entityHeartFX5.prevPosX *= (double)0.86f;
        if (entityHeartFX5.isCollidedHorizontally) {
            EntityHeartFX entityHeartFX6 = a;
            entityHeartFX6.posY *= (double)0.7f;
            entityHeartFX6.prevPosX *= (double)0.7f;
        }
    }
}

