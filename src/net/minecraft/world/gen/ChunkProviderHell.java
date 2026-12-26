/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockHelper;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.GeneratorBushFeature;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.MapGenCavesHell;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraft.world.gen.feature.WorldGenFire;
import net.minecraft.world.gen.feature.WorldGenGlowStone1;
import net.minecraft.world.gen.feature.WorldGenGlowStone2;
import net.minecraft.world.gen.feature.WorldGenHellLava;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.structure.MapGenNetherBridge;

public class ChunkProviderHell
implements IChunkProvider {
    private double[] slowsandNoise;
    private final WorldGenGlowStone1 field_177469_u;
    private final WorldGenHellLava field_177473_x;
    private final WorldGenHellLava field_177472_y;
    public double[] gravelNoise;
    public double[] netherrackExclusivityNoise;
    public final NoiseGeneratorOctaves netherNoiseGen1;
    private final World worldObj;
    public final NoiseGeneratorOctaves netherNoiseGen2;
    private final WorldGenGlowStone2 field_177468_v;
    private final Random hellRNG;
    private final NoiseGeneratorOctaves netherNoiseGen3;
    public double[] noiseField;
    private final MapGenBase netherCaveGenerator;
    private final NoiseGeneratorOctaves slowsandGravelNoiseGen;
    private final NoiseGeneratorOctaves netherrackExculsivityNoiseGen;
    private final WorldGenFire field_177470_t;
    public double[] noiseData1;
    private final GeneratorBushFeature field_177471_z;
    private double[] noiseData2;
    public double[] noiseData3;
    private double[] noiseData4;
    private final NoiseGeneratorOctaves netherNoiseGen6;
    private final GeneratorBushFeature field_177465_A;
    private final MapGenNetherBridge genNetherBridge;
    private final NoiseGeneratorOctaves netherNoiseGen7;
    private final WorldGenerator field_177467_w;
    private final boolean field_177466_i;
    private double[] noiseData5;

    /*
     * WARNING - void declaration
     */
    private double[] initializeNoiseField(double[] a, int a2, int a3, int a4, int a5, int a6, int a7) {
        int a8;
        void a9;
        ChunkProviderHell a10;
        if (a == null) {
            a = new double[a5 * a6 * a7];
        }
        double a11 = 684.412;
        double d = 2053.236;
        ChunkProviderHell chunkProviderHell = a10;
        ChunkProviderHell chunkProviderHell2 = a10;
        chunkProviderHell.gravelNoise = chunkProviderHell.netherNoiseGen2.generateNoiseOctaves(chunkProviderHell2.gravelNoise, a2, a3, a4, a5, 1, a7, 1.0, 0.0, 1.0);
        chunkProviderHell.noiseField = chunkProviderHell2.netherNoiseGen1.generateNoiseOctaves(a10.noiseField, a2, a3, a4, a5, 1, a7, 100.0, 0.0, 100.0);
        chunkProviderHell.noiseData3 = chunkProviderHell.netherNoiseGen7.generateNoiseOctaves(a10.noiseData3, a2, a3, a4, a5, a6, a7, a11 / 80.0, (double)(a9 / 60.0), a11 / 80.0);
        double d2 = a11;
        chunkProviderHell.netherrackExclusivityNoise = chunkProviderHell.slowsandGravelNoiseGen.generateNoiseOctaves(a10.netherrackExclusivityNoise, a2, a3, a4, a5, a6, a7, d2, (double)a9, d2);
        double d3 = a11;
        chunkProviderHell.noiseData1 = chunkProviderHell.netherNoiseGen3.generateNoiseOctaves(a10.noiseData1, a2, a3, a4, a5, a6, a7, d3, (double)a9, d3);
        int a12 = 0;
        double[] a13 = new double[a6];
        int n = a8 = 0;
        while (n < a6) {
            int n2 = a8;
            a13[n2] = Math.cos((double)n2 * Math.PI * 6.0 / (double)a6) * 2.0;
            double a14 = n2;
            if (a8 > a6 / 2) {
                a14 = a6 - 1 - a8;
            }
            if (a14 < 4.0) {
                a14 = 4.0 - a14;
                int n3 = a8;
                double d4 = a14;
                a13[n3] = a13[n3] - d4 * d4 * a14 * 10.0;
            }
            n = ++a8;
        }
        int n4 = a8 = 0;
        while (n4 < a5) {
            int a15;
            int n5 = a15 = 0;
            while (n5 < a7) {
                int a16;
                double a17 = 0.0;
                int n6 = a16 = 0;
                while (n6 < a6) {
                    double a18;
                    double d5;
                    double a19 = 0.0;
                    double a20 = a13[a16];
                    ChunkProviderHell chunkProviderHell3 = a10;
                    double a21 = chunkProviderHell3.netherrackExclusivityNoise[a12] / 512.0;
                    double a22 = chunkProviderHell3.noiseData1[a12] / 512.0;
                    double a23 = (chunkProviderHell3.noiseData3[a12] / 10.0 + 1.0) / 2.0;
                    a19 = (d5 < 0.0 ? (a19 = a21) : (a23 > 1.0 ? (a19 = a22) : (a19 = a21 + (a22 - a21) * a23))) - a20;
                    if (a16 > a6 - 4) {
                        a18 = (float)(a16 - (a6 - 4)) / 3.0f;
                        a19 = a19 * (1.0 - a18) + -10.0 * a18;
                    }
                    if ((double)a16 < a17) {
                        a18 = (a17 - (double)a16) / 4.0;
                        a18 = MathHelper.func_181160_c(a18, 0.0, 1.0);
                        a19 = a19 * (1.0 - a18) + -10.0 * a18;
                    }
                    a[a12++] = a19;
                    n6 = ++a16;
                }
                n5 = ++a15;
            }
            n4 = ++a8;
        }
        return a;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    @Override
    public boolean chunkExists(int a, int a2) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkProviderHell(World world, boolean bl, long l) {
        void a;
        void a2;
        void a3;
        ChunkProviderHell a4;
        ChunkProviderHell chunkProviderHell = a4;
        ChunkProviderHell chunkProviderHell2 = a4;
        ChunkProviderHell chunkProviderHell3 = a4;
        ChunkProviderHell chunkProviderHell4 = a4;
        a4.noiseData5 = new double[256];
        chunkProviderHell4.noiseData2 = new double[256];
        chunkProviderHell4.slowsandNoise = new double[256];
        ChunkProviderHell chunkProviderHell5 = a4;
        chunkProviderHell3.field_177470_t = new WorldGenFire();
        ChunkProviderHell chunkProviderHell6 = a4;
        chunkProviderHell5.field_177469_u = new WorldGenGlowStone1();
        ChunkProviderHell chunkProviderHell7 = a4;
        chunkProviderHell3.field_177468_v = new WorldGenGlowStone2();
        ChunkProviderHell chunkProviderHell8 = a4;
        chunkProviderHell3.field_177467_w = new WorldGenMinable(Blocks.jungle_fence.getDefaultState(), 14, BlockHelper.forBlock(Blocks.detector_rail));
        ChunkProviderHell chunkProviderHell9 = a4;
        chunkProviderHell3.field_177472_y = new WorldGenHellLava(Blocks.flowing_water, true);
        ChunkProviderHell chunkProviderHell10 = a4;
        chunkProviderHell3.field_177473_x = new WorldGenHellLava(Blocks.flowing_water, false);
        ChunkProviderHell chunkProviderHell11 = a4;
        chunkProviderHell3.field_177471_z = new GeneratorBushFeature(Blocks.red_mushroom);
        ChunkProviderHell chunkProviderHell12 = a4;
        chunkProviderHell3.field_177465_A = new GeneratorBushFeature(Blocks.brown_mushroom);
        ChunkProviderHell chunkProviderHell13 = a4;
        chunkProviderHell3.genNetherBridge = new MapGenNetherBridge();
        ChunkProviderHell chunkProviderHell14 = a4;
        chunkProviderHell3.netherCaveGenerator = new MapGenCavesHell();
        chunkProviderHell2.worldObj = a3;
        chunkProviderHell2.field_177466_i = a2;
        ChunkProviderHell chunkProviderHell15 = a4;
        chunkProviderHell.hellRNG = new Random((long)a);
        ChunkProviderHell chunkProviderHell16 = a4;
        chunkProviderHell15.slowsandGravelNoiseGen = new NoiseGeneratorOctaves(a4.hellRNG, 16);
        ChunkProviderHell chunkProviderHell17 = a4;
        chunkProviderHell.netherNoiseGen3 = new NoiseGeneratorOctaves(a4.hellRNG, 16);
        ChunkProviderHell chunkProviderHell18 = a4;
        chunkProviderHell.netherNoiseGen7 = new NoiseGeneratorOctaves(a4.hellRNG, 8);
        ChunkProviderHell chunkProviderHell19 = a4;
        chunkProviderHell.netherrackExculsivityNoiseGen = new NoiseGeneratorOctaves(a4.hellRNG, 4);
        ChunkProviderHell chunkProviderHell20 = a4;
        chunkProviderHell.netherNoiseGen6 = new NoiseGeneratorOctaves(a4.hellRNG, 4);
        ChunkProviderHell chunkProviderHell21 = a4;
        chunkProviderHell.netherNoiseGen2 = new NoiseGeneratorOctaves(a4.hellRNG, 10);
        ChunkProviderHell chunkProviderHell22 = a4;
        chunkProviderHell.netherNoiseGen1 = new NoiseGeneratorOctaves(a4.hellRNG, 16);
        world.setSkylightSubtracted(63);
    }

    @Override
    public Chunk provideChunk(BlockPos a) {
        ChunkProviderHell a2;
        return a2.provideChunk(a.getY() >> 4, a.getZ() >> 4);
    }

    @Override
    public boolean func_177460_a(IChunkProvider a, Chunk a2, int a3, int a4) {
        return false;
    }

    @Override
    public boolean saveChunks(boolean a, IProgressUpdate a2) {
        return true;
    }

    @Override
    public Chunk provideChunk(int a, int a2) {
        int a3;
        ChunkProviderHell a4;
        ChunkProviderHell chunkProviderHell = a4;
        chunkProviderHell.hellRNG.setSeed((long)a * 341873128712L + (long)a2 * 132897987541L);
        ChunkPrimer a5 = new ChunkPrimer();
        chunkProviderHell.func_180516_b(a, a2, a5);
        chunkProviderHell.func_180515_a(a, a2, a5);
        ChunkProviderHell chunkProviderHell2 = a4;
        chunkProviderHell.netherCaveGenerator.generate(chunkProviderHell2, chunkProviderHell2.worldObj, a, a2, a5);
        if (chunkProviderHell.field_177466_i) {
            ChunkProviderHell chunkProviderHell3 = a4;
            a4.genNetherBridge.generate(chunkProviderHell3, chunkProviderHell3.worldObj, a, a2, a5);
        }
        Chunk a6 = new Chunk(a4.worldObj, a5, a, a2);
        BiomeGenBase[] a7 = a4.worldObj.getWorldChunkManager().getBiomesForGeneration(null, a * 16, a2 * 16, 16, 16);
        byte[] a8 = a6.getBiomeArray();
        int n = a3 = 0;
        while (n < a8.length) {
            int n2 = a3++;
            a8[n2] = (byte)a7[n2].fillerBlockMetadata;
            n = a3;
        }
        Chunk chunk = a6;
        chunk.setChunkModified();
        return chunk;
    }

    @Override
    public void saveExtraData() {
    }

    @Override
    public void recreateStructures(Chunk a, int a2, int a3) {
        ChunkProviderHell a4;
        ChunkProviderHell chunkProviderHell = a4;
        a4.genNetherBridge.generate(chunkProviderHell, chunkProviderHell.worldObj, a2, a3, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void func_180515_a(int a, int a2, ChunkPrimer a3) {
        int a4;
        ChunkProviderHell a5;
        ChunkProviderHell chunkProviderHell = a5;
        int a6 = chunkProviderHell.worldObj.getSkylightSubtracted() + 1;
        double a7 = 0.03125;
        double d = a7;
        a5.noiseData5 = chunkProviderHell.netherrackExculsivityNoiseGen.generateNoiseOctaves(a5.noiseData5, a * 16, a2 * 16, 0, 16, 16, 1, d, d, 1.0);
        double d2 = a7;
        chunkProviderHell.noiseData2 = chunkProviderHell.netherrackExculsivityNoiseGen.generateNoiseOctaves(a5.noiseData2, a * 16, 109, a2 * 16, 16, 1, 16, d2, 1.0, d2);
        chunkProviderHell.slowsandNoise = chunkProviderHell.netherNoiseGen6.generateNoiseOctaves(a5.slowsandNoise, a * 16, a2 * 16, 0, 16, 16, 1, a7 * 2.0, a7 * 2.0, a7 * 2.0);
        int n = a4 = 0;
        block0: while (n < 16) {
            int a8;
            int n2 = a8 = 0;
            while (true) {
                int n3;
                int a9;
                IBlockState a10;
                IBlockState a11;
                int a12;
                int a13;
                boolean a14;
                boolean a15;
                if (n2 < 16) {
                    a15 = a5.noiseData5[a4 + a8 * 16] + a5.hellRNG.nextDouble() * 0.2 > 0.0;
                    a14 = a5.noiseData2[a4 + a8 * 16] + a5.hellRNG.nextDouble() * 0.2 > 0.0;
                    a13 = (int)(a5.slowsandNoise[a4 + a8 * 16] / 3.0 + 3.0 + a5.hellRNG.nextDouble() * 0.25);
                    a12 = -1;
                    a11 = Blocks.detector_rail.getDefaultState();
                    a10 = Blocks.detector_rail.getDefaultState();
                    n3 = a9 = 127;
                } else {
                    n = ++a4;
                    continue block0;
                }
                while (n3 >= 0) {
                    block19: {
                        block20: {
                            block21: {
                                if (a9 >= 127 - a5.hellRNG.nextInt(5)) break block20;
                                if (a9 <= a5.hellRNG.nextInt(5)) break block20;
                                IBlockState a16 = a3.getBlockState(a8, a9, a4);
                                if (a16.getBlock() == null || a16.getBlock().getMaterial() == Material.clay) break block21;
                                if (a16.getBlock() == Blocks.detector_rail) {
                                    if (a12 == -1) {
                                        int n4;
                                        if (a13 <= 0) {
                                            a11 = null;
                                            a10 = Blocks.detector_rail.getDefaultState();
                                            n4 = a9;
                                        } else {
                                            if (a9 >= a6 - 4) {
                                                if (a9 <= a6 + 1) {
                                                    a11 = Blocks.detector_rail.getDefaultState();
                                                    a10 = Blocks.detector_rail.getDefaultState();
                                                    if (a14) {
                                                        a11 = Blocks.carpet.getDefaultState();
                                                        a10 = Blocks.detector_rail.getDefaultState();
                                                    }
                                                    if (a15) {
                                                        a11 = Blocks.brick_stairs.getDefaultState();
                                                        a10 = Blocks.brick_stairs.getDefaultState();
                                                    }
                                                }
                                            }
                                            n4 = a9;
                                        }
                                        if (n4 < a6 && (a11 == null || a11.getBlock().getMaterial() == Material.clay)) {
                                            a11 = Blocks.water.getDefaultState();
                                        }
                                        a12 = a13;
                                        if (a9 >= a6 - 1) {
                                            a3.setBlockState(a8, a9, a4, a11);
                                            break block19;
                                        } else {
                                            a3.setBlockState(a8, a9, a4, a10);
                                        }
                                        break block19;
                                    } else if (a12 > 0) {
                                        --a12;
                                        a3.setBlockState(a8, a9, a4, a10);
                                    }
                                }
                                break block19;
                            }
                            a12 = -1;
                            break block19;
                        }
                        a3.setBlockState(a8, a9, a4, Blocks.wooden_button.getDefaultState());
                    }
                    n3 = --a9;
                }
                n2 = ++a8;
            }
            break;
        }
        return;
    }

    @Override
    public String makeString() {
        return "HellRandomLevelSource";
    }

    @Override
    public boolean unloadQueuedChunks() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void func_180516_b(int a, int a2, ChunkPrimer a3) {
        int a4;
        ChunkProviderHell a5;
        int a6 = 4;
        ChunkProviderHell chunkProviderHell = a5;
        int a7 = chunkProviderHell.worldObj.getSkylightSubtracted() / 2 + 1;
        int a8 = a6 + 1;
        int a9 = 17;
        int a10 = a6 + 1;
        chunkProviderHell.noiseData4 = chunkProviderHell.initializeNoiseField(chunkProviderHell.noiseData4, a * a6, 0, a2 * a6, a8, a9, a10);
        int n = a4 = 0;
        while (n < a6) {
            int a11;
            int n2 = a11 = 0;
            while (n2 < a6) {
                int a12;
                int n3 = a12 = 0;
                while (true) {
                    int a13;
                    if (n3 >= 16) break;
                    double a14 = 0.125;
                    ChunkProviderHell chunkProviderHell2 = a5;
                    double a15 = chunkProviderHell2.noiseData4[((a4 + 0) * a10 + a11 + 0) * a9 + a12 + 0];
                    double a16 = chunkProviderHell2.noiseData4[((a4 + 0) * a10 + a11 + 1) * a9 + a12 + 0];
                    double a17 = chunkProviderHell2.noiseData4[((a4 + 1) * a10 + a11 + 0) * a9 + a12 + 0];
                    double a18 = chunkProviderHell2.noiseData4[((a4 + 1) * a10 + a11 + 1) * a9 + a12 + 0];
                    double a19 = (chunkProviderHell2.noiseData4[((a4 + 0) * a10 + a11 + 0) * a9 + a12 + 1] - a15) * a14;
                    double a20 = (chunkProviderHell2.noiseData4[((a4 + 0) * a10 + a11 + 1) * a9 + a12 + 1] - a16) * a14;
                    double a21 = (chunkProviderHell2.noiseData4[((a4 + 1) * a10 + a11 + 0) * a9 + a12 + 1] - a17) * a14;
                    double a22 = (chunkProviderHell2.noiseData4[((a4 + 1) * a10 + a11 + 1) * a9 + a12 + 1] - a18) * a14;
                    int n4 = a13 = 0;
                    while (true) {
                        int a23;
                        if (n4 >= 8) break;
                        double a24 = 0.25;
                        double a25 = a15;
                        double a26 = a16;
                        double a27 = (a17 - a15) * a24;
                        double a28 = (a18 - a16) * a24;
                        int n5 = a23 = 0;
                        while (true) {
                            int a29;
                            if (n5 >= 4) break;
                            double a30 = 0.25;
                            double a31 = a25;
                            double a32 = (a26 - a25) * a30;
                            int n6 = a29 = 0;
                            while (true) {
                                void a33;
                                if (n6 >= 4) break;
                                IBlockState a34 = null;
                                if (a12 * 8 + a13 < a7) {
                                    a34 = Blocks.water.getDefaultState();
                                }
                                if (a31 > 0.0) {
                                    a34 = Blocks.detector_rail.getDefaultState();
                                }
                                int a35 = a23 + a4 * 4;
                                int a36 = a13 + a12 * 8;
                                int n7 = a29 + a11 * 4;
                                a3.setBlockState(a35, a36, (int)a33, a34);
                                a31 += a32;
                                n6 = ++a29;
                            }
                            a25 += a27;
                            a26 += a28;
                            n5 = ++a23;
                        }
                        a15 += a19;
                        a16 += a20;
                        a17 += a21;
                        a18 += a22;
                        n4 = ++a13;
                    }
                    n3 = ++a12;
                }
                n2 = ++a11;
            }
            n = ++a4;
        }
    }

    @Override
    public boolean canSave() {
        return true;
    }

    @Override
    public List getPossibleCreatures(EnumCreatureType a, BlockPos a2) {
        ChunkProviderHell a3;
        if (a == EnumCreatureType.WATER_CREATURE) {
            if (a3.genNetherBridge.func_175795_b(a2)) {
                return a3.genNetherBridge.getSpawnList();
            }
            ChunkProviderHell chunkProviderHell = a3;
            if (chunkProviderHell.genNetherBridge.func_175796_a(chunkProviderHell.worldObj, a2) && a3.worldObj.getBlockState(a2.up()).getBlock() == Blocks.light_weighted_pressure_plate) {
                return a3.genNetherBridge.getSpawnList();
            }
        }
        return a3.worldObj.getBiomeGenForCoords(a2).getSpawnableList(a);
    }

    @Override
    public void populate(IChunkProvider a, int a2, int a3) {
        int a4;
        ChunkProviderHell a5;
        BlockFalling.fallInstantly = true;
        BlockPos a6 = new BlockPos(a2 * 16, 0, a3 * 16);
        ChunkCoordIntPair a7 = new ChunkCoordIntPair(a2, a3);
        ChunkProviderHell chunkProviderHell = a5;
        chunkProviderHell.genNetherBridge.generateStructure(chunkProviderHell.worldObj, a5.hellRNG, a7);
        boolean bl = false;
        int n = a4;
        while (true) {
            if (n >= 8) break;
            ChunkProviderHell chunkProviderHell2 = a5;
            chunkProviderHell2.field_177473_x.generate(chunkProviderHell2.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(120) + 4, a5.hellRNG.nextInt(16) + 8));
            n = ++a4;
        }
        int n2 = a4 = 0;
        while (true) {
            ChunkProviderHell chunkProviderHell3 = a5;
            if (n2 >= chunkProviderHell3.hellRNG.nextInt(chunkProviderHell3.hellRNG.nextInt(10) + 1) + 1) break;
            ChunkProviderHell chunkProviderHell4 = a5;
            chunkProviderHell4.field_177470_t.generate(chunkProviderHell4.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(120) + 4, a5.hellRNG.nextInt(16) + 8));
            n2 = ++a4;
        }
        int n3 = a4 = 0;
        while (true) {
            ChunkProviderHell chunkProviderHell5 = a5;
            if (n3 >= chunkProviderHell5.hellRNG.nextInt(chunkProviderHell5.hellRNG.nextInt(10) + 1)) break;
            ChunkProviderHell chunkProviderHell6 = a5;
            chunkProviderHell6.field_177469_u.generate(chunkProviderHell6.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(120) + 4, a5.hellRNG.nextInt(16) + 8));
            n3 = ++a4;
        }
        int n4 = a4 = 0;
        while (true) {
            if (n4 >= 10) break;
            ChunkProviderHell chunkProviderHell7 = a5;
            chunkProviderHell7.field_177468_v.generate(chunkProviderHell7.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(128), a5.hellRNG.nextInt(16) + 8));
            n4 = ++a4;
        }
        if (a5.hellRNG.nextBoolean()) {
            ChunkProviderHell chunkProviderHell8 = a5;
            chunkProviderHell8.field_177471_z.generate(chunkProviderHell8.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(128), a5.hellRNG.nextInt(16) + 8));
        }
        if (a5.hellRNG.nextBoolean()) {
            ChunkProviderHell chunkProviderHell9 = a5;
            chunkProviderHell9.field_177465_A.generate(chunkProviderHell9.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16) + 8, a5.hellRNG.nextInt(128), a5.hellRNG.nextInt(16) + 8));
        }
        int n5 = a4 = 0;
        while (true) {
            if (n5 >= 16) break;
            ChunkProviderHell chunkProviderHell10 = a5;
            chunkProviderHell10.field_177467_w.generate(chunkProviderHell10.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16), a5.hellRNG.nextInt(108) + 10, a5.hellRNG.nextInt(16)));
            n5 = ++a4;
        }
        int n6 = a4 = 0;
        while (true) {
            if (n6 >= 16) break;
            ChunkProviderHell chunkProviderHell11 = a5;
            chunkProviderHell11.field_177472_y.generate(chunkProviderHell11.worldObj, a5.hellRNG, a6.add(a5.hellRNG.nextInt(16), a5.hellRNG.nextInt(108) + 10, a5.hellRNG.nextInt(16)));
            n6 = ++a4;
        }
        BlockFalling.fallInstantly = false;
    }

    @Override
    public BlockPos getStrongholdGen(World a, String a2, BlockPos a3) {
        return null;
    }
}

