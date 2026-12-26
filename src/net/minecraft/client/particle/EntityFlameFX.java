/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFlameFX
extends EntityFX {
    private float flameScale;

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
        EntityFlameFX a9;
        EntityFlameFX entityFlameFX = a9;
        float f7 = a8 = ((float)a9.flameScale + a7) / (float)a9.particleTextureIndexX;
        entityFlameFX.particleAlpha = entityFlameFX.flameScale * (1.0f - f7 * f7 * 0.5f);
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public EntityFlameFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        EntityFlameFX a8;
        EntityFlameFX entityFlameFX = a8;
        EntityFlameFX entityFlameFX2 = a8;
        EntityFlameFX entityFlameFX3 = a8;
        super(a, a2, a3, a4, a5, a6, a7);
        entityFlameFX3.posY = entityFlameFX3.posY * (double)0.01f + a5;
        entityFlameFX3.motionZ = entityFlameFX3.motionZ * (double)0.01f + a6;
        entityFlameFX3.prevPosX = entityFlameFX3.prevPosX * (double)0.01f + a7;
        entityFlameFX3.particleTextureJitterX += (double)((a8.particleGravity.nextFloat() - a8.particleGravity.nextFloat()) * 0.05f);
        entityFlameFX3.motionY += (double)((a8.particleGravity.nextFloat() - a8.particleGravity.nextFloat()) * 0.05f);
        entityFlameFX3.posZ += (double)((a8.particleGravity.nextFloat() - a8.particleGravity.nextFloat()) * 0.05f);
        entityFlameFX2.flameScale = entityFlameFX3.particleAlpha;
        entityFlameFX.particleRed = 1.0f;
        entityFlameFX2.particleGreen = 1.0f;
        entityFlameFX.particleScale = 1.0f;
        a8.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
        a8.particleGreen = true;
        a8.setParticleTextureIndex(48);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public float getBrightness(float f) {
        void a;
        EntityFlameFX a2;
        EntityFlameFX entityFlameFX = a2;
        float a3 = ((float)this.flameScale + a) / (float)entityFlameFX.particleTextureIndexX;
        a3 = MathHelper.clamp_float(a3, 0.0f, 1.0f);
        return super.getBrightness((float)a) * a3 + (1.0f - a3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public int getBrightnessForRender(float f) {
        void a;
        EntityFlameFX a2;
        EntityFlameFX entityFlameFX = a2;
        float a3 = ((float)this.flameScale + a) / (float)entityFlameFX.particleTextureIndexX;
        a3 = MathHelper.clamp_float(a3, 0.0f, 1.0f);
        int a4 = super.getBrightnessForRender((float)a);
        int a5 = a4 & 0xFF;
        int a6 = a4 >> 16 & 0xFF;
        if ((a5 += (int)(a3 * 15.0f * 16.0f)) > 240) {
            a5 = 240;
        }
        return a5 | a6 << 16;
    }

    @Override
    public void onUpdate() {
        EntityFlameFX a;
        EntityFlameFX entityFlameFX = a;
        entityFlameFX.posX = entityFlameFX.particleTextureJitterX;
        entityFlameFX.entityRiderPitchDelta = entityFlameFX.motionY;
        entityFlameFX.entityRiderYawDelta = entityFlameFX.posZ;
        float f = entityFlameFX.flameScale;
        entityFlameFX.flameScale = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityFlameFX entityFlameFX2 = a;
        EntityFlameFX entityFlameFX3 = a;
        entityFlameFX3.setPositionAndUpdate(entityFlameFX2.posY, entityFlameFX3.motionZ, a.prevPosX);
        entityFlameFX2.posY *= (double)0.96f;
        entityFlameFX2.motionZ *= (double)0.96f;
        entityFlameFX2.prevPosX *= (double)0.96f;
        if (entityFlameFX2.isCollidedHorizontally) {
            EntityFlameFX entityFlameFX4 = a;
            entityFlameFX4.posY *= (double)0.7f;
            entityFlameFX4.prevPosX *= (double)0.7f;
        }
    }
}

