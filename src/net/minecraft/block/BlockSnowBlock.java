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
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

public class BlockSnowBlock
extends Block {
    public BlockSnowBlock() {
        BlockSnowBlock a;
        BlockSnowBlock blockSnowBlock = a;
        super(Material.plants);
        blockSnowBlock.setTickRandomly(true);
        a.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.stone_hoe;
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (a.getLightFor(EnumSkyBlock.BLOCK, a2) > 11) {
            BlockSnowBlock a5;
            World world = a;
            BlockPos blockPos = a2;
            a5.dropBlockAsItem(world, blockPos, a.getBlockState(blockPos), 0);
            world.canLightningStrike(a2);
        }
    }

    @Override
    public int quantityDropped(Random a) {
        return 4;
    }
}

