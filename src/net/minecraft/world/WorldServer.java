/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.common.util.concurrent.ListenableFuture
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEventData;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityTracker;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.INpc;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.ScoreboardSaveData;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.village.VillageCollection;
import net.minecraft.village.VillageSiege;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.Explosion;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer$1;
import net.minecraft.world.WorldServer$ServerBlockEventList;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WorldServer
extends World
implements IThreadListener {
    public ChunkProviderServer theChunkProviderServer;
    public final VillageSiege villageSiege;
    private boolean disableLevelSaving;
    private final TreeSet pendingTickListEntriesTreeSet;
    private static final Logger logger;
    private final Map entitiesByUuid;
    private final PlayerManager thePlayerManager;
    private final EntityTracker theEntityTracker;
    private final MinecraftServer mcServer;
    private final Set pendingTickListEntriesHashSet;
    private static final List bonusChestContent;
    private WorldServer$ServerBlockEventList[] field_147490_S;
    private int updateEntityTick;
    private int blockEventCacheIndex;
    private final SpawnerAnimals mobSpawner;
    public boolean allPlayersSleeping;
    private final Teleporter worldTeleporter;
    private List pendingTickListEntriesThisTick;

    @Override
    public void setEntityState(Entity a, byte a2) {
        WorldServer a3;
        Entity entity = a;
        Entity entity2 = a;
        a3.getEntityTracker().func_151248_b(entity2, new S19PacketEntityStatus(entity2, a2));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public List getPendingBlockUpdates(Chunk a, boolean a2) {
        void a3;
        WorldServer a4;
        ChunkCoordIntPair chunkCoordIntPair = a.getChunkCoordIntPair();
        int a5 = (chunkCoordIntPair.chunkXPos << 4) - 2;
        int a6 = a5 + 16 + 2;
        int a7 = (chunkCoordIntPair.chunkZPos << 4) - 2;
        int n = a7 + 16 + 2;
        return a4.func_175712_a(new StructureBoundingBox(a5, 0, a7, a6, 256, (int)a3), a2);
    }

    @Override
    private void tick() {
        WorldServer a;
        WorldServer worldServer = a;
        worldServer.worldInfo.setSpawnY(0);
        worldServer.worldInfo.setDifficultyLocked(false);
        worldServer.worldInfo.setBorderWarningTime(0);
        worldServer.worldInfo.setThundering(false);
    }

    private boolean fireBlockEvent(BlockEventData a) {
        WorldServer a2;
        IBlockState a3 = a2.getBlockState(a.getPosition());
        if (a3.getBlock() == a.getBlock()) {
            return a3.getBlock().onBlockEventReceived(a2, a.getPosition(), a3, a.getEventID(), a.getEventParameter());
        }
        return false;
    }

    private boolean areAllPlayersAsleep() {
        WorldServer a;
        return a.mcServer.ar();
    }

    @Override
    public ListenableFuture addScheduledTask(Runnable a) {
        WorldServer a2;
        return a2.mcServer.a(a);
    }

    @Override
    public void updateAllPlayersSleepingFlag() throws AnvilConverterException {
        WorldServer a;
        WorldServer worldServer = a;
        worldServer.checkSessionLock();
        WorldServer worldServer2 = a;
        worldServer.worldInfo.getBorderCenterZ(worldServer2.getWorldBorder().getCenterX());
        worldServer2.worldInfo.setBorderDamagePerBlock(a.getWorldBorder().getResizeSpeed());
        worldServer.worldInfo.setBorderSafeZone(a.getWorldBorder().getDamageBuffer());
        worldServer.worldInfo.getBorderCenterX(a.getWorldBorder().getDamageAmount());
        worldServer.worldInfo.setBorderLerpTarget(a.getWorldBorder().maxZ());
        worldServer.worldInfo.setRainTime(a.getWorldBorder().getSize());
        worldServer.worldInfo.setCleanWeatherTime(a.getWorldBorder().getWarningDistance());
        worldServer.worldInfo.setBorderSize(a.getWorldBorder().maxX());
        worldServer.worldInfo.setBorderLerpTime(a.getWorldBorder().getTimeUntilTarget());
        WorldServer worldServer3 = a;
        worldServer.pendingTickListEntriesHashSet.saveWorldInfoWithPlayer(worldServer3.worldInfo, worldServer3.mcServer.ap().getHostPlayerData());
        worldServer.mapStorage.loadIdCounts();
    }

    public BlockPos adjustPosToNearbyEntity(BlockPos a) {
        BlockPos a2;
        WorldServer a3;
        WorldServer worldServer = a3;
        BlockPos blockPos = a2 = worldServer.getPrecipitationHeight(a);
        BlockPos blockPos2 = a2;
        AxisAlignedBB a4 = new AxisAlignedBB(blockPos2, new BlockPos(blockPos2.getY(), a3.getLastLightningBolt(), a2.getZ())).offset(3.0, 3.0, 3.0);
        List a5 = worldServer.getEntitiesWithinAABB(EntityLivingBase.class, a4, new WorldServer$1(a3));
        if (!a5.isEmpty()) {
            List list = a5;
            return ((EntityLivingBase)list.get(((Random)((Object)a3.entitiesByUuid)).nextInt(list.size()))).getPosition();
        }
        return a2;
    }

    public void wakeAllPlayers() {
        WorldServer a;
        a.disableLevelSaving = false;
        for (EntityPlayer a2 : a.unloadedEntityList) {
            if (!a2.canTriggerWalking()) continue;
            a2.wakeUpPlayer(false, false, true);
        }
        a.tick();
    }

    public void resetRainAndThunder() {
        WorldServer a;
        a.disableLevelSaving = false;
        if (!a.unloadedEntityList.isEmpty()) {
            int a2 = 0;
            int a3 = 0;
            for (EntityPlayer a4 : a.unloadedEntityList) {
                if (a4.isUser()) {
                    ++a2;
                    continue;
                }
                if (!a4.canTriggerWalking()) continue;
                ++a3;
            }
            a.disableLevelSaving = a3 > 0 && a3 >= a.unloadedEntityList.size() - a2;
        }
    }

    @Override
    public void setInitialSpawnLocation() {
        WorldServer a;
        WorldServer worldServer = a;
        boolean a2 = worldServer.isFindingSpawnPoint();
        super.calculateInitialSkylight();
        if (worldServer.theChunkProviderServer != a.rainingStrength) {
            a.mcServer.ap().sendPacketToAllPlayersInDimension(new S2BPacketChangeGameState(7, a.rainingStrength), a.provider.getAverageGroundLevel());
        }
        WorldServer worldServer2 = a;
        if (worldServer2.allPlayersSleeping != worldServer2.prevRainingStrength) {
            a.mcServer.ap().sendPacketToAllPlayersInDimension(new S2BPacketChangeGameState(8, a.prevRainingStrength), a.provider.getAverageGroundLevel());
        }
        if (a2 != a.isFindingSpawnPoint()) {
            WorldServer worldServer3;
            if (a2) {
                WorldServer worldServer4 = a;
                worldServer3 = worldServer4;
                worldServer4.mcServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(2, 0.0f));
            } else {
                WorldServer worldServer5 = a;
                worldServer3 = worldServer5;
                worldServer5.mcServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(1, 0.0f));
            }
            worldServer3.mcServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(7, a.rainingStrength));
            a.mcServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(8, a.prevRainingStrength));
        }
    }

    @Override
    private void initialize(WorldSettings a) {
        WorldServer worldServer;
        int a2;
        int a3;
        int a4;
        WorldServer a5;
        block6: {
            if (!a5.provider.isSkyColored()) {
                a5.worldInfo.setSpawn(BlockPos.ORIGIN.east(a5.provider.getDimensionId()));
                return;
            }
            if (a5.worldInfo.getTerrainType() == WorldType.LARGE_BIOMES) {
                a5.worldInfo.setSpawn(BlockPos.ORIGIN.east());
                return;
            }
            WorldServer worldServer2 = a5;
            worldServer2.updateEntityTick = 1;
            WorldChunkManager worldChunkManager = worldServer2.provider.getWorldChunkManager();
            List a6 = worldChunkManager.getBiomesToSpawnIn();
            Random a7 = new Random(a5.getSeed());
            BlockPos a8 = worldChunkManager.findBiomePosition(0, 0, 256, a6, a7);
            a4 = 0;
            a3 = worldServer2.provider.getDimensionId();
            a2 = 0;
            if (a8 != null) {
                BlockPos blockPos = a8;
                a4 = blockPos.getY();
                a2 = blockPos.getZ();
            } else {
                logger.warn("Unable to find spawn biome");
            }
            int a9 = 0;
            while (!a5.provider.canCoordinateBeSpawn(a4, a2)) {
                a4 += a7.nextInt(64) - a7.nextInt(64);
                a2 += a7.nextInt(64) - a7.nextInt(64);
                if (++a9 != 1000) continue;
                worldServer = a5;
                break block6;
            }
            worldServer = a5;
        }
        worldServer.worldInfo.setSpawn(new BlockPos(a4, a3, a2));
        a5.updateEntityTick = 0;
        if (a.isMapFeaturesEnabled()) {
            a5.<clinit>();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public Explosion newExplosion(Entity a, double a2, double a3, double a4, float a5, boolean a6, boolean a7) {
        void a8;
        WorldServer a9;
        Explosion explosion = new Explosion(a9, a, a2, a3, a4, a5, a6, a7);
        void v0 = a8;
        v0.func_180342_d();
        v0.doExplosionB(false);
        if (!a7) {
            a8.doExplosionA();
        }
        for (EntityPlayer a10 : a9.unloadedEntityList) {
            EntityPlayer entityPlayer;
            if (!(entityPlayer.getDistanceSq(a2, a3, a4) < 4096.0)) continue;
            ((EntityPlayerMP)a10).playerNetServerHandler.sendPacket(new S27PacketExplosion(a2, a3, a4, a5, a8.getAffectedBlockPositions(), (Vec3)a8.getPlayerKnockbackMap().get(a10)));
        }
        return a8;
    }

    @Override
    public void updateBlocks() {
        WorldServer worldServer;
        int a;
        int a2;
        WorldServer a3;
        block3: {
            block2: {
                if (a3.worldInfo.getBorderWarningTime() <= 0) {
                    a3.worldInfo.setBorderWarningDistance(a3.getSkylightSubtracted() + 1);
                }
                WorldServer worldServer2 = a3;
                a2 = worldServer2.worldInfo.getSaveVersion();
                a = worldServer2.worldInfo.getSpawnX();
                int a4 = 0;
                do {
                    if (a3.getGroundAboveSeaLevel(new BlockPos(a2, 0, a)).getMaterial() != Material.clay) break block2;
                    a2 += ((Random)((Object)a3.entitiesByUuid)).nextInt(8) - ((Random)((Object)a3.entitiesByUuid)).nextInt(8);
                    a += ((Random)((Object)a3.entitiesByUuid)).nextInt(8) - ((Random)((Object)a3.entitiesByUuid)).nextInt(8);
                } while (++a4 != 10000);
                worldServer = a3;
                break block3;
            }
            worldServer = a3;
        }
        worldServer.worldInfo.setSpawnZ(a2);
        a3.worldInfo.setSpawnX(a);
    }

    @Override
    public void updateEntities() {
        WorldServer a;
        if (a.villageSiege.unloadQueuedChunks()) {
            a.villageSiege.saveExtraData();
        }
    }

    public BiomeGenBase$SpawnListEntry getSpawnListEntryForTypeAt(EnumCreatureType a, BlockPos a2) {
        WorldServer a3;
        List a4 = a3.createChunkProvider().getPossibleCreatures(a, a2);
        if (a4 != null && !a4.isEmpty()) {
            return (BiomeGenBase$SpawnListEntry)WeightedRandom.getRandomItem((Random)((Object)a3.entitiesByUuid), a4);
        }
        return null;
    }

    @Override
    public boolean tickUpdates(boolean a) {
        WorldServer worldServer;
        NextTickListEntry a2;
        WorldServer a3;
        block10: {
            int a4;
            if (a3.worldInfo.getTerrainType() == WorldType.LARGE_BIOMES) {
                return false;
            }
            int a5 = a3.pendingTickListEntriesTreeSet.size();
            if (a5 != a3.pendingTickListEntriesHashSet.size()) {
                throw new IllegalStateException("TickNextTick list out of synch");
            }
            if (a5 > 1000) {
                a5 = 1000;
            }
            a3.theProfiler.endStartSection("cleaning");
            int n = a4 = 0;
            while (n < a5) {
                a2 = (NextTickListEntry)a3.pendingTickListEntriesTreeSet.first();
                if (!a && a2.scheduledTime > a3.worldInfo.getSeed()) {
                    worldServer = a3;
                    break block10;
                }
                a3.pendingTickListEntriesTreeSet.remove(a2);
                a3.pendingTickListEntriesHashSet.remove(a2);
                a3.pendingTickListEntriesThisTick.add(a2);
                n = ++a4;
            }
            worldServer = a3;
        }
        worldServer.theProfiler.<clinit>();
        WorldServer worldServer2 = a3;
        worldServer2.theProfiler.endStartSection("ticking");
        Iterator a6 = worldServer2.pendingTickListEntriesThisTick.iterator();
        while (a6.hasNext()) {
            int a7;
            a2 = (NextTickListEntry)a6.next();
            a6.remove();
            int n = a7 = 0;
            if (a3.isAreaLoaded(a2.position.add(-a7, -a7, -a7), a2.position.add(n, n, n))) {
                IBlockState a8 = a3.getBlockState(a2.position);
                if (a8.getBlock().getMaterial() == Material.clay || !Block.isEqualTo(a8.getBlock(), a2.getBlock())) continue;
                try {
                    WorldServer worldServer3 = a3;
                    a8.getBlock().updateTick(worldServer3, a2.position, a8, (Random)((Object)worldServer3.entitiesByUuid));
                    continue;
                }
                catch (Throwable a9) {
                    CrashReport a10 = CrashReport.makeCrashReport(a9, "Exception while ticking a block");
                    CrashReportCategory.addBlockInfo(a10.makeCategory("Block being ticked"), a2.position, a8);
                    throw new ReportedException(a10);
                }
            }
            a3.scheduleUpdate(a2.position, a2.getBlock(), 0);
        }
        WorldServer worldServer4 = a3;
        worldServer4.theProfiler.<clinit>();
        worldServer4.pendingTickListEntriesThisTick.clear();
        if (!worldServer4.pendingTickListEntriesTreeSet.isEmpty()) {
            return true;
        }
        return false;
    }

    public void resetUpdateEntityTick() {
        WorldServer a;
        a.pendingTickListEntriesHashSet.flush();
    }

    @Override
    public void onEntityAdded(Entity a) {
        WorldServer a2;
        WorldServer worldServer = a2;
        super.removePlayerEntityDangerously(a);
        worldServer.entitiesById.addKey(a.getPortalCooldown(), a);
        worldServer.entitiesByUuid.put(a.getUniqueID(), a);
        Entity[] a3 = a.getParts();
        if (a3 != null) {
            int a4;
            int n = a4 = 0;
            while (n < a3.length) {
                a2.entitiesById.addKey(a3[a4].getPortalCooldown(), a3[a4++]);
                n = a4;
            }
        }
    }

    public void saveAllChunks(boolean a, IProgressUpdate a2) throws AnvilConverterException {
        WorldServer a3;
        if (a3.villageSiege.unloadQueuedChunks()) {
            if (a2 != null) {
                a2.resetProgressAndMessage("Saving level");
            }
            a3.updateAllPlayersSleepingFlag();
            if (a2 != null) {
                a2.displayLoadingString("Saving chunks");
            }
            a3.villageSiege.saveChunks(a, a2);
            Iterator iterator = Lists.newArrayList((Iterable)a3.theChunkProviderServer.func_152380_a()).iterator();
            while (iterator.hasNext()) {
                Chunk a4 = (Chunk)iterator.next();
                if (a4 == null) continue;
                Chunk chunk = a4;
                if (a3.thePlayerManager.hasPlayerInstance(chunk.zPosition, chunk.queuedLightChecks)) continue;
                Chunk chunk2 = a4;
                a3.theChunkProviderServer.dropChunk(chunk2.zPosition, chunk2.queuedLightChecks);
            }
        }
    }

    @Override
    public void updateBlockTick(BlockPos a, Block a2, int a3, int a4) {
        WorldServer a5;
        NextTickListEntry a6 = new NextTickListEntry(a, a2);
        int a7 = 0;
        if (a5.findingSpawnPoint && a2.getMaterial() != Material.clay) {
            if (a2.isFullBlock()) {
                IBlockState a8;
                int n = a7 = 8;
                if (a5.isAreaLoaded(a6.position.add(-a7, -a7, -a7), a6.position.add(n, n, n)) && (a8 = a5.getBlockState(a6.position)).getBlock().getMaterial() != Material.clay && a8.getBlock() == a6.getBlock()) {
                    WorldServer worldServer = a5;
                    a8.getBlock().updateTick(worldServer, a6.position, a8, (Random)((Object)worldServer.entitiesByUuid));
                }
                return;
            }
            a3 = 1;
        }
        int n = a7;
        if (a5.isAreaLoaded(a.add(-a7, -a7, -a7), a.add(n, n, n))) {
            if (a2.getMaterial() != Material.clay) {
                a6.setScheduledTime((long)a3 + a5.worldInfo.getSeed());
                a6.setPriority(a4);
            }
            if (!a5.pendingTickListEntriesHashSet.contains(a6)) {
                a5.pendingTickListEntriesHashSet.add(a6);
                a5.pendingTickListEntriesTreeSet.add(a6);
            }
        }
    }

    public boolean canSpawnNPCs() {
        WorldServer a;
        if (a.disableLevelSaving && !a.scheduledUpdatesAreImmediate) {
            for (EntityPlayer a2 : a.unloadedEntityList) {
                if (!a2.isUser() && a2.isEntityInsideOpaqueBlock()) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public BlockPos getSpawnCoordinate() {
        WorldServer a;
        return a.provider.getSpawnCoordinate();
    }

    public boolean canCreatureTypeSpawnHere(EnumCreatureType a, BiomeGenBase$SpawnListEntry a2, BlockPos a3) {
        WorldServer a4;
        List a5 = a4.createChunkProvider().getPossibleCreatures(a, a3);
        if (a5 != null && !a5.isEmpty()) {
            return a5.contains(a2);
        }
        return false;
    }

    public void setDebugWorldSettings() {
        WorldServer a;
        if (a.unloadedEntityList.isEmpty()) {
            int n = a.blockEventCacheIndex;
            a.blockEventCacheIndex = n + 1;
            if (n >= 1200) {
                return;
            }
        } else {
            a.createBonusChest();
        }
        super.setActivePlayerChunksAndCheckLight();
    }

    public void createBonusChest() {
        a.blockEventCacheIndex = 0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public List func_175712_a(StructureBoundingBox a, boolean a) {
        a = null;
        v0 = a = 0;
        while (true) {
            block4: {
                if (v0 >= 2) break;
                if (a != 0) break block4;
                v1 = a.pendingTickListEntriesTreeSet.iterator();
                ** GOTO lbl16
            }
            a = a.pendingTickListEntriesThisTick.iterator();
            while (true) {
                v1 = a;
lbl16:
                // 2 sources

                if (!v1.hasNext()) break;
                a = (NextTickListEntry)a.next();
                a = a.position;
                if (a.getY() < a.maxY || a.getY() >= a.minX || a.getZ() < a.minZ || a.getZ() >= a.maxX) continue;
                if (a) {
                    a.pendingTickListEntriesHashSet.remove(a);
                    a.remove();
                }
                if (a == null) {
                    a = Lists.newArrayList();
                }
                a.add(a);
            }
            v0 = ++a;
        }
        return a;
    }

    public EntityTracker getEntityTracker() {
        WorldServer a;
        return a.theEntityTracker;
    }

    public Teleporter getDefaultTeleporter() {
        WorldServer a;
        return a.worldTeleporter;
    }

    /*
     * WARNING - void declaration
     */
    public WorldServer(MinecraftServer minecraftServer, ISaveHandler iSaveHandler, WorldInfo worldInfo, int n, Profiler profiler) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        WorldServer a6;
        WorldServer worldServer = a6;
        super((ISaveHandler)a5, (WorldInfo)a4, WorldProvider.getProviderForDimension((int)a3), (Profiler)a2, false);
        a6.pendingTickListEntriesHashSet = Sets.newHashSet();
        WorldServer worldServer2 = a6;
        worldServer2.pendingTickListEntriesTreeSet = new TreeSet();
        a6.entitiesByUuid = Maps.newHashMap();
        WorldServer worldServer3 = a6;
        worldServer.mobSpawner = new SpawnerAnimals();
        WorldServer worldServer4 = a6;
        worldServer.villageSiege = new VillageSiege(a6);
        WorldServer$ServerBlockEventList[] worldServer$ServerBlockEventListArray = new WorldServer$ServerBlockEventList[2];
        worldServer$ServerBlockEventListArray[0] = new WorldServer$ServerBlockEventList(null);
        worldServer$ServerBlockEventListArray[1] = new WorldServer$ServerBlockEventList(null);
        worldServer.field_147490_S = worldServer$ServerBlockEventListArray;
        WorldServer worldServer5 = a6;
        WorldServer worldServer6 = a6;
        worldServer6.pendingTickListEntriesThisTick = Lists.newArrayList();
        worldServer6.mcServer = a;
        WorldServer worldServer7 = a6;
        worldServer5.theEntityTracker = new EntityTracker(a6);
        WorldServer worldServer8 = a6;
        worldServer7.thePlayerManager = new PlayerManager(a6);
        worldServer5.provider.registerWorld(a6);
        worldServer5.villageSiege = worldServer5.createChunkProvider();
        WorldServer worldServer9 = a6;
        worldServer5.worldTeleporter = new Teleporter(a6);
        worldServer5.setInitialSpawnLocation();
        worldServer5.calculateInitialWeather();
        worldServer5.getWorldBorder().setSize(a.at());
    }

    public List getTileEntitiesIn(int a, int a2, int a3, int a4, int a5, int a6) {
        WorldServer a7;
        int a8;
        ArrayList a9 = Lists.newArrayList();
        int n = a8 = 0;
        while (n < a7.tickableTileEntities.size()) {
            TileEntity a10 = (TileEntity)a7.tickableTileEntities.get(a8);
            BlockPos a11 = a10.getPos();
            if (a11.getY() >= a && a11.getX() >= a2 && a11.getZ() >= a3 && a11.getY() < a4 && a11.getX() < a5 && a11.getZ() < a6) {
                a9.add(a10);
            }
            n = ++a8;
        }
        return a9;
    }

    @Override
    public int getRenderDistanceChunks() {
        WorldServer a;
        return a.mcServer.ap().getCurrentPlayerCount();
    }

    public void createSpawnPosition(WorldSettings a) {
        WorldServer a2;
        if (!a2.worldInfo.isDifficultyLocked()) {
            try {
                WorldServer worldServer = a2;
                worldServer.initialize(a);
                if (worldServer.worldInfo.getTerrainType() == WorldType.LARGE_BIOMES) {
                    a2.saveChunkData();
                }
                super.initialize(a);
            }
            catch (Throwable a3) {
                CrashReport a4 = CrashReport.makeCrashReport(a3, "Exception initializing level");
                try {
                    a2.addWorldInfoToCrashReport(a4);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                throw new ReportedException(a4);
            }
            a2.worldInfo.setHardcore(true);
        }
    }

    public void spawnParticle(EnumParticleTypes a, double a2, double a3, double a4, int a5, double a6, double a7, double a8, double a9, int ... a10) {
        WorldServer a11;
        a11.spawnParticle(a, false, a2, a3, a4, a5, a6, a7, a8, a9, a10);
    }

    private boolean canSpawnAnimals() {
        WorldServer a;
        return a.mcServer.r();
    }

    private void saveChunkData() {
        WorldServer a;
        WorldServer worldServer = a;
        worldServer.worldInfo.setRaining(false);
        worldServer.worldInfo.setAllowCommands(true);
        worldServer.worldInfo.setDifficultyLocked(false);
        worldServer.worldInfo.setThundering(false);
        worldServer.worldInfo.setThunderTime(1000000000);
        worldServer.worldInfo.setWorldTotalTime(6000L);
        worldServer.worldInfo.setGameType(WorldSettings$GameType.SPECTATOR);
        worldServer.worldInfo.setMapFeaturesEnabled(false);
        worldServer.worldInfo.setDifficulty(EnumDifficulty.PEACEFUL);
        worldServer.worldInfo.setServerInitialized(true);
        worldServer.getGameRules().setOrCreateGameRule("doDaylightCycle", "false");
    }

    @Override
    public World init() {
        WorldServer worldServer;
        WorldServer a;
        a.mapStorage = new MapStorage((ISaveHandler)((Object)a.pendingTickListEntriesHashSet));
        String a2 = VillageCollection.fileNameForProvider(a.provider);
        VillageCollection a3 = (VillageCollection)a.mapStorage.loadData(VillageCollection.class, a2);
        if (a3 == null) {
            VillageCollection villageCollection;
            WorldServer worldServer2 = a;
            WorldServer worldServer3 = a;
            villageCollection.setWorldsForAll(worldServer3);
            worldServer3.villageCollectionObj = villageCollection;
            WorldServer worldServer4 = a;
            worldServer = worldServer4;
            worldServer3.mapStorage.setData(a2, worldServer4.villageCollectionObj);
        } else {
            WorldServer worldServer5 = a;
            worldServer = worldServer5;
            worldServer5.villageCollectionObj = a3;
            worldServer5.villageCollectionObj(a);
        }
        worldServer.worldScoreboard = new ServerScoreboard(a.mcServer);
        ScoreboardSaveData a4 = (ScoreboardSaveData)a.mapStorage.loadData(ScoreboardSaveData.class, "scoreboard");
        if (a4 == null) {
            a4 = new ScoreboardSaveData();
            a.mapStorage.setData("scoreboard", a4);
        }
        a4.setScoreboard(a.worldScoreboard);
        ((ServerScoreboard)a.worldScoreboard).func_96547_a(a4);
        WorldServer worldServer6 = a;
        WorldServer worldServer7 = a;
        worldServer6.getWorldBorder().setCenter(worldServer7.worldInfo.getBorderSize(), a.worldInfo.getBorderLerpTarget());
        worldServer6.getWorldBorder().setDamageBuffer(a.worldInfo.getBorderCenterZ());
        worldServer7.getWorldBorder().setTransition(a.worldInfo.getBorderDamagePerBlock());
        worldServer6.getWorldBorder().setWarningDistance(a.worldInfo.getThunderTime());
        worldServer6.getWorldBorder().setWarningTime(a.worldInfo.getCleanWeatherTime());
        if (worldServer6.worldInfo.getWorldTotalTime() > 0L) {
            WorldServer worldServer8 = a;
            a.getWorldBorder().setTransition(worldServer8.worldInfo.getBorderSafeZone(), a.worldInfo.getBorderCenterX(), a.worldInfo.getWorldTotalTime());
            return worldServer8;
        }
        WorldServer worldServer9 = a;
        worldServer9.getWorldBorder().setDamageAmount(a.worldInfo.getBorderSafeZone());
        return worldServer9;
    }

    public Entity getEntityFromUuid(UUID a) {
        WorldServer a2;
        return (Entity)a2.entitiesByUuid.get(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void scheduleBlockUpdate(BlockPos a, Block a2, int a3, int a4) {
        WorldServer a5;
        void a6;
        NextTickListEntry nextTickListEntry = new NextTickListEntry(a, a2);
        a6.setPriority(a4);
        if (a2.getMaterial() != Material.clay) {
            a6.setScheduledTime((long)a3 + a5.worldInfo.getSeed());
        }
        if (!a5.pendingTickListEntriesHashSet.contains(a6)) {
            a5.pendingTickListEntriesHashSet.add(a6);
            a5.pendingTickListEntriesTreeSet.add(a6);
        }
    }

    @Override
    public boolean addWeatherEffect(Entity a) {
        WorldServer a2;
        if (super.addWeatherEffect(a)) {
            a2.mcServer.ap().sendToAllNear(a.lastTickPosX, a.motionY, a.posZ, 512.0, a2.provider.getAverageGroundLevel(), new S2CPacketSpawnGlobalEntity(a));
            return true;
        }
        return false;
    }

    public void spawnParticle(EnumParticleTypes a, boolean a2, double a3, double a4, double a5, int a6, double a7, double a8, double a9, double a10, int ... a11) {
        WorldServer a12;
        int a13;
        S2APacketParticles a14 = new S2APacketParticles(a, a2, (float)a3, (float)a4, (float)a5, (float)a7, (float)a8, (float)a9, (float)a10, a6, a11);
        int n = a13 = 0;
        while (n < a12.unloadedEntityList.size()) {
            EntityPlayerMP a15 = (EntityPlayerMP)a12.unloadedEntityList.get(a13);
            double a16 = a15.getPosition().distanceSq(a3, a4, a5);
            if (a16 <= 256.0 || a2 && a16 <= 65536.0) {
                a15.playerNetServerHandler.sendPacket(a14);
            }
            n = ++a13;
        }
    }

    @Override
    public boolean isBlockModifiable(EntityPlayer a, BlockPos a2) {
        WorldServer a3;
        if (!a3.mcServer.a(a3, a2, a) && a3.getWorldBorder().contains(a2)) {
            return true;
        }
        return false;
    }

    @Override
    public void onEntityRemoved(Entity a) {
        WorldServer a2;
        WorldServer worldServer = a2;
        super.onEntityAdded(a);
        worldServer.entitiesById.removeObject(a.getPortalCooldown());
        a2.entitiesByUuid.remove(a.getUniqueID());
        Entity[] a3 = a.getParts();
        if (a3 != null) {
            int a4;
            int n = a4 = 0;
            while (n < a3.length) {
                a2.entitiesById.removeObject(a3[a4++].getPortalCooldown());
                n = a4;
            }
        }
    }

    @Override
    public void scheduleUpdate(BlockPos a, Block a2, int a3) {
        WorldServer a4;
        a4.updateBlockTick(a, a2, a3, 0);
    }

    private void saveLevel() {
        WorldServer a;
        WorldServer worldServer = a;
        while (!worldServer.field_147490_S[a.updateEntityTick].isEmpty()) {
            WorldServer worldServer2 = a;
            int a2 = worldServer2.updateEntityTick;
            worldServer2.updateEntityTick ^= 1;
            for (BlockEventData a3 : worldServer2.field_147490_S[a2]) {
                if (!a.fireBlockEvent(a3)) continue;
                a.mcServer.ap().sendToAllNear(a3.getPosition().getY(), a3.getPosition().getX(), a3.getPosition().getZ(), 64.0, a.provider.getAverageGroundLevel(), new S24PacketBlockAction(a3.getPosition(), a3.getBlock(), a3.getEventID(), a3.getEventParameter()));
            }
            WorldServer worldServer3 = a;
            worldServer = worldServer3;
            worldServer3.field_147490_S[a2].clear();
        }
    }

    @Override
    public void addBlockEvent(BlockPos a, Block a2, int a3, int a4) {
        WorldServer a5;
        BlockEventData a6 = new BlockEventData(a, a2, a3, a4);
        WorldServer worldServer = a5;
        Iterator iterator = worldServer.field_147490_S[worldServer.updateEntityTick].iterator();
        while (iterator.hasNext()) {
            if (!((BlockEventData)iterator.next()).equals(a6)) continue;
            return;
        }
        WorldServer worldServer2 = a5;
        worldServer2.field_147490_S[worldServer2.updateEntityTick].add(a6);
    }

    public void sendQueuedBlockEvents() {
        WorldServer a;
        WorldServer worldServer = a;
        super.tick();
        if (worldServer.worldInfo.getTerrainType() == WorldType.LARGE_BIOMES) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.activeChunkSet.iterator();
            while (iterator2.hasNext()) {
                ChunkCoordIntPair a2 = (ChunkCoordIntPair)iterator.next();
                iterator2 = iterator;
                ChunkCoordIntPair chunkCoordIntPair = a2;
                a.getChunkFromChunkCoords(chunkCoordIntPair.chunkXPos, chunkCoordIntPair.chunkZPos).setTerrainPopulated(false);
            }
        } else {
            Iterator iterator;
            int a3 = 0;
            int a4 = 0;
            Iterator iterator3 = iterator = a.activeChunkSet.iterator();
            while (iterator3.hasNext()) {
                reference a2;
                ChunkCoordIntPair a7 = (ChunkCoordIntPair)iterator.next();
                int a8 = a7.chunkXPos * 16;
                int a9 = a7.chunkZPos * 16;
                WorldServer worldServer2 = a;
                WorldServer worldServer3 = a;
                worldServer3.theProfiler.endStartSection("getChunk");
                Chunk a10 = worldServer3.getChunkFromChunkCoords(a7.chunkXPos, a7.chunkZPos);
                worldServer2.playMoodSoundAndCheckLight(a8, a9, a10);
                worldServer2.theProfiler.startSection("tickChunk");
                a10.setTerrainPopulated(false);
                worldServer2.theProfiler.startSection("thunder");
                if (((Random)((Object)worldServer2.entitiesByUuid)).nextInt(100000) == 0 && a.isFindingSpawnPoint() && a.isRaining()) {
                    WorldServer worldServer4 = a;
                    worldServer4.logger = worldServer4.logger * 3 + 1013904223;
                    a2 = worldServer4.logger >> 2;
                    WorldServer worldServer5 = a;
                    BlockPos a5 = worldServer4.adjustPosToNearbyEntity(new BlockPos(a8 + (a2 & 0xF), 0, a9 + (a2 >> 8 & 0xF)));
                    if (worldServer4.isBlockPowered(a5)) {
                        WorldServer worldServer6 = a;
                        WorldServer worldServer7 = a;
                        worldServer7.addWeatherEffect(new EntityLightningBolt(worldServer7, a5.getY(), a5.getX(), a5.getZ()));
                    }
                }
                WorldServer worldServer8 = a;
                worldServer8.theProfiler.startSection("iceandsnow");
                if (((Random)((Object)worldServer8.entitiesByUuid)).nextInt(16) == 0) {
                    WorldServer worldServer9 = a;
                    worldServer9.logger = worldServer9.logger * 3 + 1013904223;
                    a2 = worldServer9.logger >> 2;
                    WorldServer worldServer10 = a;
                    BlockPos a5 = worldServer9.getPrecipitationHeight(new BlockPos(a8 + (a2 & 0xF), 0, a9 + (a2 >> 8 & 0xF)));
                    BlockPos a11 = a5.up();
                    if (worldServer9.canBlockSeeSky(a11)) {
                        a.setBlockState(a11, Blocks.dirt.getDefaultState());
                    }
                    if (a.isFindingSpawnPoint()) {
                        if (a.isBlockLoaded(a5, true)) {
                            a.setBlockState(a5, Blocks.nether_brick_fence.getDefaultState());
                        }
                    }
                    if (a.isFindingSpawnPoint() && a.getBiomeGenForCoords(a11).canSpawnLightningBolt()) {
                        a.getBlockState(a11).getBlock().fillWithRain(a, a11);
                    }
                }
                WorldServer worldServer11 = a;
                worldServer11.theProfiler.startSection("tickBlocks");
                int a6 = worldServer11.getGameRules().getInt("randomTickSpeed");
                if (a6 > 0) {
                    int n;
                    ExtendedBlockStorage[] extendedBlockStorageArray = a10.getBlockStorageArray();
                    int n2 = extendedBlockStorageArray.length;
                    int n3 = n = 0;
                    while (n3 < n2) {
                        ExtendedBlockStorage a12 = extendedBlockStorageArray[n];
                        if (a12 != null && a12.isEmpty()) {
                            int a13;
                            int n4 = a13 = 0;
                            while (n4 < a6) {
                                WorldServer worldServer12 = a;
                                worldServer12.logger = worldServer12.logger * 3 + 1013904223;
                                reference var14_17 = worldServer12.logger >> 2;
                                int a15 = var14_17 & 0xF;
                                int a16 = var14_17 >> 8 & 0xF;
                                ++a4;
                                int a17 = var14_17 >> 16 & 0xF;
                                IBlockState a18 = a12.get(a15, a17, a16);
                                Block a19 = a18.getBlock();
                                if (a19.isBlockNormalCube()) {
                                    WorldServer worldServer13 = a;
                                    ++a3;
                                    WorldServer worldServer14 = a;
                                    a19.randomDisplayTick(worldServer14, new BlockPos(a15 + a8, a17 + a12.getYLocation(), a16 + a9), a18, (Random)((Object)worldServer14.entitiesByUuid));
                                }
                                n4 = ++a13;
                            }
                        }
                        n3 = ++n;
                    }
                }
                a.theProfiler.<clinit>();
                iterator3 = iterator;
            }
        }
    }

    @Override
    public boolean isBlockTickPending(BlockPos a, Block a2) {
        WorldServer a3;
        NextTickListEntry a4 = new NextTickListEntry(a, a2);
        return a3.pendingTickListEntriesThisTick.contains(a4);
    }

    @Override
    public boolean isCallingFromMinecraftThread() {
        WorldServer a;
        return a.mcServer.l();
    }

    public PlayerManager getPlayerManager() {
        WorldServer a;
        return a.thePlayerManager;
    }

    @Override
    public void updateEntityWithOptionalForce(Entity a, boolean a2) {
        WorldServer a3;
        if (!a3.areAllPlayersAsleep() && (a instanceof EntityAnimal || a instanceof EntityWaterMob)) {
            a.preparePlayerToSpawn();
        }
        if (!a3.canSpawnAnimals() && a instanceof INpc) {
            a.preparePlayerToSpawn();
        }
        super.updateEntityWithOptionalForce(a, a2);
    }

    public void flush() {
        WorldServer a;
        WorldServer worldServer = a;
        super.updateAllPlayersSleepingFlag();
        if (worldServer.getWorldInfo().areCommandsAllowed() && a.getDifficulty() != EnumDifficulty.HARD) {
            a.getWorldInfo().setDifficulty(EnumDifficulty.HARD);
        }
        WorldServer worldServer2 = a;
        worldServer2.provider.getWorldChunkManager().cleanupCache();
        if (worldServer2.canSpawnNPCs()) {
            if (a.getGameRules().getBoolean("doDaylightCycle")) {
                long a2;
                WorldServer worldServer3 = a;
                long l = a2 = worldServer3.worldInfo.getLastTimePlayed() + 24000L;
                worldServer3.worldInfo.setWorldTotalTime(l - l % 24000L);
            }
            a.wakeAllPlayers();
        }
        WorldServer worldServer4 = a;
        worldServer4.theProfiler.endStartSection("mobSpawner");
        if (worldServer4.getGameRules().getBoolean("doMobSpawning") && a.worldInfo.getTerrainType() != WorldType.LARGE_BIOMES) {
            WorldServer worldServer5 = a;
            WorldServer worldServer6 = a;
            worldServer5.mobSpawner.findChunksForSpawning(worldServer6, worldServer5.isRemote, (boolean)a.worldTeleporter, worldServer6.worldInfo.getSeed() % 400L == 0L);
        }
        WorldServer worldServer7 = a;
        worldServer7.theProfiler.startSection("chunkSource");
        worldServer7.villageSiege.canSave();
        int a3 = a.calculateSkylightSubtracted(1.0f);
        if (a3 != a.getSeaLevel()) {
            a.setLastLightningBolt(a3);
        }
        WorldServer worldServer8 = a;
        worldServer8.worldInfo.setWorldTime(worldServer8.worldInfo.getSeed() + 1L);
        if (worldServer8.getGameRules().getBoolean("doDaylightCycle")) {
            WorldServer worldServer9 = a;
            worldServer9.worldInfo.setWorldTotalTime(worldServer9.worldInfo.getLastTimePlayed() + 1L);
        }
        a.theProfiler.startSection("tickPending");
        a.tickUpdates(false);
        WorldServer worldServer10 = a;
        worldServer10.theProfiler.startSection("tickBlocks");
        worldServer10.sendQueuedBlockEvents();
        worldServer10.theProfiler.startSection("chunkMap");
        worldServer10.thePlayerManager.<clinit>();
        worldServer10.theProfiler.startSection("village");
        worldServer10.villageCollectionObj.dropOldestVillagerPosition();
        worldServer10.villageSiege.tick();
        worldServer10.theProfiler.startSection("portalForcer");
        worldServer10.worldTeleporter.removeStalePortalLocations(a.getTotalWorldTime());
        worldServer10.theProfiler.<clinit>();
        worldServer10.saveLevel();
    }

    @Override
    public IChunkProvider createChunkProvider() {
        WorldServer a;
        WorldServer worldServer = a;
        IChunkLoader a2 = this.pendingTickListEntriesHashSet.getChunkLoader(worldServer.provider);
        WorldServer worldServer2 = a;
        WorldServer worldServer3 = a;
        this.theChunkProviderServer = new ChunkProviderServer(worldServer3, a2, worldServer3.provider.createChunkGenerator());
        return worldServer.theChunkProviderServer;
    }

    public MinecraftServer getMinecraftServer() {
        WorldServer a;
        return a.mcServer;
    }

    public static void updateWeather() {
        logger = LogManager.getLogger();
        Object[] objectArray = new WeightedRandomChestContent[10];
        objectArray[0] = new WeightedRandomChestContent(Items.golden_carrot, 0, 1, 3, 10);
        objectArray[1] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.dark_oak_fence), 0, 1, 3, 10);
        objectArray[2] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.mossy_cobblestone), 0, 1, 3, 10);
        objectArray[3] = new WeightedRandomChestContent(Items.ender_pearl, 0, 1, 1, 3);
        objectArray[4] = new WeightedRandomChestContent(Items.redstone, 0, 1, 1, 5);
        objectArray[5] = new WeightedRandomChestContent(Items.diamond_hoe, 0, 1, 1, 3);
        objectArray[6] = new WeightedRandomChestContent(Items.netherbrick, 0, 1, 1, 5);
        objectArray[7] = new WeightedRandomChestContent(Items.beef, 0, 2, 3, 5);
        objectArray[8] = new WeightedRandomChestContent(Items.record_chirp, 0, 2, 3, 3);
        objectArray[9] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.spruce_fence_gate), 0, 1, 3, 10);
        bonusChestContent = Lists.newArrayList((Object[])objectArray);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

