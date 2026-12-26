/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.passive.EntityRabbit;

public class EntityRabbit$AIPanic
extends EntityAIPanic {
    private EntityRabbit theEntity;

    @Override
    public void updateTask() {
        EntityRabbit$AIPanic a;
        EntityRabbit$AIPanic entityRabbit$AIPanic = a;
        entityRabbit$AIPanic();
        entityRabbit$AIPanic.theEntity.setMovementSpeed(a.randPosX);
    }

    /*
     * WARNING - void declaration
     */
    public EntityRabbit$AIPanic(EntityRabbit entityRabbit, double d) {
        super((EntityCreature)a2, (double)a);
        void a;
        void a2;
        EntityRabbit$AIPanic a3;
        a3.theEntity = entityRabbit;
    }
}

