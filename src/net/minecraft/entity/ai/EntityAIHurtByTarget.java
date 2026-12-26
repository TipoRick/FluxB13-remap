/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.util.AxisAlignedBB;

public class EntityAIHurtByTarget
extends EntityAITarget {
    private final Class[] targetClasses;
    private int revengeTimerOld;
    private boolean entityCallsForHelp;

    public void setEntityAttackTarget(EntityCreature a, EntityLivingBase a2) {
        a.setAttackTarget(a2);
    }

    @Override
    public void startExecuting() {
        EntityAIHurtByTarget a;
        EntityAIHurtByTarget entityAIHurtByTarget = a;
        entityAIHurtByTarget.targetClasses.setAttackTarget(a.targetClasses.func_94060_bK());
        a.revengeTimerOld = entityAIHurtByTarget.targetClasses.getArrowCountInEntity();
        if (entityAIHurtByTarget.entityCallsForHelp) {
            double a2;
            EntityAIHurtByTarget entityAIHurtByTarget2 = a;
            double d = a2 = entityAIHurtByTarget2.getTargetDistance();
            for (EntityCreature a3 : entityAIHurtByTarget2.targetClasses.worldObj.getEntitiesWithinAABB(a.targetClasses.getClass(), new AxisAlignedBB(a.targetClasses.bodyHelper, a.targetClasses.entityLivingToAttack, a.targetClasses.limbSwingAmount, a.targetClasses.bodyHelper + 1.0, a.targetClasses.entityLivingToAttack + 1.0, a.targetClasses.limbSwingAmount + 1.0).offset(d, 10.0, d))) {
                boolean bl;
                block4: {
                    int n;
                    if (a.targetClasses == a3 || a3.getAttackTarget() != null || a3.isOnSameTeam(a.targetClasses.func_94060_bK())) continue;
                    boolean a4 = false;
                    Class[] classArray = a.targetClasses;
                    int n2 = a.targetClasses.length;
                    int n3 = n = 0;
                    while (n3 < n2) {
                        Class a5 = classArray[n];
                        if (a3.getClass() == a5) {
                            bl = a4 = true;
                            break block4;
                        }
                        n3 = ++n;
                    }
                    bl = a4;
                }
                if (bl) continue;
                EntityAIHurtByTarget entityAIHurtByTarget3 = a;
                entityAIHurtByTarget3.setEntityAttackTarget(a3, entityAIHurtByTarget3.targetClasses.func_94060_bK());
            }
        }
        super.startExecuting();
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIHurtByTarget(EntityCreature entityCreature, boolean bl, Class ... classArray) {
        super((EntityCreature)a3, false);
        void a;
        void a2;
        void a3;
        EntityAIHurtByTarget a4;
        a4.entityCallsForHelp = a2;
        a4.targetClasses = a;
        a4.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        EntityAIHurtByTarget a;
        if (a.targetClasses.getArrowCountInEntity() != a.revengeTimerOld) {
            EntityAIHurtByTarget entityAIHurtByTarget = a;
            if (entityAIHurtByTarget.isSuitableTarget(entityAIHurtByTarget.targetClasses.func_94060_bK(), false)) {
                return true;
            }
        }
        return false;
    }
}

