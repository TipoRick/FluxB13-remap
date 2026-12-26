/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.village.Village;
import net.minecraft.village.VillageDoorInfo;

public class EntityAIRestrictOpenDoor
extends EntityAIBase {
    private VillageDoorInfo frontDoor;
    private EntityCreature entityObj;

    public EntityAIRestrictOpenDoor(EntityCreature a) {
        EntityAIRestrictOpenDoor a2;
        a2.entityObj = a;
        if (!(a2.entityObj.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for RestrictOpenDoorGoal");
        }
    }

    @Override
    public void startExecuting() {
        EntityAIRestrictOpenDoor a;
        a.frontDoor.resetDoorOpeningRestrictionCounter();
    }

    @Override
    public boolean shouldExecute() {
        EntityAIRestrictOpenDoor a;
        if (a.entityObj.worldObj.isDaytime()) {
            return false;
        }
        if (!a.frontDoor.getIsDetachedFromVillageFlag() && a.frontDoor.func_179850_c(new BlockPos(a.entityObj))) {
            return true;
        }
        return false;
    }

    @Override
    public void resetTask() {
        EntityAIRestrictOpenDoor a;
        ((PathNavigateGround)a.entityObj.getNavigator()).setBreakDoors(true);
        ((PathNavigateGround)a.entityObj.getNavigator()).setCanSwim(true);
        a.frontDoor = null;
    }

    @Override
    public void updateTask() {
        EntityAIRestrictOpenDoor a;
        ((PathNavigateGround)a.entityObj.getNavigator()).setBreakDoors(false);
        ((PathNavigateGround)a.entityObj.getNavigator()).setCanSwim(false);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIRestrictOpenDoor a;
        if (a.entityObj.worldObj.isDaytime()) {
            return false;
        }
        BlockPos a2 = new BlockPos(a.entityObj);
        Village a3 = a.entityObj.worldObj.getVillageCollection().getNearestVillage(a2, 16);
        if (a3 == null) {
            return false;
        }
        a.frontDoor = a3.getDoorInfo(a2);
        if (a.frontDoor == null) {
            return false;
        }
        if ((double)a.frontDoor.getDistanceToDoorBlockSq(a2) < 2.25) {
            return true;
        }
        return false;
    }
}

