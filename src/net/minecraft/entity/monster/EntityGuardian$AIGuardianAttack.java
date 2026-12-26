/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;

public class EntityGuardian$AIGuardianAttack
extends EntityAIBase {
    private int tickCounter;
    private EntityGuardian theEntity;

    @Override
    public void startExecuting() {
        EntityGuardian$AIGuardianAttack a;
        EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack = a;
        EntityGuardian.access$000(entityGuardian$AIGuardianAttack.theEntity, 0);
        entityGuardian$AIGuardianAttack.theEntity.setAttackTarget(null);
        EntityGuardian.access$100(a.theEntity).makeUpdate();
    }

    @Override
    public void resetTask() {
        EntityGuardian$AIGuardianAttack a;
        EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack = a;
        entityGuardian$AIGuardianAttack.tickCounter = -10;
        entityGuardian$AIGuardianAttack.theEntity.getNavigator().onUpdateNavigation();
        entityGuardian$AIGuardianAttack.theEntity.getLookHelper().setLookPositionWithEntity(a.theEntity.getAttackTarget(), 90.0f, 90.0f);
        entityGuardian$AIGuardianAttack.theEntity.VISIBLE_MOB_SELECTOR = true;
    }

    @Override
    public void updateTask() {
        EntityAIBase entityAIBase;
        EntityGuardian$AIGuardianAttack a;
        EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack = a;
        EntityLivingBase a2 = entityGuardian$AIGuardianAttack.theEntity.getAttackTarget();
        entityGuardian$AIGuardianAttack.theEntity.getNavigator().onUpdateNavigation();
        entityGuardian$AIGuardianAttack.theEntity.getLookHelper().setLookPositionWithEntity(a2, 90.0f, 90.0f);
        if (!entityGuardian$AIGuardianAttack.theEntity.method1993(a2)) {
            a.theEntity.setAttackTarget(null);
            return;
        }
        EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack2 = a;
        ++entityGuardian$AIGuardianAttack2.tickCounter;
        if (entityGuardian$AIGuardianAttack2.tickCounter == 0) {
            EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack3 = a;
            EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack4 = a;
            entityAIBase = entityGuardian$AIGuardianAttack4;
            EntityGuardian.access$000(entityGuardian$AIGuardianAttack3.theEntity, entityGuardian$AIGuardianAttack4.theEntity.getAttackTarget().getPortalCooldown());
            entityGuardian$AIGuardianAttack3.theEntity.worldObj.setEntityState(a.theEntity, (byte)21);
        } else {
            EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack5 = a;
            if (entityGuardian$AIGuardianAttack5.tickCounter >= entityGuardian$AIGuardianAttack5.theEntity.getVerticalFaceSpeed()) {
                float a3 = 1.0f;
                if (a.theEntity.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                    a3 += 2.0f;
                }
                if (a.theEntity.canTriggerWalking()) {
                    a3 += 2.0f;
                }
                EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack6 = a;
                a2.attackEntityFrom(DamageSource.causeThrownDamage(entityGuardian$AIGuardianAttack6.theEntity, entityGuardian$AIGuardianAttack6.theEntity), a3);
                a2.attackEntityFrom(DamageSource.causeMobDamage(a.theEntity), (float)a.theEntity.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue());
                a.theEntity.setAttackTarget(null);
                entityAIBase = a;
            } else {
                if (a.tickCounter >= 60) {
                    if (a.tickCounter % 20 == 0) {
                        // empty if block
                    }
                }
                entityAIBase = a;
            }
        }
        entityAIBase();
    }

    /*
     * WARNING - void declaration
     */
    public EntityGuardian$AIGuardianAttack(EntityGuardian entityGuardian) {
        void a;
        EntityGuardian$AIGuardianAttack a2;
        a2.theEntity = a;
        a2.setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityGuardian$AIGuardianAttack a;
        EntityLivingBase a2 = a.theEntity.getAttackTarget();
        if (a2 != null && a2.isPlayerSleeping()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        block2: {
            block3: {
                EntityGuardian$AIGuardianAttack a;
                if (!super.isInterruptible()) break block2;
                if (a.theEntity.canTriggerWalking()) break block3;
                EntityGuardian$AIGuardianAttack entityGuardian$AIGuardianAttack = a;
                if (!(entityGuardian$AIGuardianAttack.theEntity.getDistanceSqToEntity(entityGuardian$AIGuardianAttack.theEntity.getAttackTarget()) > 9.0)) break block2;
            }
            return true;
        }
        return false;
    }
}

