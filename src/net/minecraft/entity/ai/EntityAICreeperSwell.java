/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityCreeper;

public class EntityAICreeperSwell
extends EntityAIBase {
    public EntityCreeper swellingCreeper;
    public EntityLivingBase creeperAttackTarget;

    @Override
    public void startExecuting() {
        a.creeperAttackTarget = null;
    }

    @Override
    public void resetTask() {
        EntityAICreeperSwell a;
        if (a.creeperAttackTarget == null) {
            a.swellingCreeper.setCreeperState(-1);
            return;
        }
        EntityAICreeperSwell entityAICreeperSwell = a;
        if (entityAICreeperSwell.swellingCreeper.getDistanceSqToEntity(entityAICreeperSwell.creeperAttackTarget) > 49.0) {
            a.swellingCreeper.setCreeperState(-1);
            return;
        }
        EntityAICreeperSwell entityAICreeperSwell2 = a;
        if (!a.swellingCreeper.getEntitySenses().canSee(a.creeperAttackTarget)) {
            entityAICreeperSwell2.swellingCreeper.setCreeperState(-1);
            return;
        }
        entityAICreeperSwell2.swellingCreeper.setCreeperState(1);
    }

    @Override
    public boolean shouldExecute() {
        EntityAICreeperSwell a;
        EntityAICreeperSwell entityAICreeperSwell = a;
        EntityLivingBase a2 = entityAICreeperSwell.swellingCreeper.getAttackTarget();
        if (entityAICreeperSwell.swellingCreeper.getMaxFallHeight() > 0 || a2 != null && a.swellingCreeper.getDistanceSqToEntity(a2) < 9.0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAICreeperSwell(EntityCreeper entityCreeper) {
        void a;
        EntityAICreeperSwell a2;
        a2.swellingCreeper = a;
        a2.setMutexBits(1);
    }

    @Override
    public void updateTask() {
        EntityAICreeperSwell a;
        EntityAICreeperSwell entityAICreeperSwell = a;
        entityAICreeperSwell.swellingCreeper.getNavigator().onUpdateNavigation();
        entityAICreeperSwell.creeperAttackTarget = entityAICreeperSwell.swellingCreeper.getAttackTarget();
    }
}

