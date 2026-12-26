/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;

public class EntityAIWatchClosest
extends EntityAIBase {
    public EntityLiving theWatcher;
    private float maxDistanceForPlayer;
    public Entity closestEntity;
    public Class watchedClass;
    private int lookTime;
    public float chance;

    @Override
    public void startExecuting() {
        EntityAIWatchClosest a;
        a.lookTime = 40 + a.theWatcher.getRNG().nextInt(40);
    }

    @Override
    public void resetTask() {
        a.closestEntity = null;
    }

    @Override
    public boolean shouldExecute() {
        EntityAIWatchClosest a;
        if (!a.closestEntity.doesEntityNotTriggerPressurePlate()) {
            return false;
        }
        EntityAIWatchClosest entityAIWatchClosest = a;
        EntityAIWatchClosest entityAIWatchClosest2 = a;
        if (entityAIWatchClosest.theWatcher.getDistanceSqToEntity(entityAIWatchClosest.closestEntity) > (double)(entityAIWatchClosest2.chance * entityAIWatchClosest2.chance)) {
            return false;
        }
        if (a.lookTime > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIWatchClosest a;
        EntityAIWatchClosest entityAIWatchClosest = a;
        this.theWatcher.getLookHelper().setLookPosition(entityAIWatchClosest.closestEntity.lastTickPosX, a.closestEntity.motionY + (double)a.closestEntity.getEyeHeight(), a.closestEntity.posZ, 10.0f, a.theWatcher.getMaxFallHeight());
        --entityAIWatchClosest.lookTime;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIWatchClosest entityAIWatchClosest;
        EntityAIWatchClosest a;
        if (a.theWatcher.getRNG().nextFloat() >= a.maxDistanceForPlayer) {
            return false;
        }
        if (a.theWatcher.getAttackTarget() != null) {
            a.closestEntity = a.theWatcher.getAttackTarget();
        }
        if (a.watchedClass == EntityPlayer.class) {
            EntityAIWatchClosest entityAIWatchClosest2 = a;
            entityAIWatchClosest = entityAIWatchClosest2;
            a.closestEntity = a.theWatcher.worldObj.getClosestPlayerToEntity(entityAIWatchClosest2.theWatcher, a.chance);
        } else {
            EntityAIWatchClosest entityAIWatchClosest3 = a;
            entityAIWatchClosest = entityAIWatchClosest3;
            a.closestEntity = entityAIWatchClosest3.theWatcher.worldObj.findNearestEntityWithinAABB(a.watchedClass, a.theWatcher.getEntityBoundingBox().offset(a.chance, 3.0, a.chance), a.theWatcher);
        }
        if (entityAIWatchClosest.closestEntity != null) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIWatchClosest(EntityLiving entityLiving, Class clazz, float f) {
        void a;
        void a2;
        void a3;
        EntityAIWatchClosest a4;
        EntityAIWatchClosest entityAIWatchClosest = a4;
        a4.theWatcher = a3;
        entityAIWatchClosest.watchedClass = a2;
        entityAIWatchClosest.chance = a;
        a4.maxDistanceForPlayer = 0.02f;
        a4.setMutexBits(2);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIWatchClosest(EntityLiving entityLiving, Class clazz, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityAIWatchClosest a5;
        EntityAIWatchClosest entityAIWatchClosest = a5;
        a5.theWatcher = a4;
        entityAIWatchClosest.watchedClass = a3;
        entityAIWatchClosest.chance = a2;
        a5.maxDistanceForPlayer = a;
        a5.setMutexBits(2);
    }
}

