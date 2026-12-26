/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.util.MathHelper;

public class EntityGhast$AILookAround
extends EntityAIBase {
    private EntityGhast parentEntity;

    @Override
    public void updateTask() {
        double a;
        EntityGhast$AILookAround a2;
        if (a2.parentEntity.getAttackTarget() == null) {
            EntityGhast$AILookAround entityGhast$AILookAround = a2;
            entityGhast$AILookAround.parentEntity.cameraPitch = entityGhast$AILookAround.parentEntity.prevDistanceWalkedModified = -((float)MathHelper.abs_max(a2.parentEntity.dead, a2.parentEntity.prevPosX)) * 180.0f / (float)Math.PI;
            return;
        }
        EntityLivingBase a3 = a2.parentEntity.getAttackTarget();
        double d = a = 64.0;
        if (a3.getDistanceSqToEntity(a2.parentEntity) < d * d) {
            EntityLivingBase entityLivingBase = a3;
            float a4 = entityLivingBase.movedDistance - a2.parentEntity.bodyHelper;
            float a5 = entityLivingBase.limbSwingAmount - a2.parentEntity.limbSwingAmount;
            a2.parentEntity.cameraPitch = a2.parentEntity.prevDistanceWalkedModified = -((float)MathHelper.abs_max(a4, a5)) * 180.0f / (float)Math.PI;
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityGhast$AILookAround(EntityGhast entityGhast) {
        void a;
        EntityGhast$AILookAround a2;
        a2.parentEntity = a;
        a2.setMutexBits(2);
    }

    @Override
    public boolean shouldExecute() {
        return true;
    }
}

