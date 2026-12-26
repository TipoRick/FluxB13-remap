/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public abstract class BehaviorProjectileDispense
extends BehaviorDefaultDispenseItem {
    public abstract IProjectile getProjectileEntity(World var1, IPosition var2);

    public float func_82498_a() {
        return 1.1f;
    }

    public float func_82500_b() {
        return 6.0f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        void a3;
        BehaviorProjectileDispense a4;
        IBlockSource iBlockSource = a;
        World a5 = iBlockSource.getWorld();
        IPosition a6 = BlockDispenser.getDispensePosition(iBlockSource);
        EnumFacing a7 = BlockDispenser.getFacing(iBlockSource.getBlockMetadata());
        IProjectile iProjectile = a4.getProjectileEntity(a5, a6);
        void v1 = a3;
        v1.setThrowableHeading(a7.getHorizontalIndex(), (float)a7.getFrontOffsetX() + 0.1f, a7.getFrontOffsetZ(), a4.func_82498_a(), a4.func_82500_b());
        a5.spawnEntityInWorld((Entity)v1);
        a2.splitStack(1);
        return a2;
    }

    @Override
    public void playDispenseSound(IBlockSource a) {
        a.getWorld().playAuxSFX(1002, a.getBlockPos(), 0);
    }

    public BehaviorProjectileDispense() {
        BehaviorProjectileDispense a;
    }
}

