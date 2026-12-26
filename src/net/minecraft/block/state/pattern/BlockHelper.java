/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public class BlockHelper
implements Predicate {
    private final Block block;

    public static BlockHelper forBlock(Block a) {
        return new BlockHelper(a);
    }

    public boolean apply(IBlockState a) {
        BlockHelper a2;
        if (a != null && a.getBlock() == a2.block) {
            return true;
        }
        return false;
    }

    private BlockHelper(Block block) {
        BlockHelper a;
        a.block = block;
    }
}

