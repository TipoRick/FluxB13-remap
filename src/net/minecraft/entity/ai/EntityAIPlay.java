/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.Vec3;

public class EntityAIPlay
extends EntityAIBase {
    private EntityLivingBase targetVillager;
    private EntityVillager villagerObj;
    private double speed;
    private int playTime;

    @Override
    public boolean shouldExecute() {
        EntityAIPlay a;
        if (a.villagerObj.getGrowingAge() >= 0) {
            return false;
        }
        if (a.villagerObj.getRNG().nextInt(400) != 0) {
            return false;
        }
        List a2 = a.villagerObj.worldObj.getEntitiesWithinAABB(EntityVillager.class, a.villagerObj.getEntityBoundingBox().offset(6.0, 3.0, 6.0));
        double a3 = Double.MAX_VALUE;
        for (EntityVillager a4 : a2) {
            double d;
            if (a4 == a.villagerObj || a4.isPlaying() || a4.getGrowingAge() >= 0) continue;
            double a5 = a4.getDistanceSqToEntity(a.villagerObj);
            if (!(d <= a3)) continue;
            a3 = a5;
            a.targetVillager = a4;
        }
        if (a.targetVillager == null) {
            Vec3 a6 = RandomPositionGenerator.findRandomTarget(a.villagerObj, 16, 3);
            if (a6 == null) {
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIPlay(EntityVillager entityVillager, double d) {
        void a;
        void a2;
        EntityAIPlay a3;
        a3.villagerObj = a2;
        a3.speed = a;
        a3.setMutexBits(1);
    }

    @Override
    public void startExecuting() {
        EntityAIPlay a;
        if (a.targetVillager != null) {
            a.villagerObj.setIsWillingToMate(true);
        }
        a.playTime = 1000;
    }

    @Override
    public void resetTask() {
        EntityAIPlay a;
        a.villagerObj.setIsWillingToMate(false);
        a.targetVillager = null;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIPlay a;
        if (a.playTime > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIPlay a;
        EntityAIPlay entityAIPlay = a;
        --entityAIPlay.playTime;
        if (entityAIPlay.targetVillager != null) {
            EntityAIPlay entityAIPlay2 = a;
            if (entityAIPlay2.villagerObj.getDistanceSqToEntity(entityAIPlay2.targetVillager) > 4.0) {
                EntityAIPlay entityAIPlay3 = a;
                a.villagerObj.getNavigator().tryMoveToEntityLiving(entityAIPlay3.targetVillager, entityAIPlay3.speed);
                return;
            }
        } else if (a.villagerObj.getNavigator().canNavigate()) {
            Vec3 a2 = RandomPositionGenerator.findRandomTarget(a.villagerObj, 16, 3);
            if (a2 == null) {
                return;
            }
            a.villagerObj.getNavigator().tryMoveToXYZ(a2.zCoord, a2.yCoord, a2.xCoord, a.speed);
        }
    }
}

