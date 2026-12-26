/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.multiplayer;

import com.google.common.collect.Lists;
import java.io.File;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ServerList {
    private static final Logger logger = LogManager.getLogger();
    private final List servers = Lists.newArrayList();
    private final Minecraft mc;

    public void loadServerList() {
        NBTTagCompound a;
        ServerList a2;
        block4: {
            a2.servers.clear();
            a = CompressedStreamTools.read(new File(a2.mc.fileResourcepacks, "servers.dat"));
            if (a != null) break block4;
            return;
        }
        try {
            NBTTagList a3 = a.getTagList("servers", 10);
            int a4 = 0;
            while (a4 < a3.getTagType()) {
                a2.servers.add(ServerData.getServerDataFromNBTCompound(a3.getCompoundTagAt(a4++)));
            }
        }
        catch (Exception a5) {
            logger.error("Couldn't load server list", (Throwable)a5);
        }
    }

    public void func_147413_a(int a, ServerData a2) {
        ServerList a3;
        a3.servers.set(a, a2);
    }

    public int countServers() {
        ServerList a;
        return a.servers.size();
    }

    /*
     * WARNING - void declaration
     */
    public void saveServerList() {
        void a;
        ServerList a2;
        Object object;
        try {
            NBTTagList a3 = new NBTTagList();
            Object object2 = object = a2.servers.iterator();
            while (object2.hasNext()) {
                ServerData a4 = (ServerData)object.next();
                object2 = object;
                a3.appendTag(a4.getNBTCompound());
            }
        }
        catch (Exception a5) {
            logger.error("Couldn't save server list", (Throwable)a5);
            return;
        }
        object = new NBTTagCompound();
        ((NBTTagCompound)object).setTag("servers", a3);
        CompressedStreamTools.write((NBTTagCompound)a, new File(a2.mc.fileResourcepacks, "servers.dat"));
    }

    public void addServerData(ServerData a) {
        ServerList a2;
        a2.servers.add(a);
    }

    public ServerData getServerData(int a) {
        ServerList a2;
        return (ServerData)a2.servers.get(a);
    }

    public void removeServerData(int a) {
        ServerList a2;
        a2.servers.remove(a);
    }

    public void swapServers(int a, int a2) {
        ServerList a3;
        ServerList serverList = a3;
        ServerData a4 = serverList.getServerData(a);
        serverList.servers.set(a, a3.getServerData(a2));
        a3.servers.set(a2, a4);
        a3.saveServerList();
    }

    public ServerList(Minecraft minecraft) {
        ServerList a;
        a.mc = minecraft;
        a.loadServerList();
    }

    public static void func_147414_b(ServerData a) {
        ServerList serverList;
        block2: {
            int a2;
            ServerList a3 = new ServerList(Minecraft.getMinecraft());
            a3.loadServerList();
            int n = a2 = 0;
            while (n < a3.countServers()) {
                ServerData a4 = a3.getServerData(a2);
                if (a4.serverIcon.equals(a.serverIcon) && a4.gameVersion.equals(a.gameVersion)) {
                    ServerList serverList2 = a3;
                    serverList = serverList2;
                    serverList2.func_147413_a(a2, a);
                    break block2;
                }
                n = ++a2;
            }
            serverList = a3;
        }
        serverList.saveServerList();
    }
}

