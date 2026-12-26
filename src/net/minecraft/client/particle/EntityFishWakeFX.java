/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public class EntityFishWakeFX
extends EntityFX {
    /*
     * WARNING - void declaration
     */
    public EntityFishWakeFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        EntityFishWakeFX a7;
        EntityFishWakeFX entityFishWakeFX = a7;
        EntityFishWakeFX entityFishWakeFX2 = a7;
        EntityFishWakeFX entityFishWakeFX3 = a7;
        EntityFishWakeFX entityFishWakeFX4 = a7;
        super((World)a6, (double)a5, (double)a4, (double)a3, 0.0, 0.0, 0.0);
        entityFishWakeFX4.posY *= (double)0.3f;
        entityFishWakeFX4.motionZ = Math.random() * (double)0.2f + (double)0.1f;
        entityFishWakeFX4.prevPosX *= (double)0.3f;
        entityFishWakeFX3.particleScale = 1.0f;
        entityFishWakeFX3.particleGreen = 1.0f;
        a7.particleRed = 1.0f;
        a7.setParticleTextureIndex(19);
        a7.setAngles(0.01f, 0.01f);
        a7.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        entityFishWakeFX2.particleGravity = 0.0f;
        entityFishWakeFX2.posY = a2;
        entityFishWakeFX.motionZ = a;
        entityFishWakeFX.prevPosX = d6;
    }

    @Override
    public void onUpdate() {
        EntityFishWakeFX a;
        EntityFishWakeFX entityFishWakeFX = a;
        EntityFishWakeFX entityFishWakeFX2 = a;
        EntityFishWakeFX entityFishWakeFX3 = a;
        entityFishWakeFX3.posX = entityFishWakeFX3.particleTextureJitterX;
        entityFishWakeFX3.entityRiderPitchDelta = entityFishWakeFX3.motionY;
        entityFishWakeFX3.entityRiderYawDelta = entityFishWakeFX3.posZ;
        entityFishWakeFX3.motionZ -= (double)a.particleGravity;
        entityFishWakeFX3.setPositionAndUpdate(entityFishWakeFX3.posY, a.motionZ, a.prevPosX);
        entityFishWakeFX3.posY *= (double)0.98f;
        entityFishWakeFX3.motionZ *= (double)0.98f;
        entityFishWakeFX2.prevPosX *= (double)0.98f;
        int a2 = 60 - a.particleTextureIndexX;
        float f = (float)a2 * 0.001f;
        entityFishWakeFX.setAngles(f, f);
        entityFishWakeFX2.setParticleTextureIndex(19 + a2 % 4);
        int n = entityFishWakeFX.particleTextureIndexX;
        entityFishWakeFX.particleTextureIndexX = n - 1;
        if (n <= 0) {
            a.preparePlayerToSpawn();
        }
    }
}

