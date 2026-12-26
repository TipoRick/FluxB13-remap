/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntitySkull;

public final class BlockSkull$1
implements Predicate {
    public boolean apply(BlockWorldState a) {
        if (a.getBlockState() != null && a.getBlockState().getBlock() == Blocks.skull && a.getTileEntity() instanceof TileEntitySkull) {
            if (((TileEntitySkull)a.getTileEntity()).getSkullRotation() == 1) {
                return true;
            }
        }
        return false;
    }

    public BlockSkull$1() {
        BlockSkull$1 a;
    }
}

