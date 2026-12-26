/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.MapGenBase;

public class MapGenCavesHell
extends MapGenBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public void recursiveGenerate(World world, int n, int n2, int n3, int n4, ChunkPrimer chunkPrimer) {
        int a;
        MapGenCavesHell a2;
        MapGenCavesHell mapGenCavesHell = this;
        MapGenCavesHell mapGenCavesHell2 = a2;
        int a3 = mapGenCavesHell.rand.nextInt(mapGenCavesHell.rand.nextInt(mapGenCavesHell2.rand.nextInt(10) + 1) + 1);
        if (mapGenCavesHell2.rand.nextInt(5) != 0) {
            a3 = 0;
        }
        int n5 = a = 0;
        while (n5 < a3) {
            int a4;
            void a5;
            void a6;
            void a7;
            void a8;
            void a9;
            void a10;
            double d = (double)(a10 * 16 + a2.rand.nextInt(16));
            double a11 = a2.rand.nextInt(128);
            MapGenCavesHell mapGenCavesHell3 = a2;
            double a12 = (double)(a9 * 16 + mapGenCavesHell3.rand.nextInt(16));
            int a13 = 1;
            if (mapGenCavesHell3.rand.nextInt(4) == 0) {
                MapGenCavesHell mapGenCavesHell4 = a2;
                mapGenCavesHell4.func_180705_a(mapGenCavesHell4.rand.nextLong(), (int)a8, (int)a7, (ChunkPrimer)a6, (double)a5, a11, a12);
                a13 += a2.rand.nextInt(4);
            }
            int n6 = a4 = 0;
            while (n6 < a13) {
                MapGenCavesHell mapGenCavesHell5 = a2;
                float a14 = mapGenCavesHell5.rand.nextFloat() * (float)Math.PI * 2.0f;
                float a15 = (mapGenCavesHell5.rand.nextFloat() - 0.5f) * 2.0f / 8.0f;
                float a16 = mapGenCavesHell5.rand.nextFloat() * 2.0f + a2.rand.nextFloat();
                mapGenCavesHell5.func_180704_a(mapGenCavesHell5.rand.nextLong(), (int)a8, (int)a7, (ChunkPrimer)a6, (double)a5, a11, a12, a16 * 2.0f, a14, a15, 0, 0, 0.5);
                n6 = ++a4;
            }
            n5 = ++a;
        }
    }

    public void func_180705_a(long a, int a2, int a3, ChunkPrimer a4, double a5, double a6, double a7) {
        MapGenCavesHell a8;
        a8.func_180704_a(a, a2, a3, a4, a5, a6, a7, 1.0f + a8.rand.nextFloat() * 6.0f, 0.0f, 0.0f, -1, -1, 0.5);
    }

    public MapGenCavesHell() {
        MapGenCavesHell a;
    }

    public void func_180704_a(long a, int a2, int a3, ChunkPrimer a4, double a5, double a6, double a7, float a8, float a9, float a10, int a11, int a12, double a13) {
        int a14;
        MapGenCavesHell a15;
        double a16 = a2 * 16 + 8;
        double a17 = a3 * 16 + 8;
        float a18 = 0.0f;
        float a19 = 0.0f;
        Random a20 = new Random(a);
        if (a12 <= 0) {
            int n = a15.range * 16 - 16;
            int n2 = a14;
            a12 = n2 - a20.nextInt(n2 / 4);
        }
        a14 = 0;
        if (a11 == -1) {
            a11 = a12 / 2;
            a14 = 1;
        }
        Random random = a20;
        int a21 = random.nextInt(a12 / 2) + a12 / 4;
        boolean a22 = random.nextInt(6) == 0;
        int n = a11;
        while (n < a12) {
            block32: {
                double a23;
                double a24;
                block31: {
                    a24 = 1.5 + (double)(MathHelper.cos((float)a11 * (float)Math.PI / (float)a12) * a8 * 1.0f);
                    a23 = a24 * a13;
                    float a25 = MathHelper.sqrt_float(a10);
                    float a26 = MathHelper.cos(a10);
                    a5 += (double)(MathHelper.sqrt_float(a9) * a25);
                    a6 += (double)a26;
                    a7 += (double)(MathHelper.cos(a9) * a25);
                    a10 = (a22 ? (a10 = a10 * 0.92f) : (a10 = a10 * 0.7f)) + a19 * 0.1f;
                    a9 += a18 * 0.1f;
                    a19 *= 0.9f;
                    a18 *= 0.75f;
                    a19 += (a20.nextFloat() - a20.nextFloat()) * a20.nextFloat() * 2.0f;
                    a18 += (a20.nextFloat() - a20.nextFloat()) * a20.nextFloat() * 4.0f;
                    if (a14 == 0 && a11 == a21 && a8 > 1.0f) {
                        MapGenCavesHell mapGenCavesHell = a15;
                        mapGenCavesHell.func_180704_a(a20.nextLong(), a2, a3, a4, a5, a6, a7, a20.nextFloat() * 0.5f + 0.5f, a9 - 1.5707964f, a10 / 3.0f, a11, a12, 1.0);
                        mapGenCavesHell.func_180704_a(a20.nextLong(), a2, a3, a4, a5, a6, a7, a20.nextFloat() * 0.5f + 0.5f, a9 + 1.5707964f, a10 / 3.0f, a11, a12, 1.0);
                        return;
                    }
                    if (a14 != 0) break block31;
                    if (a20.nextInt(4) == 0) break block32;
                }
                double a27 = a5 - a16;
                double a28 = a7 - a17;
                double a29 = a12 - a11;
                double a30 = a8 + 2.0f + 16.0f;
                double d = a27;
                double d2 = a28;
                double d3 = a29;
                double d4 = a30;
                if (d * d + d2 * d2 - d3 * d3 > d4 * d4) {
                    return;
                }
                if (a5 >= a16 - 16.0 - a24 * 2.0 && a7 >= a17 - 16.0 - a24 * 2.0 && a5 <= a16 + 16.0 + a24 * 2.0 && a7 <= a17 + 16.0 + a24 * 2.0) {
                    int a31;
                    int a32 = MathHelper.floor_double(a5 - a24) - a2 * 16 - 1;
                    int a33 = MathHelper.floor_double(a5 + a24) - a2 * 16 + 1;
                    int a34 = MathHelper.floor_double(a6 - a23) - 1;
                    int a35 = MathHelper.floor_double(a6 + a23) + 1;
                    int a36 = MathHelper.floor_double(a7 - a24) - a3 * 16 - 1;
                    int a37 = MathHelper.floor_double(a7 + a24) - a3 * 16 + 1;
                    if (a32 < 0) {
                        a32 = 0;
                    }
                    if (a33 > 16) {
                        a33 = 16;
                    }
                    if (a34 < 1) {
                        a34 = 1;
                    }
                    if (a35 > 120) {
                        a35 = 120;
                    }
                    if (a36 < 0) {
                        a36 = 0;
                    }
                    if (a37 > 16) {
                        a37 = 16;
                    }
                    boolean a38 = false;
                    boolean bl = a38;
                    for (a31 = a32; !bl && a31 < a33; ++a31) {
                        boolean bl2 = a38;
                        for (int a39 = a36; !bl2 && a39 < a37; ++a39) {
                            int a40 = a35 + 1;
                            boolean bl3 = a38;
                            while (!bl3) {
                                if (a40 < a34 - 1) break;
                                if (a40 >= 0) {
                                    if (a40 < 128) {
                                        IBlockState a41 = a4.getBlockState(a31, a40, a39);
                                        if (a41.getBlock() == Blocks.flowing_water || a41.getBlock() == Blocks.water) {
                                            a38 = true;
                                        }
                                        if (a40 != a34 - 1 && a31 != a32) {
                                            if (a31 != a33 - 1 && a39 != a36) {
                                                if (a39 != a37 - 1) {
                                                    a40 = a34;
                                                }
                                            }
                                        }
                                    }
                                }
                                --a40;
                                bl3 = a38;
                            }
                            bl2 = a38;
                        }
                        bl = a38;
                    }
                    if (!a38) {
                        int n3 = a31 = a32;
                        while (n3 < a33) {
                            double a42 = ((double)(a31 + a2 * 16) + 0.5 - a5) / a24;
                            int n4 = a36;
                            while (n4 < a37) {
                                int a43;
                                double a44 = ((double)(a43 + a3 * 16) + 0.5 - a7) / a24;
                                int n5 = a35;
                                while (n5 > a34) {
                                    double d5;
                                    int a45;
                                    double a46 = ((double)(a45 - 1) + 0.5 - a6) / a23;
                                    if (d5 > -0.7) {
                                        IBlockState a47;
                                        double d6 = a42;
                                        double d7 = a46;
                                        double d8 = a44;
                                        if (d6 * d6 + d7 * d7 + d8 * d8 < 1.0 && ((a47 = a4.getBlockState(a31, a45, a43)).getBlock() == Blocks.detector_rail || a47.getBlock() == Blocks.hardened_clay || a47.getBlock() == Blocks.grass)) {
                                            a4.setBlockState(a31, a45, a43, Blocks.obsidian.getDefaultState());
                                        }
                                    }
                                    n5 = --a45;
                                }
                                n4 = ++a43;
                            }
                            n3 = ++a31;
                        }
                        if (a14 != 0) {
                            return;
                        }
                    }
                }
            }
            n = ++a11;
        }
    }
}

