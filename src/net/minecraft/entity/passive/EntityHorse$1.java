/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;

public final class EntityHorse$1
implements Predicate {
    public EntityHorse$1() {
        EntityHorse$1 a;
    }

    public boolean apply(Entity a) {
        if (a instanceof EntityHorse && ((EntityHorse)a).getCanSpawnHere()) {
            return true;
        }
        return false;
    }
}

