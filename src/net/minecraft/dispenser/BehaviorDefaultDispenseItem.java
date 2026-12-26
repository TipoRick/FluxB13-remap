/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.world.World;

public class BehaviorDefaultDispenseItem
implements IBehaviorDispenseItem {
    /*
     * WARNING - void declaration
     */
    public static void doDispense(World world, ItemStack itemStack, int n, EnumFacing enumFacing, IPosition iPosition) {
        void a;
        void a2;
        void a3;
        World a4;
        void a5;
        void v0 = a5;
        double a6 = v0.getY();
        double a7 = v0.getZ();
        double a8 = v0.getX();
        a7 = enumFacing.getAxis() == EnumFacing$Axis.Z ? (a7 -= 0.125) : (a7 -= 0.15625);
        EntityItem a9 = new EntityItem(a4, a6, a7, a8, (ItemStack)a3);
        World world2 = a4;
        double a10 = world2.rand.nextDouble() * 0.1 + 0.2;
        EntityItem entityItem = a9;
        a9.posY = (double)a2.getHorizontalIndex() * a10;
        a9.motionZ = 0.2f;
        entityItem.prevPosX = (double)a2.getFrontOffsetZ() * a10;
        a9.posY += a4.rand.nextGaussian() * (double)0.0075f * (double)a;
        entityItem.motionZ += a4.rand.nextGaussian() * (double)0.0075f * (double)a;
        entityItem.prevPosX += a4.rand.nextGaussian() * (double)0.0075f * (double)a;
        world2.spawnEntityInWorld(a9);
    }

    @Override
    public ItemStack dispense(IBlockSource a, ItemStack a2) {
        IBlockSource iBlockSource = a;
        EnumFacing a3 = BlockDispenser.getFacing(iBlockSource.getBlockMetadata());
        IPosition a4 = BlockDispenser.getDispensePosition(iBlockSource);
        ItemStack a5 = a2.splitStack(1);
        BehaviorDefaultDispenseItem.doDispense(iBlockSource.getWorld(), a5, 6, a3, a4);
        return a2;
    }

    public void spawnDispenseParticles(IBlockSource a, EnumFacing a2) {
        BehaviorDefaultDispenseItem a3;
        a.getWorld().playAuxSFX(2000, a.getBlockPos(), a3.func_82488_a(a2));
    }

    public BehaviorDefaultDispenseItem() {
        BehaviorDefaultDispenseItem a;
    }

    public final ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        BehaviorDefaultDispenseItem a3;
        BehaviorDefaultDispenseItem behaviorDefaultDispenseItem = a3;
        ItemStack a4 = behaviorDefaultDispenseItem.dispense(a, a2);
        behaviorDefaultDispenseItem.playDispenseSound(a);
        IBlockSource iBlockSource = a;
        behaviorDefaultDispenseItem.spawnDispenseParticles(iBlockSource, BlockDispenser.getFacing(iBlockSource.getBlockMetadata()));
        return a4;
    }

    public void playDispenseSound(IBlockSource a) {
        a.getWorld().playAuxSFX(1000, a.getBlockPos(), 0);
    }

    private int func_82488_a(EnumFacing a) {
        return a.getHorizontalIndex() + 1 + (a.getFrontOffsetZ() + 1) * 3;
    }
}

