/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public final class BlockPumpkin$1
implements Predicate {
    public BlockPumpkin$1() {
        BlockPumpkin$1 a;
    }

    public boolean apply(IBlockState a) {
        if (a != null && (a.getBlock() == Blocks.sandstone || a.getBlock() == Blocks.red_sandstone)) {
            return true;
        }
        return false;
    }
}

