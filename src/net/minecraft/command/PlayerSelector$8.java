/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.scoreboard.Team;

public final class PlayerSelector$8
implements Predicate {
    public final String field_179623_a;
    public final boolean field_179622_b;

    public boolean apply(Entity a) {
        PlayerSelector$8 a2;
        String a3;
        if (!(a instanceof EntityLivingBase)) {
            return false;
        }
        Team a4 = ((EntityLivingBase)a).getTeam();
        String string = a3 = a4 == null ? "" : a4.getRegisteredName();
        if (a3.equals(a2.field_179623_a) != a2.field_179622_b) {
            return true;
        }
        return false;
    }

    public PlayerSelector$8(String string, boolean bl) {
        PlayerSelector$8 a;
        a.field_179623_a = string;
        a.field_179622_b = bl;
    }
}

