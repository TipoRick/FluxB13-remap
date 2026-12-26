/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.apache.commons.lang3.ArrayUtils
 */
package net.minecraft.realms;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.status.INetHandlerStatusClient;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.realms.Realms;
import net.minecraft.realms.RealmsServerPing;
import net.minecraft.realms.RealmsServerStatusPinger;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.ArrayUtils;

public class RealmsServerStatusPinger$1
implements INetHandlerStatusClient {
    public final NetworkManager b;
    public final RealmsServerStatusPinger d;
    public final String c;
    public final RealmsServerPing a;
    private boolean e;

    public void a(S00PacketServerInfo a) {
        RealmsServerStatusPinger$1 realmsServerStatusPinger$1;
        block6: {
            RealmsServerStatusPinger$1 a2;
            block5: {
                block4: {
                    int n;
                    ServerStatusResponse a3 = a.getResponse();
                    if (a3.getPlayerCountData() == null) break block4;
                    ServerStatusResponse serverStatusResponse = a3;
                    a2.a.playerList = String.valueOf(serverStatusResponse.getPlayerCountData().getMaxPlayers());
                    if (!ArrayUtils.isNotEmpty((Object[])serverStatusResponse.getPlayerCountData().getPlayers())) break block5;
                    StringBuilder a4 = new StringBuilder();
                    GameProfile[] gameProfileArray = a3.getPlayerCountData().getPlayers();
                    int n2 = gameProfileArray.length;
                    int n3 = n = 0;
                    while (n3 < n2) {
                        GameProfile a5 = gameProfileArray[n];
                        if (a4.length() > 0) {
                            a4.append("\n");
                        }
                        a4.append(a5.getName());
                        n3 = ++n;
                    }
                    if (a3.getPlayerCountData().getPlayers().length < a3.getPlayerCountData().getMaxPlayers()) {
                        if (a4.length() > 0) {
                            a4.append("\n");
                        }
                        a4.append("... and ").append(a3.getPlayerCountData().getMaxPlayers() - a3.getPlayerCountData().getPlayers().length).append(" more ...");
                    }
                    realmsServerStatusPinger$1 = a2;
                    a2.a.nrOfPlayers = a4.toString();
                    break block6;
                }
                a2.a.nrOfPlayers = "";
            }
            realmsServerStatusPinger$1 = a2;
        }
        realmsServerStatusPinger$1.b.sendPacket(new C01PacketPing(Realms.currentTimeMillis()));
        a2.e = true;
    }

    public void a(S01PacketPong a) {
        RealmsServerStatusPinger$1 a2;
        a2.b.closeChannel(new ChatComponentText("Finished"));
    }

    /*
     * WARNING - void declaration
     */
    public RealmsServerStatusPinger$1(RealmsServerStatusPinger realmsServerStatusPinger, RealmsServerPing realmsServerPing, NetworkManager networkManager, String string) {
        void a;
        RealmsServerStatusPinger$1 a2;
        RealmsServerStatusPinger$1 realmsServerStatusPinger$1 = a2;
        a2.d = a;
        realmsServerStatusPinger$1.a = realmsServerPing;
        realmsServerStatusPinger$1.b = networkManager;
        a2.c = string;
        a2.e = false;
    }

    public void a(IChatComponent a) {
        RealmsServerStatusPinger$1 a2;
        if (!a2.e) {
            RealmsServerStatusPinger.access$000().error(new StringBuilder().insert(0, "Can't ping ").append(a2.c).append(": ").append(a.getFormattedText()).toString());
        }
    }
}

