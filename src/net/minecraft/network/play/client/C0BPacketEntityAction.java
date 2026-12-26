/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;

public class C0BPacketEntityAction
implements Packet {
    private int entityID;
    private int auxData;
    private C0BPacketEntityAction$Action action;

    public void processPacket(INetHandlerPlayServer a) {
        C0BPacketEntityAction a2;
        a.processEntityAction(a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        C0BPacketEntityAction a;
        void a2;
        void v0 = a2;
        C0BPacketEntityAction c0BPacketEntityAction = a;
        a2.writeVarIntToBuffer(c0BPacketEntityAction.auxData);
        v0.writeEnumValue(c0BPacketEntityAction.action);
        v0.writeVarIntToBuffer(this.entityID);
    }

    public C0BPacketEntityAction$Action getAction() {
        C0BPacketEntityAction a;
        return a.action;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C0BPacketEntityAction a2;
        C0BPacketEntityAction c0BPacketEntityAction = a2;
        c0BPacketEntityAction.auxData = a.readVarIntFromBuffer();
        c0BPacketEntityAction.action = (C0BPacketEntityAction$Action)packetBuffer.readEnumValue(C0BPacketEntityAction$Action.class);
        a2.entityID = a.readVarIntFromBuffer();
    }

    public C0BPacketEntityAction() {
        C0BPacketEntityAction a;
    }

    public C0BPacketEntityAction(Entity a, C0BPacketEntityAction$Action a2) {
        a3(a, a2, 0);
        C0BPacketEntityAction a3;
    }

    public int getAuxData() {
        C0BPacketEntityAction a;
        return a.entityID;
    }

    /*
     * WARNING - void declaration
     */
    public C0BPacketEntityAction(Entity entity, C0BPacketEntityAction$Action c0BPacketEntityAction$Action, int n) {
        void a;
        void a2;
        C0BPacketEntityAction a3;
        C0BPacketEntityAction c0BPacketEntityAction = a3;
        a3.auxData = a2.getPortalCooldown();
        c0BPacketEntityAction.action = a;
        c0BPacketEntityAction.entityID = n;
    }
}

