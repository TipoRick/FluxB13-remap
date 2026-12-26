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

public final class PlayerSelector$7
implements Predicate {
    public final int field_179620_a;

    public boolean apply(Entity a) {
        PlayerSelector$7 a2;
        if (!(a instanceof EntityPlayerMP)) {
            return false;
        }
        if (((EntityPlayerMP)a).theItemInWorldManager.getGameType().getID() == a2.field_179620_a) {
            return true;
        }
        return false;
    }

    public PlayerSelector$7(int n) {
        PlayerSelector$7 a;
        a.field_179620_a = n;
    }
}

