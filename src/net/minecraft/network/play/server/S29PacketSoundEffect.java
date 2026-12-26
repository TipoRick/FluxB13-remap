/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.Validate;

public class S29PacketSoundEffect
implements Packet {
    private int posX;
    private float soundVolume;
    private int posY;
    private int posZ;
    private int soundPitch;
    private String soundName;

    public void processPacket(INetHandlerPlayClient a) {
        S29PacketSoundEffect a2;
        a.handleSoundEffect(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S29PacketSoundEffect(String string, double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        float a6;
        S29PacketSoundEffect a7;
        a7.posX = Integer.MAX_VALUE;
        Validate.notNull((Object)string, (String)"name", (Object[])new Object[0]);
        void v0 = a6;
        S29PacketSoundEffect s29PacketSoundEffect = a7;
        S29PacketSoundEffect s29PacketSoundEffect2 = a7;
        a7.soundName = a5;
        s29PacketSoundEffect2.posY = (int)(a4 * 8.0);
        s29PacketSoundEffect2.posX = (int)(a3 * 8.0);
        s29PacketSoundEffect.soundPitch = (int)(a2 * 8.0);
        s29PacketSoundEffect.soundVolume = a;
        a7.posZ = (int)(v0 * 63.0f);
        a6 = MathHelper.clamp_float((float)v0, 0.0f, 255.0f);
    }

    public float getVolume() {
        S29PacketSoundEffect a;
        return (float)a.posZ / 63.0f;
    }

    public S29PacketSoundEffect() {
        S29PacketSoundEffect a;
        a.posX = Integer.MAX_VALUE;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S29PacketSoundEffect a2;
        a.writeString(a2.soundName);
        a.writeInt(a2.posY);
        a.writeInt(a2.posX);
        a.writeInt(a2.soundPitch);
        a.writeFloat(a2.soundVolume);
        a.writeByte(a2.posZ);
    }

    public String getSoundName() {
        S29PacketSoundEffect a;
        return a.soundName;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S29PacketSoundEffect a2;
        S29PacketSoundEffect s29PacketSoundEffect = a2;
        void v1 = a;
        S29PacketSoundEffect s29PacketSoundEffect2 = a2;
        void v3 = a;
        a2.soundName = v3.readStringFromBuffer(256);
        s29PacketSoundEffect2.posY = v3.readInt();
        s29PacketSoundEffect2.posX = a.readInt();
        a2.soundPitch = v1.readInt();
        s29PacketSoundEffect.soundVolume = v1.readFloat();
        s29PacketSoundEffect.posZ = packetBuffer.readUnsignedByte();
    }

    public double getX() {
        S29PacketSoundEffect a;
        return (float)a.soundPitch / 8.0f;
    }

    public float getPitch() {
        S29PacketSoundEffect a;
        return a.soundVolume;
    }

    public double getY() {
        S29PacketSoundEffect a;
        return (float)a.posY / 8.0f;
    }

    public double getZ() {
        S29PacketSoundEffect a;
        return (float)a.posX / 8.0f;
    }
}

