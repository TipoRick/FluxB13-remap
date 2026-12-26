/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.util.EnumFacing;

public final class BlockHopper$1
implements Predicate {
    public boolean apply(EnumFacing a) {
        if (a != EnumFacing.DOWN) {
            return true;
        }
        return false;
    }

    public BlockHopper$1() {
        BlockHopper$1 a;
    }
}

