/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityAIAttackOnCollide
extends EntityAIBase {
    public boolean longMemory;
    public double speedTowardsTarget;
    private double targetX;
    private double targetY;
    public Class classTarget;
    private double targetZ;
    public World worldObj;
    public EntityCreature attacker;
    public int attackTick;
    public PathEntity entityPathEntity;
    private int delayCounter;

    @Override
    public void startExecuting() {
        EntityAIAttackOnCollide a;
        a.attacker.getNavigator().onUpdateNavigation();
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIAttackOnCollide(EntityCreature entityCreature, Class clazz, double d, boolean bl) {
        a4((EntityCreature)a3, (double)a2, (boolean)a);
        void a;
        void a2;
        void a3;
        EntityAIAttackOnCollide a4;
        a4.classTarget = clazz;
    }

    @Override
    public void resetTask() {
        EntityAIAttackOnCollide a;
        EntityAIAttackOnCollide entityAIAttackOnCollide = a;
        EntityLivingBase a2 = entityAIAttackOnCollide.attacker.getAttackTarget();
        entityAIAttackOnCollide.attacker.getLookHelper().setLookPositionWithEntity(a2, 30.0f, 30.0f);
        double a3 = entityAIAttackOnCollide.attacker.getDistanceSq(a2.movedDistance, a2.getEntityBoundingBox().minZ, a2.limbSwingAmount);
        double a4 = entityAIAttackOnCollide.func_179512_a(a2);
        --entityAIAttackOnCollide.delayCounter;
        if ((entityAIAttackOnCollide.longMemory || a.attacker.getEntitySenses().canSee(a2)) && a.delayCounter <= 0 && (a.targetX == 0.0 && a.targetY == 0.0 && a.targetZ == 0.0 || a2.getDistanceSq(a.targetX, a.targetY, a.targetZ) >= 1.0 || a.attacker.getRNG().nextFloat() < 0.05f)) {
            EntityAIAttackOnCollide entityAIAttackOnCollide2;
            EntityAIAttackOnCollide entityAIAttackOnCollide3 = a;
            EntityLivingBase entityLivingBase = a2;
            a.targetX = entityLivingBase.movedDistance;
            entityAIAttackOnCollide3.targetY = entityLivingBase.getEntityBoundingBox().minZ;
            entityAIAttackOnCollide3.targetZ = a2.limbSwingAmount;
            a.delayCounter = 4 + a.attacker.getRNG().nextInt(7);
            if (a3 > 1024.0) {
                EntityAIAttackOnCollide entityAIAttackOnCollide4 = a;
                entityAIAttackOnCollide2 = entityAIAttackOnCollide4;
                entityAIAttackOnCollide4.delayCounter += 10;
            } else {
                if (a3 > 256.0) {
                    a.delayCounter += 5;
                }
                entityAIAttackOnCollide2 = a;
            }
            if (!entityAIAttackOnCollide2.attacker.getNavigator().tryMoveToEntityLiving(a2, a.speedTowardsTarget)) {
                a.delayCounter += 15;
            }
        }
        a.attackTick = Math.max(a.attackTick - 1, 0);
        if (a3 <= a4 && a.attackTick <= 0) {
            a.attackTick = 20;
            if (a.attacker.getHeldItem() != null) {
                a.attacker.setBeenAttacked();
            }
            a.attacker.attackEntityAsMob(a2);
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityAIAttackOnCollide a;
        EntityLivingBase a2 = a.attacker.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        if (!a2.isPlayerSleeping()) {
            return false;
        }
        if (a.classTarget != null && !a.classTarget.isAssignableFrom(a2.getClass())) {
            return false;
        }
        EntityAIAttackOnCollide entityAIAttackOnCollide = a;
        entityAIAttackOnCollide.entityPathEntity = entityAIAttackOnCollide.attacker.getNavigator().getPathToEntityLiving(a2);
        if (entityAIAttackOnCollide.entityPathEntity != null) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIAttackOnCollide a;
        EntityLivingBase a2 = a.attacker.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        if (!a2.isPlayerSleeping()) {
            return false;
        }
        if (!a.longMemory) {
            if (!a.attacker.getNavigator().canNavigate()) {
                return true;
            }
            return false;
        }
        return a.attacker.isWithinHomeDistanceFromPosition(new BlockPos(a2));
    }

    public double func_179512_a(EntityLivingBase a) {
        EntityAIAttackOnCollide a2;
        return a2.attacker.senses * 2.0f * a2.attacker.senses * 2.0f + a.newRotationYaw;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIAttackOnCollide(EntityCreature entityCreature, double d, boolean bl) {
        void a;
        void a2;
        void a3;
        EntityAIAttackOnCollide a4;
        EntityAIAttackOnCollide entityAIAttackOnCollide = a4;
        a4.attacker = a3;
        entityAIAttackOnCollide.worldObj = a4.attacker.worldObj;
        entityAIAttackOnCollide.speedTowardsTarget = a2;
        a4.longMemory = a;
        a4.setMutexBits(3);
    }

    @Override
    public void updateTask() {
        EntityAIAttackOnCollide a;
        EntityAIAttackOnCollide entityAIAttackOnCollide = a;
        a.attacker.getNavigator().setPath(entityAIAttackOnCollide.entityPathEntity, entityAIAttackOnCollide.speedTowardsTarget);
        a.delayCounter = 0;
    }
}

