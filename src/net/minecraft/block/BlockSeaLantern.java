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

public class BlockSeaLantern
extends Block {
    /*
     * WARNING - void declaration
     */
    @Override
    public int quantityDropped(Random random) {
        void a;
        return 2 + a.nextInt(2);
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.limeColor;
    }

    @Override
    public int quantityDroppedWithBonus(int a, Random a2) {
        BlockSeaLantern a3;
        return MathHelper.clamp_int(a3.quantityDropped(a2) + a2.nextInt(a + 1), 1, 5);
    }

    @Override
    public boolean canSilkHarvest() {
        return true;
    }

    public BlockSeaLantern(Material a) {
        BlockSeaLantern a2;
        BlockSeaLantern blockSeaLantern = a2;
        super(a);
        blockSeaLantern.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.cooked_rabbit;
    }
}

