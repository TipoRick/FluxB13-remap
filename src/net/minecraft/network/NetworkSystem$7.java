/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.minecraft.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.NetworkSystem;
import net.minecraft.util.ChatComponentText;

public class NetworkSystem$7
implements GenericFutureListener {
    public final NetworkManager field_181143_a;
    public final NetworkSystem field_181145_c;
    public final ChatComponentText field_181144_b;

    public void operationComplete(Future a) throws Exception {
        NetworkSystem$7 a2;
        NetworkSystem$7 networkSystem$7 = a2;
        networkSystem$7.field_181143_a.closeChannel(networkSystem$7.field_181144_b);
    }

    /*
     * WARNING - void declaration
     */
    public NetworkSystem$7(NetworkSystem networkSystem, NetworkManager networkManager, ChatComponentText chatComponentText) {
        NetworkSystem$7 a;
        void a2;
        a.field_181145_c = a2;
        a.field_181143_a = networkManager;
        a.field_181144_b = chatComponentText;
    }
}

