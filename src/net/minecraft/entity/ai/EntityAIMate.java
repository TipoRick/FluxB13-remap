/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.List;
import java.util.Random;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovementInput;
import net.minecraft.world.World;

public class EntityAIMate
extends EntityAIBase {
    private EntityAnimal theAnimal;
    public World theWorld;
    public int spawnBabyDelay;
    private EntityAnimal targetMate;
    public double moveSpeed;

    /*
     * WARNING - void declaration
     */
    @Override
    private void resetTask() {
        EntityAIMate a;
        EntityAIMate entityAIMate = a;
        EntityAgeable a2 = entityAIMate.theAnimal.createChild(entityAIMate.targetMate);
        if (a2 != null) {
            void a3;
            EntityPlayer a4 = a.theAnimal.getPlayerInLove();
            if (a4 == null && a.targetMate.getPlayerInLove() != null) {
                a4 = a.targetMate.getPlayerInLove();
            }
            if (a4 != null) {
                a4.triggerAchievement(StatList.animalsBredStat);
                if (a.theAnimal instanceof EntityCow) {
                    a4.triggerAchievement(AchievementList.portal);
                }
            }
            EntityAIMate entityAIMate2 = a;
            entityAIMate2.theAnimal.setGrowingAge(6000);
            entityAIMate2.targetMate.setGrowingAge(6000);
            entityAIMate2.theAnimal.resetInLove();
            entityAIMate2.targetMate.resetInLove();
            EntityAgeable entityAgeable = a2;
            entityAgeable.setGrowingAge(-24000);
            entityAgeable.setLocationAndAngles(entityAIMate2.theAnimal.bodyHelper, a.theAnimal.entityLivingToAttack, a.theAnimal.limbSwingAmount, 0.0f, 0.0f);
            entityAIMate2.theWorld.spawnEntityInWorld(a2);
            Random a5 = a.theAnimal.getRNG();
            boolean bl = false;
            void v3 = a3;
            while (true) {
                if (v3 >= 7) break;
                Random random = a5;
                double a6 = random.nextGaussian() * 0.02;
                double a7 = random.nextGaussian() * 0.02;
                double a8 = random.nextGaussian() * 0.02;
                double a9 = random.nextDouble() * (double)a.theAnimal.senses * 2.0 - (double)a.theAnimal.senses;
                double a10 = 0.5 + a5.nextDouble() * (double)a.theAnimal.width;
                EntityAIMate entityAIMate3 = a;
                double a11 = random.nextDouble() * (double)entityAIMate3.theAnimal.senses * 2.0 - (double)a.theAnimal.senses;
                entityAIMate3.theWorld.spawnParticle(EnumParticleTypes.SPELL, a.theAnimal.bodyHelper + a9, a.theAnimal.entityLivingToAttack + a10, a.theAnimal.limbSwingAmount + a11, a6, a7, a8, new int[0]);
                v3 = ++a3;
            }
            if (a.theWorld.getGameRules().getBoolean(MovementInput.method163("b\u000eK\u000ed-i\u000er"))) {
                EntityAIMate entityAIMate4 = a;
                a.theWorld.spawnEntityInWorld(new EntityXPOrb(entityAIMate4.theWorld, entityAIMate4.theAnimal.bodyHelper, a.theAnimal.entityLivingToAttack, a.theAnimal.limbSwingAmount, a5.nextInt(7) + 1));
            }
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityAIMate a;
        if (!a.theAnimal.canDespawn()) {
            return false;
        }
        EntityAIMate entityAIMate = a;
        entityAIMate.targetMate = entityAIMate.getNearbyMate();
        if (entityAIMate.targetMate != null) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIMate a;
        EntityAIMate entityAIMate = this;
        EntityAIMate entityAIMate2 = a;
        entityAIMate.theAnimal.getLookHelper().setLookPositionWithEntity(entityAIMate2.targetMate, 10.0f, a.theAnimal.getMaxFallHeight());
        EntityAIMate entityAIMate3 = a;
        entityAIMate.theAnimal.getNavigator().tryMoveToEntityLiving(entityAIMate3.targetMate, entityAIMate3.moveSpeed);
        ++a.spawnBabyDelay;
        if (entityAIMate2.spawnBabyDelay >= 60) {
            EntityAIMate entityAIMate4 = a;
            if (entityAIMate4.theAnimal.getDistanceSqToEntity(entityAIMate4.targetMate) < 9.0) {
                a.resetTask();
            }
        }
    }

    public void spawnBaby() {
        EntityAIMate a;
        EntityAIMate entityAIMate = a;
        entityAIMate.targetMate = null;
        entityAIMate.spawnBabyDelay = 0;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIMate a;
        if (a.targetMate.isPlayerSleeping() && a.targetMate.canDespawn()) {
            if (a.spawnBabyDelay < 60) {
                return true;
            }
        }
        return false;
    }

    private EntityAnimal getNearbyMate() {
        EntityAIMate a;
        float a2 = 8.0f;
        EntityAIMate entityAIMate = a;
        List a3 = entityAIMate.theWorld.getEntitiesWithinAABB(entityAIMate.theAnimal.getClass(), a.theAnimal.getEntityBoundingBox().offset(a2, a2, a2));
        double a4 = Double.MAX_VALUE;
        EntityAnimal a5 = null;
        for (EntityAnimal a6 : a3) {
            if (!a.theAnimal.canMateWith(a6) || !(a.theAnimal.getDistanceSqToEntity(a6) < a4)) continue;
            a5 = a6;
            a4 = a.theAnimal.getDistanceSqToEntity(a6);
        }
        return a5;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIMate(EntityAnimal entityAnimal, double d) {
        void a;
        void a2;
        EntityAIMate a3;
        EntityAIMate entityAIMate = a3;
        entityAIMate.theAnimal = a2;
        entityAIMate.theWorld = a2.worldObj;
        a3.moveSpeed = a;
        a3.setMutexBits(3);
    }
}

