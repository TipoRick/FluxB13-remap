/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityDropParticleFX
extends EntityFX {
    private Material materialType;
    private int bobTimer;

    public EntityDropParticleFX(World a, double a2, double a3, double a4, Material a5) {
        EntityDropParticleFX entityDropParticleFX;
        EntityDropParticleFX a6;
        EntityDropParticleFX entityDropParticleFX2 = a6;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        a6.prevPosX = 0.0;
        entityDropParticleFX2.motionZ = 0.0;
        entityDropParticleFX2.posY = 0.0;
        if (a5 == Material.coral) {
            entityDropParticleFX = a6;
            a6.particleScale = 0.0f;
            a6.particleGreen = 0.0f;
            a6.particleRed = 1.0f;
        } else {
            entityDropParticleFX = a6;
            EntityDropParticleFX entityDropParticleFX3 = a6;
            a6.particleScale = 1.0f;
            entityDropParticleFX3.particleGreen = 0.0f;
            entityDropParticleFX3.particleRed = 0.0f;
        }
        entityDropParticleFX.setParticleTextureIndex(113);
        EntityDropParticleFX entityDropParticleFX4 = a6;
        EntityDropParticleFX entityDropParticleFX5 = a6;
        EntityDropParticleFX entityDropParticleFX6 = a6;
        a6.setAngles(0.01f, 0.01f);
        a6.particleGravity = 0.06f;
        entityDropParticleFX6.materialType = a5;
        entityDropParticleFX6.bobTimer = 40;
        entityDropParticleFX5.particleTextureIndexX = (int)(64.0 / (Math.random() * 0.8 + 0.2));
        entityDropParticleFX5.prevPosX = 0.0;
        entityDropParticleFX4.motionZ = 0.0;
        entityDropParticleFX4.posY = 0.0;
    }

    @Override
    public int getBrightnessForRender(float a) {
        EntityDropParticleFX a2;
        if (a2.materialType == Material.coral) {
            return super.getBrightnessForRender(a);
        }
        return 257;
    }

    @Override
    public void onUpdate() {
        BlockPos a;
        IBlockState a2;
        Material a3;
        EntityDropParticleFX entityDropParticleFX;
        EntityDropParticleFX entityDropParticleFX2;
        EntityDropParticleFX a4;
        EntityDropParticleFX entityDropParticleFX3 = a4;
        entityDropParticleFX3.posX = entityDropParticleFX3.particleTextureJitterX;
        entityDropParticleFX3.entityRiderPitchDelta = entityDropParticleFX3.motionY;
        entityDropParticleFX3.materialType = (Material)entityDropParticleFX3.posZ;
        if (entityDropParticleFX3.materialType == Material.coral) {
            entityDropParticleFX2 = a4;
            a4.particleScale = 0.2f;
            a4.particleGreen = 0.3f;
            a4.particleRed = 1.0f;
        } else {
            entityDropParticleFX2 = a4;
            a4.particleScale = 1.0f;
            a4.particleGreen = 16.0f / (float)(40 - a4.bobTimer + 16);
            a4.particleRed = 4.0f / (float)(40 - a4.bobTimer + 8);
        }
        entityDropParticleFX2.motionZ -= (double)a4.particleGravity;
        int n = a4.bobTimer;
        a4.bobTimer = n - 1;
        if (n > 0) {
            EntityDropParticleFX entityDropParticleFX4 = a4;
            entityDropParticleFX = entityDropParticleFX4;
            EntityDropParticleFX entityDropParticleFX5 = a4;
            entityDropParticleFX5.posY *= 0.02;
            entityDropParticleFX5.motionZ *= 0.02;
            entityDropParticleFX4.prevPosX *= 0.02;
            entityDropParticleFX4.setParticleTextureIndex(113);
        } else {
            EntityDropParticleFX entityDropParticleFX6 = a4;
            entityDropParticleFX = entityDropParticleFX6;
            entityDropParticleFX6.setParticleTextureIndex(112);
        }
        entityDropParticleFX.setPositionAndUpdate(a4.posY, a4.motionZ, a4.prevPosX);
        EntityDropParticleFX entityDropParticleFX7 = a4;
        entityDropParticleFX7.posY *= (double)0.98f;
        entityDropParticleFX7.motionZ *= (double)0.98f;
        entityDropParticleFX7.prevPosX *= (double)0.98f;
        int n2 = entityDropParticleFX7.particleTextureIndexX;
        entityDropParticleFX7.particleTextureIndexX = n2 - 1;
        if (n2 <= 0) {
            a4.preparePlayerToSpawn();
        }
        if (a4.isCollidedHorizontally) {
            EntityDropParticleFX entityDropParticleFX8;
            if (a4.materialType == Material.coral) {
                EntityDropParticleFX entityDropParticleFX9 = a4;
                entityDropParticleFX9.preparePlayerToSpawn();
                EntityDropParticleFX entityDropParticleFX10 = a4;
                entityDropParticleFX8 = entityDropParticleFX10;
                entityDropParticleFX9.worldObj.spawnParticle(EnumParticleTypes.SPELL_MOB_AMBIENT, entityDropParticleFX10.particleTextureJitterX, a4.motionY, a4.posZ, 0.0, 0.0, 0.0, new int[0]);
            } else {
                EntityDropParticleFX entityDropParticleFX11 = a4;
                entityDropParticleFX8 = entityDropParticleFX11;
                entityDropParticleFX11.setParticleTextureIndex(114);
            }
            entityDropParticleFX8.posY *= (double)0.7f;
            a4.prevPosX *= (double)0.7f;
        }
        if ((a3 = (a2 = a4.worldObj.getBlockState(a = new BlockPos(a4))).getBlock().getMaterial()).blocksLight() || a3.getCanBurn()) {
            double a5 = 0.0;
            if (a2.getBlock() instanceof BlockLiquid) {
                a5 = BlockLiquid.getLiquidHeightPercent((Integer)a2.getValue(BlockLiquid.LEVEL));
            }
            EntityDropParticleFX entityDropParticleFX12 = a4;
            double a6 = (double)(MathHelper.floor_double(entityDropParticleFX12.motionY) + 1) - a5;
            if (entityDropParticleFX12.motionY < a6) {
                a4.preparePlayerToSpawn();
            }
        }
    }

    @Override
    public float getBrightness(float a) {
        EntityDropParticleFX a2;
        if (a2.materialType == Material.coral) {
            return super.getBrightness(a);
        }
        return 1.0f;
    }
}

