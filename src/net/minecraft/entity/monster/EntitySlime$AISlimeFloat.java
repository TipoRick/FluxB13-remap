/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySlime$SlimeMoveHelper;
import net.minecraft.pathfinding.PathNavigateGround;

public class EntitySlime$AISlimeFloat
extends EntityAIBase {
    private EntitySlime slime;

    @Override
    public boolean shouldExecute() {
        EntitySlime$AISlimeFloat a;
        if (a.slime.canBeCollidedWith() || a.slime.canBePushed()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntitySlime$AISlimeFloat(EntitySlime entitySlime) {
        void a;
        EntitySlime$AISlimeFloat a2;
        a2.slime = a;
        a2.setMutexBits(5);
        ((PathNavigateGround)entitySlime.getNavigator()).setAvoidsWater(true);
    }

    @Override
    public void updateTask() {
        EntitySlime$AISlimeFloat a;
        if (a.slime.getRNG().nextFloat() < 0.8f) {
            a.slime.getJumpHelper().doJump();
        }
        ((EntitySlime$SlimeMoveHelper)a.slime.getMoveHelper()).setSpeed(1.2);
    }
}

