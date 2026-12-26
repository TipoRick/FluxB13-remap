/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityCrit2FX
extends EntityFX {
    public float field_174839_a;

    @Override
    public void onUpdate() {
        EntityCrit2FX a;
        EntityCrit2FX entityCrit2FX = a;
        entityCrit2FX.posX = entityCrit2FX.particleTextureJitterX;
        entityCrit2FX.entityRiderPitchDelta = entityCrit2FX.motionY;
        entityCrit2FX.entityRiderYawDelta = entityCrit2FX.posZ;
        float f = entityCrit2FX.field_174839_a;
        entityCrit2FX.field_174839_a = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityCrit2FX entityCrit2FX2 = a;
        EntityCrit2FX entityCrit2FX3 = a;
        entityCrit2FX3.setPositionAndUpdate(entityCrit2FX2.posY, entityCrit2FX3.motionZ, a.prevPosX);
        entityCrit2FX2.particleGreen = (float)((double)entityCrit2FX2.particleGreen * 0.96);
        entityCrit2FX2.particleRed = (float)((double)entityCrit2FX2.particleRed * 0.9);
        entityCrit2FX2.posY *= (double)0.7f;
        entityCrit2FX2.motionZ *= (double)0.7f;
        entityCrit2FX2.prevPosX *= (double)0.7f;
        entityCrit2FX2.motionZ -= (double)0.02f;
        if (entityCrit2FX2.isCollidedHorizontally) {
            EntityCrit2FX entityCrit2FX4 = a;
            entityCrit2FX4.posY *= (double)0.7f;
            entityCrit2FX4.prevPosX *= (double)0.7f;
        }
    }

    public EntityCrit2FX(World a, double a2, double a3, double a4, double a5, double a6, double a7, float a8) {
        EntityCrit2FX a9;
        EntityCrit2FX entityCrit2FX = a9;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        entityCrit2FX.posY *= (double)0.1f;
        entityCrit2FX.motionZ *= (double)0.1f;
        entityCrit2FX.prevPosX *= (double)0.1f;
        entityCrit2FX.posY += a5 * 0.4;
        entityCrit2FX.motionZ += a6 * 0.4;
        entityCrit2FX.prevPosX += a7 * 0.4;
        entityCrit2FX.particleGreen = entityCrit2FX.particleRed = (float)(Math.random() * (double)0.3f + (double)0.6f);
        entityCrit2FX.particleScale = entityCrit2FX.particleRed;
        EntityCrit2FX entityCrit2FX2 = a9;
        EntityCrit2FX entityCrit2FX3 = a9;
        EntityCrit2FX entityCrit2FX4 = a9;
        entityCrit2FX4.particleAlpha *= 0.75f;
        entityCrit2FX4.particleAlpha *= a8;
        entityCrit2FX3.field_174839_a = entityCrit2FX4.particleAlpha;
        entityCrit2FX3.particleTextureIndexX = (int)(6.0 / (Math.random() * 0.8 + 0.6));
        a9.particleTextureIndexX = (int)((float)a9.particleTextureIndexX * a8);
        entityCrit2FX2.particleGreen = false;
        entityCrit2FX2.setParticleTextureIndex(65);
        entityCrit2FX2.onUpdate();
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
        EntityCrit2FX a8;
        EntityCrit2FX entityCrit2FX = a8;
        float a9 = ((float)a8.field_174839_a + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entityCrit2FX.particleAlpha = entityCrit2FX.field_174839_a * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public EntityCrit2FX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        a8(a, a2, a3, a4, a5, a6, a7, 1.0f);
        EntityCrit2FX a8;
    }
}

