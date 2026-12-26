/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IWorldNameable;

public interface IInventory
extends IWorldNameable {
    public boolean isItemValidForSlot(int var1, ItemStack var2);

    public void openInventory(EntityPlayer var1);

    public ItemStack getStackInSlot(int var1);

    public void markDirty();

    public ItemStack removeStackFromSlot(int var1);

    public void setInventorySlotContents(int var1, ItemStack var2);

    public void clear();

    public int getSizeInventory();

    public void setField(int var1, int var2);

    public ItemStack decrStackSize(int var1, int var2);

    public int getInventoryStackLimit();

    public void closeInventory(EntityPlayer var1);

    public boolean isUseableByPlayer(EntityPlayer var1);

    public int getFieldCount();

    public int getField(int var1);
}

