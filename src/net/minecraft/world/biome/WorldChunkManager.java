/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeCache;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class WorldChunkManager {
    private GenLayer genBiomes;
    private String field_180301_f;
    private BiomeCache biomeCache;
    private GenLayer biomeIndexLayer;
    private List biomesToSpawnIn;

    /*
     * WARNING - void declaration
     */
    public float[] getRainfall(float[] a, int a2, int a3, int a4, int a5) {
        int a6;
        WorldChunkManager a7;
        IntCache.<clinit>();
        if (a == null || a.length < a4 * a5) {
            a = new float[a4 * a5];
        }
        int[] a8 = a7.genBiomes.getInts(a2, a3, a4, a5);
        int n = a6 = 0;
        while (n < a4 * a5) {
            try {
                float f;
                float a9 = (float)BiomeGenBase.getBiomeFromBiomeList(a8[a6], BiomeGenBase.extremeHills).getIntRainfall() / 65536.0f;
                if (f > 1.0f) {
                    a9 = 1.0f;
                }
                a[a6] = a9;
            }
            catch (Throwable a10) {
                void a11;
                CrashReport a12 = CrashReport.makeCrashReport(a10, "Invalid Biome id");
                CrashReportCategory crashReportCategory = a12.makeCategory("DownfallBlock");
                void v2 = a11;
                v2.addCrashSection("biome id", a6);
                v2.addCrashSection("downfalls[] size", a.length);
                void v3 = a11;
                void v4 = a11;
                v4.addCrashSection("x", a2);
                v4.addCrashSection("z", a3);
                v3.addCrashSection("w", a4);
                v3.addCrashSection("h", a5);
                throw new ReportedException(a12);
            }
            n = ++a6;
        }
        return a;
    }

    public BiomeGenBase[] getBiomeGenAt(BiomeGenBase[] a, int a2, int a3, int a4, int a5, boolean a6) {
        int a7;
        WorldChunkManager a8;
        IntCache.<clinit>();
        if (a == null || a.length < a4 * a5) {
            a = new BiomeGenBase[a4 * a5];
        }
        if (a6) {
            if (a4 == 16) {
                if (a5 == 16) {
                    if ((a2 & 0xF) == 0) {
                        if ((a3 & 0xF) == 0) {
                            BiomeGenBase[] a9 = a8.biomeCache.getCachedBiomes(a2, a3);
                            System.arraycopy(a9, 0, a, 0, a4 * a5);
                            return a;
                        }
                    }
                }
            }
        }
        int[] a10 = a8.genBiomes.getInts(a2, a3, a4, a5);
        int n = a7 = 0;
        while (n < a4 * a5) {
            int n2 = a7++;
            a[n2] = BiomeGenBase.getBiomeFromBiomeList(a10[n2], BiomeGenBase.extremeHills);
            n = a7;
        }
        return a;
    }

    public WorldChunkManager() {
        WorldChunkManager a;
        WorldChunkManager worldChunkManager = a;
        WorldChunkManager worldChunkManager2 = a;
        worldChunkManager.biomeCache = new BiomeCache(a);
        a.field_180301_f = "";
        worldChunkManager.biomesToSpawnIn = Lists.newArrayList();
        a.biomesToSpawnIn.add(BiomeGenBase.frozenOcean);
        a.biomesToSpawnIn.add(BiomeGenBase.mushroomIsland);
        a.biomesToSpawnIn.add(BiomeGenBase.jungle);
        a.biomesToSpawnIn.add(BiomeGenBase.jungleEdge);
        a.biomesToSpawnIn.add(BiomeGenBase.frozenRiver);
        a.biomesToSpawnIn.add(BiomeGenBase.mesa);
        a.biomesToSpawnIn.add(BiomeGenBase.hell);
    }

    public void cleanupCache() {
        WorldChunkManager a;
        a.biomeCache.cleanupCache();
    }

    public WorldChunkManager(World a) {
        a2(a.getSeed(), a.getWorldInfo().getTerrainType(), a.getWorldInfo().getWorldName());
        WorldChunkManager a2;
    }

    public BiomeGenBase getBiomeGenerator(BlockPos a) {
        WorldChunkManager a2;
        return a2.getBiomeGenerator(a, null);
    }

    public BiomeGenBase getBiomeGenerator(BlockPos a, BiomeGenBase a2) {
        WorldChunkManager a3;
        return a3.biomeCache.func_180284_a(a.getY(), a.getZ(), a2);
    }

    public BiomeGenBase[] getBiomesForGeneration(BiomeGenBase[] a, int a2, int a3, int a4, int a5) {
        WorldChunkManager a6;
        return a6.getBiomeGenAt(a, a2, a3, a4, a5, true);
    }

    /*
     * WARNING - void declaration
     */
    public WorldChunkManager(long l, WorldType worldType, String string) {
        void a;
        void a2;
        WorldChunkManager a3;
        WorldChunkManager worldChunkManager = a3;
        a3();
        worldChunkManager.field_180301_f = a2;
        GenLayer[] a4 = GenLayer.initializeAllBiomeGenerators(l, (WorldType)a, (String)a2);
        worldChunkManager.biomeIndexLayer = a4[0];
        worldChunkManager.genBiomes = a4[1];
    }

    public List getBiomesToSpawnIn() {
        WorldChunkManager a;
        return a.biomesToSpawnIn;
    }

    public BlockPos findBiomePosition(int a, int a2, int a3, List a4, Random a5) {
        int a6;
        WorldChunkManager a7;
        IntCache.<clinit>();
        int a8 = a - a3 >> 2;
        int a9 = a2 - a3 >> 2;
        int a10 = a + a3 >> 2;
        int a11 = a2 + a3 >> 2;
        int a12 = a10 - a8 + 1;
        int a13 = a11 - a9 + 1;
        int[] a14 = a7.biomeIndexLayer.getInts(a8, a9, a12, a13);
        BlockPos a15 = null;
        int a16 = 0;
        int n = a6 = 0;
        while (n < a12 * a13) {
            block3: {
                int a17;
                int a18;
                block4: {
                    a18 = a8 + a6 % a12 << 2;
                    a17 = a9 + a6 / a12 << 2;
                    BiomeGenBase a19 = BiomeGenBase.getBiome(a14[a6]);
                    if (!a4.contains(a19)) break block3;
                    if (a15 == null) break block4;
                    if (a5.nextInt(a16 + 1) != 0) break block3;
                }
                ++a16;
                a15 = new BlockPos(a18, 0, a17);
            }
            n = ++a6;
        }
        return a15;
    }

    public BiomeGenBase[] loadBlockGeneratorData(BiomeGenBase[] a, int a2, int a3, int a4, int a5) {
        WorldChunkManager a6;
        IntCache.<clinit>();
        if (a == null || a.length < a4 * a5) {
            a = new BiomeGenBase[a4 * a5];
        }
        int[] a7 = a6.biomeIndexLayer.getInts(a2, a3, a4, a5);
        try {
            int a8;
            int n = a8 = 0;
            while (n < a4 * a5) {
                int n2 = a8++;
                a[n2] = BiomeGenBase.getBiomeFromBiomeList(a7[n2], BiomeGenBase.extremeHills);
                n = a8;
            }
        }
        catch (Throwable a9) {
            CrashReport a10 = CrashReport.makeCrashReport(a9, "Invalid Biome id");
            CrashReportCategory a11 = a10.makeCategory("RawBiomeBlock");
            a11.addCrashSection("biomes[] size", a.length);
            CrashReportCategory crashReportCategory = a11;
            CrashReportCategory crashReportCategory2 = a11;
            crashReportCategory2.addCrashSection("x", a2);
            crashReportCategory2.addCrashSection("z", a3);
            crashReportCategory.addCrashSection("w", a4);
            crashReportCategory.addCrashSection("h", a5);
            throw new ReportedException(a10);
        }
        return a;
    }

    public float getTemperatureAtHeight(float a, int a2) {
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public boolean areBiomesViable(int a, int a2, int a3, List a4) {
        boolean bl;
        Object a5;
        int n;
        WorldChunkManager a6;
        IntCache.<clinit>();
        int a7 = a - a3 >> 2;
        int a8 = a2 - a3 >> 2;
        int a9 = a + a3 >> 2;
        int a10 = a2 + a3 >> 2;
        int a11 = a9 - a7 + 1;
        int a12 = a10 - a8 + 1;
        int[] a13 = a6.biomeIndexLayer.getInts(a7, a8, a11, a12);
        try {
            int a14;
            n = a14 = 0;
            while (n < a11 * a12) {
                a5 = BiomeGenBase.getBiome(a13[a14]);
                if (a4.contains(a5)) break block5;
                bl = false;
            }
        }
        catch (Throwable a15) {
            void a16;
            a5 = CrashReport.makeCrashReport(a15, "Invalid Biome id");
            CrashReportCategory crashReportCategory = ((CrashReport)a5).makeCategory("Layer");
            void v2 = a16;
            void v3 = a16;
            a16.addCrashSection("Layer", a6.biomeIndexLayer.toString());
            v3.addCrashSection("x", a);
            v3.addCrashSection("z", a2);
            v2.addCrashSection("radius", a3);
            v2.addCrashSection("allowed", a4);
            throw new ReportedException((CrashReport)a5);
        }
        {
            block5: {
                return bl;
            }
            n = ++a14;
            continue;
        }
        boolean bl2 = true;
        return bl2;
    }

    public static String method2858(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (3 ^ 5) << 1;
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 3);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 3 << 1;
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
}

