/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntitySpider;

public class EntitySpider$AISpiderTarget
extends EntityAINearestAttackableTarget {
    @Override
    public boolean shouldExecute() {
        EntitySpider$AISpiderTarget a;
        if (a.targetClass.getBrightness(1.0f) >= 0.5f) {
            return false;
        }
        return super.shouldExecute();
    }

    public EntitySpider$AISpiderTarget(EntitySpider a, Class a2) {
        super((EntityCreature)a, a2, true);
        EntitySpider$AISpiderTarget a3;
    }
}

