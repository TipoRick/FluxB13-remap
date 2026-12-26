/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import org.yaml.snakeyaml.emitter.Emitter$1;

public class EntitySmokeFX
extends EntityFX {
    public float smokeParticleScale;

    public EntitySmokeFX(World a, double a2, double a3, double a4, double a5, double a6, double a7, float a8) {
        EntitySmokeFX a9;
        EntitySmokeFX entitySmokeFX = a9;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        entitySmokeFX.posY *= (double)0.1f;
        entitySmokeFX.motionZ *= (double)0.1f;
        entitySmokeFX.prevPosX *= (double)0.1f;
        entitySmokeFX.posY += a5;
        entitySmokeFX.motionZ += a6;
        entitySmokeFX.prevPosX += a7;
        entitySmokeFX.particleGreen = entitySmokeFX.particleRed = (float)(Math.random() * (double)0.3f);
        entitySmokeFX.particleScale = entitySmokeFX.particleRed;
        EntitySmokeFX entitySmokeFX2 = a9;
        EntitySmokeFX entitySmokeFX3 = a9;
        entitySmokeFX3.particleAlpha *= 0.75f;
        entitySmokeFX3.particleAlpha *= a8;
        entitySmokeFX2.smokeParticleScale = entitySmokeFX3.particleAlpha;
        entitySmokeFX2.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        a9.particleTextureIndexX = (int)((float)a9.particleTextureIndexX * a8);
        a9.particleGreen = false;
    }

    private EntitySmokeFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        a8(a, a2, a3, a4, a5, a6, a7, 1.0f);
        EntitySmokeFX a8;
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
        EntitySmokeFX a8;
        EntitySmokeFX entitySmokeFX = a8;
        float a9 = ((float)a8.smokeParticleScale + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entitySmokeFX.particleAlpha = entitySmokeFX.smokeParticleScale * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public EntitySmokeFX(World a, double a2, double a3, double a4, double a5, double a6, double a7, Emitter.1 a8) {
        a9(a, a2, a3, a4, a5, a6, a7);
        EntitySmokeFX a9;
    }

    @Override
    public void onUpdate() {
        EntitySmokeFX a;
        EntitySmokeFX entitySmokeFX = a;
        entitySmokeFX.posX = entitySmokeFX.particleTextureJitterX;
        entitySmokeFX.entityRiderPitchDelta = entitySmokeFX.motionY;
        entitySmokeFX.entityRiderYawDelta = entitySmokeFX.posZ;
        float f = entitySmokeFX.smokeParticleScale;
        entitySmokeFX.smokeParticleScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntitySmokeFX entitySmokeFX2 = a;
        EntitySmokeFX entitySmokeFX3 = a;
        entitySmokeFX2.setParticleTextureIndex(7 - entitySmokeFX3.smokeParticleScale * 8 / a.particleTextureIndexX);
        entitySmokeFX3.motionZ += 0.004;
        entitySmokeFX2.setPositionAndUpdate(entitySmokeFX2.posY, a.motionZ, a.prevPosX);
        if (entitySmokeFX2.motionY == a.entityRiderPitchDelta) {
            EntitySmokeFX entitySmokeFX4 = a;
            entitySmokeFX4.posY *= 1.1;
            entitySmokeFX4.prevPosX *= 1.1;
        }
        EntitySmokeFX entitySmokeFX5 = a;
        entitySmokeFX5.posY *= (double)0.96f;
        entitySmokeFX5.motionZ *= (double)0.96f;
        entitySmokeFX5.prevPosX *= (double)0.96f;
        if (entitySmokeFX5.isCollidedHorizontally) {
            EntitySmokeFX entitySmokeFX6 = a;
            entitySmokeFX6.posY *= (double)0.7f;
            entitySmokeFX6.prevPosX *= (double)0.7f;
        }
    }
}

