/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Queues
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$AxisDirection;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.Chunk$1;
import net.minecraft.world.chunk.Chunk$2;
import net.minecraft.world.chunk.Chunk$3;
import net.minecraft.world.chunk.Chunk$EnumCreateEntityType;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.ChunkProviderDebug;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Chunk {
    private int xPosition;
    private final ClassInheritanceMultiMap[] entityLists;
    private boolean isChunkLoaded;
    private static final Logger logger = LogManager.getLogger();
    public final int zPosition;
    private final ExtendedBlockStorage[] storageArrays;
    private final byte[] blockBiomeArray;
    private long lastSaveTime;
    private boolean isGapLightingUpdated;
    private int heightMapMinimum;
    private boolean isTerrainPopulated;
    private final boolean[] updateSkylightColumns;
    private boolean isLightPopulated;
    private final int[] precipitationHeightMap;
    private boolean field_150815_m;
    private boolean isModified;
    private boolean hasEntities;
    private ConcurrentLinkedQueue tileEntityPosQueue;
    public final int queuedLightChecks;
    private final Map chunkTileEntityMap;
    private final World worldObj;
    private long inhabitedTime;
    private final int[] heightMap;

    public boolean needsSaving(boolean a) {
        Chunk a2;
        if (a ? a2.isChunkLoaded && a2.worldObj.getTotalWorldTime() != a2.inhabitedTime || a2.isModified : a2.isChunkLoaded && a2.worldObj.getTotalWorldTime() >= a2.inhabitedTime + 600L) {
            return true;
        }
        return a2.isModified;
    }

    private void generateHeightMap() {
        Chunk a;
        int a2;
        int n = a2 = 0;
        while (n < a.updateSkylightColumns.length) {
            a.updateSkylightColumns[a2++] = true;
            n = a2;
        }
        a.recheckGaps(false);
    }

    public void removeTileEntity(BlockPos a) {
        TileEntity a2;
        Chunk a3;
        if (a3.field_150815_m && (a2 = (TileEntity)a3.chunkTileEntityMap.remove(a)) != null) {
            a2.invalidate();
        }
    }

    public void removeEntityAtIndex(Entity a, int a2) {
        Chunk a3;
        if (a2 < 0) {
            a2 = 0;
        }
        if (a2 >= a3.entityLists.length) {
            a2 = a3.entityLists.length - 1;
        }
        a3.entityLists[a2].remove(a);
    }

    public boolean isEmpty() {
        return false;
    }

    public int getTopFilledSegment() {
        Chunk a;
        int a2;
        int n = a2 = a.storageArrays.length - 1;
        while (n >= 0) {
            if (a.storageArrays[a2] != null) {
                return a.storageArrays[a2].getYLocation();
            }
            n = --a2;
        }
        return 0;
    }

    private void updateSkylightNeighborHeight(int a, int a2, int a3, int a4) {
        if (a4 > a3) {
            Chunk a5;
            if (a5.worldObj.isAreaLoaded(new BlockPos(a, 0, a2), 16)) {
                int a6;
                int n = a6 = a3;
                while (n < a4) {
                    a5.worldObj.checkLightFor(EnumSkyBlock.SKY, new BlockPos(a, a6++, a2));
                    n = a6;
                }
                a5.isModified = true;
            }
        }
    }

    private void recheckGaps(boolean a) {
        Chunk a2;
        Chunk chunk = a2;
        chunk.worldObj.theProfiler.endStartSection("recheckGaps");
        if (chunk.worldObj.isAreaLoaded(new BlockPos(a2.zPosition * 16 + 8, 0, a2.queuedLightChecks * 16 + 8), 16)) {
            int a3;
            int n = a3 = 0;
            while (true) {
                int a4;
                if (n >= 16) break;
                int n2 = a4 = 0;
                while (true) {
                    if (n2 >= 16) break;
                    if (a2.updateSkylightColumns[a3 + a4 * 16]) {
                        EnumFacing a5;
                        Object a6;
                        Iterator iterator;
                        Chunk chunk2 = a2;
                        Chunk chunk3 = a2;
                        chunk3.updateSkylightColumns[a3 + a4 * 16] = false;
                        int a7 = chunk2.getHeightValue(a3, a4);
                        int a8 = chunk3.zPosition * 16 + a3;
                        int a9 = chunk2.queuedLightChecks * 16 + a4;
                        int a10 = Integer.MAX_VALUE;
                        Iterator iterator2 = iterator = EnumFacing$Plane.VERTICAL.iterator();
                        while (iterator2.hasNext()) {
                            a6 = iterator.next();
                            a5 = (EnumFacing)a6;
                            a10 = Math.min(a10, a2.worldObj.getChunksLowestHorizon(a8 + a5.getHorizontalIndex(), a9 + a5.getFrontOffsetZ()));
                            iterator2 = iterator;
                        }
                        a2.relightBlock(a8, a9, a10);
                        Iterator iterator3 = iterator = EnumFacing$Plane.VERTICAL.iterator();
                        while (iterator3.hasNext()) {
                            a6 = iterator.next();
                            a5 = (EnumFacing)a6;
                            iterator3 = iterator;
                            a2.relightBlock(a8 + a5.getHorizontalIndex(), a9 + a5.getFrontOffsetZ(), a7);
                        }
                        if (a) {
                            a2.worldObj.theProfiler.<clinit>();
                            return;
                        }
                    }
                    n2 = ++a4;
                }
                n = ++a3;
            }
            a2.hasEntities = false;
        }
        a2.worldObj.theProfiler.<clinit>();
    }

    /*
     * Unable to fully structure code
     */
    public void generateSkylightMap() {
        a = new BlockPos(a.zPosition << 4, 0, a.queuedLightChecks << 4);
        v0 = a = 0;
        while (true) {
            if (v0 >= 8) break;
            if (a.heightMapMinimum >= 4096) {
                return;
            }
            v1 = a;
            a = v1.heightMapMinimum % 16;
            a = v1.heightMapMinimum / 16 % 16;
            a = v1.heightMapMinimum / 256;
            ++v1.heightMapMinimum;
            v2 = a = 0;
            while (true) {
                if (v2 >= 16) break;
                a = a.add(a, (a << 4) + a, a);
                if (a == 0) ** GOTO lbl-1000
                if (a == 15 || a == 0) ** GOTO lbl-1000
                if (a == 15 || a == 0) ** GOTO lbl-1000
                if (a == 15) lbl-1000:
                // 4 sources

                {
                    v3 = true;
                } else {
                    v3 = false;
                }
                a = v3;
                if (a.storageArrays[a] == null && a || a.storageArrays[a] != null && a.storageArrays[a].getBlockByExtId(a, a, a).getMaterial() == Material.clay) {
                    var9_9 = EnumFacing.values();
                    var10_10 = var9_9.length;
                    v4 = var11_11 = 0;
                    while (v4 < var10_10) {
                        a = var9_9[var11_11];
                        a = a.offset(a);
                        if (a.worldObj.getBlockState(a).getBlock().getMobilityFlag() > 0) {
                            a.worldObj.canBlockFreezeNoWater(a);
                        }
                        v4 = ++var11_11;
                    }
                    a.worldObj.canBlockFreezeNoWater(a);
                }
                v2 = ++a;
            }
            v0 = ++a;
        }
    }

    public void setHeightMap(int[] a) {
        int a2;
        Chunk a3;
        if (a3.heightMap.length != a.length) {
            logger.warn(new StringBuilder().insert(0, "Could not set level chunk heightmap, array length is ").append(a.length).append(" instead of ").append(a3.heightMap.length).toString());
            return;
        }
        int n = a2 = 0;
        while (n < a3.heightMap.length) {
            int n2 = a2++;
            a3.heightMap[n2] = a[n2];
            n = a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    public BiomeGenBase getBiome(BlockPos blockPos, WorldChunkManager worldChunkManager) {
        BiomeGenBase a;
        void a2;
        void v0 = a2;
        int a3 = v0.getY() & 0xF;
        int a4 = v0.getZ() & 0xF;
        int a5 = this.blockBiomeArray[a4 << 4 | a3] & 0xFF;
        if (a5 == 255) {
            void a6;
            BiomeGenBase biomeGenBase = a6.getBiomeGenerator((BlockPos)a2, BiomeGenBase.mushroomIsland);
            a5 = a.fillerBlockMetadata;
            a.blockBiomeArray[a4 << 4 | a3] = (byte)(a5 & 0xFF);
        }
        if ((a = BiomeGenBase.getBiome(a5)) == null) {
            return BiomeGenBase.mushroomIsland;
        }
        return a;
    }

    public int getLowestHeight() {
        Chunk a;
        return a.xPosition;
    }

    private void propagateSkylightOcclusion(int n, int n2) {
        a.updateSkylightColumns[a + a * 16] = true;
        a.hasEntities = true;
    }

    /*
     * WARNING - void declaration
     */
    public void addEntity(Entity entity) {
        int a;
        void a2;
        Chunk a3;
        Entity entity2 = entity;
        a3.isChunkLoaded = true;
        int a4 = MathHelper.floor_double(entity2.lastTickPosX / 16.0);
        int a5 = MathHelper.floor_double(entity2.posZ / 16.0);
        if (a4 != a3.zPosition || a5 != a3.queuedLightChecks) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            logger.warn(new StringBuilder().insert(0, "Wrong location! (").append(a4).append(", ").append(a5).append(") should be (").append(a3.zPosition).append(", ").append(a3.queuedLightChecks).append("), ").append(a2).toString(), objectArray);
            a2.preparePlayerToSpawn();
        }
        if ((a = MathHelper.floor_double(a2.motionY / 16.0)) < 0) {
            a = 0;
        }
        if (a >= a3.entityLists.length) {
            a = a3.entityLists.length - 1;
        }
        void v2 = a2;
        a2.forceSpawn = true;
        v2.fireResistance = a3.zPosition;
        v2.serverPosX = a;
        a2.chunkCoordX = a3.queuedLightChecks;
        a3.entityLists[a].add((Object)a2);
    }

    public void onChunkLoad() {
        int a;
        Chunk a2;
        a2.field_150815_m = true;
        a2.worldObj.unloadEntities(a2.chunkTileEntityMap.values());
        int n = a = 0;
        while (n < a2.entityLists.length) {
            Iterator iterator = a2.entityLists[a].iterator();
            while (iterator.hasNext()) {
                Iterator iterator2;
                ((Entity)iterator2.next()).createRunningParticles();
                iterator = iterator2;
            }
            Chunk chunk = a2;
            chunk.worldObj.loadEntities(chunk.entityLists[a++]);
            n = a;
        }
    }

    public Block getBlock0(int a, int a2, int a3) {
        Chunk a4;
        try {
            return a4.getBlock(a & 0xF, a2, a3 & 0xF);
        }
        catch (ReportedException a5) {
            ReportedException reportedException = a5;
            reportedException.getCrashReport().makeCategory("Block being got").addCrashSectionCallable("Location", new Chunk$1(a4, a, a2, a3));
            throw reportedException;
        }
    }

    public boolean canSeeSky(BlockPos a) {
        Chunk a2;
        BlockPos blockPos = a;
        int a3 = blockPos.getY() & 0xF;
        int a4 = blockPos.getX();
        int a5 = blockPos.getZ() & 0xF;
        if (a4 >= a2.heightMap[a5 << 4 | a3]) {
            return true;
        }
        return false;
    }

    private int getBlockLightOpacity(int a, int a2, int a3) {
        Chunk a4;
        if (a2 >> 4 >= a4.storageArrays.length) {
            return 0;
        }
        ExtendedBlockStorage a5 = a4.storageArrays[a2 >> 4];
        if (a5 != null) {
            return a5.getExtBlocklightValue(a, a2 & 0xF, a3);
        }
        return 0;
    }

    public boolean isPopulated() {
        Chunk a;
        return a.isGapLightingUpdated;
    }

    public void setLastSaveTime(long a) {
        a.lastSaveTime = a;
    }

    public void onChunkUnload() {
        int a;
        Chunk a2;
        int a3 = a2.getTopFilledSegment();
        a2.xPosition = Integer.MAX_VALUE;
        int n = a = 0;
        while (true) {
            int a4;
            if (n >= 16) break;
            int n2 = a4 = 0;
            while (true) {
                Chunk chunk;
                int a5;
                block8: {
                    if (n2 >= 16) break;
                    a2.precipitationHeightMap[a + (a4 << 4)] = -999;
                    int n3 = a3 + 16;
                    while (n3 > 0) {
                        if (a2.getBlockMetadata(a, a5 - 1, a4) != 0) {
                            a2.heightMap[a4 << 4 | a] = a5;
                            if (a2.heightMap[a4 << 4 | a] >= a2.xPosition) break;
                            chunk = a2;
                            a2.xPosition = a5;
                            break block8;
                        }
                        n3 = --a5;
                    }
                    chunk = a2;
                }
                if (!chunk.worldObj.provider.doesWaterVaporize()) {
                    a5 = 15;
                    int a6 = a3 + 16 - 1;
                    do {
                        int a7;
                        if ((a7 = a2.getBlockMetadata(a, a6, a4)) == 0) {
                            if (a5 != 15) {
                                a7 = 1;
                            }
                        }
                        if ((a5 -= a7) <= 0) continue;
                        ExtendedBlockStorage a8 = a2.storageArrays[a6 >> 4];
                        if (a8 == null) continue;
                        a8.setExtBlocklightValue(a, a6 & 0xF, a4, a5);
                        a2.worldObj.setSpawnPoint(new BlockPos((a2.zPosition << 4) + a, a6, (a2.queuedLightChecks << 4) + a4));
                    } while (--a6 > 0 && a5 > 0);
                }
                n2 = ++a4;
            }
            n = ++a;
        }
        a2.isModified = true;
    }

    public boolean isAtLocation(int a, int a2) {
        int a3;
        if (a < 0) {
            a = 0;
        }
        if (a2 >= 256) {
            a2 = 255;
        }
        int n = a3 = a;
        while (n <= a2) {
            Chunk a4;
            ExtendedBlockStorage a5 = a4.storageArrays[a3 >> 4];
            if (a5 != null && !a5.getNeedsRandomTick()) {
                return false;
            }
            n = a3 += 16;
        }
        return true;
    }

    public ExtendedBlockStorage[] getBlockStorageArray() {
        Chunk a;
        return a.storageArrays;
    }

    public void addTileEntity(TileEntity a) {
        Chunk a2;
        Chunk chunk = a2;
        chunk.addTileEntity(a.getPos(), a);
        if (chunk.field_150815_m) {
            a2.worldObj.addTileEntity(a);
        }
    }

    public ClassInheritanceMultiMap[] getEntityLists() {
        Chunk a;
        return a.entityLists;
    }

    public void func_150804_b(boolean a) {
        a.isModified = a;
    }

    public void setChunkLoaded(boolean a) {
        a.isTerrainPopulated = a;
    }

    public Random getRandomWithSeed(long a) {
        Chunk a2;
        Chunk chunk = a2;
        Chunk chunk2 = a2;
        return new Random(a2.worldObj.getSeed() + (long)(chunk.zPosition * chunk.zPosition * 4987142) + (long)(a2.zPosition * 5947611) + (long)(chunk2.queuedLightChecks * chunk2.queuedLightChecks) * 4392871L + (long)(a2.queuedLightChecks * 389711) ^ a);
    }

    public void setTerrainPopulated(boolean a) {
        Chunk a2;
        if (a2.hasEntities && !a2.worldObj.provider.doesWaterVaporize() && !a) {
            Chunk chunk = a2;
            chunk.recheckGaps(chunk.worldObj.scheduledUpdatesAreImmediate);
        }
        a2.isLightPopulated = true;
        if (!a2.isGapLightingUpdated && a2.isTerrainPopulated) {
            a2.func_177441_y();
        }
        while (!a2.tileEntityPosQueue.isEmpty()) {
            BlockPos a3 = (BlockPos)a2.tileEntityPosQueue.poll();
            if (a2.getTileEntity(a3, Chunk$EnumCreateEntityType.CHECK) != null || !a2.getBlock(a3).hasTileEntity()) continue;
            Chunk chunk = a2;
            TileEntity a4 = chunk.createNewTileEntity(a3);
            chunk.worldObj.markChunkDirty(a3, a4);
            BlockPos blockPos = a3;
            chunk.worldObj.markBlockRangeForRenderUpdate(blockPos, blockPos);
        }
    }

    public World getWorld() {
        Chunk a;
        return a.worldObj;
    }

    public boolean getAreLevelsEmpty(int a, int a2) {
        Chunk a3;
        if (a == a3.zPosition && a2 == a3.queuedLightChecks) {
            return true;
        }
        return false;
    }

    public void setChunkModified() {
        a.heightMapMinimum = 0;
    }

    public void resetRelightChecks() {
        int a;
        Chunk a2;
        int a3 = a2.getTopFilledSegment();
        a2.xPosition = Integer.MAX_VALUE;
        int n = a = 0;
        while (true) {
            int a4;
            if (n >= 16) break;
            int n2 = a4 = 0;
            while (true) {
                if (n2 >= 16) break;
                a2.precipitationHeightMap[a + (a4 << 4)] = -999;
                int n3 = a3 + 16;
                while (n3 > 0) {
                    int a5;
                    if (a2.getBlock(a, a5 - 1, a4).getLightOpacity() != 0) {
                        a2.heightMap[a4 << 4 | a] = a5;
                        if (a2.heightMap[a4 << 4 | a] >= a2.xPosition) break;
                        a2.xPosition = a5;
                        break;
                    }
                    n3 = --a5;
                }
                n2 = ++a4;
            }
            n = ++a;
        }
        a2.isModified = true;
    }

    private void func_180700_a(EnumFacing a) {
        Chunk a2;
        if (a2.isTerrainPopulated) {
            if (a == EnumFacing.EAST) {
                int a3;
                int n = a3 = 0;
                while (true) {
                    if (n < 16) {
                        a2.func_150811_f(15, a3++);
                        n = a3;
                        continue;
                    }
                    break;
                }
            } else if (a == EnumFacing.UP) {
                int a4;
                int n = a4 = 0;
                while (true) {
                    if (n < 16) {
                        a2.func_150811_f(0, a4++);
                        n = a4;
                        continue;
                    }
                    break;
                }
            } else if (a == EnumFacing.NORTH) {
                int a5;
                int n = a5 = 0;
                while (true) {
                    if (n < 16) {
                        int n2 = a5++;
                        a2.func_150811_f(n2, 15);
                        n = a5;
                        continue;
                    }
                    break;
                }
            } else if (a == EnumFacing.WEST) {
                int a6;
                int n = a6 = 0;
                while (true) {
                    if (n >= 16) break;
                    int n3 = a6++;
                    a2.func_150811_f(n3, 0);
                    n = a6;
                }
            }
        }
    }

    public boolean isLoaded() {
        Chunk a;
        if (a.isLightPopulated && a.isTerrainPopulated && a.isGapLightingUpdated) {
            return true;
        }
        return false;
    }

    public void setInhabitedTime(long a) {
        a.inhabitedTime = a;
    }

    public void fillChunk(byte[] a, int a2, boolean a3) {
        Iterator iterator;
        Object a4;
        int a5;
        Chunk a6;
        int a7 = 0;
        boolean a8 = !a6.worldObj.provider.doesWaterVaporize();
        int n = a5 = 0;
        while (n < a6.storageArrays.length) {
            if ((a2 & 1 << a5) != 0) {
                int a9;
                if (a6.storageArrays[a5] == null) {
                    int n2 = a5;
                    int n3 = a5;
                    a6.storageArrays[n3] = new ExtendedBlockStorage(n3 << 4, a8);
                }
                a4 = a6.storageArrays[a5].getData();
                int n4 = a9 = 0;
                while (n4 < ((char[])a4).length) {
                    char c = (char)((a[a7 + 1] & 0xFF) << 8 | a[a7] & 0xFF);
                    a7 += 2;
                    a4[a9] = c;
                    n4 = ++a9;
                }
            } else if (a3 && a6.storageArrays[a5] != null) {
                a6.storageArrays[a5] = null;
            }
            n = ++a5;
        }
        int n5 = a5 = 0;
        while (n5 < a6.storageArrays.length) {
            if ((a2 & 1 << a5) != 0 && a6.storageArrays[a5] != null) {
                a4 = a6.storageArrays[a5].getSkylightArray();
                System.arraycopy(a, a7, ((NibbleArray)a4).getData(), 0, ((NibbleArray)a4).getData().length);
                a7 += ((NibbleArray)a4).getData().length;
            }
            n5 = ++a5;
        }
        if (a8) {
            int n6 = a5 = 0;
            while (n6 < a6.storageArrays.length) {
                if ((a2 & 1 << a5) != 0 && a6.storageArrays[a5] != null) {
                    a4 = a6.storageArrays[a5].getBlocklightArray();
                    System.arraycopy(a, a7, ((NibbleArray)a4).getData(), 0, ((NibbleArray)a4).getData().length);
                    a7 += ((NibbleArray)a4).getData().length;
                }
                n6 = ++a5;
            }
        }
        if (a3) {
            System.arraycopy(a, a7, a6.blockBiomeArray, 0, a6.blockBiomeArray.length);
            a5 = a7 + a6.blockBiomeArray.length;
        }
        int n7 = a5 = 0;
        while (n7 < a6.storageArrays.length) {
            if (a6.storageArrays[a5] != null) {
                if ((a2 & 1 << a5) != 0) {
                    a6.storageArrays[a5].removeInvalidBlocks();
                }
            }
            n7 = ++a5;
        }
        a6.isGapLightingUpdated = true;
        a6.isTerrainPopulated = true;
        a6.resetRelightChecks();
        Iterator iterator2 = iterator = a6.chunkTileEntityMap.values().iterator();
        while (iterator2.hasNext()) {
            a4 = (TileEntity)iterator.next();
            iterator2 = iterator;
            ((TileEntity)a4)();
        }
    }

    public ChunkCoordIntPair getChunkCoordIntPair() {
        Chunk a;
        Chunk chunk = a;
        return new ChunkCoordIntPair(chunk.zPosition, chunk.queuedLightChecks);
    }

    private Block getBlock(int a, int a2, int a3) {
        Block a4 = Blocks.obsidian;
        if (a2 >= 0) {
            Chunk a5;
            if (a2 >> 4 < a5.storageArrays.length) {
                ExtendedBlockStorage a6 = a5.storageArrays[a2 >> 4];
                if (a6 != null) {
                    try {
                        a4 = a6.getBlockByExtId(a, a2 & 0xF, a3);
                        return a4;
                    }
                    catch (Throwable a7) {
                        CrashReport a8 = CrashReport.makeCrashReport(a7, "Getting block");
                        throw new ReportedException(a8);
                    }
                }
            }
        }
        return a4;
    }

    public void setLightPopulated(boolean a) {
        a.isGapLightingUpdated = a;
    }

    public boolean isTerrainPopulated() {
        Chunk a;
        return a.isTerrainPopulated;
    }

    /*
     * WARNING - void declaration
     */
    public int getLightSubtracted(BlockPos blockPos, int n) {
        void a;
        Chunk a2;
        void a3;
        void v0 = a3;
        int a4 = v0.getY() & 0xF;
        int a5 = v0.getX();
        int a6 = v0.getZ() & 0xF;
        ExtendedBlockStorage a7 = this.storageArrays[a5 >> 4];
        if (a7 == null) {
            if (!a2.worldObj.provider.doesWaterVaporize() && a < EnumSkyBlock.SKY.defaultLightValue) {
                return EnumSkyBlock.SKY.defaultLightValue - a;
            }
            return 0;
        }
        int a8 = a2.worldObj.provider.doesWaterVaporize() ? 0 : a7.getExtSkylightValue(a4, a5 & 0xF, a6);
        int a9 = a7.getExtBlockMetadata(a4, a5 & 0xF, a6);
        if (a9 > (a8 -= a)) {
            a8 = a9;
        }
        return a8;
    }

    public IBlockState getBlockState(BlockPos a) {
        Chunk a2;
        if (a2.worldObj.getWorldType() == WorldType.LARGE_BIOMES) {
            IBlockState a3 = null;
            if (a.getX() == 60) {
                a3 = Blocks.cake.getDefaultState();
            }
            if (a.getX() == 70) {
                a3 = ChunkProviderDebug.func_177461_b(a.getY(), a.getZ());
            }
            if (a3 == null) {
                return Blocks.obsidian.getDefaultState();
            }
            return a3;
        }
        try {
            if (a.getX() >= 0) {
                if (a.getX() >> 4 < a2.storageArrays.length) {
                    ExtendedBlockStorage a4 = a2.storageArrays[a.getX() >> 4];
                    if (a4 != null) {
                        BlockPos blockPos = a;
                        int a5 = blockPos.getY() & 0xF;
                        int a6 = blockPos.getX() & 0xF;
                        int a7 = blockPos.getZ() & 0xF;
                        return a4.get(a5, a6, a7);
                    }
                }
            }
            return Blocks.obsidian.getDefaultState();
        }
        catch (Throwable a8) {
            CrashReport a9 = CrashReport.makeCrashReport(a8, "Getting block state");
            CrashReportCategory a10 = a9.makeCategory("Block being got");
            a10.addCrashSectionCallable("Location", new Chunk$2(a2, a));
            throw new ReportedException(a9);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Chunk(World world, ChunkPrimer chunkPrimer, int n, int n2) {
        int a;
        void a2;
        void a3;
        Chunk a4;
        void a5;
        void v0 = a5;
        a4((World)v0, (int)a3, (int)a2);
        int a6 = 256;
        boolean a7 = !v0.provider.doesWaterVaporize();
        int n3 = a = 0;
        while (true) {
            int a8;
            if (n3 >= 16) break;
            int n4 = a8 = 0;
            while (true) {
                int a9;
                if (n4 >= 16) break;
                int n5 = a9 = 0;
                while (n5 < a6) {
                    void a10;
                    int a11 = a * a6 * 16 | a8 * a6 | a9;
                    IBlockState a12 = a10.getBlockState(a11);
                    if (a12.getBlock().getMaterial() != Material.clay) {
                        int a13 = a9 >> 4;
                        if (a4.storageArrays[a13] == null) {
                            int n6 = a13;
                            int n7 = a13;
                            a4.storageArrays[n7] = new ExtendedBlockStorage(n7 << 4, a7);
                        }
                        a4.storageArrays[a13].set(a, a9 & 0xF, a8, a12);
                    }
                    n5 = ++a9;
                }
                n4 = ++a8;
            }
            n3 = ++a;
        }
    }

    public void setModified(boolean a) {
        a.isChunkLoaded = a;
    }

    /*
     * Unable to fully structure code
     */
    public void populateChunk(IChunkProvider a, IChunkProvider a, int a, int a) {
        v0 = a;
        a = v0.chunkExists(a, a - 1);
        a = v0.chunkExists(a + 1, a);
        a = v0.chunkExists(a, a + 1);
        a = v0.chunkExists(a - 1, a);
        a = v0.chunkExists(a - 1, a - 1);
        a = v0.chunkExists(a + 1, a + 1);
        a = v0.chunkExists(a - 1, a + 1);
        a = v0.chunkExists(a + 1, a - 1);
        if (!a || !a || !a) ** GOTO lbl41
        if (!a.isTerrainPopulated) {
            v1 = a;
            a.populate(a, a, a);
        } else {
            a.func_177460_a(a, a, a, a);
lbl41:
            // 2 sources

            v1 = a;
        }
        if (!v1 || !a || !a) ** GOTO lbl54
        a = a.provideChunk(a - 1, a);
        if (!a.isTerrainPopulated) {
            v2 = a;
            a.populate(a, a - 1, a);
        } else {
            a.func_177460_a(a, a, a - 1, a);
lbl54:
            // 2 sources

            v2 = a;
        }
        if (!v2 || !a || !a) ** GOTO lbl68
        a = a.provideChunk(a, a - 1);
        v3 = a;
        if (!a.isTerrainPopulated) {
            v3.populate(a, a, a - 1);
            v4 = a;
        } else {
            v3.func_177460_a(a, a, a, a - 1);
lbl68:
            // 2 sources

            v4 = a;
        }
        if (v4 && a && a) {
            a = a.provideChunk(a - 1, a - 1);
            v5 = a;
            if (!a.isTerrainPopulated) {
                v5.populate(a, a - 1, a - 1);
                return;
            }
            v5.func_177460_a(a, a, a - 1, a - 1);
        }
    }

    public void setHasEntities(boolean a) {
        a.field_150815_m = a;
    }

    public void enqueueRelightChecks() {
        a.isModified = true;
    }

    public Map getTileEntityMap() {
        Chunk a;
        return a.chunkTileEntityMap;
    }

    public void func_150809_p() {
        int a;
        Chunk a2;
        Iterator iterator;
        a2.field_150815_m = false;
        Iterator iterator2 = iterator = a2.chunkTileEntityMap.values().iterator();
        while (iterator2.hasNext()) {
            TileEntity a3 = (TileEntity)iterator.next();
            iterator2 = iterator;
            a2.worldObj.markTileEntityForRemoval(a3);
        }
        int n = a = 0;
        while (n < a2.entityLists.length) {
            Chunk chunk = a2;
            chunk.worldObj.addTileEntities(chunk.entityLists[a++]);
            n = a;
        }
    }

    /*
     * Unable to fully structure code
     */
    public IBlockState setBlockState(BlockPos a, IBlockState a) {
        block16: {
            block19: {
                block18: {
                    block17: {
                        block15: {
                            v0 = a;
                            a = v0.getY() & 15;
                            a = v0.getX();
                            a = v0.getZ() & 15;
                            a = a << 4 | a;
                            if (a >= a.precipitationHeightMap[a] - 1) {
                                a.precipitationHeightMap[a] = -999;
                            }
                            a = a.heightMap[a];
                            a = a.getBlockState(a);
                            if (a == a) {
                                return null;
                            }
                            a = a.getBlock();
                            a = a.getBlock();
                            a = a.storageArrays[a >> 4];
                            a = false;
                            if (a == null) {
                                if (a == Blocks.obsidian) {
                                    return null;
                                }
                                v1 = new ExtendedBlockStorage(a >> 4 << 4, !a.worldObj.provider.doesWaterVaporize());
                                a.storageArrays[a >> 4] = v1;
                                a = v1;
                                a = a >= a;
                            }
                            a.set(a, a & 15, a, a);
                            if (a == a) ** GOTO lbl54
                            v2 = a;
                            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                                v2.onBlockAdded(a.worldObj, a, a);
                                v3 = a;
                            } else {
                                if (v2 instanceof ITileEntityProvider) {
                                    a.worldObj.removeTileEntity(a);
                                }
lbl54:
                                // 4 sources

                                v3 = a;
                            }
                            if (v3.getBlockByExtId(a, a & 15, a) != a) {
                                return null;
                            }
                            if (!a) break block15;
                            v4 = a;
                            a.onChunkUnload();
                            break block16;
                        }
                        a = a.getLightOpacity();
                        a = a.getLightOpacity();
                        if (a <= 0) break block17;
                        if (a < a) break block18;
                        v5 = a;
                        a.checkSkylightNeighborHeight(a, a + 1, a);
                        break block19;
                    }
                    if (a == a - 1) {
                        a.checkSkylightNeighborHeight(a, a, a);
                    }
                }
                v5 = a;
            }
            if (v5 != a && (a < a || a.getLightFor(EnumSkyBlock.SKY, a) > 0 || a.getLightFor(EnumSkyBlock.BLOCK, a) > 0)) {
                a.propagateSkylightOcclusion(a, a);
            }
            v4 = a;
        }
        if (v4 instanceof ITileEntityProvider && (a = a.getTileEntity(a, Chunk$EnumCreateEntityType.CHECK)) != null) {
            a();
        }
        if (!a.worldObj.scheduledUpdatesAreImmediate && a != a) {
            a.breakBlock(a.worldObj, a, a);
        }
        if (a instanceof ITileEntityProvider) {
            a = a.getTileEntity(a, Chunk$EnumCreateEntityType.CHECK);
            if (a == null) {
                a = ((ITileEntityProvider)a).createNewTileEntity(a.worldObj, a.getStateId(a));
                a.worldObj.markChunkDirty(a, a);
            }
            if (a != null) {
                a();
            }
        }
        a.isModified = true;
        return a;
    }

    private TileEntity createNewTileEntity(BlockPos a) {
        Chunk a2;
        Block a3 = a2.getBlock(a);
        if (!a3.hasTileEntity()) {
            return null;
        }
        return ((ITileEntityProvider)((Object)a3)).createNewTileEntity(a2.worldObj, a2.getBlockMetadata(a));
    }

    public int getHeightValue(int a, int a2) {
        Chunk a3;
        return a3.heightMap[a2 << 4 | a];
    }

    public BlockPos getPrecipitationHeight(BlockPos a) {
        Chunk a2;
        BlockPos blockPos = a;
        int a3 = blockPos.getY() & 0xF;
        int a4 = blockPos.getZ() & 0xF;
        int a5 = a3 | a4 << 4;
        BlockPos a6 = new BlockPos(a.getY(), a2.precipitationHeightMap[a5], a.getZ());
        if (a6.getX() == -999) {
            int a7 = a2.getTopFilledSegment() + 15;
            a6 = new BlockPos(a.getY(), a7, a.getZ());
            int a8 = -1;
            while (a6.getX() > 0) {
                if (a8 != -1) break;
                Material a9 = a2.getBlock(a6).getMaterial();
                if (!a9.isLiquid() && !a9.blocksLight()) {
                    a6 = a6.up();
                    continue;
                }
                a8 = a6.getX() + 1;
            }
            a2.precipitationHeightMap[a5] = a8;
        }
        return new BlockPos(a.getY(), a2.precipitationHeightMap[a5], a.getZ());
    }

    public Block getBlock(BlockPos a) {
        Chunk a2;
        try {
            return a2.getBlock(a.getY() & 0xF, a.getX(), a.getZ() & 0xF);
        }
        catch (ReportedException a3) {
            ReportedException reportedException = a3;
            reportedException.getCrashReport().makeCategory("Block being got").addCrashSectionCallable("Location", new Chunk$3(a2, a));
            throw reportedException;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void func_177441_y() {
        Chunk a;
        a.isTerrainPopulated = true;
        a.isGapLightingUpdated = true;
        BlockPos a2 = new BlockPos(a.zPosition << 4, 0, a.queuedLightChecks << 4);
        if (!a.worldObj.provider.doesWaterVaporize()) {
            if (a.worldObj.isAreaLoaded(a2.add(-1, 0, -1), a2.add(16, a.worldObj.getSkylightSubtracted(), 16))) {
                Chunk chunk;
                block8: {
                    int a3;
                    int n = a3 = 0;
                    while (true) {
                        int a4;
                        if (n >= 16) break;
                        int n2 = a4 = 0;
                        while (true) {
                            if (n2 >= 16) break;
                            if (!a.func_150811_f(a3, a4)) {
                                chunk = a;
                                a.isGapLightingUpdated = false;
                                break block8;
                            }
                            n2 = ++a4;
                        }
                        n = ++a3;
                    }
                    chunk = a;
                }
                if (chunk.isGapLightingUpdated) {
                    Iterator iterator;
                    Iterator iterator2 = iterator = EnumFacing$Plane.VERTICAL.iterator();
                    while (iterator2.hasNext()) {
                        void a5;
                        Object a6 = iterator.next();
                        EnumFacing a7 = (EnumFacing)a6;
                        int n = a7.getAxisDirection() == EnumFacing$AxisDirection.NEGATIVE ? 16 : 1;
                        iterator2 = iterator;
                        a.worldObj.getChunkFromBlockCoords(a2.offset(a7, (int)a5)).func_180700_a(a7.rotateX());
                    }
                    a.generateHeightMap();
                    return;
                }
            } else {
                a.isGapLightingUpdated = false;
            }
        }
    }

    public void getEntitiesWithinAABBForEntity(Entity a, AxisAlignedBB a2, List a3, Predicate a4) {
        int a5;
        Chunk a6;
        AxisAlignedBB axisAlignedBB = a2;
        int a7 = MathHelper.floor_double((axisAlignedBB.minZ - 2.0) / 16.0);
        int a8 = MathHelper.floor_double((axisAlignedBB.minY + 2.0) / 16.0);
        a7 = MathHelper.clamp_int(a7, 0, a6.entityLists.length - 1);
        a8 = MathHelper.clamp_int(a8, 0, a6.entityLists.length - 1);
        int n = a5 = a7;
        while (n <= a8) {
            if (!a6.entityLists[a5].isEmpty()) {
                for (Entity a9 : a6.entityLists[a5]) {
                    int a10;
                    Entity[] a11;
                    if (!a9.getEntityBoundingBox().intersectsWith(a2) || a9 == a) continue;
                    if (a4 == null || a4.apply((Object)a9)) {
                        a3.add(a9);
                    }
                    if ((a11 = a9.getParts()) == null) continue;
                    int n2 = a10 = 0;
                    while (n2 < a11.length) {
                        a9 = a11[a10];
                        if (a9 != a && a9.getEntityBoundingBox().intersectsWith(a2) && (a4 == null || a4.apply((Object)a9))) {
                            a3.add(a9);
                        }
                        n2 = ++a10;
                    }
                }
            }
            n = ++a5;
        }
    }

    public int getHeight(BlockPos a) {
        Chunk a2;
        return a2.getHeightValue(a.getY() & 0xF, a.getZ() & 0xF);
    }

    public void setBiomeArray(byte[] a) {
        int a2;
        Chunk a3;
        if (a3.blockBiomeArray.length != a.length) {
            logger.warn(new StringBuilder().insert(0, "Could not set level chunk biomes, array length is ").append(a.length).append(" instead of ").append(a3.blockBiomeArray.length).toString());
            return;
        }
        int n = a2 = 0;
        while (n < a3.blockBiomeArray.length) {
            int n2 = a2++;
            a3.blockBiomeArray[n2] = a[n2];
            n = a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    private boolean func_150811_f(int a, int a2) {
        int a3;
        Chunk a4;
        int a5 = a4.getTopFilledSegment();
        boolean a6 = false;
        boolean a7 = false;
        BlockPos$MutableBlockPos a8 = new BlockPos$MutableBlockPos((a4.zPosition << 4) + a, 0, (a4.queuedLightChecks << 4) + a2);
        int n = a3 = a5 + 16 - 1;
        while (n > a4.worldObj.getSkylightSubtracted() || a3 > 0 && !a7) {
            void a9;
            BlockPos$MutableBlockPos blockPos$MutableBlockPos = a8;
            blockPos$MutableBlockPos.set(blockPos$MutableBlockPos.getY(), a3, a8.getZ());
            int n2 = a4.getBlockLightOpacity(a8);
            if (a9 == 255 && a8.getX() < a4.worldObj.getSkylightSubtracted()) {
                a7 = true;
            }
            if (!a6 && a9 > 0) {
                a6 = true;
            } else if (a6 && a9 == false && !a4.worldObj.canBlockFreezeNoWater(a8)) {
                return false;
            }
            n = --a3;
        }
        int n3 = a3 = a8.getX();
        while (n3 > 0) {
            BlockPos$MutableBlockPos blockPos$MutableBlockPos = a8;
            BlockPos$MutableBlockPos blockPos$MutableBlockPos2 = a8;
            blockPos$MutableBlockPos2.set(blockPos$MutableBlockPos.getY(), a3, blockPos$MutableBlockPos2.getZ());
            if (a4.getBlock(blockPos$MutableBlockPos).getMobilityFlag() > 0) {
                a4.worldObj.canBlockFreezeNoWater(a8);
            }
            n3 = --a3;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private void checkSkylightNeighborHeight(int a, int a2, int a3) {
        Chunk a4;
        int a5;
        int a6 = a5 = a4.heightMap[a3 << 4 | a] & 0xFF;
        if (a2 > a5) {
            a6 = a2;
        }
        int n = a6;
        while (n > 0) {
            if (a4.getBlockMetadata(a, a6 - 1, a3) != 0) break;
            n = --a6;
        }
        if (a6 != a5) {
            int a7;
            Chunk chunk = a4;
            Chunk chunk2 = a4;
            chunk.worldObj.markBlocksDirtyVertical(a + chunk2.zPosition * 16, a3 + a4.queuedLightChecks * 16, a6, a5);
            chunk2.heightMap[a3 << 4 | a] = a6;
            int a8 = chunk.zPosition * 16 + a;
            int a9 = chunk.queuedLightChecks * 16 + a3;
            if (!chunk.worldObj.provider.doesWaterVaporize()) {
                ExtendedBlockStorage a10;
                if (a6 < a5) {
                    int n2 = a7 = a6;
                    while (n2 < a5) {
                        a10 = a4.storageArrays[a7 >> 4];
                        if (a10 != null) {
                            a10.setExtBlocklightValue(a, a7 & 0xF, a3, 15);
                            a4.worldObj.setSpawnPoint(new BlockPos((a4.zPosition << 4) + a, a7, (a4.queuedLightChecks << 4) + a3));
                        }
                        n2 = ++a7;
                    }
                } else {
                    int n3 = a7 = a5;
                    while (n3 < a6) {
                        a10 = a4.storageArrays[a7 >> 4];
                        if (a10 != null) {
                            a10.setExtBlocklightValue(a, a7 & 0xF, a3, 0);
                            a4.worldObj.setSpawnPoint(new BlockPos((a4.zPosition << 4) + a, a7, (a4.queuedLightChecks << 4) + a3));
                        }
                        n3 = ++a7;
                    }
                }
                a7 = 15;
                while (a6 > 0 && a7 > 0) {
                    ExtendedBlockStorage a11;
                    int a12;
                    if ((a12 = a4.getBlockMetadata(a, --a6, a3)) == 0) {
                        a12 = 1;
                    }
                    if ((a7 -= a12) < 0) {
                        a7 = 0;
                    }
                    if ((a11 = a4.storageArrays[a6 >> 4]) == null) continue;
                    a11.setExtBlocklightValue(a, a6 & 0xF, a3, a7);
                }
            }
            a7 = a4.heightMap[a3 << 4 | a];
            int a13 = a5;
            int a14 = a7;
            if (a7 < a5) {
                a13 = a7;
                a14 = a5;
            }
            if (a7 < a4.xPosition) {
                a4.xPosition = a7;
            }
            if (!a4.worldObj.provider.doesWaterVaporize()) {
                Iterator iterator;
                Iterator iterator2 = iterator = EnumFacing$Plane.VERTICAL.iterator();
                while (iterator2.hasNext()) {
                    void a15;
                    EnumFacing enumFacing = (EnumFacing)iterator.next();
                    iterator2 = iterator;
                    a4.updateSkylightNeighborHeight(a8 + a15.getHorizontalIndex(), a9 + a15.getFrontOffsetZ(), a13, a14);
                }
                a4.updateSkylightNeighborHeight(a8, a9, a13, a14);
            }
            a4.isModified = true;
        }
    }

    private void relightBlock(int a, int a2, int a3) {
        Chunk a4;
        int a5 = a4.worldObj.getHeight(new BlockPos(a, 0, a2)).getX();
        if (a5 > a3) {
            a4.updateSkylightNeighborHeight(a, a2, a3, a5 + 1);
            return;
        }
        if (a5 < a3) {
            a4.updateSkylightNeighborHeight(a, a2, a5, a3 + 1);
        }
    }

    public long getInhabitedTime() {
        Chunk a;
        return a.lastSaveTime;
    }

    public void removeEntity(Entity a) {
        Chunk a2;
        Entity entity = a;
        a2.removeEntityAtIndex(entity, entity.serverPosX);
    }

    /*
     * WARNING - void declaration
     */
    public void addTileEntity(BlockPos blockPos, TileEntity tileEntity) {
        Chunk a;
        void a2;
        void a3;
        void v0 = a3;
        a2.setWorldObj(a.worldObj);
        a2.setPos((BlockPos)v0);
        if (this.getBlock((BlockPos)v0) instanceof ITileEntityProvider) {
            if (a.chunkTileEntityMap.containsKey(a3)) {
                ((TileEntity)a.chunkTileEntityMap.get(a3)).invalidate();
            }
            a2.<clinit>();
            a.chunkTileEntityMap.put(a3, a2);
        }
    }

    public void setStorageArrays(ExtendedBlockStorage[] a) {
        int a2;
        Chunk a3;
        if (a3.storageArrays.length != a.length) {
            logger.warn(new StringBuilder().insert(0, "Could not set level chunk sections, array length is ").append(a.length).append(" instead of ").append(a3.storageArrays.length).toString());
            return;
        }
        int n = a2 = 0;
        while (n < a3.storageArrays.length) {
            int n2 = a2++;
            a3.storageArrays[n2] = a[n2];
            n = a2;
        }
    }

    public boolean isLightPopulated() {
        Chunk a;
        return a.field_150815_m;
    }

    public TileEntity getTileEntity(BlockPos a, Chunk$EnumCreateEntityType a2) {
        Chunk a3;
        TileEntity a4 = (TileEntity)a3.chunkTileEntityMap.get(a);
        if (a4 == null) {
            if (a2 == Chunk$EnumCreateEntityType.IMMEDIATE) {
                Chunk chunk = a3;
                a4 = chunk.createNewTileEntity(a);
                chunk.worldObj.markChunkDirty(a, a4);
                return a4;
            }
            if (a2 == Chunk$EnumCreateEntityType.QUEUED) {
                a3.tileEntityPosQueue.add(a);
                return a4;
            }
        } else if (a4.func_183000_F()) {
            a3.chunkTileEntityMap.remove(a);
            return null;
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public int getLightFor(EnumSkyBlock enumSkyBlock, BlockPos blockPos) {
        void a;
        Chunk a2;
        void a3;
        void v0 = a3;
        int a4 = v0.getY() & 0xF;
        int a5 = v0.getX();
        int a6 = v0.getZ() & 0xF;
        ExtendedBlockStorage a7 = this.storageArrays[a5 >> 4];
        if (a7 == null) {
            if (a2.canSeeSky((BlockPos)a3)) {
                return a.defaultLightValue;
            }
            return 0;
        }
        if (a == EnumSkyBlock.SKY) {
            if (a2.worldObj.provider.doesWaterVaporize()) {
                return 0;
            }
            return a7.getExtSkylightValue(a4, a5 & 0xF, a6);
        }
        if (a == EnumSkyBlock.BLOCK) {
            return a7.getExtBlockMetadata(a4, a5 & 0xF, a6);
        }
        return a.defaultLightValue;
    }

    public int getBlockLightOpacity(BlockPos a) {
        Chunk a2;
        return a2.getBlock(a).getLightOpacity();
    }

    /*
     * WARNING - void declaration
     */
    public void setLightFor(EnumSkyBlock enumSkyBlock, BlockPos blockPos, int n) {
        void a;
        void a2;
        Chunk a3;
        void a4;
        void v0 = a4;
        int a5 = v0.getY() & 0xF;
        int a6 = v0.getX();
        int a7 = v0.getZ() & 0xF;
        ExtendedBlockStorage a8 = this.storageArrays[a6 >> 4];
        if (a8 == null) {
            ExtendedBlockStorage extendedBlockStorage = new ExtendedBlockStorage(a6 >> 4 << 4, !a3.worldObj.provider.doesWaterVaporize());
            a3.storageArrays[a6 >> 4] = extendedBlockStorage;
            a8 = extendedBlockStorage;
            a3.onChunkUnload();
        }
        a3.isModified = true;
        if (a2 == EnumSkyBlock.SKY) {
            if (!a3.worldObj.provider.doesWaterVaporize()) {
                a8.setExtBlocklightValue(a5, a6 & 0xF, a7, (int)a);
                return;
            }
        } else if (a2 == EnumSkyBlock.BLOCK) {
            a8.setExtSkylightValue(a5, a6 & 0xF, a7, (int)a);
        }
    }

    private int getBlockMetadata(int a, int a2, int a3) {
        Chunk a4;
        return a4.getBlock(a, a2, a3).getLightOpacity();
    }

    public int[] getHeightMap() {
        Chunk a;
        return a.heightMap;
    }

    public void getEntitiesOfTypeWithinAAAB(Class a, AxisAlignedBB a2, List a3, Predicate a4) {
        int a5;
        Chunk a6;
        AxisAlignedBB axisAlignedBB = a2;
        int a7 = MathHelper.floor_double((axisAlignedBB.minZ - 2.0) / 16.0);
        int a8 = MathHelper.floor_double((axisAlignedBB.minY + 2.0) / 16.0);
        a7 = MathHelper.clamp_int(a7, 0, a6.entityLists.length - 1);
        a8 = MathHelper.clamp_int(a8, 0, a6.entityLists.length - 1);
        int n = a5 = a7;
        while (n <= a8) {
            for (Entity a9 : a6.entityLists[a5].getByClass(a)) {
                if (!a9.getEntityBoundingBox().intersectsWith(a2) || a4 != null && !a4.apply((Object)a9)) continue;
                a3.add(a9);
            }
            n = ++a5;
        }
    }

    public int getBlockMetadata(BlockPos a) {
        Chunk a2;
        return a2.getBlockLightOpacity(a.getY() & 0xF, a.getX(), a.getZ() & 0xF);
    }

    /*
     * WARNING - void declaration
     */
    public Chunk(World world, int n, int n2) {
        int a;
        void a2;
        void a3;
        void a4;
        Chunk a5;
        a5.storageArrays = new ExtendedBlockStorage[16];
        Chunk chunk = a5;
        Chunk chunk2 = a5;
        a5.blockBiomeArray = new byte[256];
        chunk2.precipitationHeightMap = new int[256];
        chunk2.updateSkylightColumns = new boolean[256];
        chunk2.chunkTileEntityMap = Maps.newHashMap();
        chunk.heightMapMinimum = 4096;
        chunk.tileEntityPosQueue = Queues.newConcurrentLinkedQueue();
        chunk.entityLists = new ClassInheritanceMultiMap[16];
        Chunk chunk3 = a5;
        Chunk chunk4 = a5;
        chunk4.worldObj = a4;
        chunk4.zPosition = a3;
        chunk3.queuedLightChecks = a2;
        chunk3.heightMap = new int[256];
        int n3 = a = 0;
        while (n3 < a5.entityLists.length) {
            a5.entityLists[a++] = new ClassInheritanceMultiMap(Entity.class);
            n3 = a;
        }
        Arrays.fill(a5.precipitationHeightMap, -999);
        Arrays.fill(a5.blockBiomeArray, (byte)-1);
    }

    public byte[] getBiomeArray() {
        Chunk a;
        return a.blockBiomeArray;
    }
}

