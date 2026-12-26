/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public final class BlockSilverfish$EnumType$1
extends BlockSilverfish$EnumType {
    @Override
    public IBlockState getModelBlock() {
        return Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)((Object)BlockStone$EnumType.STONE));
    }

    public BlockSilverfish$EnumType$1(int a, String a2) {
        BlockSilverfish$EnumType$1 a3;
    }
}

