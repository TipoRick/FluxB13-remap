/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S30PacketWindowItems
implements Packet {
    private int windowId;
    private ItemStack[] itemStacks;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        int n;
        S30PacketWindowItems a;
        void a2;
        void v0 = a2;
        v0.writeByte(a.windowId);
        v0.writeShort(this.itemStacks.length);
        ItemStack[] itemStackArray = a.itemStacks;
        int n2 = itemStackArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a3;
            ItemStack itemStack = itemStackArray[n];
            a2.writeItemStackToBuffer((ItemStack)a3);
            n3 = ++n;
        }
    }

    public S30PacketWindowItems() {
        S30PacketWindowItems a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S30PacketWindowItems a2;
        a.handleWindowItems(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S30PacketWindowItems(int n, List list) {
        int a;
        void a2;
        S30PacketWindowItems a3;
        S30PacketWindowItems s30PacketWindowItems = a3;
        s30PacketWindowItems.windowId = a2;
        s30PacketWindowItems.itemStacks = new ItemStack[list.size()];
        int n2 = a = 0;
        while (n2 < a3.itemStacks.length) {
            void a4;
            ItemStack a5 = (ItemStack)a4.get(a);
            a3.itemStacks[a] = a5 == null ? null : a5.copy();
            n2 = ++a;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        S30PacketWindowItems a3;
        S30PacketWindowItems s30PacketWindowItems = a3;
        s30PacketWindowItems.windowId = a2.readUnsignedByte();
        int a4 = packetBuffer.readShort();
        s30PacketWindowItems.itemStacks = new ItemStack[a4];
        int n = a = 0;
        while (n < a4) {
            a3.itemStacks[a++] = a2.readItemStackFromBuffer();
            n = a;
        }
    }

    public int func_148911_c() {
        S30PacketWindowItems a;
        return a.windowId;
    }

    public ItemStack[] getItemStacks() {
        S30PacketWindowItems a;
        return a.itemStacks;
    }
}

