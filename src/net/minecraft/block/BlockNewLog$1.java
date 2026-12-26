/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockPlanks$EnumType;

public final class BlockNewLog$1
implements Predicate {
    public BlockNewLog$1() {
        BlockNewLog$1 a;
    }

    public boolean apply(BlockPlanks$EnumType a) {
        if (a.getMetadata() >= 4) {
            return true;
        }
        return false;
    }
}

