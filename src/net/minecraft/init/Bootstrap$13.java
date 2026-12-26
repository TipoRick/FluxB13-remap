/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public final class Bootstrap$13
extends BehaviorDefaultDispenseItem {
    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        IBlockSource iBlockSource = a;
        EnumFacing a3 = BlockDispenser.getFacing(iBlockSource.getBlockMetadata());
        double a4 = iBlockSource.getZ() + (double)a3.getHorizontalIndex();
        double a5 = (float)iBlockSource.getBlockPos().getX() + 0.2f;
        double a6 = iBlockSource.getY() + (double)a3.getFrontOffsetZ();
        Entity a7 = ItemMonsterPlacer.spawnCreature(iBlockSource.getWorld(), a2.getMetadata(), a4, a5, a6);
        if (a7 instanceof EntityLivingBase && a2.hasEffect()) {
            ((EntityLiving)a7).setCustomNameTag(a2.getDisplayName());
        }
        ItemStack itemStack = a2;
        itemStack.splitStack(1);
        return itemStack;
    }

    public Bootstrap$13() {
        Bootstrap$13 a;
    }
}

