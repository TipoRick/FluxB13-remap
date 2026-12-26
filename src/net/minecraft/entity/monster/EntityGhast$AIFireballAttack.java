/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityGhast$AIFireballAttack
extends EntityAIBase {
    private EntityGhast parentEntity;
    public int attackTimer;

    @Override
    public void startExecuting() {
        EntityGhast$AIFireballAttack a;
        a.parentEntity.setAttacking(false);
    }

    @Override
    public boolean shouldExecute() {
        EntityGhast$AIFireballAttack a;
        if (a.parentEntity.getAttackTarget() != null) {
            return true;
        }
        return false;
    }

    public EntityGhast$AIFireballAttack(EntityGhast entityGhast) {
        EntityGhast$AIFireballAttack a;
        a.parentEntity = entityGhast;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void resetTask() {
        double a;
        EntityGhast$AIFireballAttack a2;
        EntityLivingBase a3 = a2.parentEntity.getAttackTarget();
        double d = a = 64.0;
        if (a3.getDistanceSqToEntity(a2.parentEntity) < d * d && a2.parentEntity.method1993(a3)) {
            EntityGhast$AIFireballAttack entityGhast$AIFireballAttack = a2;
            World a4 = entityGhast$AIFireballAttack.parentEntity.worldObj;
            ++entityGhast$AIFireballAttack.attackTimer;
            if (entityGhast$AIFireballAttack.attackTimer == 10) {
                a4.playAuxSFXAtEntity(null, 1007, new BlockPos(a2.parentEntity), 0);
            }
            if (a2.attackTimer == 20) {
                void a5;
                void a6;
                double a7 = 4.0;
                Vec3 vec3 = a2.parentEntity.getLook(1.0f);
                EntityLivingBase entityLivingBase = a3;
                float a8 = entityLivingBase.movedDistance - (a2.parentEntity.bodyHelper + vec3.zCoord * a7);
                EntityLivingBase entityLivingBase2 = a3;
                double a9 = entityLivingBase.getEntityBoundingBox().minZ + (double)(entityLivingBase2.width / 2.0f) - (0.5 + a2.parentEntity.entityLivingToAttack + (double)(a2.parentEntity.width / 2.0f));
                float a10 = entityLivingBase2.limbSwingAmount - (a2.parentEntity.limbSwingAmount + a6.xCoord * a7);
                a4.playAuxSFXAtEntity(null, 1008, new BlockPos(a2.parentEntity), 0);
                EntityLargeFireball entityLargeFireball = new EntityLargeFireball(a4, a2.parentEntity, a8, a9, a10);
                EntityGhast$AIFireballAttack entityGhast$AIFireballAttack2 = a2;
                a5.explosionPower = a2.parentEntity.getFireballStrength();
                a5.lastTickPosX = entityGhast$AIFireballAttack2.parentEntity.bodyHelper + a6.zCoord * a7;
                a5.motionY = entityGhast$AIFireballAttack2.parentEntity.entityLivingToAttack + (double)(a2.parentEntity.width / 2.0f) + 0.5;
                a5.posZ = a2.parentEntity.limbSwingAmount + a6.xCoord * a7;
                a4.spawnEntityInWorld((Entity)a5);
                a2.attackTimer = -40;
            }
        } else if (a2.attackTimer > 0) {
            --a2.attackTimer;
        }
        EntityGhast$AIFireballAttack entityGhast$AIFireballAttack = a2;
        entityGhast$AIFireballAttack.parentEntity.setAttacking(entityGhast$AIFireballAttack.attackTimer > 10);
    }

    @Override
    public void updateTask() {
        a.attackTimer = 0;
    }
}

