/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;

public class MapGenBase {
    public int range = 8;
    public World worldObj;
    public Random rand;

    public MapGenBase() {
        MapGenBase a;
        MapGenBase mapGenBase = a;
        a.rand = new Random();
    }

    public void recursiveGenerate(World a, int a2, int a3, int a4, int a5, ChunkPrimer a6) {
    }

    public static String method2996(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ 2;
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
    public void generate(IChunkProvider a, World a2, int a3, int a4, ChunkPrimer a5) {
        int a6;
        MapGenBase a7;
        MapGenBase mapGenBase = a7;
        MapGenBase mapGenBase2 = a7;
        int a8 = mapGenBase2.range;
        mapGenBase.worldObj = a2;
        mapGenBase2.rand.setSeed(a2.getSeed());
        long a9 = mapGenBase.rand.nextLong();
        long a10 = mapGenBase.rand.nextLong();
        int n = a6 = a3 - a8;
        while (n <= a3 + a8) {
            int n2 = a4 - a8;
            while (n2 <= a4 + a8) {
                void a11;
                int a12;
                long a13 = (long)a6 * a9;
                long l = (long)a12 * a10;
                MapGenBase mapGenBase3 = a7;
                mapGenBase3.rand.setSeed(a13 ^ a11 ^ a2.getSeed());
                mapGenBase3.recursiveGenerate(a2, a6, a12++, a3, a4, a5);
                n2 = a12;
            }
            n = ++a6;
        }
    }
}

