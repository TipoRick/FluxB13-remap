/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.List;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;

public class EntityAIFollowGolem
extends EntityAIBase {
    private EntityIronGolem theGolem;
    private EntityVillager theVillager;
    private boolean tookGolemRose;
    private int takeGolemRoseTick;

    @Override
    public void startExecuting() {
        EntityAIFollowGolem a;
        a.theGolem = null;
        a.theVillager.getNavigator().onUpdateNavigation();
    }

    @Override
    public void resetTask() {
        EntityAIFollowGolem a;
        a.takeGolemRoseTick = a.theVillager.getRNG().nextInt(320);
        a.tookGolemRose = false;
        a.theGolem.getNavigator().onUpdateNavigation();
    }

    @Override
    public boolean shouldExecute() {
        EntityAIFollowGolem entityAIFollowGolem;
        block5: {
            EntityAIFollowGolem a;
            if (a.theVillager.getGrowingAge() >= 0) {
                return false;
            }
            if (!a.theVillager.worldObj.isDaytime()) {
                return false;
            }
            List a2 = a.theVillager.worldObj.getEntitiesWithinAABB(EntityIronGolem.class, a.theVillager.getEntityBoundingBox().offset(6.0, 2.0, 6.0));
            if (a2.isEmpty()) {
                return false;
            }
            for (EntityIronGolem a3 : a2) {
                if (a3.getHoldRoseTick() <= 0) continue;
                entityAIFollowGolem = a;
                a.theGolem = a3;
                break block5;
            }
            entityAIFollowGolem = a;
        }
        if (entityAIFollowGolem.theGolem != null) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIFollowGolem a;
        EntityAIFollowGolem entityAIFollowGolem = a;
        this.theVillager.getLookHelper().setLookPositionWithEntity(entityAIFollowGolem.theGolem, 30.0f, 30.0f);
        if (entityAIFollowGolem.theGolem.getHoldRoseTick() == a.takeGolemRoseTick) {
            a.theVillager.getNavigator().tryMoveToEntityLiving(a.theGolem, 0.5);
            a.tookGolemRose = true;
        }
        if (a.tookGolemRose) {
            EntityAIFollowGolem entityAIFollowGolem2 = a;
            if (entityAIFollowGolem2.theVillager.getDistanceSqToEntity(entityAIFollowGolem2.theGolem) < 4.0) {
                EntityAIFollowGolem entityAIFollowGolem3 = a;
                entityAIFollowGolem3.theGolem.setHoldingRose(false);
                entityAIFollowGolem3.theVillager.getNavigator().onUpdateNavigation();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIFollowGolem(EntityVillager entityVillager) {
        void a;
        EntityAIFollowGolem a2;
        a2.theVillager = a;
        a2.setMutexBits(3);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIFollowGolem a;
        if (a.theGolem.getHoldRoseTick() > 0) {
            return true;
        }
        return false;
    }
}

