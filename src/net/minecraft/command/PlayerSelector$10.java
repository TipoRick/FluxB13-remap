/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

public final class PlayerSelector$10
implements Predicate {
    public final String field_179602_a;
    public final boolean field_179601_b;

    public boolean apply(Entity a) {
        PlayerSelector$10 a2;
        if (a.getSplashSound().equals(a2.field_179602_a) != a2.field_179601_b) {
            return true;
        }
        return false;
    }

    public PlayerSelector$10(String string, boolean bl) {
        PlayerSelector$10 a;
        a.field_179602_a = string;
        a.field_179601_b = bl;
    }
}

