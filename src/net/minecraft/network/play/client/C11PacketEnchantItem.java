/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C11PacketEnchantItem
implements Packet {
    private int windowId;
    private int button;

    public int getWindowId() {
        C11PacketEnchantItem a;
        return a.button;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C11PacketEnchantItem a2;
        C11PacketEnchantItem c11PacketEnchantItem = a2;
        c11PacketEnchantItem.button = a.readByte();
        c11PacketEnchantItem.windowId = packetBuffer.readByte();
    }

    public void processPacket(INetHandlerPlayServer a) {
        C11PacketEnchantItem a2;
        a.processEnchantItem(a2);
    }

    /*
     * WARNING - void declaration
     */
    public C11PacketEnchantItem(int n, int n2) {
        void a;
        C11PacketEnchantItem a2;
        C11PacketEnchantItem c11PacketEnchantItem = a2;
        c11PacketEnchantItem.button = a;
        c11PacketEnchantItem.windowId = n2;
    }

    public C11PacketEnchantItem() {
        C11PacketEnchantItem a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C11PacketEnchantItem a2;
        a.writeByte(a2.button);
        a.writeByte(a2.windowId);
    }

    public int getButton() {
        C11PacketEnchantItem a;
        return a.windowId;
    }
}

