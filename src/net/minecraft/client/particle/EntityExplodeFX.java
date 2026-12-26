/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public class EntityExplodeFX
extends EntityFX {
    public EntityExplodeFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        EntityExplodeFX a8;
        EntityExplodeFX entityExplodeFX = a8;
        super(a, a2, a3, a4, a5, a6, a7);
        a8.posY = a5 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        entityExplodeFX.motionZ = a6 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        entityExplodeFX.prevPosX = a7 + (Math.random() * 2.0 - 1.0) * (double)0.05f;
        a8.particleGreen = a8.particleRed = a8.particleGravity.nextFloat() * 0.3f + 0.7f;
        a8.particleScale = a8.particleRed;
        EntityExplodeFX entityExplodeFX2 = a8;
        entityExplodeFX2.particleAlpha = a8.particleGravity.nextFloat() * a8.particleGravity.nextFloat() * 6.0f + 1.0f;
        entityExplodeFX2.particleTextureIndexX = (int)(16.0 / ((double)a8.particleGravity.nextFloat() * 0.8 + 0.2)) + 2;
    }

    @Override
    public void onUpdate() {
        EntityExplodeFX a;
        EntityExplodeFX entityExplodeFX = a;
        entityExplodeFX.posX = entityExplodeFX.particleTextureJitterX;
        entityExplodeFX.entityRiderPitchDelta = entityExplodeFX.motionY;
        entityExplodeFX.entityRiderYawDelta = entityExplodeFX.posZ;
        int n = entityExplodeFX.particleMaxAge;
        entityExplodeFX.particleMaxAge = n + 1;
        if (n >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityExplodeFX entityExplodeFX2 = a;
        EntityExplodeFX entityExplodeFX3 = a;
        entityExplodeFX2.setParticleTextureIndex(7 - entityExplodeFX3.particleMaxAge * 8 / a.particleTextureIndexX);
        entityExplodeFX3.motionZ += 0.004;
        entityExplodeFX2.setPositionAndUpdate(entityExplodeFX2.posY, a.motionZ, a.prevPosX);
        entityExplodeFX2.posY *= (double)0.9f;
        entityExplodeFX2.motionZ *= (double)0.9f;
        entityExplodeFX2.prevPosX *= (double)0.9f;
        if (entityExplodeFX2.isCollidedHorizontally) {
            EntityExplodeFX entityExplodeFX4 = a;
            entityExplodeFX4.posY *= (double)0.7f;
            entityExplodeFX4.prevPosX *= (double)0.7f;
        }
    }
}

