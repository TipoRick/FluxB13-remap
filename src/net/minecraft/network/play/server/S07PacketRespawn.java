/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;

public class S07PacketRespawn
implements Packet {
    private EnumDifficulty difficulty;
    private int dimensionID;
    private WorldType worldType;
    private WorldSettings$GameType gameType;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S07PacketRespawn a2;
        a.writeInt(a2.dimensionID);
        a.writeByte(a2.difficulty.getDifficultyId());
        a.writeByte(a2.gameType.getID());
        a.writeString(a2.worldType.getWorldTypeName());
    }

    /*
     * WARNING - void declaration
     */
    public S07PacketRespawn(int n, EnumDifficulty enumDifficulty, WorldType worldType, WorldSettings$GameType worldSettings$GameType) {
        void a;
        void a2;
        void a3;
        S07PacketRespawn a4;
        S07PacketRespawn s07PacketRespawn = a4;
        S07PacketRespawn s07PacketRespawn2 = a4;
        s07PacketRespawn2.dimensionID = a3;
        s07PacketRespawn2.difficulty = a2;
        s07PacketRespawn.gameType = a;
        s07PacketRespawn.worldType = worldType;
    }

    public EnumDifficulty getDifficulty() {
        S07PacketRespawn a;
        return a.difficulty;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S07PacketRespawn a2;
        a.handleRespawn(a2);
    }

    public int getDimensionID() {
        S07PacketRespawn a;
        return a.dimensionID;
    }

    public WorldType getWorldType() {
        S07PacketRespawn a;
        return a.worldType;
    }

    public WorldSettings$GameType getGameType() {
        S07PacketRespawn a;
        return a.gameType;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S07PacketRespawn a;
        void a2;
        void v0 = a2;
        a.dimensionID = a2.readInt();
        a.difficulty = EnumDifficulty.getDifficultyEnum(v0.readUnsignedByte());
        a.gameType = WorldSettings$GameType.getByID(v0.readUnsignedByte());
        a.worldType = WorldType.parseWorldType(packetBuffer.readStringFromBuffer(16));
        if (a.worldType == null) {
            a.worldType = WorldType.DEFAULT;
        }
    }

    public S07PacketRespawn() {
        S07PacketRespawn a;
    }
}

