/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.server.integrated;

import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.management.ServerConfigurationManager;

public class IntegratedPlayerList
extends ServerConfigurationManager {
    private NBTTagCompound hostPlayerData;

    /*
     * WARNING - void declaration
     */
    public IntegratedPlayerList(IntegratedServer integratedServer) {
        void a;
        IntegratedPlayerList a2;
        IntegratedPlayerList integratedPlayerList = a2;
        super((MinecraftServer)a);
        integratedPlayerList.setViewDistance(10);
    }

    @Override
    public void writePlayerData(EntityPlayerMP a) {
        IntegratedPlayerList a2;
        if (a.getName().equals(a2.getServerInstance().j())) {
            a2.hostPlayerData = new NBTTagCompound();
            a.writeToNBT(a2.hostPlayerData);
        }
        super.syncPlayerInventory(a);
    }

    @Override
    public String allowUserToConnect(SocketAddress a, GameProfile a2) {
        IntegratedPlayerList a3;
        if (a2.getName().equalsIgnoreCase(a3.getServerInstance().j()) && a3.getPlayerByUsername(a2.getName()) != null) {
            return "That name is already taken.";
        }
        return super.allowUserToConnect(a, a2);
    }

    @Override
    public NBTTagCompound getHostPlayerData() {
        IntegratedPlayerList a;
        return a.hostPlayerData;
    }

    @Override
    public IntegratedServer getServerInstance() {
        IntegratedPlayerList a;
        return (IntegratedServer)super.getServerInstance();
    }
}

