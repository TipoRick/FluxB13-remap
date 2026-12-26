/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class BlockJukebox$TileEntityJukebox
extends TileEntity {
    private ItemStack record;

    @Override
    public void readFromNBT(NBTTagCompound a) {
        BlockJukebox$TileEntityJukebox a2;
        BlockJukebox$TileEntityJukebox blockJukebox$TileEntityJukebox = a2;
        super.readFromNBT(a);
        if (blockJukebox$TileEntityJukebox.getRecord() != null) {
            a.setTag("RecordItem", a2.getRecord().writeToNBT(new NBTTagCompound()));
        }
    }

    public BlockJukebox$TileEntityJukebox() {
        BlockJukebox$TileEntityJukebox a;
    }

    public void setRecord(ItemStack a) {
        BlockJukebox$TileEntityJukebox a2;
        a2.record = a;
        a2.updateContainingBlockInfo();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        BlockJukebox$TileEntityJukebox a;
        void a2;
        void v0 = a2;
        super.writeToNBT((NBTTagCompound)v0);
        if (v0.hasKey("RecordItem", 10)) {
            a.setRecord(ItemStack.loadItemStackFromNBT(a2.getCompoundTag("RecordItem")));
            return;
        }
        if (a2.getInteger("Record") > 0) {
            a.setRecord(new ItemStack(Item.getItemById(a2.getInteger("Record")), 1, 0));
        }
    }

    public ItemStack getRecord() {
        BlockJukebox$TileEntityJukebox a;
        return a.record;
    }
}

