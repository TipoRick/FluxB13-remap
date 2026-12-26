/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S14PacketEntity;

public class S14PacketEntity$S15PacketEntityRelMove
extends S14PacketEntity {
    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S14PacketEntity$S15PacketEntityRelMove a2;
        S14PacketEntity$S15PacketEntityRelMove s14PacketEntity$S15PacketEntityRelMove = a2;
        void v1 = a;
        super.readPacketData((PacketBuffer)a);
        a2.yaw = a.readByte();
        a2.posZ = v1.readByte();
        s14PacketEntity$S15PacketEntityRelMove.posY = v1.readByte();
        s14PacketEntity$S15PacketEntityRelMove.field_149069_g = packetBuffer.readBoolean();
    }

    /*
     * WARNING - void declaration
     */
    public S14PacketEntity$S15PacketEntityRelMove(int n, byte by, byte by2, byte by3, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        S14PacketEntity$S15PacketEntityRelMove a5;
        S14PacketEntity$S15PacketEntityRelMove s14PacketEntity$S15PacketEntityRelMove = a5;
        S14PacketEntity$S15PacketEntityRelMove s14PacketEntity$S15PacketEntityRelMove2 = a5;
        super((int)a4);
        s14PacketEntity$S15PacketEntityRelMove2.yaw = a3;
        s14PacketEntity$S15PacketEntityRelMove2.posZ = a2;
        s14PacketEntity$S15PacketEntityRelMove.posY = a;
        s14PacketEntity$S15PacketEntityRelMove.field_149069_g = bl;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S14PacketEntity$S15PacketEntityRelMove a2;
        S14PacketEntity$S15PacketEntityRelMove s14PacketEntity$S15PacketEntityRelMove = a2;
        PacketBuffer packetBuffer = a;
        super.writePacketData(packetBuffer);
        packetBuffer.writeByte(s14PacketEntity$S15PacketEntityRelMove.yaw);
        a.writeByte(a2.posZ);
        a.writeByte(a2.posY);
        a.writeBoolean(a2.field_149069_g);
    }

    public S14PacketEntity$S15PacketEntityRelMove() {
        S14PacketEntity$S15PacketEntityRelMove a;
    }
}

