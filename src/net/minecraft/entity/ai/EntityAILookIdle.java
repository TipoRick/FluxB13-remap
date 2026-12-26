/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAILookIdle
extends EntityAIBase {
    private EntityLiving idleEntity;
    private int idleTime;
    private double lookX;
    private double lookZ;

    /*
     * WARNING - void declaration
     */
    public EntityAILookIdle(EntityLiving entityLiving) {
        void a;
        EntityAILookIdle a2;
        a2.idleEntity = a;
        a2.setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityAILookIdle a;
        if (a.idleTime >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAILookIdle a;
        double d = Math.PI * 2 * a.idleEntity.getRNG().nextDouble();
        EntityAILookIdle entityAILookIdle = a;
        entityAILookIdle.lookX = Math.cos(d);
        entityAILookIdle.lookZ = Math.sin(d);
        a.idleTime = 20 + a.idleEntity.getRNG().nextInt(20);
    }

    @Override
    public boolean continueExecuting() {
        EntityAILookIdle a;
        if (a.idleEntity.getRNG().nextFloat() < 0.02f) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAILookIdle a;
        EntityAILookIdle entityAILookIdle = a;
        --entityAILookIdle.idleTime;
        entityAILookIdle.idleEntity.getLookHelper().setLookPosition((double)(a.idleEntity.bodyHelper + a.lookX), a.idleEntity.entityLivingToAttack + (double)a.idleEntity.getEyeHeight(), a.idleEntity.limbSwingAmount + a.lookZ, 10.0f, a.idleEntity.getMaxFallHeight());
    }
}

