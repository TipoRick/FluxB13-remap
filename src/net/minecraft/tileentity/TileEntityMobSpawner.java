/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner$1;

public class TileEntityMobSpawner
extends TileEntity
implements ITickable {
    private final MobSpawnerBaseLogic spawnerLogic;

    public TileEntityMobSpawner() {
        TileEntityMobSpawner a;
        TileEntityMobSpawner tileEntityMobSpawner = this;
        a.spawnerLogic = new TileEntityMobSpawner$1(a);
    }

    @Override
    public void readFromNBT(NBTTagCompound a) {
        TileEntityMobSpawner a2;
        TileEntityMobSpawner tileEntityMobSpawner = a2;
        super.writeToNBT(a);
        tileEntityMobSpawner.spawnerLogic.writeToNBT(a);
    }

    @Override
    public boolean receiveClientEvent(int a, int a2) {
        TileEntityMobSpawner a3;
        if (a3.spawnerLogic.setDelayToMin(a)) {
            return true;
        }
        return super.receiveClientEvent(a, a2);
    }

    public MobSpawnerBaseLogic getSpawnerBaseLogic() {
        TileEntityMobSpawner a;
        return a.spawnerLogic;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityMobSpawner a2;
        TileEntityMobSpawner tileEntityMobSpawner = a2;
        super.readFromNBT(a);
        tileEntityMobSpawner.spawnerLogic.readFromNBT(a);
    }

    @Override
    public boolean func_183000_F() {
        return true;
    }

    public void update() {
        TileEntityMobSpawner a;
        a.spawnerLogic.updateSpawner();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public Packet getDescriptionPacket() {
        TileEntityMobSpawner a;
        void a2;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a2;
        a.writeToNBT((NBTTagCompound)v0);
        v0.removeTag("SpawnPotentials");
        return new S35PacketUpdateTileEntity(a.pos, 1, (NBTTagCompound)a2);
    }
}

