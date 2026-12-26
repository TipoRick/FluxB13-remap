/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.handshake.client.C00Handshake;

public final class EnumConnectionState$1
extends EnumConnectionState {
    public EnumConnectionState$1(int a) {
        EnumConnectionState$1 a2;
        EnumConnectionState$1 enumConnectionState$1 = a2;
        enumConnectionState$1.registerPacket(EnumPacketDirection.SERVERBOUND, C00Handshake.class);
    }
}

