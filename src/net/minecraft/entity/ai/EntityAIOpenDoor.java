/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIDoorInteract;
import net.minecraft.util.BlockPos;

public class EntityAIOpenDoor
extends EntityAIDoorInteract {
    public int closeDoorTemporisation;
    public boolean closeDoor;

    @Override
    public void startExecuting() {
        EntityAIOpenDoor a;
        EntityAIOpenDoor entityAIOpenDoor = a;
        --entityAIOpenDoor.closeDoorTemporisation;
        super.startExecuting();
    }

    @Override
    public void resetTask() {
        EntityAIOpenDoor a;
        if (a.closeDoor) {
            EntityAIOpenDoor entityAIOpenDoor = a;
            entityAIOpenDoor.doorBlock.toggleDoor(entityAIOpenDoor.theEntity.worldObj, (BlockPos)a.closeDoorTemporisation, false);
        }
    }

    @Override
    public boolean continueExecuting() {
        EntityAIOpenDoor a;
        if (a.closeDoor && a.closeDoorTemporisation > 0 && super.continueExecuting()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIOpenDoor(EntityLiving entityLiving, boolean bl) {
        void a;
        EntityAIOpenDoor a2;
        EntityAIOpenDoor entityAIOpenDoor = a2;
        void v1 = a;
        super((EntityLiving)v1);
        entityAIOpenDoor.theEntity = v1;
        entityAIOpenDoor.closeDoor = bl;
    }

    @Override
    public void updateTask() {
        EntityAIOpenDoor a;
        a.closeDoorTemporisation = 20;
        a.doorBlock.toggleDoor(a.theEntity.worldObj, (BlockPos)a.closeDoorTemporisation, true);
    }
}

