/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.EnumParticleTypes;

public class S2APacketParticles
implements Packet {
    private EnumParticleTypes particleType;
    private int[] particleArguments;
    private float xCoord;
    private boolean longDistance;
    private float yCoord;
    private float zCoord;
    private float xOffset;
    private float yOffset;
    private float zOffset;
    private int particleCount;
    private float particleSpeed;

    /*
     * WARNING - void declaration
     */
    public S2APacketParticles(EnumParticleTypes enumParticleTypes, boolean bl, float f, float f2, float f3, float f4, float f5, float f6, float f7, int n, int ... nArray) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        void a10;
        S2APacketParticles a11;
        S2APacketParticles s2APacketParticles = a11;
        S2APacketParticles s2APacketParticles2 = a11;
        S2APacketParticles s2APacketParticles3 = a11;
        S2APacketParticles s2APacketParticles4 = a11;
        S2APacketParticles s2APacketParticles5 = a11;
        a11.particleType = a10;
        s2APacketParticles5.longDistance = a9;
        s2APacketParticles5.yCoord = a8;
        s2APacketParticles4.yOffset = a7;
        s2APacketParticles4.zOffset = a6;
        s2APacketParticles3.xOffset = a5;
        s2APacketParticles3.particleSpeed = a4;
        s2APacketParticles2.zCoord = a3;
        s2APacketParticles2.xCoord = a2;
        s2APacketParticles.particleCount = a;
        s2APacketParticles.particleArguments = nArray;
    }

    public double getXCoordinate() {
        S2APacketParticles a;
        return a.yCoord;
    }

    public double getYCoordinate() {
        S2APacketParticles a;
        return a.zOffset;
    }

    public float getXOffset() {
        S2APacketParticles a;
        return a.zCoord;
    }

    public boolean isLongDistance() {
        S2APacketParticles a;
        return a.longDistance;
    }

    public int getParticleCount() {
        S2APacketParticles a;
        return a.particleCount;
    }

    public EnumParticleTypes getParticleType() {
        S2APacketParticles a;
        return a.particleType;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        void a2;
        S2APacketParticles a3;
        a.writeInt(a3.particleType.getArgumentCount());
        a.writeBoolean(a3.longDistance);
        a.writeFloat(a3.yCoord);
        a.writeFloat(a3.yOffset);
        a.writeFloat(a3.zOffset);
        a.writeFloat(a3.xOffset);
        a.writeFloat(a3.particleSpeed);
        a.writeFloat(a3.zCoord);
        a.writeFloat(a3.xCoord);
        a.writeInt(a3.particleCount);
        int a4 = a3.particleType.getParticleID();
        boolean bl = false;
        void v0 = a2;
        while (v0 < a4) {
            a.writeVarIntToBuffer(a3.particleArguments[++a2]);
            v0 = a2;
        }
    }

    public float getYOffset() {
        S2APacketParticles a;
        return a.particleSpeed;
    }

    public S2APacketParticles() {
        S2APacketParticles a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S2APacketParticles a2;
        a.handleParticles(a2);
    }

    public float getZOffset() {
        S2APacketParticles a;
        return a.xCoord;
    }

    public int[] getParticleArgs() {
        S2APacketParticles a;
        return a.particleArguments;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        int a2;
        S2APacketParticles a3;
        a3.particleType = EnumParticleTypes.getParticleFromId(a.readInt());
        if (a3.particleType == null) {
            a3.particleType = EnumParticleTypes.WATER_DROP;
        }
        S2APacketParticles s2APacketParticles = a3;
        PacketBuffer packetBuffer = a;
        S2APacketParticles s2APacketParticles2 = a3;
        PacketBuffer packetBuffer2 = a;
        S2APacketParticles s2APacketParticles3 = a3;
        PacketBuffer packetBuffer3 = a;
        a3.longDistance = packetBuffer3.readBoolean();
        s2APacketParticles3.yCoord = packetBuffer3.readFloat();
        s2APacketParticles3.yOffset = a.readFloat();
        a3.zOffset = packetBuffer2.readFloat();
        s2APacketParticles2.xOffset = packetBuffer2.readFloat();
        s2APacketParticles2.particleSpeed = a.readFloat();
        a3.zCoord = packetBuffer.readFloat();
        a3.xCoord = packetBuffer.readFloat();
        s2APacketParticles.particleCount = a.readInt();
        int a4 = a3.particleType.getParticleID();
        s2APacketParticles.particleArguments = new int[a4];
        int n = a2 = 0;
        while (n < a4) {
            a3.particleArguments[a2++] = a.readVarIntFromBuffer();
            n = a2;
        }
    }

    public float getParticleSpeed() {
        S2APacketParticles a;
        return a.xOffset;
    }

    public double getZCoordinate() {
        S2APacketParticles a;
        return a.yOffset;
    }
}

