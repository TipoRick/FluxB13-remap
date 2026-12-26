/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block.state;

import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockWorldState;

public final class BlockWorldState$1
implements Predicate {
    public final Predicate field_177504_a;

    public boolean apply(BlockWorldState a) {
        BlockWorldState$1 a2;
        if (a != null && a2.field_177504_a.apply((Object)a.getBlockState())) {
            return true;
        }
        return false;
    }

    public BlockWorldState$1(Predicate predicate) {
        BlockWorldState$1 a;
        a.field_177504_a = predicate;
    }
}

