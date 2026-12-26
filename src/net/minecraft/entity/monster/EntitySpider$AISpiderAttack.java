/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.monster.EntitySpider;

public class EntitySpider$AISpiderAttack
extends EntityAIAttackOnCollide {
    @Override
    public boolean continueExecuting() {
        EntitySpider$AISpiderAttack a;
        if (a.attacker.getBrightness(1.0f) >= 0.5f) {
            if (a.attacker.getRNG().nextInt(100) == 0) {
                a.attacker.setAttackTarget(null);
                return false;
            }
        }
        return super.continueExecuting();
    }

    public EntitySpider$AISpiderAttack(EntitySpider a, Class a2) {
        super(a, a2, 1.0, true);
        EntitySpider$AISpiderAttack a3;
    }

    @Override
    public double func_179512_a(EntityLivingBase a) {
        return 4.0f + a.newRotationYaw;
    }
}

