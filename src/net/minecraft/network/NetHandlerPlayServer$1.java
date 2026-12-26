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
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.util.ChatComponentText;

public class NetHandlerPlayServer$1
implements GenericFutureListener {
    public final ChatComponentText field_151289_a;
    public final NetHandlerPlayServer field_151288_b;

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayServer$1(NetHandlerPlayServer netHandlerPlayServer, ChatComponentText chatComponentText) {
        NetHandlerPlayServer$1 a;
        void a2;
        a.field_151288_b = a2;
        a.field_151289_a = chatComponentText;
    }

    public void operationComplete(Future a) throws Exception {
        NetHandlerPlayServer$1 a2;
        a2.field_151288_b.netManager.closeChannel(a2.field_151289_a);
    }
}

