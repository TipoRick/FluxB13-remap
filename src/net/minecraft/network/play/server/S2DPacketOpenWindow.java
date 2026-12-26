/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S2DPacketOpenWindow
implements Packet {
    private int windowId;
    private int slotCount;
    private int entityId;
    private String inventoryType;
    private IChatComponent windowTitle;

    public int getWindowId() {
        S2DPacketOpenWindow a;
        return a.windowId;
    }

    /*
     * WARNING - void declaration
     */
    public S2DPacketOpenWindow(int n, String string, IChatComponent iChatComponent, int n2, int n3) {
        a5((int)a4, (String)a3, (IChatComponent)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        S2DPacketOpenWindow a5;
        a5.slotCount = n3;
    }

    /*
     * WARNING - void declaration
     */
    public S2DPacketOpenWindow(int n, String string, IChatComponent iChatComponent, int n2) {
        void a;
        void a2;
        void a3;
        S2DPacketOpenWindow a4;
        S2DPacketOpenWindow s2DPacketOpenWindow = a4;
        S2DPacketOpenWindow s2DPacketOpenWindow2 = a4;
        s2DPacketOpenWindow2.entityId = a3;
        s2DPacketOpenWindow2.inventoryType = a2;
        s2DPacketOpenWindow.windowTitle = a;
        s2DPacketOpenWindow.windowId = n2;
    }

    public int getSlotCount() {
        S2DPacketOpenWindow a;
        return a.entityId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S2DPacketOpenWindow a;
        void a2;
        void v0 = a2;
        a.entityId = a2.readUnsignedByte();
        a.inventoryType = v0.readStringFromBuffer(32);
        a.windowTitle = v0.readChatComponent();
        a.windowId = packetBuffer.readUnsignedByte();
        if (a.inventoryType.equals("EntityHorse")) {
            a.slotCount = a2.readInt();
        }
    }

    public int getEntityId() {
        S2DPacketOpenWindow a;
        return a.slotCount;
    }

    public S2DPacketOpenWindow(int a, String a2, IChatComponent a3) {
        a4(a, a2, a3, 0);
        S2DPacketOpenWindow a4;
    }

    public String getGuiId() {
        S2DPacketOpenWindow a;
        return a.inventoryType;
    }

    public IChatComponent getWindowTitle() {
        S2DPacketOpenWindow a;
        return a.windowTitle;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S2DPacketOpenWindow a2;
        a.handleOpenWindow(a2);
    }

    public S2DPacketOpenWindow() {
        S2DPacketOpenWindow a;
    }

    public boolean hasSlots() {
        S2DPacketOpenWindow a;
        if (a.windowId > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S2DPacketOpenWindow a2;
        S2DPacketOpenWindow s2DPacketOpenWindow = a2;
        a.writeByte(a2.entityId);
        a.writeString(s2DPacketOpenWindow.inventoryType);
        PacketBuffer packetBuffer = a;
        packetBuffer.writeChatComponent(a2.windowTitle);
        packetBuffer.writeByte(a2.windowId);
        if (s2DPacketOpenWindow.inventoryType.equals("EntityHorse")) {
            a.writeInt(a2.slotCount);
        }
    }
}

