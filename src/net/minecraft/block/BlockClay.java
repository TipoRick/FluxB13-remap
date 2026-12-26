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

public class BlockClay
extends Block {
    @Override
    public int quantityDropped(Random a) {
        return 4;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.quartz;
    }

    public BlockClay() {
        BlockClay a;
        BlockClay blockClay = a;
        super(Material.air);
        blockClay.setCreativeTab(CreativeTabs.tabDecorations);
    }
}

