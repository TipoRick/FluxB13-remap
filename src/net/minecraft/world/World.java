/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.world;

import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlab$EnumBlockHalf;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStairs$EnumHalf;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3;
import net.minecraft.village.VillageCollection;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.Explosion;
import net.minecraft.world.GameRules;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.World$1;
import net.minecraft.world.World$2;
import net.minecraft.world.World$3;
import net.minecraft.world.World$4;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.Chunk$EnumCreateEntityType;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldInfo;
import today.flux.misc.Class2798;

public abstract class World
implements IBlockAccess {
    public final IntHashMap entitiesById;
    public float prevRainingStrength;
    public VillageCollection villageCollectionObj;
    private final List loadedEntityList;
    public WorldInfo worldInfo;
    public Scoreboard worldScoreboard;
    private final WorldBorder worldBorder;
    public final WorldProvider provider;
    public final List unloadedEntityList;
    private int seaLevel;
    public final boolean scheduledUpdatesAreImmediate;
    public final List loadedTileEntityList;
    public boolean findingSpawnPoint;
    public Set activeChunkSet;
    public final List tickableTileEntities;
    public final int skylightSubtracted = 1013904223;
    public List addedTileEntityList;
    public MapStorage mapStorage;
    public boolean isRemote;
    public float rainingStrength;
    public final List tileEntitiesToBeRemoved;
    public final Profiler theProfiler;
    private final Calendar theCalendar;
    public float prevThunderingStrength;
    public IChunkProvider chunkProvider;
    private int updateLCG;
    public final List playerEntities;
    public int DIST_HASH_MAGIC;
    public final Random rand;
    public final List weatherEffects;
    private boolean spawnHostileMobs;
    private static boolean spawnPeacefulMobs;
    public final ISaveHandler saveHandler;
    private int lastLightningBolt;
    public int[] lightUpdateBlockList;
    public boolean processingLoadedTiles;
    private final List worldAccesses;
    private long cloudColour;
    public float thunderingStrength;
    public boolean flag;
    private int ambientTickCountdown;

    public boolean isValid(BlockPos a) {
        World a2;
        if (a.getX() >= a2.getSkylightSubtracted()) {
            return a2.canBlockFreezeWater(a);
        }
        BlockPos a3 = new BlockPos(a.getY(), a2.getSkylightSubtracted(), a.getZ());
        if (!a2.canBlockFreezeWater(a3)) {
            return false;
        }
        BlockPos blockPos = a3 = a3.up();
        while (blockPos.getX() > a.getX()) {
            Block a4 = a2.getBlockState(a3).getBlock();
            if (a4.getLightOpacity() > 0 && !a4.getMaterial().blocksLight()) {
                return false;
            }
            blockPos = a3.up();
        }
        return true;
    }

    @Override
    private boolean isAirBlock(BlockPos a) {
        if (a.getY() >= -30000000 && a.getZ() >= -30000000 && a.getY() < 30000000 && a.getZ() < 30000000 && a.getX() >= 0) {
            if (a.getX() < 256) {
                return true;
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public void updateEntityWithOptionalForce(Entity a, boolean a) {
        block14: {
            block13: {
                v0 = a;
                a = MathHelper.floor_double(v0.lastTickPosX);
                a = MathHelper.floor_double(v0.posZ);
                a = 32;
                if (!a) break block13;
                if (!a.isAreaLoaded(a - a, 0, a - a, a + a, 0, a + a, true)) break block14;
            }
            v1 = a;
            v1.motionX = v1.lastTickPosX;
            v1.lastTickPosY = v1.motionY;
            v1.prevPosZ = v1.posZ;
            v1.prevRotationYaw = v1.prevDistanceWalkedModified;
            v1.entityCollisionReduction = v1.stepHeight;
            if (!a || !a.forceSpawn) ** GOTO lbl32
            v2 = a;
            ++v2.chunkCoordY;
            if (v2.riddenByEntity != null) {
                v3 = a;
                a.onChunkLoad();
            } else {
                a.onKillCommand();
lbl32:
                // 2 sources

                v3 = a;
            }
            v3.theProfiler.endStartSection("chunkCheck");
            if (Double.isNaN(a.lastTickPosX) || Double.isInfinite(a.lastTickPosX)) {
                a.lastTickPosX = a.motionX;
            }
            if (Double.isNaN(a.motionY) || Double.isInfinite(a.motionY)) {
                a.motionY = a.lastTickPosY;
            }
            if (Double.isNaN(a.posZ) || Double.isInfinite(a.posZ)) {
                a.posZ = a.prevPosZ;
            }
            if (Double.isNaN(a.stepHeight) || Double.isInfinite(a.stepHeight)) {
                a.stepHeight = a.entityCollisionReduction;
            }
            if (Double.isNaN(a.prevDistanceWalkedModified) || Double.isInfinite(a.prevDistanceWalkedModified)) {
                a.prevDistanceWalkedModified = a.prevRotationYaw;
            }
            v4 = a;
            a = MathHelper.floor_double(v4.lastTickPosX / 16.0);
            a = MathHelper.floor_double(v4.motionY / 16.0);
            a = MathHelper.floor_double(v4.posZ / 16.0);
            if (v4.forceSpawn && a.fireResistance == a && a.serverPosX == a && a.chunkCoordX == a) ** GOTO lbl68
            if (a.forceSpawn) {
                v5 = a;
                if (a.isChunkLoaded(v5.fireResistance, v5.chunkCoordX, true)) {
                    v6 = a;
                    v7 = a;
                    a.getChunkFromChunkCoords(v6.fireResistance, v6.chunkCoordX).removeEntityAtIndex(v7, v7.serverPosX);
                }
            }
            if (a.isChunkLoaded(a, a, true)) {
                v8 = a;
                v9 = v8;
                a.forceSpawn = true;
                v8.getChunkFromChunkCoords(a, a).addEntity(a);
            } else {
                a.forceSpawn = false;
lbl68:
                // 2 sources

                v9 = a;
            }
            v9.theProfiler.<clinit>();
            if (a && a.forceSpawn && a.ridingEntity != null) {
                if (!a.ridingEntity.addedToChunk && a.ridingEntity.riddenByEntity == a) {
                    a.updateEntity(a.ridingEntity);
                    return;
                }
                a.ridingEntity.riddenByEntity = null;
                a.ridingEntity = null;
            }
        }
    }

    public int getLight(BlockPos a) {
        World a2;
        return a2.getLight(a, true);
    }

    public void onEntityAdded(Entity a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.addedTileEntityList.size()) {
            Object e = a2.addedTileEntityList.get(a3);
            ((IWorldAccess)e).onEntityRemoved(a);
            n = ++a3;
        }
    }

    public void setSeaLevel(int a) {
        a.lastLightningBolt = a;
    }

    public boolean isBlockLoaded(BlockPos a) {
        World a2;
        IBlockState a3 = a2.getBlockState(a);
        AxisAlignedBB a4 = a3.getBlock().getCollisionBoundingBox(a2, a, a3);
        if (a4 != null && a4.getAverageEdgeLength() >= 1.0) {
            return true;
        }
        return false;
    }

    public boolean addTileEntity(TileEntity a) {
        World a2;
        boolean a3 = a2.tickableTileEntities.add(a);
        if (a3 && a instanceof ITickable) {
            a2.weatherEffects.add(a);
        }
        return a3;
    }

    public void setInitialSpawnLocation() {
        World a;
        int a2 = a.calculateSkylightSubtracted(1.0f);
        if (a2 != a.ambientTickCountdown) {
            a.ambientTickCountdown = a2;
        }
    }

    public void setLightFor(EnumSkyBlock a, BlockPos a2, int a3) {
        World a4;
        if (a4.isAirBlock(a2) && a4.isWater(a2)) {
            World world = a4;
            world.getChunkFromBlockCoords(a2).setLightFor(a, a2, a3);
            world.setSpawnPoint(a2);
        }
    }

    public float getSunBrightness(float a) {
        World a2;
        float a3 = a2.getCelestialAngleRadians(a);
        float a4 = 1.0f - (MathHelper.sqrt_float(a3 * (float)Math.PI * 2.0f) * 2.0f + 0.25f);
        a4 = MathHelper.clamp_float(a4, 0.0f, 1.0f);
        return a4 * a4 * 0.5f;
    }

    public World init() {
        World a;
        return a;
    }

    public VillageCollection getVillageCollection() {
        World a;
        return a.villageCollectionObj;
    }

    public void updateEntities() {
        int a;
        int a2;
        int a3;
        EntityPlayer a4;
        int a5;
        World a6;
        World world = a6;
        world.activeChunkSet.clear();
        world.theProfiler.endStartSection("buildList");
        int n = a5 = 0;
        while (n < a6.unloadedEntityList.size()) {
            EntityPlayer entityPlayer = a4 = (EntityPlayer)a6.unloadedEntityList.get(a5);
            a3 = MathHelper.floor_double(entityPlayer.movedDistance / 16.0);
            a2 = MathHelper.floor_double(entityPlayer.limbSwingAmount / 16.0);
            a = a6.getRenderDistanceChunks();
            int n2 = -a;
            while (n2 <= a) {
                int a7;
                int n3 = -a;
                while (n3 <= a) {
                    int a8;
                    a6.activeChunkSet.add(new ChunkCoordIntPair(a7 + a3, a8++ + a2));
                    n3 = a8;
                }
                n2 = ++a7;
            }
            n = ++a5;
        }
        World world2 = a6;
        world2.theProfiler.<clinit>();
        if (world2.updateLCG > 0) {
            --a6.updateLCG;
        }
        World world3 = a6;
        world3.theProfiler.endStartSection("playerCheckLight");
        if (!world3.unloadedEntityList.isEmpty()) {
            World world4 = a6;
            a5 = a6.rand.nextInt(world4.unloadedEntityList.size());
            a4 = (EntityPlayer)world4.unloadedEntityList.get(a5);
            a3 = MathHelper.floor_double(a4.movedDistance) + a6.rand.nextInt(11) - 5;
            World world5 = a6;
            a2 = MathHelper.floor_double(a4.renderOffsetY) + world5.rand.nextInt(11) - 5;
            a = MathHelper.floor_double(a4.limbSwingAmount) + a6.rand.nextInt(11) - 5;
            World world6 = a6;
            world5.canBlockFreezeNoWater(new BlockPos(a3, a2, a));
        }
        a6.theProfiler.<clinit>();
    }

    public String getDebugLoadedEntities() {
        World a;
        return a.chunkProvider.makeString();
    }

    public void playSoundAtEntity(Entity a, String a2, float a3, float a4) {
        World a5;
        int a6;
        int n = a6 = 0;
        while (n < a5.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a5.addedTileEntityList.get(a6);
            iWorldAccess.playSound(a2, a.lastTickPosX, a.motionY, a.posZ, a3, a4);
            n = ++a6;
        }
    }

    private boolean isAreaLoaded(int a, int a2, int a3, int a4, int a5, int a6, boolean a7) {
        if (a5 >= 0) {
            if (a2 < 256) {
                int a8;
                a >>= 4;
                a3 >>= 4;
                a4 >>= 4;
                a6 >>= 4;
                int n = a8 = a;
                while (n <= a4) {
                    int n2 = a3;
                    while (n2 <= a6) {
                        int a9;
                        World a10;
                        if (!a10.isChunkLoaded(a8, a9, a7)) {
                            return false;
                        }
                        n2 = ++a9;
                    }
                    n = ++a8;
                }
                return true;
            }
        }
        return false;
    }

    public int getLightFromNeighborsFor(EnumSkyBlock a, BlockPos a2) {
        World a3;
        if (a3.provider.doesWaterVaporize() && a == EnumSkyBlock.SKY) {
            return 0;
        }
        if (a2.getX() < 0) {
            a2 = new BlockPos(a2.getY(), 0, a2.getZ());
        }
        if (!a3.isAirBlock(a2)) {
            return a.defaultLightValue;
        }
        if (!a3.isWater(a2)) {
            return a.defaultLightValue;
        }
        if (a3.getBlockState(a2).getBlock().getUseNeighborBrightness()) {
            World world = a3;
            EnumSkyBlock enumSkyBlock = a;
            World world2 = a3;
            int a4 = world2.getLightFor(a, a2.east());
            int a5 = world2.getLightFor(a, a2.west());
            int a6 = a3.getLightFor(enumSkyBlock, a2.down());
            int a7 = world.getLightFor(enumSkyBlock, a2.south());
            int a8 = world.getLightFor(a, a2.north());
            if (a5 > a4) {
                a4 = a5;
            }
            if (a6 > a4) {
                a4 = a6;
            }
            if (a7 > a4) {
                a4 = a7;
            }
            if (a8 > a4) {
                a4 = a8;
            }
            return a4;
        }
        Chunk a9 = a3.getChunkFromBlockCoords(a2);
        return a9.getLightFor(a, a2);
    }

    public float getCelestialAngle(float a) {
        World a2;
        return a2.getCelestialAngleRadians(a) * (float)Math.PI * 2.0f;
    }

    public MapStorage getMapStorage() {
        World a;
        return a.mapStorage;
    }

    public void scheduleUpdate(BlockPos a, Block a2, int a3) {
    }

    public void markBlockRangeForRenderUpdate(int a, int a2, int a3, int a4, int a5, int a6) {
        World a7;
        int a8;
        int n = a8 = 0;
        while (n < a7.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a7.addedTileEntityList.get(a8);
            iWorldAccess.markBlockRangeForRenderUpdate(a, a2, a3, a4, a5, a6);
            n = ++a8;
        }
    }

    public void addWorldAccess(IWorldAccess a) {
        World a2;
        a2.addedTileEntityList.remove(a);
    }

    public BlockPos getHeight(BlockPos a) {
        World a2;
        int a3 = a.getY() >= -30000000 && a.getZ() >= -30000000 && a.getY() < 30000000 && a.getZ() < 30000000 ? (a2.isChunkLoaded(a.getY() >> 4, a.getZ() >> 4, true) ? a2.getChunkFromChunkCoords(a.getY() >> 4, a.getZ() >> 4).getHeightValue(a.getY() & 0xF, a.getZ() & 0xF) : 0) : a2.getSkylightSubtracted() + 1;
        return new BlockPos(a.getY(), a3, a.getZ());
    }

    public double getHorizon() {
        World a;
        if (a.worldInfo.getTerrainType() == WorldType.CUSTOMIZED) {
            return 0.0;
        }
        return 63.0;
    }

    public Vec3 getCloudColour(float a) {
        World a2;
        World world = a2;
        float a3 = world.getCelestialAngleRadians(a);
        return world.provider.getFogColor(a3, a);
    }

    public void setEntityState(Entity a, byte a2) {
    }

    public long getSeed() {
        World a;
        return a.worldInfo.getSizeOnDisk();
    }

    public void markTileEntityForRemoval(TileEntity a) {
        World a2;
        a2.worldAccesses.add(a);
    }

    public boolean isBlockLoaded(BlockPos a, boolean a2) {
        World a3;
        if (a3.getBiomeGenForCoords(a).getFloatTemperature(a) > 0.15f) {
            return false;
        }
        if (!a2) {
            return true;
        }
        if (a.getX() >= 0) {
            if (a.getX() < 256) {
                if (a3.getLightFor(EnumSkyBlock.BLOCK, a) < 10 && a3.getBlockState(a).getBlock().getMaterial() == Material.clay && Blocks.nether_brick_fence.canPlaceBlockAt(a3, a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getLightFromNeighbors(BlockPos a) {
        int n;
        int a2 = 0;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            World a3;
            EnumFacing a4 = enumFacingArray[n];
            int a5 = a3.getStrongPower(a.offset(a4), a4);
            if (a5 >= 15) {
                return 15;
            }
            if (a5 > a2) {
                a2 = a5;
            }
            n3 = ++n;
        }
        return a2;
    }

    public BlockPos getSpawnPoint() {
        World a;
        BlockPos a2 = new BlockPos(a.worldInfo.getSaveVersion(), a.worldInfo.getBorderWarningTime(), a.worldInfo.getSpawnX());
        if (!a.getWorldBorder().contains(a2)) {
            World world = a;
            World world2 = a;
            a2 = world2.getHeight(new BlockPos(world2.getWorldBorder().getResizeSpeed(), 0.0, a.getWorldBorder().getDamageBuffer()));
        }
        return a2;
    }

    public boolean destroyBlock(BlockPos a, boolean a2) {
        World a3;
        IBlockState a4 = a3.getBlockState(a);
        Block a5 = a4.getBlock();
        if (a5.getMaterial() == Material.clay) {
            return false;
        }
        a3.playAuxSFX(2001, a, Block.getMetaFromState(a4));
        if (a2) {
            a5.dropBlockAsItem(a3, a, a4, 0);
        }
        return a3.setBlockState(a, Blocks.obsidian.getDefaultState(), 3);
    }

    public boolean setBlockToAir(BlockPos a) {
        World a2;
        return a2.getBiomeGenForCoords(a).isHighHumidity();
    }

    public float getCurrentMoonPhaseFactor() {
        World a;
        World world = a;
        return WorldProvider.colorsSunriseSunset[world.provider.getMoonPhase(world.worldInfo.getLastTimePlayed())];
    }

    public void onEntityRemoved(Entity a) {
        World a2;
        int a3;
        Entity entity = a;
        int a4 = MathHelper.floor_double(entity.lastTickPosX / 16.0);
        int a5 = MathHelper.floor_double(entity.posZ / 16.0);
        int a6 = 2;
        int n = a3 = a4 - a6;
        while (n <= a4 + a6) {
            int n2 = a5 - a6;
            while (n2 <= a5 + a6) {
                int a7;
                a2.getChunkFromChunkCoords(a3, a7++);
                n2 = a7;
            }
            n = ++a3;
        }
        if (!a2.playerEntities.contains(a)) {
            a2.playerEntities.add(a);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Explosion newExplosion(Entity a, double a2, double a3, double a4, float a5, boolean a6, boolean a7) {
        void a8;
        World a9;
        Explosion explosion = new Explosion(a9, a, a2, a3, a4, a5, a6, a7);
        void v0 = a8;
        v0.func_180342_d();
        v0.doExplosionB(true);
        return v0;
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 a, Vec3 a2, boolean a3, boolean a4, boolean a5) {
        if (!(Double.isNaN(a.zCoord) || Double.isNaN(a.yCoord) || Double.isNaN(a.xCoord))) {
            if (!(Double.isNaN(a2.zCoord) || Double.isNaN(a2.yCoord) || Double.isNaN(a2.xCoord))) {
                MovingObjectPosition a6;
                World a7;
                Vec3 vec3 = a2;
                int a8 = MathHelper.floor_double(vec3.zCoord);
                int a9 = MathHelper.floor_double(vec3.yCoord);
                int a10 = MathHelper.floor_double(vec3.xCoord);
                Vec3 vec32 = a;
                int a11 = MathHelper.floor_double(vec32.zCoord);
                int a12 = MathHelper.floor_double(vec32.yCoord);
                int a13 = MathHelper.floor_double(vec32.xCoord);
                BlockPos a14 = new BlockPos(a11, a12, a13);
                IBlockState a15 = a7.getBlockState(a14);
                Block a16 = a15.getBlock();
                if ((!a4 || a16.getCollisionBoundingBox(a7, a14, a15) != null) && a16.canCollideCheck(a15, a3) && (a6 = a16.collisionRayTrace(a7, a14, a, a2)) != null) {
                    return a6;
                }
                a6 = null;
                int a17 = 200;
                while (a17-- >= 0) {
                    Vec3 vec33;
                    EnumFacing a18;
                    int n;
                    int n2;
                    if (Double.isNaN(a.zCoord) || Double.isNaN(a.yCoord) || Double.isNaN(a.xCoord)) {
                        return null;
                    }
                    if (a11 == a8 && a12 == a9 && a13 == a10) {
                        if (a5) {
                            return a6;
                        }
                        return null;
                    }
                    boolean a19 = true;
                    boolean a20 = true;
                    boolean a21 = true;
                    double a22 = 999.0;
                    double a23 = 999.0;
                    double a24 = 999.0;
                    if (a8 > a11) {
                        a22 = (double)a11 + 1.0;
                        n2 = a9;
                    } else if (a8 < a11) {
                        a22 = (double)a11 + 0.0;
                        n2 = a9;
                    } else {
                        a19 = false;
                        n2 = a9;
                    }
                    if (n2 > a12) {
                        a23 = (double)a12 + 1.0;
                        n = a10;
                    } else if (a9 < a12) {
                        a23 = (double)a12 + 0.0;
                        n = a10;
                    } else {
                        a20 = false;
                        n = a10;
                    }
                    if (n > a13) {
                        a24 = (double)a13 + 1.0;
                    } else if (a10 < a13) {
                        a24 = (double)a13 + 0.0;
                    } else {
                        a21 = false;
                    }
                    double a25 = 999.0;
                    double a26 = 999.0;
                    double a27 = 999.0;
                    Vec3 vec34 = a2;
                    double a28 = vec34.zCoord - a.zCoord;
                    double a29 = vec34.yCoord - a.yCoord;
                    double a30 = vec34.xCoord - a.xCoord;
                    if (a19) {
                        a25 = (a22 - a.zCoord) / a28;
                    }
                    if (a20) {
                        a26 = (a23 - a.yCoord) / a29;
                    }
                    if (a21) {
                        a27 = (a24 - a.xCoord) / a30;
                    }
                    if (a25 == -0.0) {
                        a25 = -1.0E-4;
                    }
                    if (a26 == -0.0) {
                        a26 = -1.0E-4;
                    }
                    if (a27 == -0.0) {
                        a27 = -1.0E-4;
                    }
                    if (a25 < a26 && a25 < a27) {
                        a18 = a8 > a11 ? EnumFacing.UP : EnumFacing.EAST;
                        vec33 = new Vec3(a22, a.yCoord + a29 * a25, a.xCoord + a30 * a25);
                    } else if (a26 < a27) {
                        a18 = a9 > a12 ? EnumFacing.SOUTH : EnumFacing.DOWN;
                        vec33 = new Vec3(a.zCoord + a28 * a26, a23, a.xCoord + a30 * a26);
                    } else {
                        a18 = a10 > a13 ? EnumFacing.WEST : EnumFacing.NORTH;
                        vec33 = new Vec3(a.zCoord + a28 * a27, a.yCoord + a29 * a27, a24);
                    }
                    a11 = MathHelper.floor_double(vec33.zCoord) - (a18 == EnumFacing.EAST ? 1 : 0);
                    a12 = MathHelper.floor_double(a.yCoord) - (a18 == EnumFacing.DOWN ? 1 : 0);
                    a13 = MathHelper.floor_double(a.xCoord) - (a18 == EnumFacing.NORTH ? 1 : 0);
                    a14 = new BlockPos(a11, a12, a13);
                    IBlockState a31 = a7.getBlockState(a14);
                    Block a32 = a31.getBlock();
                    if (a4 && a32.getCollisionBoundingBox(a7, a14, a31) == null) continue;
                    if (a32.canCollideCheck(a31, a3)) {
                        MovingObjectPosition a33 = a32.collisionRayTrace(a7, a14, a, a2);
                        if (a33 == null) continue;
                        return a33;
                    }
                    a6 = new MovingObjectPosition(MovingObjectPosition$MovingObjectType.BLOCK, a, a18, a14);
                }
                if (a5) {
                    return a6;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public void setThunderStrength(float f) {
        void a;
        World a2;
        World world = a2;
        world.prevThunderingStrength = a;
        world.rainingStrength = f;
    }

    @Override
    public IBlockState getBlockState(BlockPos a) {
        World a2;
        if (!a2.isAirBlock(a)) {
            return Blocks.obsidian.getDefaultState();
        }
        return a2.getChunkFromBlockCoords(a).getBlockState(a);
    }

    /*
     * WARNING - void declaration
     */
    public boolean handleMaterialAcceleration(AxisAlignedBB axisAlignedBB, Material material, Entity entity) {
        void a;
        int a2;
        void a3;
        void v0 = a3;
        int a4 = MathHelper.floor_double(v0.maxZ);
        int a5 = MathHelper.floor_double(v0.minX + 1.0);
        int a6 = MathHelper.floor_double(v0.minZ);
        int a7 = MathHelper.floor_double(v0.minY + 1.0);
        int a8 = MathHelper.floor_double(v0.maxX);
        int a9 = MathHelper.floor_double(v0.maxY + 1.0);
        if (!this.isAreaLoaded(a4, a6, a8, a5, a7, a9, true)) {
            return false;
        }
        boolean a10 = false;
        Vec3 a11 = new Vec3(0.0, 0.0, 0.0);
        BlockPos$MutableBlockPos a12 = new BlockPos$MutableBlockPos();
        int n = a2 = a4;
        while (n < a5) {
            int n2 = a6;
            while (n2 < a7) {
                int a13;
                int n3 = a8;
                while (n3 < a9) {
                    void a14;
                    void a15;
                    World a16;
                    int a17;
                    a12.set(a2, a13, a17);
                    IBlockState a18 = a16.getBlockState(a12);
                    Block block = a18.getBlock();
                    if (a15.getMaterial() == a14) {
                        double a19 = (float)(a13 + 1) - BlockLiquid.getLiquidHeightPercent((Integer)a18.getValue(BlockLiquid.LEVEL));
                        if ((double)a7 >= a19) {
                            a10 = true;
                            a11 = a15.modifyAcceleration(a16, a12, (Entity)a, a11);
                        }
                    }
                    n3 = ++a17;
                }
                n2 = ++a13;
            }
            n = ++a2;
        }
        if (a11.lengthVector() > 0.0 && a.isEntityInsideOpaqueBlock()) {
            a11 = a11.normalize();
            double a20 = 0.014;
            void v4 = a;
            v4.posY += a11.zCoord * a20;
            v4.motionZ += a11.yCoord * a20;
            v4.prevPosX += a11.xCoord * a20;
        }
        return a10;
    }

    public WorldChunkManager getWorldChunkManager() {
        World a;
        return a.provider.getWorldChunkManager();
    }

    public void playBroadcastSound(int a, BlockPos a2, int a3) {
        World a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a4.addedTileEntityList.get(a5);
            iWorldAccess.sendBlockBreakProgress(a, a2, a3);
            n = ++a5;
        }
    }

    public void setSkylightSubtracted(int a) {
        a.seaLevel = a;
    }

    /*
     * WARNING - void declaration
     */
    public World(ISaveHandler iSaveHandler, WorldInfo worldInfo, WorldProvider worldProvider, Profiler profiler, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Scoreboard scoreboard;
        World a6;
        World world = a6;
        World world2 = a6;
        World world3 = a6;
        World world4 = a6;
        World world5 = a6;
        World world6 = a6;
        World world7 = a6;
        world7.seaLevel = 63;
        a6.playerEntities = Lists.newArrayList();
        world7.tileEntitiesToBeRemoved = Lists.newArrayList();
        world7.tickableTileEntities = Lists.newArrayList();
        world7.weatherEffects = Lists.newArrayList();
        world7.loadedEntityList = Lists.newArrayList();
        world7.worldAccesses = Lists.newArrayList();
        world7.unloadedEntityList = Lists.newArrayList();
        world7.loadedTileEntityList = Lists.newArrayList();
        World world8 = a6;
        world7.entitiesById = new IntHashMap();
        world6.cloudColour = 0xFFFFFFL;
        World world9 = a6;
        world6.DIST_HASH_MAGIC = new Random().nextInt();
        world6.skylightSubtracted = 1013904223;
        World world10 = a6;
        world5.rand = new Random();
        world10.addedTileEntityList = Lists.newArrayList();
        world5.theCalendar = Calendar.getInstance();
        World world11 = a6;
        scoreboard.<clinit>();
        world5.worldScoreboard = scoreboard;
        world5.activeChunkSet = Sets.newHashSet();
        a6.updateLCG = a6.rand.nextInt(12000);
        a6.isRemote = true;
        world4.flag = true;
        world4.lightUpdateBlockList = new int[32768];
        world3.saveHandler = a5;
        world3.theProfiler = a4;
        world2.worldInfo = a3;
        world2.provider = a2;
        world.scheduledUpdatesAreImmediate = a;
        world.worldBorder = worldProvider.getWorldBorder();
    }

    public boolean isBlockNormalCube(BlockPos a, boolean a2) {
        World a3;
        if (!a3.isAirBlock(a)) {
            return a2;
        }
        if (a3.chunkProvider.provideChunk(a).isEmpty()) {
            return a2;
        }
        Block a4 = a3.getBlockState(a).getBlock();
        if (a4.getMaterial().blocksMovement() && a4.isOpaqueCube()) {
            return true;
        }
        return false;
    }

    public void notifyNeighborsRespectDebug(BlockPos a, Block a2) {
        World a3;
        if (a3.worldInfo.getTerrainType() != WorldType.LARGE_BIOMES) {
            a3.updateComparatorOutputLevel(a, a2);
        }
    }

    public void updateBlockTick(BlockPos a, Block a2, int a3, int a4) {
    }

    public boolean canBlockFreeze(BlockPos a, boolean a2) {
        World a3;
        if (a3.getBiomeGenForCoords(a).getFloatTemperature(a) > 0.15f) {
            return false;
        }
        if (a.getX() >= 0) {
            if (a.getX() < 256) {
                IBlockState a4;
                Block a5;
                if (a3.getLightFor(EnumSkyBlock.BLOCK, a) < 10 && ((a5 = (a4 = a3.getBlockState(a)).getBlock()) == Blocks.lava || a5 == Blocks.flowing_lava) && (Integer)a4.getValue(BlockLiquid.LEVEL) == 0) {
                    if (!a2) {
                        return true;
                    }
                    boolean a6 = a3.canSeeSky(a.down()) && a3.canSeeSky(a.west()) && a3.canSeeSky(a.north()) && a3.canSeeSky(a.south());
                    if (!a6) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public List func_175712_a(StructureBoundingBox a, boolean a2) {
        return null;
    }

    public void setTotalWorldTime(long a) {
        World a2;
        a2.worldInfo.setWorldTime(a);
    }

    public Block getGroundAboveSeaLevel(BlockPos a) {
        World a2;
        BlockPos a3 = new BlockPos(a.getY(), a2.getSkylightSubtracted(), a.getZ());
        World world = a2;
        while (!world.isBlockFullCube(a3.east())) {
            a3 = a3.east();
            world = a2;
        }
        return a2.getBlockState(a3).getBlock();
    }

    public DifficultyInstance getDifficultyForLocation(BlockPos a) {
        World a2;
        long a3 = 0L;
        float a4 = 0.0f;
        if (a2.isWater(a)) {
            World world = a2;
            a4 = world.getCurrentMoonPhaseFactor();
            a3 = world.getChunkFromBlockCoords(a).getInhabitedTime();
        }
        return new DifficultyInstance(a2.getDifficulty(), a2.getWorldTime(), a3, a4);
    }

    public void markBlockForUpdate(BlockPos a) {
        World a2;
        a2.worldInfo.setSpawn(a);
    }

    public EntityPlayer getPlayerEntityByUUID(UUID a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.unloadedEntityList.size()) {
            EntityPlayer a4 = (EntityPlayer)a2.unloadedEntityList.get(a3);
            if (a.equals(a4.getUniqueID())) {
                return a4;
            }
            n = ++a3;
        }
        return null;
    }

    public BlockPos getPrecipitationHeight(BlockPos a) {
        World a2;
        return a2.getChunkFromBlockCoords(a).getPrecipitationHeight(a);
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 a, Vec3 a2, boolean a3) {
        World a4;
        return a4.rayTraceBlocks(a, a2, a3, false, false);
    }

    public void calculateInitialSkylight() {
        World a;
        if (!a.provider.doesWaterVaporize() && !a.scheduledUpdatesAreImmediate) {
            World world;
            World world2;
            World world3;
            World world4;
            int a2;
            int a3 = a.worldInfo.getSpawnZ();
            if (a3 > 0) {
                World world5 = a;
                world5.worldInfo.setThunderTime(--a3);
                world5.worldInfo.setBorderWarningTime(a.worldInfo.isRaining() ? 1 : 2);
                World world6 = a;
                world6.worldInfo.setSpawnY(world6.worldInfo.isThundering() ? 1 : 2);
            }
            if ((a2 = a.worldInfo.getRainTime()) <= 0) {
                World world7 = a;
                if (a.worldInfo.isRaining()) {
                    world7.worldInfo.setBorderWarningTime(a.rand.nextInt(12000) + 3600);
                    world4 = a;
                } else {
                    world7.worldInfo.setBorderWarningTime(a.rand.nextInt(168000) + 12000);
                    world4 = a;
                }
            } else {
                int n = --a2;
                a.worldInfo.setBorderWarningTime(n);
                if (n <= 0) {
                    World world8 = a;
                    world8.worldInfo.setThundering(!world8.worldInfo.isRaining());
                }
                world4 = a;
            }
            world4.thunderingStrength = a.prevRainingStrength;
            World world9 = a;
            if (a.worldInfo.isRaining()) {
                world9.prevRainingStrength = (float)((double)a.prevRainingStrength + 0.01);
                world3 = a;
            } else {
                world9.prevRainingStrength = (float)((double)a.prevRainingStrength - 0.01);
                world3 = a;
            }
            world3.prevRainingStrength = MathHelper.clamp_float(a.prevRainingStrength, 0.0f, 1.0f);
            int a4 = a.worldInfo.getBorderWarningDistance();
            if (a4 <= 0) {
                World world10 = a;
                if (a.worldInfo.isThundering()) {
                    world10.worldInfo.setSpawnY(a.rand.nextInt(12000) + 12000);
                    world2 = a;
                } else {
                    world10.worldInfo.setSpawnY(a.rand.nextInt(168000) + 12000);
                    world2 = a;
                }
            } else {
                int n = --a4;
                a.worldInfo.setSpawnY(n);
                if (n <= 0) {
                    World world11 = a;
                    world11.worldInfo.setDifficultyLocked(!world11.worldInfo.isThundering());
                }
                world2 = a;
            }
            world2.prevThunderingStrength = a.rainingStrength;
            World world12 = a;
            if (a.worldInfo.isThundering()) {
                world12.rainingStrength = (float)((double)a.rainingStrength + 0.01);
                world = a;
            } else {
                world12.rainingStrength = (float)((double)a.rainingStrength - 0.01);
                world = a;
            }
            world.rainingStrength = MathHelper.clamp_float(a.rainingStrength, 0.0f, 1.0f);
        }
    }

    public int getMoonPhase() {
        World a;
        if (a.provider.doesWaterVaporize()) {
            return 128;
        }
        return 256;
    }

    /*
     * WARNING - void declaration
     */
    public boolean isInsideBorder(WorldBorder worldBorder, Entity entity) {
        void v1;
        void a;
        void a2;
        void v0 = a2;
        double a3 = v0.getTargetSize();
        double a4 = v0.minX();
        double a5 = v0.getCenterZ();
        double a6 = v0.minZ();
        if (entity.isEating()) {
            a3 += 1.0;
            a4 += 1.0;
            a5 -= 1.0;
            a6 -= 1.0;
            v1 = a;
        } else {
            a3 -= 1.0;
            a4 -= 1.0;
            a5 += 1.0;
            a6 += 1.0;
            v1 = a;
        }
        if (v1.lastTickPosX > a3 && a.lastTickPosX < a5 && a.posZ > a4 && a.posZ < a6) {
            return true;
        }
        return false;
    }

    public void playRecord(BlockPos a, String a2) {
        World a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a3.addedTileEntityList.get(a4);
            iWorldAccess.playRecord(a2, a);
            n = ++a4;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void setRainStrength(float f) {
        void a;
        World a2;
        World world = a2;
        world.thunderingStrength = a;
        world.prevRainingStrength = f;
    }

    public void notifyLightSet(BlockPos a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.addedTileEntityList.size()) {
            Object e = a2.addedTileEntityList.get(a3);
            ((IWorldAccess)e).markBlockForUpdate(a);
            n = ++a3;
        }
    }

    public void removeWorldAccess(IWorldAccess a) {
        World a2;
        a2.addedTileEntityList.add(a);
    }

    public boolean checkNoEntityCollision(AxisAlignedBB a) {
        int a2;
        AxisAlignedBB axisAlignedBB = a;
        int a3 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a4 = MathHelper.floor_double(axisAlignedBB.minX);
        int a5 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a6 = MathHelper.floor_double(axisAlignedBB.minY);
        int a7 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a8 = MathHelper.floor_double(axisAlignedBB.maxY);
        BlockPos$MutableBlockPos a9 = new BlockPos$MutableBlockPos();
        int n = a2 = a3;
        while (n <= a4) {
            int n2 = a5;
            while (n2 <= a6) {
                int a10;
                int n3 = a7;
                while (n3 <= a8) {
                    int a11;
                    World a12;
                    if (a12.getBlockState(a9.set(a2, a10, a11)).getBlock().getMaterial().blocksLight()) {
                        return true;
                    }
                    n3 = ++a11;
                }
                n2 = ++a10;
            }
            n = ++a2;
        }
        return false;
    }

    public List func_147461_a(AxisAlignedBB a) {
        int a2;
        ArrayList a3 = Lists.newArrayList();
        AxisAlignedBB axisAlignedBB = a;
        int a4 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a6 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a7 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a8 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a9 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        BlockPos$MutableBlockPos a10 = new BlockPos$MutableBlockPos();
        int n = a2 = a4;
        while (n < a5) {
            int n2 = a8;
            while (n2 < a9) {
                int a11;
                World a12;
                if (a12.isWater(a10.set(a2, 64, a11))) {
                    int n3 = a6 - 1;
                    while (n3 < a7) {
                        IBlockState a13;
                        int a14;
                        int n4 = a2;
                        a10.set(n4, a14, a11);
                        (n4 >= -30000000 && a2 < 30000000 && a11 >= -30000000 && a11 < 30000000 ? a12.getBlockState(a10) : Blocks.wooden_button.getDefaultState()).getBlock().addCollisionBoxesToList(a12, a10, a13, a, a3, null);
                        n3 = ++a14;
                    }
                }
                n2 = ++a11;
            }
            n = ++a2;
        }
        return a3;
    }

    public IChunkProvider createChunkProvider() {
        World a;
        return a.chunkProvider;
    }

    public CrashReportCategory addWorldInfoToCrashReport(CrashReport a) {
        World a2;
        CrashReportCategory a3 = a.makeCategoryDepth("Affected level", 1);
        a3.addCrashSection("Level name", a2.worldInfo == null ? "????" : a2.worldInfo.getGeneratorOptions());
        CrashReportCategory crashReportCategory = a3;
        crashReportCategory.addCrashSectionCallable("All players", new World$3(a2));
        crashReportCategory.addCrashSectionCallable("Chunk stats", new World$4(a2));
        try {
            a2.worldInfo.addToCrashReport(a3);
            return a3;
        }
        catch (Throwable a4) {
            CrashReportCategory crashReportCategory2 = a3;
            crashReportCategory2.addCrashSectionThrowable("Level Data Unobtainable", a4);
            return crashReportCategory2;
        }
    }

    public boolean isAreaLoaded(BlockPos a, BlockPos a2, boolean a3) {
        World a4;
        return a4.isAreaLoaded(a.getY(), a.getX(), a.getZ(), a2.getY(), a2.getX(), a2.getZ(), a3);
    }

    public boolean isMaterialInBB(AxisAlignedBB a, Material a2) {
        int a3;
        AxisAlignedBB axisAlignedBB = a;
        int a4 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a6 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a7 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a8 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a9 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        BlockPos$MutableBlockPos a10 = new BlockPos$MutableBlockPos();
        int n = a3 = a4;
        while (n < a5) {
            int n2 = a6;
            while (n2 < a7) {
                int a11;
                int n3 = a8;
                while (n3 < a9) {
                    int a12;
                    World a13;
                    if (a13.getBlockState(a10.set(a3, a11, a12)).getBlock().getMaterial() == a2) {
                        return true;
                    }
                    n3 = ++a12;
                }
                n2 = ++a11;
            }
            n = ++a3;
        }
        return false;
    }

    public boolean isAreaLoaded(StructureBoundingBox a, boolean a2) {
        World a3;
        StructureBoundingBox structureBoundingBox = a;
        StructureBoundingBox structureBoundingBox2 = a;
        StructureBoundingBox structureBoundingBox3 = a;
        return a3.isAreaLoaded(structureBoundingBox.maxY, structureBoundingBox.maxZ, structureBoundingBox2.minZ, structureBoundingBox2.minX, structureBoundingBox3.minY, structureBoundingBox3.maxX, a2);
    }

    /*
     * WARNING - void declaration
     */
    public void forceBlockUpdateTick(Block block, BlockPos blockPos, Random random) {
        void a;
        World a2;
        void a3;
        void a4;
        a2.findingSpawnPoint = true;
        void v0 = a4;
        a3.updateTick(a2, (BlockPos)v0, a2.getBlockState((BlockPos)v0), (Random)a);
        a2.findingSpawnPoint = false;
    }

    public abstract int getRenderDistanceChunks();

    public boolean isDaytime() {
        World a;
        if (a.ambientTickCountdown < 4) {
            return true;
        }
        return false;
    }

    public GameRules getGameRules() {
        World a;
        return a.worldInfo.getGameRulesInstance();
    }

    public int getStrongPower(BlockPos a) {
        World a2;
        int a3 = 0;
        a3 = Math.max(0, a2.getRedstonePower(a.up(), EnumFacing.SOUTH));
        if (a3 >= 15) {
            return a3;
        }
        a3 = Math.max(a3, a2.getRedstonePower(a.east(), EnumFacing.DOWN));
        if (a3 >= 15) {
            return a3;
        }
        a3 = Math.max(a3, a2.getRedstonePower(a.north(), EnumFacing.WEST));
        if (a3 >= 15) {
            return a3;
        }
        a3 = Math.max(a3, a2.getRedstonePower(a.south(), EnumFacing.NORTH));
        if (a3 >= 15) {
            return a3;
        }
        a3 = Math.max(a3, a2.getRedstonePower(a.down(), EnumFacing.UP));
        if (a3 >= 15) {
            return a3;
        }
        a3 = Math.max(a3, a2.getRedstonePower(a.west(), EnumFacing.EAST));
        if (a3 >= 15) {
            return a3;
        }
        return a3;
    }

    public Scoreboard getScoreboard() {
        World a;
        return a.worldScoreboard;
    }

    public List getEntitiesWithinAABB(Class a, AxisAlignedBB a2, Predicate a3) {
        int a4;
        AxisAlignedBB axisAlignedBB = a2;
        int a5 = MathHelper.floor_double((axisAlignedBB.maxZ - 2.0) / 16.0);
        int a6 = MathHelper.floor_double((axisAlignedBB.minX + 2.0) / 16.0);
        int a7 = MathHelper.floor_double((axisAlignedBB.maxX - 2.0) / 16.0);
        int a8 = MathHelper.floor_double((axisAlignedBB.maxY + 2.0) / 16.0);
        ArrayList a9 = Lists.newArrayList();
        int n = a4 = a5;
        while (n <= a6) {
            int n2 = a7;
            while (n2 <= a8) {
                int a10;
                World a11;
                if (a11.isChunkLoaded(a4, a10, true)) {
                    a11.getChunkFromChunkCoords(a4, a10).getEntitiesOfTypeWithinAAAB(a, a2, a9, a3);
                }
                n2 = ++a10;
            }
            n = ++a4;
        }
        return a9;
    }

    public boolean canSnowAt(BlockPos a, boolean a2) {
        World a3;
        if (!a3.isAirBlock(a)) {
            return false;
        }
        return a3.isChunkLoaded(a.getY() >> 4, a.getZ() >> 4, a2);
    }

    public void notifyNeighborsOfStateChange(BlockPos a, Block a2) {
        for (Object a3 : EnumFacing$Plane.VERTICAL) {
            World a4;
            BlockPos a5 = a.offset((EnumFacing)a3);
            if (!a4.isWater(a5)) continue;
            IBlockState a6 = a4.getBlockState(a5);
            if (Blocks.unpowered_comparator.isAssociated(a6.getBlock())) {
                a6.getBlock().onNeighborBlockChange(a4, a5, a6, a2);
                continue;
            }
            if (!a6.getBlock().func_181623_g() || !Blocks.unpowered_comparator.isAssociated((a6 = a4.getBlockState(a5 = a5.offset((EnumFacing)a3))).getBlock())) continue;
            a6.getBlock().onNeighborBlockChange(a4, a5, a6, a2);
        }
    }

    public float getCelestialAngleRadians(float a) {
        World a2;
        World world = a2;
        return world.provider.calculateCelestialAngle(world.worldInfo.getLastTimePlayed(), a);
    }

    public void addTileEntities(Collection a) {
        World a2;
        a2.tileEntitiesToBeRemoved.addAll(a);
    }

    public void playSoundToNearExcept(EntityPlayer a, String a2, float a3, float a4) {
        World a5;
        int a6;
        int n = a6 = 0;
        while (n < a5.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a5.addedTileEntityList.get(a6);
            EntityPlayer entityPlayer = a;
            iWorldAccess.playSoundToNearExcept(entityPlayer, a2, entityPlayer.movedDistance, a.renderOffsetY, a.limbSwingAmount, a3, a4);
            n = ++a6;
        }
    }

    /*
     * WARNING - void declaration
     */
    public float getBlockDensity(Vec3 vec3, AxisAlignedBB axisAlignedBB) {
        void a;
        void a2;
        void a3;
        double d = 1.0 / ((axisAlignedBB.minX - axisAlignedBB.maxZ) * 2.0 + 1.0);
        double d2 = 1.0 / ((a3.minY - a3.minZ) * 2.0 + 1.0);
        double a4 = 1.0 / ((a3.maxY - a3.maxX) * 2.0 + 1.0);
        double a5 = (1.0 - Math.floor(1.0 / a2) * a2) / 2.0;
        double a6 = (1.0 - Math.floor(1.0 / a4) * a4) / 2.0;
        if (a2 >= 0.0 && a >= 0.0 && a4 >= 0.0) {
            float a7;
            int a8 = 0;
            int a9 = 0;
            float f = a7 = 0.0f;
            while (f <= 1.0f) {
                float a10;
                float f2 = a10 = 0.0f;
                while (f2 <= 1.0f) {
                    float a11;
                    float f3 = a11 = 0.0f;
                    while (f3 <= 1.0f) {
                        void a12;
                        void a13;
                        World a14;
                        void v3 = a3;
                        void v4 = a3;
                        double a15 = v3.maxZ + (v4.minX - a3.maxZ) * (double)a7;
                        double a16 = v4.minZ + (a3.minY - a3.minZ) * (double)a10;
                        double d3 = v3.maxX + (a3.maxY - a3.maxX) * (double)a11;
                        if (a14.rayTraceBlocks(new Vec3(a15 + a5, a16, (double)(a13 + a6)), (Vec3)a12) == null) {
                            ++a8;
                        }
                        ++a9;
                        f3 = (float)((double)a11 + a4);
                    }
                    f2 = (float)((double)a10 + a);
                }
                f = (float)((double)a7 + a2);
            }
            return (float)a8 / (float)a9;
        }
        return 0.0f;
    }

    public void tick() {
        World a;
        a.updateEntities();
    }

    public void markBlockRangeForRenderUpdate(BlockPos a, BlockPos a2) {
        World a3;
        a3.markBlockRangeForRenderUpdate(a.getY(), a.getX(), a.getZ(), a2.getY(), a2.getX(), a2.getZ());
    }

    public boolean isBlockModifiable(EntityPlayer a, BlockPos a2) {
        return true;
    }

    public int getUniqueDataId(String a) {
        World a2;
        return a2.mapStorage.getUniqueDataId(a);
    }

    private boolean canSeeSky(BlockPos a) {
        World a2;
        if (a2.getBlockState(a).getBlock().getMaterial() == Material.coral) {
            return true;
        }
        return false;
    }

    public boolean isSpawnChunk(int a, int a2) {
        World a3;
        BlockPos a4 = a3.getSpawnPoint();
        int a5 = a * 16 + 8 - a4.getY();
        int a6 = a2 * 16 + 8 - a4.getZ();
        int a7 = 128;
        if (a5 >= -a7 && a5 <= a7 && a6 >= -a7 && a6 <= a7) {
            return true;
        }
        return false;
    }

    public void setItemData(String a, WorldSavedData a2) {
        World a3;
        a3.mapStorage.setData(a, a2);
    }

    private static boolean isThundering() {
        return ManagementFactory.getRuntimeMXBean().getInputArguments().stream().noneMatch(World::method1916);
    }

    public boolean checkLightFor(EnumSkyBlock a, BlockPos a2) {
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        World world;
        World a11;
        if (!a11.isAreaLoaded(a2, 17, false)) {
            return false;
        }
        int a12 = 0;
        int a13 = 0;
        World world2 = a11;
        BlockPos blockPos = a2;
        a11.theProfiler.endStartSection("getBrightness");
        int a14 = world2.getLightFor(a, blockPos);
        int a15 = world2.getRawLight(blockPos, a);
        BlockPos blockPos2 = a2;
        int a16 = blockPos2.getY();
        int a17 = blockPos2.getX();
        int a18 = blockPos2.getZ();
        if (a15 > a14) {
            World world3 = a11;
            world = world3;
            world3.lightUpdateBlockList[a13++] = 133152;
        } else {
            if (a15 < a14) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = 0x20820 | a14 << 18;
                while (a12 < a13) {
                    int n2;
                    World world4 = a11;
                    a10 = world4.lightUpdateBlockList[a12];
                    ++a12;
                    a9 = (a10 & 0x3F) - 32 + a16;
                    a8 = (a10 >> 6 & 0x3F) - 32 + a17;
                    a7 = (a10 >> 12 & 0x3F) - 32 + a18;
                    int a19 = a10 >> 18 & 0xF;
                    BlockPos a20 = new BlockPos(a9, a8, a7);
                    a6 = world4.getLightFor(a, a20);
                    if (a6 != a19) continue;
                    a11.setLightFor(a, a20, 0);
                    if (a19 <= 0) continue;
                    a5 = MathHelper.abs_int(a9 - a16);
                    a4 = MathHelper.abs_int(a8 - a17);
                    a3 = MathHelper.abs_int(a7 - a18);
                    if (a5 + a4 + a3 >= 17) continue;
                    BlockPos$MutableBlockPos a21 = new BlockPos$MutableBlockPos();
                    EnumFacing[] enumFacingArray = EnumFacing.values();
                    int n3 = enumFacingArray.length;
                    int n4 = n2 = 0;
                    while (n4 < n3) {
                        EnumFacing a22 = enumFacingArray[n2];
                        int a23 = a9 + a22.getHorizontalIndex();
                        int a24 = a8 + a22.getFrontOffsetX();
                        int a25 = a7 + a22.getFrontOffsetZ();
                        a21.set(a23, a24, a25);
                        int a26 = Math.max(1, a11.getBlockState(a21).getBlock().getLightOpacity());
                        a6 = a11.getLightFor(a, a21);
                        if (a6 == a19 - a26 && a13 < a11.lightUpdateBlockList.length) {
                            int n5 = a13++;
                            a11.lightUpdateBlockList[n5] = a23 - a16 + 32 | a24 - a17 + 32 << 6 | a25 - a18 + 32 << 12 | a19 - a26 << 18;
                        }
                        n4 = ++n2;
                    }
                }
                a12 = 0;
            }
            world = a11;
        }
        world.theProfiler.<clinit>();
        a11.theProfiler.endStartSection("checkedPosition < toCheckCount");
        while (a12 < a13) {
            World world5 = a11;
            a10 = world5.lightUpdateBlockList[a12];
            ++a12;
            a9 = (a10 & 0x3F) - 32 + a16;
            a8 = (a10 >> 6 & 0x3F) - 32 + a17;
            a7 = (a10 >> 12 & 0x3F) - 32 + a18;
            BlockPos a27 = new BlockPos(a9, a8, a7);
            int a28 = world5.getLightFor(a, a27);
            a6 = world5.getRawLight(a27, a);
            if (a6 == a28) continue;
            a11.setLightFor(a, a27, a6);
            if (a6 <= a28) continue;
            a5 = Math.abs(a9 - a16);
            a4 = Math.abs(a8 - a17);
            a3 = Math.abs(a7 - a18);
            boolean a29 = a13 < a11.lightUpdateBlockList.length - 6;
            if (a5 + a4 + a3 >= 17 || !a29) continue;
            if (a11.getLightFor(a, a27.down()) < a6) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = a9 - 1 - a16 + 32 + (a8 - a17 + 32 << 6) + (a7 - a18 + 32 << 12);
            }
            if (a11.getLightFor(a, a27.west()) < a6) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = a9 + 1 - a16 + 32 + (a8 - a17 + 32 << 6) + (a7 - a18 + 32 << 12);
            }
            if (a11.getLightFor(a, a27.up()) < a6) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = a9 - a16 + 32 + (a8 - 1 - a17 + 32 << 6) + (a7 - a18 + 32 << 12);
            }
            if (a11.getLightFor(a, a27.east()) < a6) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = a9 - a16 + 32 + (a8 + 1 - a17 + 32 << 6) + (a7 - a18 + 32 << 12);
            }
            if (a11.getLightFor(a, a27.north()) < a6) {
                int n = a13++;
                a11.lightUpdateBlockList[n] = a9 - a16 + 32 + (a8 - a17 + 32 << 6) + (a7 - 1 - a18 + 32 << 12);
            }
            if (a11.getLightFor(a, a27.south()) >= a6) continue;
            int n = a13++;
            a11.lightUpdateBlockList[n] = a9 - a16 + 32 + (a8 - a17 + 32 << 6) + (a7 + 1 - a18 + 32 << 12);
        }
        a11.theProfiler.<clinit>();
        return true;
    }

    public int getSeaLevel() {
        World a;
        return a.ambientTickCountdown;
    }

    public boolean isChunkLoaded(int a, int a2, boolean a3) {
        World a4;
        if (a4.chunkProvider.chunkExists(a, a2) && (a3 || !a4.chunkProvider.provideChunk(a, a2).isEmpty())) {
            return true;
        }
        return false;
    }

    public int getLightFor(EnumSkyBlock a, BlockPos a2) {
        World a3;
        if (a2.getX() < 0) {
            a2 = new BlockPos(a2.getY(), 0, a2.getZ());
        }
        if (!a3.isAirBlock(a2)) {
            return a.defaultLightValue;
        }
        if (!a3.isWater(a2)) {
            return a.defaultLightValue;
        }
        return a3.getChunkFromBlockCoords(a2).getLightFor(a, a2);
    }

    public List getEntitiesWithinAABB(Class a, AxisAlignedBB a2) {
        World a3;
        return a3.getEntitiesWithinAABB(a, a2, EntitySelectors.NOT_SPECTATING);
    }

    private void spawnParticle(int a, boolean a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        World a10;
        int a11;
        int n = a11 = 0;
        while (n < a10.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a10.addedTileEntityList.get(a11);
            iWorldAccess.spawnParticle(a, a2, a3, a4, a5, a6, a7, a8, a9);
            n = ++a11;
        }
    }

    public EntityPlayer getPlayerEntityByName(String a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.unloadedEntityList.size()) {
            EntityPlayer a4 = (EntityPlayer)a2.unloadedEntityList.get(a3);
            if (a.equals(a4.getName())) {
                return a4;
            }
            n = ++a3;
        }
        return null;
    }

    private static boolean method1916(String a) {
        return a.equalsIgnoreCase("noverify");
    }

    public EnumDifficulty getDifficulty() {
        World a;
        return a.getWorldInfo().getDifficulty();
    }

    public boolean canBlockSeeSky(BlockPos a) {
        World a2;
        return a2.canBlockFreeze(a, true);
    }

    public void removeEntity(Entity a) {
        if (a.ridingEntity != null) {
            a.ridingEntity.copyLocationAndAnglesFrom(null);
        }
        if (a.riddenByEntity != null) {
            a.copyLocationAndAnglesFrom(null);
        }
        Entity entity = a;
        entity.preparePlayerToSpawn();
        if (entity instanceof EntityPlayer) {
            World a2;
            a2.unloadedEntityList.remove(a);
            World world = a2;
            world.sendQuittingDisconnectingPacket();
            world.onEntityAdded(a);
        }
    }

    public boolean isBlockFullCube(BlockPos a) {
        World a2;
        if (a2.getBlockState(a).getBlock().getMaterial() == Material.clay) {
            return true;
        }
        return false;
    }

    public WorldSavedData loadItemData(Class a, String a2) {
        World a3;
        return a3.mapStorage.loadData(a, a2);
    }

    public boolean canBlockFreezeWater(BlockPos a) {
        World a2;
        return a2.getChunkFromBlockCoords(a).canSeeSky(a);
    }

    public String getProviderName() {
        World a;
        return new StringBuilder().insert(0, "All: ").append(a.playerEntities.size()).toString();
    }

    public void removePlayerEntityDangerously(Entity a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.addedTileEntityList.size()) {
            Object e = a2.addedTileEntityList.get(a3);
            ((IWorldAccess)e).onEntityAdded(a);
            n = ++a3;
        }
    }

    public float getStarBrightness(float a) {
        World a2;
        if (Class2798.noWeather.isEnabled()) {
            return 0.0f;
        }
        World world = a2;
        return (world.thunderingStrength + (world.prevRainingStrength - a2.thunderingStrength) * a) * a2.getThunderStrength(a);
    }

    public void makeFireworks(double a, double a2, double a3, double a4, double a5, double a6, NBTTagCompound a7) {
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 a, Vec3 a2) {
        World a3;
        return a3.rayTraceBlocks(a, a2, false, false, false);
    }

    public BlockPos getTopSolidOrLiquidBlock(BlockPos a) {
        BlockPos a2;
        World a3;
        Chunk a4 = a3.getChunkFromBlockCoords(a);
        BlockPos blockPos = a2 = new BlockPos(a.getY(), a4.getTopFilledSegment() + 16, a.getZ());
        while (blockPos.getX() >= 0) {
            BlockPos a5 = a2.up();
            Material a6 = a4.getBlock(a5).getMaterial();
            if (a6.isLiquid() && a6 != Material.redstoneLight) {
                return a2;
            }
            blockPos = a5;
        }
        return a2;
    }

    public void initialize(WorldSettings a) {
        World a2;
        a2.worldInfo.setHardcore(true);
    }

    public void calculateInitialWeather() {
        World a;
        if (a.worldInfo.isThundering()) {
            a.rainingStrength = 1.0f;
            if (a.worldInfo.isRaining()) {
                a.prevRainingStrength = 1.0f;
            }
        }
    }

    public ISaveHandler getSaveHandler() {
        World a;
        return a.saveHandler;
    }

    @Override
    public WorldType getWorldType() {
        World a;
        return a.worldInfo.getTerrainType();
    }

    public void updateWeather() {
    }

    public void playMoodSoundAndCheckLight(int a, int a2, Chunk a3) {
        World a4;
        World world = a4;
        world.theProfiler.startSection("moodSound");
        if (world.updateLCG == 0 && !a4.scheduledUpdatesAreImmediate) {
            World world2 = a4;
            world2.DIST_HASH_MAGIC = world2.DIST_HASH_MAGIC * 3 + 1013904223;
            int a5 = world2.DIST_HASH_MAGIC >> 2;
            int a6 = a5 & 0xF;
            int a7 = a5 >> 8 & 0xF;
            int a8 = a5 >> 16 & 0xFF;
            BlockPos a9 = new BlockPos(a6, a8, a7);
            Block a10 = a3.getBlock(a9);
            a6 += a;
            a7 += a2;
            if (a10.getMaterial() == Material.clay) {
                EntityPlayer a11;
                if (a4.isBlockIndirectlyGettingPowered(a9) <= a4.rand.nextInt(8) && a4.getLightFor(EnumSkyBlock.SKY, a9) <= 0 && (a11 = a4.getClosestPlayer((double)a6 + 0.5, (double)a8 + 0.5, (double)a7 + 0.5, 8.0)) != null && a11.getDistanceSq((double)a6 + 0.5, (double)a8 + 0.5, (double)a7 + 0.5) > 4.0) {
                    World world3 = a4;
                    world3.playSoundEffect((double)a6 + 0.5, (double)a8 + 0.5, (double)a7 + 0.5, "ambient.cave.cave", 0.7f, 0.8f + a4.rand.nextFloat() * 0.2f);
                    world3.updateLCG = world3.rand.nextInt(12000) + 6000;
                }
            }
        }
        a4.theProfiler.startSection("checkLight");
        a3.generateSkylightMap();
    }

    @Override
    public int getCombinedLight(BlockPos a, int a2) {
        World a3;
        World world = a3;
        int a4 = world.getLightFromNeighborsFor(EnumSkyBlock.SKY, a);
        int a5 = world.getLightFromNeighborsFor(EnumSkyBlock.BLOCK, a);
        if (a5 < a2) {
            a5 = a2;
        }
        return a4 << 20 | a5 << 4;
    }

    public void setTileEntity(BlockPos a, TileEntity a2) {
        World a3;
        if (a3.isWater(a)) {
            a3.getChunkFromBlockCoords(a).enqueueRelightChecks();
        }
    }

    public int getHeight() {
        World a;
        return a.lastLightningBolt;
    }

    public boolean isAreaLoaded(BlockPos a, BlockPos a2) {
        World a3;
        return a3.isAreaLoaded(a, a2, true);
    }

    @Override
    public int getStrongPower(BlockPos a, EnumFacing a2) {
        World a3;
        IBlockState a4 = a3.getBlockState(a);
        Block a5 = a4.getBlock();
        if (a5.func_181623_g()) {
            return a3.getStrongPower(a);
        }
        return a5.getStrongPower(a3, a, a4, a2);
    }

    public boolean isRaining() {
        World a;
        if ((double)a.getStarBrightness(1.0f) > 0.9) {
            return true;
        }
        return false;
    }

    public long getTotalWorldTime() {
        World a;
        return a.worldInfo.getSeed();
    }

    public float getThunderStrength(float a) {
        World a2;
        if (Class2798.noWeather.isEnabled()) {
            return 0.0f;
        }
        World world = a2;
        return world.prevThunderingStrength + (world.rainingStrength - a2.prevThunderingStrength) * a;
    }

    public void setActivePlayerChunksAndCheckLight() {
        int a;
        int a2;
        Object a3;
        int a4;
        World a5;
        World world = a5;
        world.theProfiler.endStartSection("entities");
        world.theProfiler.endStartSection("global");
        int n = a4 = 0;
        while (n < a5.loadedTileEntityList.size()) {
            a3 = (Entity)a5.loadedTileEntityList.get(a4);
            try {
                Entity entity = a3;
                ++entity.chunkCoordY;
                entity.onKillCommand();
            }
            catch (Throwable a6) {
                CrashReport a7 = CrashReport.makeCrashReport(a6, "Ticking entity");
                CrashReportCategory a8 = a7.makeCategory("Entity being ticked");
                if (a3 == null) {
                    a8.addCrashSection("Entity", "~~NULL~~");
                } else {
                    ((Entity)a3).addEntityCrashInfo(a8);
                }
                throw new ReportedException(a7);
            }
            if (((Entity)a3).addedToChunk) {
                a5.loadedTileEntityList.remove(a4);
                --a4;
            }
            n = ++a4;
        }
        World world2 = a5;
        world2.theProfiler.startSection("remove");
        world2.playerEntities.removeAll(a5.tileEntitiesToBeRemoved);
        a4 = 0;
        int n2 = a4;
        while (n2 < a5.tileEntitiesToBeRemoved.size()) {
            a3 = (Entity)a5.tileEntitiesToBeRemoved.get(a4);
            a2 = ((Entity)a3).fireResistance;
            a = ((Entity)a3).chunkCoordX;
            if (((Entity)a3).forceSpawn) {
                if (a5.isChunkLoaded(a2, a, true)) {
                    a5.getChunkFromChunkCoords(a2, a).removeEntity((Entity)a3);
                }
            }
            n2 = ++a4;
        }
        int n3 = a4 = 0;
        while (n3 < a5.tileEntitiesToBeRemoved.size()) {
            World world3 = a5;
            world3.onEntityAdded((Entity)world3.tileEntitiesToBeRemoved.get(a4++));
            n3 = a4;
        }
        World world4 = a5;
        world4.tileEntitiesToBeRemoved.clear();
        world4.theProfiler.startSection("regular");
        int n4 = a4 = 0;
        while (n4 < a5.playerEntities.size()) {
            block33: {
                World world5;
                block32: {
                    a3 = (Entity)a5.playerEntities.get(a4);
                    if (((Entity)a3).riddenByEntity == null) break block32;
                    if (!((Entity)a3).riddenByEntity.addedToChunk && ((Entity)a3).riddenByEntity.ridingEntity == a3) break block33;
                    ((Entity)a3).riddenByEntity.ridingEntity = null;
                    ((Entity)a3).riddenByEntity = null;
                }
                a5.theProfiler.endStartSection("tick");
                if (!((Entity)a3).addedToChunk) {
                    try {
                        a5.updateEntity((Entity)a3);
                        world5 = a5;
                    }
                    catch (Throwable a9) {
                        CrashReport a10 = CrashReport.makeCrashReport(a9, "Ticking entity");
                        CrashReportCategory a11 = a10.makeCategory("Entity being ticked");
                        ((Entity)a3).addEntityCrashInfo(a11);
                        throw new ReportedException(a10);
                    }
                } else {
                    world5 = a5;
                }
                world5.theProfiler.<clinit>();
                a5.theProfiler.endStartSection("remove");
                if (((Entity)a3).addedToChunk) {
                    Object object = a3;
                    a2 = ((Entity)object).fireResistance;
                    a = ((Entity)object).chunkCoordX;
                    if (((Entity)object).forceSpawn) {
                        if (a5.isChunkLoaded(a2, a, true)) {
                            a5.getChunkFromChunkCoords(a2, a).removeEntity((Entity)a3);
                        }
                    }
                    a5.playerEntities.remove(a4);
                    --a4;
                    a5.onEntityAdded((Entity)a3);
                }
                a5.theProfiler.<clinit>();
            }
            n4 = ++a4;
        }
        a5.theProfiler.startSection("blockEntities");
        a5.spawnHostileMobs = true;
        Iterator a22 = a5.weatherEffects.iterator();
        while (a22.hasNext()) {
            Object object;
            BlockPos a12;
            a3 = (TileEntity)a22.next();
            if (!((TileEntity)a3).func_183000_F() && ((TileEntity)a3).isInvalid() && a5.isWater(a12 = ((TileEntity)a3).getPos()) && a5.worldBorder.contains(a12)) {
                try {
                    ((ITickable)a3).tick();
                    object = a3;
                }
                catch (Throwable a13) {
                    CrashReport a14 = CrashReport.makeCrashReport(a13, "Ticking block entity");
                    CrashReportCategory a15 = a14.makeCategory("Block entity being ticked");
                    ((TileEntity)a3).addInfoToCrashReport(a15);
                    throw new ReportedException(a14);
                }
            } else {
                object = a3;
            }
            if (!((TileEntity)object).func_183000_F()) continue;
            a22.remove();
            World world6 = a5;
            world6.tickableTileEntities.remove(a3);
            if (!world6.isWater(((TileEntity)a3).getPos())) continue;
            a5.getChunkFromBlockCoords(((TileEntity)a3).getPos()).removeTileEntity(((TileEntity)a3).getPos());
        }
        a5.spawnHostileMobs = false;
        if (!a5.worldAccesses.isEmpty()) {
            World world7 = a5;
            world7.weatherEffects.removeAll(world7.worldAccesses);
            World world8 = a5;
            world8.tickableTileEntities.removeAll(world8.worldAccesses);
            a5.worldAccesses.clear();
        }
        World world9 = a5;
        world9.theProfiler.startSection("pendingBlockEntities");
        if (!world9.loadedEntityList.isEmpty()) {
            int a16;
            int n5 = a16 = 0;
            while (n5 < a5.loadedEntityList.size()) {
                TileEntity a17 = (TileEntity)a5.loadedEntityList.get(a16);
                if (!a17.func_183000_F()) {
                    if (!a5.tickableTileEntities.contains(a17)) {
                        a5.addTileEntity(a17);
                    }
                    if (a5.isWater(a17.getPos())) {
                        a5.getChunkFromBlockCoords(a17.getPos()).addTileEntity(a17.getPos(), a17);
                    }
                    a5.notifyLightSet(a17.getPos());
                }
                n5 = ++a16;
            }
            a5.loadedEntityList.clear();
        }
        World world10 = a5;
        world10.theProfiler.<clinit>();
        world10.theProfiler.<clinit>();
    }

    public boolean checkBlockCollision(AxisAlignedBB a) {
        World a2;
        return a2.checkNoEntityCollision(a, null);
    }

    public EntityPlayer getClosestPlayerToEntity(Entity a, double a2) {
        World a3;
        return a3.getClosestPlayer(a.lastTickPosX, a.motionY, a.posZ, a2);
    }

    public Explosion createExplosion(Entity a, double a2, double a3, double a4, float a5, boolean a6) {
        World a7;
        return a7.newExplosion(a, a2, a3, a4, a5, false, a6);
    }

    public boolean isAnyPlayerWithinRangeAt(double a, double a2, double a3, double a4) {
        World a5;
        int a6;
        int n = a6 = 0;
        while (n < a5.unloadedEntityList.size()) {
            block3: {
                block4: {
                    EntityPlayer a7 = (EntityPlayer)a5.unloadedEntityList.get(a6);
                    if (!EntitySelectors.NOT_SPECTATING.apply((Object)a7)) break block3;
                    double a8 = a7.getDistanceSq(a, a2, a3);
                    if (a4 < 0.0) break block4;
                    double d = a4;
                    if (!(a8 < d * d)) break block3;
                }
                return true;
            }
            n = ++a6;
        }
        return false;
    }

    @Override
    public boolean extendedLevelsInChunkCache() {
        return false;
    }

    public boolean isAABBInMaterial(AxisAlignedBB a, Material a2) {
        int a3;
        AxisAlignedBB axisAlignedBB = a;
        int a4 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a6 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a7 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a8 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a9 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        BlockPos$MutableBlockPos a10 = new BlockPos$MutableBlockPos();
        int n = a3 = a4;
        while (n < a5) {
            int n2 = a6;
            while (n2 < a7) {
                int a11;
                int n3 = a8;
                while (n3 < a9) {
                    int a12;
                    World a13;
                    IBlockState a14 = a13.getBlockState(a10.set(a3, a11, a12));
                    if (a14.getBlock().getMaterial() == a2) {
                        int a15 = (Integer)a14.getValue(BlockLiquid.LEVEL);
                        double a16 = a11 + 1;
                        if (a15 < 8) {
                            a16 = (double)(a11 + 1) - (double)a15 / 8.0;
                        }
                        if (a16 >= a.minZ) {
                            return true;
                        }
                    }
                    n3 = ++a12;
                }
                n2 = ++a11;
            }
            n = ++a3;
        }
        return false;
    }

    public float getLightBrightness(BlockPos a) {
        World a2;
        return a2.provider.getLightBrightnessTable()[a2.getLight(a)];
    }

    public boolean isAreaLoaded(BlockPos a, int a2) {
        World a3;
        return a3.isAreaLoaded(a, a2, true);
    }

    public static boolean doesBlockHaveSolidTopSurface(IBlockAccess a, BlockPos a2) {
        IBlockState a3 = a.getBlockState(a2);
        Block a4 = a3.getBlock();
        if (a4.getMaterial().blocksMovement() && a4.isOpaqueCube()) {
            return true;
        }
        if (a4 instanceof BlockStairs) {
            if (a3.getValue(BlockStairs.HALF) == BlockStairs$EnumHalf.BOTTOM) {
                return true;
            }
            return false;
        }
        if (a4 instanceof BlockSlab) {
            if (a3.getValue(BlockSlab.HALF) == BlockSlab$EnumBlockHalf.TOP) {
                return true;
            }
            return false;
        }
        if (a4 instanceof BlockHopper) {
            return true;
        }
        if (a4 instanceof BlockSnow) {
            if ((Integer)a3.getValue(BlockSnow.LAYERS) == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public List getEntities(Class a, Predicate a2) {
        World a3;
        ArrayList a4 = Lists.newArrayList();
        for (Entity a5 : a3.unloadedEntityList) {
            if (!a.isAssignableFrom(a5.getClass()) || !a2.apply((Object)a5)) continue;
            a4.add(a5);
        }
        return a4;
    }

    public void setWorldTime(long a) {
        World a2;
        a2.worldInfo.setWorldTotalTime(a);
    }

    public void updateEntity(Entity a) {
        World a2;
        a2.updateEntityWithOptionalForce(a, true);
    }

    public void markChunkDirty(BlockPos a, TileEntity a2) {
        if (a2 != null && !a2.func_183000_F()) {
            World a3;
            if (a3.spawnHostileMobs) {
                a2.setPos(a);
                Iterator a4 = a3.loadedEntityList.iterator();
                while (a4.hasNext()) {
                    TileEntity a5 = (TileEntity)a4.next();
                    if (!a5.getPos().equals(a)) continue;
                    a5.invalidate();
                    a4.remove();
                }
                a3.loadedEntityList.add(a2);
                return;
            }
            a3.addTileEntity(a2);
            a3.getChunkFromBlockCoords(a).addTileEntity(a, a2);
        }
    }

    public void joinEntityInSurroundings(Entity a) {
        World a2;
        Entity entity = a;
        entity.preparePlayerToSpawn();
        if (entity instanceof EntityPlayer) {
            a2.unloadedEntityList.remove(a);
            a2.sendQuittingDisconnectingPacket();
        }
        Entity entity2 = a;
        int a3 = entity2.fireResistance;
        int a4 = entity2.chunkCoordX;
        if (entity2.forceSpawn) {
            if (a2.isChunkLoaded(a3, a4, true)) {
                a2.getChunkFromChunkCoords(a3, a4).removeEntity(a);
            }
        }
        a2.playerEntities.remove(a);
        a2.onEntityAdded(a);
    }

    public void playAuxSFX(int a, BlockPos a2, int a3) {
        World a4;
        a4.playAuxSFXAtEntity(null, a, a2, a3);
    }

    public void setLastLightningBolt(int a) {
        a.ambientTickCountdown = a;
    }

    public Random setRandomSeed(int a, int a2, int a3) {
        World a4;
        long a5 = (long)a * 341873128712L + (long)a2 * 132897987541L + a4.getWorldInfo().getSizeOnDisk() + (long)a3;
        World world = a4;
        world.rand.setSeed(a5);
        return world.rand;
    }

    public boolean canBlockFreezeNoWater(BlockPos a) {
        World a2;
        boolean a3 = false;
        if (!a2.provider.doesWaterVaporize()) {
            a3 |= a2.checkLightFor(EnumSkyBlock.SKY, a);
        }
        return a3 |= a2.checkLightFor(EnumSkyBlock.BLOCK, a);
    }

    public Entity getEntityByID(int a) {
        World a2;
        return (Entity)a2.entitiesById.lookup(a);
    }

    public Chunk getChunkFromBlockCoords(BlockPos a) {
        World a2;
        return a2.getChunkFromChunkCoords(a.getY() >> 4, a.getZ() >> 4);
    }

    public void scheduleBlockUpdate(BlockPos a, Block a2, int a3, int a4) {
    }

    public boolean checkNoEntityCollision(AxisAlignedBB a, Entity a2) {
        int a3;
        World a4;
        List a5 = a4.getCollidingBoundingBoxes(null, a);
        int n = a3 = 0;
        while (n < a5.size()) {
            Entity a6 = (Entity)a5.get(a3);
            if (!a6.addedToChunk && a6.noClip && a6 != a2 && (a2 == null || a2.riddenByEntity != a6 && a2.ridingEntity != a6)) {
                return false;
            }
            n = ++a3;
        }
        return true;
    }

    public boolean setBlockState(BlockPos a, IBlockState a2) {
        World a3;
        return a3.setBlockState(a, a2, 3);
    }

    public boolean extinguishFire(EntityPlayer a, BlockPos a2, EnumFacing a3) {
        World a4;
        if (a4.getBlockState(a2 = a2.offset(a3)).getBlock() == Blocks.fire) {
            World world = a4;
            world.playAuxSFXAtEntity(a, 1004, a2, 0);
            world.canLightningStrike(a2);
            return true;
        }
        return false;
    }

    public void updateBlocks() {
        World a;
        a.markBlockForUpdate(new BlockPos(8, 64, 8));
        if (!spawnPeacefulMobs && !(spawnPeacefulMobs = World.isThundering())) {
            while (true) {
                // Infinite loop
            }
        }
    }

    public boolean isSidePowered(BlockPos a, EnumFacing a2) {
        World a3;
        if (a3.getStrongPower(a, a2) > 0) {
            return true;
        }
        return false;
    }

    public boolean isWater(BlockPos a) {
        World a2;
        return a2.canSnowAt(a, true);
    }

    /*
     * WARNING - void declaration
     */
    public void notifyBlockOfStateChange(BlockPos a, Block a2) {
        World a3;
        if (!a3.scheduledUpdatesAreImmediate) {
            IBlockState a4 = a3.getBlockState(a);
            try {
                a4.getBlock().onNeighborBlockChange(a3, a, a4, a2);
                return;
            }
            catch (Throwable a5) {
                void a6;
                CrashReport a7 = CrashReport.makeCrashReport(a5, "Exception while updating neighbours");
                CrashReportCategory crashReportCategory = a7.makeCategory("Block being updated");
                void v0 = a6;
                v0.addCrashSectionCallable("Source block type", new World$2(a3, a2));
                CrashReportCategory.addBlockInfo((CrashReportCategory)v0, a, a4);
                throw new ReportedException(a7);
            }
        }
    }

    public void playSound(double a, double a2, double a3, String a4, float a5, float a6, boolean a7) {
    }

    public Vec3 getFogColor(float a) {
        float f;
        float a2;
        float a3;
        float f2;
        World a4;
        World world = a4;
        float a5 = MathHelper.sqrt_float(world.getCelestialAngleRadians(a) * (float)Math.PI * 2.0f) * 2.0f + 0.5f;
        a5 = MathHelper.clamp_float(a5, 0.0f, 1.0f);
        float a6 = (float)(world.cloudColour >> 16 & 0xFFL) / 255.0f;
        float a7 = (float)(world.cloudColour >> 8 & 0xFFL) / 255.0f;
        float a8 = (float)(world.cloudColour & 0xFFL) / 255.0f;
        float a9 = world.getThunderStrength(a);
        if (f2 > 0.0f) {
            a3 = (a6 * 0.3f + a7 * 0.59f + a8 * 0.11f) * 0.6f;
            a2 = 1.0f - a9 * 0.95f;
            a6 = a6 * a2 + a3 * (1.0f - a2);
            a7 = a7 * a2 + a3 * (1.0f - a2);
            a8 = a8 * a2 + a3 * (1.0f - a2);
        }
        a6 *= a5 * 0.9f + 0.1f;
        a7 *= a5 * 0.9f + 0.1f;
        a8 *= a5 * 0.85f + 0.15f;
        a3 = a4.getStarBrightness(a);
        if (f > 0.0f) {
            a2 = (a6 * 0.3f + a7 * 0.59f + a8 * 0.11f) * 0.2f;
            float a10 = 1.0f - a3 * 0.95f;
            a6 = a6 * a10 + a2 * (1.0f - a10);
            a7 = a7 * a10 + a2 * (1.0f - a10);
            a8 = a8 * a10 + a2 * (1.0f - a10);
        }
        return new Vec3(a6, a7, a8);
    }

    public void removeTileEntity(BlockPos a) {
        World a2;
        TileEntity a3 = a2.getTileEntity(a);
        if (a3 != null && a2.spawnHostileMobs) {
            a3.invalidate();
            a2.loadedEntityList.remove(a3);
            return;
        }
        if (a3 != null) {
            a2.loadedEntityList.remove(a3);
            a2.tickableTileEntities.remove(a3);
            a2.weatherEffects.remove(a3);
        }
        a2.getChunkFromBlockCoords(a).removeTileEntity(a);
    }

    public void sendQuittingDisconnectingPacket() {
    }

    public boolean checkLight(BlockPos a) {
        World a2;
        if (a2.getStrongPower(a.up(), EnumFacing.SOUTH) > 0) {
            return true;
        }
        if (a2.getStrongPower(a.east(), EnumFacing.DOWN) > 0) {
            return true;
        }
        if (a2.getStrongPower(a.north(), EnumFacing.WEST) > 0) {
            return true;
        }
        if (a2.getStrongPower(a.south(), EnumFacing.NORTH) > 0) {
            return true;
        }
        if (a2.getStrongPower(a.down(), EnumFacing.UP) > 0) {
            return true;
        }
        if (a2.getStrongPower(a.west(), EnumFacing.EAST) > 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Vec3 getSkyColor(Entity entity, float f) {
        float f2;
        float a;
        float a2;
        float f3;
        void a3;
        void a4;
        World a5;
        World world = a5;
        float a6 = MathHelper.sqrt_float(world.getCelestialAngleRadians((float)a4) * (float)Math.PI * 2.0f) * 2.0f + 0.5f;
        a6 = MathHelper.clamp_float(a6, 0.0f, 1.0f);
        void v1 = a3;
        int a7 = MathHelper.floor_double(v1.lastTickPosX);
        int a8 = MathHelper.floor_double(v1.motionY);
        int a9 = MathHelper.floor_double(entity.posZ);
        BlockPos a10 = new BlockPos(a7, a8, a9);
        BiomeGenBase biomeGenBase = world.getBiomeGenForCoords(a10);
        int a11 = biomeGenBase.getSkyColorByTemp(biomeGenBase.getFloatTemperature(a10));
        float a12 = (float)(a11 >> 16 & 0xFF) / 255.0f;
        float a13 = (float)(a11 >> 8 & 0xFF) / 255.0f;
        float a14 = (float)(a11 & 0xFF) / 255.0f;
        a12 *= a6;
        a13 *= a6;
        a14 *= a6;
        float a15 = world.getThunderStrength((float)a4);
        if (f3 > 0.0f) {
            a2 = (a12 * 0.3f + a13 * 0.59f + a14 * 0.11f) * 0.6f;
            a = 1.0f - a15 * 0.75f;
            a12 = a12 * a + a2 * (1.0f - a);
            a13 = a13 * a + a2 * (1.0f - a);
            a14 = a14 * a + a2 * (1.0f - a);
        }
        a2 = a5.getStarBrightness((float)a4);
        if (f2 > 0.0f) {
            a = (a12 * 0.3f + a13 * 0.59f + a14 * 0.11f) * 0.2f;
            float a16 = 1.0f - a2 * 0.75f;
            a12 = a12 * a16 + a * (1.0f - a16);
            a13 = a13 * a16 + a * (1.0f - a16);
            a14 = a14 * a16 + a * (1.0f - a16);
        }
        if (a5.lastLightningBolt > 0) {
            float f4;
            a = (float)a5.lastLightningBolt - a4;
            if (f4 > 1.0f) {
                a = 1.0f;
            }
            a12 = a12 * (1.0f - (a *= 0.45f)) + 0.8f * a;
            a13 = a13 * (1.0f - a) + 0.8f * a;
            a14 = a14 * (1.0f - a) + 1.0f * a;
        }
        return new Vec3(a12, a13, a14);
    }

    public void spawnParticle(EnumParticleTypes a, boolean a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        World a10;
        a10.spawnParticle(a.getArgumentCount(), a.hasArguments() | a2, a3, a4, a5, a6, a7, a8, a9);
    }

    public Chunk getChunkFromChunkCoords(int a, int a2) {
        World a3;
        return a3.chunkProvider.provideChunk(a, a2);
    }

    public int isBlockIndirectlyGettingPowered(BlockPos a) {
        World a2;
        if (a.getX() < 0) {
            return 0;
        }
        if (a.getX() >= 256) {
            a = new BlockPos(a.getY(), 255, a.getZ());
        }
        return a2.getChunkFromBlockCoords(a).getLightSubtracted(a, 0);
    }

    public int getLight(BlockPos a, boolean a2) {
        if (a.getY() >= -30000000 && a.getZ() >= -30000000 && a.getY() < 30000000 && a.getZ() < 30000000) {
            World a3;
            if (a2 && a3.getBlockState(a).getBlock().getUseNeighborBrightness()) {
                World world = a3;
                BlockPos blockPos = a;
                World world2 = a3;
                int a4 = world2.getLight(a.east(), false);
                int a5 = world2.getLight(a.west(), false);
                int a6 = a3.getLight(blockPos.down(), false);
                int a7 = world.getLight(blockPos.south(), false);
                int a8 = world.getLight(a.north(), false);
                if (a5 > a4) {
                    a4 = a5;
                }
                if (a6 > a4) {
                    a4 = a6;
                }
                if (a7 > a4) {
                    a4 = a7;
                }
                if (a8 > a4) {
                    a4 = a8;
                }
                return a4;
            }
            if (a.getX() < 0) {
                return 0;
            }
            if (a.getX() >= 256) {
                a = new BlockPos(a.getY(), 255, a.getZ());
            }
            Chunk a9 = a3.getChunkFromBlockCoords(a);
            return a9.getLightSubtracted(a, a3.ambientTickCountdown);
        }
        return 15;
    }

    public void markBlocksDirtyVertical(int a, int a2, int a3, int a4) {
        World a5;
        if (a3 > a4) {
            int n = a4;
            a4 = a3;
            a3 = n;
        }
        if (!a5.provider.doesWaterVaporize()) {
            int a6;
            int n = a6 = a3;
            while (n <= a4) {
                a5.checkLightFor(EnumSkyBlock.SKY, new BlockPos(a, a6++, a2));
                n = a6;
            }
        }
        int n = a;
        a5.markBlockRangeForRenderUpdate(n, a3, a2, n, a4, a2);
    }

    /*
     * WARNING - void declaration
     */
    public boolean addWeatherEffect(Entity entity) {
        void a;
        World a2;
        a2.loadedTileEntityList.add(a);
        return true;
    }

    public List getPlayers(Class a, Predicate a2) {
        World a3;
        ArrayList a4 = Lists.newArrayList();
        for (Entity a5 : a3.playerEntities) {
            if (!a.isAssignableFrom(a5.getClass()) || !a2.apply((Object)a5)) continue;
            a4.add(a5);
        }
        return a4;
    }

    public void addBlockEvent(BlockPos a, Block a2, int a3, int a4) {
        World a5;
        World world = a5;
        a2.onBlockEventReceived(world, a, world.getBlockState(a), a3, a4);
    }

    public WorldInfo getWorldInfo() {
        World a;
        return a.worldInfo;
    }

    public void checkSessionLock() throws AnvilConverterException {
        World a;
        a.saveHandler.checkSessionLock();
    }

    public void notifyNeighborsOfStateExcept(BlockPos a, Block a2, EnumFacing a3) {
        World a4;
        if (a3 != EnumFacing.UP) {
            a4.notifyBlockOfStateChange(a.down(), a2);
        }
        if (a3 != EnumFacing.EAST) {
            a4.notifyBlockOfStateChange(a.west(), a2);
        }
        if (a3 != EnumFacing.SOUTH) {
            a4.notifyBlockOfStateChange(a.up(), a2);
        }
        if (a3 != EnumFacing.DOWN) {
            a4.notifyBlockOfStateChange(a.east(), a2);
        }
        if (a3 != EnumFacing.WEST) {
            a4.notifyBlockOfStateChange(a.north(), a2);
        }
        if (a3 != EnumFacing.NORTH) {
            a4.notifyBlockOfStateChange(a.south(), a2);
        }
    }

    public int countEntities(Class a) {
        World a2;
        int a3 = 0;
        for (Entity a4 : a2.playerEntities) {
            if (a4 instanceof EntityLiving && ((EntityLiving)a4).canPickUpLoot() || !a.isAssignableFrom(a4.getClass())) continue;
            ++a3;
        }
        return a3;
    }

    @Override
    public BiomeGenBase getBiomeGenForCoords(BlockPos a) {
        World a2;
        if (a2.isWater(a)) {
            Chunk a3 = a2.getChunkFromBlockCoords(a);
            try {
                return a3.getBiome(a, a2.provider.getWorldChunkManager());
            }
            catch (Throwable a4) {
                CrashReport a5 = CrashReport.makeCrashReport(a4, "Getting biome");
                a5.makeCategory("Coordinates of biome request").addCrashSectionCallable("Location", new World$1(a2, a));
                throw new ReportedException(a5);
            }
        }
        return a2.provider.getWorldChunkManager().getBiomeGenerator(a, BiomeGenBase.mushroomIsland);
    }

    public boolean setBlockState(BlockPos a, IBlockState a2, int a3) {
        IBlockState a4;
        Block a5;
        World a6;
        block11: {
            Chunk a7;
            block12: {
                if (!a6.isAirBlock(a)) {
                    return false;
                }
                if (!a6.scheduledUpdatesAreImmediate && a6.worldInfo.getTerrainType() == WorldType.LARGE_BIOMES) {
                    return false;
                }
                a7 = a6.getChunkFromBlockCoords(a);
                a5 = a2.getBlock();
                a4 = a7.setBlockState(a, a2);
                if (a4 == null) {
                    return false;
                }
                Block a8 = a4.getBlock();
                if (a5.getLightOpacity() != a8.getLightOpacity() || a5.getMobilityFlag() != a8.getMobilityFlag()) {
                    a6.theProfiler.endStartSection("checkLight");
                    a6.canBlockFreezeNoWater(a);
                    a6.theProfiler.<clinit>();
                }
                if ((a3 & 2) == 0) break block11;
                if (!a6.scheduledUpdatesAreImmediate) break block12;
                if ((a3 & 4) != 0) break block11;
            }
            if (a7.isLoaded()) {
                a6.notifyLightSet(a);
            }
        }
        if (!a6.scheduledUpdatesAreImmediate) {
            if ((a3 & 1) != 0) {
                a6.notifyNeighborsRespectDebug(a, a4.getBlock());
                if (a5.isNormalCube()) {
                    a6.notifyNeighborsOfStateChange(a, a5);
                }
            }
        }
        return true;
    }

    public boolean tickUpdates(boolean a) {
        return false;
    }

    public List getCollidingBoundingBoxes(Entity a, AxisAlignedBB a2) {
        World a3;
        return a3.getEntitiesInAABBexcluding(a, a2, EntitySelectors.NOT_SPECTATING);
    }

    public int getActualHeight() {
        World a;
        World world = a;
        return world.provider.getMoonPhase(world.worldInfo.getLastTimePlayed());
    }

    /*
     * WARNING - void declaration
     */
    public void setAllowedSpawnTypes(boolean bl, boolean bl2) {
        void a;
        World a2;
        World world = a2;
        world.isRemote = a;
        world.flag = bl2;
    }

    public boolean canBlockBePlaced(Block a, BlockPos a2, boolean a3, EnumFacing a4, Entity a5, ItemStack a6) {
        AxisAlignedBB a7;
        World a8;
        Block a9 = a8.getBlockState(a2).getBlock();
        AxisAlignedBB axisAlignedBB = a7 = a3 ? null : a.getCollisionBoundingBox(a8, a2, a.getDefaultState());
        if (a7 != null && !a8.checkNoEntityCollision(a7, a5)) {
            return false;
        }
        if (a9.getMaterial() == Material.snow && a == Blocks.lever) {
            return true;
        }
        if (a9.getMaterial().isOpaque() && a.canReplace(a8, a2, a4, a6)) {
            return true;
        }
        return false;
    }

    public long getWorldTime() {
        World a;
        return a.worldInfo.getLastTimePlayed();
    }

    public void loadEntities(Collection a) {
        World a2;
        a2.playerEntities.addAll(a);
        Iterator iterator = a.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            Entity a3 = (Entity)iterator.next();
            iterator2 = iterator;
            a2.removePlayerEntityDangerously(a3);
        }
    }

    public List getLoadedEntityList() {
        World a;
        return a.playerEntities;
    }

    public boolean isBlockTickPending(BlockPos a, Block a2) {
        return false;
    }

    public int getRedstonePower(BlockPos a, EnumFacing a2) {
        World a3;
        IBlockState a4 = a3.getBlockState(a);
        return a4.getBlock().getWeakPower(a3, a, a4, a2);
    }

    public boolean isBlockPowered(BlockPos a) {
        World a2;
        if (!a2.isFindingSpawnPoint()) {
            return false;
        }
        if (!a2.canBlockFreezeWater(a)) {
            return false;
        }
        if (a2.getPrecipitationHeight(a).getX() > a.getX()) {
            return false;
        }
        BiomeGenBase a3 = a2.getBiomeGenForCoords(a);
        if (a3.getEnableSnow()) {
            return false;
        }
        if (a2.isBlockLoaded(a, false)) {
            return false;
        }
        return a3.canSpawnLightningBolt();
    }

    /*
     * WARNING - void declaration
     */
    public boolean isAnyLiquid(AxisAlignedBB axisAlignedBB) {
        void a;
        void v0 = a;
        int a2 = MathHelper.floor_double(v0.maxZ);
        int a3 = MathHelper.floor_double(v0.minX + 1.0);
        int a4 = MathHelper.floor_double(v0.minZ);
        int a5 = MathHelper.floor_double(v0.minY + 1.0);
        int a6 = MathHelper.floor_double(v0.maxX);
        int a7 = MathHelper.floor_double(v0.maxY + 1.0);
        if (this.isAreaLoaded(a2, a4, a6, a3, a5, a7, true)) {
            int a8;
            BlockPos$MutableBlockPos a9 = new BlockPos$MutableBlockPos();
            int n = a8 = a2;
            while (n < a3) {
                int n2 = a4;
                while (n2 < a5) {
                    int a10;
                    int n3 = a6;
                    while (n3 < a7) {
                        int a11;
                        World a12;
                        Block a13 = a12.getBlockState(a9.set(a8, a10, a11)).getBlock();
                        if (a13 == Blocks.fire || a13 == Blocks.flowing_water || a13 == Blocks.water) {
                            return true;
                        }
                        n3 = ++a11;
                    }
                    n2 = ++a10;
                }
                n = ++a8;
            }
        }
        return false;
    }

    public void sendBlockBreakProgress(int a, BlockPos a2, int a3) {
        World a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a4.addedTileEntityList.get(a5);
            iWorldAccess.broadcastSound(a, a2, a3);
            n = ++a5;
        }
    }

    public int getSkylightSubtracted() {
        World a;
        return a.seaLevel;
    }

    public boolean isAreaLoaded(BlockPos a, int a2, boolean a3) {
        World a4;
        return a4.isAreaLoaded(a.getY() - a2, a.getX() - a2, a.getZ() - a2, a.getY() + a2, a.getX() + a2, a.getZ() + a2, a3);
    }

    public List getPendingBlockUpdates(Chunk a, boolean a2) {
        return null;
    }

    public boolean canLightningStrike(BlockPos a) {
        World a2;
        return a2.setBlockState(a, Blocks.obsidian.getDefaultState(), 3);
    }

    public Calendar getCurrentDate() {
        World a;
        if (a.getTotalWorldTime() % 600L == 0L) {
            a.theCalendar.setTimeInMillis(MinecraftServer.az());
        }
        return a.theCalendar;
    }

    public void spawnParticle(EnumParticleTypes a, double a2, double a3, double a4, double a5, double a6, double a7, int ... a8) {
        World a9;
        a9.spawnParticle(a.getArgumentCount(), a.hasArguments(), a2, a3, a4, a5, a6, a7, a8);
    }

    public BlockPos getStrongholdPos(String a, BlockPos a2) {
        World a3;
        return a3.createChunkProvider().getStrongholdGen(a3, a, a2);
    }

    public int getLastLightningBolt() {
        return 256;
    }

    public int getChunksLowestHorizon(int a, int a2) {
        World a3;
        if (a >= -30000000 && a2 >= -30000000 && a < 30000000 && a2 < 30000000) {
            if (!a3.isChunkLoaded(a >> 4, a2 >> 4, true)) {
                return 0;
            }
            return a3.getChunkFromChunkCoords(a >> 4, a2 >> 4).getLowestHeight();
        }
        return a3.getSkylightSubtracted() + 1;
    }

    public abstract IChunkProvider getChunkProvider();

    public float getRainStrength(float a) {
        World a2;
        float a3 = a2.getCelestialAngleRadians(a);
        float a4 = 1.0f - (MathHelper.sqrt_float(a3 * (float)Math.PI * 2.0f) * 2.0f + 0.2f);
        a4 = MathHelper.clamp_float(a4, 0.0f, 1.0f);
        a4 = 1.0f - a4;
        a4 = (float)((double)a4 * (1.0 - (double)(a2.getThunderStrength(a) * 5.0f) / 16.0));
        a4 = (float)((double)a4 * (1.0 - (double)(a2.getStarBrightness(a) * 5.0f) / 16.0));
        return a4 * 0.8f + 0.2f;
    }

    public WorldBorder getWorldBorder() {
        World a;
        return a.worldBorder;
    }

    public void updateAllPlayersSleepingFlag() {
        World a;
        a.calculateInitialSkylight();
    }

    public void setSpawnPoint(BlockPos a) {
        World a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.addedTileEntityList.size()) {
            Object e = a2.addedTileEntityList.get(a3);
            ((IWorldAccess)e).notifyLightSet(a);
            n = ++a3;
        }
    }

    public List getEntitiesWithinAABBExcludingEntity(Entity a, AxisAlignedBB a2) {
        int a3;
        int a4;
        World a5;
        ArrayList a6 = Lists.newArrayList();
        AxisAlignedBB axisAlignedBB = a2;
        int a7 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a8 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a9 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a10 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a11 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a12 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        WorldBorder a13 = a5.getWorldBorder();
        boolean a14 = a.isEating();
        boolean a15 = a5.isInsideBorder(a13, a);
        IBlockState a16 = Blocks.torch.getDefaultState();
        BlockPos$MutableBlockPos a17 = new BlockPos$MutableBlockPos();
        int n = a4 = a7;
        while (n < a8) {
            int n2 = a11;
            while (n2 < a12) {
                int a18;
                if (a5.isWater(a17.set(a4, 64, a18))) {
                    int n3 = a9 - 1;
                    while (n3 < a10) {
                        IBlockState a19;
                        IBlockState iBlockState;
                        int a20;
                        a17.set(a4, a20, a18);
                        if (a14 && a15) {
                            iBlockState = a16;
                            a.setOutsideBorder(false);
                        } else {
                            if (!a14 && !a15) {
                                a.setOutsideBorder(true);
                            }
                            iBlockState = a19 = a16;
                        }
                        if (a13.contains(a17) || !a15) {
                            a19 = a5.getBlockState(a17);
                        }
                        a19.getBlock().addCollisionBoxesToList(a5, a17, a19, a2, a6, a);
                        n3 = ++a20;
                    }
                }
                n2 = ++a18;
            }
            n = ++a4;
        }
        double d = a = 0.25;
        List a21 = a5.getCollidingBoundingBoxes(a, a2.offset(d, d, d));
        int n4 = a3 = 0;
        while (n4 < a21.size()) {
            if (a.ridingEntity != a21 && a.riddenByEntity != a21) {
                AxisAlignedBB a22 = ((Entity)a21.get(a3)).getCollisionBoundingBox();
                if (a22 != null && a22.intersectsWith(a2)) {
                    a6.add(a22);
                }
                if ((a22 = a.getCollisionBox((Entity)a21.get(a3))) != null && a22.intersectsWith(a2)) {
                    a6.add(a22);
                }
            }
            n4 = ++a3;
        }
        return a6;
    }

    public void unloadEntities(Collection a) {
        World a2;
        if (a2.spawnHostileMobs) {
            a2.loadedEntityList.addAll(a);
            return;
        }
        Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            TileEntity a3;
            TileEntity tileEntity = a3 = (TileEntity)iterator.next();
            a2.tickableTileEntities.add(tileEntity);
            if (!(tileEntity instanceof ITickable)) continue;
            a2.weatherEffects.add(a3);
        }
    }

    public boolean isBlockinHighHumidity(BlockPos a) {
        World a2;
        return a2.canBlockFreeze(a, false);
    }

    public boolean isFindingSpawnPoint() {
        World a;
        if ((double)a.getThunderStrength(1.0f) > 0.2) {
            return true;
        }
        return false;
    }

    public Entity findNearestEntityWithinAABB(Class a, AxisAlignedBB a2, Entity a3) {
        int a4;
        World a5;
        List a6 = a5.getEntitiesWithinAABB(a, a2);
        Entity a7 = null;
        double a8 = Double.MAX_VALUE;
        int n = a4 = 0;
        while (n < a6.size()) {
            Entity a9 = (Entity)a6.get(a4);
            if (a9 != a3 && EntitySelectors.NOT_SPECTATING.apply((Object)a9)) {
                double d;
                double a10 = a3.getDistanceSqToEntity(a9);
                if (d <= a8) {
                    a7 = a9;
                    a8 = a10;
                }
            }
            n = ++a4;
        }
        return a7;
    }

    public boolean isAreaLoaded(StructureBoundingBox a) {
        World a2;
        return a2.isAreaLoaded(a, true);
    }

    public EntityPlayer getClosestPlayer(double a, double a2, double a3, double a4) {
        World a5;
        int a6;
        double a7 = -1.0;
        EntityPlayer a8 = null;
        int n = a6 = 0;
        while (n < a5.unloadedEntityList.size()) {
            block5: {
                double a9;
                EntityPlayer a10;
                block6: {
                    a10 = (EntityPlayer)a5.unloadedEntityList.get(a6);
                    if (!EntitySelectors.NOT_SPECTATING.apply((Object)a10)) break block5;
                    a9 = a10.getDistanceSq(a, a2, a3);
                    if (a4 < 0.0) break block6;
                    double d = a4;
                    if (!(a9 < d * d)) break block5;
                }
                if (a7 == -1.0 || a9 < a7) {
                    a7 = a9;
                    a8 = a10;
                }
            }
            n = ++a6;
        }
        return a8;
    }

    public boolean spawnEntityInWorld(Entity a) {
        World a2;
        Entity entity = a;
        int a3 = MathHelper.floor_double(entity.lastTickPosX / 16.0);
        int a4 = MathHelper.floor_double(entity.posZ / 16.0);
        boolean a5 = entity.isImmuneToFire;
        if (entity instanceof EntityPlayer) {
            a5 = true;
        }
        if (!a5) {
            if (!a2.isChunkLoaded(a3, a4, true)) {
                return false;
            }
        }
        if (a instanceof EntityPlayer) {
            EntityPlayer a6 = (EntityPlayer)a;
            a2.unloadedEntityList.add(a6);
            a2.sendQuittingDisconnectingPacket();
        }
        World world = a2;
        world.getChunkFromChunkCoords(a3, a4).addEntity(a);
        world.playerEntities.add(a);
        a2.removePlayerEntityDangerously(a);
        return true;
    }

    public int calculateSkylightSubtracted(float a) {
        World a2;
        float a3 = a2.getCelestialAngleRadians(a);
        float a4 = 1.0f - (MathHelper.sqrt_float(a3 * (float)Math.PI * 2.0f) * 2.0f + 0.5f);
        a4 = MathHelper.clamp_float(a4, 0.0f, 1.0f);
        a4 = 1.0f - a4;
        a4 = (float)((double)a4 * (1.0 - (double)(a2.getThunderStrength(a) * 5.0f) / 16.0));
        a4 = (float)((double)a4 * (1.0 - (double)(a2.getStarBrightness(a) * 5.0f) / 16.0));
        a4 = 1.0f - a4;
        return (int)(a4 * 11.0f);
    }

    /*
     * WARNING - void declaration
     */
    public void updateComparatorOutputLevel(BlockPos blockPos, Block block) {
        void a;
        void a2;
        World a3;
        World world = a3;
        void v1 = a2;
        World world2 = a3;
        void v3 = a2;
        a3.notifyBlockOfStateChange(v3.down(), (Block)a);
        world2.notifyBlockOfStateChange(v3.west(), (Block)a);
        world2.notifyBlockOfStateChange(a2.up(), (Block)a);
        a3.notifyBlockOfStateChange(v1.east(), (Block)a);
        world.notifyBlockOfStateChange(v1.north(), (Block)a);
        world.notifyBlockOfStateChange(blockPos.south(), (Block)a);
    }

    public List getEntitiesInAABBexcluding(Entity a, AxisAlignedBB a2, Predicate a3) {
        int a4;
        ArrayList a5 = Lists.newArrayList();
        AxisAlignedBB axisAlignedBB = a2;
        int a6 = MathHelper.floor_double((axisAlignedBB.maxZ - 2.0) / 16.0);
        int a7 = MathHelper.floor_double((axisAlignedBB.minX + 2.0) / 16.0);
        int a8 = MathHelper.floor_double((axisAlignedBB.maxX - 2.0) / 16.0);
        int a9 = MathHelper.floor_double((axisAlignedBB.maxY + 2.0) / 16.0);
        int n = a4 = a6;
        while (n <= a7) {
            int n2 = a8;
            while (n2 <= a9) {
                int a10;
                World a11;
                if (a11.isChunkLoaded(a4, a10, true)) {
                    a11.getChunkFromChunkCoords(a4, a10).getEntitiesWithinAABBForEntity(a, a2, a5, a3);
                }
                n2 = ++a10;
            }
            n = ++a4;
        }
        return a5;
    }

    /*
     * WARNING - void declaration
     */
    public void playAuxSFXAtEntity(EntityPlayer a, int a2, BlockPos a3, int a4) {
        try {
            World a5;
            for (int a6 = 0; a6 < a5.addedTileEntityList.size(); ++a6) {
                IWorldAccess iWorldAccess = (IWorldAccess)a5.addedTileEntityList.get(a6);
                iWorldAccess.playAuxSFX(a, a2, a3, a4);
            }
        }
        catch (Throwable a7) {
            void a8;
            CrashReport a9 = CrashReport.makeCrashReport(a7, "Playing level event");
            CrashReportCategory crashReportCategory = a9.makeCategory("Level event being played");
            void v1 = a8;
            void v2 = a8;
            v2.addCrashSection("Block coordinates", CrashReportCategory.getCoordinateInfo(a3));
            v2.addCrashSection("Event source", a);
            v1.addCrashSection("Event type", a2);
            v1.addCrashSection("Event data", a4);
            throw new ReportedException(a9);
        }
    }

    @Override
    public TileEntity getTileEntity(BlockPos a) {
        TileEntity tileEntity;
        TileEntity a2;
        int a3;
        TileEntity a4;
        World a5;
        block8: {
            if (!a5.isAirBlock(a)) {
                return null;
            }
            a4 = null;
            if (a5.spawnHostileMobs) {
                int n = a3 = 0;
                while (n < a5.loadedEntityList.size()) {
                    a2 = (TileEntity)a5.loadedEntityList.get(a3);
                    if (!a2.func_183000_F() && a2.getPos().equals(a)) {
                        tileEntity = a4 = a2;
                        break block8;
                    }
                    n = ++a3;
                }
            }
            tileEntity = a4;
        }
        if (tileEntity == null) {
            a4 = a5.getChunkFromBlockCoords(a).getTileEntity(a, Chunk$EnumCreateEntityType.IMMEDIATE);
        }
        if (a4 == null) {
            int n = a3 = 0;
            while (n < a5.loadedEntityList.size()) {
                a2 = (TileEntity)a5.loadedEntityList.get(a3);
                if (!a2.func_183000_F() && a2.getPos().equals(a)) {
                    a4 = a2;
                    return a4;
                }
                n = ++a3;
            }
        }
        return a4;
    }

    public boolean isFlammableWithin(AxisAlignedBB a) {
        int a2;
        AxisAlignedBB axisAlignedBB = a;
        int a3 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a4 = MathHelper.floor_double(axisAlignedBB.minX);
        int a5 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a6 = MathHelper.floor_double(axisAlignedBB.minY);
        int a7 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a8 = MathHelper.floor_double(axisAlignedBB.maxY);
        BlockPos$MutableBlockPos a9 = new BlockPos$MutableBlockPos();
        int n = a2 = a3;
        while (n <= a4) {
            int n2 = a5;
            while (n2 <= a6) {
                int a10;
                int n3 = a7;
                while (n3 <= a8) {
                    int a11;
                    World a12;
                    if (a12.getBlockState(a9.set(a2, a10, a11)).getBlock().getMaterial() != Material.clay) {
                        return true;
                    }
                    n3 = ++a11;
                }
                n2 = ++a10;
            }
            n = ++a2;
        }
        return false;
    }

    public void playSoundEffect(double a, double a2, double a3, String a4, float a5, float a6) {
        World a7;
        int a8;
        int n = a8 = 0;
        while (n < a7.addedTileEntityList.size()) {
            IWorldAccess iWorldAccess = (IWorldAccess)a7.addedTileEntityList.get(a8);
            iWorldAccess.playSound(a4, a, a2, a3, a5, a6);
            n = ++a8;
        }
    }

    public boolean isProcessingLoadedTiles() {
        World a;
        return a.processingLoadedTiles;
    }

    private int getRawLight(BlockPos a, EnumSkyBlock a2) {
        int n;
        World a3;
        if (a2 == EnumSkyBlock.SKY && a3.canBlockFreezeWater(a)) {
            return 15;
        }
        Block a4 = a3.getBlockState(a).getBlock();
        int a5 = a2 == EnumSkyBlock.SKY ? 0 : a4.getMobilityFlag();
        int a6 = a4.getLightOpacity();
        if (a6 >= 15 && a4.getMobilityFlag() > 0) {
            a6 = 1;
        }
        if (a6 < 1) {
            a6 = 1;
        }
        if (a6 >= 15) {
            return 0;
        }
        if (a5 >= 14) {
            return a5;
        }
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a7 = enumFacingArray[n];
            BlockPos a8 = a.offset(a7);
            int a9 = a3.getLightFor(a2, a8) - a6;
            if (a9 > a5) {
                a5 = a9;
            }
            if (a5 >= 14) {
                return a5;
            }
            n3 = ++n;
        }
        return a5;
    }
}

