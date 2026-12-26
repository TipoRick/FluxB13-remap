/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySlime$SlimeMoveHelper;
import net.minecraft.entity.player.EntityPlayer;

public class EntitySlime$AISlimeAttack
extends EntityAIBase {
    private EntitySlime slime;
    private int field_179465_b;

    @Override
    public boolean shouldExecute() {
        EntitySlime$AISlimeAttack a;
        EntityLivingBase a2 = a.slime.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        if (!a2.isPlayerSleeping()) {
            return false;
        }
        if (a2 instanceof EntityPlayer && ((EntityPlayer)a2).capabilities.allowFlying) {
            return false;
        }
        if (--a.field_179465_b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntitySlime$AISlimeAttack a;
        EntitySlime$AISlimeAttack entitySlime$AISlimeAttack = a;
        this.slime.faceEntity(entitySlime$AISlimeAttack.slime.getAttackTarget(), 10.0f, 10.0f);
        ((EntitySlime$SlimeMoveHelper)entitySlime$AISlimeAttack.slime.getMoveHelper()).func_179920_a(a.slime.prevDistanceWalkedModified, a.slime.makesSoundOnLand());
    }

    /*
     * WARNING - void declaration
     */
    public EntitySlime$AISlimeAttack(EntitySlime entitySlime) {
        void a;
        EntitySlime$AISlimeAttack a2;
        a2.slime = a;
        a2.setMutexBits(2);
    }

    @Override
    public boolean continueExecuting() {
        EntitySlime$AISlimeAttack a;
        EntityLivingBase a2 = a.slime.getAttackTarget();
        if (a2 == null) {
            return false;
        }
        if (!a2.isPlayerSleeping()) {
            return false;
        }
        if (!(a2 instanceof EntityPlayer) || !((EntityPlayer)a2).capabilities.allowFlying) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntitySlime$AISlimeAttack a;
        a.field_179465_b = 300;
        super.updateTask();
    }
}

