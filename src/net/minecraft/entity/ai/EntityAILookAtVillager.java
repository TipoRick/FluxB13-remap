/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;

public class EntityAILookAtVillager
extends EntityAIBase {
    private EntityIronGolem theGolem;
    private int lookTime;
    private EntityVillager theVillager;

    @Override
    public void startExecuting() {
        EntityAILookAtVillager a;
        a.theGolem.setHoldingRose(false);
        a.theVillager = null;
    }

    @Override
    public boolean shouldExecute() {
        EntityAILookAtVillager a;
        if (!a.theGolem.worldObj.isDaytime()) {
            return false;
        }
        if (a.theGolem.getRNG().nextInt(8000) != 0) {
            return false;
        }
        a.theVillager = (EntityVillager)a.theGolem.worldObj.findNearestEntityWithinAABB(EntityVillager.class, a.theGolem.getEntityBoundingBox().offset(6.0, 2.0, 6.0), a.theGolem);
        if (a.theVillager != null) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAILookAtVillager a;
        if (a.lookTime > 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAILookAtVillager(EntityIronGolem entityIronGolem) {
        void a;
        EntityAILookAtVillager a2;
        a2.theGolem = a;
        a2.setMutexBits(3);
    }

    @Override
    public void resetTask() {
        EntityAILookAtVillager a;
        EntityAILookAtVillager entityAILookAtVillager = a;
        this.theGolem.getLookHelper().setLookPositionWithEntity(entityAILookAtVillager.theVillager, 30.0f, 30.0f);
        --entityAILookAtVillager.lookTime;
    }

    @Override
    public void updateTask() {
        EntityAILookAtVillager a;
        a.lookTime = 400;
        a.theGolem.setHoldingRose(true);
    }
}

