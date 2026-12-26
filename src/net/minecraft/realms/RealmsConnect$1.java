/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import java.net.InetAddress;
import java.net.UnknownHostException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.realms.DisconnectedRealmsScreen;
import net.minecraft.realms.Realms;
import net.minecraft.realms.RealmsConnect;
import net.minecraft.util.ChatComponentTranslation;

public class RealmsConnect$1
extends Thread {
    public final int b;
    public final RealmsConnect c;
    public final String a;

    /*
     * WARNING - void declaration
     */
    public RealmsConnect$1(RealmsConnect realmsConnect, String string, String string2, int n) {
        void a;
        RealmsConnect$1 a2;
        RealmsConnect$1 realmsConnect$1 = a2;
        realmsConnect$1.c = a;
        realmsConnect$1.a = string2;
        a2.b = n;
        super(string);
    }

    @Override
    public void run() {
        RealmsConnect$1 a;
        InetAddress a2;
        block11: {
            block10: {
                a2 = null;
                RealmsConnect$1 realmsConnect$1 = a;
                a2 = InetAddress.getByName(realmsConnect$1.a);
                if (!RealmsConnect.access$000(realmsConnect$1.c)) break block10;
                return;
            }
            RealmsConnect$1 realmsConnect$1 = a;
            RealmsConnect.access$102(realmsConnect$1.c, NetworkManager.func_181124_a(a2, a.b, Minecraft.getMinecraft().gameSettings.func_181148_f()));
            if (!RealmsConnect.access$000(realmsConnect$1.c)) break block11;
            return;
        }
        try {
            RealmsConnect$1 realmsConnect$1 = a;
            RealmsConnect.access$100(realmsConnect$1.c).setNetHandler(new NetHandlerLoginClient(RealmsConnect.access$100(a.c), Minecraft.getMinecraft(), RealmsConnect.access$200(a.c).getProxy()));
            if (RealmsConnect.access$000(realmsConnect$1.c)) {
                return;
            }
            RealmsConnect$1 realmsConnect$12 = a;
            RealmsConnect$1 realmsConnect$13 = a;
            RealmsConnect.access$100(realmsConnect$12.c).sendPacket(new C00Handshake(47, realmsConnect$13.a, realmsConnect$13.b, EnumConnectionState.LOGIN));
            if (RealmsConnect.access$000(realmsConnect$12.c)) {
                return;
            }
            RealmsConnect.access$100(a.c).sendPacket(new C00PacketLoginStart(Minecraft.getMinecraft().getSession().getProfile()));
            return;
        }
        catch (UnknownHostException a3) {
            Realms.<init>();
            if (RealmsConnect.access$000(a.c)) {
                return;
            }
            RealmsConnect.access$300().error("Couldn't connect to world", (Throwable)a3);
            Minecraft.getMinecraft().getResourcePackRepository().<clinit>();
            Object[] objectArray = new Object[1];
            objectArray[0] = new StringBuilder().insert(0, "Unknown host '").append(a.a).append("'").toString();
            Realms.setScreen(new DisconnectedRealmsScreen(RealmsConnect.access$200(a.c), "connect.failed", new ChatComponentTranslation("disconnect.genericReason", objectArray)));
            return;
        }
        catch (Exception a4) {
            Realms.<init>();
            if (RealmsConnect.access$000(a.c)) {
                return;
            }
            RealmsConnect.access$300().error("Couldn't connect to world", (Throwable)a4);
            String a5 = a4.toString();
            if (a2 != null) {
                String a6 = new StringBuilder().insert(0, a2.toString()).append(":").append(a.b).toString();
                a5 = a5.replaceAll(a6, "");
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            Realms.setScreen(new DisconnectedRealmsScreen(RealmsConnect.access$200(a.c), "connect.failed", new ChatComponentTranslation("disconnect.genericReason", objectArray)));
            return;
        }
    }
}

