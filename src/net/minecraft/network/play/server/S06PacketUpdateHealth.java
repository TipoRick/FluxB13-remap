/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S06PacketUpdateHealth
implements Packet {
    private float health;
    private float saturationLevel;
    private int foodLevel;

    public int getFoodLevel() {
        S06PacketUpdateHealth a;
        return a.foodLevel;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S06PacketUpdateHealth a2;
        S06PacketUpdateHealth s06PacketUpdateHealth = a2;
        void v1 = a;
        a2.saturationLevel = v1.readFloat();
        s06PacketUpdateHealth.foodLevel = v1.readVarIntFromBuffer();
        s06PacketUpdateHealth.health = packetBuffer.readFloat();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S06PacketUpdateHealth a2;
        a.handleUpdateHealth(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S06PacketUpdateHealth a2;
        a.writeFloat(a2.saturationLevel);
        PacketBuffer packetBuffer = a;
        packetBuffer.writeVarIntToBuffer(a2.foodLevel);
        packetBuffer.writeFloat(a2.health);
    }

    public S06PacketUpdateHealth() {
        S06PacketUpdateHealth a;
    }

    public float getHealth() {
        S06PacketUpdateHealth a;
        return a.health;
    }

    /*
     * WARNING - void declaration
     */
    public S06PacketUpdateHealth(float f, int n, float f2) {
        void a;
        void a2;
        S06PacketUpdateHealth a3;
        S06PacketUpdateHealth s06PacketUpdateHealth = a3;
        a3.saturationLevel = a2;
        s06PacketUpdateHealth.foodLevel = a;
        s06PacketUpdateHealth.health = f2;
    }

    public float getSaturationLevel() {
        S06PacketUpdateHealth a;
        return a.saturationLevel;
    }
}

