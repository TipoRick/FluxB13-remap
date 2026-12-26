/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathNavigateGround;

public class EntityAIRestrictSun
extends EntityAIBase {
    private EntityCreature theEntity;

    @Override
    public boolean shouldExecute() {
        EntityAIRestrictSun a;
        return a.theEntity.worldObj.isDaytime();
    }

    @Override
    public void startExecuting() {
        EntityAIRestrictSun a;
        ((PathNavigateGround)a.theEntity.getNavigator()).setEnterDoors(true);
    }

    @Override
    public void resetTask() {
        EntityAIRestrictSun a;
        ((PathNavigateGround)a.theEntity.getNavigator()).setEnterDoors(false);
    }

    public EntityAIRestrictSun(EntityCreature entityCreature) {
        EntityAIRestrictSun a;
        a.theEntity = entityCreature;
    }
}

