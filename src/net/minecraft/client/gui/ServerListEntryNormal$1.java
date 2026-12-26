/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.net.UnknownHostException;
import net.minecraft.client.gui.ServerListEntryNormal;
import net.minecraft.util.EnumChatFormatting;

public class ServerListEntryNormal$1
implements Runnable {
    public final ServerListEntryNormal field_148521_a;

    public ServerListEntryNormal$1(ServerListEntryNormal a) {
        ServerListEntryNormal$1 a2;
        a2.field_148521_a = a;
    }

    @Override
    public void run() {
        ServerListEntryNormal$1 a;
        try {
            ServerListEntryNormal.access$100(a.field_148521_a).getOldServerPinger().tryCompatibilityPing(ServerListEntryNormal.access$000(a.field_148521_a));
            return;
        }
        catch (UnknownHostException a2) {
            ServerListEntryNormal$1 serverListEntryNormal$1 = a;
            ServerListEntryNormal.access$000((ServerListEntryNormal)serverListEntryNormal$1.field_148521_a).pingToServer = -1L;
            ServerListEntryNormal.access$000((ServerListEntryNormal)serverListEntryNormal$1.field_148521_a).populationInfo = (Object)((Object)EnumChatFormatting.UNDERLINE) + "Can't resolve hostname";
            return;
        }
        catch (Exception a3) {
            ServerListEntryNormal$1 serverListEntryNormal$1 = a;
            ServerListEntryNormal.access$000((ServerListEntryNormal)serverListEntryNormal$1.field_148521_a).pingToServer = -1L;
            ServerListEntryNormal.access$000((ServerListEntryNormal)serverListEntryNormal$1.field_148521_a).populationInfo = (Object)((Object)EnumChatFormatting.UNDERLINE) + "Can't connect to server.";
            return;
        }
    }
}

