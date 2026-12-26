/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.server.management;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;

public class PlayerManager$PlayerInstance {
    private final ChunkCoordIntPair chunkCoords;
    private short[] locationOfBlockChange;
    private int numBlocksToUpdate;
    private final List playersWatchingChunk;
    public final PlayerManager field_73265_a;
    private long previousWorldTime;
    private int flagsYAreasToUpdate;

    public void addPlayer(EntityPlayerMP a) {
        PlayerManager$PlayerInstance a2;
        if (a2.playersWatchingChunk.contains(a)) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a;
            objectArray[1] = a2.chunkCoords.chunkXPos;
            objectArray[2] = a2.chunkCoords.chunkZPos;
            PlayerManager.access$000().debug("Failed to add player. {} already is in chunk {}, {}", objectArray);
            return;
        }
        if (a2.playersWatchingChunk.isEmpty()) {
            a2.previousWorldTime = PlayerManager.access$100(a2.field_73265_a).getTotalWorldTime();
        }
        a2.playersWatchingChunk.add(a);
        a.loadedChunks.add(a2.chunkCoords);
    }

    public void flagChunkForUpdate(int a, int a2, int a3) {
        PlayerManager$PlayerInstance a4;
        if (a4.numBlocksToUpdate == 0) {
            PlayerManager.access$400(a4.field_73265_a).add(a4);
        }
        PlayerManager$PlayerInstance playerManager$PlayerInstance = a4;
        playerManager$PlayerInstance.flagsYAreasToUpdate |= 1 << (a2 >> 4);
        if (playerManager$PlayerInstance.numBlocksToUpdate < 64) {
            int a5;
            short a6 = (short)(a << 12 | a3 << 8 | a2);
            int n = a5 = 0;
            while (n < a4.numBlocksToUpdate) {
                if (a4.locationOfBlockChange[a5] == a6) {
                    return;
                }
                n = ++a5;
            }
            int n2 = a4.numBlocksToUpdate;
            a4.numBlocksToUpdate = n2 + 1;
            a4.locationOfBlockChange[n2] = a6;
        }
    }

    public static List access$600(PlayerManager$PlayerInstance a) {
        return a.playersWatchingChunk;
    }

    public void removePlayer(EntityPlayerMP a) {
        PlayerManager$PlayerInstance a2;
        if (a2.playersWatchingChunk.contains(a)) {
            Chunk a3 = PlayerManager.access$100(a2.field_73265_a).getChunkFromChunkCoords(a2.chunkCoords.chunkXPos, a2.chunkCoords.chunkZPos);
            if (a3.isLoaded()) {
                a.playerNetServerHandler.sendPacket(new S21PacketChunkData(a3, true, 0));
            }
            PlayerManager$PlayerInstance playerManager$PlayerInstance = a2;
            playerManager$PlayerInstance.playersWatchingChunk.remove(a);
            a.loadedChunks.remove(a2.chunkCoords);
            if (playerManager$PlayerInstance.playersWatchingChunk.isEmpty()) {
                PlayerManager$PlayerInstance playerManager$PlayerInstance2 = a2;
                long a4 = (long)playerManager$PlayerInstance2.chunkCoords.chunkXPos + Integer.MAX_VALUE | (long)a2.chunkCoords.chunkZPos + Integer.MAX_VALUE << 32;
                playerManager$PlayerInstance2.increaseInhabitedTime(a3);
                PlayerManager$PlayerInstance playerManager$PlayerInstance3 = a2;
                PlayerManager.access$200(playerManager$PlayerInstance2.field_73265_a).getValueByKey(a4);
                PlayerManager.access$300(a2.field_73265_a).remove(playerManager$PlayerInstance3);
                if (playerManager$PlayerInstance3.numBlocksToUpdate > 0) {
                    PlayerManager.access$400(a2.field_73265_a).remove(a2);
                }
                a2.field_73265_a.getWorldServer().theChunkProviderServer.dropChunk(a2.chunkCoords.chunkXPos, a2.chunkCoords.chunkZPos);
            }
        }
    }

    public static ChunkCoordIntPair access$500(PlayerManager$PlayerInstance a) {
        return a.chunkCoords;
    }

    public void processChunk() {
        PlayerManager$PlayerInstance a;
        if (a.numBlocksToUpdate != 0) {
            if (a.numBlocksToUpdate == 1) {
                PlayerManager$PlayerInstance playerManager$PlayerInstance = a;
                PlayerManager$PlayerInstance playerManager$PlayerInstance2 = a;
                int a2 = (playerManager$PlayerInstance.locationOfBlockChange[0] >> 12 & 0xF) + playerManager$PlayerInstance2.chunkCoords.chunkXPos * 16;
                int a3 = playerManager$PlayerInstance.locationOfBlockChange[0] & 0xFF;
                int a4 = (playerManager$PlayerInstance2.locationOfBlockChange[0] >> 8 & 0xF) + a.chunkCoords.chunkZPos * 16;
                BlockPos a5 = new BlockPos(a2, a3, a4);
                PlayerManager$PlayerInstance playerManager$PlayerInstance3 = a;
                playerManager$PlayerInstance.sendToAllPlayersWatchingChunk(new S23PacketBlockChange(PlayerManager.access$100(a.field_73265_a), a5));
                if (PlayerManager.access$100(playerManager$PlayerInstance.field_73265_a).getBlockState(a5).getBlock().hasTileEntity()) {
                    PlayerManager$PlayerInstance playerManager$PlayerInstance4 = a;
                    playerManager$PlayerInstance4.sendTileToAllPlayersWatchingChunk(PlayerManager.access$100(playerManager$PlayerInstance4.field_73265_a).getTileEntity(a5));
                }
            } else if (a.numBlocksToUpdate == 64) {
                int a6;
                PlayerManager$PlayerInstance playerManager$PlayerInstance = a;
                int a7 = playerManager$PlayerInstance.chunkCoords.chunkXPos * 16;
                int a8 = playerManager$PlayerInstance.chunkCoords.chunkZPos * 16;
                PlayerManager$PlayerInstance playerManager$PlayerInstance5 = a;
                PlayerManager$PlayerInstance playerManager$PlayerInstance6 = a;
                playerManager$PlayerInstance6.sendToAllPlayersWatchingChunk(new S21PacketChunkData(PlayerManager.access$100(playerManager$PlayerInstance6.field_73265_a).getChunkFromChunkCoords(a.chunkCoords.chunkXPos, a.chunkCoords.chunkZPos), false, a.flagsYAreasToUpdate));
                int n = a6 = 0;
                while (true) {
                    if (n < 16) {
                        if ((a.flagsYAreasToUpdate & 1 << a6) != 0) {
                            int a9;
                            int a10 = a6 << 4;
                            int n2 = a7;
                            List a11 = PlayerManager.access$100(a.field_73265_a).getTileEntitiesIn(n2, a10, a8, n2 + 16, a10 + 16, a8 + 16);
                            int n3 = a9 = 0;
                            while (n3 < a11.size()) {
                                a.sendTileToAllPlayersWatchingChunk((TileEntity)a11.get(a9++));
                                n3 = a9;
                            }
                        }
                        n = ++a6;
                        continue;
                    }
                    break;
                }
            } else {
                int a12;
                PlayerManager$PlayerInstance playerManager$PlayerInstance = a;
                a.sendToAllPlayersWatchingChunk(new S22PacketMultiBlockChange(playerManager$PlayerInstance.numBlocksToUpdate, playerManager$PlayerInstance.locationOfBlockChange, PlayerManager.access$100(a.field_73265_a).getChunkFromChunkCoords(a.chunkCoords.chunkXPos, a.chunkCoords.chunkZPos)));
                int n = a12 = 0;
                while (n < a.numBlocksToUpdate) {
                    PlayerManager$PlayerInstance playerManager$PlayerInstance7 = a;
                    PlayerManager$PlayerInstance playerManager$PlayerInstance8 = a;
                    int a13 = (playerManager$PlayerInstance7.locationOfBlockChange[a12] >> 12 & 0xF) + playerManager$PlayerInstance8.chunkCoords.chunkXPos * 16;
                    int a14 = playerManager$PlayerInstance7.locationOfBlockChange[a12] & 0xFF;
                    int a15 = (playerManager$PlayerInstance8.locationOfBlockChange[a12] >> 8 & 0xF) + a.chunkCoords.chunkZPos * 16;
                    BlockPos a16 = new BlockPos(a13, a14, a15);
                    if (PlayerManager.access$100(playerManager$PlayerInstance7.field_73265_a).getBlockState(a16).getBlock().hasTileEntity()) {
                        PlayerManager$PlayerInstance playerManager$PlayerInstance9 = a;
                        playerManager$PlayerInstance9.sendTileToAllPlayersWatchingChunk(PlayerManager.access$100(playerManager$PlayerInstance9.field_73265_a).getTileEntity(a16));
                    }
                    n = ++a12;
                }
            }
            a.numBlocksToUpdate = 0;
            a.flagsYAreasToUpdate = 0;
        }
    }

    public void onUpdate() {
        PlayerManager$PlayerInstance a;
        PlayerManager$PlayerInstance playerManager$PlayerInstance = a;
        playerManager$PlayerInstance.increaseInhabitedTime(PlayerManager.access$100(this.field_73265_a).getChunkFromChunkCoords(this.chunkCoords.chunkXPos, playerManager$PlayerInstance.chunkCoords.chunkZPos));
    }

    public void sendToAllPlayersWatchingChunk(Packet a) {
        PlayerManager$PlayerInstance a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.playersWatchingChunk.size()) {
            EntityPlayerMP a4 = (EntityPlayerMP)a2.playersWatchingChunk.get(a3);
            if (!a4.loadedChunks.contains(a2.chunkCoords)) {
                a4.playerNetServerHandler.sendPacket(a);
            }
            n = ++a3;
        }
    }

    private void sendTileToAllPlayersWatchingChunk(TileEntity a) {
        Packet a2;
        if (a != null && (a2 = a.getDescriptionPacket()) != null) {
            PlayerManager$PlayerInstance a3;
            a3.sendToAllPlayersWatchingChunk(a2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public PlayerManager$PlayerInstance(PlayerManager playerManager, int n, int n2) {
        void a;
        void a2;
        void a3;
        PlayerManager$PlayerInstance a4;
        PlayerManager$PlayerInstance playerManager$PlayerInstance = a4;
        a4.field_73265_a = a3;
        playerManager$PlayerInstance.playersWatchingChunk = Lists.newArrayList();
        playerManager$PlayerInstance.locationOfBlockChange = new short[64];
        PlayerManager$PlayerInstance playerManager$PlayerInstance2 = a4;
        playerManager$PlayerInstance.chunkCoords = new ChunkCoordIntPair((int)a2, (int)a);
        playerManager.getWorldServer().theChunkProviderServer.provideChunk((int)a2, (int)a);
    }

    /*
     * WARNING - void declaration
     */
    private void increaseInhabitedTime(Chunk chunk) {
        PlayerManager$PlayerInstance a;
        void a2;
        void v0 = a2;
        v0.setLastSaveTime(v0.getInhabitedTime() + PlayerManager.access$100(a.field_73265_a).getTotalWorldTime() - a.previousWorldTime);
        this.previousWorldTime = PlayerManager.access$100(this.field_73265_a).getTotalWorldTime();
    }
}

