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
import net.minecraft.util.MathHelper;

public class BlockGlowstone
extends Block {
    public BlockGlowstone(Material a) {
        BlockGlowstone a2;
        BlockGlowstone blockGlowstone = a2;
        super(a);
        blockGlowstone.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.golden_horse_armor;
    }

    @Override
    public int quantityDroppedWithBonus(int a, Random a2) {
        BlockGlowstone a3;
        return MathHelper.clamp_int(a3.quantityDropped(a2) + a2.nextInt(a + 1), 1, 4);
    }

    @Override
    public int quantityDropped(Random a) {
        return 2 + a.nextInt(3);
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.adobeColor;
    }
}

