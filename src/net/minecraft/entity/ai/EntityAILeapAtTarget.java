/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.MathHelper;

public class EntityAILeapAtTarget
extends EntityAIBase {
    public EntityLivingBase leapTarget;
    public EntityLiving leaper;
    public float leapMotionY;

    @Override
    public boolean shouldExecute() {
        EntityAILeapAtTarget a;
        if (!a.leaper.prevLimbSwingAmount) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        double d;
        EntityAILeapAtTarget a;
        EntityAILeapAtTarget entityAILeapAtTarget = a;
        entityAILeapAtTarget.leapTarget = entityAILeapAtTarget.leaper.getAttackTarget();
        if (entityAILeapAtTarget.leapTarget == null) {
            return false;
        }
        EntityAILeapAtTarget entityAILeapAtTarget2 = a;
        double a2 = entityAILeapAtTarget2.leaper.getDistanceSqToEntity(entityAILeapAtTarget2.leapTarget);
        if (d >= 4.0 && a2 <= 16.0) {
            if (!a.leaper.prevLimbSwingAmount) {
                return false;
            }
            if (a.leaper.getRNG().nextInt(5) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAILeapAtTarget a;
        EntityAILeapAtTarget entityAILeapAtTarget = a;
        float a2 = entityAILeapAtTarget.leapTarget.movedDistance - a.leaper.bodyHelper;
        EntityAILeapAtTarget entityAILeapAtTarget2 = a;
        float a3 = entityAILeapAtTarget.leapTarget.limbSwingAmount - entityAILeapAtTarget2.leaper.limbSwingAmount;
        float f = a2;
        float f2 = a3;
        float a4 = MathHelper.sqrt_double(f * f + f2 * f2);
        entityAILeapAtTarget2.leaper.dead += a2 / (double)a4 * 0.5 * (double)0.8f + a.leaper.dead * (double)0.2f;
        entityAILeapAtTarget.leaper.prevPosX += a3 / (double)a4 * 0.5 * (double)0.8f + a.leaper.prevPosX * (double)0.2f;
        entityAILeapAtTarget.leaper.jumpMovementFactor = a.leapMotionY;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAILeapAtTarget(EntityLiving entityLiving, float f) {
        void a;
        void a2;
        EntityAILeapAtTarget a3;
        a3.leaper = a2;
        a3.leapMotionY = a;
        a3.setMutexBits(5);
    }
}

