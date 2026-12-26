/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAIOwnerHurtTarget
extends EntityAITarget {
    public EntityTameable theEntityTameable;
    private int field_142050_e;
    public EntityLivingBase theTarget;

    @Override
    public boolean shouldExecute() {
        EntityAIOwnerHurtTarget a;
        if (!a.theEntityTameable.isTamed()) {
            return false;
        }
        Entity a2 = a.theEntityTameable.getOwner();
        if (a2 == null) {
            return false;
        }
        a.theTarget = ((EntityLivingBase)a2).getLastAttacker();
        if (((EntityLivingBase)a2).getAge() != a.field_142050_e) {
            EntityAIOwnerHurtTarget entityAIOwnerHurtTarget = a;
            if (entityAIOwnerHurtTarget.isSuitableTarget(entityAIOwnerHurtTarget.theTarget, false)) {
                EntityAIOwnerHurtTarget entityAIOwnerHurtTarget2 = a;
                if (entityAIOwnerHurtTarget2.theEntityTameable.shouldAttackEntity(entityAIOwnerHurtTarget2.theTarget, (EntityLivingBase)a2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIOwnerHurtTarget(EntityTameable entityTameable) {
        EntityAIOwnerHurtTarget a;
        void a2;
        void v0 = a2;
        super((EntityCreature)v0, false);
        a.theEntityTameable = v0;
        a.setMutexBits(1);
    }

    @Override
    public void startExecuting() {
        EntityAIOwnerHurtTarget a;
        EntityAIOwnerHurtTarget entityAIOwnerHurtTarget = a;
        this.taskOwner.setAttackTarget(entityAIOwnerHurtTarget.theTarget);
        Entity a2 = entityAIOwnerHurtTarget.theEntityTameable.getOwner();
        if (a2 != null) {
            a.field_142050_e = ((EntityLivingBase)a2).getAge();
        }
        super.startExecuting();
    }
}

