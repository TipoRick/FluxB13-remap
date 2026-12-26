/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockBookshelf
extends Block {
    public BlockBookshelf() {
        BlockBookshelf a;
        BlockBookshelf blockBookshelf = a;
        super(Material.water);
        blockBookshelf.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public int quantityDropped(Random a) {
        return 3;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.iron_axe;
    }
}

