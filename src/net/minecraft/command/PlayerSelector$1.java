/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;

public final class PlayerSelector$1
implements Predicate {
    public final boolean field_179614_b;
    public final String field_179615_a;

    public PlayerSelector$1(String string, boolean bl) {
        PlayerSelector$1 a;
        a.field_179615_a = string;
        a.field_179614_b = bl;
    }

    public boolean apply(Entity a) {
        PlayerSelector$1 a2;
        if (EntityList.isStringEntityName(a, a2.field_179615_a) != a2.field_179614_b) {
            return true;
        }
        return false;
    }
}

