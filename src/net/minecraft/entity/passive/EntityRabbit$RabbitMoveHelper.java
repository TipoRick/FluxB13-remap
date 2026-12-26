/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.passive.EntityRabbit;

public class EntityRabbit$RabbitMoveHelper
extends EntityMoveHelper {
    private EntityRabbit theEntity;

    @Override
    public void onUpdateMoveHelper() {
        EntityRabbit$RabbitMoveHelper a;
        if (a.theEntity.prevLimbSwingAmount && !a.theEntity.isCarrotEaten()) {
            a.theEntity.setMovementSpeed(0.0);
        }
        super.onUpdateMoveHelper();
    }

    /*
     * WARNING - void declaration
     */
    public EntityRabbit$RabbitMoveHelper(EntityRabbit entityRabbit) {
        super((EntityLiving)a);
        void a;
        EntityRabbit$RabbitMoveHelper a2;
        a2.theEntity = entityRabbit;
    }
}

