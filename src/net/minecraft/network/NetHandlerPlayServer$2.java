/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.NetHandlerPlayServer;

public class NetHandlerPlayServer$2
implements Runnable {
    public final NetHandlerPlayServer field_151286_b;

    @Override
    public void run() {
        NetHandlerPlayServer$2 a;
        a.field_151286_b.netManager.processReceivedPackets();
    }

    public NetHandlerPlayServer$2(NetHandlerPlayServer a) {
        NetHandlerPlayServer$2 a2;
        a2.field_151286_b = a;
    }
}

