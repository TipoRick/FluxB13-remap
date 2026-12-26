/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S47PacketPlayerListHeaderFooter
implements Packet {
    private IChatComponent header;
    private IChatComponent footer;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S47PacketPlayerListHeaderFooter a2;
        S47PacketPlayerListHeaderFooter s47PacketPlayerListHeaderFooter = a2;
        s47PacketPlayerListHeaderFooter.header = a.readChatComponent();
        s47PacketPlayerListHeaderFooter.footer = packetBuffer.readChatComponent();
    }

    public IChatComponent getHeader() {
        S47PacketPlayerListHeaderFooter a;
        return a.header;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S47PacketPlayerListHeaderFooter a;
        void a2;
        void v0 = a2;
        v0.writeChatComponent(a.header);
        v0.writeChatComponent(this.footer);
    }

    public IChatComponent getFooter() {
        S47PacketPlayerListHeaderFooter a;
        return a.footer;
    }

    public S47PacketPlayerListHeaderFooter(IChatComponent iChatComponent) {
        S47PacketPlayerListHeaderFooter a;
        a.header = iChatComponent;
    }

    public S47PacketPlayerListHeaderFooter() {
        S47PacketPlayerListHeaderFooter a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S47PacketPlayerListHeaderFooter a2;
        a.handlePlayerListHeaderFooter(a2);
    }
}

