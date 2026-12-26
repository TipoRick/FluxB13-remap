/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.player.EntityPlayer;

public class EntityPigZombie$AITargetAggressor
extends EntityAINearestAttackableTarget {
    public EntityPigZombie$AITargetAggressor(EntityPigZombie a) {
        super((EntityCreature)a, EntityPlayer.class, true);
        EntityPigZombie$AITargetAggressor a2;
    }

    @Override
    public boolean shouldExecute() {
        EntityPigZombie$AITargetAggressor a;
        if (((EntityPigZombie)a.targetClass).isAngry() && super.shouldExecute()) {
            return true;
        }
        return false;
    }
}

