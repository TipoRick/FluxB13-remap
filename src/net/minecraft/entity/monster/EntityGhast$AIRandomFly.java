/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntityGhast;

public class EntityGhast$AIRandomFly
extends EntityAIBase {
    private EntityGhast parentEntity;

    @Override
    public boolean shouldExecute() {
        EntityGhast$AIRandomFly a;
        EntityMoveHelper a2 = a.parentEntity.getMoveHelper();
        if (!a2.isUpdating()) {
            return true;
        }
        EntityMoveHelper entityMoveHelper = a2;
        double a3 = entityMoveHelper.getSpeed() - a.parentEntity.bodyHelper;
        double a4 = entityMoveHelper.getZ() - a.parentEntity.entityLivingToAttack;
        double a5 = entityMoveHelper.getX() - a.parentEntity.limbSwingAmount;
        double d = a3;
        double d2 = a4;
        double d3 = a5;
        double a6 = d * d + d2 * d2 + d3 * d3;
        if (a6 < 1.0 || a6 > 3600.0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityGhast$AIRandomFly(EntityGhast entityGhast) {
        void a;
        EntityGhast$AIRandomFly a2;
        a2.parentEntity = a;
        a2.setMutexBits(1);
    }

    @Override
    public boolean continueExecuting() {
        return false;
    }

    @Override
    public void startExecuting() {
        EntityGhast$AIRandomFly a;
        EntityGhast$AIRandomFly entityGhast$AIRandomFly = a;
        Random a2 = entityGhast$AIRandomFly.parentEntity.getRNG();
        double a3 = entityGhast$AIRandomFly.parentEntity.bodyHelper + (double)((a2.nextFloat() * 2.0f - 1.0f) * 16.0f);
        double a4 = entityGhast$AIRandomFly.parentEntity.entityLivingToAttack + (double)((a2.nextFloat() * 2.0f - 1.0f) * 16.0f);
        double a5 = entityGhast$AIRandomFly.parentEntity.limbSwingAmount + (double)((a2.nextFloat() * 2.0f - 1.0f) * 16.0f);
        entityGhast$AIRandomFly.parentEntity.getMoveHelper().setMoveTo(a3, a4, a5, 1.0);
    }
}

