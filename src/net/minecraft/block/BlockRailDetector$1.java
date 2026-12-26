/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockRailBase$EnumRailDirection;

public final class BlockRailDetector$1
implements Predicate {
    public BlockRailDetector$1() {
        BlockRailDetector$1 a;
    }

    public boolean apply(BlockRailBase$EnumRailDirection a) {
        if (a != BlockRailBase$EnumRailDirection.EAST_WEST && a != BlockRailBase$EnumRailDirection.SOUTH_WEST && a != BlockRailBase$EnumRailDirection.NORTH_EAST && a != BlockRailBase$EnumRailDirection.ASCENDING_EAST) {
            return true;
        }
        return false;
    }
}

