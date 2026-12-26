/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.world;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLiving$SpawnPlacementType;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.chunk.Chunk;

public final class SpawnerAnimals {
    private static final int MOB_COUNT_DIV = (int)Math.pow(17.0, 2.0);
    private final Set eligibleChunksForSpawning = Sets.newHashSet();

    public SpawnerAnimals() {
        SpawnerAnimals a;
    }

    public static boolean canCreatureTypeSpawnAtLocation(EntityLiving$SpawnPlacementType a, World a2, BlockPos a3) {
        if (!a2.getWorldBorder().contains(a3)) {
            return false;
        }
        Block a4 = a2.getBlockState(a3).getBlock();
        if (a == EntityLiving$SpawnPlacementType.IN_AIR) {
            if (a4.getMaterial().blocksLight() && a2.getBlockState(a3.up()).getBlock().getMaterial().blocksLight() && !a2.getBlockState(a3.east()).getBlock().func_181623_g()) {
                return true;
            }
            return false;
        }
        BlockPos a5 = a3.up();
        if (!World.doesBlockHaveSolidTopSurface(a2, a5)) {
            return false;
        }
        Block a6 = a2.getBlockState(a5).getBlock();
        boolean a7 = a6 != Blocks.wooden_button && a6 != Blocks.cake;
        if (a7 && !a4.func_181623_g() && !a4.getMaterial().blocksLight() && !a2.getBlockState(a3.east()).getBlock().func_181623_g()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static BlockPos getRandomChunkPosition(World world, int n, int n2) {
        void a;
        World a2;
        Chunk a3 = world.getChunkFromChunkCoords(n, n2);
        int a4 = n * 16 + world.rand.nextInt(16);
        World world2 = a2;
        int n3 = n2 * 16 + world2.rand.nextInt(16);
        int a5 = MathHelper.func_180188_d(a3.getHeight(new BlockPos(a4, 0, (int)a)) + 1, 16);
        int a6 = world2.rand.nextInt(a5 > 0 ? a5 : a3.getTopFilledSegment() + 16 - 1);
        return new BlockPos(a4, a6, (int)a);
    }

    /*
     * Unable to fully structure code
     */
    public int findChunksForSpawning(WorldServer a, boolean a, boolean a, boolean a) {
        if (!a && !a) {
            return 0;
        }
        a.eligibleChunksForSpawning.clear();
        a = 0;
        for (Object a : a.unloadedEntityList) {
            if (a.isUser()) continue;
            v0 = a;
            a = MathHelper.floor_double(v0.movedDistance / 16.0);
            a = MathHelper.floor_double(v0.limbSwingAmount / 16.0);
            a = 8;
            v1 = -8;
            while (v1 <= a) {
                v2 = -a;
                while (v2 <= a) {
                    a = a == -a || a == a || a == -a || a == a ? 1 : 0;
                    a = new ChunkCoordIntPair(a + a, a + a);
                    if (!a.eligibleChunksForSpawning.contains(a)) {
                        ++a;
                        if (a == 0 && a.getWorldBorder().contains(a)) {
                            a.eligibleChunksForSpawning.add(a);
                        }
                    }
                    v2 = ++a;
                }
                v1 = ++a;
            }
        }
        a = 0;
        a = a.getSpawnPoint();
        var8_10 = EnumCreatureType.values();
        var9_11 = var8_10.length;
        v3 = var10_12 = 0;
        while (v3 < var9_11) {
            a = var8_10[var10_12];
            if (!(a.getPeacefulCreature() && !a || !a.getPeacefulCreature() && !a || a.getAnimal() && !a || (a = a.countEntities(a.getCreatureClass())) > (a = a.getMaxNumberOfCreature() * a / SpawnerAnimals.MOB_COUNT_DIV))) {
                var14_18 = a.eligibleChunksForSpawning.iterator();
                block6: while (true) {
                    v4 = var14_18;
                    block7: while (v4.hasNext()) {
                        a = (ChunkCoordIntPair)var14_18.next();
                        v5 = a;
                        v6 = a;
                        v7 = SpawnerAnimals.getRandomChunkPosition(v5, v6.chunkXPos, v6.chunkZPos);
                        a = v7.getY();
                        a = v7.getX();
                        a = v7.getZ();
                        if (v5.getBlockState(v7).getBlock().func_181623_g()) continue block6;
                        a = 0;
                        v8 = a = 0;
                        while (true) {
                            if (v8 < 3) ** break;
                            continue block6;
                            a = a;
                            a = a;
                            a = a;
                            a = 6;
                            a = null;
                            a = null;
                            v9 = a = 0;
                            while (true) {
                                if (v9 >= 4) break;
                                a = new BlockPos(a += a.entitiesByUuid.nextInt(a) - a.entitiesByUuid.nextInt(a), a += a.entitiesByUuid.nextInt(1) - a.entitiesByUuid.nextInt(1), a += a.entitiesByUuid.nextInt(a) - a.entitiesByUuid.nextInt(a));
                                a = (float)a + 0.5f;
                                a = (float)a + 0.5f;
                                if (!a.isAnyPlayerWithinRangeAt(a, a, a, 24.0) && a.distanceSq(a, a, a) >= 576.0) {
                                    if (a == null && (a = a.getSpawnListEntryForTypeAt(a, a)) == null) break;
                                    if (a.canCreatureTypeSpawnHere(a, a, a) && SpawnerAnimals.canCreatureTypeSpawnAtLocation(EntitySpawnPlacementRegistry.getPlacementForEntity(a.entityClass), a, a)) {
                                        try {
                                            v10 = new Class[1];
                                            v10[0] = World.class;
                                            v11 = new Object[1];
                                            v11[0] = a;
                                            var33_35 = (EntityLiving)a.entityClass.getConstructor(v10).newInstance(v11);
                                        }
                                        catch (Exception var34_36) {
                                            a.printStackTrace();
                                            return a;
                                        }
                                        a.setLocationAndAngles(a, a, a, a.entitiesByUuid.nextFloat() * 360.0f, 0.0f);
                                        if (a.getLeashed() && a.canDespawn()) {
                                            v12 = a;
                                            a = v12.method2868(a.getDifficultyForLocation(new BlockPos((Entity)a)), a);
                                            if (v12.canDespawn()) {
                                                a.spawnEntityInWorld((Entity)a);
                                                ++a;
                                            }
                                            if (a >= a.getVerticalFaceSpeed()) {
                                                v4 = var14_18;
                                                continue block7;
                                            }
                                        }
                                        a += a;
                                    }
                                }
                                v9 = ++a;
                            }
                            v8 = ++a;
                        }
                    }
                    break;
                }
            }
            v3 = ++var10_12;
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public static void performWorldGenSpawning(World a, BiomeGenBase a2, int a3, int a4, int a5, int a6, Random a7) {
        List a8 = a2.getSpawnableList(EnumCreatureType.CREATURE);
        if (!a8.isEmpty()) {
            while (a7.nextFloat() < a2.getFloatRainfall()) {
                int a9;
                BiomeGenBase$SpawnListEntry a10 = (BiomeGenBase$SpawnListEntry)WeightedRandom.getRandomItem(a.rand, a8);
                int a11 = a10.maxGroupCount + a7.nextInt(1 + a10.minGroupCount - a10.maxGroupCount);
                IAnimals a12 = null;
                int a13 = a3 + a7.nextInt(a5);
                int a14 = a4 + a7.nextInt(a6);
                int a15 = a13;
                int a16 = a14;
                int n = a9 = 0;
                while (n < a11) {
                    boolean a17 = false;
                    int a18 = 0;
                    boolean bl = a17;
                    while (!bl) {
                        block8: {
                            if (a18 >= 4) break;
                            BlockPos a19 = a.getTopSolidOrLiquidBlock(new BlockPos(a13, 0, a14));
                            if (SpawnerAnimals.canCreatureTypeSpawnAtLocation(EntityLiving$SpawnPlacementType.ON_GROUND, a, a19)) {
                                void a20;
                                try {
                                    Class[] classArray = new Class[1];
                                    classArray[0] = World.class;
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = a;
                                    EntityLiving entityLiving = (EntityLiving)a10.entityClass.getConstructor(classArray).newInstance(objectArray);
                                }
                                catch (Exception a21) {
                                    a21.printStackTrace();
                                    break block8;
                                }
                                a20.setLocationAndAngles((float)a13 + 0.5f, a19.getX(), (float)a14 + 0.5f, a7.nextFloat() * 360.0f, 0.0f);
                                a.spawnEntityInWorld((Entity)a20);
                                a12 = a20.method2868(a.getDifficultyForLocation(new BlockPos((Entity)a20)), a12);
                                a17 = true;
                            }
                            a13 += a7.nextInt(5) - a7.nextInt(5);
                            a14 += a7.nextInt(5) - a7.nextInt(5);
                            int n2 = a13;
                            while (n2 < a3 || a13 >= a3 + a5 || a14 < a4 || a14 >= a4 + a5) {
                                a13 = a15 + a7.nextInt(5) - a7.nextInt(5);
                                a14 = a16 + a7.nextInt(5) - a7.nextInt(5);
                                n2 = a13;
                            }
                        }
                        ++a18;
                        bl = a17;
                    }
                    n = ++a9;
                }
            }
        }
    }
}

