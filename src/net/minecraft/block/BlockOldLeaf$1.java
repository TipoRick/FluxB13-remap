/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockPlanks$EnumType;

public final class BlockOldLeaf$1
implements Predicate {
    public BlockOldLeaf$1() {
        BlockOldLeaf$1 a;
    }

    public boolean apply(BlockPlanks$EnumType a) {
        if (a.getMetadata() < 4) {
            return true;
        }
        return false;
    }
}

