/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S14PacketEntity;

public class S14PacketEntity$S17PacketEntityLookMove
extends S14PacketEntity {
    public S14PacketEntity$S17PacketEntityLookMove() {
        S14PacketEntity$S17PacketEntityLookMove a;
        a.onGround = true;
    }

    /*
     * WARNING - void declaration
     */
    public S14PacketEntity$S17PacketEntityLookMove(int n, byte by, byte by2, byte by3, byte by4, byte by5, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        S14PacketEntity$S17PacketEntityLookMove a8;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove = a8;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove2 = a8;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove3 = a8;
        super((int)a7);
        a8.yaw = a6;
        s14PacketEntity$S17PacketEntityLookMove3.posZ = a5;
        s14PacketEntity$S17PacketEntityLookMove3.posY = a4;
        s14PacketEntity$S17PacketEntityLookMove2.posX = a3;
        s14PacketEntity$S17PacketEntityLookMove2.pitch = a2;
        s14PacketEntity$S17PacketEntityLookMove.field_149069_g = a;
        s14PacketEntity$S17PacketEntityLookMove.onGround = true;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S14PacketEntity$S17PacketEntityLookMove a2;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove = a2;
        PacketBuffer packetBuffer = a;
        super.writePacketData(packetBuffer);
        packetBuffer.writeByte(s14PacketEntity$S17PacketEntityLookMove.yaw);
        a.writeByte(a2.posZ);
        a.writeByte(a2.posY);
        a.writeByte(a2.posX);
        a.writeByte(a2.pitch);
        a.writeBoolean(a2.field_149069_g);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S14PacketEntity$S17PacketEntityLookMove a2;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove = a2;
        void v1 = a;
        S14PacketEntity$S17PacketEntityLookMove s14PacketEntity$S17PacketEntityLookMove2 = a2;
        void v3 = a;
        super.readPacketData((PacketBuffer)a);
        a2.yaw = v3.readByte();
        s14PacketEntity$S17PacketEntityLookMove2.posZ = v3.readByte();
        s14PacketEntity$S17PacketEntityLookMove2.posY = a.readByte();
        a2.posX = v1.readByte();
        s14PacketEntity$S17PacketEntityLookMove.pitch = v1.readByte();
        s14PacketEntity$S17PacketEntityLookMove.field_149069_g = packetBuffer.readBoolean();
    }
}

