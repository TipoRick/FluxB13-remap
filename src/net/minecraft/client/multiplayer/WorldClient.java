/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.multiplayer;

import com.google.common.collect.Sets;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.multiplayer.WorldClient$1;
import net.minecraft.client.multiplayer.WorldClient$2;
import net.minecraft.client.multiplayer.WorldClient$3;
import net.minecraft.client.multiplayer.WorldClient$4;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EntityFirework$StarterFX;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.storage.SaveDataMemoryStorage;
import net.minecraft.world.storage.SaveHandlerMP;
import net.minecraft.world.storage.WorldInfo;
import today.flux.misc.Class2573;

public class WorldClient
extends World {
    private final Set entityList;
    private final Minecraft mc;
    private NetHandlerPlayClient sendQueue;
    private final Set entitySpawnQueue;
    private ChunkProviderClient clientChunkProvider;
    private final Set previousActiveChunkSet;
    private Class2573 class2573;

    @Override
    public void tick() {
        WorldClient a;
        a.sendQueue.getNetworkManager().closeChannel(new ChatComponentText("Quitting"));
    }

    @Override
    public IChunkProvider createChunkProvider() {
        WorldClient a;
        a.clientChunkProvider = new ChunkProviderClient(a);
        return a.clientChunkProvider;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void removeEntity(Entity entity) {
        void a;
        WorldClient a2;
        WorldClient worldClient = a2;
        super.onEntityAdded((Entity)a);
        boolean a3 = false;
        if (worldClient.entitySpawnQueue.contains(a)) {
            if (a.doesEntityNotTriggerPressurePlate()) {
                a2.previousActiveChunkSet.add(a);
                a3 = true;
                return;
            }
            a2.entitySpawnQueue.remove(a);
        }
    }

    @Override
    public Entity getEntityByID(int a) {
        WorldClient a2;
        if (a == a2.mc.thePlayer.getPortalCooldown()) {
            return a2.mc.thePlayer;
        }
        return super.getEntityByID(a);
    }

    @Override
    public void updateBlocks() {
        WorldClient a;
        WorldClient worldClient = this;
        super.tick();
        WorldClient worldClient2 = a;
        worldClient.entityList.retainAll(worldClient2.activeChunkSet);
        if (worldClient2.entityList.size() == a.activeChunkSet.size()) {
            a.entityList.clear();
        }
        int a2 = 0;
        for (ChunkCoordIntPair a3 : a.activeChunkSet) {
            if (a.entityList.contains(a3)) continue;
            ChunkCoordIntPair chunkCoordIntPair = a3;
            int a4 = chunkCoordIntPair.chunkXPos * 16;
            int a5 = chunkCoordIntPair.chunkZPos * 16;
            WorldClient worldClient3 = a;
            a.theProfiler.endStartSection("getChunk");
            Chunk a6 = worldClient3.getChunkFromChunkCoords(a3.chunkXPos, a3.chunkZPos);
            worldClient3.playMoodSoundAndCheckLight(a4, a5, a6);
            worldClient3.theProfiler.<clinit>();
            worldClient3.entityList.add(a3);
            if (++a2 < 10) continue;
            return;
        }
    }

    public void doPreChunk(int a, int a2, boolean a3) {
        WorldClient a4;
        boolean bl;
        if (a3) {
            bl = a3;
            a4.clientChunkProvider.loadChunk(a, a2);
        } else {
            a4.clientChunkProvider.unloadChunk(a, a2);
            bl = a3;
        }
        if (!bl) {
            a4.markBlockRangeForRenderUpdate(a * 16, 0, a2 * 16, a * 16 + 15, 256, a2 * 16 + 15);
        }
    }

    public static Set access$000(WorldClient a) {
        return a.previousActiveChunkSet;
    }

    @Override
    public void sendQuittingDisconnectingPacket() {
        int a;
        WorldClient a2;
        WorldClient worldClient = a2;
        super.updateAllPlayersSleepingFlag();
        worldClient.setTotalWorldTime(worldClient.getTotalWorldTime() + 1L);
        if (worldClient.getGameRules().getBoolean("doDaylightCycle")) {
            WorldClient worldClient2 = a2;
            worldClient2.setWorldTime(worldClient2.getWorldTime() + 1L);
        }
        a2.theProfiler.endStartSection("reEntryProcessing");
        int n = a = 0;
        while (true) {
            if (n >= 10 || a2.previousActiveChunkSet.isEmpty()) break;
            Entity a3 = (Entity)a2.previousActiveChunkSet.iterator().next();
            WorldClient worldClient3 = a2;
            worldClient3.previousActiveChunkSet.remove(a3);
            if (!worldClient3.playerEntities.contains(a3)) {
                a2.spawnEntityInWorld(a3);
            }
            n = ++a;
        }
        WorldClient worldClient4 = a2;
        worldClient4.theProfiler.startSection("chunkCache");
        worldClient4.clientChunkProvider.unloadQueuedChunks();
        WorldClient worldClient5 = a2;
        worldClient5.theProfiler.startSection("blocks");
        worldClient5.updateBlocks();
        worldClient5.theProfiler.<clinit>();
    }

    /*
     * WARNING - void declaration
     */
    public boolean invalidateRegionAndSetBlock(BlockPos a, IBlockState a2) {
        void a3;
        WorldClient a4;
        BlockPos blockPos = a;
        int a5 = blockPos.getY();
        int a6 = blockPos.getX();
        int n = blockPos.getZ();
        WorldClient worldClient = a4;
        int n2 = a5;
        worldClient.invalidateBlockReceiveRegion(n2, a6, (int)a3, n2, a6, (int)a3);
        return super.setBlockState(a, a2, 3);
    }

    @Override
    public void onEntityAdded(Entity a) {
        WorldClient a2;
        WorldClient worldClient = a2;
        super.removePlayerEntityDangerously(a);
        if (worldClient.previousActiveChunkSet.contains(a)) {
            a2.previousActiveChunkSet.remove(a);
        }
    }

    @Override
    public void updateWeather() {
        int a;
        int a2;
        Entity a3;
        WorldClient a4;
        WorldClient worldClient = a4;
        worldClient.playerEntities.removeAll(worldClient.tileEntitiesToBeRemoved);
        int a5 = 0;
        int n = a5;
        while (n < a4.tileEntitiesToBeRemoved.size()) {
            a3 = (Entity)a4.tileEntitiesToBeRemoved.get(a5);
            a2 = a3.fireResistance;
            a = a3.chunkCoordX;
            if (a3.forceSpawn) {
                if (a4.isChunkLoaded(a2, a, true)) {
                    a4.getChunkFromChunkCoords(a2, a).removeEntity(a3);
                }
            }
            n = ++a5;
        }
        int n2 = a5 = 0;
        while (n2 < a4.tileEntitiesToBeRemoved.size()) {
            WorldClient worldClient2 = a4;
            worldClient2.removeEntity((Entity)worldClient2.tileEntitiesToBeRemoved.get(a5++));
            n2 = a5;
        }
        a4.tileEntitiesToBeRemoved.clear();
        int n3 = a5 = 0;
        while (n3 < a4.playerEntities.size()) {
            block12: {
                block11: {
                    a3 = (Entity)a4.playerEntities.get(a5);
                    if (a3.riddenByEntity == null) break block11;
                    if (!a3.riddenByEntity.addedToChunk && a3.riddenByEntity.ridingEntity == a3) break block12;
                    a3.riddenByEntity.ridingEntity = null;
                    a3.riddenByEntity = null;
                }
                if (a3.addedToChunk) {
                    Entity entity = a3;
                    a2 = entity.fireResistance;
                    a = entity.chunkCoordX;
                    if (entity.forceSpawn) {
                        if (a4.isChunkLoaded(a2, a, true)) {
                            a4.getChunkFromChunkCoords(a2, a).removeEntity(a3);
                        }
                    }
                    a4.playerEntities.remove(a5);
                    --a5;
                    a4.removeEntity(a3);
                }
            }
            n3 = ++a5;
        }
    }

    public Entity removeEntityFromWorld(int a) {
        WorldClient a2;
        Entity a3 = (Entity)a2.entitiesById.removeObject(a);
        if (a3 != null) {
            a2.entitySpawnQueue.remove(a3);
            a2.onEntityRemoved(a3);
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public CrashReportCategory addWorldInfoToCrashReport(CrashReport a) {
        void a2;
        WorldClient a3;
        CrashReportCategory crashReportCategory = super.addWorldInfoToCrashReport(a);
        void v0 = a2;
        void v1 = a2;
        v1.addCrashSectionCallable("Forced entities", new WorldClient$2(a3));
        v1.addCrashSectionCallable("Retry entities", new WorldClient$1(a3));
        v0.addCrashSectionCallable("Server brand", new WorldClient$3(a3));
        v0.addCrashSectionCallable("Server type", new WorldClient$4(a3));
        return v0;
    }

    public WorldClient(NetHandlerPlayClient a, WorldSettings a2, int a3, EnumDifficulty a4, Profiler a5) {
        WorldClient a6;
        WorldClient worldClient = a6;
        WorldClient worldClient2 = a6;
        super(new SaveHandlerMP(), new WorldInfo(a2, "MpServer"), WorldProvider.getProviderForDimension(a3), a5, true);
        worldClient2.entitySpawnQueue = Sets.newHashSet();
        a6.previousActiveChunkSet = Sets.newHashSet();
        a6.mc = Minecraft.getMinecraft();
        a6.entityList = Sets.newHashSet();
        WorldClient worldClient3 = a6;
        a6.class2573 = new Class2573(0, 0, 0, 3);
        worldClient.sendQueue = a;
        a6.getWorldInfo().setDifficulty(a4);
        worldClient.provider.registerWorld(a6);
        WorldClient worldClient4 = a6;
        worldClient.markBlockForUpdate(new BlockPos(8, 64, 8));
        worldClient.chunkProvider = worldClient.createChunkProvider();
        WorldClient worldClient5 = a6;
        worldClient.mapStorage = new SaveDataMemoryStorage();
        worldClient.setInitialSpawnLocation();
        worldClient.calculateInitialWeather();
    }

    public void setWorldScoreboard(Scoreboard a) {
        a.worldScoreboard = a;
    }

    @Override
    public boolean spawnEntityInWorld(Entity a) {
        WorldClient a2;
        WorldClient worldClient = a2;
        boolean a3 = super.spawnEntityInWorld(a);
        worldClient.entitySpawnQueue.add(a);
        if (!a3) {
            a2.previousActiveChunkSet.add(a);
            return a3;
        }
        if (a instanceof EntityMinecart) {
            a2.mc.getSoundHandler().stopSound(new MovingSoundMinecart((EntityMinecart)a));
        }
        return a3;
    }

    public void removeAllEntities() {
    }

    /*
     * WARNING - void declaration
     */
    public void doVoidFogParticles(int a, int a2, int a3) {
        int a4;
        WorldClient a5;
        int a6 = 16;
        Random a7 = new Random();
        WorldClient worldClient = a5;
        ItemStack a8 = worldClient.mc.thePlayer.getHeldItem();
        boolean a9 = worldClient.mc.playerController.getCurrentGameType() == WorldSettings$GameType.SURVIVAL && a8 != null && Block.getBlockFromItem(a8.getItem()) == Blocks.cake;
        Class2573 a10 = a5.class2573;
        int n = a4 = 0;
        while (true) {
            void a11;
            void a12;
            if (n >= 1000) break;
            int a13 = a + a5.rand.nextInt(a6) - a5.rand.nextInt(a6);
            int a14 = a2 + a5.rand.nextInt(a6) - a5.rand.nextInt(a6);
            int n2 = a3 + a5.rand.nextInt(a6) - a5.rand.nextInt(a6);
            Class2573 class2573 = a10;
            class2573.method2947(a13, a14, (int)a12);
            IBlockState iBlockState = a5.getBlockState(class2573);
            a11.getBlock().randomTick(a5, a10, (IBlockState)a11, a7);
            if (a9 && a11.getBlock() == Blocks.cake) {
                a5.spawnParticle(EnumParticleTypes.WATER_DROP, (float)a13 + 0.5f, (double)((float)a14 + 0.5f), (double)((float)a12 + 0.5f), 0.0, 0.0, 0.0, new int[0]);
            }
            n = ++a4;
        }
    }

    public void invalidateBlockReceiveRegion(int a, int a2, int a3, int a4, int a5, int a6) {
    }

    @Override
    public void setWorldTime(long a) {
        WorldClient worldClient;
        WorldClient a2;
        if (a < 0L) {
            a = -a;
            WorldClient worldClient2 = a2;
            worldClient = worldClient2;
            worldClient2.getGameRules().setOrCreateGameRule("doDaylightCycle", "false");
        } else {
            WorldClient worldClient3 = a2;
            worldClient = worldClient3;
            worldClient3.getGameRules().setOrCreateGameRule("doDaylightCycle", "true");
        }
        super.setWorldTime(a);
    }

    @Override
    public int getRenderDistanceChunks() {
        WorldClient a;
        return a.mc.gameSettings.intValue10;
    }

    public static Minecraft access$200(WorldClient a) {
        return a.mc;
    }

    public void playSoundAtPos(BlockPos a, String a2, float a3, float a4, boolean a5) {
        WorldClient a6;
        a6.playSound((double)a.getY() + 0.5, (double)a.getX() + 0.5, (double)a.getZ() + 0.5, a2, a3, a4, a5);
    }

    public static Set access$100(WorldClient a) {
        return a.entitySpawnQueue;
    }

    @Override
    public void playSound(double a, double a2, double a3, String a4, float a5, float a6, boolean a7) {
        WorldClient a8;
        double a9 = a8.mc.getRenderViewEntity().getDistanceSq(a, a2, a3);
        PositionedSoundRecord a10 = new PositionedSoundRecord(new ResourceLocation(a4), a5, a6, (float)a, (float)a2, (float)a3);
        if (a7 && a9 > 100.0) {
            double a11 = Math.sqrt(a9) / 40.0;
            a8.mc.getSoundHandler().playDelayedSound(a10, (int)(a11 * 20.0));
            return;
        }
        a8.mc.getSoundHandler().stopSound(a10);
    }

    public void addEntityToWorld(int a, Entity a2) {
        WorldClient a3;
        Entity a4 = a3.getEntityByID(a);
        if (a4 != null) {
            a3.onEntityRemoved(a4);
        }
        WorldClient worldClient = a3;
        Entity entity = a2;
        worldClient.entitySpawnQueue.add(a2);
        entity.setEntityId(a);
        if (!worldClient.spawnEntityInWorld(entity)) {
            a3.previousActiveChunkSet.add(a2);
        }
        a3.entitiesById.addKey(a, a2);
    }

    @Override
    public void makeFireworks(double a, double a2, double a3, double a4, double a5, double a6, NBTTagCompound a7) {
        WorldClient a8;
        a8.mc.effectRenderer.moveToAlphaLayer(new EntityFirework$StarterFX(a8, a, a2, a3, a4, a5, a6, a8.mc.effectRenderer, a7));
    }

    @Override
    public void onEntityRemoved(Entity a) {
        WorldClient a2;
        WorldClient worldClient = a2;
        super.removeEntity(a);
        worldClient.entitySpawnQueue.remove(a);
    }
}

