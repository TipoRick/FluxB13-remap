/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.BlockFence;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemLead
extends Item {
    public static boolean attachToFence(EntityPlayer a, World a2, BlockPos a3) {
        World world = a2;
        EntityLeashKnot a4 = EntityLeashKnot.getKnotForPosition(world, a3);
        boolean a5 = false;
        double a6 = 7.0;
        BlockPos blockPos = a3;
        int a7 = blockPos.getY();
        int a8 = blockPos.getX();
        int a9 = blockPos.getZ();
        for (EntityLiving a10 : world.getEntitiesWithinAABB(EntityLiving.class, new AxisAlignedBB((double)a7 - a6, (double)a8 - a6, (double)a9 - a6, (double)a7 + a6, (double)a8 + a6, (double)a9 + a6))) {
            if (!a10.allowLeashing() || a10.getLeashedToEntity() != a) continue;
            if (a4 == null) {
                a4 = EntityLeashKnot.createKnot(a2, a3);
            }
            a10.setLeashedToEntity(a4, true);
            a5 = true;
        }
        return a5;
    }

    public ItemLead() {
        ItemLead a;
        ItemLead itemLead = a;
        itemLead.setCreativeTab(CreativeTabs.tabAllSearch);
    }

    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        if (a3.getBlockState(a4).getBlock() instanceof BlockFence) {
            if (a3.scheduledUpdatesAreImmediate) {
                return true;
            }
            ItemLead.attachToFence(a2, a3, a4);
            return true;
        }
        return false;
    }
}

