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

public class S01PacketJoinGame
implements Packet {
    private EnumDifficulty difficulty;
    private boolean hardcoreMode;
    private int entityId;
    private boolean reducedDebugInfo;
    private int dimension;
    private WorldSettings$GameType gameType;
    private int maxPlayers;
    private WorldType worldType;

    public boolean isHardcoreMode() {
        S01PacketJoinGame a;
        return a.reducedDebugInfo;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S01PacketJoinGame a2;
        S01PacketJoinGame s01PacketJoinGame = a2;
        s01PacketJoinGame.maxPlayers = a.readInt();
        int a3 = packetBuffer.readUnsignedByte();
        s01PacketJoinGame.hardcoreMode = (a3 & 8) == 8;
        void v1 = a;
        S01PacketJoinGame s01PacketJoinGame2 = a2;
        s01PacketJoinGame2.gameType = WorldSettings$GameType.getByID(a3 &= 0xFFFFFFF7);
        s01PacketJoinGame2.entityId = a.readByte();
        a2.difficulty = EnumDifficulty.getDifficultyEnum(v1.readUnsignedByte());
        a2.dimension = v1.readUnsignedByte();
        a2.worldType = WorldType.parseWorldType(a.readStringFromBuffer(16));
        if (a2.worldType == null) {
            a2.worldType = WorldType.DEFAULT;
        }
        a2.reducedDebugInfo = a.readBoolean();
    }

    public int getEntityId() {
        S01PacketJoinGame a;
        return a.maxPlayers;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S01PacketJoinGame a2;
        a.handleJoinGame(a2);
    }

    public S01PacketJoinGame() {
        S01PacketJoinGame a;
    }

    /*
     * WARNING - void declaration
     */
    public S01PacketJoinGame(int n, WorldSettings$GameType worldSettings$GameType, boolean bl, int n2, EnumDifficulty enumDifficulty, int n3, WorldType worldType, boolean bl2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        S01PacketJoinGame a8;
        S01PacketJoinGame s01PacketJoinGame = a8;
        S01PacketJoinGame s01PacketJoinGame2 = a8;
        S01PacketJoinGame s01PacketJoinGame3 = a8;
        S01PacketJoinGame s01PacketJoinGame4 = a8;
        s01PacketJoinGame4.maxPlayers = a7;
        s01PacketJoinGame4.entityId = a6;
        s01PacketJoinGame3.difficulty = a5;
        s01PacketJoinGame3.gameType = a4;
        s01PacketJoinGame2.dimension = a3;
        s01PacketJoinGame2.hardcoreMode = a2;
        s01PacketJoinGame.worldType = a;
        s01PacketJoinGame.reducedDebugInfo = bl2;
    }

    public int getDimension() {
        S01PacketJoinGame a;
        return a.dimension;
    }

    public WorldType getWorldType() {
        S01PacketJoinGame a;
        return a.worldType;
    }

    public EnumDifficulty getDifficulty() {
        S01PacketJoinGame a;
        return a.difficulty;
    }

    public boolean isReducedDebugInfo() {
        S01PacketJoinGame a;
        return a.hardcoreMode;
    }

    public int getMaxPlayers() {
        S01PacketJoinGame a;
        return a.entityId;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S01PacketJoinGame a2;
        S01PacketJoinGame s01PacketJoinGame = a2;
        a.writeInt(a2.maxPlayers);
        int a3 = s01PacketJoinGame.gameType.getID();
        if (s01PacketJoinGame.hardcoreMode) {
            a3 |= 8;
        }
        a.writeByte(a3);
        a.writeByte(a2.entityId);
        a.writeByte(a2.difficulty.getDifficultyId());
        a.writeByte(a2.dimension);
        a.writeString(a2.worldType.getWorldTypeName());
        a.writeBoolean(a2.reducedDebugInfo);
    }

    public WorldSettings$GameType getGameType() {
        S01PacketJoinGame a;
        return a.gameType;
    }
}

