/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S14PacketEntity;

public class S14PacketEntity$S16PacketEntityLook
extends S14PacketEntity {
    public S14PacketEntity$S16PacketEntityLook() {
        S14PacketEntity$S16PacketEntityLook a;
        a.onGround = true;
    }

    /*
     * WARNING - void declaration
     */
    public S14PacketEntity$S16PacketEntityLook(int n, byte by, byte by2, boolean bl) {
        void a;
        void a2;
        void a3;
        S14PacketEntity$S16PacketEntityLook a4;
        S14PacketEntity$S16PacketEntityLook s14PacketEntity$S16PacketEntityLook = a4;
        S14PacketEntity$S16PacketEntityLook s14PacketEntity$S16PacketEntityLook2 = a4;
        super((int)a3);
        s14PacketEntity$S16PacketEntityLook2.posX = a2;
        s14PacketEntity$S16PacketEntityLook2.pitch = a;
        s14PacketEntity$S16PacketEntityLook.onGround = true;
        s14PacketEntity$S16PacketEntityLook.field_149069_g = bl;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S14PacketEntity$S16PacketEntityLook a2;
        S14PacketEntity$S16PacketEntityLook s14PacketEntity$S16PacketEntityLook = a2;
        PacketBuffer packetBuffer = a;
        super.writePacketData(packetBuffer);
        packetBuffer.writeByte(s14PacketEntity$S16PacketEntityLook.posX);
        a.writeByte(a2.pitch);
        a.writeBoolean(a2.field_149069_g);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S14PacketEntity$S16PacketEntityLook a2;
        S14PacketEntity$S16PacketEntityLook s14PacketEntity$S16PacketEntityLook = a2;
        void v1 = a;
        super.readPacketData((PacketBuffer)a);
        a2.posX = v1.readByte();
        s14PacketEntity$S16PacketEntityLook.pitch = v1.readByte();
        s14PacketEntity$S16PacketEntityLook.field_149069_g = packetBuffer.readBoolean();
    }
}

