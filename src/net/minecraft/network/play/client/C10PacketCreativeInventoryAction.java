/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C10PacketCreativeInventoryAction
implements Packet {
    private ItemStack stack;
    private int slotId;

    /*
     * WARNING - void declaration
     */
    public C10PacketCreativeInventoryAction(int n, ItemStack itemStack) {
        void a;
        void a2;
        C10PacketCreativeInventoryAction a3;
        C10PacketCreativeInventoryAction c10PacketCreativeInventoryAction = a3;
        c10PacketCreativeInventoryAction.slotId = a2;
        c10PacketCreativeInventoryAction.stack = itemStack != null ? a.copy() : null;
    }

    public int getSlotId() {
        C10PacketCreativeInventoryAction a;
        return a.slotId;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C10PacketCreativeInventoryAction a2;
        a.writeShort(a2.slotId);
        a.writeItemStackToBuffer(a2.stack);
    }

    public void processPacket(INetHandlerPlayServer a) {
        C10PacketCreativeInventoryAction a2;
        a.processCreativeInventoryAction(a2);
    }

    public C10PacketCreativeInventoryAction() {
        C10PacketCreativeInventoryAction a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C10PacketCreativeInventoryAction a2;
        C10PacketCreativeInventoryAction c10PacketCreativeInventoryAction = a2;
        c10PacketCreativeInventoryAction.slotId = a.readShort();
        c10PacketCreativeInventoryAction.stack = packetBuffer.readItemStackFromBuffer();
    }

    public ItemStack getStack() {
        C10PacketCreativeInventoryAction a;
        return a.stack;
    }
}

