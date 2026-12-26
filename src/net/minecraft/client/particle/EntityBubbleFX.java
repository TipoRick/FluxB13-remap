/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityBubbleFX
extends EntityFX {
    @Override
    public void onUpdate() {
        EntityBubbleFX a;
        EntityBubbleFX entityBubbleFX = a;
        entityBubbleFX.posX = entityBubbleFX.particleTextureJitterX;
        entityBubbleFX.entityRiderPitchDelta = entityBubbleFX.motionY;
        entityBubbleFX.entityRiderYawDelta = entityBubbleFX.posZ;
        entityBubbleFX.motionZ += 0.002;
        entityBubbleFX.setPositionAndUpdate(entityBubbleFX.posY, a.motionZ, a.prevPosX);
        entityBubbleFX.posY *= (double)0.85f;
        entityBubbleFX.motionZ *= (double)0.85f;
        entityBubbleFX.prevPosX *= (double)0.85f;
        if (entityBubbleFX.worldObj.getBlockState(new BlockPos(a)).getBlock().getMaterial() != Material.coral) {
            a.preparePlayerToSpawn();
        }
        int n = a.particleTextureIndexX;
        a.particleTextureIndexX = n - 1;
        if (n <= 0) {
            a.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityBubbleFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntityBubbleFX a8;
        EntityBubbleFX entityBubbleFX = a8;
        EntityBubbleFX entityBubbleFX2 = a8;
        EntityBubbleFX entityBubbleFX3 = a8;
        EntityBubbleFX entityBubbleFX4 = a8;
        super((World)a7, (double)a6, (double)a5, (double)a4, (double)a3, (double)a2, (double)a);
        a8.particleScale = 1.0f;
        entityBubbleFX4.particleGreen = 1.0f;
        entityBubbleFX4.particleRed = 1.0f;
        entityBubbleFX3.setParticleTextureIndex(32);
        entityBubbleFX3.setAngles(0.02f, 0.02f);
        entityBubbleFX3.particleAlpha *= a8.particleGravity.nextFloat() * 0.6f + 0.2f;
        entityBubbleFX2.posY = a3 * (double)0.2f + (Math.random() * 2.0 - 1.0) * (double)0.02f;
        entityBubbleFX2.motionZ = a2 * (double)0.2f + (Math.random() * 2.0 - 1.0) * (double)0.02f;
        entityBubbleFX.prevPosX = a * (double)0.2f + (Math.random() * 2.0 - 1.0) * (double)0.02f;
        entityBubbleFX.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
    }
}

