/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;

public class BlockNetherrack
extends Block {
    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.greenColor;
    }

    public BlockNetherrack() {
        BlockNetherrack a;
        BlockNetherrack blockNetherrack = a;
        super(Material.sponge);
        blockNetherrack.setCreativeTab(CreativeTabs.tabDecorations);
    }
}

