/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;
import net.minecraft.world.gen.layer.GenLayer$1;
import net.minecraft.world.gen.layer.GenLayer$2;
import net.minecraft.world.gen.layer.GenLayerAddIsland;
import net.minecraft.world.gen.layer.GenLayerAddMushroomIsland;
import net.minecraft.world.gen.layer.GenLayerAddSnow;
import net.minecraft.world.gen.layer.GenLayerBiome;
import net.minecraft.world.gen.layer.GenLayerBiomeEdge;
import net.minecraft.world.gen.layer.GenLayerDeepOcean;
import net.minecraft.world.gen.layer.GenLayerEdge;
import net.minecraft.world.gen.layer.GenLayerEdge$Mode;
import net.minecraft.world.gen.layer.GenLayerFuzzyZoom;
import net.minecraft.world.gen.layer.GenLayerHills;
import net.minecraft.world.gen.layer.GenLayerIsland;
import net.minecraft.world.gen.layer.GenLayerRareBiome;
import net.minecraft.world.gen.layer.GenLayerRemoveTooMuchOcean;
import net.minecraft.world.gen.layer.GenLayerRiver;
import net.minecraft.world.gen.layer.GenLayerRiverInit;
import net.minecraft.world.gen.layer.GenLayerRiverMix;
import net.minecraft.world.gen.layer.GenLayerShore;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import net.minecraft.world.gen.layer.GenLayerVoronoiZoom;
import net.minecraft.world.gen.layer.GenLayerZoom;

public abstract class GenLayer {
    public GenLayer parent;
    private long worldGenSeed;
    public long chunkSeed;
    private long baseSeed;

    public GenLayer(long a) {
        GenLayer a2;
        a2.baseSeed = a;
        if (a2.parent != null) {
            a2.parent(a);
        }
        GenLayer genLayer = a2;
        genLayer.baseSeed *= a2.baseSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.baseSeed += a2.chunkSeed;
        genLayer.baseSeed *= a2.baseSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.baseSeed += a2.chunkSeed;
        genLayer.baseSeed *= a2.baseSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.baseSeed += a2.chunkSeed;
    }

    /*
     * WARNING - void declaration
     */
    public int selectRandom(int ... nArray) {
        void a;
        void v0 = a;
        return (int)v0[this.nextInt(((void)v0).length)];
    }

    public int nextInt(int a) {
        GenLayer a2;
        int a3 = (int)((a2.worldGenSeed >> 24) % (long)a);
        if (a3 < 0) {
            a3 += a;
        }
        GenLayer genLayer = a2;
        genLayer.worldGenSeed *= a2.worldGenSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.worldGenSeed += a2.baseSeed;
        return a3;
    }

    public abstract int[] getInts(int var1, int var2, int var3, int var4);

    public void initChunkSeed(long a, long a2) {
        GenLayer a3;
        GenLayer genLayer = a3;
        genLayer.worldGenSeed = genLayer.baseSeed;
        genLayer.worldGenSeed *= a3.worldGenSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.worldGenSeed += a;
        genLayer.worldGenSeed *= a3.worldGenSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.worldGenSeed += a2;
        genLayer.worldGenSeed *= a3.worldGenSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.worldGenSeed += a;
        genLayer.worldGenSeed *= a3.worldGenSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.worldGenSeed += a2;
    }

    public void initWorldGenSeed(long a) {
        GenLayer a2;
        GenLayer genLayer = a2;
        a2();
        a2.chunkSeed = a;
        genLayer.chunkSeed *= a2.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.chunkSeed += a;
        genLayer.chunkSeed *= a2.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.chunkSeed += a;
        genLayer.chunkSeed *= a2.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        genLayer.chunkSeed += a;
    }

    public int selectModeOrRandom(int a, int a2, int a3, int a4) {
        GenLayer a5;
        if (a2 == a3 && a3 == a4) {
            return a2;
        }
        if (a == a2 && a == a3) {
            return a;
        }
        if (a == a2 && a == a4) {
            return a;
        }
        if (a == a3 && a == a4) {
            return a;
        }
        if (a == a2 && a3 != a4) {
            return a;
        }
        if (a == a3 && a2 != a4) {
            return a;
        }
        if (a == a4 && a2 != a3) {
            return a;
        }
        if (a2 == a3 && a != a4) {
            return a2;
        }
        if (a2 == a4 && a != a3) {
            return a2;
        }
        if (a3 == a4 && a != a2) {
            return a3;
        }
        int[] nArray = new int[4];
        nArray[0] = a;
        nArray[1] = a2;
        nArray[2] = a3;
        nArray[3] = a4;
        return a5.selectRandom(nArray);
    }

    public static boolean isBiomeOceanic(int a) {
        if (a == BiomeGenBase.taigaHills.fillerBlockMetadata || a == BiomeGenBase.coldTaigaHills.fillerBlockMetadata || a == BiomeGenBase.birchForestHills.fillerBlockMetadata) {
            return true;
        }
        return false;
    }

    public static String method1863(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public static boolean biomesEqualOrMesaPlateau(int a, int a2) {
        if (a == a2) {
            return true;
        }
        if (a != BiomeGenBase.coldBeach.fillerBlockMetadata && a != BiomeGenBase.forest.fillerBlockMetadata) {
            block6: {
                BiomeGenBase a3 = BiomeGenBase.getBiome(a);
                BiomeGenBase a4 = BiomeGenBase.getBiome(a2);
                try {
                    if (a3 == null || a4 == null) break block6;
                    return a3.isEqualTo(a4);
                }
                catch (Throwable a5) {
                    void a6;
                    CrashReport a7 = CrashReport.makeCrashReport(a5, "Comparing biomes");
                    CrashReportCategory crashReportCategory = a7.makeCategory("Biomes being compared");
                    void v0 = a6;
                    void v1 = a6;
                    v1.addCrashSection("Biome A ID", a);
                    v1.addCrashSection("Biome B ID", a2);
                    v0.addCrashSectionCallable("Biome A", new GenLayer$1(a3));
                    v0.addCrashSectionCallable("Biome B", new GenLayer$2(a4));
                    throw new ReportedException(a7);
                }
            }
            boolean bl = false;
            return bl;
        }
        if (a2 == BiomeGenBase.coldBeach.fillerBlockMetadata || a2 == BiomeGenBase.forest.fillerBlockMetadata) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static GenLayer[] initializeAllBiomeGenerators(long a, WorldType a2, String a3) {
        void a4;
        int a5;
        GenLayer a6 = new GenLayerIsland(1L);
        a6 = new GenLayerFuzzyZoom(2000L, a6);
        GenLayerAddIsland a7 = new GenLayerAddIsland(1L, a6);
        GenLayerZoom a8 = new GenLayerZoom(2001L, a7);
        GenLayerAddIsland a9 = new GenLayerAddIsland(2L, a8);
        a9 = new GenLayerAddIsland(50L, a9);
        a9 = new GenLayerAddIsland(70L, a9);
        GenLayerRiverInit a10 = new GenLayerRiverInit(2L, a9);
        GenLayerSmooth a11 = new GenLayerSmooth(2L, a10);
        GenLayerAddIsland a12 = new GenLayerAddIsland(3L, a11);
        GenLayerEdge a13 = new GenLayerEdge(2L, a12, GenLayerEdge$Mode.HEAT_ICE);
        a13 = new GenLayerEdge(2L, a13, GenLayerEdge$Mode.SPECIAL);
        a13 = new GenLayerEdge(3L, a13, GenLayerEdge$Mode.COOL_WARM);
        GenLayerZoom a14 = new GenLayerZoom(2002L, a13);
        a14 = new GenLayerZoom(2003L, a14);
        GenLayerAddIsland a15 = new GenLayerAddIsland(4L, a14);
        GenLayerAddMushroomIsland a16 = new GenLayerAddMushroomIsland(5L, a15);
        GenLayerDeepOcean a17 = new GenLayerDeepOcean(4L, a16);
        GenLayer a18 = GenLayerZoom.magnify(1000L, a17, 0);
        ChunkProviderSettings a19 = null;
        int a20 = 4;
        int a21 = 4;
        if (a2 == WorldType.DEFAULT_1_1 && a3.length() > 0) {
            a19 = ChunkProviderSettings$Factory.jsonToFactory(a3).func_177864_b();
            a20 = a19.lapisSize;
            a21 = a19.redstoneCount;
        }
        if (a2 == WorldType.AMPLIFIED) {
            a20 = 6;
        }
        GenLayer a22 = GenLayerZoom.magnify(1000L, a18, 0);
        GenLayerAddSnow a23 = new GenLayerAddSnow(100L, a22);
        GenLayerBiome a24 = new GenLayerBiome(200L, a18, a2, a3);
        GenLayer a25 = GenLayerZoom.magnify(1000L, a24, 2);
        GenLayerBiomeEdge a26 = new GenLayerBiomeEdge(1000L, a25);
        GenLayer a27 = GenLayerZoom.magnify(1000L, a23, 2);
        GenLayer a28 = new GenLayerHills(1000L, a26, a27);
        GenLayer a29 = GenLayerZoom.magnify(1000L, a23, 2);
        a29 = GenLayerZoom.magnify(1000L, a29, a21);
        GenLayerRiver a30 = new GenLayerRiver(1L, a29);
        GenLayerRemoveTooMuchOcean a31 = new GenLayerRemoveTooMuchOcean(1000L, a30);
        a28 = new GenLayerRareBiome(1001L, a28);
        int n = a5 = 0;
        while (n < a20) {
            block8: {
                block7: {
                    a28 = new GenLayerZoom(1000 + a5, a28);
                    if (a5 == 0) {
                        a28 = new GenLayerAddIsland(3L, a28);
                    }
                    if (a5 == 1) break block7;
                    if (a20 != 1) break block8;
                }
                a28 = new GenLayerShore(1000L, a28);
            }
            n = ++a5;
        }
        GenLayerRemoveTooMuchOcean a210 = new GenLayerRemoveTooMuchOcean(1000L, a28);
        GenLayerRiverMix a32 = new GenLayerRiverMix(100L, a210, a31);
        GenLayerVoronoiZoom genLayerVoronoiZoom = new GenLayerVoronoiZoom(10L, a32);
        long l = a;
        a32.initWorldGenSeed(l);
        a4(l);
        GenLayer[] genLayerArray = new GenLayer[3];
        genLayerArray[0] = a32;
        genLayerArray[1] = a4;
        genLayerArray[2] = a32;
        return genLayerArray;
    }
}

