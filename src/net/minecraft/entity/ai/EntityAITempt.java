/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.pathfinding.PathNavigateGround;

public class EntityAITempt
extends EntityAIBase {
    private Item temptItem;
    private boolean isRunning;
    private int delayTemptCounter;
    private double speed;
    private boolean scaredByPlayerMovement;
    private double targetX;
    private double targetY;
    private double targetZ;
    private double pitch;
    private EntityCreature temptedEntity;
    private EntityPlayer temptingPlayer;
    private boolean avoidWater;
    private double yaw;

    @Override
    public boolean shouldExecute() {
        EntityAITempt a;
        if (a.delayTemptCounter > 0) {
            --a.delayTemptCounter;
            return false;
        }
        EntityAITempt entityAITempt = a;
        a.temptingPlayer = entityAITempt.temptedEntity.worldObj.getClosestPlayerToEntity(a.temptedEntity, 10.0);
        if (entityAITempt.temptingPlayer == null) {
            return false;
        }
        ItemStack a2 = a.temptingPlayer.getItemInUse();
        if (a2 == null) {
            return false;
        }
        if (a2.getItem() == a.temptItem) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAITempt a;
        if (a.scaredByPlayerMovement) {
            EntityAITempt entityAITempt = a;
            if (entityAITempt.temptedEntity.getDistanceSqToEntity(entityAITempt.temptingPlayer) < 36.0) {
                EntityAITempt entityAITempt2 = a;
                if (entityAITempt2.temptingPlayer.getDistanceSq(entityAITempt2.yaw, a.pitch, a.targetY) > 0.010000000000000002) {
                    return false;
                }
                if (Math.abs((double)a.temptingPlayer.isJumping - a.speed) > 5.0 || Math.abs((double)a.temptingPlayer.experienceTotal - a.targetZ) > 5.0) {
                    return false;
                }
            } else {
                EntityAITempt entityAITempt3 = a;
                entityAITempt3.yaw = entityAITempt3.temptingPlayer.movedDistance;
                entityAITempt3.pitch = entityAITempt3.temptingPlayer.renderOffsetY;
                entityAITempt3.targetY = entityAITempt3.temptingPlayer.limbSwingAmount;
            }
            EntityAITempt entityAITempt4 = a;
            entityAITempt4.speed = entityAITempt4.temptingPlayer.isJumping;
            entityAITempt4.targetZ = entityAITempt4.temptingPlayer.experienceTotal;
        }
        return a.shouldExecute();
    }

    @Override
    public void startExecuting() {
        EntityAITempt a;
        EntityAITempt entityAITempt = a;
        this.temptedEntity.getLookHelper().setLookPositionWithEntity(entityAITempt.temptingPlayer, 30.0f, a.temptedEntity.getMaxFallHeight());
        if (entityAITempt.temptedEntity.getDistanceSqToEntity(a.temptingPlayer) < 6.25) {
            a.temptedEntity.getNavigator().onUpdateNavigation();
            return;
        }
        EntityAITempt entityAITempt2 = a;
        a.temptedEntity.getNavigator().tryMoveToEntityLiving(entityAITempt2.temptingPlayer, entityAITempt2.targetX);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAITempt(EntityCreature entityCreature, double d, Item item, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityAITempt a5;
        EntityAITempt entityAITempt = a5;
        a5.temptedEntity = a4;
        entityAITempt.targetX = a3;
        entityAITempt.temptItem = a2;
        a5.scaredByPlayerMovement = a;
        a5.setMutexBits(3);
        if (!(entityCreature.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for TemptGoal");
        }
    }

    @Override
    public void resetTask() {
        EntityAITempt a;
        a.temptingPlayer = null;
        a.temptedEntity.getNavigator().onUpdateNavigation();
        a.delayTemptCounter = 100;
        a.avoidWater = false;
        ((PathNavigateGround)a.temptedEntity.getNavigator()).setAvoidSun(a.isRunning);
    }

    @Override
    public void updateTask() {
        EntityAITempt a;
        EntityAITempt entityAITempt = a;
        EntityAITempt entityAITempt2 = a;
        entityAITempt2.yaw = entityAITempt2.temptingPlayer.movedDistance;
        entityAITempt2.pitch = entityAITempt2.temptingPlayer.renderOffsetY;
        a.targetY = entityAITempt2.temptingPlayer.limbSwingAmount;
        entityAITempt.avoidWater = true;
        entityAITempt.isRunning = ((PathNavigateGround)a.temptedEntity.getNavigator()).getEnterDoors();
        ((PathNavigateGround)a.temptedEntity.getNavigator()).setAvoidSun(false);
    }

    public boolean isRunning() {
        EntityAITempt a;
        return a.avoidWater;
    }
}

