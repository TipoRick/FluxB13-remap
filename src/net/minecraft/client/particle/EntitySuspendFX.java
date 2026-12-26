/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntitySuspendFX
extends EntityFX {
    /*
     * WARNING - void declaration
     */
    public EntitySuspendFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntitySuspendFX a8;
        EntitySuspendFX entitySuspendFX = a8;
        EntitySuspendFX entitySuspendFX2 = a8;
        EntitySuspendFX entitySuspendFX3 = a8;
        EntitySuspendFX entitySuspendFX4 = a8;
        super((World)a7, (double)a6, (double)(a5 - 0.125), (double)a4, (double)a3, (double)a2, (double)a);
        a8.particleScale = 0.4f;
        entitySuspendFX4.particleGreen = 0.4f;
        entitySuspendFX4.particleRed = 0.7f;
        entitySuspendFX3.setParticleTextureIndex(0);
        entitySuspendFX3.setAngles(0.01f, 0.01f);
        entitySuspendFX3.particleAlpha *= a8.particleGravity.nextFloat() * 0.6f + 0.2f;
        entitySuspendFX2.posY = a3 * 0.0;
        entitySuspendFX2.motionZ = a2 * 0.0;
        entitySuspendFX.prevPosX = a * 0.0;
        entitySuspendFX.particleTextureIndexX = (int)(16.0 / (Math.random() * 0.8 + 0.2));
    }

    @Override
    public void onUpdate() {
        EntitySuspendFX a;
        EntitySuspendFX entitySuspendFX = a;
        entitySuspendFX.posX = entitySuspendFX.particleTextureJitterX;
        entitySuspendFX.entityRiderPitchDelta = entitySuspendFX.motionY;
        entitySuspendFX.entityRiderYawDelta = entitySuspendFX.posZ;
        entitySuspendFX.setPositionAndUpdate(entitySuspendFX.posY, a.motionZ, a.prevPosX);
        if (entitySuspendFX.worldObj.getBlockState(new BlockPos(a)).getBlock().getMaterial() != Material.coral) {
            a.preparePlayerToSpawn();
        }
        int n = a.particleTextureIndexX;
        a.particleTextureIndexX = n - 1;
        if (n <= 0) {
            a.preparePlayerToSpawn();
        }
    }
}

