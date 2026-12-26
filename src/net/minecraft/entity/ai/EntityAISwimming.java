/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathNavigateGround;

public class EntityAISwimming
extends EntityAIBase {
    private EntityLiving theEntity;

    @Override
    public void updateTask() {
        EntityAISwimming a;
        if (a.theEntity.getRNG().nextFloat() < 0.8f) {
            a.theEntity.getJumpHelper().doJump();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityAISwimming(EntityLiving entityLiving) {
        void a;
        EntityAISwimming a2;
        a2.theEntity = a;
        a2.setMutexBits(4);
        ((PathNavigateGround)entityLiving.getNavigator()).setAvoidsWater(true);
    }

    @Override
    public boolean shouldExecute() {
        EntityAISwimming a;
        if (a.theEntity.canBeCollidedWith() || a.theEntity.canBePushed()) {
            return true;
        }
        return false;
    }
}

