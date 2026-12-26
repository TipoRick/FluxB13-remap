/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0CPacketInput
implements Packet {
    private boolean jumping;
    private boolean sneaking;
    private float strafeSpeed;
    private float forwardSpeed;

    public void processPacket(INetHandlerPlayServer a) {
        C0CPacketInput a2;
        a.processInput(a2);
    }

    public float getStrafeSpeed() {
        C0CPacketInput a;
        return a.forwardSpeed;
    }

    public boolean isJumping() {
        C0CPacketInput a;
        return a.jumping;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C0CPacketInput a2;
        C0CPacketInput c0CPacketInput = a2;
        a.writeFloat(a2.strafeSpeed);
        a.writeFloat(c0CPacketInput.forwardSpeed);
        int a3 = 0;
        if (c0CPacketInput.jumping) {
            a3 = (byte)(a3 | 1);
        }
        if (a2.sneaking) {
            a3 = (byte)(a3 | 2);
        }
        a.writeByte(a3);
    }

    public boolean isSneaking() {
        C0CPacketInput a;
        return a.sneaking;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C0CPacketInput a2;
        C0CPacketInput c0CPacketInput = a2;
        void v1 = a;
        a2.strafeSpeed = v1.readFloat();
        c0CPacketInput.forwardSpeed = v1.readFloat();
        byte a3 = packetBuffer.readByte();
        c0CPacketInput.jumping = (a3 & 1) > 0;
        a2.sneaking = (a3 & 2) > 0;
    }

    /*
     * WARNING - void declaration
     */
    public C0CPacketInput(float f, float f2, boolean bl, boolean bl2) {
        void a;
        void a2;
        void a3;
        C0CPacketInput a4;
        C0CPacketInput c0CPacketInput = a4;
        C0CPacketInput c0CPacketInput2 = a4;
        c0CPacketInput2.strafeSpeed = a3;
        c0CPacketInput2.forwardSpeed = a2;
        c0CPacketInput.jumping = a;
        c0CPacketInput.sneaking = bl2;
    }

    public float getForwardSpeed() {
        C0CPacketInput a;
        return a.strafeSpeed;
    }

    public C0CPacketInput() {
        C0CPacketInput a;
    }
}

