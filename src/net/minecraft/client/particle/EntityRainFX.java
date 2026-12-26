/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityRainFX
extends EntityFX {
    /*
     * WARNING - void declaration
     */
    public EntityRainFX(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityRainFX a5;
        EntityRainFX entityRainFX = a5;
        EntityRainFX entityRainFX2 = a5;
        EntityRainFX entityRainFX3 = a5;
        EntityRainFX entityRainFX4 = a5;
        super((World)a4, (double)a3, (double)a2, (double)a, 0.0, 0.0, 0.0);
        entityRainFX4.posY *= (double)0.3f;
        a5.motionZ = Math.random() * (double)0.2f + (double)0.1f;
        a5.prevPosX *= (double)0.3f;
        a5.particleScale = 1.0f;
        entityRainFX3.particleGreen = 1.0f;
        entityRainFX3.particleRed = 1.0f;
        entityRainFX2.setParticleTextureIndex(19 + a5.particleGravity.nextInt(4));
        entityRainFX2.setAngles(0.01f, 0.01f);
        entityRainFX.particleGravity = 0.06f;
        entityRainFX.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
    }

    @Override
    public void onUpdate() {
        EntityRainFX a;
        EntityRainFX entityRainFX = a;
        entityRainFX.posX = entityRainFX.particleTextureJitterX;
        entityRainFX.entityRiderPitchDelta = entityRainFX.motionY;
        entityRainFX.entityRiderYawDelta = entityRainFX.posZ;
        entityRainFX.motionZ -= (double)a.particleGravity;
        entityRainFX.setPositionAndUpdate(entityRainFX.posY, a.motionZ, a.prevPosX);
        entityRainFX.posY *= (double)0.98f;
        entityRainFX.motionZ *= (double)0.98f;
        entityRainFX.prevPosX *= (double)0.98f;
        int n = entityRainFX.particleTextureIndexX;
        entityRainFX.particleTextureIndexX = n - 1;
        if (n <= 0) {
            a.preparePlayerToSpawn();
        }
        if (a.isCollidedHorizontally) {
            if (Math.random() < 0.5) {
                a.preparePlayerToSpawn();
            }
            EntityRainFX entityRainFX2 = a;
            entityRainFX2.posY *= (double)0.7f;
            entityRainFX2.prevPosX *= (double)0.7f;
        }
        BlockPos a2 = new BlockPos(a);
        IBlockState a3 = a.worldObj.getBlockState(a2);
        Block a4 = a3.getBlock();
        a4.setBlockBoundsBasedOnState(a.worldObj, a2);
        Material a5 = a3.getBlock().getMaterial();
        if (a5.blocksLight() || a5.getCanBurn()) {
            EntityRainFX entityRainFX3;
            double a6 = 0.0;
            if (a3.getBlock() instanceof BlockLiquid) {
                a6 = 1.0f - BlockLiquid.getLiquidHeightPercent((Integer)a3.getValue(BlockLiquid.LEVEL));
                entityRainFX3 = a;
            } else {
                a6 = a4.getBlockBoundsMinY();
                entityRainFX3 = a;
            }
            double a7 = (double)MathHelper.floor_double(entityRainFX3.motionY) + a6;
            if (a.motionY < a7) {
                a.preparePlayerToSpawn();
            }
        }
    }
}

