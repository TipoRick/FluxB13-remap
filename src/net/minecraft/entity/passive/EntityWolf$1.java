/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;

public class EntityWolf$1
implements Predicate {
    public final EntityWolf field_180095_a;

    public EntityWolf$1(EntityWolf a) {
        EntityWolf$1 a2;
        a2.field_180095_a = a;
    }

    public boolean apply(Entity a) {
        if (a instanceof EntitySheep || a instanceof EntityRabbit) {
            return true;
        }
        return false;
    }
}

