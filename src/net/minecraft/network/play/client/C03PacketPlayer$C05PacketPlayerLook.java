/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C03PacketPlayer;

public class C03PacketPlayer$C05PacketPlayerLook
extends C03PacketPlayer {
    /*
     * WARNING - void declaration
     */
    public C03PacketPlayer$C05PacketPlayerLook(float f, float f2, boolean bl) {
        void a;
        void a2;
        void a3;
        C03PacketPlayer$C05PacketPlayerLook a4;
        C03PacketPlayer$C05PacketPlayerLook c03PacketPlayer$C05PacketPlayerLook = a4;
        C03PacketPlayer$C05PacketPlayerLook c03PacketPlayer$C05PacketPlayerLook2 = a4;
        c03PacketPlayer$C05PacketPlayerLook2.yaw = a3;
        c03PacketPlayer$C05PacketPlayerLook2.pitch = a2;
        c03PacketPlayer$C05PacketPlayerLook.moving = a;
        c03PacketPlayer$C05PacketPlayerLook.rotating = true;
    }

    public C03PacketPlayer$C05PacketPlayerLook() {
        C03PacketPlayer$C05PacketPlayerLook a;
        a.rotating = true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        C03PacketPlayer$C05PacketPlayerLook a;
        void a2;
        void v0 = a2;
        a.yaw = v0.readFloat();
        a.pitch = v0.readFloat();
        super.writePacketData(packetBuffer);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C03PacketPlayer$C05PacketPlayerLook a2;
        a.writeFloat(a2.yaw);
        a.writeFloat(a2.pitch);
        super.readPacketData(a);
    }
}

