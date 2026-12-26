/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySlime$SlimeMoveHelper;

public class EntitySlime$AISlimeHop
extends EntityAIBase {
    private EntitySlime slime;

    @Override
    public boolean shouldExecute() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public EntitySlime$AISlimeHop(EntitySlime entitySlime) {
        void a;
        EntitySlime$AISlimeHop a2;
        a2.slime = a;
        a2.setMutexBits(5);
    }

    @Override
    public void updateTask() {
        EntitySlime$AISlimeHop a;
        ((EntitySlime$SlimeMoveHelper)a.slime.getMoveHelper()).setSpeed(1.0);
    }
}

