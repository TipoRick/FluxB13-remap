/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderSettings;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.MapGenCaves;
import net.minecraft.world.gen.MapGenRavine;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureOceanMonument;

public class ChunkProviderGenerate
implements IChunkProvider {
    private MapGenScatteredFeature scatteredFeatureGenerator;
    private MapGenBase caveGenerator;
    private WorldType field_177475_o;
    public double[] field_147434_q;
    private MapGenMineshaft mineshaftGenerator;
    public NoiseGeneratorOctaves field_147431_j;
    private Random rand;
    private NoiseGeneratorOctaves field_147432_k;
    public double[] stoneNoise;
    private MapGenBase ravineGenerator;
    private final float[] parabolicField;
    public double[] field_147427_d;
    private NoiseGeneratorOctaves field_147429_l;
    private BiomeGenBase[] biomesForGeneration;
    private World worldObj;
    private MapGenVillage villageGenerator;
    private final boolean mapFeaturesEnabled;
    private ChunkProviderSettings settings;
    private final double[] field_147428_e;
    public NoiseGeneratorOctaves noiseGen5;
    private NoiseGeneratorOctaves noiseGen6;
    private double[] field_147425_f;
    public double[] field_147426_g;
    private Block field_177476_s;
    private StructureOceanMonument oceanMonumentGenerator;
    private MapGenStronghold strongholdGenerator;
    public NoiseGeneratorOctaves mobSpawnerNoise;
    private NoiseGeneratorPerlin field_147430_m;

    /*
     * WARNING - void declaration
     */
    public void replaceBlocksForBiome(int a, int a2, ChunkPrimer a3, BiomeGenBase[] a4) {
        int a5;
        void a6;
        ChunkProviderGenerate a7;
        double d = 0.03125;
        a7.field_147425_f = a7.field_147430_m.func_151599_a(a7.field_147425_f, a * 16, a2 * 16, 16, 16, (double)(a6 * 2.0), (double)(a6 * 2.0), 1.0);
        int n = a5 = 0;
        while (true) {
            int a8;
            if (n >= 16) break;
            int n2 = a8 = 0;
            while (true) {
                if (n2 >= 16) break;
                BiomeGenBase biomeGenBase = a4[a8 + a5 * 16];
                ChunkProviderGenerate chunkProviderGenerate = a7;
                int n3 = a2 * 16 + a8;
                int n4 = a8 + a5 * 16;
                biomeGenBase.generateBiomeTerrain(chunkProviderGenerate.worldObj, chunkProviderGenerate.rand, a3, a * 16 + a5, n3, a7.field_147425_f[n4]);
                n2 = ++a8;
            }
            n = ++a5;
        }
    }

    @Override
    public List getPossibleCreatures(EnumCreatureType a, BlockPos a2) {
        ChunkProviderGenerate a3;
        ChunkProviderGenerate chunkProviderGenerate = a3;
        BiomeGenBase a4 = chunkProviderGenerate.worldObj.getBiomeGenForCoords(a2);
        if (chunkProviderGenerate.mapFeaturesEnabled) {
            if (a == EnumCreatureType.WATER_CREATURE && a3.scatteredFeatureGenerator.func_175798_a(a2)) {
                return a3.scatteredFeatureGenerator.getScatteredFeatureSpawnList();
            }
            if (a == EnumCreatureType.WATER_CREATURE && a3.settings.useMineShafts) {
                ChunkProviderGenerate chunkProviderGenerate2 = a3;
                if (chunkProviderGenerate2.oceanMonumentGenerator.func_175796_a(chunkProviderGenerate2.worldObj, a2)) {
                    return a3.oceanMonumentGenerator.func_175799_b();
                }
            }
        }
        return a4.getSpawnableList(a);
    }

    @Override
    public boolean unloadQueuedChunks() {
        return true;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkProviderGenerate(World world, long l, boolean bl, String string) {
        void a;
        int a2;
        void a3;
        void a4;
        void a5;
        StructureOceanMonument structureOceanMonument;
        MapGenVillage mapGenVillage;
        ChunkProviderGenerate a6;
        ChunkProviderGenerate chunkProviderGenerate = a6;
        ChunkProviderGenerate chunkProviderGenerate2 = a6;
        ChunkProviderGenerate chunkProviderGenerate3 = a6;
        ChunkProviderGenerate chunkProviderGenerate4 = a6;
        ChunkProviderGenerate chunkProviderGenerate5 = a6;
        a6.field_177476_s = Blocks.lava;
        a6.field_147425_f = new double[256];
        ChunkProviderGenerate chunkProviderGenerate6 = a6;
        chunkProviderGenerate5.ravineGenerator = new MapGenCaves();
        ChunkProviderGenerate chunkProviderGenerate7 = a6;
        chunkProviderGenerate6.strongholdGenerator = new MapGenStronghold();
        ChunkProviderGenerate chunkProviderGenerate8 = a6;
        mapGenVillage.<clinit>();
        chunkProviderGenerate5.villageGenerator = mapGenVillage;
        ChunkProviderGenerate chunkProviderGenerate9 = a6;
        chunkProviderGenerate5.mineshaftGenerator = new MapGenMineshaft();
        ChunkProviderGenerate chunkProviderGenerate10 = a6;
        chunkProviderGenerate5.scatteredFeatureGenerator = new MapGenScatteredFeature();
        ChunkProviderGenerate chunkProviderGenerate11 = a6;
        chunkProviderGenerate4.caveGenerator = new MapGenRavine();
        ChunkProviderGenerate chunkProviderGenerate12 = a6;
        structureOceanMonument.<clinit>();
        chunkProviderGenerate4.oceanMonumentGenerator = structureOceanMonument;
        chunkProviderGenerate4.worldObj = a5;
        chunkProviderGenerate3.mapFeaturesEnabled = a4;
        chunkProviderGenerate3.field_177475_o = a5.getWorldInfo().getTerrainType();
        ChunkProviderGenerate chunkProviderGenerate13 = a6;
        chunkProviderGenerate2.rand = new Random((long)a3);
        ChunkProviderGenerate chunkProviderGenerate14 = a6;
        chunkProviderGenerate13.field_147429_l = new NoiseGeneratorOctaves(a6.rand, 16);
        ChunkProviderGenerate chunkProviderGenerate15 = a6;
        chunkProviderGenerate2.noiseGen6 = new NoiseGeneratorOctaves(a6.rand, 16);
        ChunkProviderGenerate chunkProviderGenerate16 = a6;
        chunkProviderGenerate2.field_147432_k = new NoiseGeneratorOctaves(a6.rand, 8);
        ChunkProviderGenerate chunkProviderGenerate17 = a6;
        chunkProviderGenerate2.field_147430_m = new NoiseGeneratorPerlin(a6.rand, 4);
        ChunkProviderGenerate chunkProviderGenerate18 = a6;
        chunkProviderGenerate2.field_147431_j = new NoiseGeneratorOctaves(a6.rand, 10);
        ChunkProviderGenerate chunkProviderGenerate19 = a6;
        chunkProviderGenerate2.mobSpawnerNoise = new NoiseGeneratorOctaves(a6.rand, 16);
        ChunkProviderGenerate chunkProviderGenerate20 = a6;
        chunkProviderGenerate2.noiseGen5 = new NoiseGeneratorOctaves(a6.rand, 8);
        chunkProviderGenerate.field_147428_e = new double[825];
        chunkProviderGenerate.parabolicField = new float[25];
        int n = a2 = -2;
        while (true) {
            int a7;
            if (n > 2) break;
            int n2 = a7 = -2;
            while (true) {
                if (n2 > 2) break;
                int n3 = a2;
                int n4 = a7;
                float a8 = 10.0f / MathHelper.abs((float)(n3 * n3 + n4 * n4) + 0.2f);
                int n5 = a2 + 2 + (a7 + 2) * 5;
                a6.parabolicField[n5] = a8;
                n2 = ++a7;
            }
            n = ++a2;
        }
        if (a != null) {
            a6.settings = ChunkProviderSettings$Factory.jsonToFactory((String)a).func_177864_b();
            a6.field_177476_s = a6.settings.useRavines ? Blocks.water : Blocks.lava;
            a5.setSkylightSubtracted(a6.settings.goldMinHeight);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void func_147423_a(int a, int a2, int a3) {
        int a4;
        ChunkProviderGenerate a5;
        ChunkProviderGenerate chunkProviderGenerate = a5;
        ChunkProviderGenerate chunkProviderGenerate2 = a5;
        chunkProviderGenerate.field_147434_q = chunkProviderGenerate.mobSpawnerNoise.generateNoiseOctaves(chunkProviderGenerate2.field_147434_q, a, a3, 5, 5, a5.settings.biomeDepthWeight, a5.settings.coordinateScale, a5.settings.baseSize);
        float a6 = chunkProviderGenerate2.settings.upperLimitScale;
        float a7 = chunkProviderGenerate.settings.biomeScaleWeight;
        chunkProviderGenerate.stoneNoise = chunkProviderGenerate.field_147432_k.generateNoiseOctaves(a5.stoneNoise, a, a2, a3, 5, 33, 5, a6 / a5.settings.mainNoiseScaleY, a7 / a5.settings.biomeScaleOffset, a6 / a5.settings.lowerLimitScale);
        chunkProviderGenerate.field_147427_d = chunkProviderGenerate.field_147429_l.generateNoiseOctaves(a5.field_147427_d, a, a2, a3, 5, 33, 5, a6, a7, a6);
        chunkProviderGenerate.field_147426_g = chunkProviderGenerate.noiseGen6.generateNoiseOctaves(a5.field_147426_g, a, a2, a3, 5, 33, 5, a6, a7, a6);
        a3 = 0;
        a = 0;
        int a8 = 0;
        int a9 = 0;
        int n = a4 = 0;
        while (true) {
            int a10;
            if (n >= 5) break;
            int n2 = a10 = 0;
            while (true) {
                int a11;
                double d;
                double d2;
                if (n2 >= 5) break;
                float a12 = 0.0f;
                float a13 = 0.0f;
                float a14 = 0.0f;
                int a15 = 2;
                BiomeGenBase a16 = a5.biomesForGeneration[a4 + 2 + (a10 + 2) * 10];
                int n3 = -a15;
                while (n3 <= a15) {
                    int a17;
                    int n4 = -a15;
                    while (n4 <= a15) {
                        void a18;
                        int a19;
                        ChunkProviderGenerate chunkProviderGenerate3 = a5;
                        BiomeGenBase biomeGenBase = chunkProviderGenerate3.biomesForGeneration[a4 + a17 + 2 + (a10 + a19 + 2) * 10];
                        ChunkProviderGenerate chunkProviderGenerate4 = a5;
                        float a20 = chunkProviderGenerate3.settings.depthNoiseScaleX + biomeGenBase.minHeight * chunkProviderGenerate4.settings.stretchY;
                        float a21 = chunkProviderGenerate4.settings.mainNoiseScaleZ + a18.temperature * a5.settings.biomeDepthOffSet;
                        if (chunkProviderGenerate3.field_177475_o == WorldType.DEBUG_WORLD && a20 > 0.0f) {
                            a20 = 1.0f + a20 * 2.0f;
                            a21 = 1.0f + a21 * 4.0f;
                        }
                        float a22 = a5.parabolicField[a17 + 2 + (a19 + 2) * 5] / (a20 + 2.0f);
                        if (a18.minHeight > a16.minHeight) {
                            a22 /= 2.0f;
                        }
                        a12 += a21 * a22;
                        a13 += a20 * a22;
                        a14 += a22;
                        n4 = ++a19;
                    }
                    n3 = ++a17;
                }
                a12 /= a14;
                a13 /= a14;
                a12 = a12 * 0.9f + 0.1f;
                a13 = (a13 * 4.0f - 1.0f) / 8.0f;
                double a23 = a5.field_147434_q[a9] / 8000.0;
                if (d2 < 0.0) {
                    a23 = -a23 * 0.3;
                }
                a23 = a23 * 3.0 - 2.0;
                if (d < 0.0) {
                    double d3;
                    a23 /= 2.0;
                    if (d3 < -1.0) {
                        a23 = -1.0;
                    }
                    a23 /= 1.4;
                    a23 /= 2.0;
                } else {
                    if (a23 > 1.0) {
                        a23 = 1.0;
                    }
                    a23 /= 8.0;
                }
                ++a9;
                double a24 = a13;
                double a25 = a12;
                a24 += a23 * 0.2;
                a24 = a24 * (double)a5.settings.depthNoiseScaleExponent / 8.0;
                double a26 = (double)a5.settings.depthNoiseScaleExponent + a24 * 4.0;
                int n5 = a11 = 0;
                while (true) {
                    double d4;
                    if (n5 >= 33) break;
                    double a27 = ((double)a11 - a26) * (double)a5.settings.mainNoiseScaleX * 128.0 / 256.0 / a25;
                    if (d4 < 0.0) {
                        a27 *= 4.0;
                    }
                    ChunkProviderGenerate chunkProviderGenerate5 = a5;
                    ChunkProviderGenerate chunkProviderGenerate6 = a5;
                    double a28 = chunkProviderGenerate5.field_147427_d[a8] / (double)chunkProviderGenerate6.settings.heightScale;
                    double a29 = chunkProviderGenerate6.field_147426_g[a8] / (double)a5.settings.depthNoiseScaleZ;
                    double a30 = (chunkProviderGenerate5.stoneNoise[a8] / 10.0 + 1.0) / 2.0;
                    double a31 = MathHelper.clamp_double(a28, a29, a30) - a27;
                    if (a11 > 29) {
                        double a32 = (float)(a11 - 29) / 3.0f;
                        a31 = a31 * (1.0 - a32) + -10.0 * a32;
                    }
                    a5.field_147428_e[a8++] = a31;
                    n5 = ++a11;
                }
                n2 = ++a10;
            }
            n = ++a4;
        }
    }

    @Override
    public Chunk provideChunk(int a, int a2) {
        int a3;
        ChunkProviderGenerate a4;
        ChunkProviderGenerate chunkProviderGenerate = a4;
        chunkProviderGenerate.rand.setSeed((long)a * 341873128712L + (long)a2 * 132897987541L);
        ChunkPrimer a5 = new ChunkPrimer();
        chunkProviderGenerate.setBlocksInChunk(a, a2, a5);
        chunkProviderGenerate.biomesForGeneration = chunkProviderGenerate.worldObj.getWorldChunkManager().getBiomesForGeneration(a4.biomesForGeneration, a * 16, a2 * 16, 16, 16);
        chunkProviderGenerate.replaceBlocksForBiome(a, a2, a5, a4.biomesForGeneration);
        if (chunkProviderGenerate.settings.useVillages) {
            ChunkProviderGenerate chunkProviderGenerate2 = a4;
            a4.ravineGenerator.generate(chunkProviderGenerate2, chunkProviderGenerate2.worldObj, a, a2, a5);
        }
        if (a4.settings.useLavaOceans) {
            ChunkProviderGenerate chunkProviderGenerate3 = a4;
            a4.caveGenerator.generate(chunkProviderGenerate3, chunkProviderGenerate3.worldObj, a, a2, a5);
        }
        if (a4.settings.useStrongholds && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate4 = a4;
            a4.mineshaftGenerator.generate(chunkProviderGenerate4, chunkProviderGenerate4.worldObj, a, a2, a5);
        }
        if (a4.settings.useDungeons && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate5 = a4;
            a4.villageGenerator.generate(chunkProviderGenerate5, chunkProviderGenerate5.worldObj, a, a2, a5);
        }
        if (a4.settings.useLavaLakes && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate6 = a4;
            a4.strongholdGenerator.generate(chunkProviderGenerate6, chunkProviderGenerate6.worldObj, a, a2, a5);
        }
        if (a4.settings.useMonuments && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate7 = a4;
            a4.scatteredFeatureGenerator.generate(chunkProviderGenerate7, chunkProviderGenerate7.worldObj, a, a2, a5);
        }
        if (a4.settings.useMineShafts && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate8 = a4;
            a4.oceanMonumentGenerator.generate(chunkProviderGenerate8, chunkProviderGenerate8.worldObj, a, a2, a5);
        }
        Chunk a6 = new Chunk(a4.worldObj, a5, a, a2);
        byte[] a7 = a6.getBiomeArray();
        int n = a3 = 0;
        while (n < a7.length) {
            int n2 = a3++;
            a7[n2] = (byte)a4.biomesForGeneration[n2].fillerBlockMetadata;
            n = a3;
        }
        Chunk chunk = a6;
        chunk.onChunkUnload();
        return chunk;
    }

    @Override
    public void recreateStructures(Chunk a, int a2, int a3) {
        ChunkProviderGenerate a4;
        if (a4.settings.useStrongholds && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate = a4;
            a4.mineshaftGenerator.generate(chunkProviderGenerate, chunkProviderGenerate.worldObj, a2, a3, null);
        }
        if (a4.settings.useDungeons && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate = a4;
            a4.villageGenerator.generate(chunkProviderGenerate, chunkProviderGenerate.worldObj, a2, a3, null);
        }
        if (a4.settings.useLavaLakes && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate = a4;
            a4.strongholdGenerator.generate(chunkProviderGenerate, chunkProviderGenerate.worldObj, a2, a3, null);
        }
        if (a4.settings.useMonuments && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate = a4;
            a4.scatteredFeatureGenerator.generate(chunkProviderGenerate, chunkProviderGenerate.worldObj, a2, a3, null);
        }
        if (a4.settings.useMineShafts && a4.mapFeaturesEnabled) {
            ChunkProviderGenerate chunkProviderGenerate = a4;
            a4.oceanMonumentGenerator.generate(chunkProviderGenerate, chunkProviderGenerate.worldObj, a2, a3, null);
        }
    }

    @Override
    public BlockPos getStrongholdGen(World a, String a2, BlockPos a3) {
        ChunkProviderGenerate a4;
        if ("Stronghold".equals(a2) && a4.strongholdGenerator != null) {
            return a4.strongholdGenerator.getClosestStrongholdPos(a, a3);
        }
        return null;
    }

    @Override
    public boolean chunkExists(int a, int a2) {
        return true;
    }

    @Override
    public boolean canSave() {
        return false;
    }

    @Override
    public boolean saveChunks(boolean a, IProgressUpdate a2) {
        return true;
    }

    @Override
    public void saveExtraData() {
    }

    @Override
    public boolean func_177460_a(IChunkProvider a, Chunk a2, int a3, int a4) {
        ChunkProviderGenerate a5;
        boolean a6 = false;
        if (a5.settings.useMineShafts && a5.mapFeaturesEnabled && a2.getInhabitedTime() < 3600L) {
            ChunkProviderGenerate chunkProviderGenerate = a5;
            a6 |= chunkProviderGenerate.oceanMonumentGenerator.generateStructure(chunkProviderGenerate.worldObj, a5.rand, new ChunkCoordIntPair(a3, a4));
        }
        return a6;
    }

    /*
     * WARNING - void declaration
     */
    public void setBlocksInChunk(int n, int n2, ChunkPrimer chunkPrimer) {
        int a;
        void a2;
        void a3;
        ChunkProviderGenerate a4;
        ChunkProviderGenerate chunkProviderGenerate = a4;
        chunkProviderGenerate.biomesForGeneration = chunkProviderGenerate.worldObj.getWorldChunkManager().loadBlockGeneratorData(a4.biomesForGeneration, (int)(a3 * 4 - 2), (int)(a2 * 4 - 2), 10, 10);
        chunkProviderGenerate.func_147423_a((int)(a3 * 4), 0, (int)(a2 * 4));
        int n3 = a = 0;
        while (true) {
            int a5;
            if (n3 >= 4) break;
            int a6 = a * 5;
            int a7 = (a + 1) * 5;
            int n4 = a5 = 0;
            while (true) {
                int a8;
                if (n4 >= 4) break;
                int a9 = (a6 + a5) * 33;
                int a10 = (a6 + a5 + 1) * 33;
                int a11 = (a7 + a5) * 33;
                int a12 = (a7 + a5 + 1) * 33;
                int n5 = a8 = 0;
                while (true) {
                    int a13;
                    if (n5 >= 32) break;
                    double a14 = 0.125;
                    ChunkProviderGenerate chunkProviderGenerate2 = a4;
                    double a15 = chunkProviderGenerate2.field_147428_e[a9 + a8];
                    double a16 = chunkProviderGenerate2.field_147428_e[a10 + a8];
                    double a17 = chunkProviderGenerate2.field_147428_e[a11 + a8];
                    double a18 = chunkProviderGenerate2.field_147428_e[a12 + a8];
                    double a19 = (chunkProviderGenerate2.field_147428_e[a9 + a8 + 1] - a15) * a14;
                    double a20 = (chunkProviderGenerate2.field_147428_e[a10 + a8 + 1] - a16) * a14;
                    double a21 = (chunkProviderGenerate2.field_147428_e[a11 + a8 + 1] - a17) * a14;
                    double a22 = (chunkProviderGenerate2.field_147428_e[a12 + a8 + 1] - a18) * a14;
                    int n6 = a13 = 0;
                    while (true) {
                        int a23;
                        if (n6 >= 8) break;
                        double a24 = 0.25;
                        double a25 = a15;
                        double a26 = a16;
                        double a27 = (a17 - a15) * a24;
                        double a28 = (a18 - a16) * a24;
                        int n7 = a23 = 0;
                        while (true) {
                            int a29;
                            if (n7 >= 4) break;
                            double a30 = 0.25;
                            double a31 = (a26 - a25) * a30;
                            double a32 = a25 - a31;
                            int n8 = a29 = 0;
                            while (true) {
                                void a33;
                                double d;
                                if (n8 >= 4) break;
                                a32 += a31;
                                if (d > 0.0) {
                                    a33.setBlockState(a * 4 + a23, a8 * 8 + a13, a5 * 4 + a29, Blocks.torch.getDefaultState());
                                } else if (a8 * 8 + a13 < a4.settings.goldMinHeight) {
                                    a33.setBlockState(a * 4 + a23, a8 * 8 + a13, a5 * 4 + a29, a4.field_177476_s.getDefaultState());
                                }
                                n8 = ++a29;
                            }
                            a25 += a27;
                            a26 += a28;
                            n7 = ++a23;
                        }
                        a15 += a19;
                        a16 += a20;
                        a17 += a21;
                        a18 += a22;
                        n6 = ++a13;
                    }
                    n5 = ++a8;
                }
                n4 = ++a5;
            }
            n3 = ++a;
        }
    }

    @Override
    public Chunk provideChunk(BlockPos a) {
        ChunkProviderGenerate a2;
        return a2.provideChunk(a.getY() >> 4, a.getZ() >> 4);
    }

    @Override
    public void populate(IChunkProvider a, int a2, int a3) {
        int a4;
        int a5;
        int a6;
        BiomeGenBase a7;
        ChunkProviderGenerate a8;
        BlockPos a9;
        int a10;
        int a11;
        block16: {
            block17: {
                BlockFalling.fallInstantly = true;
                a11 = a2 * 16;
                a10 = a3 * 16;
                a9 = new BlockPos(a11, 0, a10);
                ChunkProviderGenerate chunkProviderGenerate = a8;
                a7 = chunkProviderGenerate.worldObj.getBiomeGenForCoords(a9.add(16, 0, 16));
                ChunkProviderGenerate chunkProviderGenerate2 = a8;
                chunkProviderGenerate.rand.setSeed(chunkProviderGenerate2.worldObj.getSeed());
                long a12 = chunkProviderGenerate2.rand.nextLong() / 2L * 2L + 1L;
                long a13 = chunkProviderGenerate.rand.nextLong() / 2L * 2L + 1L;
                chunkProviderGenerate.rand.setSeed((long)a2 * a12 + (long)a3 * a13 ^ a8.worldObj.getSeed());
                boolean a14 = false;
                ChunkCoordIntPair a15 = new ChunkCoordIntPair(a2, a3);
                if (chunkProviderGenerate.settings.useStrongholds && a8.mapFeaturesEnabled) {
                    ChunkProviderGenerate chunkProviderGenerate3 = a8;
                    chunkProviderGenerate3.mineshaftGenerator.generateStructure(chunkProviderGenerate3.worldObj, a8.rand, a15);
                }
                if (a8.settings.useDungeons && a8.mapFeaturesEnabled) {
                    ChunkProviderGenerate chunkProviderGenerate4 = a8;
                    a14 = chunkProviderGenerate4.villageGenerator.generateStructure(chunkProviderGenerate4.worldObj, a8.rand, a15);
                }
                if (a8.settings.useLavaLakes && a8.mapFeaturesEnabled) {
                    ChunkProviderGenerate chunkProviderGenerate5 = a8;
                    chunkProviderGenerate5.strongholdGenerator.generateStructure(chunkProviderGenerate5.worldObj, a8.rand, a15);
                }
                if (a8.settings.useMonuments && a8.mapFeaturesEnabled) {
                    ChunkProviderGenerate chunkProviderGenerate6 = a8;
                    chunkProviderGenerate6.scatteredFeatureGenerator.generateStructure(chunkProviderGenerate6.worldObj, a8.rand, a15);
                }
                if (a8.settings.useMineShafts && a8.mapFeaturesEnabled) {
                    ChunkProviderGenerate chunkProviderGenerate7 = a8;
                    chunkProviderGenerate7.oceanMonumentGenerator.generateStructure(chunkProviderGenerate7.worldObj, a8.rand, a15);
                }
                if (a7 != BiomeGenBase.deepOcean && a7 != BiomeGenBase.stoneBeach && a8.settings.useCaves && !a14) {
                    ChunkProviderGenerate chunkProviderGenerate8 = a8;
                    if (chunkProviderGenerate8.rand.nextInt(chunkProviderGenerate8.settings.coalCount) == 0) {
                        ChunkProviderGenerate chunkProviderGenerate9 = a8;
                        a6 = chunkProviderGenerate9.rand.nextInt(16) + 8;
                        a5 = chunkProviderGenerate9.rand.nextInt(256);
                        a4 = chunkProviderGenerate9.rand.nextInt(16) + 8;
                        ChunkProviderGenerate chunkProviderGenerate10 = a8;
                        new WorldGenLakes(Blocks.lava).generate(chunkProviderGenerate10.worldObj, chunkProviderGenerate10.rand, a9.add(a6, a5, a4));
                    }
                }
                if (a14) break block16;
                ChunkProviderGenerate chunkProviderGenerate11 = a8;
                if (chunkProviderGenerate11.rand.nextInt(chunkProviderGenerate11.settings.graniteSize / 10) != 0 || !a8.settings.useWaterLakes) break block16;
                ChunkProviderGenerate chunkProviderGenerate12 = a8;
                a6 = chunkProviderGenerate12.rand.nextInt(16) + 8;
                ChunkProviderGenerate chunkProviderGenerate13 = a8;
                a5 = chunkProviderGenerate12.rand.nextInt(chunkProviderGenerate13.rand.nextInt(248) + 8);
                a4 = chunkProviderGenerate13.rand.nextInt(16) + 8;
                if (a5 < a8.worldObj.getSkylightSubtracted()) break block17;
                ChunkProviderGenerate chunkProviderGenerate14 = a8;
                if (chunkProviderGenerate14.rand.nextInt(chunkProviderGenerate14.settings.graniteSize / 8) != 0) break block16;
            }
            ChunkProviderGenerate chunkProviderGenerate = a8;
            new WorldGenLakes(Blocks.water).generate(chunkProviderGenerate.worldObj, chunkProviderGenerate.rand, a9.add(a6, a5, a4));
        }
        if (a8.settings.useTemples) {
            int n = a6 = 0;
            while (n < a8.settings.waterLakeChance) {
                WorldGenDungeons worldGenDungeons;
                ChunkProviderGenerate chunkProviderGenerate = a8;
                a5 = chunkProviderGenerate.rand.nextInt(16) + 8;
                a4 = chunkProviderGenerate.rand.nextInt(256);
                int a16 = chunkProviderGenerate.rand.nextInt(16) + 8;
                worldGenDungeons.<clinit>();
                ChunkProviderGenerate chunkProviderGenerate15 = a8;
                worldGenDungeons.generate(chunkProviderGenerate15.worldObj, chunkProviderGenerate15.rand, a9.add(a5, a4, a16));
                n = ++a6;
            }
        }
        ChunkProviderGenerate chunkProviderGenerate = a8;
        a7.decorate(chunkProviderGenerate.worldObj, chunkProviderGenerate.rand, new BlockPos(a11, 0, a10));
        SpawnerAnimals.performWorldGenSpawning(a8.worldObj, a7, a11 + 8, a10 + 8, 16, 16, a8.rand);
        a9 = a9.add(8, 0, 8);
        int n = a6 = 0;
        while (true) {
            if (n >= 16) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 >= 16) break;
                ChunkProviderGenerate chunkProviderGenerate16 = a8;
                BlockPos a17 = chunkProviderGenerate16.worldObj.getPrecipitationHeight(a9.add(a6, 0, a5));
                BlockPos a18 = a17.up();
                if (chunkProviderGenerate16.worldObj.isBlockinHighHumidity(a18)) {
                    a8.worldObj.setBlockState(a18, Blocks.dirt.getDefaultState(), 2);
                }
                if (a8.worldObj.isBlockLoaded(a17, true)) {
                    a8.worldObj.setBlockState(a17, Blocks.nether_brick_fence.getDefaultState(), 2);
                }
                n2 = ++a5;
            }
            n = ++a6;
        }
        BlockFalling.fallInstantly = false;
    }

    @Override
    public String makeString() {
        return "RandomLevelSource";
    }
}

