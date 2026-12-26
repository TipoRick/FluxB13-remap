/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C03PacketPlayer;

public class C03PacketPlayer$C06PacketPlayerPosLook
extends C03PacketPlayer {
    /*
     * WARNING - void declaration
     */
    public C03PacketPlayer$C06PacketPlayerPosLook(double d, double d2, double d3, float f, float f2, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        C03PacketPlayer$C06PacketPlayerPosLook a7;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook = a7;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook2 = a7;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook3 = a7;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook4 = a7;
        c03PacketPlayer$C06PacketPlayerPosLook4.y = a6;
        c03PacketPlayer$C06PacketPlayerPosLook4.z = a5;
        c03PacketPlayer$C06PacketPlayerPosLook3.x = a4;
        c03PacketPlayer$C06PacketPlayerPosLook3.yaw = a3;
        c03PacketPlayer$C06PacketPlayerPosLook2.pitch = a2;
        c03PacketPlayer$C06PacketPlayerPosLook2.moving = a;
        c03PacketPlayer$C06PacketPlayerPosLook.rotating = true;
        c03PacketPlayer$C06PacketPlayerPosLook.onGround = true;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C03PacketPlayer$C06PacketPlayerPosLook a2;
        a.writeDouble(a2.y);
        a.writeDouble(a2.z);
        a.writeDouble(a2.x);
        a.writeFloat(a2.yaw);
        a.writeFloat(a2.pitch);
        super.readPacketData(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        C03PacketPlayer$C06PacketPlayerPosLook a;
        void a2;
        void v0 = a2;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook = a;
        void v2 = a2;
        a.y = v2.readDouble();
        c03PacketPlayer$C06PacketPlayerPosLook.z = v2.readDouble();
        c03PacketPlayer$C06PacketPlayerPosLook.x = a2.readDouble();
        a.yaw = v0.readFloat();
        a.pitch = v0.readFloat();
        super.writePacketData(packetBuffer);
    }

    public C03PacketPlayer$C06PacketPlayerPosLook() {
        C03PacketPlayer$C06PacketPlayerPosLook a;
        C03PacketPlayer$C06PacketPlayerPosLook c03PacketPlayer$C06PacketPlayerPosLook = a;
        c03PacketPlayer$C06PacketPlayerPosLook.onGround = true;
        c03PacketPlayer$C06PacketPlayerPosLook.rotating = true;
    }
}

