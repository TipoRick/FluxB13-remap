/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;

public final class PacketThreadUtil$1
implements Runnable {
    public final Packet field_180030_a;
    public final INetHandler field_180029_b;

    public PacketThreadUtil$1(Packet packet, INetHandler iNetHandler) {
        PacketThreadUtil$1 a;
        a.field_180030_a = packet;
        a.field_180029_b = iNetHandler;
    }

    @Override
    public void run() {
        PacketThreadUtil$1 a;
        PacketThreadUtil$1 packetThreadUtil$1 = a;
        packetThreadUtil$1.field_180030_a.processPacket(packetThreadUtil$1.field_180029_b);
    }
}

