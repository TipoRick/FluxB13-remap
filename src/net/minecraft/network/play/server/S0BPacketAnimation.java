/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S0BPacketAnimation
implements Packet {
    private int entityId;
    private int type;

    public void processPacket(INetHandlerPlayClient a) {
        S0BPacketAnimation a2;
        a.handleAnimation(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S0BPacketAnimation(Entity entity, int n) {
        void a;
        S0BPacketAnimation a2;
        S0BPacketAnimation s0BPacketAnimation = a2;
        s0BPacketAnimation.type = a.getPortalCooldown();
        s0BPacketAnimation.entityId = n;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S0BPacketAnimation a2;
        S0BPacketAnimation s0BPacketAnimation = a2;
        s0BPacketAnimation.type = a.readVarIntFromBuffer();
        s0BPacketAnimation.entityId = packetBuffer.readUnsignedByte();
    }

    public S0BPacketAnimation() {
        S0BPacketAnimation a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S0BPacketAnimation a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.type);
        v0.writeByte(this.entityId);
    }

    public int getEntityID() {
        S0BPacketAnimation a;
        return a.type;
    }

    public int getAnimationType() {
        S0BPacketAnimation a;
        return a.entityId;
    }
}

