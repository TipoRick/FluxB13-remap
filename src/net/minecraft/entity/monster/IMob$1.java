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

public final class IMob$1
implements Predicate {
    public boolean apply(Entity a) {
        return a instanceof IMob;
    }

    public IMob$1() {
        IMob$1 a;
    }
}

