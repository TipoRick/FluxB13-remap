/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.BlockPos;

public abstract class EntityAIDoorInteract
extends EntityAIBase {
    public EntityLiving theEntity;
    public float entityPositionX;
    public boolean hasStoppedDoorInteraction;
    public BlockDoor doorBlock;
    public BlockPos doorPosition = BlockPos.ORIGIN;
    public float entityPositionZ;

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean shouldExecute() {
        EntityAIDoorInteract a;
        if (a.theEntity.experienceValue == 0) {
            return false;
        }
        PathNavigateGround a2 = (PathNavigateGround)a.theEntity.getNavigator();
        PathEntity a3 = a2.getPath();
        if (a3 != null && !a3.isFinished() && a2.getAvoidsWater()) {
            int a4;
            int n = a4 = 0;
            while (true) {
                EntityAIDoorInteract entityAIDoorInteract;
                void a5;
                if (n >= Math.min(a3.getCurrentPathLength() + 2, a3.getCurrentPathIndex())) break;
                PathPoint pathPoint = a3.getPathPointFromIndex(a4);
                void v1 = a5;
                a.doorPosition = new BlockPos(v1.xCoord, v1.hash + 1, a5.zCoord);
                if (entityAIDoorInteract.theEntity.getDistanceSq(a.doorPosition.getY(), a.theEntity.entityLivingToAttack, a.doorPosition.getZ()) <= 2.25) {
                    EntityAIDoorInteract entityAIDoorInteract2 = a;
                    entityAIDoorInteract2.doorBlock = entityAIDoorInteract2.getBlockDoor(entityAIDoorInteract2.doorPosition);
                    if (entityAIDoorInteract2.doorBlock != null) {
                        return true;
                    }
                }
                n = ++a4;
            }
            EntityAIDoorInteract entityAIDoorInteract = a;
            a.doorPosition = new BlockPos(a.theEntity).east();
            entityAIDoorInteract.doorBlock = entityAIDoorInteract.getBlockDoor(entityAIDoorInteract.doorPosition);
            if (entityAIDoorInteract.doorBlock != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAIDoorInteract a;
        EntityAIDoorInteract entityAIDoorInteract = this;
        float a2 = (float)((double)((float)entityAIDoorInteract.doorPosition.getY() + 0.5f) - this.theEntity.bodyHelper);
        EntityAIDoorInteract entityAIDoorInteract2 = a;
        float a3 = (float)((double)((float)entityAIDoorInteract.doorPosition.getZ() + 0.5f) - entityAIDoorInteract2.theEntity.limbSwingAmount);
        if (entityAIDoorInteract2.entityPositionZ * a2 + a.entityPositionX * a3 < 0.0f) {
            a.hasStoppedDoorInteraction = true;
        }
    }

    public EntityAIDoorInteract(EntityLiving a) {
        EntityAIDoorInteract a2;
        a2.theEntity = a;
        if (!(a2.theEntity.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
        }
    }

    @Override
    public void updateTask() {
        EntityAIDoorInteract a;
        EntityAIDoorInteract entityAIDoorInteract = a;
        entityAIDoorInteract.hasStoppedDoorInteraction = false;
        a.entityPositionZ = (float)((double)((float)entityAIDoorInteract.doorPosition.getY() + 0.5f) - a.theEntity.bodyHelper);
        entityAIDoorInteract.entityPositionX = (float)((double)((float)entityAIDoorInteract.doorPosition.getZ() + 0.5f) - a.theEntity.limbSwingAmount);
    }

    private BlockDoor getBlockDoor(BlockPos a) {
        EntityAIDoorInteract a2;
        Block a3 = a2.theEntity.worldObj.getBlockState(a).getBlock();
        if (a3 instanceof BlockDoor && a3.getMaterial() == Material.water) {
            return (BlockDoor)a3;
        }
        return null;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIDoorInteract a;
        if (!a.hasStoppedDoorInteraction) {
            return true;
        }
        return false;
    }
}

