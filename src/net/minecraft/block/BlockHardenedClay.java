/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;

public class BlockHardenedClay
extends Block {
    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.goldColor;
    }

    public BlockHardenedClay() {
        BlockHardenedClay a;
        BlockHardenedClay blockHardenedClay = a;
        super(Material.sponge);
        blockHardenedClay.setCreativeTab(CreativeTabs.tabDecorations);
    }
}

