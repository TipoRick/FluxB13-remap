/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.command.CommandResultStats;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock$1;

public class TileEntityCommandBlock
extends TileEntity {
    private final CommandBlockLogic commandBlockLogic;

    public CommandResultStats getCommandResultStats() {
        TileEntityCommandBlock a;
        return a.commandBlockLogic.getCommandResultStats();
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityCommandBlock a2;
        TileEntityCommandBlock tileEntityCommandBlock = a2;
        super.readFromNBT(a);
        tileEntityCommandBlock.commandBlockLogic.readDataFromNBT(a);
    }

    @Override
    public boolean func_183000_F() {
        return true;
    }

    public TileEntityCommandBlock() {
        TileEntityCommandBlock a;
        TileEntityCommandBlock tileEntityCommandBlock = this;
        a.commandBlockLogic = new TileEntityCommandBlock$1(a);
    }

    @Override
    public void readFromNBT(NBTTagCompound a) {
        TileEntityCommandBlock a2;
        TileEntityCommandBlock tileEntityCommandBlock = a2;
        super.writeToNBT(a);
        tileEntityCommandBlock.commandBlockLogic.writeDataToNBT(a);
    }

    public CommandBlockLogic getCommandBlockLogic() {
        TileEntityCommandBlock a;
        return a.commandBlockLogic;
    }

    @Override
    public Packet getDescriptionPacket() {
        TileEntityCommandBlock a;
        NBTTagCompound a2 = new NBTTagCompound();
        a.writeToNBT(a2);
        return new S35PacketUpdateTileEntity(a.pos, 2, a2);
    }
}

