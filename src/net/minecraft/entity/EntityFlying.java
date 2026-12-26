/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityFlying
extends EntityLiving {
    @Override
    public boolean isOnLadder() {
        return false;
    }

    @Override
    public void updateFallState(double a, boolean a2, Block a3, BlockPos a4) {
    }

    @Override
    public void fall(float a, float a2) {
    }

    public EntityFlying(World a) {
        super(a);
        EntityFlying a2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void moveEntityWithHeading(float a, float a2) {
        float f;
        EntityFlying entityFlying;
        EntityFlying a3;
        if (a3.canBeCollidedWith()) {
            EntityFlying entityFlying2 = a3;
            entityFlying = entityFlying2;
            entityFlying2.moveFlying(a, a2, 0.02f);
            EntityFlying entityFlying3 = a3;
            entityFlying3.setPositionAndUpdate(entityFlying2.dead, entityFlying3.jumpMovementFactor, a3.prevPosX);
            entityFlying2.dead *= (double)0.8f;
            entityFlying2.jumpMovementFactor *= (double)0.8f;
            entityFlying2.prevPosX *= (double)0.8f;
        } else if (a3.canBePushed()) {
            EntityFlying entityFlying4 = a3;
            entityFlying = entityFlying4;
            entityFlying4.moveFlying(a, a2, 0.02f);
            EntityFlying entityFlying5 = a3;
            entityFlying5.setPositionAndUpdate(entityFlying4.dead, entityFlying5.jumpMovementFactor, a3.prevPosX);
            entityFlying4.dead *= 0.5;
            entityFlying4.jumpMovementFactor *= 0.5;
            entityFlying4.prevPosX *= 0.5;
        } else {
            void a4;
            float a5 = 0.91f;
            if (a3.prevLimbSwingAmount) {
                a5 = a3.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a3.bodyHelper), (int)(MathHelper.floor_double((double)a3.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a3.limbSwingAmount))).getBlock().blockParticleGravity * 0.91f;
            }
            float f2 = a5;
            float f3 = 0.16277136f / (f2 * f2 * a5);
            EntityFlying entityFlying6 = a3;
            entityFlying6.moveFlying(a, a2, entityFlying6.prevLimbSwingAmount ? 0.1f * a4 : 0.02f);
            a5 = 0.91f;
            if (a3.prevLimbSwingAmount) {
                a5 = a3.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a3.bodyHelper), (int)(MathHelper.floor_double((double)a3.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a3.limbSwingAmount))).getBlock().blockParticleGravity * 0.91f;
            }
            EntityFlying entityFlying7 = a3;
            entityFlying = entityFlying7;
            EntityFlying entityFlying8 = a3;
            entityFlying8.setPositionAndUpdate(entityFlying7.dead, entityFlying8.jumpMovementFactor, a3.prevPosX);
            entityFlying7.dead *= (double)a5;
            entityFlying7.jumpMovementFactor *= (double)a5;
            entityFlying7.prevPosX *= (double)a5;
        }
        entityFlying.rotationYawHead = a3.experienceValue;
        EntityFlying entityFlying9 = a3;
        double a6 = a3.bodyHelper - entityFlying9.posX;
        double a7 = entityFlying9.limbSwingAmount - a3.equipmentDropChances;
        double d = a6;
        double d2 = a7;
        float a8 = MathHelper.sqrt_double(d * d + d2 * d2) * 4.0f;
        if (f > 1.0f) {
            a8 = 1.0f;
        }
        EntityFlying entityFlying10 = a3;
        entityFlying10.experienceValue += (a8 - a3.experienceValue) * 0.4f;
        entityFlying10.jumpMovementFactor += a3.experienceValue;
    }
}

