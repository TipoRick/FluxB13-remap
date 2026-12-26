/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 */
package net.minecraft.server.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import java.math.BigInteger;
import java.util.UUID;
import net.minecraft.server.network.NetHandlerLoginServer;
import net.minecraft.server.network.NetHandlerLoginServer$LoginState;
import net.minecraft.util.CryptManager;

public class NetHandlerLoginServer$2
extends Thread {
    public final NetHandlerLoginServer field_180221_a;

    @Override
    public void run() {
        NetHandlerLoginServer$2 a;
        block6: {
            GameProfile a2;
            block5: {
                a2 = NetHandlerLoginServer.access$100(a.field_180221_a);
                try {
                    String a3 = new BigInteger(CryptManager.getServerIdHash(NetHandlerLoginServer.access$200(a.field_180221_a), NetHandlerLoginServer.access$000(a.field_180221_a).Q().getPublic(), NetHandlerLoginServer.access$300(a.field_180221_a))).toString(16);
                    NetHandlerLoginServer$2 netHandlerLoginServer$2 = a;
                    NetHandlerLoginServer.access$102(netHandlerLoginServer$2.field_180221_a, NetHandlerLoginServer.access$000(netHandlerLoginServer$2.field_180221_a).aD().hasJoinedServer(new GameProfile((UUID)null, a2.getName()), a3));
                    if (NetHandlerLoginServer.access$100(a.field_180221_a) == null) break block5;
                    NetHandlerLoginServer.access$400().info(new StringBuilder().insert(0, "UUID of player ").append(NetHandlerLoginServer.access$100(a.field_180221_a).getName()).append(" is ").append(NetHandlerLoginServer.access$100(a.field_180221_a).getId()).toString());
                    NetHandlerLoginServer.access$502(a.field_180221_a, NetHandlerLoginServer$LoginState.KEY);
                    return;
                }
                catch (AuthenticationUnavailableException a4) {
                    if (NetHandlerLoginServer.access$000(a.field_180221_a).W()) {
                        NetHandlerLoginServer.access$400().warn("Authentication servers are down but will let them in anyway!");
                        NetHandlerLoginServer$2 netHandlerLoginServer$2 = a;
                        NetHandlerLoginServer.access$102(netHandlerLoginServer$2.field_180221_a, netHandlerLoginServer$2.field_180221_a.getOfflineProfile(a2));
                        NetHandlerLoginServer.access$502(a.field_180221_a, NetHandlerLoginServer$LoginState.KEY);
                        return;
                    }
                    a.field_180221_a.closeConnection("Authentication servers are down. Please try again later, sorry!");
                    NetHandlerLoginServer.access$400().error("Couldn't verify username because servers are unavailable");
                    return;
                }
            }
            if (!NetHandlerLoginServer.access$000(a.field_180221_a).W()) break block6;
            NetHandlerLoginServer.access$400().warn("Failed to verify username but will let them in anyway!");
            NetHandlerLoginServer$2 netHandlerLoginServer$2 = a;
            NetHandlerLoginServer.access$102(netHandlerLoginServer$2.field_180221_a, netHandlerLoginServer$2.field_180221_a.getOfflineProfile(a2));
            NetHandlerLoginServer.access$502(a.field_180221_a, NetHandlerLoginServer$LoginState.KEY);
            return;
        }
        a.field_180221_a.closeConnection("Failed to verify username!");
        NetHandlerLoginServer.access$400().error(new StringBuilder().insert(0, "Username '").append(NetHandlerLoginServer.access$100(a.field_180221_a).getName()).append("' tried to join with an invalid session").toString());
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerLoginServer$2(NetHandlerLoginServer netHandlerLoginServer, String string) {
        NetHandlerLoginServer$2 a;
        void a2;
        a.field_180221_a = a2;
        super(string);
    }
}

