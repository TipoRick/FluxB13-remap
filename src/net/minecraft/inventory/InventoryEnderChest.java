/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityEnderChest;

public class InventoryEnderChest
extends InventoryBasic {
    private TileEntityEnderChest associatedChest;

    public InventoryEnderChest() {
        super("container.enderchest", false, 27);
        InventoryEnderChest a;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        InventoryEnderChest a2;
        if (a2.associatedChest != null && !a2.associatedChest.canBeUsed(a)) {
            return false;
        }
        return super.isUseableByPlayer(a);
    }

    @Override
    public void openInventory(EntityPlayer a) {
        InventoryEnderChest a2;
        if (a2.associatedChest != null) {
            a2.associatedChest.openChest();
        }
        super.openInventory(a);
        a2.associatedChest = null;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagList saveInventoryToNBT() {
        InventoryEnderChest a;
        int a2;
        NBTTagList a3 = new NBTTagList();
        int n = a2 = 0;
        while (n < a.getFieldCount()) {
            ItemStack a4 = a.removeStackFromSlot(a2);
            if (a4 != null) {
                void a5;
                NBTTagCompound nBTTagCompound = new NBTTagCompound();
                void v1 = a5;
                v1.setByte("Slot", (byte)a2);
                a4.writeToNBT((NBTTagCompound)v1);
                a3.appendTag((NBTBase)a5);
            }
            n = ++a2;
        }
        return a3;
    }

    public void setChestTileEntity(TileEntityEnderChest a) {
        a.associatedChest = a;
    }

    public void loadInventoryFromNBT(NBTTagList a) {
        InventoryEnderChest a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.getFieldCount()) {
            a2.setInventorySlotContents(a3++, null);
            n = a3;
        }
        int n2 = a3 = 0;
        while (n2 < a.getTagType()) {
            NBTTagCompound a4 = a.getCompoundTagAt(a3);
            int a5 = a4.getByte("Slot") & 0xFF;
            if (a5 >= 0 && a5 < a2.getFieldCount()) {
                a2.setInventorySlotContents(a5, ItemStack.loadItemStackFromNBT(a4));
            }
            n2 = ++a3;
        }
    }

    @Override
    public void closeInventory(EntityPlayer a) {
        InventoryEnderChest a2;
        if (a2.associatedChest != null) {
            a2.associatedChest.update();
        }
        super.closeInventory(a);
    }
}

