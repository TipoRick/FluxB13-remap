/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIDoorInteract;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;

public class EntityAIBreakDoor
extends EntityAIDoorInteract {
    private int breakingTime;
    private int previousBreakProgress = -1;

    @Override
    public boolean shouldExecute() {
        EntityAIBreakDoor a;
        EntityAIBreakDoor entityAIBreakDoor = a;
        double a2 = this.theEntity.getDistanceSqToCenter((BlockPos)entityAIBreakDoor.breakingTime);
        if (entityAIBreakDoor.breakingTime <= 240) {
            EntityAIBreakDoor entityAIBreakDoor2 = a;
            BlockDoor a3 = entityAIBreakDoor2.doorBlock;
            if (!BlockDoor.isPassable(entityAIBreakDoor2.theEntity.worldObj, (BlockPos)a.breakingTime) && a2 < 4.0) {
                boolean a4 = true;
                return true;
            }
        }
        boolean a5 = false;
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAIBreakDoor a;
        EntityAIBreakDoor entityAIBreakDoor = a;
        super.startExecuting();
        entityAIBreakDoor.theEntity.worldObj.sendBlockBreakProgress(a.theEntity.getPortalCooldown(), (BlockPos)a.breakingTime, -1);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIBreakDoor(EntityLiving entityLiving) {
        super((EntityLiving)a);
        void a;
        EntityAIBreakDoor a2;
    }

    @Override
    public void resetTask() {
        EntityAIBreakDoor a;
        EntityAIBreakDoor entityAIBreakDoor = a;
        super.startExecuting();
        if (entityAIBreakDoor.theEntity.getRNG().nextInt(20) == 0) {
            a.theEntity.worldObj.playAuxSFX(1010, (BlockPos)a.breakingTime, 0);
        }
        EntityAIBreakDoor entityAIBreakDoor2 = a;
        ++entityAIBreakDoor2.breakingTime;
        int a2 = (int)((float)entityAIBreakDoor2.breakingTime / 240.0f * 10.0f);
        if (a2 != a.previousBreakProgress) {
            a.theEntity.worldObj.sendBlockBreakProgress(a.theEntity.getPortalCooldown(), (BlockPos)a.breakingTime, a2);
            a.previousBreakProgress = a2;
        }
        if (a.breakingTime == 240 && a.theEntity.worldObj.getDifficulty() == EnumDifficulty.HARD) {
            a.theEntity.worldObj.canLightningStrike((BlockPos)a.breakingTime);
            EntityAIBreakDoor entityAIBreakDoor3 = a;
            a.theEntity.worldObj.playAuxSFX(1012, (BlockPos)entityAIBreakDoor3.breakingTime, 0);
            EntityAIBreakDoor entityAIBreakDoor4 = a;
            entityAIBreakDoor3.theEntity.worldObj.playAuxSFX(2001, (BlockPos)entityAIBreakDoor4.breakingTime, Block.getIdFromBlock(entityAIBreakDoor4.doorBlock));
        }
    }

    @Override
    public void updateTask() {
        EntityAIBreakDoor a;
        super.updateTask();
        a.breakingTime = 0;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIBreakDoor a;
        if (!super.shouldExecute()) {
            return false;
        }
        if (!a.theEntity.worldObj.getGameRules().getBoolean("mobGriefing")) {
            return false;
        }
        EntityAIBreakDoor entityAIBreakDoor = a;
        BlockDoor a2 = entityAIBreakDoor.doorBlock;
        if (!BlockDoor.isPassable(entityAIBreakDoor.theEntity.worldObj, (BlockPos)a.breakingTime)) {
            return true;
        }
        return false;
    }
}

