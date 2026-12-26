/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.util.EnumFacing;

public final class BlockStem$1
implements Predicate {
    public BlockStem$1() {
        BlockStem$1 a;
    }

    public boolean apply(EnumFacing a) {
        if (a != EnumFacing.SOUTH) {
            return true;
        }
        return false;
    }
}

