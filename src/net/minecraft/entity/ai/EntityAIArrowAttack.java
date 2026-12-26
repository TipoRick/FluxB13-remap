/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.MathHelper;

public class EntityAIArrowAttack
extends EntityAIBase {
    private int rangedAttackTime;
    private float field_96562_i;
    private int field_75318_f;
    private int field_96561_g;
    private final EntityLiving entityHost;
    private int maxRangedAttackTime;
    private float maxAttackDistance;
    private double entityMoveSpeed;
    private EntityLivingBase attackTarget;
    private final IRangedAttackMob rangedAttackEntityHost;

    @Override
    public void resetTask() {
        EntityAIArrowAttack a;
        EntityAIArrowAttack entityAIArrowAttack = a;
        a.attackTarget = null;
        entityAIArrowAttack.maxRangedAttackTime = 0;
        entityAIArrowAttack.field_75318_f = -1;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void updateTask() {
        v0 = a;
        a = this.entityHost.getDistanceSq(v0.attackTarget.movedDistance, a.attackTarget.getEntityBoundingBox().minZ, a.attackTarget.limbSwingAmount);
        a = v0.entityHost.getEntitySenses().canSee(a.attackTarget);
        if (a) {
            v1 = a;
            ++a.maxRangedAttackTime;
        } else {
            a.maxRangedAttackTime = 0;
            v1 = a;
        }
        if (!(v1 <= (double)a.maxAttackDistance)) ** GOTO lbl-1000
        if (a.maxRangedAttackTime >= 20) {
            v2 = a;
            v3 = v2;
            v2.entityHost.getNavigator().onUpdateNavigation();
        } else lbl-1000:
        // 2 sources

        {
            v4 = a;
            v3 = v4;
            v5 = a;
            v4.entityHost.getNavigator().tryMoveToEntityLiving(v5.attackTarget, v5.entityMoveSpeed);
        }
        v3.entityHost.getLookHelper().setLookPositionWithEntity(a.attackTarget, 30.0f, 30.0f);
        if (--a.field_75318_f == 0) {
            if (a > (double)a.maxAttackDistance || !a) {
                return;
            }
            a = MathHelper.sqrt_double(a) / a.field_96562_i;
            var5_5 = MathHelper.clamp_float(a, 0.1f, 1.0f);
            a.rangedAttackEntityHost.attackEntityWithRangedAttack(a.attackTarget, (float)a);
            v6 = a;
            a.field_75318_f = MathHelper.floor_float(a * (float)(v6.rangedAttackTime - v6.field_96561_g) + (float)a.field_96561_g);
            return;
        }
        if (a.field_75318_f < 0) {
            a = MathHelper.sqrt_double(a) / a.field_96562_i;
            a.field_75318_f = MathHelper.floor_float(a * (float)(a.rangedAttackTime - a.field_96561_g) + (float)a.field_96561_g);
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityAIArrowAttack a;
        if (a.continueExecuting() || !a.entityHost.getNavigator().canNavigate()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIArrowAttack a;
        EntityLivingBase a2 = a.entityHost.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        a.attackTarget = a2;
        return true;
    }

    public EntityAIArrowAttack(IRangedAttackMob a, double a2, int a3, float a4) {
        EntityAIArrowAttack a5;
        int n = a3;
        a5(a, a2, n, n, a4);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIArrowAttack(IRangedAttackMob iRangedAttackMob, double d, int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityAIArrowAttack a6;
        a6.field_75318_f = -1;
        if (!(iRangedAttackMob instanceof EntityLivingBase)) {
            throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
        }
        a6.rangedAttackEntityHost = a5;
        a6.entityHost = (EntityLiving)((Object)a6.rangedAttackEntityHost);
        EntityAIArrowAttack entityAIArrowAttack = a6;
        a6.entityMoveSpeed = a4;
        entityAIArrowAttack.field_96561_g = a3;
        entityAIArrowAttack.rangedAttackTime = a2;
        a6.field_96562_i = a;
        a6.maxAttackDistance = a6.field_96562_i * a;
        a6.setMutexBits(3);
    }
}

