/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.List;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityAnimal;

public class EntityAIFollowParent
extends EntityAIBase {
    public EntityAnimal childAnimal;
    public EntityAnimal parentAnimal;
    private int delayCounter;
    public double moveSpeed;

    @Override
    public void startExecuting() {
        a.childAnimal = null;
    }

    @Override
    public boolean shouldExecute() {
        double d;
        EntityAIFollowParent a;
        if (a.parentAnimal.getGrowingAge() >= 0) {
            return false;
        }
        if (!a.childAnimal.isPlayerSleeping()) {
            return false;
        }
        EntityAIFollowParent entityAIFollowParent = a;
        double a2 = entityAIFollowParent.parentAnimal.getDistanceSqToEntity(entityAIFollowParent.childAnimal);
        if (d >= 9.0 && a2 <= 256.0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIFollowParent a;
        if (a.parentAnimal.getGrowingAge() >= 0) {
            return false;
        }
        List a2 = a.parentAnimal.worldObj.getEntitiesWithinAABB(a.parentAnimal.getClass(), a.parentAnimal.getEntityBoundingBox().offset(8.0, 4.0, 8.0));
        EntityAnimal a3 = null;
        double a4 = Double.MAX_VALUE;
        for (EntityAnimal a5 : a2) {
            double d;
            if (a5.getGrowingAge() < 0) continue;
            double a6 = a.parentAnimal.getDistanceSqToEntity(a5);
            if (!(d <= a4)) continue;
            a4 = a6;
            a3 = a5;
        }
        if (a3 == null) {
            return false;
        }
        if (a4 < 9.0) {
            return false;
        }
        a.childAnimal = a3;
        return true;
    }

    @Override
    public void resetTask() {
        EntityAIFollowParent a;
        if (--a.delayCounter <= 0) {
            a.delayCounter = 10;
            EntityAIFollowParent entityAIFollowParent = a;
            a.parentAnimal.getNavigator().tryMoveToEntityLiving(entityAIFollowParent.childAnimal, entityAIFollowParent.moveSpeed);
        }
    }

    @Override
    public void updateTask() {
        a.delayCounter = 0;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIFollowParent(EntityAnimal entityAnimal, double d) {
        void a;
        EntityAIFollowParent a2;
        EntityAIFollowParent entityAIFollowParent = a2;
        entityAIFollowParent.parentAnimal = a;
        entityAIFollowParent.moveSpeed = d;
    }
}

