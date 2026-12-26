/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C01PacketChatMessage
implements Packet {
    private String message;

    public C01PacketChatMessage() {
        C01PacketChatMessage a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C01PacketChatMessage a2;
        a.processChatMessage(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C01PacketChatMessage a2;
        a.writeString(a2.message);
    }

    public String getMessage() {
        C01PacketChatMessage a;
        return a.message;
    }

    public C01PacketChatMessage(String string) {
        String a;
        C01PacketChatMessage a2;
        if (string.length() > 100) {
            a = a.substring(0, 100);
        }
        a2.message = a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.message = a.readStringFromBuffer(100);
    }
}

