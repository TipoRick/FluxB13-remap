/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.potion.PotionEffect;

public class S1EPacketRemoveEntityEffect
implements Packet {
    private int entityId;
    private int effectId;

    public int getEntityId() {
        S1EPacketRemoveEntityEffect a;
        return a.entityId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S1EPacketRemoveEntityEffect a2;
        S1EPacketRemoveEntityEffect s1EPacketRemoveEntityEffect = a2;
        s1EPacketRemoveEntityEffect.effectId = a.readVarIntFromBuffer();
        s1EPacketRemoveEntityEffect.entityId = packetBuffer.readUnsignedByte();
    }

    /*
     * WARNING - void declaration
     */
    public S1EPacketRemoveEntityEffect(int n, PotionEffect potionEffect) {
        void a;
        S1EPacketRemoveEntityEffect a2;
        S1EPacketRemoveEntityEffect s1EPacketRemoveEntityEffect = a2;
        s1EPacketRemoveEntityEffect.effectId = a;
        s1EPacketRemoveEntityEffect.entityId = potionEffect.getDuration();
    }

    public int getEffectId() {
        S1EPacketRemoveEntityEffect a;
        return a.effectId;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S1EPacketRemoveEntityEffect a2;
        a.handleRemoveEntityEffect(a2);
    }

    public S1EPacketRemoveEntityEffect() {
        S1EPacketRemoveEntityEffect a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S1EPacketRemoveEntityEffect a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.effectId);
        v0.writeByte(this.entityId);
    }
}

