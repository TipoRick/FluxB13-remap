/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.passive.EntityRabbit;

public class EntityRabbit$AIEvilAttack
extends EntityAIAttackOnCollide {
    public EntityRabbit$AIEvilAttack(EntityRabbit a) {
        super(a, EntityLivingBase.class, 1.4, true);
        EntityRabbit$AIEvilAttack a2;
    }

    @Override
    public double func_179512_a(EntityLivingBase a) {
        return 4.0f + a.newRotationYaw;
    }
}

