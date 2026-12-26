/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;

public final class PlayerSelector$11
implements Predicate {
    public final int field_179597_b;
    public final BlockPos field_179599_a;
    public final int field_179598_c;
    public final int field_179595_d;
    public final int field_179596_e;

    public boolean apply(Entity a) {
        PlayerSelector$11 a2;
        PlayerSelector$11 playerSelector$11 = a2;
        int a3 = (int)a.getDistanceSq(playerSelector$11.field_179599_a);
        if (!(playerSelector$11.field_179597_b >= 0 && a3 < a2.field_179596_e || a2.field_179598_c >= 0 && a3 > a2.field_179595_d)) {
            return true;
        }
        return false;
    }

    public PlayerSelector$11(BlockPos blockPos, int n, int n2, int n3, int n4) {
        PlayerSelector$11 a;
        PlayerSelector$11 playerSelector$11 = a;
        a.field_179599_a = blockPos;
        playerSelector$11.field_179597_b = n;
        playerSelector$11.field_179596_e = n2;
        a.field_179598_c = n3;
        a.field_179595_d = n4;
    }
}

