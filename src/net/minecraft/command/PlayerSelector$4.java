/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 */
package net.minecraft.command;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;

public final class PlayerSelector$4
implements Comparator {
    public final BlockPos field_179612_a;

    public PlayerSelector$4(BlockPos blockPos) {
        PlayerSelector$4 a;
        a.field_179612_a = blockPos;
    }

    public int compare(Entity a, Entity a2) {
        PlayerSelector$4 a3;
        return ComparisonChain.start().compare(a.getDistanceSqToCenter(a3.field_179612_a), a2.getDistanceSqToCenter(a3.field_179612_a)).result();
    }
}

