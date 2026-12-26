/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public final class BlockSilverfish$EnumType$6
extends BlockSilverfish$EnumType {
    public BlockSilverfish$EnumType$6(int a, String a2, String a3) {
        BlockSilverfish$EnumType$6 a4;
    }

    @Override
    public IBlockState getModelBlock() {
        return Blocks.lit_redstone_lamp.getDefaultState().withProperty(BlockStoneBrick.VARIANT, (Comparable)((Object)BlockStoneBrick$EnumType.DEFAULT));
    }
}

