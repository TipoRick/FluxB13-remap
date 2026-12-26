/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class TileEntityFlowerPot
extends TileEntity {
    private int flowerPotData;
    private Item flowerPotItem;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        TileEntityFlowerPot tileEntityFlowerPot;
        TileEntityFlowerPot a;
        void a2;
        void v0 = a2;
        super.writeToNBT((NBTTagCompound)v0);
        if (v0.hasKey("Item", 8)) {
            tileEntityFlowerPot = a;
            a.flowerPotItem = Item.setUnlocalizedName(a2.getString("Item"));
        } else {
            tileEntityFlowerPot = a;
            a.flowerPotItem = Item.getItemById(a2.getInteger("Item"));
        }
        tileEntityFlowerPot.flowerPotData = a2.getInteger("Data");
    }

    @Override
    public void readFromNBT(NBTTagCompound a) {
        TileEntityFlowerPot a2;
        super.readFromNBT(a);
        ResourceLocation a3 = (ResourceLocation)Item.itemRegistry.getNameForObject(a2.flowerPotItem);
        a.setString("Item", a3 == null ? "" : a3.getResourcePath());
        a.setInteger("Data", a2.flowerPotData);
    }

    public int getFlowerPotData() {
        TileEntityFlowerPot a;
        return a.flowerPotData;
    }

    /*
     * WARNING - void declaration
     */
    public TileEntityFlowerPot(Item item, int n) {
        void a;
        TileEntityFlowerPot a2;
        TileEntityFlowerPot tileEntityFlowerPot = a2;
        tileEntityFlowerPot.flowerPotItem = a;
        tileEntityFlowerPot.flowerPotData = n;
    }

    @Override
    public Packet getDescriptionPacket() {
        TileEntityFlowerPot a;
        NBTTagCompound a2;
        NBTTagCompound nBTTagCompound = a2 = new NBTTagCompound();
        a.readFromNBT(nBTTagCompound);
        nBTTagCompound.removeTag("Item");
        nBTTagCompound.setInteger("Item", Item.getIdFromItem(a.flowerPotItem));
        return new S35PacketUpdateTileEntity(a.pos, 5, a2);
    }

    /*
     * WARNING - void declaration
     */
    public void setFlowerPotData(Item item, int n) {
        void a;
        TileEntityFlowerPot a2;
        TileEntityFlowerPot tileEntityFlowerPot = a2;
        super.validate();
        tileEntityFlowerPot.flowerPotItem = a;
        tileEntityFlowerPot.flowerPotData = n;
    }

    public Item getFlowerPotItem() {
        TileEntityFlowerPot a;
        return a.flowerPotItem;
    }

    public TileEntityFlowerPot() {
        TileEntityFlowerPot a;
    }
}

