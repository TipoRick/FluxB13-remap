/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockPlanks$EnumType;

public final class BlockOldLog$1
implements Predicate {
    public boolean apply(BlockPlanks$EnumType a) {
        if (a.getMetadata() < 4) {
            return true;
        }
        return false;
    }

    public BlockOldLog$1() {
        BlockOldLog$1 a;
    }
}

