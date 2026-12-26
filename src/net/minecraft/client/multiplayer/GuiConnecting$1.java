/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.net.InetAddress;
import java.net.UnknownHostException;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.util.ChatComponentTranslation;

public class GuiConnecting$1
extends Thread {
    public final int field_148229_b;
    public final String field_148231_a;
    public final GuiConnecting field_148230_c;

    @Override
    public void run() {
        GuiConnecting$1 a;
        InetAddress a2;
        block7: {
            a2 = null;
            if (!GuiConnecting.access$000(a.field_148230_c)) break block7;
            return;
        }
        try {
            GuiConnecting$1 guiConnecting$1 = a;
            a2 = InetAddress.getByName(guiConnecting$1.field_148231_a);
            GuiConnecting$1 guiConnecting$12 = a;
            GuiConnecting.access$102(guiConnecting$1.field_148230_c, NetworkManager.func_181124_a(a2, guiConnecting$12.field_148229_b, GuiConnecting.method193((GuiConnecting)guiConnecting$12.field_148230_c).gameSettings.func_181148_f()));
            GuiConnecting$1 guiConnecting$13 = a;
            GuiConnecting.access$100(guiConnecting$13.field_148230_c).setNetHandler(new NetHandlerLoginClient(GuiConnecting.access$100(a.field_148230_c), GuiConnecting.method195(a.field_148230_c), GuiConnecting.access$200(a.field_148230_c)));
            GuiConnecting$1 guiConnecting$14 = a;
            GuiConnecting.access$100(guiConnecting$13.field_148230_c).sendPacket(new C00Handshake(47, guiConnecting$14.field_148231_a, guiConnecting$14.field_148229_b, EnumConnectionState.LOGIN));
            GuiConnecting.access$100(guiConnecting$1.field_148230_c).sendPacket(new C00PacketLoginStart(GuiConnecting.method194(a.field_148230_c).getSession().getProfile()));
            return;
        }
        catch (UnknownHostException a3) {
            if (GuiConnecting.access$000(a.field_148230_c)) {
                return;
            }
            GuiConnecting.access$300().error("Couldn't connect to server", (Throwable)a3);
            Object[] objectArray = new Object[1];
            objectArray[0] = "Unknown host";
            GuiConnecting.method192(a.field_148230_c).displayGuiScreen(new GuiDisconnected(GuiConnecting.access$200(a.field_148230_c), "connect.failed", new ChatComponentTranslation("disconnect.genericReason", objectArray)));
            return;
        }
        catch (Exception a4) {
            if (GuiConnecting.access$000(a.field_148230_c)) {
                return;
            }
            GuiConnecting.access$300().error("Couldn't connect to server", (Throwable)a4);
            String a5 = a4.toString();
            if (a2 != null) {
                String a6 = new StringBuilder().insert(0, a2.toString()).append(":").append(a.field_148229_b).toString();
                a5 = a5.replaceAll(a6, "");
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            GuiConnecting.method191(a.field_148230_c).displayGuiScreen(new GuiDisconnected(GuiConnecting.access$200(a.field_148230_c), "connect.failed", new ChatComponentTranslation("disconnect.genericReason", objectArray)));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public GuiConnecting$1(GuiConnecting guiConnecting, String string, String string2, int n) {
        void a;
        GuiConnecting$1 a2;
        GuiConnecting$1 guiConnecting$1 = a2;
        guiConnecting$1.field_148230_c = a;
        guiConnecting$1.field_148231_a = string2;
        a2.field_148229_b = n;
        super(string);
    }
}

