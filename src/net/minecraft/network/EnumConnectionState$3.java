/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;

public final class EnumConnectionState$3
extends EnumConnectionState {
    public EnumConnectionState$3(int a) {
        EnumConnectionState$3 a2;
        EnumConnectionState$3 enumConnectionState$3 = a2;
        enumConnectionState$3.registerPacket(EnumPacketDirection.SERVERBOUND, C00PacketServerQuery.class);
        a2.registerPacket(EnumPacketDirection.CLIENTBOUND, S00PacketServerInfo.class);
        a2.registerPacket(EnumPacketDirection.SERVERBOUND, C01PacketPing.class);
        a2.registerPacket(EnumPacketDirection.CLIENTBOUND, S01PacketPong.class);
    }
}

