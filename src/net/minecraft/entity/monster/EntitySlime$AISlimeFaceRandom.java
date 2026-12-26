/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySlime$SlimeMoveHelper;

public class EntitySlime$AISlimeFaceRandom
extends EntityAIBase {
    private float field_179459_b;
    private EntitySlime slime;
    private int field_179460_c;

    @Override
    public void updateTask() {
        EntitySlime$AISlimeFaceRandom a;
        if (--a.field_179460_c <= 0) {
            EntitySlime$AISlimeFaceRandom entitySlime$AISlimeFaceRandom = a;
            EntitySlime$AISlimeFaceRandom entitySlime$AISlimeFaceRandom2 = a;
            entitySlime$AISlimeFaceRandom.field_179460_c = 40 + entitySlime$AISlimeFaceRandom2.slime.getRNG().nextInt(60);
            entitySlime$AISlimeFaceRandom.field_179459_b = entitySlime$AISlimeFaceRandom2.slime.getRNG().nextInt(360);
        }
        ((EntitySlime$SlimeMoveHelper)a.slime.getMoveHelper()).func_179920_a(a.field_179459_b, false);
    }

    /*
     * WARNING - void declaration
     */
    public EntitySlime$AISlimeFaceRandom(EntitySlime entitySlime) {
        void a;
        EntitySlime$AISlimeFaceRandom a2;
        a2.slime = a;
        a2.setMutexBits(2);
    }

    @Override
    public boolean shouldExecute() {
        EntitySlime$AISlimeFaceRandom a;
        if (a.slime.getAttackTarget() == null && (a.slime.prevLimbSwingAmount || a.slime.canBeCollidedWith() || a.slime.canBePushed())) {
            return true;
        }
        return false;
    }
}

