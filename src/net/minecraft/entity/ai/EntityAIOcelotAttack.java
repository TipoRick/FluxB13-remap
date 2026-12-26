/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.world.World;

public class EntityAIOcelotAttack
extends EntityAIBase {
    public EntityLiving theEntity;
    public World theWorld;
    public int attackCountdown;
    public EntityLivingBase theVictim;

    @Override
    public void resetTask() {
        EntityAIOcelotAttack entityAIOcelotAttack;
        EntityAIOcelotAttack a;
        EntityAIOcelotAttack entityAIOcelotAttack2 = this;
        EntityAIOcelotAttack entityAIOcelotAttack3 = a;
        entityAIOcelotAttack2.theEntity.getLookHelper().setLookPositionWithEntity(entityAIOcelotAttack3.theVictim, 30.0f, 30.0f);
        double a2 = (double)(entityAIOcelotAttack2.theEntity.senses * 2.0f * a.theEntity.senses * 2.0f);
        double a3 = entityAIOcelotAttack3.theEntity.getDistanceSq(a.theVictim.movedDistance, a.theVictim.getEntityBoundingBox().minZ, a.theVictim.limbSwingAmount);
        double a4 = 0.8;
        if (a3 > a2 && a3 < 16.0) {
            a4 = 1.33;
            entityAIOcelotAttack = a;
        } else {
            if (a3 < 225.0) {
                a4 = 0.6;
            }
            entityAIOcelotAttack = a;
        }
        entityAIOcelotAttack.theEntity.getNavigator().tryMoveToEntityLiving(a.theVictim, a4);
        a.attackCountdown = Math.max(a.attackCountdown - 1, 0);
        if (a3 <= a2 && a.attackCountdown <= 0) {
            a.attackCountdown = 20;
            a.theEntity.attackEntityAsMob(a.theVictim);
        }
    }

    @Override
    public void updateTask() {
        EntityAIOcelotAttack a;
        a.theVictim = null;
        a.theEntity.getNavigator().onUpdateNavigation();
    }

    @Override
    public boolean shouldExecute() {
        EntityAIOcelotAttack a;
        if (!a.theVictim.isPlayerSleeping()) {
            return false;
        }
        EntityAIOcelotAttack entityAIOcelotAttack = a;
        if (entityAIOcelotAttack.theEntity.getDistanceSqToEntity(entityAIOcelotAttack.theVictim) > 225.0) {
            return false;
        }
        if (!a.theEntity.getNavigator().canNavigate() || a.continueExecuting()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIOcelotAttack a;
        EntityLivingBase a2 = a.theEntity.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        a.theVictim = a2;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIOcelotAttack(EntityLiving entityLiving) {
        void a;
        EntityAIOcelotAttack a2;
        a2.theEntity = a;
        a2.theWorld = a2.theEntity.worldObj;
        a2.setMutexBits(3);
    }
}

