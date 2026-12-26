/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S04PacketEntityEquipment
implements Packet {
    private int entityID;
    private int equipmentSlot;
    private ItemStack itemStack;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S04PacketEntityEquipment a2;
        S04PacketEntityEquipment s04PacketEntityEquipment = a2;
        void v1 = a;
        a2.entityID = v1.readVarIntFromBuffer();
        s04PacketEntityEquipment.equipmentSlot = v1.readShort();
        s04PacketEntityEquipment.itemStack = packetBuffer.readItemStackFromBuffer();
    }

    public ItemStack getItemStack() {
        S04PacketEntityEquipment a;
        return a.itemStack;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S04PacketEntityEquipment a2;
        a.handleEntityEquipment(a2);
    }

    public int getEntityID() {
        S04PacketEntityEquipment a;
        return a.equipmentSlot;
    }

    /*
     * WARNING - void declaration
     */
    public S04PacketEntityEquipment(int n, int n2, ItemStack itemStack) {
        void a;
        void a2;
        void a3;
        S04PacketEntityEquipment a4;
        S04PacketEntityEquipment s04PacketEntityEquipment = a4;
        a4.entityID = a3;
        s04PacketEntityEquipment.equipmentSlot = a2;
        s04PacketEntityEquipment.itemStack = itemStack == null ? null : a.copy();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S04PacketEntityEquipment a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityID);
        v0.writeShort(this.equipmentSlot);
        a2.writeItemStackToBuffer(a.itemStack);
    }

    public int getEquipmentSlot() {
        S04PacketEntityEquipment a;
        return a.entityID;
    }

    public S04PacketEntityEquipment() {
        S04PacketEntityEquipment a;
    }
}

