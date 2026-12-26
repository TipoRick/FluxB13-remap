/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerDeepOcean
extends GenLayer {
    /*
     * WARNING - void declaration
     */
    public GenLayerDeepOcean(long l, GenLayer genLayer) {
        super.initWorldGenSeed((long)a);
        void a;
        GenLayerDeepOcean a2;
        a2.parent = genLayer;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public int[] getInts(int a, int a, int a, int a) {
        a = a - 1;
        a = a - 1;
        a = a + 2;
        a = a + 2;
        a = a.parent.getInts(a, a, a, a);
        a = IntCache.getIntCache(a * a);
        v0 = a = 0;
        while (v0 < a) {
            v1 = a = 0;
            while (v1 < a) {
                a = a[a + 1 + (a + 1 - 1) * (a + 2)];
                a = a[a + 1 + 1 + (a + 1) * (a + 2)];
                a = a[a + 1 - 1 + (a + 1) * (a + 2)];
                a = a[a + 1 + (a + 1 + 1) * (a + 2)];
                a = a[a + 1 + (a + 1) * a];
                a = 0;
                if (a == 0) {
                    ++a;
                }
                if (a == 0) {
                    ++a;
                }
                if (a == 0) {
                    ++a;
                }
                if (a == 0) {
                    ++a;
                }
                if (a != 0) ** GOTO lbl-1000
                if (a > 3) {
                    a[a + a * a] = BiomeGenBase.coldTaigaHills.fillerBlockMetadata;
                } else lbl-1000:
                // 2 sources

                {
                    a[a + a * a] = a;
                }
                v1 = ++a;
            }
            v0 = ++a;
        }
        return a;
    }
}

