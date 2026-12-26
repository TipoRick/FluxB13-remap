/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.passive.EntityRabbit;

public class EntityRabbit$AIAvoidEntity
extends EntityAIAvoidEntity {
    private EntityRabbit entityInstance;

    @Override
    public void updateTask() {
        EntityRabbit$AIAvoidEntity a;
        super.startExecuting();
    }

    /*
     * WARNING - void declaration
     */
    public EntityRabbit$AIAvoidEntity(EntityRabbit entityRabbit, Class clazz, float f, double d, double d2) {
        super((EntityCreature)a5, (Class)a4, (float)a3, (double)a2, (double)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityRabbit$AIAvoidEntity a6;
        a6.entityInstance = entityRabbit;
    }
}

