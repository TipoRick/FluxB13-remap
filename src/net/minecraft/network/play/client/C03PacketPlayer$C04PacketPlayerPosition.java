/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C03PacketPlayer;

public class C03PacketPlayer$C04PacketPlayerPosition
extends C03PacketPlayer {
    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        C03PacketPlayer$C04PacketPlayerPosition a;
        void a2;
        void v0 = a2;
        a.y = a2.readDouble();
        a.z = v0.readDouble();
        a.x = v0.readDouble();
        super.writePacketData(packetBuffer);
    }

    /*
     * WARNING - void declaration
     */
    public C03PacketPlayer$C04PacketPlayerPosition(double d, double d2, double d3, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        C03PacketPlayer$C04PacketPlayerPosition a5;
        C03PacketPlayer$C04PacketPlayerPosition c03PacketPlayer$C04PacketPlayerPosition = a5;
        C03PacketPlayer$C04PacketPlayerPosition c03PacketPlayer$C04PacketPlayerPosition2 = a5;
        a5.y = a4;
        c03PacketPlayer$C04PacketPlayerPosition2.z = a3;
        c03PacketPlayer$C04PacketPlayerPosition2.x = a2;
        c03PacketPlayer$C04PacketPlayerPosition.moving = a;
        c03PacketPlayer$C04PacketPlayerPosition.onGround = true;
    }

    public C03PacketPlayer$C04PacketPlayerPosition() {
        C03PacketPlayer$C04PacketPlayerPosition a;
        a.onGround = true;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        C03PacketPlayer$C04PacketPlayerPosition a2;
        a.writeDouble(a2.y);
        a.writeDouble(a2.z);
        a.writeDouble(a2.x);
        super.readPacketData(a);
    }
}

