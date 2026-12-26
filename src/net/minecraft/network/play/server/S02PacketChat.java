/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S02PacketChat
implements Packet {
    private IChatComponent chatComponent;
    private byte type;

    public boolean isChat() {
        block3: {
            block2: {
                S02PacketChat a;
                if (a.type == 1) break block2;
                if (a.type != 2) break block3;
            }
            return true;
        }
        return false;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S02PacketChat a2;
        a.handleChat(a2);
    }

    public S02PacketChat() {
        S02PacketChat a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S02PacketChat a;
        void a2;
        void v0 = a2;
        v0.writeChatComponent(a.chatComponent);
        v0.writeByte(this.type);
    }

    public byte getType() {
        S02PacketChat a;
        return a.type;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S02PacketChat a2;
        S02PacketChat s02PacketChat = a2;
        s02PacketChat.chatComponent = a.readChatComponent();
        s02PacketChat.type = packetBuffer.readByte();
    }

    public S02PacketChat(IChatComponent a) {
        a2(a, 1);
        S02PacketChat a2;
    }

    /*
     * WARNING - void declaration
     */
    public S02PacketChat(IChatComponent iChatComponent, byte by) {
        void a;
        S02PacketChat a2;
        S02PacketChat s02PacketChat = a2;
        s02PacketChat.chatComponent = a;
        s02PacketChat.type = by;
    }

    public IChatComponent getChatComponent() {
        S02PacketChat a;
        return a.chatComponent;
    }
}

