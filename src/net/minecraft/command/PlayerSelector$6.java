/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;

public final class PlayerSelector$6
implements Predicate {
    public final int field_179627_a;
    public final int field_179626_b;

    public boolean apply(Entity a) {
        PlayerSelector$6 a2;
        if (!(a instanceof EntityPlayerMP)) {
            return false;
        }
        EntityPlayerMP a3 = (EntityPlayerMP)a;
        if (a2.field_179627_a <= -1 || a3.flyToggleTimer >= a2.field_179627_a) {
            if (a2.field_179626_b <= -1 || a3.flyToggleTimer <= a2.field_179626_b) {
                return true;
            }
        }
        return false;
    }

    public PlayerSelector$6(int n, int n2) {
        PlayerSelector$6 a;
        a.field_179627_a = n;
        a.field_179626_b = n2;
    }
}

