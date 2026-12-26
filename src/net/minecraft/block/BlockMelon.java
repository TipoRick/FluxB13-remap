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
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockMelon
extends Block {
    public BlockMelon() {
        BlockMelon a;
        BlockMelon blockMelon = a;
        super(Material.rock, MapColor.tntColor);
        blockMelon.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.name_tag;
    }

    @Override
    public int quantityDropped(Random a) {
        return 3 + a.nextInt(5);
    }

    @Override
    public int quantityDroppedWithBonus(int a, Random a2) {
        BlockMelon a3;
        return Math.min(9, a3.quantityDropped(a2) + a2.nextInt(1 + a));
    }
}

