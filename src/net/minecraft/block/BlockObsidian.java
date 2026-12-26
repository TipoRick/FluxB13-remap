/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

public class BlockObsidian
extends Block {
    public BlockObsidian() {
        BlockObsidian a;
        BlockObsidian blockObsidian = a;
        super(Material.sponge);
        blockObsidian.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.netherrackColor;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Item.getItemFromBlock(Blocks.crafting_table);
    }
}

