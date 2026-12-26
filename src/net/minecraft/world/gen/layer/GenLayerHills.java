/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GenLayerHills
extends GenLayer {
    private GenLayer field_151628_d;
    private static final Logger logger = LogManager.getLogger();

    /*
     * Unable to fully structure code
     */
    @Override
    public int[] getInts(int a, int a, int a, int a) {
        v0 = a;
        a = v0.parent.getInts(a - 1, a - 1, a + 2, a + 2);
        a = v0.field_151628_d.getInts(a - 1, a - 1, a + 2, a + 2);
        a = IntCache.getIntCache(a * a);
        v1 = a = 0;
        while (v1 < a) {
            v2 = a = 0;
            while (v2 < a) {
                block16: {
                    block19: {
                        block32: {
                            block31: {
                                block30: {
                                    block29: {
                                        block28: {
                                            block27: {
                                                block26: {
                                                    block25: {
                                                        block24: {
                                                            block23: {
                                                                block22: {
                                                                    block21: {
                                                                        block20: {
                                                                            block18: {
                                                                                block17: {
                                                                                    block15: {
                                                                                        v3 = a;
                                                                                        a.initChunkSeed(v3 + a, a + a);
                                                                                        a = a[v3 + 1 + (a + 1) * (a + 2)];
                                                                                        a = a[a + 1 + (a + 1) * (a + 2)];
                                                                                        a = (a - 2) % 29 == 0;
                                                                                        if (a > 255) {
                                                                                            GenLayerHills.logger.debug(new StringBuilder().insert(0, "old! ").append(a).toString());
                                                                                        }
                                                                                        if (a == 0) break block15;
                                                                                        if (a < 2) break block15;
                                                                                        if ((a - 2) % 29 != 1) break block15;
                                                                                        if (a >= 128) break block15;
                                                                                        a[a + a * a] = BiomeGenBase.getBiome(a + 128) != null ? a + 128 : a;
                                                                                        break block16;
                                                                                    }
                                                                                    if (a.nextInt(3) == 0 || a) break block17;
                                                                                    a[a + a * a] = a;
                                                                                    break block16;
                                                                                }
                                                                                a = a;
                                                                                if (a != BiomeGenBase.deepOcean.fillerBlockMetadata) break block18;
                                                                                a = BiomeGenBase.stoneBeach.fillerBlockMetadata;
                                                                                v4 = a;
                                                                                break block19;
                                                                            }
                                                                            if (a != BiomeGenBase.frozenOcean.fillerBlockMetadata) break block20;
                                                                            a = BiomeGenBase.frozenRiver.fillerBlockMetadata;
                                                                            v4 = a;
                                                                            break block19;
                                                                        }
                                                                        if (a != BiomeGenBase.extremeHillsPlus.fillerBlockMetadata) break block21;
                                                                        a = BiomeGenBase.plains.fillerBlockMetadata;
                                                                        v4 = a;
                                                                        break block19;
                                                                    }
                                                                    if (a != BiomeGenBase.megaTaiga.fillerBlockMetadata) break block22;
                                                                    a = BiomeGenBase.mushroomIsland.fillerBlockMetadata;
                                                                    v4 = a;
                                                                    break block19;
                                                                }
                                                                if (a != BiomeGenBase.jungle.fillerBlockMetadata) break block23;
                                                                a = BiomeGenBase.jungleEdge.fillerBlockMetadata;
                                                                v4 = a;
                                                                break block19;
                                                            }
                                                            if (a != BiomeGenBase.field_180279_ad.fillerBlockMetadata) break block24;
                                                            a = BiomeGenBase.swampland.fillerBlockMetadata;
                                                            v4 = a;
                                                            break block19;
                                                        }
                                                        if (a != BiomeGenBase.savannaPlateau.fillerBlockMetadata) break block25;
                                                        a = BiomeGenBase.beach.fillerBlockMetadata;
                                                        v4 = a;
                                                        break block19;
                                                    }
                                                    if (a != BiomeGenBase.mushroomIsland.fillerBlockMetadata) break block26;
                                                    if (a.nextInt(3) == 0) {
                                                        a = BiomeGenBase.frozenRiver.fillerBlockMetadata;
                                                        v4 = a;
                                                    } else {
                                                        a = BiomeGenBase.frozenOcean.fillerBlockMetadata;
                                                        v4 = a;
                                                    }
                                                    break block19;
                                                }
                                                if (a != BiomeGenBase.river.fillerBlockMetadata) break block27;
                                                a = BiomeGenBase.sky.fillerBlockMetadata;
                                                v4 = a;
                                                break block19;
                                            }
                                            if (a != BiomeGenBase.mesa.fillerBlockMetadata) break block28;
                                            a = BiomeGenBase.hell.fillerBlockMetadata;
                                            v4 = a;
                                            break block19;
                                        }
                                        if (a != BiomeGenBase.taigaHills.fillerBlockMetadata) break block29;
                                        a = BiomeGenBase.coldTaigaHills.fillerBlockMetadata;
                                        v4 = a;
                                        break block19;
                                    }
                                    if (a != BiomeGenBase.desertHills.fillerBlockMetadata) break block30;
                                    a = BiomeGenBase.birchForest.fillerBlockMetadata;
                                    v4 = a;
                                    break block19;
                                }
                                if (a != BiomeGenBase.megaTaigaHills.fillerBlockMetadata) break block31;
                                a = BiomeGenBase.savanna.fillerBlockMetadata;
                                v4 = a;
                                break block19;
                            }
                            if (!GenLayerHills.biomesEqualOrMesaPlateau(a, BiomeGenBase.coldBeach.fillerBlockMetadata)) break block32;
                            a = BiomeGenBase.coldTaiga.fillerBlockMetadata;
                            v4 = a;
                            break block19;
                        }
                        if (a != BiomeGenBase.coldTaigaHills.fillerBlockMetadata) ** GOTO lbl166
                        if (a.nextInt(3) != 0) ** GOTO lbl166
                        a = a.nextInt(2);
                        if (a == 0) {
                            a = BiomeGenBase.mushroomIsland.fillerBlockMetadata;
                            v4 = a;
                        } else {
                            a = BiomeGenBase.frozenOcean.fillerBlockMetadata;
lbl166:
                            // 3 sources

                            v4 = a;
                        }
                    }
                    if (!v4 || a == a) ** GOTO lbl175
                    if (BiomeGenBase.getBiome(a + 128) != null) {
                        v5 = a += 128;
                    } else {
                        a = a;
lbl175:
                        // 2 sources

                        v5 = a;
                    }
                    if (v5 == a) {
                        a[a + a * a] = a;
                    } else {
                        a = a[a + 1 + (a + 1 - 1) * (a + 2)];
                        a = a[a + 1 + 1 + (a + 1) * (a + 2)];
                        a = a[a + 1 - 1 + (a + 1) * (a + 2)];
                        a = a[a + 1 + (a + 1 + 1) * (a + 2)];
                        a = 0;
                        if (GenLayerHills.biomesEqualOrMesaPlateau(a, a)) {
                            ++a;
                        }
                        if (GenLayerHills.biomesEqualOrMesaPlateau(a, a)) {
                            ++a;
                        }
                        if (GenLayerHills.biomesEqualOrMesaPlateau(a, a)) {
                            ++a;
                        }
                        if (GenLayerHills.biomesEqualOrMesaPlateau(a, a)) {
                            ++a;
                        }
                        a[a + a * a] = a >= 3 ? a : a;
                    }
                }
                v2 = ++a;
            }
            v1 = ++a;
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerHills(long l, GenLayer genLayer, GenLayer genLayer2) {
        void a;
        void a2;
        GenLayerHills a3;
        GenLayerHills genLayerHills = a3;
        super.initWorldGenSeed((long)a2);
        genLayerHills.parent = a;
        genLayerHills.field_151628_d = genLayer2;
    }
}

