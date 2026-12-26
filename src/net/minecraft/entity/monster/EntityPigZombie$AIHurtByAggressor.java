/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.monster.EntityPigZombie;

public class EntityPigZombie$AIHurtByAggressor
extends EntityAIHurtByTarget {
    public EntityPigZombie$AIHurtByAggressor(EntityPigZombie a) {
        super((EntityCreature)a, true, new Class[0]);
        EntityPigZombie$AIHurtByAggressor a2;
    }

    @Override
    public void setEntityAttackTarget(EntityCreature a, EntityLivingBase a2) {
        EntityPigZombie$AIHurtByAggressor a3;
        EntityCreature entityCreature = a;
        super.setEntityAttackTarget(entityCreature, a2);
        if (entityCreature instanceof EntityPigZombie) {
            EntityPigZombie.access$000((EntityPigZombie)a, a2);
        }
    }
}

