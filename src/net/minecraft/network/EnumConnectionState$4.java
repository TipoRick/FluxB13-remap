/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;

public final class EnumConnectionState$4
extends EnumConnectionState {
    public EnumConnectionState$4(int a) {
        EnumConnectionState$4 a2;
        EnumConnectionState$4 enumConnectionState$4 = a2;
        enumConnectionState$4.registerPacket(EnumPacketDirection.CLIENTBOUND, S00PacketDisconnect.class);
        a2.registerPacket(EnumPacketDirection.CLIENTBOUND, S01PacketEncryptionRequest.class);
        a2.registerPacket(EnumPacketDirection.CLIENTBOUND, S02PacketLoginSuccess.class);
        a2.registerPacket(EnumPacketDirection.CLIENTBOUND, S03PacketEnableCompression.class);
        a2.registerPacket(EnumPacketDirection.SERVERBOUND, C00PacketLoginStart.class);
        a2.registerPacket(EnumPacketDirection.SERVERBOUND, C01PacketEncryptionResponse.class);
    }
}

