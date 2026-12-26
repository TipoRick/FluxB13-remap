/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemRedstone
extends Item {
    public ItemRedstone() {
        ItemRedstone a;
        ItemRedstone itemRedstone = a;
        itemRedstone.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockPos a9;
        BlockPos blockPos = a9 = a3.getBlockState(a4).getBlock().isReplaceable(a3, a4) ? a4 : a4.offset(a5);
        if (!a2.canPlayerEdit(a9, a5, a)) {
            return false;
        }
        World world = a3;
        if (!world.canBlockBePlaced(world.getBlockState(a9).getBlock(), a9, false, a5, null, a)) {
            return false;
        }
        if (Blocks.redstone_wire.canPlaceBlockAt(a3, a9)) {
            --a.itemDamage;
            a3.setBlockState(a9, Blocks.redstone_wire.getDefaultState());
            return true;
        }
        return false;
    }
}

