/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S40PacketDisconnect
implements Packet {
    private IChatComponent reason;

    public S40PacketDisconnect() {
        S40PacketDisconnect a;
    }

    public S40PacketDisconnect(IChatComponent iChatComponent) {
        S40PacketDisconnect a;
        a.reason = iChatComponent;
    }

    public IChatComponent getReason() {
        S40PacketDisconnect a;
        return a.reason;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S40PacketDisconnect a2;
        a.handleDisconnect(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.reason = a.readChatComponent();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S40PacketDisconnect a2;
        a.writeChatComponent(a2.reason);
    }
}

