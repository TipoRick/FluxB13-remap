/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAIOwnerHurtByTarget
extends EntityAITarget {
    public EntityLivingBase theOwnerAttacker;
    private int field_142051_e;
    public EntityTameable theDefendingTameable;

    @Override
    public boolean shouldExecute() {
        EntityAIOwnerHurtByTarget a;
        if (!a.theDefendingTameable.isTamed()) {
            return false;
        }
        Entity a2 = a.theDefendingTameable.getOwner();
        if (a2 == null) {
            return false;
        }
        a.theOwnerAttacker = ((EntityLivingBase)a2).func_94060_bK();
        if (((EntityLivingBase)a2).getArrowCountInEntity() != a.field_142051_e) {
            EntityAIOwnerHurtByTarget entityAIOwnerHurtByTarget = a;
            if (entityAIOwnerHurtByTarget.isSuitableTarget(entityAIOwnerHurtByTarget.theOwnerAttacker, false)) {
                EntityAIOwnerHurtByTarget entityAIOwnerHurtByTarget2 = a;
                if (entityAIOwnerHurtByTarget2.theDefendingTameable.shouldAttackEntity(entityAIOwnerHurtByTarget2.theOwnerAttacker, (EntityLivingBase)a2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIOwnerHurtByTarget(EntityTameable entityTameable) {
        EntityAIOwnerHurtByTarget a;
        void a2;
        void v0 = a2;
        super((EntityCreature)v0, false);
        a.theDefendingTameable = v0;
        a.setMutexBits(1);
    }

    @Override
    public void startExecuting() {
        EntityAIOwnerHurtByTarget a;
        EntityAIOwnerHurtByTarget entityAIOwnerHurtByTarget = a;
        this.taskOwner.setAttackTarget(entityAIOwnerHurtByTarget.theOwnerAttacker);
        Entity a2 = entityAIOwnerHurtByTarget.theDefendingTameable.getOwner();
        if (a2 != null) {
            a.field_142051_e = ((EntityLivingBase)a2).getArrowCountInEntity();
        }
        super.startExecuting();
    }
}

