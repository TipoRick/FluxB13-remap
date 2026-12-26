/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.Set;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S08PacketPlayerPosLook$EnumFlags;

public class S08PacketPlayerPosLook
implements Packet {
    private double x;
    private Set field_179835_f;
    private float yaw;
    private float pitch;
    private double y;
    private double z;

    public double getX() {
        S08PacketPlayerPosLook a;
        return a.y;
    }

    public double getY() {
        S08PacketPlayerPosLook a;
        return a.z;
    }

    public void setPitch(float a) {
        a.pitch = a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S08PacketPlayerPosLook a2;
        a.writeDouble(a2.y);
        a.writeDouble(a2.x);
        a.writeDouble(a2.z);
        a.writeFloat(a2.pitch);
        a.writeFloat(a2.yaw);
        a.writeByte(S08PacketPlayerPosLook$EnumFlags.func_180056_a(a2.field_179835_f));
    }

    /*
     * WARNING - void declaration
     */
    public S08PacketPlayerPosLook(double d, double d2, double d3, float f, float f2, Set set) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        S08PacketPlayerPosLook a6;
        S08PacketPlayerPosLook s08PacketPlayerPosLook = a6;
        S08PacketPlayerPosLook s08PacketPlayerPosLook2 = a6;
        S08PacketPlayerPosLook s08PacketPlayerPosLook3 = a6;
        s08PacketPlayerPosLook3.y = a5;
        s08PacketPlayerPosLook3.x = a4;
        s08PacketPlayerPosLook2.z = a3;
        s08PacketPlayerPosLook2.pitch = a2;
        s08PacketPlayerPosLook.yaw = a;
        s08PacketPlayerPosLook.field_179835_f = set;
    }

    public void setYaw(float a) {
        a.yaw = a;
    }

    public double getZ() {
        S08PacketPlayerPosLook a;
        return a.x;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S08PacketPlayerPosLook a2;
        a.handlePlayerPosLook(a2);
    }

    public Set func_179834_f() {
        S08PacketPlayerPosLook a;
        return a.field_179835_f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S08PacketPlayerPosLook a2;
        S08PacketPlayerPosLook s08PacketPlayerPosLook = a2;
        void v1 = a;
        S08PacketPlayerPosLook s08PacketPlayerPosLook2 = a2;
        void v3 = a;
        a2.y = v3.readDouble();
        s08PacketPlayerPosLook2.x = v3.readDouble();
        s08PacketPlayerPosLook2.z = a.readDouble();
        a2.pitch = v1.readFloat();
        s08PacketPlayerPosLook.yaw = v1.readFloat();
        s08PacketPlayerPosLook.field_179835_f = S08PacketPlayerPosLook$EnumFlags.func_180053_a(packetBuffer.readUnsignedByte());
    }

    public float getYaw() {
        S08PacketPlayerPosLook a;
        return a.pitch;
    }

    public S08PacketPlayerPosLook() {
        S08PacketPlayerPosLook a;
    }

    public float getPitch() {
        S08PacketPlayerPosLook a;
        return a.yaw;
    }
}

