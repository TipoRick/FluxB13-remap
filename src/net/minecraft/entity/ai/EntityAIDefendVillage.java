/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.village.Village;

public class EntityAIDefendVillage
extends EntityAITarget {
    public EntityIronGolem irongolem;
    public EntityLivingBase villageAgressorTarget;

    /*
     * WARNING - void declaration
     */
    public EntityAIDefendVillage(EntityIronGolem entityIronGolem) {
        EntityAIDefendVillage a;
        void a2;
        void v0 = a2;
        super((EntityCreature)v0, false, true);
        a.irongolem = v0;
        a.setMutexBits(1);
    }

    @Override
    public void startExecuting() {
        EntityAIDefendVillage a;
        EntityAIDefendVillage entityAIDefendVillage = a;
        this.irongolem.setAttackTarget(entityAIDefendVillage.villageAgressorTarget);
        super.startExecuting();
    }

    @Override
    public boolean shouldExecute() {
        EntityAIDefendVillage a;
        Village a2 = a.irongolem.getVillage();
        if (a2 == null) {
            return false;
        }
        a.villageAgressorTarget = a2.findNearestVillageAggressor(a.irongolem);
        if (a.villageAgressorTarget instanceof EntityCreeper) {
            return false;
        }
        EntityAIDefendVillage entityAIDefendVillage = a;
        if (!entityAIDefendVillage.isSuitableTarget(entityAIDefendVillage.villageAgressorTarget, false)) {
            if (a.taskOwner.getRNG().nextInt(20) == 0) {
                EntityAIDefendVillage entityAIDefendVillage2 = a;
                a.villageAgressorTarget = a2.getNearestTargetPlayer(entityAIDefendVillage2.irongolem);
                return a.isSuitableTarget(entityAIDefendVillage2.villageAgressorTarget, false);
            }
            return false;
        }
        return true;
    }
}

