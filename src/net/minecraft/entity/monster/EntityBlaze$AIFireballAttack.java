/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class EntityBlaze$AIFireballAttack
extends EntityAIBase {
    private int field_179467_b;
    private int field_179468_c;
    private EntityBlaze blaze;

    @Override
    public void startExecuting() {
        a.field_179467_b = 0;
    }

    /*
     * WARNING - void declaration
     */
    public EntityBlaze$AIFireballAttack(EntityBlaze entityBlaze) {
        void a;
        EntityBlaze$AIFireballAttack a2;
        a2.blaze = a;
        a2.setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityBlaze$AIFireballAttack a;
        EntityLivingBase a2 = a.blaze.getAttackTarget();
        if (a2 != null && a2.isPlayerSleeping()) {
            return true;
        }
        return false;
    }

    @Override
    public void resetTask() {
        EntityBlaze$AIFireballAttack a;
        a.blaze.setOnFire(false);
    }

    @Override
    public void updateTask() {
        EntityAIBase entityAIBase;
        double d;
        EntityBlaze$AIFireballAttack a;
        EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack = a;
        --entityBlaze$AIFireballAttack.field_179468_c;
        EntityLivingBase a2 = entityBlaze$AIFireballAttack.blaze.getAttackTarget();
        double a3 = entityBlaze$AIFireballAttack.blaze.getDistanceSqToEntity(a2);
        if (d < 4.0) {
            if (a.field_179468_c <= 0) {
                a.field_179468_c = 20;
                a.blaze.attackEntityAsMob(a2);
            }
            EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack2 = a;
            entityAIBase = entityBlaze$AIFireballAttack2;
            entityBlaze$AIFireballAttack2.blaze.getMoveHelper().setMoveTo(a2.movedDistance, (double)a2.entityLivingToAttack, a2.limbSwingAmount, 1.0);
        } else if (a3 < 256.0) {
            EntityLivingBase entityLivingBase = a2;
            float a4 = entityLivingBase.movedDistance - a.blaze.bodyHelper;
            double a5 = entityLivingBase.getEntityBoundingBox().minZ + (double)(a2.width / 2.0f) - (a.blaze.entityLivingToAttack + (double)(a.blaze.width / 2.0f));
            EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack3 = a;
            float a6 = entityLivingBase.limbSwingAmount - entityBlaze$AIFireballAttack3.blaze.limbSwingAmount;
            if (entityBlaze$AIFireballAttack3.field_179468_c <= 0) {
                EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack4;
                EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack5 = a;
                ++entityBlaze$AIFireballAttack5.field_179467_b;
                if (entityBlaze$AIFireballAttack5.field_179467_b == 1) {
                    EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack6 = a;
                    entityBlaze$AIFireballAttack4 = entityBlaze$AIFireballAttack6;
                    entityBlaze$AIFireballAttack6.field_179468_c = 60;
                    entityBlaze$AIFireballAttack6.blaze.setOnFire(true);
                } else if (a.field_179467_b <= 4) {
                    entityBlaze$AIFireballAttack4 = a;
                    a.field_179468_c = 6;
                } else {
                    entityBlaze$AIFireballAttack4 = a;
                    a.field_179468_c = 100;
                    a.field_179467_b = 0;
                    a.blaze.setOnFire(false);
                }
                if (entityBlaze$AIFireballAttack4.field_179467_b > 1) {
                    int a7;
                    float a8 = MathHelper.abs(MathHelper.sqrt_double(a3)) * 0.5f;
                    a.blaze.worldObj.playAuxSFXAtEntity(null, 1009, new BlockPos((int)a.blaze.bodyHelper, (int)a.blaze.entityLivingToAttack, (int)a.blaze.limbSwingAmount), 0);
                    int n = a7 = 0;
                    while (true) {
                        if (n >= true) break;
                        EntitySmallFireball a9 = new EntitySmallFireball(a.blaze.worldObj, a.blaze, a4 + a.blaze.getRNG().nextGaussian() * (double)a8, a5, a6 + a.blaze.getRNG().nextGaussian() * (double)a8);
                        EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack7 = a;
                        new EntitySmallFireball(a.blaze.worldObj, a.blaze, a4 + a.blaze.getRNG().nextGaussian() * (double)a8, a5, a6 + a.blaze.getRNG().nextGaussian() * (double)a8).motionY = entityBlaze$AIFireballAttack7.blaze.entityLivingToAttack + (double)(a.blaze.width / 2.0f) + 0.5;
                        entityBlaze$AIFireballAttack7.blaze.worldObj.spawnEntityInWorld(a9);
                        n = ++a7;
                    }
                }
            }
            EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack8 = a;
            entityAIBase = entityBlaze$AIFireballAttack8;
            entityBlaze$AIFireballAttack8.blaze.getLookHelper().setLookPositionWithEntity(a2, 10.0f, 10.0f);
        } else {
            EntityBlaze$AIFireballAttack entityBlaze$AIFireballAttack9 = a;
            entityAIBase = entityBlaze$AIFireballAttack9;
            entityBlaze$AIFireballAttack9.blaze.getNavigator().onUpdateNavigation();
            entityBlaze$AIFireballAttack9.blaze.getMoveHelper().setMoveTo(a2.movedDistance, (double)a2.entityLivingToAttack, a2.limbSwingAmount, 1.0);
        }
        entityAIBase();
    }
}

