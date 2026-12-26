/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.minecraft.client.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import javax.crypto.SecretKey;
import net.minecraft.client.network.NetHandlerLoginClient;

public class NetHandlerLoginClient$1
implements GenericFutureListener {
    public final SecretKey field_147495_a;
    public final NetHandlerLoginClient field_147494_b;

    public void operationComplete(Future a) throws Exception {
        NetHandlerLoginClient$1 a2;
        NetHandlerLoginClient.access$000(a2.field_147494_b).enableEncryption(a2.field_147495_a);
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerLoginClient$1(NetHandlerLoginClient netHandlerLoginClient, SecretKey secretKey) {
        NetHandlerLoginClient$1 a;
        void a2;
        a.field_147494_b = a2;
        a.field_147495_a = secretKey;
    }
}

