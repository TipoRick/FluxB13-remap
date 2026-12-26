/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public final class Bootstrap$14
extends BehaviorDefaultDispenseItem {
    public Bootstrap$14() {
        Bootstrap$14 a;
    }

    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        IBlockSource iBlockSource = a;
        EnumFacing a3 = BlockDispenser.getFacing(iBlockSource.getBlockMetadata());
        double a4 = iBlockSource.getZ() + (double)a3.getHorizontalIndex();
        double a5 = (float)iBlockSource.getBlockPos().getX() + 0.2f;
        double a6 = iBlockSource.getY() + (double)a3.getFrontOffsetZ();
        EntityFireworkRocket a7 = new EntityFireworkRocket(a.getWorld(), a4, a5, a6, a2);
        iBlockSource.getWorld().spawnEntityInWorld(a7);
        a2.splitStack(1);
        return a2;
    }

    @Override
    public void playDispenseSound(IBlockSource a) {
        a.getWorld().playAuxSFX(1002, a.getBlockPos(), 0);
    }
}

