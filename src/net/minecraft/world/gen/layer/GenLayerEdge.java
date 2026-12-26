/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerEdge$Mode;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerEdge
extends GenLayer {
    private final GenLayerEdge$Mode field_151627_c;

    /*
     * Unable to fully structure code
     */
    @Override
    private int[] getInts(int a, int a, int a, int a) {
        a = a - 1;
        a = a - 1;
        a = 1 + a + 1;
        a = 1 + a + 1;
        a = a.parent.getInts(a, a, a, a);
        a = IntCache.getIntCache(a * a);
        v0 = a = 0;
        while (v0 < a) {
            v1 = a = 0;
            while (v1 < a) {
                block7: {
                    a = a[a + 1 + (a + 1) * a];
                    if (a != 4) break block7;
                    a = a[a + 1 + (a + 1 - 1) * a];
                    a = a[a + 1 + 1 + (a + 1) * a];
                    a = a[a + 1 - 1 + (a + 1) * a];
                    a = a[a + 1 + (a + 1 + 1) * a];
                    if (a == 2) ** GOTO lbl-1000
                    if (a == 2) ** GOTO lbl-1000
                    if (a == 2) ** GOTO lbl-1000
                    if (a == 2) lbl-1000:
                    // 4 sources

                    {
                        v2 = true;
                    } else {
                        v2 = false;
                    }
                    a = v2;
                    if (a == 1) ** GOTO lbl-1000
                    if (a == 1) ** GOTO lbl-1000
                    if (a == 1) ** GOTO lbl-1000
                    if (a == 1) lbl-1000:
                    // 4 sources

                    {
                        v3 = true;
                    } else {
                        v3 = false;
                    }
                    a = v3;
                    if (a || a) {
                        a = 3;
                    }
                }
                v4 = a + a * a;
                a[v4] = a;
                v1 = ++a;
            }
            v0 = ++a;
        }
        return a;
    }

    private int[] getIntsCoolWarm(int a, int a2, int a3, int a4) {
        int a5;
        GenLayerEdge a6;
        int[] a7 = a6.parent.getInts(a, a2, a3, a4);
        int[] a8 = IntCache.getIntCache(a3 * a4);
        int n = a5 = 0;
        while (n < a4) {
            int a9;
            int n2 = a9 = 0;
            while (n2 < a3) {
                int n3 = a9;
                a6.initChunkSeed(n3 + a, a5 + a2);
                int a10 = a7[n3 + a5 * a3];
                if (a10 != 0) {
                    if (a6.nextInt(13) == 0) {
                        a10 |= 1 + a6.nextInt(15) << 8 & 0xF00;
                    }
                }
                int n4 = a9 + a5 * a3;
                a8[n4] = a10;
                n2 = ++a9;
            }
            n = ++a5;
        }
        return a8;
    }

    /*
     * WARNING - void declaration
     */
    public GenLayerEdge(long l, GenLayer genLayer, GenLayerEdge$Mode genLayerEdge$Mode) {
        void a;
        void a2;
        GenLayerEdge a3;
        GenLayerEdge genLayerEdge = a3;
        super.initWorldGenSeed((long)a2);
        genLayerEdge.parent = a;
        genLayerEdge.field_151627_c = genLayerEdge$Mode;
    }

    /*
     * Unable to fully structure code
     */
    private int[] getIntsHeatIce(int a, int a, int a, int a) {
        a = a - 1;
        a = a - 1;
        a = 1 + a + 1;
        a = 1 + a + 1;
        a = a.parent.getInts(a, a, a, a);
        a = IntCache.getIntCache(a * a);
        v0 = a = 0;
        while (v0 < a) {
            v1 = a = 0;
            while (v1 < a) {
                block7: {
                    v2 = a;
                    a.initChunkSeed(v2 + a, a + a);
                    a = a[v2 + 1 + (a + 1) * a];
                    if (a != 1) break block7;
                    a = a[a + 1 + (a + 1 - 1) * a];
                    a = a[a + 1 + 1 + (a + 1) * a];
                    a = a[a + 1 - 1 + (a + 1) * a];
                    a = a[a + 1 + (a + 1 + 1) * a];
                    if (a == 3) ** GOTO lbl-1000
                    if (a == 3) ** GOTO lbl-1000
                    if (a == 3) ** GOTO lbl-1000
                    if (a == 3) lbl-1000:
                    // 4 sources

                    {
                        v3 = true;
                    } else {
                        v3 = false;
                    }
                    a = v3;
                    if (a == 4) ** GOTO lbl-1000
                    if (a == 4) ** GOTO lbl-1000
                    if (a == 4) ** GOTO lbl-1000
                    if (a == 4) lbl-1000:
                    // 4 sources

                    {
                        v4 = true;
                    } else {
                        v4 = false;
                    }
                    a = v4;
                    if (a || a) {
                        a = 2;
                    }
                }
                v5 = a + a * a;
                a[v5] = a;
                v1 = ++a;
            }
            v0 = ++a;
        }
        return a;
    }

    /*
     * Enabled aggressive block sorting
     */
    public int[] getIntsSpecial(int a, int a2, int a3, int a4) {
        GenLayerEdge a5;
        switch (a5.field_151627_c) {
            default: {
                return a5.getIntsHeatIce(a, a2, a3, a4);
            }
            case SPECIAL: {
                return a5.getInts(a, a2, a3, a4);
            }
            case COOL_WARM: 
        }
        return a5.getIntsCoolWarm(a, a2, a3, a4);
    }
}

