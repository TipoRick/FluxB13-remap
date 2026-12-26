/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import net.minecraft.client.multiplayer.ServerData$ServerResourceMode;
import net.minecraft.nbt.NBTTagCompound;

public class ServerData {
    public int version;
    public String serverName;
    public boolean field_78841_f;
    private String serverIP;
    private ServerData$ServerResourceMode resourceMode;
    public String populationInfo;
    public String serverMOTD;
    public long pingToServer;
    public String gameVersion;
    public String playerList;
    public String serverIcon;
    private boolean field_181042_l;

    public boolean func_181041_d() {
        ServerData a;
        return a.field_181042_l;
    }

    public static String method206(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound getNBTCompound() {
        ServerData a;
        void a2;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a2;
        v0.setString("name", a.serverIcon);
        ServerData serverData = a;
        v0.setString("ip", serverData.gameVersion);
        if (serverData.serverIP != null) {
            a2.setString("icon", a.serverIP);
        }
        if (a.resourceMode == ServerData$ServerResourceMode.DISABLED) {
            void v2 = a2;
            v2.setBoolean("acceptTextures", true);
            return v2;
        }
        if (a.resourceMode == ServerData$ServerResourceMode.PROMPT) {
            a2.setBoolean("acceptTextures", false);
        }
        return a2;
    }

    public ServerData$ServerResourceMode getResourceMode() {
        ServerData a;
        return a.resourceMode;
    }

    public void setBase64EncodedIconData(String a) {
        a.serverIP = a;
    }

    public void setResourceMode(ServerData$ServerResourceMode a) {
        a.resourceMode = a;
    }

    public String getBase64EncodedIconData() {
        ServerData a;
        return a.serverIP;
    }

    /*
     * WARNING - void declaration
     */
    public void copyFrom(ServerData serverData) {
        void a;
        ServerData a2;
        ServerData serverData2 = a2;
        void v1 = a;
        ServerData serverData3 = a2;
        serverData3.gameVersion = a.gameVersion;
        serverData3.serverIcon = a.serverIcon;
        a2.setResourceMode(v1.getResourceMode());
        serverData2.serverIP = v1.serverIP;
        serverData2.field_181042_l = serverData.field_181042_l;
    }

    /*
     * WARNING - void declaration
     */
    public ServerData(String string, String string2, boolean bl) {
        void a;
        void a2;
        ServerData a3;
        ServerData serverData = a3;
        ServerData serverData2 = a3;
        a3.version = 47;
        serverData2.serverName = "1.8.8";
        serverData2.resourceMode = ServerData$ServerResourceMode.ENABLED;
        serverData2.serverIcon = a2;
        serverData.gameVersion = a;
        serverData.field_181042_l = bl;
    }

    public static ServerData getServerDataFromNBTCompound(NBTTagCompound a) {
        ServerData a2 = new ServerData(a.getString("name"), a.getString("ip"), false);
        if (a.hasKey("icon", 8)) {
            a2.setBase64EncodedIconData(a.getString("icon"));
        }
        if (a.hasKey("acceptTextures", 1)) {
            if (a.getBoolean("acceptTextures")) {
                ServerData serverData = a2;
                serverData.setResourceMode(ServerData$ServerResourceMode.DISABLED);
                return serverData;
            }
            ServerData serverData = a2;
            serverData.setResourceMode(ServerData$ServerResourceMode.PROMPT);
            return serverData;
        }
        ServerData serverData = a2;
        serverData.setResourceMode(ServerData$ServerResourceMode.ENABLED);
        return serverData;
    }
}

