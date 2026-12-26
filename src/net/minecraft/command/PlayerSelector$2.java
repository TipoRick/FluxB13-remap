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

public final class PlayerSelector$2
implements Predicate {
    public final int field_179618_a;
    public final int field_179617_b;

    public PlayerSelector$2(int n, int n2) {
        PlayerSelector$2 a;
        a.field_179617_b = n;
        a.field_179618_a = n2;
    }

    /*
     * WARNING - void declaration
     */
    public boolean apply(Entity entity) {
        PlayerSelector$2 a;
        void a2;
        int a3 = PlayerSelector.func_179650_a((int)Math.floor(a2.stepHeight));
        if (this.field_179617_b > a.field_179618_a) {
            if (a3 >= a.field_179617_b || a3 <= a.field_179618_a) {
                return true;
            }
            return false;
        }
        if (a3 >= a.field_179617_b && a3 <= a.field_179618_a) {
            return true;
        }
        return false;
    }
}

