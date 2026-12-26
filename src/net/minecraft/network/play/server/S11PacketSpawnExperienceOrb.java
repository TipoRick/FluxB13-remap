/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S11PacketSpawnExperienceOrb
implements Packet {
    private int entityID;
    private int posX;
    private int posY;
    private int posZ;
    private int xpValue;

    public int getEntityID() {
        S11PacketSpawnExperienceOrb a;
        return a.posX;
    }

    public int getX() {
        S11PacketSpawnExperienceOrb a;
        return a.posZ;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S11PacketSpawnExperienceOrb a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.posY);
        v0.writeInt(this.posX);
        a2.writeInt(a.posZ);
        a2.writeInt(a.entityID);
        a2.writeShort(a.xpValue);
    }

    public int getY() {
        S11PacketSpawnExperienceOrb a;
        return a.entityID;
    }

    /*
     * WARNING - void declaration
     */
    public S11PacketSpawnExperienceOrb(EntityXPOrb entityXPOrb) {
        void a;
        S11PacketSpawnExperienceOrb a2;
        S11PacketSpawnExperienceOrb s11PacketSpawnExperienceOrb = a2;
        void v1 = a;
        S11PacketSpawnExperienceOrb s11PacketSpawnExperienceOrb2 = a2;
        s11PacketSpawnExperienceOrb2.posY = a.getPortalCooldown();
        s11PacketSpawnExperienceOrb2.posX = MathHelper.floor_double(a.lastTickPosX * 32.0);
        a2.posZ = MathHelper.floor_double(v1.motionY * 32.0);
        s11PacketSpawnExperienceOrb.entityID = MathHelper.floor_double(v1.posZ * 32.0);
        s11PacketSpawnExperienceOrb.xpValue = entityXPOrb.getTextureByXP();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S11PacketSpawnExperienceOrb a2;
        S11PacketSpawnExperienceOrb s11PacketSpawnExperienceOrb = a2;
        void v1 = a;
        S11PacketSpawnExperienceOrb s11PacketSpawnExperienceOrb2 = a2;
        s11PacketSpawnExperienceOrb2.posY = a.readVarIntFromBuffer();
        s11PacketSpawnExperienceOrb2.posX = a.readInt();
        a2.posZ = v1.readInt();
        s11PacketSpawnExperienceOrb.entityID = v1.readInt();
        s11PacketSpawnExperienceOrb.xpValue = packetBuffer.readShort();
    }

    public int getZ() {
        S11PacketSpawnExperienceOrb a;
        return a.posY;
    }

    public int getXPValue() {
        S11PacketSpawnExperienceOrb a;
        return a.xpValue;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S11PacketSpawnExperienceOrb a2;
        a.handleSpawnExperienceOrb(a2);
    }

    public S11PacketSpawnExperienceOrb() {
        S11PacketSpawnExperienceOrb a;
    }
}

