/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public final class PlayerSelector$5
implements Predicate {
    public boolean apply(Entity a) {
        return a instanceof EntityPlayer;
    }

    public PlayerSelector$5() {
        PlayerSelector$5 a;
    }
}

