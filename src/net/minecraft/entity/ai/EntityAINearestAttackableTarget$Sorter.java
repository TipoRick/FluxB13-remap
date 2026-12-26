/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.Comparator;
import net.minecraft.entity.Entity;

public class EntityAINearestAttackableTarget$Sorter
implements Comparator {
    private final Entity theEntity;

    public EntityAINearestAttackableTarget$Sorter(Entity entity) {
        EntityAINearestAttackableTarget$Sorter a;
        a.theEntity = entity;
    }

    public int compare(Entity a, Entity a2) {
        double a3;
        EntityAINearestAttackableTarget$Sorter a4;
        EntityAINearestAttackableTarget$Sorter entityAINearestAttackableTarget$Sorter = a4;
        double a5 = entityAINearestAttackableTarget$Sorter.theEntity.getDistanceSqToEntity(a);
        if (a5 < (a3 = entityAINearestAttackableTarget$Sorter.theEntity.getDistanceSqToEntity(a2))) {
            return -1;
        }
        if (a5 > a3) {
            return 1;
        }
        return 0;
    }
}

