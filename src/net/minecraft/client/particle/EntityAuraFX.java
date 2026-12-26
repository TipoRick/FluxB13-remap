/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public class EntityAuraFX
extends EntityFX {
    @Override
    public void onUpdate() {
        EntityAuraFX a;
        EntityAuraFX entityAuraFX = a;
        entityAuraFX.posX = entityAuraFX.particleTextureJitterX;
        entityAuraFX.entityRiderPitchDelta = entityAuraFX.motionY;
        entityAuraFX.entityRiderYawDelta = entityAuraFX.posZ;
        entityAuraFX.setPositionAndUpdate(entityAuraFX.posY, a.motionZ, a.prevPosX);
        entityAuraFX.posY *= 0.99;
        entityAuraFX.motionZ *= 0.99;
        entityAuraFX.prevPosX *= 0.99;
        int n = entityAuraFX.particleTextureIndexX;
        entityAuraFX.particleTextureIndexX = n - 1;
        if (n <= 0) {
            a.preparePlayerToSpawn();
        }
    }

    public EntityAuraFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        float a8;
        EntityAuraFX a9;
        EntityAuraFX entityAuraFX = a9;
        super(a, a2, a3, a4, a5, a6, a7);
        entityAuraFX.particleScale = a8 = entityAuraFX.particleGravity.nextFloat() * 0.1f + 0.2f;
        entityAuraFX.particleGreen = a8;
        entityAuraFX.particleRed = a8;
        entityAuraFX.setParticleTextureIndex(0);
        entityAuraFX.setAngles(0.02f, 0.02f);
        entityAuraFX.particleAlpha *= a9.particleGravity.nextFloat() * 0.6f + 0.5f;
        entityAuraFX.posY *= (double)0.02f;
        entityAuraFX.motionZ *= (double)0.02f;
        entityAuraFX.prevPosX *= (double)0.02f;
        entityAuraFX.particleTextureIndexX = (int)(20.0 / (Math.random() * 0.8 + 0.2));
        entityAuraFX.particleGreen = true;
    }
}

