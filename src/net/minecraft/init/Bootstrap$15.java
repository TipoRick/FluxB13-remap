/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import java.util.Random;
import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public final class Bootstrap$15
extends BehaviorDefaultDispenseItem {
    public Bootstrap$15() {
        Bootstrap$15 a;
    }

    @Override
    public void playDispenseSound(IBlockSource a) {
        a.getWorld().playAuxSFX(1009, a.getBlockPos(), 0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        void a3;
        IBlockSource iBlockSource = a;
        EnumFacing a4 = BlockDispenser.getFacing(iBlockSource.getBlockMetadata());
        IPosition iPosition = BlockDispenser.getDispensePosition(iBlockSource);
        double a5 = iPosition.getY() + (double)((float)a4.getHorizontalIndex() * 0.3f);
        double a6 = iPosition.getZ() + (double)((float)a4.getFrontOffsetX() * 0.3f);
        double a7 = iPosition.getX() + (double)((float)a4.getFrontOffsetZ() * 0.3f);
        World world = iBlockSource.getWorld();
        Random random = world.rand;
        double a8 = random.nextGaussian() * 0.05 + (double)a4.getHorizontalIndex();
        double a9 = random.nextGaussian() * 0.05 + (double)a4.getFrontOffsetX();
        double a10 = random.nextGaussian() * 0.05 + (double)a4.getFrontOffsetZ();
        World world2 = world;
        void v4 = a3;
        v4.spawnEntityInWorld(new EntitySmallFireball((World)v4, a5, a6, a7, a8, a9, a10));
        a2.splitStack(1);
        return a2;
    }
}

