/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityCloudFX
extends EntityFX {
    public float field_70569_a;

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
        EntityCloudFX a8;
        EntityCloudFX entityCloudFX = a8;
        float a9 = ((float)a8.field_70569_a + a7) / (float)a8.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        entityCloudFX.particleAlpha = entityCloudFX.field_70569_a * a9;
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public EntityCloudFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        EntityCloudFX a8;
        EntityCloudFX entityCloudFX = a8;
        EntityCloudFX entityCloudFX2 = a8;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        float a9 = 2.5f;
        entityCloudFX.posY *= (double)0.1f;
        entityCloudFX2.motionZ *= (double)0.1f;
        entityCloudFX.prevPosX *= (double)0.1f;
        entityCloudFX.posY += a5;
        entityCloudFX.motionZ += a6;
        entityCloudFX.prevPosX += a7;
        entityCloudFX.particleGreen = entityCloudFX.particleRed = 1.0f - (float)(Math.random() * (double)0.3f);
        entityCloudFX.particleScale = entityCloudFX.particleRed;
        EntityCloudFX entityCloudFX3 = a8;
        EntityCloudFX entityCloudFX4 = a8;
        entityCloudFX4.particleAlpha *= 0.75f;
        entityCloudFX4.particleAlpha *= a9;
        entityCloudFX3.field_70569_a = entityCloudFX4.particleAlpha;
        entityCloudFX3.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.3));
        a8.particleTextureIndexX = (int)((float)a8.particleTextureIndexX * a9);
        a8.particleGreen = false;
    }

    @Override
    public void onUpdate() {
        EntityCloudFX a;
        EntityCloudFX entityCloudFX = a;
        entityCloudFX.posX = entityCloudFX.particleTextureJitterX;
        entityCloudFX.entityRiderPitchDelta = entityCloudFX.motionY;
        entityCloudFX.entityRiderYawDelta = entityCloudFX.posZ;
        float f = entityCloudFX.field_70569_a;
        entityCloudFX.field_70569_a = f + true;
        if (f >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityCloudFX entityCloudFX2 = a;
        EntityCloudFX entityCloudFX3 = a;
        entityCloudFX3.setParticleTextureIndex(7 - a.field_70569_a * 8 / entityCloudFX3.particleTextureIndexX);
        EntityCloudFX entityCloudFX4 = a;
        entityCloudFX4.setPositionAndUpdate(entityCloudFX2.posY, entityCloudFX4.motionZ, a.prevPosX);
        entityCloudFX2.posY *= (double)0.96f;
        entityCloudFX2.motionZ *= (double)0.96f;
        entityCloudFX2.prevPosX *= (double)0.96f;
        EntityPlayer a2 = entityCloudFX2.worldObj.getClosestPlayerToEntity(a, 2.0);
        if (a2 != null && a.motionY > a2.getEntityBoundingBox().minZ) {
            EntityCloudFX entityCloudFX5 = a;
            entityCloudFX5.motionY += (a2.getEntityBoundingBox().minZ - a.motionY) * 0.2;
            entityCloudFX5.motionZ += (a2.itemInUseCount - a.motionZ) * 0.2;
            entityCloudFX5.setPosition(entityCloudFX5.particleTextureJitterX, a.motionY, a.posZ);
        }
        if (a.isCollidedHorizontally) {
            EntityCloudFX entityCloudFX6 = a;
            entityCloudFX6.posY *= (double)0.7f;
            entityCloudFX6.prevPosX *= (double)0.7f;
        }
    }
}

