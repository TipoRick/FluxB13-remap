/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityJumpHelper;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntityRabbit$EnumMoveType;

public class EntityRabbit$RabbitJumpHelper
extends EntityJumpHelper {
    public final EntityRabbit theEntity;
    private EntityRabbit field_180069_b;
    private boolean field_180068_d;

    public void func_180066_a(boolean a) {
        a.field_180068_d = a;
    }

    public boolean getIsJumping() {
        EntityRabbit$RabbitJumpHelper a;
        return a.field_180068_d;
    }

    @Override
    public void doJump() {
        EntityRabbit$RabbitJumpHelper a;
        if (a.isJumping) {
            a.field_180069_b.doMovementAction(EntityRabbit$EnumMoveType.ATTACK);
            a.isJumping = false;
        }
    }

    public boolean func_180065_d() {
        EntityRabbit$RabbitJumpHelper a;
        return a.isJumping;
    }

    /*
     * WARNING - void declaration
     */
    public EntityRabbit$RabbitJumpHelper(EntityRabbit entityRabbit, EntityRabbit entityRabbit2) {
        void a;
        void a2;
        EntityRabbit$RabbitJumpHelper a3;
        EntityRabbit$RabbitJumpHelper entityRabbit$RabbitJumpHelper = a3;
        a3.theEntity = a2;
        super((EntityLiving)a);
        entityRabbit$RabbitJumpHelper.field_180068_d = false;
        entityRabbit$RabbitJumpHelper.field_180069_b = entityRabbit2;
    }
}

