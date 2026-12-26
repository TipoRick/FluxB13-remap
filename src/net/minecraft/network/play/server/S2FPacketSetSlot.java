/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S2FPacketSetSlot
implements Packet {
    private ItemStack item;
    private int windowId;
    private int slot;

    public S2FPacketSetSlot() {
        S2FPacketSetSlot a;
    }

    public int func_149175_c() {
        S2FPacketSetSlot a;
        return a.slot;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S2FPacketSetSlot a2;
        a.writeByte(a2.slot);
        a.writeShort(a2.windowId);
        a.writeItemStackToBuffer(a2.item);
    }

    public ItemStack func_149174_e() {
        S2FPacketSetSlot a;
        return a.item;
    }

    /*
     * WARNING - void declaration
     */
    public S2FPacketSetSlot(int n, int n2, ItemStack itemStack) {
        void a;
        void a2;
        void a3;
        S2FPacketSetSlot a4;
        S2FPacketSetSlot s2FPacketSetSlot = a4;
        a4.slot = a3;
        s2FPacketSetSlot.windowId = a2;
        s2FPacketSetSlot.item = itemStack == null ? null : a.copy();
    }

    public int func_149173_d() {
        S2FPacketSetSlot a;
        return a.windowId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S2FPacketSetSlot a2;
        S2FPacketSetSlot s2FPacketSetSlot = a2;
        void v1 = a;
        a2.slot = v1.readByte();
        s2FPacketSetSlot.windowId = v1.readShort();
        s2FPacketSetSlot.item = packetBuffer.readItemStackFromBuffer();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S2FPacketSetSlot a2;
        a.handleSetSlot(a2);
    }
}

