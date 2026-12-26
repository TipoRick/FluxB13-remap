/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1FPacketSetExperience
implements Packet {
    private int totalExperience;
    private int level;
    private float field_149401_a;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S1FPacketSetExperience a2;
        S1FPacketSetExperience s1FPacketSetExperience = a2;
        void v1 = a;
        a2.field_149401_a = v1.readFloat();
        s1FPacketSetExperience.totalExperience = v1.readVarIntFromBuffer();
        s1FPacketSetExperience.level = packetBuffer.readVarIntFromBuffer();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S1FPacketSetExperience a2;
        a.handleSetExperience(a2);
    }

    public int getTotalExperience() {
        S1FPacketSetExperience a;
        return a.level;
    }

    public int getLevel() {
        S1FPacketSetExperience a;
        return a.totalExperience;
    }

    public float func_149397_c() {
        S1FPacketSetExperience a;
        return a.field_149401_a;
    }

    public S1FPacketSetExperience() {
        S1FPacketSetExperience a;
    }

    /*
     * WARNING - void declaration
     */
    public S1FPacketSetExperience(float f, int n, int n2) {
        void a;
        void a2;
        S1FPacketSetExperience a3;
        S1FPacketSetExperience s1FPacketSetExperience = a3;
        a3.field_149401_a = a2;
        s1FPacketSetExperience.level = a;
        s1FPacketSetExperience.totalExperience = n2;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S1FPacketSetExperience a2;
        a.writeFloat(a2.field_149401_a);
        PacketBuffer packetBuffer = a;
        packetBuffer.writeVarIntToBuffer(a2.totalExperience);
        packetBuffer.writeVarIntToBuffer(a2.level);
    }
}

