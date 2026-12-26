/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import java.util.concurrent.Callable;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.Packet;

public class NetHandlerPlayServer$3
implements Callable {
    public final Packet field_180227_a;
    public final NetHandlerPlayServer field_180226_b;

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayServer$3(NetHandlerPlayServer netHandlerPlayServer, Packet packet) {
        NetHandlerPlayServer$3 a;
        void a2;
        a.field_180226_b = a2;
        a.field_180227_a = packet;
    }

    public String call() throws Exception {
        NetHandlerPlayServer$3 a;
        return a.field_180227_a.getClass().getCanonicalName();
    }
}

