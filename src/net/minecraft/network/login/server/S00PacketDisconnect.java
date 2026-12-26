/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.login.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.util.IChatComponent;

public class S00PacketDisconnect
implements Packet {
    private IChatComponent reason;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.reason = a.readChatComponent();
    }

    public void processPacket(INetHandlerLoginClient a) {
        S00PacketDisconnect a2;
        a.handleDisconnect(a2);
    }

    public S00PacketDisconnect(IChatComponent iChatComponent) {
        S00PacketDisconnect a;
        a.reason = iChatComponent;
    }

    public S00PacketDisconnect() {
        S00PacketDisconnect a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S00PacketDisconnect a2;
        a.writeChatComponent(a2.reason);
    }

    public IChatComponent func_149603_c() {
        S00PacketDisconnect a;
        return a.reason;
    }
}

