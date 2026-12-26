/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.apache.commons.lang3.ArrayUtils
 */
package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.status.INetHandlerStatusClient;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.ArrayUtils;

public class OldServerPinger$1
implements INetHandlerStatusClient {
    public final OldServerPinger field_147405_c;
    private long field_175092_e;
    private boolean field_147403_d;
    private boolean field_183009_e;
    public final NetworkManager field_147404_b;
    public final ServerData field_147406_a;

    @Override
    public void handleServerInfo(S00PacketServerInfo a) {
        ServerStatusResponse serverStatusResponse;
        CharSequence a2;
        ServerStatusResponse a3;
        OldServerPinger$1 a4;
        block15: {
            block14: {
                block13: {
                    int n;
                    ServerStatusResponse serverStatusResponse2;
                    ServerStatusResponse serverStatusResponse3;
                    if (a4.field_183009_e) {
                        a4.field_147404_b.closeChannel(new ChatComponentText("Received unrequested status"));
                        return;
                    }
                    a4.field_183009_e = true;
                    a3 = a.getResponse();
                    if (a3.getServerDescription() != null) {
                        ServerStatusResponse serverStatusResponse4 = a3;
                        serverStatusResponse3 = serverStatusResponse4;
                        a4.field_147406_a.populationInfo = serverStatusResponse4.getServerDescription().getUnformattedTextForChat();
                    } else {
                        a4.field_147406_a.populationInfo = "";
                        serverStatusResponse3 = a3;
                    }
                    OldServerPinger$1 oldServerPinger$1 = a4;
                    if (serverStatusResponse3.getProtocolVersionInfo() != null) {
                        oldServerPinger$1.field_147406_a.serverName = a3.getProtocolVersionInfo().getName();
                        ServerStatusResponse serverStatusResponse5 = a3;
                        serverStatusResponse2 = serverStatusResponse5;
                        a4.field_147406_a.version = serverStatusResponse5.getProtocolVersionInfo().getProtocol();
                    } else {
                        oldServerPinger$1.field_147406_a.serverName = "Old";
                        serverStatusResponse2 = a3;
                        a4.field_147406_a.version = 0;
                    }
                    if (serverStatusResponse2.getPlayerCountData() == null) break block13;
                    ServerStatusResponse serverStatusResponse6 = a3;
                    a4.field_147406_a.serverMOTD = (Object)((Object)EnumChatFormatting.GOLD) + "" + serverStatusResponse6.getPlayerCountData().getMaxPlayers() + "" + (Object)((Object)EnumChatFormatting.RESET) + "/" + (Object)((Object)EnumChatFormatting.GOLD) + a3.getPlayerCountData().getOnlinePlayerCount();
                    if (!ArrayUtils.isNotEmpty((Object[])serverStatusResponse6.getPlayerCountData().getPlayers())) break block14;
                    a2 = new StringBuilder();
                    GameProfile[] gameProfileArray = a3.getPlayerCountData().getPlayers();
                    int n2 = gameProfileArray.length;
                    int n3 = n = 0;
                    while (n3 < n2) {
                        GameProfile a5 = gameProfileArray[n];
                        if (((StringBuilder)a2).length() > 0) {
                            ((StringBuilder)a2).append("\n");
                        }
                        ((StringBuilder)a2).append(a5.getName());
                        n3 = ++n;
                    }
                    if (a3.getPlayerCountData().getPlayers().length < a3.getPlayerCountData().getMaxPlayers()) {
                        if (((StringBuilder)a2).length() > 0) {
                            ((StringBuilder)a2).append("\n");
                        }
                        ((StringBuilder)a2).append("... and ").append(a3.getPlayerCountData().getMaxPlayers() - a3.getPlayerCountData().getPlayers().length).append(" more ...");
                    }
                    a4.field_147406_a.playerList = ((StringBuilder)a2).toString();
                    serverStatusResponse = a3;
                    break block15;
                }
                a4.field_147406_a.serverMOTD = (Object)((Object)EnumChatFormatting.RESET) + "???";
            }
            serverStatusResponse = a3;
        }
        if (serverStatusResponse.getFavicon() != null) {
            a2 = a3.getFavicon();
            if (((String)a2).startsWith("data:image/png;base64,")) {
                a4.field_147406_a.setBase64EncodedIconData(((String)a2).substring("data:image/png;base64,".length()));
            } else {
                OldServerPinger.access$000().error("Invalid server icon (unknown format)");
            }
        } else {
            a4.field_147406_a.setBase64EncodedIconData(null);
        }
        a4.field_175092_e = Minecraft.getSystemTime();
        a4.field_147404_b.sendPacket(new C01PacketPing(a4.field_175092_e));
        a4.field_147403_d = true;
    }

    @Override
    public void onDisconnect(IChatComponent a) {
        OldServerPinger$1 a2;
        if (!a2.field_147403_d) {
            OldServerPinger.access$000().error(new StringBuilder().insert(0, "Can't ping ").append(a2.field_147406_a.gameVersion).append(": ").append(a.getFormattedText()).toString());
            a2.field_147406_a.populationInfo = (Object)((Object)EnumChatFormatting.UNDERLINE) + "Can't connect to server.";
            a2.field_147406_a.serverMOTD = "";
            OldServerPinger.access$100(a2.field_147405_c, a2.field_147406_a);
        }
    }

    /*
     * WARNING - void declaration
     */
    public OldServerPinger$1(OldServerPinger oldServerPinger, NetworkManager networkManager, ServerData serverData) {
        void a;
        OldServerPinger$1 a2;
        OldServerPinger$1 oldServerPinger$1 = a2;
        OldServerPinger$1 oldServerPinger$12 = a2;
        oldServerPinger$12.field_147405_c = a;
        oldServerPinger$12.field_147404_b = networkManager;
        a2.field_147406_a = serverData;
        a2.field_147403_d = false;
        oldServerPinger$1.field_183009_e = false;
        oldServerPinger$1.field_175092_e = 0L;
    }

    @Override
    public void handlePong(S01PacketPong a) {
        OldServerPinger$1 a2;
        OldServerPinger$1 oldServerPinger$1 = a2;
        long a3 = oldServerPinger$1.field_175092_e;
        long a4 = Minecraft.getSystemTime();
        oldServerPinger$1.field_147406_a.pingToServer = a4 - a3;
        oldServerPinger$1.field_147404_b.closeChannel(new ChatComponentText("Finished"));
    }
}

