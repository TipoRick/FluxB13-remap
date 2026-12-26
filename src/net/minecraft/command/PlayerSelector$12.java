/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.command.PlayerSelector;
import net.minecraft.entity.Entity;

public final class PlayerSelector$12
implements Predicate {
    public final int field_179593_a;
    public final int field_179592_b;

    /*
     * WARNING - void declaration
     */
    public boolean apply(Entity entity) {
        PlayerSelector$12 a;
        void a2;
        int a3 = PlayerSelector.func_179650_a((int)Math.floor(a2.prevDistanceWalkedModified));
        if (this.field_179593_a > a.field_179592_b) {
            if (a3 >= a.field_179593_a || a3 <= a.field_179592_b) {
                return true;
            }
            return false;
        }
        if (a3 >= a.field_179593_a && a3 <= a.field_179592_b) {
            return true;
        }
        return false;
    }

    public PlayerSelector$12(int n, int n2) {
        PlayerSelector$12 a;
        a.field_179593_a = n;
        a.field_179592_b = n2;
    }
}

