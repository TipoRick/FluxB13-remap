/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0EPacketClickWindow
implements Packet {
    private int windowId;
    private ItemStack clickedItem;
    private short actionNumber;
    private int slotId;
    private int usedButton;
    private int mode;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C0EPacketClickWindow a2;
        a.writeByte(a2.usedButton);
        a.writeShort(a2.windowId);
        a.writeByte(a2.slotId);
        a.writeShort(a2.actionNumber);
        a.writeByte(a2.mode);
        a.writeItemStackToBuffer(a2.clickedItem);
    }

    /*
     * WARNING - void declaration
     */
    public C0EPacketClickWindow(int n, int n2, int n3, int n4, ItemStack itemStack, short s) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        C0EPacketClickWindow a7;
        C0EPacketClickWindow c0EPacketClickWindow = a7;
        C0EPacketClickWindow c0EPacketClickWindow2 = a7;
        c0EPacketClickWindow2.usedButton = a6;
        c0EPacketClickWindow2.windowId = a5;
        c0EPacketClickWindow.slotId = a4;
        c0EPacketClickWindow.clickedItem = itemStack != null ? a3.copy() : null;
        C0EPacketClickWindow c0EPacketClickWindow3 = a7;
        c0EPacketClickWindow3.actionNumber = a2;
        c0EPacketClickWindow3.mode = a;
    }

    public short getActionNumber() {
        C0EPacketClickWindow a;
        return a.actionNumber;
    }

    public ItemStack getClickedItem() {
        C0EPacketClickWindow a;
        return a.clickedItem;
    }

    public int getWindowId() {
        C0EPacketClickWindow a;
        return a.usedButton;
    }

    public C0EPacketClickWindow() {
        C0EPacketClickWindow a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C0EPacketClickWindow a2;
        C0EPacketClickWindow c0EPacketClickWindow = a2;
        void v1 = a;
        C0EPacketClickWindow c0EPacketClickWindow2 = a2;
        void v3 = a;
        a2.usedButton = v3.readByte();
        c0EPacketClickWindow2.windowId = v3.readShort();
        c0EPacketClickWindow2.slotId = a.readByte();
        a2.actionNumber = v1.readShort();
        c0EPacketClickWindow.mode = v1.readByte();
        c0EPacketClickWindow.clickedItem = packetBuffer.readItemStackFromBuffer();
    }

    public int getSlotId() {
        C0EPacketClickWindow a;
        return a.windowId;
    }

    public int getUsedButton() {
        C0EPacketClickWindow a;
        return a.mode;
    }

    public int getMode() {
        C0EPacketClickWindow a;
        return a.slotId;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C0EPacketClickWindow a2;
        a.processClickWindow(a2);
    }
}

