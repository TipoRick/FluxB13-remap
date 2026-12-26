/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.BlockPos;
import net.minecraft.village.Village;
import net.minecraft.world.World;

public class EntityAIVillagerMate
extends EntityAIBase {
    private EntityVillager villagerObj;
    public Village villageObj;
    private World worldObj;
    private EntityVillager mate;
    private int matingTimeout;

    @Override
    public boolean shouldExecute() {
        EntityAIVillagerMate a;
        if (a.matingTimeout >= 0 && a.checkSufficientDoorsPresentForNewVillager() && a.villagerObj.getGrowingAge() == 0) {
            if (a.villagerObj.getIsWillingToMate(false)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAIVillagerMate a;
        a.villageObj = null;
        a.mate = null;
        a.villagerObj.setPlaying(false);
    }

    @Override
    public void resetTask() {
        EntityAIVillagerMate a;
        a.matingTimeout = 300;
        a.villagerObj.setPlaying(true);
    }

    @Override
    public void updateTask() {
        EntityAIVillagerMate entityAIVillagerMate;
        EntityAIVillagerMate a;
        EntityAIVillagerMate entityAIVillagerMate2 = this;
        --entityAIVillagerMate2.matingTimeout;
        EntityAIVillagerMate entityAIVillagerMate3 = a;
        entityAIVillagerMate2.villagerObj.getLookHelper().setLookPositionWithEntity(entityAIVillagerMate3.mate, 10.0f, 30.0f);
        if (entityAIVillagerMate3.villagerObj.getDistanceSqToEntity(a.mate) > 2.25) {
            EntityAIVillagerMate entityAIVillagerMate4 = a;
            entityAIVillagerMate = entityAIVillagerMate4;
            a.villagerObj.getNavigator().tryMoveToEntityLiving(entityAIVillagerMate4.mate, 0.25);
        } else {
            if (a.matingTimeout == 0 && a.mate.canAbondonItems()) {
                a.giveBirth();
            }
            entityAIVillagerMate = a;
        }
        if (entityAIVillagerMate.villagerObj.getRNG().nextInt(35) == 0) {
            EntityAIVillagerMate entityAIVillagerMate5 = a;
            entityAIVillagerMate5.worldObj.setEntityState(entityAIVillagerMate5.villagerObj, (byte)12);
        }
    }

    private void giveBirth() {
        EntityAIVillagerMate a;
        EntityAIVillagerMate entityAIVillagerMate = a;
        EntityAIVillagerMate entityAIVillagerMate2 = a;
        EntityAgeable a2 = entityAIVillagerMate.villagerObj.createChild(entityAIVillagerMate2.mate);
        entityAIVillagerMate.mate.setGrowingAge(6000);
        entityAIVillagerMate2.villagerObj.setGrowingAge(6000);
        entityAIVillagerMate.mate.setMating(false);
        entityAIVillagerMate.villagerObj.setMating(false);
        EntityAgeable entityAgeable = a2;
        entityAgeable.setGrowingAge(-24000);
        entityAgeable.setLocationAndAngles((double)a.villagerObj.isMating, a.villagerObj.entityLivingToAttack, a.villagerObj.limbSwingAmount, 0.0f, 0.0f);
        entityAIVillagerMate.worldObj.spawnEntityInWorld(a2);
        a.worldObj.setEntityState(a2, (byte)12);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIVillagerMate a;
        if (a.villagerObj.getGrowingAge() != 0) {
            return false;
        }
        if (a.villagerObj.getRNG().nextInt(500) != 0) {
            return false;
        }
        EntityAIVillagerMate entityAIVillagerMate = a;
        entityAIVillagerMate.villageObj = entityAIVillagerMate.worldObj.getVillageCollection().getNearestVillage(new BlockPos(a.villagerObj), 0);
        if (entityAIVillagerMate.villageObj == null) {
            return false;
        }
        if (a.checkSufficientDoorsPresentForNewVillager()) {
            if (a.villagerObj.getIsWillingToMate(true)) {
                Entity a2 = a.worldObj.findNearestEntityWithinAABB(EntityVillager.class, a.villagerObj.getEntityBoundingBox().offset(8.0, 3.0, 8.0), a.villagerObj);
                if (a2 == null) {
                    return false;
                }
                a.mate = (EntityVillager)a2;
                if (a.mate.getGrowingAge() == 0) {
                    if (a.mate.getIsWillingToMate(true)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIVillagerMate(EntityVillager entityVillager) {
        void a;
        EntityAIVillagerMate a2;
        a2.villagerObj = a;
        a2.worldObj = a2.villagerObj.worldObj;
        a2.setMutexBits(3);
    }

    private boolean checkSufficientDoorsPresentForNewVillager() {
        EntityAIVillagerMate a;
        if (!a.villageObj.isAnnihilated()) {
            return false;
        }
        EntityAIVillagerMate entityAIVillagerMate = a;
        int a2 = (int)((double)entityAIVillagerMate.villageObj.getTicksSinceLastDoorAdding() * 0.35);
        if (entityAIVillagerMate.villageObj.getNumVillagers() < a2) {
            return true;
        }
        return false;
    }
}

