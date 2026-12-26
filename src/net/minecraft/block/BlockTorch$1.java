/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.util.EnumFacing;

public final class BlockTorch$1
implements Predicate {
    public boolean apply(EnumFacing a) {
        if (a != EnumFacing.SOUTH) {
            return true;
        }
        return false;
    }

    public BlockTorch$1() {
        BlockTorch$1 a;
    }
}

