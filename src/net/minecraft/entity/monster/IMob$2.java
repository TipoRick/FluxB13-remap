/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.IMob;

public final class IMob$2
implements Predicate {
    public boolean apply(Entity a) {
        if (a instanceof IMob && !a.isInvisible()) {
            return true;
        }
        return false;
    }

    public IMob$2() {
        IMob$2 a;
    }
}

