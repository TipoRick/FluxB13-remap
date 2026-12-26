/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockSourceImpl;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockDropper
extends BlockDispenser {
    private final IBehaviorDispenseItem dropBehavior;

    @Override
    public IBehaviorDispenseItem getBehavior(ItemStack a) {
        BlockDropper a2;
        return a2.dropBehavior;
    }

    @Override
    public void dispense(World a, BlockPos a2) {
        block1: {
            TileEntityDispenser tileEntityDispenser;
            ItemStack a3;
            int a4;
            block4: {
                TileEntityDispenser a5;
                block3: {
                    ItemStack a6;
                    block5: {
                        IInventory a7;
                        EnumFacing a8;
                        block2: {
                            BlockDropper a9;
                            BlockSourceImpl a10 = new BlockSourceImpl(a, a2);
                            a5 = (TileEntityDispenser)a10.getBlockTileEntity();
                            if (a5 == null) break block1;
                            a4 = a5.getInventoryStackLimit();
                            if (a4 < 0) {
                                a.playAuxSFX(1001, a2, 0);
                                return;
                            }
                            a6 = a5.getStackInSlot(a4);
                            if (a6 == null) break block1;
                            a8 = (EnumFacing)((Object)a.getBlockState(a2).getValue(FACING));
                            BlockPos a11 = a2.offset(a8);
                            a7 = TileEntityHopper.getInventoryAtPosition(a, a11.getY(), a11.getX(), a11.getZ());
                            if (a7 != null) break block2;
                            a3 = a9.dropBehavior.dispense(a10, a6);
                            if (a3 == null || a3.itemDamage > 0) break block3;
                            a3 = null;
                            tileEntityDispenser = a5;
                            break block4;
                        }
                        a3 = TileEntityHopper.putStackInInventoryAllSlots(a7, a6.copy().splitStack(1), a8.rotateX());
                        if (a3 != null) break block5;
                        a3 = a6.copy();
                        if (--a3.itemDamage > 0) break block3;
                        a3 = null;
                        tileEntityDispenser = a5;
                        break block4;
                    }
                    a3 = a6.copy();
                }
                tileEntityDispenser = a5;
            }
            tileEntityDispenser.setInventorySlotContents(a4, a3);
        }
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        return new TileEntityDropper();
    }

    public BlockDropper() {
        BlockDropper a;
        BlockDropper blockDropper = a;
        blockDropper.dropBehavior = new BehaviorDefaultDispenseItem();
    }
}

